/*
 * Realtime Register API client, for version 2.18.0 of the api.
 * Generated from the api's description: a change belongs there, not here.
 */


package com.realtimeregister;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * The http plumbing behind every operation: building, sending and reading a request.
 * Package-private - {@link RealtimeRegisterClient} is what a caller builds.
 */
final class ApiClient {

    /**
     * The tag of an export's request: its deadline is the export's
     * ({@link RealtimeRegisterClient.Builder#exportTimeout}), set by the export variants that
     * build it.
     */
    enum Export { REQUEST }

    private static final String USER_AGENT = "rtr-java/0.1.0";

    private final OkHttpClient httpClient;
    private final OkHttpClient commandHttpClient;
    private final String basePath;
    private final String authorization;
    private final String customer;
    private final CacheProvider cache;

    /**
     * @param httpClient the client reads go out on; commands go out on one derived from it
     * @param basePath the url every path is appended to, without a trailing slash
     * @param apiKey the api key, sent as {@code Authorization: ApiKey <key>}
     * @param customer the customer handle this client speaks for, or null
     * @param cache where the {@code *Cached} twins keep their answers
     */
    ApiClient(OkHttpClient httpClient, String basePath, String apiKey, String customer, CacheProvider cache) {
        this.httpClient = httpClient;
        this.commandHttpClient = commandClient(httpClient);
        this.basePath = basePath;
        this.authorization = "ApiKey " + apiKey;
        this.customer = customer;
        this.cache = cache;
    }

    String getBasePath() {
        return basePath;
    }

    /**
     * The customer handle a third of this api is scoped to - those operations carry it as
     * the first path segment, 5 as a required command field. Client-level configuration,
     * not a per-call argument: the generated operations fill it in and no longer take
     * one. A client speaks for one customer - build a second for another.
     *
     * @return the customer handle this client speaks for, or null
     */
    String getCustomer() {
        return customer;
    }

    /**
     * The configured customer handle, for an operation that is scoped to one.
     *
     * Unchecked on purpose: a client built without a customer is a misconfiguration at
     * the call site, not an api error, and the lazy pagination variants cannot declare
     * a checked exception.
     */
    String requireCustomer() {
        if (customer == null || customer.isEmpty()) {
            throw new IllegalArgumentException("this operation is scoped to a customer, and"
                + " the client was built without one -"
                + " RealtimeRegisterClient.builder(apiKey).customer(customer).build()");
        }
        return customer;
    }

    /** Where the {@code *Cached} twins keep their answers. */
    CacheProvider getCache() {
        return cache;
    }

    // ------------------------------------------------------------------------ parameters

    /** A parameter as the text the url carries: a date as its json spelling, a list comma-joined. */
    String parameterToString(Object param) {
        if (param == null) {
            return "";
        } else if (param instanceof OffsetDateTime) {
            String json = JSON.serialize(param);
            return json.substring(1, json.length() - 1);
        } else if (param instanceof Collection) {
            StringBuilder joined = new StringBuilder();
            for (Object each : (Collection<?>) param) {
                if (joined.length() > 0) {
                    joined.append(",");
                }
                joined.append(each);
            }
            return joined.toString();
        }
        return String.valueOf(param);
    }

    /** One query pair, or none for a null value. */
    List<Pair> parameterToPair(String name, Object value) {
        List<Pair> params = new ArrayList<Pair>();
        if (value != null) {
            params.add(new Pair(name, parameterToString(value)));
        }
        return params;
    }

    /**
     * Whether a media type is json: {@code application/json} or {@code <type>/<x>+json},
     * any parameters after it.
     */
    static boolean isJsonMime(String mime) {
        String jsonMime = "(?i)^(application/json|[^;/ \t]+/[^;/ \t]+[+]json)[ \t]*(;.*)?$";
        return mime != null && (mime.matches(jsonMime) || mime.equals("*/*"));
    }

    /** The Accept header of an operation: its json media type, else all of them; null for none. */
    String selectHeaderAccept(String[] accepts) {
        if (accepts.length == 0) {
            return null;
        }
        for (String accept : accepts) {
            if (isJsonMime(accept)) {
                return accept;
            }
        }
        return String.join(",", accepts);
    }

    /** The Content-Type of an operation's body: its json media type, else its first; null for none. */
    String selectHeaderContentType(String[] contentTypes) {
        if (contentTypes.length == 0) {
            return null;
        }
        if (contentTypes[0].equals("*/*")) {
            return "application/json";
        }
        for (String contentType : contentTypes) {
            if (isJsonMime(contentType)) {
                return contentType;
            }
        }
        return contentTypes[0];
    }

    /** A path segment, query name or query value, percent-encoded as a form value but a space as %20. */
    static String escapeString(String text) {
        return URLEncoder.encode(text, StandardCharsets.UTF_8).replace("+", "%20");
    }

    /**
     * A path parameter as one escaped url segment. "", "." and ".." are refused: in the url
     * they are no segment at all, okhttp resolves dot segments, and the call would reach
     * another endpoint.
     *
     * @param name the path parameter's name, for the refusal
     * @param value the path parameter's value
     * @return the escaped segment
     * @throws IllegalArgumentException for "", "." or ".."
     */
    String pathSegment(String name, String value) {
        if (value.isEmpty() || value.equals(".") || value.equals("..")) {
            throw new IllegalArgumentException("path parameter " + name + " is \"" + value + "\": a path parameter cannot be empty, \".\" or \"..\"");
        }
        return escapeString(value);
    }

    // -------------------------------------------------------------------------- requests

    /**
     * The call of one operation: the url, the api key and User-Agent, every header checked
     * for a control character, and the body as json.
     *
     * @throws IllegalArgumentException when a header holds a control character, or the body
     *     carries an enum's UNRECOGNIZED
     */
    Call buildCall(String path, String method, List<Pair> queryParams, Object body, Map<String, String> headerParams) {
        return httpClientFor(method).newCall(buildRequest(path, method, queryParams, body, headerParams).build());
    }

    /** The GET of an export, tagged so its deadline is the export's. */
    Call buildExportCall(String path, List<Pair> queryParams, Map<String, String> headerParams) {
        return httpClient.newCall(buildRequest(path, "GET", queryParams, null, headerParams)
                .tag(Export.class, Export.REQUEST)
                .build());
    }

    private Request.Builder buildRequest(String path, String method, List<Pair> queryParams, Object body, Map<String, String> headerParams) {
        String contentType = headerParams.get("Content-Type");
        MediaType mediaType = contentType == null ? null : MediaType.parse(contentType);
        RequestBody requestBody;
        if ("GET".equals(method) || "HEAD".equals(method)) {
            requestBody = null;
        } else if (body != null) {
            requestBody = RequestBody.create(JSON.serialize(body), mediaType);
        } else if ("DELETE".equals(method)) {
            requestBody = null;
        } else {
            // POST, PUT and PATCH carry a body, an empty one when the operation has none
            requestBody = RequestBody.create("", mediaType);
        }

        Request.Builder request = new Request.Builder().url(buildUrl(path, queryParams));
        // every header, the api key's included: a line break in one would end it and start another
        Extras.checkHeader("Authorization", authorization);
        request.header("Authorization", authorization);
        for (Map.Entry<String, String> header : headerParams.entrySet()) {
            Extras.checkHeader(header.getKey(), header.getValue());
            request.header(header.getKey(), header.getValue());
        }
        if (!headerParams.containsKey("User-Agent")) {
            request.header("User-Agent", USER_AGENT);
        }
        return request.method(method, requestBody);
    }

    private String buildUrl(String path, List<Pair> queryParams) {
        StringBuilder url = new StringBuilder(basePath).append(path);
        String separator = "?";
        for (Pair param : queryParams) {
            if (param.getValue() != null) {
                url.append(separator).append(escapeString(param.getName())).append("=").append(escapeString(param.getValue()));
                separator = "&";
            }
        }
        return url.toString();
    }

    /**
     * The client a request goes out on. A read (GET, HEAD) uses the configured client, which
     * okhttp may send again when its connection fails.
     */
    private OkHttpClient httpClientFor(String method) {
        return "GET".equals(method) || "HEAD".equals(method) ? httpClient : commandHttpClient;
    }

    /**
     * The client a command (POST, PUT, PATCH, DELETE) goes out on. A command is never sent
     * twice: the api may have read it and started a process before its answer was lost, and
     * nothing tells a second createDomain or renewDomain from the first (the api takes no
     * idempotency key). okhttp re-sends a request whose connection failed - a pooled one the
     * api closed, or one dropped while the api worked on it - so a command goes out on a
     * client derived from the configured one (the same interceptors, deadlines and
     * dispatcher) with that retry off, and on a fresh connection: its own pool keeps no idle
     * connection, so a command never picks up a pooled one the api may have closed, and a
     * fresh one that fails is a real failure. The cost is one connect per command. A command
     * whose answer is lost fails after exactly one request, and the caller looks the process
     * up (README, "When a command's answer is lost"). Connecting is not sending: okhttp still
     * tries the host's next address when one cannot be reached.
     *
     * <p>okhttp also sends a request again, once, when the answer is a 503 with
     * {@code Retry-After: 0} ("try again now") - whatever the method, and turning the retry
     * above off does not stop it. A 503 can come after the api acted on the command, so the
     * command client drops a {@code Retry-After} that okhttp would read as 0 from a 503 before
     * okhttp sees it ({@link #noImmediateRetryOn503}): the 503 reaches the caller as its error,
     * after one request.
     */
    private static OkHttpClient commandClient(OkHttpClient httpClient) {
        OkHttpClient.Builder commands = httpClient.newBuilder()
                .retryOnConnectionFailure(false)
                // nor redirected: okhttp would follow a 301 or a 302 as a GET, the command
                // never run, and send it again on a 307. The 3xx is the answer, and the error
                // the call throws
                .followRedirects(false)
                .followSslRedirects(false)
                .connectionPool(new okhttp3.ConnectionPool(0, 1, TimeUnit.SECONDS));
        // first, so the caller's own network interceptors (a logger) still see the header
        commands.networkInterceptors().add(0, ApiClient::noImmediateRetryOn503);
        return commands.build();
    }

    /**
     * The network interceptor of the command client that keeps okhttp from sending a command
     * twice on a 503. okhttp's follow-up step re-sends the request once when a 503 carries a
     * {@code Retry-After} it reads as 0: the last value of the header, all digits, and zero.
     * Removing the header from that one response (and only that one: any other value means no
     * re-send to okhttp already) leaves okhttp nothing to follow up, and a network interceptor
     * is the one place that runs before that step reads the response.
     */
    private static Response noImmediateRetryOn503(Interceptor.Chain chain) throws IOException {
        Response response = chain.proceed(chain.request());
        String retryAfter = response.header("Retry-After");
        if (response.code() == 503 && retryAfter != null && retryAfter.matches("0+")) {
            return response.newBuilder().removeHeader("Retry-After").build();
        }
        return response;
    }

    // ------------------------------------------------------------------------- answers

    /** Sends a call whose answer has no body to read. */
    <T> ApiResponse<T> execute(Call call) {
        return execute(call, null);
    }

    /**
     * Sends a call and reads its answer as {@code returnType}.
     *
     * @throws ApiException for an error answer, an answer that cannot be read, or none
     */
    <T> ApiResponse<T> execute(Call call, Type returnType) {
        try {
            Response response = call.execute();
            T data = handleResponse(response, returnType);
            return new ApiResponse<T>(response.code(), response.headers().toMultimap(), data);
        } catch (IOException e) {
            throw new ApiException.TransportException(e);
        }
    }

    /**
     * Sends a call without blocking: the future completes with {@code map} applied to the
     * answer, or exceptionally with the {@link ApiException} the plain method would throw.
     * Cancelling the future cancels the call.
     */
    <T, R> java.util.concurrent.CompletableFuture<R> executeFuture(final Call call, final Type returnType,
            final java.util.function.Function<ApiResponse<T>, R> map) {
        final java.util.concurrent.CompletableFuture<R> future = new java.util.concurrent.CompletableFuture<R>() {
            @Override
            public boolean cancel(boolean mayInterruptIfRunning) {
                call.cancel();
                return super.cancel(mayInterruptIfRunning);
            }
        };
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Call failed, IOException e) {
                future.completeExceptionally(new ApiException.TransportException(e));
            }

            @Override
            public void onResponse(Call answered, Response response) {
                T result;
                try {
                    result = handleResponse(response, returnType);
                } catch (ApiException e) {
                    future.completeExceptionally(e);
                    return;
                } catch (RuntimeException e) {
                    future.completeExceptionally(new ApiException(e));
                    return;
                }
                try {
                    future.complete(map.apply(new ApiResponse<T>(response.code(), response.headers().toMultimap(), result)));
                } catch (RuntimeException failure) {
                    future.completeExceptionally(failure);
                }
            }
        });
        return future;
    }

    /**
     * The body of a 2xx answer read as {@code returnType} (null for no type or a 204); any
     * other status throws as the api error its body names.
     */
    private <T> T handleResponse(Response response, Type returnType) {
        if (response.isSuccessful()) {
            if (returnType == null || response.code() == 204) {
                response.close();
                return null;
            }
            return deserialize(response, returnType);
        }
        String respBody;
        try {
            respBody = response.body().string();
        } catch (IOException e) {
            throw new ApiException(response.message(), e, response.code(), response.headers().toMultimap());
        }
        // a discriminated error body throws as its typed exception
        throw Extras.typedApiException(response.message(), response.code(), response.headers().toMultimap(), respBody);
    }

    @SuppressWarnings("unchecked")
    private <T> T deserialize(Response response, Type returnType) {
        ResponseBody respBody = response.body();
        if ("byte[]".equals(returnType.toString())) {
            try {
                return (T) respBody.bytes();
            } catch (IOException e) {
                throw new ApiException.TransportException(e);
            }
        }
        String contentType = response.headers().get("Content-Type");
        if (contentType == null) {
            contentType = "application/json";
        }
        try {
            if (isJsonMime(contentType)) {
                if (returnType.equals(String.class)) {
                    String text = respBody.string();
                    return text.isEmpty() ? null : JSON.deserialize(text, returnType);
                }
                return JSON.deserialize(respBody.byteStream(), returnType);
            } else if (returnType.equals(String.class)) {
                String text = respBody.string();
                return text.isEmpty() ? null : (T) text;
            }
            throw new ApiException(
                "Content type \"" + contentType + "\" is not supported for type: " + returnType,
                response.code(),
                response.headers().toMultimap(),
                respBody.string());
        } catch (IOException e) {
            throw new ApiException.TransportException(e);
        } catch (ApiException e) {
            throw e;
        } catch (RuntimeException e) {
            // gson wraps what goes wrong while it reads: a connection lost or a deadline passed
            // in the middle of the body is still the transport's failure, and a body that is
            // not what the api declares is an answer this client could not read. Neither
            // leaves as gson's own exception.
            for (Throwable cause = e.getCause(); cause != null; cause = cause.getCause()) {
                if (cause instanceof IOException && !(cause instanceof com.google.gson.stream.MalformedJsonException)) {
                    throw new ApiException.TransportException(cause);
                }
            }
            throw new ApiException(
                "the response body could not be read as " + returnType.getTypeName() + ": " + e.getMessage(),
                e,
                response.code(),
                response.headers().toMultimap());
        }
    }
}
