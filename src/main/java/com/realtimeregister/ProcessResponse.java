package com.realtimeregister;

import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * What the plain method of a command that starts a process returns: the
 * decoded body together with the two things the api says about the process next to it.
 *
 * <ul>
 * <li>{@link #getProcessId()} - the {@code X-Process-Id} header. It ties the call to the
 *     notifications the process sends and to {@code GET /processes/{processId}}; null when
 *     the response carries none, or none this client can read (see below).</li>
 * <li>{@link #isAsync()} - true when the api answered 202: it accepted the command and a
 *     notification follows. False on any other 2xx; that does not promise the process
 *     has completed, as some commands answer 200 while their process still runs.</li>
 * <li>{@link #getResult()} - the decoded body; null for a command that answers without
 *     one ({@code ProcessResponse<Void>}), and null on a status that carries no body
 *     although the command declares one.</li>
 * </ul>
 *
 * <pre>{@code
 * Map<Long, String> pending = new HashMap<>();
 * ProcessResponse<CreateDomainResponse> created = client.domains().createDomain(name, command);
 * if (created.isAsync() && created.getProcessId() != null) pending.put(created.getProcessId(), name);
 * }</pre>
 *
 * The header is read by one rule, here and on {@link ApiException#getProcessId()}: the
 * name in any case, its first value up to the first comma, ASCII whitespace trimmed, then
 * one or more ASCII digits that fit a {@code long} - anything else is null, never an
 * exception. The {@code *WithHttpInfo} variants still return the whole {@link ApiResponse}.
 *
 * @param <T> the type of the decoded body, {@link Void} for a command without one
 */
public final class ProcessResponse<T> {
    private static final String HEADER = "X-Process-Id";

    private final @Nullable Long processId;
    private final boolean async;
    private final @Nullable T result;

    public ProcessResponse(@Nullable Long processId, boolean async, @Nullable T result) {
        this.processId = processId;
        this.async = async;
        this.result = result;
    }

    // the holder for a response the generated *WithHttpInfo method returned
    static <T> ProcessResponse<T> of(ApiResponse<T> response) {
        return of(response.getStatusCode(), response.getHeaders(), response.getData());
    }

    static <T> ProcessResponse<T> of(int statusCode, @Nullable Map<String, List<String>> headers, @Nullable T result) {
        return new ProcessResponse<T>(processIdOf(headers), statusCode == 202, result);
    }

    /**
     * Reads {@code X-Process-Id} off response headers by the rule in the class comment:
     * null when it is absent or unreadable - a header nobody can follow is no process id,
     * and a getter must not throw over it.
     */
    static @Nullable Long processIdOf(@Nullable Map<String, List<String>> headers) {
        if (headers == null) {
            return null;
        }
        for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
            if (HEADER.equalsIgnoreCase(entry.getKey())) {
                List<String> values = entry.getValue();
                return values == null || values.isEmpty() ? null : parseProcessId(values.get(0));
            }
        }
        return null;
    }

    private static @Nullable Long parseProcessId(@Nullable String value) {
        if (value == null) {
            return null;
        }
        int comma = value.indexOf(',');
        int start = 0;
        int end = comma < 0 ? value.length() : comma;
        while (start < end && isAsciiWhitespace(value.charAt(start))) {
            start++;
        }
        while (end > start && isAsciiWhitespace(value.charAt(end - 1))) {
            end--;
        }
        if (start == end) {
            return null;
        }
        for (int index = start; index < end; index++) {
            char c = value.charAt(index);
            if (c < '0' || c > '9') {
                return null;
            }
        }
        try {
            return Long.valueOf(value.substring(start, end));
        } catch (NumberFormatException overflow) {
            return null;
        }
    }

    private static boolean isAsciiWhitespace(char c) {
        return c == ' ' || c == '\t' || c == '\n' || c == '\r' || c == '\f' || c == 0x0B;
    }

    /**
     * The {@code X-Process-Id} of the process this call started: the key for
     * {@code GET /processes/{processId}} and for the notifications the process sends.
     * Null when the response carried none.
     */
    public @Nullable Long getProcessId() {
        return processId;
    }

    /**
     * True when the api answered 202: it accepted the command and a notification follows.
     * False on any other 2xx - which does not promise that the process has completed.
     */
    public boolean isAsync() {
        return async;
    }

    /**
     * The decoded body: null for a command without one, and null on a status that
     * carried no body although the command declares one.
     */
    public @Nullable T getResult() {
        return result;
    }

    @Override
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessResponse)) {
            return false;
        }
        ProcessResponse<?> that = (ProcessResponse<?>) other;
        return async == that.async
                && java.util.Objects.equals(processId, that.processId)
                && java.util.Objects.equals(result, that.result);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(processId, async, result);
    }

    @Override
    public String toString() {
        return "ProcessResponse{processId=" + processId + ", async=" + async + ", result=" + result + "}";
    }
}
