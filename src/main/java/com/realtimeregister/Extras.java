package com.realtimeregister;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

final class Extras {

    private Extras() { }

    /**
     * Refuses an api key holding a control character (U+0000-U+001F, U+007F). The key goes
     * out in the Authorization header, where CR or LF ends the header: a key of
     * {@code "k\r\nX-Evil: 1"} would arrive as a header of its own, and the newline a key
     * read from a file keeps would end the headers there. okhttp refuses one
     * too, but only at send time. The message names the character and where it is, never
     * the key: an exception message ends up in a log.
     *
     * @throws IllegalArgumentException when the key holds a control character
     */
    static void checkApiKey(String apiKey) {
        int at = firstControl(apiKey);
        if (at >= 0) {
            throw new IllegalArgumentException("the api key contains a control character (" + describeControl(apiKey, at)
                    + "): it goes out in the Authorization header, where a line break ends the header and starts another, "
                    + "so it is refused and nothing was sent. A key read from a file or an environment variable often "
                    + "ends in a newline - trim it");
        }
    }

    /**
     * Refuses a header value holding a control character, checked where the request is
     * built: the key can be set on the {@code ApiKeyAuth} after the client was built. The
     * Authorization value is "ApiKey &lt;key&gt;": its position is counted in the key, as
     * {@link #checkApiKey} counts it.
     *
     * @throws IllegalArgumentException when the value holds a control character
     */
    static void checkHeader(String name, String value) {
        int at = firstControl(value);
        if (at < 0) {
            return;
        }
        if ("Authorization".equalsIgnoreCase(name)) {
            int space = value.indexOf(' ');
            checkApiKey(space >= 0 && space < at ? value.substring(space + 1) : value);
        }
        throw new IllegalArgumentException("the " + name + " header contains a control character (" + describeControl(value, at)
                + "): a line break in a header ends it and starts another, so nothing was sent");
    }

    private static int firstControl(String value) {
        if (value == null) {
            return -1;
        }
        for (int index = 0; index < value.length(); index++) {
            char character = value.charAt(index);
            if (character < 0x20 || character == 0x7f) {
                return index;
            }
        }
        return -1;
    }

    private static String describeControl(String value, int at) {
        char character = value.charAt(at);
        String name = character == '\r' ? "a carriage return, "
                : character == '\n' ? "a line feed, "
                : character == '\t' ? "a tab, "
                : character == 0 ? "a NUL, " : "";
        return String.format(java.util.Locale.ROOT, "%sU+%04X at position %d of %d", name, (int) character, at, value.length());
    }

    /**
     * Refuses an operation's path or query argument that is an enum's {@code UNRECOGNIZED},
     * or a list holding one. Reading an enum value this client does not know as
     * {@code UNRECOGNIZED} keeps a response usable; sent back it would put a value into the
     * request the api never sent. The member is checked, never its spelling: a string is
     * the caller's text, whatever it spells. A body is refused by the gson that writes it
     * ({@code JSON.serialize}), and a filter value where the condition is built.
     *
     * @throws IllegalArgumentException when an argument is {@code UNRECOGNIZED}
     */
    static void refuseUnrecognized(Object... values) {
        for (Object value : values) {
            if (value instanceof Enum && ((Enum<?>) value).name().equals("UNRECOGNIZED")) {
                throw new IllegalArgumentException(unrecognizedRefusal(value.getClass().getSimpleName()));
            }
            if (value instanceof Iterable) {
                for (Object each : (Iterable<?>) value) {
                    refuseUnrecognized(each);
                }
            }
        }
    }

    static String unrecognizedRefusal(String type) {
        return "this request carries " + type + ".UNRECOGNIZED, what a value the api sent and this client does not know reads as. "
                + "It is not a value the api accepts, so nothing was sent: set the field to a real value";
    }

    /**
     * The key of a {@code *Cached} answer: the base url, the customer, the operation and its
     * arguments as one json array, so no argument's text can run into the next. An absent
     * argument is json's null, a map its sorted entries, a list its elements, anything else
     * its text. Stable within this client, not across languages.
     */
    static String cacheKey(String server, String customer, String operation, Object... arguments) {
        JsonArray key = new JsonArray();
        // the base url first: one store can serve clients of two environments with one customer handle
        key.add(server);
        key.add(customer);
        key.add(operation);
        for (Object argument : arguments) {
            key.add(spelled(argument));
        }
        return key.toString();
    }

    private static JsonElement spelled(Object argument) {
        if (argument == null) {
            return JsonNull.INSTANCE;
        }
        if (argument instanceof Map) {
            JsonObject entries = new JsonObject();
            new TreeMap<Object, Object>((Map<?, ?>) argument).forEach((name, value) -> entries.add(String.valueOf(name), spelled(value)));
            return entries;
        }
        if (argument instanceof Iterable) {
            JsonArray elements = new JsonArray();
            for (Object each : (Iterable<?>) argument) {
                elements.add(spelled(each));
            }
            return elements;
        }
        return new JsonPrimitive(argument.toString());
    }

    /**
     * For the generated plumbing, not for callers: the exception for a non-2xx answer. A
     * body that reads as an {@code SrsError} - a json object with a string {@code type}
     * and {@code message} - is read on any status, declared or not: a type this client
     * knows throws as its own {@link ApiException} subclass carrying its model, any other
     * as the plain {@link ApiException} carrying the base {@code SrsError}. A type whose
     * body lacks a field its model requires is read as the base too, so no typed class
     * ever carries a model it could not read. Anything else - no body, not json, not an
     * error body - is the plain exception with the body verbatim.
     *
     * <p>A 429 is an {@link ApiException.TooManyRequestsException} whatever its body: the
     * status alone decides.
     */
    static ApiException typedApiException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody) {
        ApiException failure = discriminatedApiException(message, code, responseHeaders, responseBody);
        if (code == 429) {
            // the concurrency limit, whatever a proxy put in the body (still read onto getModel())
            return new ApiException.TooManyRequestsException(message, code, responseHeaders, responseBody, failure.getModel());
        }
        return failure;
    }

    private static ApiException discriminatedApiException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody) {
        JsonObject error = null;
        try {
            JsonElement decoded = responseBody == null ? null : JsonParser.parseString(responseBody);
            error = decoded != null && decoded.isJsonObject() ? decoded.getAsJsonObject() : null;
        } catch (RuntimeException notJson) {
            // the plain exception carries the body verbatim
        }
        String type = text(error, "type");
        String text = text(error, "message");
        if (type == null || text == null) {
            return new ApiException(message, code, responseHeaders, responseBody);
        }
        try {
            switch (type) {
                case "AuthcodeInvalidError":
                    return new ApiException.AuthcodeInvalidException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.AuthcodeInvalidDetails.class));
                case "BillableAcknowledgmentNeededException":
                    return new ApiException.BillableAcknowledgmentNeededException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.BillableAcknowledgmentNeededDetails.class));
                case "ConstraintViolationException":
                    return new ApiException.ConstraintViolationException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.ConstraintViolationDetails.class));
                case "ContactUpdateValidationError":
                    return new ApiException.ContactUpdateValidationException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.ContactUpdateValidationDetails.class));
                case "DepositTooSmallException":
                    return new ApiException.DepositTooSmallException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.DepositTooSmallDetails.class));
                case "DnsConfigurationException":
                    return new ApiException.DnsConfigurationException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.DnsConfigurationDetails.class));
                case "InsufficientCreditException":
                    return new ApiException.InsufficientCreditException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.InsufficientCreditDetails.class));
                case "InternalSRSError":
                    return new ApiException.InternalSRSException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.InternalSRSDetails.class));
                case "InvalidCSRException":
                    return new ApiException.InvalidCSRException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.InvalidCSRDetails.class));
                case "InvalidMessage":
                    return new ApiException.InvalidMessageException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.InvalidMessage.class));
                case "NoContractException":
                    return new ApiException.NoContractException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.NoContractDetails.class));
                case "ObjectDoesNotExist":
                    return new ApiException.ObjectDoesNotExistException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.ObjectDoesNotExist.class));
                case "ObjectExists":
                    return new ApiException.ObjectExistsException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.ObjectExists.class));
                case "ObjectStatusProhibitsOperation":
                    return new ApiException.ObjectStatusProhibitsOperationException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.ObjectStatusProhibitsOperation.class));
                case "ProcessError":
                    return new ApiException.ProcessException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.ProcessDetails.class));
                case "ProcessStatusProhibitsResume":
                    return new ApiException.ProcessStatusProhibitsResumeException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.ProcessStatusProhibitsResume.class));
                case "ProviderConnectionError":
                    return new ApiException.ProviderConnectionException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.ProviderConnectionDetails.class));
                case "ProviderUnavailable":
                    return new ApiException.ProviderUnavailableException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.ProviderUnavailable.class));
                case "UnrecognizedPropertyException":
                    return new ApiException.UnrecognizedPropertyException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.UnrecognizedPropertyDetails.class));
                case "UnsupportedTld":
                    return new ApiException.UnsupportedTldException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.UnsupportedTld.class));
                case "ValidationError":
                    return new ApiException.ValidationException(message, code, responseHeaders, responseBody,
                            JSON.getGson().fromJson(error, com.realtimeregister.model.ValidationDetails.class));
                default:
                    break;
            }
        } catch (RuntimeException notItsShape) {
            // the body names a type it does not have the shape of: read as the base below
        }
        return new ApiException(message, code, responseHeaders, responseBody,
                new com.realtimeregister.model.SrsError().type(type).message(text));
    }

    private static String text(JsonObject object, String name) {
        JsonElement value = object == null ? null : object.get(name);
        return value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isString() ? value.getAsString() : null;
    }

    /**
     * Decodes the base64 a {@code format: byte} response carries (the certificate download)
     * into the bytes it encodes. Strict: standard base64 with its padding, whitespace and
     * line breaks anywhere ignored, anything else refused. Byte for byte, never through a
     * text decoding, so a zip or any other binary content arrives intact.
     *
     * @throws IllegalArgumentException when the content is not base64
     */
    static byte[] decodeBase64(byte[] encoded) {
        byte[] compact = new byte[encoded.length];
        int length = 0;
        for (byte b : encoded) {
            if (b != ' ' && b != '\t' && b != '\r' && b != '\n') {
                compact[length++] = b;
            }
        }
        if (length % 4 != 0) {
            throw new IllegalArgumentException("not base64: " + length + " characters, not a multiple of 4");
        }
        // the basic decoder refuses every character outside the standard alphabet
        return java.util.Base64.getDecoder().decode(java.util.Arrays.copyOf(compact, length));
    }

    /**
     * For the generated plain method of an operation that answers {@code format: byte}, not
     * for callers: the decoded body of the raw response, which keeps the wire's base64. A
     * body that is not base64 is an {@link ApiException} carrying the status, the headers
     * and that body, not garbage bytes.
     */
    static byte[] decodeBase64Body(ApiResponse<byte[]> response) throws ApiException {
        return decodeBase64Body(response.getData(), response.getStatusCode(), response.getHeaders());
    }

    private static byte[] decodeBase64Body(byte[] body, int statusCode, Map<String, List<String>> responseHeaders) throws ApiException {
        if (body == null) {
            return null;
        }
        try {
            return decodeBase64(body);
        } catch (IllegalArgumentException notBase64) {
            throw new ApiException("the response body is not the base64 the api declares (" + notBase64.getMessage() + ")",
                    notBase64, statusCode, responseHeaders, new String(body, java.nio.charset.StandardCharsets.UTF_8));
        }
    }

    /**
     * The push-fed scanner behind the streamed export: a
     * character-level state machine that tracks strings and escapes, finds the
     * "entities" key at object depth 1, and hands one parsed element (a gson
     * JsonElement, dates kept as text) to the handler per complete array element.
     * Characters retained for the final slice of an in-flight element are never
     * re-scanned (the resume offset). Without a handler it only watches for the end of
     * {@code entities}: nothing is parsed and no element is retained.
     */
    static final class EntityScanner {
        private static final String KEY = "entities";
        private final java.util.function.Consumer<Object> handler;
        private final StringBuilder builder = new StringBuilder();
        private boolean found;
        private boolean inString;
        private boolean escaped;
        private boolean done;
        private int depth;
        private int scanFrom;
        private int elementStart = -1;
        // Locating the array is its own state machine, because `entities` is only the
        // key when it is a key, at the top level. Searching the body for the text
        // "entities" in quotes - which is what this used to do - matches it wherever it
        // appears, and then streams whatever array comes next:
        // {"note": "entities", "tags": [..], "entities": [..]} and
        // {"meta": {"entities": [..]}, "entities": [..]} both yielded the decoy.
        private int prePos;
        private boolean preInString;
        private boolean preEscaped;
        private int preDepth;
        private int preStringStart = -1;
        private int preState; // 0 scanning, 1 read the key (want ':'), 2 read ':' (want '[')

        EntityScanner(java.util.function.Consumer<Object> handler) {
            this.handler = handler;
        }

        /**
         * Whether the {@code ]} closing {@code entities} has arrived. An export is complete
         * then and not before: a body that ends short of it was cut off, however cleanly
         * the http layer saw it end.
         */
        boolean complete() {
            return done;
        }

        private void emit(int from, int to) {
            if (handler != null) handler.accept(JsonParser.parseString(builder.substring(from, to)));
        }

        void feed(String chunk) {
            if (done) return;
            builder.append(chunk);
            if (!found) {
                while (prePos < builder.length()) {
                    char character = builder.charAt(prePos);
                    if (preInString) {
                        if (preEscaped) preEscaped = false;
                        else if (character == '\\') preEscaped = true;
                        else if (character == '"') {
                            preInString = false;
                            if (preDepth == 1 && preState == 0
                                    && builder.substring(preStringStart + 1, prePos).equals(KEY)) {
                                preState = 1;
                            }
                        }
                        prePos++;
                        continue;
                    }
                    if (preState != 0 && (character == ' ' || character == '\t'
                            || character == '\r' || character == '\n')) {
                        prePos++;
                        continue;
                    }
                    if (preState == 1) {
                        preState = character == ':' ? 2 : 0;
                        if (preState == 2) {
                            prePos++;
                            continue;
                        }
                    } else if (preState == 2) {
                        if (character == '[') {
                            found = true;
                            prePos++;
                            break;
                        }
                        preState = 0;
                    }
                    if (character == '"') {
                        preInString = true;
                        preStringStart = prePos;
                    } else if (character == '{' || character == '[') {
                        preDepth++;
                    } else if (character == '}' || character == ']') {
                        preDepth--;
                    }
                    prePos++;
                }
                if (!found) {
                    // nothing behind the scan is needed again, except a string it is
                    // still inside - that one has to stay whole to be compared
                    int keep = preInString ? preStringStart : prePos;
                    if (keep > 0) {
                        builder.delete(0, keep);
                        prePos -= keep;
                        if (preInString) preStringStart -= keep;
                    }
                    return;
                }
                builder.delete(0, prePos);
                prePos = 0;
                scanFrom = 0;
            }
            int position = scanFrom;
            while (position < builder.length()) {
                char character = builder.charAt(position);
                if (inString) {
                    if (escaped) escaped = false;
                    else if (character == '\\') escaped = true;
                    else if (character == '"') inString = false;
                } else if (character == '"') {
                    inString = true;
                    if (depth == 0 && elementStart < 0) elementStart = position;
                } else if (character == '{' || character == '[') {
                    if (depth == 0 && elementStart < 0) elementStart = position;
                    depth++;
                } else if (character == '}' || character == ']') {
                    if (depth == 0) {
                        if (elementStart >= 0) emit(elementStart, position);
                        done = true;
                        return;
                    }
                    depth--;
                    if (depth == 0) {
                        emit(elementStart, position + 1);
                        elementStart = -1;
                    }
                } else if (depth == 0 && character == ',') {
                    if (elementStart >= 0) {
                        emit(elementStart, position);
                        elementStart = -1;
                    }
                } else if (depth == 0 && elementStart < 0 && character != ' ' && character != '\t' && character != '\r' && character != '\n') {
                    elementStart = position; // a bare scalar element (number, true, null)
                }
                position++;
            }
            // retain an element in flight for the final slice, never re-scan it; without a
            // handler there is no slice to take, so nothing is retained
            if (elementStart >= 0 && handler != null) {
                builder.delete(0, elementStart);
            } else {
                builder.setLength(0);
            }
            if (elementStart >= 0) elementStart = 0;
            scanFrom = builder.length();
        }
    }
}
