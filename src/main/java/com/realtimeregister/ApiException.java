/*
 * Realtime Register API client, for version 2.18.0 of the api.
 * Generated from the api's description: a change belongs there, not here.
 */


package com.realtimeregister;

import java.util.Map;
import java.util.List;
import org.jspecify.annotations.Nullable;


/**
 * A failed call: the status, headers and body of the answer the api gave, or the cause
 * when there was none ({@link TransportException}).
 *
 * <p>Unchecked, so it reaches the caller unchanged from a lazy iterator, a stream and a
 * {@code CompletableFuture} alike; every operation still declares it.
 *
 * <p>An error body the api sends is an {@code SrsError}, discriminated by its {@code type},
 * and it is read on any status: a type this client knows throws as that type's own
 * subclass, nested here - {@code ObjectExistsException}, {@code ValidationException},
 * {@code ProviderUnavailableException} - whose {@code getModel()} is the type's model.
 * Catch one by name, and {@code ApiException} for everything else:
 *
 * <pre>{@code
 * import com.realtimeregister.ApiException;
 * import com.realtimeregister.ApiException.ObjectExistsException;
 *
 * try {
 *     client.domains().createDomain("example.com", command);
 * } catch (ObjectExistsException error) {
 *     ObjectExists exists = error.getModel();
 * } catch (ApiException error) {
 *     SrsError body = error.getModel(); // null when the answer had no SrsError body
 * }
 * }</pre>
 *
 * <p>A type the client does not know yet throws as a plain {@code ApiException}, its
 * {@link #getModel()} the {@code SrsError} with the type and message the api sent.
 */
@SuppressWarnings("serial")

public class ApiException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private int code = 0;
    private @Nullable Map<String, List<String>> responseHeaders = null;
    private @Nullable String responseBody = null;
    private com.realtimeregister.model.@Nullable SrsError model = null;

    /**
     * <p>Constructor for ApiException.</p>
     *
     * @param throwable a {@link java.lang.Throwable} object
     */
    ApiException(Throwable throwable) {
        super(throwable);
    }

    /**
     * <p>Constructor for ApiException.</p>
     *
     * @param message the error message
     */
    ApiException(String message) {
        super(message);
    }

    /**
     * <p>Constructor for ApiException.</p>
     *
     * @param message the error message
     * @param throwable a {@link java.lang.Throwable} object
     * @param code HTTP status code
     * @param responseHeaders a {@link java.util.Map} of HTTP response headers
     * @param responseBody the response body
     */
    ApiException(String message, Throwable throwable, int code, Map<String, List<String>> responseHeaders, String responseBody) {
        super(message, throwable);
        this.code = code;
        this.responseHeaders = responseHeaders;
        this.responseBody = responseBody;
    }

    /**
     * <p>Constructor for ApiException.</p>
     *
     * @param message the error message
     * @param code HTTP status code
     * @param responseHeaders a {@link java.util.Map} of HTTP response headers
     * @param responseBody the response body
     */
    ApiException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody) {
        this(message, (Throwable) null, code, responseHeaders, responseBody);
    }

    /**
     * An error answer whose body reads as the api's {@code SrsError}.
     *
     * @param message the error message
     * @param code HTTP status code
     * @param responseHeaders a {@link java.util.Map} of HTTP response headers
     * @param responseBody the response body
     * @param model the body, read as the error model its {@code type} names
     */
    ApiException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.SrsError model) {
        this(message, (Throwable) null, code, responseHeaders, responseBody);
        this.model = model;
    }

    /**
     * <p>Constructor for ApiException.</p>
     *
     * @param message the error message
     * @param throwable a {@link java.lang.Throwable} object
     * @param code HTTP status code
     * @param responseHeaders a {@link java.util.Map} of HTTP response headers
     */
    ApiException(String message, Throwable throwable, int code, Map<String, List<String>> responseHeaders) {
        this(message, throwable, code, responseHeaders, null);
    }

    /**
     * Get the HTTP status code.
     *
     * @return HTTP status code
     */
    public int getCode() {
        return code;
    }

    /**
     * Get the HTTP response headers: null when there was no answer at all.
     *
     * @return A map of list of string, or null
     */
    public @Nullable Map<String, List<String>> getResponseHeaders() {
        return responseHeaders;
    }

    /**
     * Get the HTTP response body: null when there was no answer at all, or no body to read.
     *
     * @return Response body in the form of string, or null
     */
    public @Nullable String getResponseBody() {
        return responseBody;
    }

    /**
     * The {@code X-Process-Id} of the failed response: the process to quote to support
     * and to look up with {@code GET /processes/{processId}}. Read off the headers of
     * every error, whatever the status or the operation - whether a failure carries one
     * depends on how far into the api the request got before it failed, not on the
     * status code. Null when the response carried none (the api failed before it created
     * a process) or when there was no response at all.
     *
     * @return the process id, or null
     */
    public @Nullable Long getProcessId() {
        return ProcessResponse.processIdOf(responseHeaders);
    }

    /**
     * One line that says what went wrong: the status, then the error type and the message
     * the api sent - {@code 400 ObjectExists: Domain already exists}. Without an
     * {@code SrsError} body it is the status and what the client knows about it; without an
     * answer at all, the cause's own message. The body and the headers are on
     * {@link #getResponseBody()} and {@link #getResponseHeaders()}, not in here.
     *
     * @return the message; null only when there was no answer and the cause had no message
     */
    @Override
    public @Nullable String getMessage() {
        String own = super.getMessage();
        if (code == 0) {
            return own;
        }
        StringBuilder line = new StringBuilder().append(code);
        if (model != null && model.getType() != null) {
            line.append(' ').append(model.getType());
            if (model.getMessage() != null && !model.getMessage().isEmpty()) {
                line.append(": ").append(model.getMessage());
            }
        } else if (own != null && !own.isEmpty()) {
            line.append(' ').append(own);
        }
        return line.toString();
    }

    /**
     * The error body the api sent, read as its {@code SrsError}: {@code getType()} and
     * {@code getMessage()} always, and on a subclass below the type's own model with its
     * own fields. Null when the answer carried no {@code SrsError} body - none at all (a
     * 401, 403, 404 or 429), one that is not json, or no answer.
     *
     * @return the error model, or null
     */
    public com.realtimeregister.model.@Nullable SrsError getModel() {
        return model;
    }

    /**
     * A {@code AuthcodeInvalidError} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.AuthcodeInvalidDetails} the api sent.
     */
    public static class AuthcodeInvalidException extends ApiException {
        private static final long serialVersionUID = 1L;

        public AuthcodeInvalidException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.AuthcodeInvalidDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.AuthcodeInvalidDetails getModel() {
            return (com.realtimeregister.model.AuthcodeInvalidDetails) super.getModel();
        }
    }

    /**
     * A {@code BillableAcknowledgmentNeededException} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.BillableAcknowledgmentNeededDetails} the api sent.
     */
    public static class BillableAcknowledgmentNeededException extends ApiException {
        private static final long serialVersionUID = 1L;

        public BillableAcknowledgmentNeededException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.BillableAcknowledgmentNeededDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.BillableAcknowledgmentNeededDetails getModel() {
            return (com.realtimeregister.model.BillableAcknowledgmentNeededDetails) super.getModel();
        }
    }

    /**
     * A {@code ConstraintViolationException} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.ConstraintViolationDetails} the api sent.
     */
    public static class ConstraintViolationException extends ApiException {
        private static final long serialVersionUID = 1L;

        public ConstraintViolationException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.ConstraintViolationDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.ConstraintViolationDetails getModel() {
            return (com.realtimeregister.model.ConstraintViolationDetails) super.getModel();
        }
    }

    /**
     * A {@code ContactUpdateValidationError} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.ContactUpdateValidationDetails} the api sent.
     */
    public static class ContactUpdateValidationException extends ApiException {
        private static final long serialVersionUID = 1L;

        public ContactUpdateValidationException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.ContactUpdateValidationDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.ContactUpdateValidationDetails getModel() {
            return (com.realtimeregister.model.ContactUpdateValidationDetails) super.getModel();
        }
    }

    /**
     * A {@code DepositTooSmallException} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.DepositTooSmallDetails} the api sent.
     */
    public static class DepositTooSmallException extends ApiException {
        private static final long serialVersionUID = 1L;

        public DepositTooSmallException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.DepositTooSmallDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.DepositTooSmallDetails getModel() {
            return (com.realtimeregister.model.DepositTooSmallDetails) super.getModel();
        }
    }

    /**
     * A {@code DnsConfigurationException} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.DnsConfigurationDetails} the api sent.
     */
    public static class DnsConfigurationException extends ApiException {
        private static final long serialVersionUID = 1L;

        public DnsConfigurationException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.DnsConfigurationDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.DnsConfigurationDetails getModel() {
            return (com.realtimeregister.model.DnsConfigurationDetails) super.getModel();
        }
    }

    /**
     * A {@code InsufficientCreditException} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.InsufficientCreditDetails} the api sent.
     */
    public static class InsufficientCreditException extends ApiException {
        private static final long serialVersionUID = 1L;

        public InsufficientCreditException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.InsufficientCreditDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.InsufficientCreditDetails getModel() {
            return (com.realtimeregister.model.InsufficientCreditDetails) super.getModel();
        }
    }

    /**
     * A {@code InternalSRSError} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.InternalSRSDetails} the api sent.
     */
    public static class InternalSRSException extends ApiException {
        private static final long serialVersionUID = 1L;

        public InternalSRSException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.InternalSRSDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.InternalSRSDetails getModel() {
            return (com.realtimeregister.model.InternalSRSDetails) super.getModel();
        }
    }

    /**
     * A {@code InvalidCSRException} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.InvalidCSRDetails} the api sent.
     */
    public static class InvalidCSRException extends ApiException {
        private static final long serialVersionUID = 1L;

        public InvalidCSRException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.InvalidCSRDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.InvalidCSRDetails getModel() {
            return (com.realtimeregister.model.InvalidCSRDetails) super.getModel();
        }
    }

    /**
     * A {@code InvalidMessage} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.InvalidMessage} the api sent.
     */
    public static class InvalidMessageException extends ApiException {
        private static final long serialVersionUID = 1L;

        public InvalidMessageException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.InvalidMessage model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.InvalidMessage getModel() {
            return (com.realtimeregister.model.InvalidMessage) super.getModel();
        }
    }

    /**
     * A {@code NoContractException} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.NoContractDetails} the api sent.
     */
    public static class NoContractException extends ApiException {
        private static final long serialVersionUID = 1L;

        public NoContractException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.NoContractDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.NoContractDetails getModel() {
            return (com.realtimeregister.model.NoContractDetails) super.getModel();
        }
    }

    /**
     * A {@code ObjectDoesNotExist} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.ObjectDoesNotExist} the api sent.
     */
    public static class ObjectDoesNotExistException extends ApiException {
        private static final long serialVersionUID = 1L;

        public ObjectDoesNotExistException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.ObjectDoesNotExist model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.ObjectDoesNotExist getModel() {
            return (com.realtimeregister.model.ObjectDoesNotExist) super.getModel();
        }
    }

    /**
     * A {@code ObjectExists} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.ObjectExists} the api sent.
     */
    public static class ObjectExistsException extends ApiException {
        private static final long serialVersionUID = 1L;

        public ObjectExistsException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.ObjectExists model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.ObjectExists getModel() {
            return (com.realtimeregister.model.ObjectExists) super.getModel();
        }
    }

    /**
     * A {@code ObjectStatusProhibitsOperation} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.ObjectStatusProhibitsOperation} the api sent.
     */
    public static class ObjectStatusProhibitsOperationException extends ApiException {
        private static final long serialVersionUID = 1L;

        public ObjectStatusProhibitsOperationException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.ObjectStatusProhibitsOperation model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.ObjectStatusProhibitsOperation getModel() {
            return (com.realtimeregister.model.ObjectStatusProhibitsOperation) super.getModel();
        }
    }

    /**
     * A {@code ProcessError} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.ProcessDetails} the api sent.
     */
    public static class ProcessException extends ApiException {
        private static final long serialVersionUID = 1L;

        public ProcessException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.ProcessDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.ProcessDetails getModel() {
            return (com.realtimeregister.model.ProcessDetails) super.getModel();
        }
    }

    /**
     * A {@code ProcessStatusProhibitsResume} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.ProcessStatusProhibitsResume} the api sent.
     */
    public static class ProcessStatusProhibitsResumeException extends ApiException {
        private static final long serialVersionUID = 1L;

        public ProcessStatusProhibitsResumeException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.ProcessStatusProhibitsResume model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.ProcessStatusProhibitsResume getModel() {
            return (com.realtimeregister.model.ProcessStatusProhibitsResume) super.getModel();
        }
    }

    /**
     * A {@code ProviderConnectionError} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.ProviderConnectionDetails} the api sent.
     */
    public static class ProviderConnectionException extends ApiException {
        private static final long serialVersionUID = 1L;

        public ProviderConnectionException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.ProviderConnectionDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.ProviderConnectionDetails getModel() {
            return (com.realtimeregister.model.ProviderConnectionDetails) super.getModel();
        }
    }

    /**
     * A {@code ProviderUnavailable} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.ProviderUnavailable} the api sent.
     */
    public static class ProviderUnavailableException extends ApiException {
        private static final long serialVersionUID = 1L;

        public ProviderUnavailableException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.ProviderUnavailable model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.ProviderUnavailable getModel() {
            return (com.realtimeregister.model.ProviderUnavailable) super.getModel();
        }
    }

    /**
     * A {@code UnrecognizedPropertyException} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.UnrecognizedPropertyDetails} the api sent.
     */
    public static class UnrecognizedPropertyException extends ApiException {
        private static final long serialVersionUID = 1L;

        public UnrecognizedPropertyException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.UnrecognizedPropertyDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.UnrecognizedPropertyDetails getModel() {
            return (com.realtimeregister.model.UnrecognizedPropertyDetails) super.getModel();
        }
    }

    /**
     * A {@code UnsupportedTld} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.UnsupportedTld} the api sent.
     */
    public static class UnsupportedTldException extends ApiException {
        private static final long serialVersionUID = 1L;

        public UnsupportedTldException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.UnsupportedTld model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.UnsupportedTld getModel() {
            return (com.realtimeregister.model.UnsupportedTld) super.getModel();
        }
    }

    /**
     * A {@code ValidationError} error, on whatever status it came: {@link #getModel()} is the
     * {@link com.realtimeregister.model.ValidationDetails} the api sent.
     */
    public static class ValidationException extends ApiException {
        private static final long serialVersionUID = 1L;

        public ValidationException(String message, int code, Map<String, List<String>> responseHeaders, String responseBody, com.realtimeregister.model.ValidationDetails model) {
            super(message, code, responseHeaders, responseBody, model);
        }

        @Override
        public com.realtimeregister.model.ValidationDetails getModel() {
            return (com.realtimeregister.model.ValidationDetails) super.getModel();
        }
    }

    /**
     * HTTP 429: the command was not run, because the customer's concurrent command limit was
     * reached - as many of its commands were already running as the limit allows, and the
     * queue that waits for one of them to finish was full too.
     *
     * <p>Nothing was done ({@link #getProcessId()} is null: no process was created), so it is
     * safe to send the same call again once a running command finishes. The api sends no body
     * and no {@code Retry-After} with it, and the client does not resend on its own. Thrown
     * for the status alone, on any method and whatever the body; the code, headers and body
     * are there as on any {@link ApiException}.
     */
    public static class TooManyRequestsException extends ApiException {
        private static final long serialVersionUID = 1L;

        public TooManyRequestsException(String message, int code, Map<String, List<String>> responseHeaders, @Nullable String responseBody, com.realtimeregister.model.@Nullable SrsError model) {
            super(message, code, responseHeaders, responseBody, model);
        }
    }

    /**
     * No answer at all: the connection was refused or reset, a name did not resolve, the TLS
     * handshake failed or a deadline ran out. {@link #getCode()} is 0, which is no HTTP
     * status, and {@link #getCause()} is the transport's own error.
     */
    public static class TransportException extends ApiException {
        private static final long serialVersionUID = 1L;

        public TransportException(Throwable cause) {
            super(cause.getMessage(), cause, 0, null);
        }
    }
}
