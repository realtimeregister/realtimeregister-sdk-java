/*
 * The IsProxy interface: domain availability over a line protocol of its own on a host of its own,
 * so it is no part of the rest api or of RealtimeRegisterClient. The host and the key are the caller's to
 * supply - never bake them in.
 */

package com.realtimeregister;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/**
 * A session with IsProxy. It opens at the first call and stays open, which is what makes the
 * interface fast: {@link #close()} ends it, as does leaving a try-with-resources block. An object
 * can be shared between threads: calls take turns on the session.
 *
 * <p>Every session is encrypted: STARTTLS first, a certificate verified against the host, and only
 * then the key. A server that refuses is an error, and the key is never sent in the clear.
 */
public final class IsProxy implements AutoCloseable {
    public static final int DEFAULT_PORT = 2001;
    /** How long to wait for the connection itself. */
    public static final Duration DEFAULT_CONNECT_TIMEOUT = Duration.ofSeconds(10);
    /** How long to wait for the next line of an answer. */
    public static final Duration DEFAULT_READ_TIMEOUT = Duration.ofSeconds(60);

    /** How many checks go out at once: both sides stop to write once their buffers fill up. */
    private static final int BURST = 100;

    private static final Pattern OK = Pattern.compile("^100\\s+ok\\b", Pattern.CASE_INSENSITIVE);
    private static final Pattern LOGIN_OK = Pattern.compile("^100\\s+login ok\\b", Pattern.CASE_INSENSITIVE);
    private static final Pattern CODE = Pattern.compile("^\\d{3}\\s.*");
    private static final Pattern ANSWER =
            Pattern.compile("^(?<domain>\\S+)\\s+(?<status>[^()\\s][^()]*?)(?:\\s*\\((?<extras>.*)\\))?$");
    private static final Pattern EXTRA_SEPARATOR = Pattern.compile("(?<!\\\\),");
    private static final Pattern ESCAPE = Pattern.compile("\\\\([(),])");
    private static final Pattern NOT_IN_A_COMMAND = Pattern.compile("[\\s\\x00-\\x1F\\x7F]");

    private final String host;
    private final String apiKey;
    private final int port;
    private final Duration readTimeout;
    private final Duration connectTimeout;
    private final Set<String> enabled = new LinkedHashSet<>();
    private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();
    private Socket socket;
    private InputStream input;

    public IsProxy(String host, String apiKey) {
        this(host, apiKey, DEFAULT_PORT, DEFAULT_READ_TIMEOUT, DEFAULT_CONNECT_TIMEOUT);
    }

    /**
     * @throws IllegalArgumentException when the key holds whitespace or a control character, which
     *     would end the command it goes in. The message never carries the key.
     */
    public IsProxy(String host, String apiKey, int port, Duration readTimeout, Duration connectTimeout) {
        refuseInCommand(apiKey, "the api key");
        this.host = host;
        this.apiKey = apiKey;
        this.port = port;
        this.readTimeout = readTimeout;
        this.connectTimeout = connectTimeout;
    }

    /**
     * @throws IsProxyConnectionException when there is no session or no readable answer
     * @throws IllegalArgumentException when the name holds whitespace or a control character
     */
    public IsProxyDomain check(String domain, String tld) throws IsProxyConnectionException {
        return checkMany(domain, Collections.singletonList(tld)).get(0);
    }

    /**
     * Checks the name under each tld at once, as the api answers them side by side. The result has
     * the order of the tlds, without a repeated one. Throws as {@link #check} does.
     */
    public List<IsProxyDomain> checkMany(String domain, Collection<String> tlds) throws IsProxyConnectionException {
        Set<String> unique = new LinkedHashSet<>();
        for (String tld : tlds) {
            String name = domain + "." + tld;
            refuseInCommand(name, "the domain name");
            unique.add(name);
        }
        List<String> names = new ArrayList<>(unique);
        List<IsProxyDomain> results = new ArrayList<>(names.size());
        for (int start = 0; start < names.size(); start += BURST) {
            List<String> burst = names.subList(start, Math.min(start + BURST, names.size()));
            results.addAll(onSession(() -> checkBurst(burst)));
        }
        return results;
    }

    /**
     * Turns on a function of the interface - premium adds a price to a premium name and reason why a
     * name is invalid, where the api gives one - for this session and the next.
     *
     * @return whether the api took it. Throws as {@link #check} does.
     */
    public boolean enable(String function) throws IsProxyConnectionException {
        refuseInCommand(function, "the function");
        return onSession(() -> {
            if (!sendEnable(function)) {
                return false;
            }
            enabled.add(function);
            return true;
        });
    }

    /** Ends the session, if there is one. The next call opens another. */
    @Override
    public synchronized void close() {
        if (socket != null) {
            try {
                socket.getOutputStream().write("QUIT\r\n".getBytes(StandardCharsets.UTF_8));
            } catch (IOException e) {
                // it is ending anyway
            }
            drop();
        }
    }

    private interface Exchange<T> {
        T run() throws IsProxyConnectionException;
    }

    /**
     * Runs the exchange on the session, and once more on a new one if a session left open from
     * earlier fails: the api closes one it has had enough of, which shows only when it is used.
     * Nothing here changes anything at the api, so a second try is safe.
     */
    private synchronized <T> T onSession(Exchange<T> exchange) throws IsProxyConnectionException {
        boolean reused = socket != null;
        try {
            connect();
            return exchange.run();
        } catch (IsProxyConnectionException e) {
            if (!reused) {
                throw e;
            }
        }
        connect();
        return exchange.run();
    }

    private void connect() throws IsProxyConnectionException {
        if (socket != null) {
            return;
        }
        Socket plain = new Socket();
        try {
            plain.connect(new InetSocketAddress(host, port), Math.toIntExact(connectTimeout.toMillis()));
            plain.setSoTimeout(Math.toIntExact(readTimeout.toMillis()));
            socket = plain;
            input = plain.getInputStream();
        } catch (IOException e) {
            closeQuietly(plain);
            throw new IsProxyConnectionException("cannot connect to IsProxy at " + host + ":" + port + ": " + e.getMessage(), e);
        }
        buffer.reset();

        write("STARTTLS");
        String answer = read();
        if (!OK.matcher(answer).find()) {
            throw fail("IsProxy refused STARTTLS, so the key was not sent: " + answer, null);
        }
        // what is already here came in the clear: read after the handshake, it would pass for an
        // answer from inside it
        if (buffer.size() > 0) {
            throw fail("IsProxy at " + host + " sent more before the encryption than it should, so the key was not sent", null);
        }
        encrypt(plain);
        write("LOGIN " + apiKey);
        answer = read();
        if (!LOGIN_OK.matcher(answer).find()) {
            throw fail("IsProxy refused the login: " + answer, null);
        }
        for (String function : enabled) {
            if (!sendEnable(function)) {
                throw fail("IsProxy no longer takes the function " + function, null);
            }
        }
    }

    private void encrypt(Socket plain) throws IsProxyConnectionException {
        try {
            SSLSocket secure = (SSLSocket) SSLContext.getDefault().getSocketFactory().createSocket(plain, host, port, true);
            SSLParameters parameters = secure.getSSLParameters();
            // without this java verifies the chain and not that the certificate is this host's
            parameters.setEndpointIdentificationAlgorithm("HTTPS");
            List<String> protocols = new ArrayList<>(Arrays.asList(secure.getSupportedProtocols()));
            protocols.retainAll(Arrays.asList("TLSv1.2", "TLSv1.3"));
            parameters.setProtocols(protocols.toArray(new String[0]));
            secure.setSSLParameters(parameters);
            secure.setSoTimeout(Math.toIntExact(readTimeout.toMillis()));
            secure.startHandshake();
            socket = secure;
            input = secure.getInputStream();
        } catch (IOException | GeneralSecurityException e) {
            throw fail("no TLS session with IsProxy at " + host + ", so the key was not sent: is its certificate valid for this host? " + e.getMessage(), e);
        }
    }

    private boolean sendEnable(String function) throws IsProxyConnectionException {
        write("ENABLE " + function);
        return OK.matcher(read()).find();
    }

    /** The checks go out together and the answers come as they are ready, in any order. */
    private List<IsProxyDomain> checkBurst(List<String> names) throws IsProxyConnectionException {
        StringBuilder commands = new StringBuilder();
        Map<String, Integer> positions = new HashMap<>();
        for (int position = 0; position < names.size(); position++) {
            if (position > 0) {
                commands.append("\r\n");
            }
            commands.append("IS ").append(names.get(position));
            positions.put(names.get(position).toLowerCase(Locale.ROOT), position);
        }
        write(commands.toString());
        List<IsProxyDomain> results = new ArrayList<>(names.size());
        for (int i = 0; i < names.size(); i++) {
            results.add(parse(read()));
        }
        results.sort(Comparator.comparingInt(
                result -> positions.getOrDefault(result.getDomain().toLowerCase(Locale.ROOT), names.size())));
        return results;
    }

    /**
     * {@code <domain> <status>}, then {@code (key=value,...)} when a function adds to it, with
     * {@code (}, {@code )} and {@code ,} in a value escaped by a backslash. A status this client does
     * not know yet is kept.
     */
    private IsProxyDomain parse(String line) throws IsProxyConnectionException {
        Matcher match = ANSWER.matcher(line);
        // `400 not authenticated` has the shape of an answer, and is an error
        if (CODE.matcher(line).matches() || !match.matches()) {
            throw fail("an answer from IsProxy that is no check result: " + line, null);
        }
        Map<String, String> extras = new LinkedHashMap<>();
        String listed = match.group("extras");
        if (listed != null && !listed.isEmpty()) {
            for (String extra : EXTRA_SEPARATOR.split(listed, -1)) {
                int separator = extra.indexOf('=');
                String key = separator < 0 ? extra : extra.substring(0, separator);
                String value = separator < 0 ? "" : extra.substring(separator + 1);
                extras.put(key, ESCAPE.matcher(value).replaceAll("$1"));
            }
        }
        return new IsProxyDomain(match.group("domain"), match.group("status"), extras);
    }

    private void write(String command) throws IsProxyConnectionException {
        try {
            socket.getOutputStream().write((command + "\r\n").getBytes(StandardCharsets.UTF_8));
            socket.getOutputStream().flush();
        } catch (IOException e) {
            throw fail("the connection to IsProxy at " + host + " was lost", e);
        }
    }

    private String read() throws IsProxyConnectionException {
        byte[] chunk = new byte[65536];
        while (true) {
            byte[] held = buffer.toByteArray();
            for (int i = 0; i < held.length; i++) {
                if (held[i] == '\n') {
                    buffer.reset();
                    buffer.write(held, i + 1, held.length - i - 1);
                    return new String(held, 0, i, StandardCharsets.UTF_8).trim();
                }
            }
            int count;
            try {
                count = input.read(chunk);
            } catch (SocketTimeoutException e) {
                throw fail("IsProxy at " + host + " did not answer within " + readTimeout.toMillis() + " ms", e);
            } catch (IOException e) {
                throw fail("the connection to IsProxy at " + host + " was lost", e);
            }
            if (count < 0) {
                throw fail("the connection to IsProxy at " + host + " was lost", null);
            }
            buffer.write(chunk, 0, count);
        }
    }

    /** Ends the session, as a late answer on it would be read as the answer to the next check. */
    private IsProxyConnectionException fail(String message, Throwable cause) {
        drop();
        return new IsProxyConnectionException(message, cause);
    }

    private void drop() {
        if (socket != null) {
            closeQuietly(socket);
            socket = null;
            input = null;
        }
    }

    private static void closeQuietly(Socket toClose) {
        try {
            toClose.close();
        } catch (IOException e) {
            // nothing left to do with it
        }
    }

    /**
     * It goes into a command of words on one line, so anything else would end the word or the
     * command: a line break in a name sends a command of its own, and a space in IS makes the first
     * word an api key. The message never carries the value.
     */
    private static void refuseInCommand(String value, String what) {
        if (value == null || value.isEmpty() || NOT_IN_A_COMMAND.matcher(value).find()) {
            throw new IllegalArgumentException(what + " is empty or holds whitespace or a control character, so it is refused");
        }
    }
}
