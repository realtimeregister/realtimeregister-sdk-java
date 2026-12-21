/*
 * Realtime Register API client, for version 2.18.0 of the api.
 * Generated from the api's description: a change belongs there, not here.
 */


package com.realtimeregister;

import com.realtimeregister.ApiClient;
import com.realtimeregister.ApiException;
import com.realtimeregister.ApiResponse;
import com.realtimeregister.Pair;

import com.google.gson.reflect.TypeToken;

import com.realtimeregister.model.CheckDomainResponse;
import com.realtimeregister.model.CreateDomainCommand;
import com.realtimeregister.model.CreateDomainResponse;
import com.realtimeregister.model.DnsZone;
import com.realtimeregister.model.Domain;
import com.realtimeregister.model.DomainInfo;
import com.realtimeregister.model.DomainResponse;
import com.realtimeregister.model.DomainsList;
import com.realtimeregister.model.IncomingTransferDomainCommand;
import com.realtimeregister.model.InternalSRSDetails;
import com.realtimeregister.model.ProviderUnavailable;
import com.realtimeregister.model.PushTransferDomainCommand;
import com.realtimeregister.model.RecursiveType;
import com.realtimeregister.model.RenewDomainCommand;
import com.realtimeregister.model.RestoreDomainCommand;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.TransferAction;
import com.realtimeregister.model.TransferDomainResponse;
import com.realtimeregister.model.UpdateDomainCommand;
import com.realtimeregister.model.UpdateZoneCommand;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Domains operations: {@code client.domains()} of a {@link RealtimeRegisterClient}.
 */
public final class DomainsApi {
    private final ApiClient localVarApiClient;

    DomainsApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for authorizeDomainTransfer
     * @param domainName The domain name (required)
     * @param processId Process ID of the transfer (required)
     * @param action The action (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/authorizeDomainTransfer/">API reference</a>
     */
    private okhttp3.Call authorizeDomainTransferCall(String domainName, Long processId, TransferAction action) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return authorizeDomainTransferCallWithSelection(null, domainName, processId, action);
    }

    private okhttp3.Call authorizeDomainTransferCallWithSelection(String rtrFields, String domainName, Long processId, TransferAction action) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (processId == null) {
            throw new IllegalArgumentException("processId is required");
        }
        if (action == null) {
            throw new IllegalArgumentException("action is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/domains/{domainName}/transfer/{processId}/{action}"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()))
            .replace("{" + "processId" + "}", localVarApiClient.pathSegment("processId", processId.toString()))
            .replace("{" + "action" + "}", localVarApiClient.pathSegment("action", action.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, processId, action, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Transfer authorization
     * Used to approve or reject a domain transfer
     * @param domainName The domain name (required)
     * @param processId Process ID of the transfer (required)
     * @param action The action (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/authorizeDomainTransfer/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> authorizeDomainTransfer(String domainName, Long processId, TransferAction action) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(authorizeDomainTransferWithHttpInfo(domainName, processId, action));
    }

    /**
     * Transfer authorization
     * Used to approve or reject a domain transfer
     * @param domainName The domain name (required)
     * @param processId Process ID of the transfer (required)
     * @param action The action (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/authorizeDomainTransfer/">API reference</a>
     */
    public ApiResponse<Void> authorizeDomainTransferWithHttpInfo(String domainName, Long processId, TransferAction action) throws ApiException {
        okhttp3.Call localVarCall = authorizeDomainTransferCall(domainName, processId, action);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Transfer authorization, without blocking: what {@link #authorizeDomainTransfer} returns, once the api answered.
     * Used to approve or reject a domain transfer
     * @param domainName The domain name (required)
     * @param processId Process ID of the transfer (required)
     * @param action The action (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} authorizeDomainTransfer would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/authorizeDomainTransfer/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> authorizeDomainTransferAsync(String domainName, Long processId, TransferAction action) throws ApiException {
        okhttp3.Call localVarCall = authorizeDomainTransferCall(domainName, processId, action);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for checkDomain
     * @param domainName The domain name (required)
     * @param languageCode For IDN domains, the TLD specific language code for the domain name (optional)
     * @param renewPrice If true, for available premium domains include a renewal price alongside the acquisition price (optional)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/checkDomain/">API reference</a>
     */
    private okhttp3.Call checkDomainCall(String domainName, @Nullable String languageCode, @Nullable Boolean renewPrice) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return checkDomainCallWithSelection(null, domainName, languageCode, renewPrice);
    }

    private okhttp3.Call checkDomainCallWithSelection(String rtrFields, String domainName, @Nullable String languageCode, @Nullable Boolean renewPrice) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/domains/{domainName}/check"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        if (languageCode != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("languageCode", languageCode));
        }

        if (renewPrice != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("renewPrice", renewPrice));
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, languageCode, renewPrice, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Check Domain Availability
     * Used to check availability of a domain name
     * @param domainName The domain name (required)
     * @param languageCode For IDN domains, the TLD specific language code for the domain name (optional)
     * @param renewPrice If true, for available premium domains include a renewal price alongside the acquisition price (optional)
     * @return CheckDomainResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/checkDomain/">API reference</a>
     */
    public CheckDomainResponse checkDomain(String domainName, @Nullable String languageCode, @Nullable Boolean renewPrice) throws ApiException {
        ApiResponse<CheckDomainResponse> localVarResp = checkDomainWithHttpInfo(domainName, languageCode, renewPrice);
        return localVarResp.getData();
    }

    /**
     * Check Domain Availability
     * Used to check availability of a domain name
     * @param domainName The domain name (required)
     * @param languageCode For IDN domains, the TLD specific language code for the domain name (optional)
     * @param renewPrice If true, for available premium domains include a renewal price alongside the acquisition price (optional)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/checkDomain/">API reference</a>
     */
    public ApiResponse<CheckDomainResponse> checkDomainWithHttpInfo(String domainName, @Nullable String languageCode, @Nullable Boolean renewPrice) throws ApiException {
        okhttp3.Call localVarCall = checkDomainCall(domainName, languageCode, renewPrice);
        Type localVarReturnType = new TypeToken<CheckDomainResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Check Domain Availability, without blocking: what {@link #checkDomain} returns, once the api answered.
     * Used to check availability of a domain name
     * @param domainName The domain name (required)
     * @param languageCode For IDN domains, the TLD specific language code for the domain name (optional)
     * @param renewPrice If true, for available premium domains include a renewal price alongside the acquisition price (optional)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} checkDomain would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/checkDomain/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<CheckDomainResponse> checkDomainAsync(String domainName, @Nullable String languageCode, @Nullable Boolean renewPrice) throws ApiException {
        okhttp3.Call localVarCall = checkDomainCall(domainName, languageCode, renewPrice);
        Type localVarReturnType = new TypeToken<CheckDomainResponse>(){}.getType();
        return localVarApiClient.<CheckDomainResponse, CheckDomainResponse>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for createDomain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/createDomain/">API reference</a>
     */
    private okhttp3.Call createDomainCall(String domainName, CreateDomainCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return createDomainCallWithSelection(null, domainName, command);
    }

    private okhttp3.Call createDomainCallWithSelection(String rtrFields, String domainName, CreateDomainCommand command) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        // this command carries the customer in its body; fill in the client's when the
        // caller left it unset, and never overwrite - or demand a client-level customer
        // for - one they set themselves. Filled into the json the request is sent as, never
        // into the caller's command: one reused through a client for another customer must
        // not carry this one's
        if (command != null && command.getCustomer() == null) {
            com.google.gson.JsonObject filled = com.realtimeregister.JSON.serializeToTree(command).getAsJsonObject();
            filled.addProperty("customer", localVarApiClient.requireCustomer());
            localVarPostBody = filled;
        }
        String localVarPath = "/domains/{domainName}"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Create Domain
     * Used to register a new domain name <p>For more information about DNS zone operations and the interactions with domains see our <a href="https://kb.realtimeregister.com/article/355-dns-zones">Knowledge Base</a>.
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the CreateDomainResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/createDomain/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<CreateDomainResponse> createDomain(String domainName, CreateDomainCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(createDomainWithHttpInfo(domainName, command));
    }

    /**
     * Create Domain
     * Used to register a new domain name <p>For more information about DNS zone operations and the interactions with domains see our <a href="https://kb.realtimeregister.com/article/355-dns-zones">Knowledge Base</a>.
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/createDomain/">API reference</a>
     */
    public ApiResponse<CreateDomainResponse> createDomainWithHttpInfo(String domainName, CreateDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = createDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<CreateDomainResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create Domain, without blocking: what {@link #createDomain} returns, once the api answered.
     * Used to register a new domain name <p>For more information about DNS zone operations and the interactions with domains see our <a href="https://kb.realtimeregister.com/article/355-dns-zones">Knowledge Base</a>.
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} createDomain would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/createDomain/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<CreateDomainResponse>> createDomainAsync(String domainName, CreateDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = createDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<CreateDomainResponse>(){}.getType();
        return localVarApiClient.<CreateDomainResponse, com.realtimeregister.ProcessResponse<CreateDomainResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What createDomain would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/createDomain/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse createDomainAsQuote(String domainName, CreateDomainCommand command) throws ApiException {
        return createDomainAsQuoteWithHttpInfo(domainName, command).getData();
    }

    /**
     * {@link #createDomainAsQuote}, with the status and the headers of the answer.
     *
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> createDomainAsQuoteWithHttpInfo(String domainName, CreateDomainCommand command) throws ApiException {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        // this command carries the customer in its body; fill in the client's when the
        // caller left it unset, and never overwrite - or demand a client-level customer
        // for - one they set themselves. Filled into the json the request is sent as, never
        // into the caller's command: one reused through a client for another customer must
        // not carry this one's
        if (command != null && command.getCustomer() == null) {
            com.google.gson.JsonObject filled = com.realtimeregister.JSON.serializeToTree(command).getAsJsonObject();
            filled.addProperty("customer", localVarApiClient.requireCustomer());
            localVarPostBody = filled;
        }
        String localVarPath = "/domains/{domainName}"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for deleteDomain
     * @param domainName The domain name (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/deleteDomain/">API reference</a>
     */
    private okhttp3.Call deleteDomainCall(String domainName) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return deleteDomainCallWithSelection(null, domainName);
    }

    private okhttp3.Call deleteDomainCallWithSelection(String rtrFields, String domainName) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/domains/{domainName}"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "DELETE", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Delete Domain
     * Used to delete a domain
     * @param domainName The domain name (required)
     * @return the command's process: {@code getResult()} is the DomainResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/deleteDomain/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<DomainResponse> deleteDomain(String domainName) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(deleteDomainWithHttpInfo(domainName));
    }

    /**
     * Delete Domain
     * Used to delete a domain
     * @param domainName The domain name (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/deleteDomain/">API reference</a>
     */
    public ApiResponse<DomainResponse> deleteDomainWithHttpInfo(String domainName) throws ApiException {
        okhttp3.Call localVarCall = deleteDomainCall(domainName);
        Type localVarReturnType = new TypeToken<DomainResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Delete Domain, without blocking: what {@link #deleteDomain} returns, once the api answered.
     * Used to delete a domain
     * @param domainName The domain name (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} deleteDomain would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/deleteDomain/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<DomainResponse>> deleteDomainAsync(String domainName) throws ApiException {
        okhttp3.Call localVarCall = deleteDomainCall(domainName);
        Type localVarReturnType = new TypeToken<DomainResponse>(){}.getType();
        return localVarApiClient.<DomainResponse, com.realtimeregister.ProcessResponse<DomainResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for getDomain
     * @param domainName The domain name (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomain/">API reference</a>
     */
    private okhttp3.Call getDomainCall(String domainName) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getDomainCallWithSelection(null, domainName);
    }

    private okhttp3.Call getDomainCallWithSelection(String rtrFields, String domainName) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/domains/{domainName}"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get domain
     * The response fields marked with <i>Gateway</i> are only available on gateway accounts and only for users with the <code>VIEW_REGISTRY_ACCOUNT</code> permission.
     * @param domainName The domain name (required)
     * @return Domain
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomain/">API reference</a>
     */
    public Domain getDomain(String domainName) throws ApiException {
        ApiResponse<Domain> localVarResp = getDomainWithHttpInfo(domainName);
        return localVarResp.getData();
    }

    /**
     * Get domain
     * The response fields marked with <i>Gateway</i> are only available on gateway accounts and only for users with the <code>VIEW_REGISTRY_ACCOUNT</code> permission.
     * @param domainName The domain name (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomain/">API reference</a>
     */
    public ApiResponse<Domain> getDomainWithHttpInfo(String domainName) throws ApiException {
        okhttp3.Call localVarCall = getDomainCall(domainName);
        Type localVarReturnType = new TypeToken<Domain>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get domain, without blocking: what {@link #getDomain} returns, once the api answered.
     * The response fields marked with <i>Gateway</i> are only available on gateway accounts and only for users with the <code>VIEW_REGISTRY_ACCOUNT</code> permission.
     * @param domainName The domain name (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getDomain would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomain/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<Domain> getDomainAsync(String domainName) throws ApiException {
        okhttp3.Call localVarCall = getDomainCall(domainName);
        Type localVarReturnType = new TypeToken<Domain>(){}.getType();
        return localVarApiClient.<Domain, Domain>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getDomain with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseDomain} is Domain with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getDomain for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomain/">API reference</a>
     */
    public com.realtimeregister.model.SparseDomain getDomainSparse(String domainName, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DomainFields>> fields) throws ApiException {
        return getDomainSparseWithHttpInfo(domainName, fields).getData();
    }

    /**
     * {@link #getDomainSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getDomain for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseDomain> getDomainSparseWithHttpInfo(String domainName, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DomainFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getDomainSparse requires a fields selection; call getDomain for the whole model");
        }
        okhttp3.Call localVarCall = getDomainCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), domainName);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseDomain>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for getDomainTransferInfo
     * @param domainName The domain name (required)
     * @param processId Process ID of the transfer (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomainTransferInfo/">API reference</a>
     */
    private okhttp3.Call getDomainTransferInfoCall(String domainName, Long processId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getDomainTransferInfoCallWithSelection(null, domainName, processId);
    }

    private okhttp3.Call getDomainTransferInfoCallWithSelection(String rtrFields, String domainName, Long processId) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (processId == null) {
            throw new IllegalArgumentException("processId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/domains/{domainName}/transfer/{processId}"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()))
            .replace("{" + "processId" + "}", localVarApiClient.pathSegment("processId", processId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, processId, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get domain transfer information
     * Used to get the status of a domain transfer. Omit the process ID (use the variant of this call without it) to retrieve the most recent transfer for the domain.
     * @param domainName The domain name (required)
     * @param processId Process ID of the transfer (required)
     * @return TransferDomainResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomainTransferInfo/">API reference</a>
     */
    public TransferDomainResponse getDomainTransferInfo(String domainName, Long processId) throws ApiException {
        ApiResponse<TransferDomainResponse> localVarResp = getDomainTransferInfoWithHttpInfo(domainName, processId);
        return localVarResp.getData();
    }

    /**
     * Get domain transfer information
     * Used to get the status of a domain transfer. Omit the process ID (use the variant of this call without it) to retrieve the most recent transfer for the domain.
     * @param domainName The domain name (required)
     * @param processId Process ID of the transfer (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomainTransferInfo/">API reference</a>
     */
    public ApiResponse<TransferDomainResponse> getDomainTransferInfoWithHttpInfo(String domainName, Long processId) throws ApiException {
        okhttp3.Call localVarCall = getDomainTransferInfoCall(domainName, processId);
        Type localVarReturnType = new TypeToken<TransferDomainResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get domain transfer information, without blocking: what {@link #getDomainTransferInfo} returns, once the api answered.
     * Used to get the status of a domain transfer. Omit the process ID (use the variant of this call without it) to retrieve the most recent transfer for the domain.
     * @param domainName The domain name (required)
     * @param processId Process ID of the transfer (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getDomainTransferInfo would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomainTransferInfo/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<TransferDomainResponse> getDomainTransferInfoAsync(String domainName, Long processId) throws ApiException {
        okhttp3.Call localVarCall = getDomainTransferInfoCall(domainName, processId);
        Type localVarReturnType = new TypeToken<TransferDomainResponse>(){}.getType();
        return localVarApiClient.<TransferDomainResponse, TransferDomainResponse>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for getDomainZone
     * @param domainName The domain name (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomainZone/">API reference</a>
     */
    private okhttp3.Call getDomainZoneCall(String domainName) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getDomainZoneCallWithSelection(null, domainName);
    }

    private okhttp3.Call getDomainZoneCallWithSelection(String rtrFields, String domainName) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/domains/{domainName}/zone"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get domain DNS zone
     * Used to get the managed DNS zone of a domain, without having to look up the ID of the zone
     * @param domainName The domain name (required)
     * @return DnsZone
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomainZone/">API reference</a>
     */
    public DnsZone getDomainZone(String domainName) throws ApiException {
        ApiResponse<DnsZone> localVarResp = getDomainZoneWithHttpInfo(domainName);
        return localVarResp.getData();
    }

    /**
     * Get domain DNS zone
     * Used to get the managed DNS zone of a domain, without having to look up the ID of the zone
     * @param domainName The domain name (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomainZone/">API reference</a>
     */
    public ApiResponse<DnsZone> getDomainZoneWithHttpInfo(String domainName) throws ApiException {
        okhttp3.Call localVarCall = getDomainZoneCall(domainName);
        Type localVarReturnType = new TypeToken<DnsZone>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get domain DNS zone, without blocking: what {@link #getDomainZone} returns, once the api answered.
     * Used to get the managed DNS zone of a domain, without having to look up the ID of the zone
     * @param domainName The domain name (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getDomainZone would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getDomainZone/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<DnsZone> getDomainZoneAsync(String domainName) throws ApiException {
        okhttp3.Call localVarCall = getDomainZoneCall(domainName);
        Type localVarReturnType = new TypeToken<DnsZone>(){}.getType();
        return localVarApiClient.<DnsZone, DnsZone>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for getLatestDomainTransferInfo
     * @param domainName The domain name (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/getLatestDomainTransferInfo/">API reference</a>
     */
    private okhttp3.Call getLatestDomainTransferInfoCall(String domainName) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getLatestDomainTransferInfoCallWithSelection(null, domainName);
    }

    private okhttp3.Call getLatestDomainTransferInfoCallWithSelection(String rtrFields, String domainName) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/domains/{domainName}/transfer"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get domain transfer information
     * Used to get the status of a domain transfer. This variant returns the most recent transfer for the domain; to retrieve a specific one, use the variant that takes a process ID.
     * @param domainName The domain name (required)
     * @return TransferDomainResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getLatestDomainTransferInfo/">API reference</a>
     */
    public TransferDomainResponse getLatestDomainTransferInfo(String domainName) throws ApiException {
        ApiResponse<TransferDomainResponse> localVarResp = getLatestDomainTransferInfoWithHttpInfo(domainName);
        return localVarResp.getData();
    }

    /**
     * Get domain transfer information
     * Used to get the status of a domain transfer. This variant returns the most recent transfer for the domain; to retrieve a specific one, use the variant that takes a process ID.
     * @param domainName The domain name (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getLatestDomainTransferInfo/">API reference</a>
     */
    public ApiResponse<TransferDomainResponse> getLatestDomainTransferInfoWithHttpInfo(String domainName) throws ApiException {
        okhttp3.Call localVarCall = getLatestDomainTransferInfoCall(domainName);
        Type localVarReturnType = new TypeToken<TransferDomainResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get domain transfer information, without blocking: what {@link #getLatestDomainTransferInfo} returns, once the api answered.
     * Used to get the status of a domain transfer. This variant returns the most recent transfer for the domain; to retrieve a specific one, use the variant that takes a process ID.
     * @param domainName The domain name (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getLatestDomainTransferInfo would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/getLatestDomainTransferInfo/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<TransferDomainResponse> getLatestDomainTransferInfoAsync(String domainName) throws ApiException {
        okhttp3.Call localVarCall = getLatestDomainTransferInfoCall(domainName);
        Type localVarReturnType = new TypeToken<TransferDomainResponse>(){}.getType();
        return localVarApiClient.<TransferDomainResponse, TransferDomainResponse>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for infoDomain
     * @param domainName The domain name (required)
     * @param authcode The auth code for a domain name when checking an external domain (optional)
     * @param type The recursion type for recursive registry calls. (optional)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/infoDomain/">API reference</a>
     */
    private okhttp3.Call infoDomainCall(String domainName, @Nullable String authcode, @Nullable RecursiveType type) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return infoDomainCallWithSelection(null, domainName, authcode, type);
    }

    private okhttp3.Call infoDomainCallWithSelection(String rtrFields, String domainName, @Nullable String authcode, @Nullable RecursiveType type) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/domains/{domainName}/info"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        if (authcode != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("authcode", authcode));
        }

        if (type != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("type", type));
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, authcode, type, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Info Domain
     * Info domain call at registry of a domain name.
     * @param domainName The domain name (required)
     * @param authcode The auth code for a domain name when checking an external domain (optional)
     * @param type The recursion type for recursive registry calls. (optional)
     * @return DomainInfo
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/infoDomain/">API reference</a>
     */
    public DomainInfo infoDomain(String domainName, @Nullable String authcode, @Nullable RecursiveType type) throws ApiException {
        ApiResponse<DomainInfo> localVarResp = infoDomainWithHttpInfo(domainName, authcode, type);
        return localVarResp.getData();
    }

    /**
     * Info Domain
     * Info domain call at registry of a domain name.
     * @param domainName The domain name (required)
     * @param authcode The auth code for a domain name when checking an external domain (optional)
     * @param type The recursion type for recursive registry calls. (optional)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/infoDomain/">API reference</a>
     */
    public ApiResponse<DomainInfo> infoDomainWithHttpInfo(String domainName, @Nullable String authcode, @Nullable RecursiveType type) throws ApiException {
        okhttp3.Call localVarCall = infoDomainCall(domainName, authcode, type);
        Type localVarReturnType = new TypeToken<DomainInfo>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Info Domain, without blocking: what {@link #infoDomain} returns, once the api answered.
     * Info domain call at registry of a domain name.
     * @param domainName The domain name (required)
     * @param authcode The auth code for a domain name when checking an external domain (optional)
     * @param type The recursion type for recursive registry calls. (optional)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} infoDomain would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/infoDomain/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<DomainInfo> infoDomainAsync(String domainName, @Nullable String authcode, @Nullable RecursiveType type) throws ApiException {
        okhttp3.Call localVarCall = infoDomainCall(domainName, authcode, type);
        Type localVarReturnType = new TypeToken<DomainInfo>(){}.getType();
        return localVarApiClient.<DomainInfo, DomainInfo>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for listDomains
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/listDomains/">API reference</a>
     */
    private okhttp3.Call listDomainsCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DomainFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DomainFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listDomainsCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listDomainsCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DomainFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DomainFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/domains";

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        if (filter != null) {
            localVarQueryParams.addAll(com.realtimeregister.Filter.toPairs(filter));
        }

        if (order != null) {
            localVarQueryParams.addAll(com.realtimeregister.Filter.orderToPairs(order));
        }

        if (offset != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("offset", offset));
        }

        if (limit != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("limit", limit));
        }

        if (q != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("q", q));
        }

        if (total != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("total", total));
        }

        if (export != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("export", export));
        }

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { filter, order, offset, limit, q, total, export, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * List domains
     * The response fields marked with <i>Gateway</i> are only available on gateway accounts and only for users with the <code>VIEW_REGISTRY_ACCOUNT</code> permission. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>domainName</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>expiryDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>registrant</td><td>String</td><td>✓</td></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>autoRenew</td><td>Boolean</td><td>✓</td></tr><tr><td>childHosts</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>languageCode</td><td>String</td><td>✓</td></tr><tr><td>ns</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>publicKey</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>status</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>admin</td><td>String</td><td></td></tr><tr><td>billing</td><td>String</td><td></td></tr><tr><td>tech</td><td>String</td><td></td></tr><tr><td>dnsSec</td><td>Boolean</td><td></td></tr><tr><td>privacyProtect</td><td>Boolean</td><td></td></tr><tr><td>premium</td><td>Boolean</td><td></td></tr><tr><td>gateway</td><td>Boolean</td><td></td></tr><tr><td>tld</td><td>String</td><td>✓</td></tr><tr><td>sld</td><td>String</td><td>✓</td></tr><tr><td>autoRenewPeriod</td><td>Integer</td><td></td></tr><tr><td>registryAccount</td><td>String</td><td>✓</td></tr><tr><td>registry</td><td>String</td><td>✓</td></tr><tr><td>zone</td><td>Enum</td><td>✓</td></tr><tr><td>template</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.DomainFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return DomainsList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/listDomains/">API reference</a>
     */
    private DomainsList listDomains(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DomainFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DomainFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<DomainsList> localVarResp = listDomainsWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List domains
     * The response fields marked with <i>Gateway</i> are only available on gateway accounts and only for users with the <code>VIEW_REGISTRY_ACCOUNT</code> permission. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>domainName</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>expiryDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>registrant</td><td>String</td><td>✓</td></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>autoRenew</td><td>Boolean</td><td>✓</td></tr><tr><td>childHosts</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>languageCode</td><td>String</td><td>✓</td></tr><tr><td>ns</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>publicKey</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>status</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>admin</td><td>String</td><td></td></tr><tr><td>billing</td><td>String</td><td></td></tr><tr><td>tech</td><td>String</td><td></td></tr><tr><td>dnsSec</td><td>Boolean</td><td></td></tr><tr><td>privacyProtect</td><td>Boolean</td><td></td></tr><tr><td>premium</td><td>Boolean</td><td></td></tr><tr><td>gateway</td><td>Boolean</td><td></td></tr><tr><td>tld</td><td>String</td><td>✓</td></tr><tr><td>sld</td><td>String</td><td>✓</td></tr><tr><td>autoRenewPeriod</td><td>Integer</td><td></td></tr><tr><td>registryAccount</td><td>String</td><td>✓</td></tr><tr><td>registry</td><td>String</td><td>✓</td></tr><tr><td>zone</td><td>Enum</td><td>✓</td></tr><tr><td>template</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.DomainFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/listDomains/">API reference</a>
     */
    private ApiResponse<DomainsList> listDomainsWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DomainFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DomainFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listDomainsCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<DomainsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listDomainsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listDomains for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseDomainsList> listDomainsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DomainFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.DomainFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DomainFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listDomainsSparse requires a fields selection; call listDomains for the whole model");
        }
        okhttp3.Call localVarCall = listDomainsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseDomainsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List domains, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseDomainsList} is DomainsList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseDomainsList page = client.domains().listDomainsSparse(List.of(DomainFields.fromText("...")),
     *         DomainFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listDomains for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/listDomains/">API reference</a>
     */
    public com.realtimeregister.model.SparseDomainsList listDomainsSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DomainFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.DomainFilter> params) throws ApiException {
        return listDomainsSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listDomainsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listDomains for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseDomainsList> listDomainsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DomainFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.DomainFilter> params) throws ApiException {
        return listDomainsSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List domains: one page.
     * The response fields marked with <i>Gateway</i> are only available on gateway accounts and only for users with the <code>VIEW_REGISTRY_ACCOUNT</code> permission. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>domainName</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>expiryDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>registrant</td><td>String</td><td>✓</td></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>autoRenew</td><td>Boolean</td><td>✓</td></tr><tr><td>childHosts</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>languageCode</td><td>String</td><td>✓</td></tr><tr><td>ns</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>publicKey</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>status</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>admin</td><td>String</td><td></td></tr><tr><td>billing</td><td>String</td><td></td></tr><tr><td>tech</td><td>String</td><td></td></tr><tr><td>dnsSec</td><td>Boolean</td><td></td></tr><tr><td>privacyProtect</td><td>Boolean</td><td></td></tr><tr><td>premium</td><td>Boolean</td><td></td></tr><tr><td>gateway</td><td>Boolean</td><td></td></tr><tr><td>tld</td><td>String</td><td>✓</td></tr><tr><td>sld</td><td>String</td><td>✓</td></tr><tr><td>autoRenewPeriod</td><td>Integer</td><td></td></tr><tr><td>registryAccount</td><td>String</td><td>✓</td></tr><tr><td>registry</td><td>String</td><td>✓</td></tr><tr><td>zone</td><td>Enum</td><td>✓</td></tr><tr><td>template</td><td>String</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * DomainsList page = client.domains().listDomains(DomainFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.DomainFilter} and
     * {@code DomainFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listDomainsPages}; every record, page by page, {@code listDomainsAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/listDomains/">API reference</a>
     */
    public DomainsList listDomains(com.realtimeregister.ListingParams<com.realtimeregister.model.DomainFilter> params) throws ApiException {
        return listDomains(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listDomains}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<DomainsList> listDomainsWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.DomainFilter> params) throws ApiException {
        return listDomainsWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listDomains} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listDomains would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<DomainsList> listDomainsAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.DomainFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listDomainsCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<DomainsList>(){}.getType();
        return localVarApiClient.<DomainsList, DomainsList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listDomains matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countDomains() throws ApiException {
        return countDomains(null, null);
    }

    /**
     * How many records listDomains matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countDomains(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DomainFilter>> filter) throws ApiException {
        return countDomains(filter, null);
    }

    /**
     * How many records listDomains matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countDomains(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DomainFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listDomains(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listDomains: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listDomains, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listDomains would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportDomains}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<DomainsList> listDomainsPages(com.realtimeregister.ListingParams<com.realtimeregister.model.DomainFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<DomainsList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private DomainsList pending;

            private void advance() {
                if (finished || pending != null) return;
                DomainsList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listDomains(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
                } catch (ApiException error) {
                    finished = true;
                    throw error;
                }
                if (first) {
                    knownTotal = listing.getPagination().getTotal();
                }
                first = false;
                pending = listing;
                int count = listing.getEntities().size();
                Integer pageLimit = listing.getPagination().getLimit();
                if (count == 0 || pageLimit == null || count < pageLimit) {
                    finished = true;
                    return;
                }
                position += count;
                if (knownTotal != null && position >= knownTotal) {
                    finished = true;
                }
            }

            @Override
            public boolean hasNext() {
                advance();
                return pending != null;
            }

            @Override
            public DomainsList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                DomainsList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listDomains, page by page as the loop asks for them: the records
     * of {@link #listDomainsPages}, one after the other.
     *
     * <pre>{@code
     * for (Domain each : client.domains().listDomainsAll(DomainFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.Domain> listDomainsAll(com.realtimeregister.ListingParams<com.realtimeregister.model.DomainFilter> params) {
        final Iterable<DomainsList> pages = listDomainsPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.Domain>() {
            private final java.util.Iterator<DomainsList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.Domain> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.Domain next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listDomains to {@code sink} as it arrives, unparsed: one
     * {@code export=true} request for every matching record, the bytes exactly what the api
     * sent. For putting an export on disk or through a pipe; {@code fields} is optional here,
     * as nothing is parsed.
     *
     * @param sink where the body goes; it stays open, the caller's to close
     * @param fields the selection, or an empty list for the api's own
     * @param params the filter, order and query
     * @return the number of bytes written
     * @throws ApiException when the api answers with an error, or does not answer, or the
     *         body ends before the export does (the bytes that came stay written)
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long exportDomainsTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DomainFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.DomainFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportDomainsCall(fields, params);
        try (okhttp3.Response streamResponse = streamCall.execute()) {
            if (!streamResponse.isSuccessful()) {
                String errorBody = streamResponse.body() == null ? null : streamResponse.body().string();
                throw com.realtimeregister.Extras.typedApiException(streamResponse.message(), streamResponse.code(), streamResponse.headers().toMultimap(), errorBody);
            }
            java.io.InputStream source = streamResponse.body().byteStream();
            // watches the bytes for the `]` closing entities; it reads only ascii structure,
            // which latin-1 decodes byte for byte, so a utf-8 character split across reads is harmless
            com.realtimeregister.Extras.EntityScanner scanner = new com.realtimeregister.Extras.EntityScanner(null);
            byte[] buffer = new byte[65536];
            long written = 0;
            int read;
            while ((read = source.read(buffer)) > 0) {
                sink.write(buffer, 0, read);
                scanner.feed(new String(buffer, 0, read, java.nio.charset.StandardCharsets.ISO_8859_1));
                written += read;
            }
            if (!scanner.complete()) {
                throw new ApiException("the export of listDomains could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportDomainsCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DomainFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.DomainFilter> params) {
        String localVarPath = "/domains";
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        String selection = fields == null ? "" : com.realtimeregister.Filter.fieldsText(fields);
        if (!selection.isEmpty()) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", selection));
        }
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("export", "true"));
        localVarQueryParams.addAll(com.realtimeregister.Filter.orderToPairs(params.getOrder()));
        if (params.getQ() != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("q", params.getQ()));
        }
        // each filter condition is one query parameter, in the order given
        localVarQueryParams.addAll(com.realtimeregister.Filter.toPairs(params.getFilter()));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        // tagged as an export, so its deadline is the export's
        return localVarApiClient.buildExportCall(localVarPath, localVarQueryParams, localVarHeaderParams);
    }

    /**
     * Every record listDomains matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listDomains would throw.
     *
     * <pre>{@code
     * try (Stream<SparseDomain> records = client.domains().exportDomains(
     *         List.of(DomainFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseDomain> exportDomains(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DomainFields>> fields) {
        return exportDomains(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportDomains}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseDomain> exportDomains(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DomainFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.DomainFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportDomains requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportDomainsCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseDomain> records = new java.util.Iterator<com.realtimeregister.model.SparseDomain>() {
            private final java.util.ArrayDeque<Object> elements = new java.util.ArrayDeque<Object>();
            private final com.realtimeregister.Extras.EntityScanner scanner = new com.realtimeregister.Extras.EntityScanner(elements::add);
            private final char[] buffer = new char[65536];
            private java.io.Reader reader;
            private boolean drained;

            private void open() {
                okhttp3.Response streamResponse;
                try {
                    streamResponse = streamCall.execute();
                } catch (java.io.IOException error) {
                    drained = true;
                    throw new ApiException.TransportException(error);
                }
                opened[0] = streamResponse;
                if (!streamResponse.isSuccessful()) {
                    String errorBody = null;
                    try {
                        errorBody = streamResponse.body() == null ? null : streamResponse.body().string();
                    } catch (java.io.IOException ignored) {
                        // the status alone carries the failure
                    }
                    drained = true;
                    streamResponse.close();
                    throw com.realtimeregister.Extras.typedApiException(streamResponse.message(), streamResponse.code(), streamResponse.headers().toMultimap(), errorBody);
                }
                reader = streamResponse.body().charStream();
            }

            private void pull() {
                while (elements.isEmpty() && !drained) {
                    if (reader == null) {
                        open();
                    }
                    int read;
                    try {
                        read = reader.read(buffer, 0, buffer.length);
                    } catch (java.io.IOException error) {
                        drained = true;
                        opened[0].close();
                        throw new ApiException.TransportException(error);
                    }
                    if (read <= 0) {
                        drained = true;
                        opened[0].close();
                        if (!scanner.complete()) {
                            throw unreadable("the body ended before the `]` closing its entities: the export was cut off", null);
                        }
                        return;
                    }
                    try {
                        scanner.feed(new String(buffer, 0, read));
                    } catch (RuntimeException notJson) {
                        drained = true;
                        opened[0].close();
                        throw unreadable("a row is not json: " + notJson.getMessage(), notJson);
                    }
                }
            }

            /** An export this client could not read, as the ApiException of any unreadable 2xx. */
            private ApiException unreadable(String why, Throwable cause) {
                return new ApiException("the export of listDomains could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseDomain next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseDomain.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseDomain: " + notItsShape.getMessage(), notItsShape);
                }
            }
        };
        return java.util.stream.StreamSupport.stream(
                        java.util.Spliterators.spliteratorUnknownSize(records, java.util.Spliterator.ORDERED | java.util.Spliterator.NONNULL), false)
                .onClose(() -> {
                    if (opened[0] != null) {
                        opened[0].close();
                    } else {
                        streamCall.cancel();
                    }
                });
    }
    /**
     * Build call for pushTransferDomain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/pushTransferDomain/">API reference</a>
     */
    private okhttp3.Call pushTransferDomainCall(String domainName, PushTransferDomainCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return pushTransferDomainCallWithSelection(null, domainName, command);
    }

    private okhttp3.Call pushTransferDomainCallWithSelection(String rtrFields, String domainName, PushTransferDomainCommand command) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/domains/{domainName}/transfer/push"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Push transfer domain
     * Used to initiate a push transfer of a domain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the TransferDomainResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/pushTransferDomain/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<TransferDomainResponse> pushTransferDomain(String domainName, PushTransferDomainCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(pushTransferDomainWithHttpInfo(domainName, command));
    }

    /**
     * Push transfer domain
     * Used to initiate a push transfer of a domain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/pushTransferDomain/">API reference</a>
     */
    public ApiResponse<TransferDomainResponse> pushTransferDomainWithHttpInfo(String domainName, PushTransferDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = pushTransferDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<TransferDomainResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Push transfer domain, without blocking: what {@link #pushTransferDomain} returns, once the api answered.
     * Used to initiate a push transfer of a domain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} pushTransferDomain would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/pushTransferDomain/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<TransferDomainResponse>> pushTransferDomainAsync(String domainName, PushTransferDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = pushTransferDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<TransferDomainResponse>(){}.getType();
        return localVarApiClient.<TransferDomainResponse, com.realtimeregister.ProcessResponse<TransferDomainResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for renewDomain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/renewDomain/">API reference</a>
     */
    private okhttp3.Call renewDomainCall(String domainName, RenewDomainCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return renewDomainCallWithSelection(null, domainName, command);
    }

    private okhttp3.Call renewDomainCallWithSelection(String rtrFields, String domainName, RenewDomainCommand command) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/domains/{domainName}/renew"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Renew Domain
     * Used to renew a domain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the DomainResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/renewDomain/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<DomainResponse> renewDomain(String domainName, RenewDomainCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(renewDomainWithHttpInfo(domainName, command));
    }

    /**
     * Renew Domain
     * Used to renew a domain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/renewDomain/">API reference</a>
     */
    public ApiResponse<DomainResponse> renewDomainWithHttpInfo(String domainName, RenewDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = renewDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<DomainResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Renew Domain, without blocking: what {@link #renewDomain} returns, once the api answered.
     * Used to renew a domain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} renewDomain would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/renewDomain/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<DomainResponse>> renewDomainAsync(String domainName, RenewDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = renewDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<DomainResponse>(){}.getType();
        return localVarApiClient.<DomainResponse, com.realtimeregister.ProcessResponse<DomainResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What renewDomain would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/renewDomain/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse renewDomainAsQuote(String domainName, RenewDomainCommand command) throws ApiException {
        return renewDomainAsQuoteWithHttpInfo(domainName, command).getData();
    }

    /**
     * {@link #renewDomainAsQuote}, with the status and the headers of the answer.
     *
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> renewDomainAsQuoteWithHttpInfo(String domainName, RenewDomainCommand command) throws ApiException {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/domains/{domainName}/renew"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for restoreDomain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/restoreDomain/">API reference</a>
     */
    private okhttp3.Call restoreDomainCall(String domainName, RestoreDomainCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return restoreDomainCallWithSelection(null, domainName, command);
    }

    private okhttp3.Call restoreDomainCallWithSelection(String rtrFields, String domainName, RestoreDomainCommand command) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/domains/{domainName}/restore"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Restore Domain
     * Used to restore a domain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the DomainResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/restoreDomain/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<DomainResponse> restoreDomain(String domainName, RestoreDomainCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(restoreDomainWithHttpInfo(domainName, command));
    }

    /**
     * Restore Domain
     * Used to restore a domain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/restoreDomain/">API reference</a>
     */
    public ApiResponse<DomainResponse> restoreDomainWithHttpInfo(String domainName, RestoreDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = restoreDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<DomainResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Restore Domain, without blocking: what {@link #restoreDomain} returns, once the api answered.
     * Used to restore a domain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} restoreDomain would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/restoreDomain/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<DomainResponse>> restoreDomainAsync(String domainName, RestoreDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = restoreDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<DomainResponse>(){}.getType();
        return localVarApiClient.<DomainResponse, com.realtimeregister.ProcessResponse<DomainResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What restoreDomain would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/restoreDomain/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse restoreDomainAsQuote(String domainName, RestoreDomainCommand command) throws ApiException {
        return restoreDomainAsQuoteWithHttpInfo(domainName, command).getData();
    }

    /**
     * {@link #restoreDomainAsQuote}, with the status and the headers of the answer.
     *
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> restoreDomainAsQuoteWithHttpInfo(String domainName, RestoreDomainCommand command) throws ApiException {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/domains/{domainName}/restore"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for transferDomain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/transferDomain/">API reference</a>
     */
    private okhttp3.Call transferDomainCall(String domainName, IncomingTransferDomainCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return transferDomainCallWithSelection(null, domainName, command);
    }

    private okhttp3.Call transferDomainCallWithSelection(String rtrFields, String domainName, IncomingTransferDomainCommand command) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        // this command carries the customer in its body; fill in the client's when the
        // caller left it unset, and never overwrite - or demand a client-level customer
        // for - one they set themselves. Filled into the json the request is sent as, never
        // into the caller's command: one reused through a client for another customer must
        // not carry this one's
        if (command != null && command.getCustomer() == null) {
            com.google.gson.JsonObject filled = com.realtimeregister.JSON.serializeToTree(command).getAsJsonObject();
            filled.addProperty("customer", localVarApiClient.requireCustomer());
            localVarPostBody = filled;
        }
        String localVarPath = "/domains/{domainName}/transfer"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Transfer Domain
     * Used to transfer a domain name to your account
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the TransferDomainResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/transferDomain/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<TransferDomainResponse> transferDomain(String domainName, IncomingTransferDomainCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(transferDomainWithHttpInfo(domainName, command));
    }

    /**
     * Transfer Domain
     * Used to transfer a domain name to your account
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/transferDomain/">API reference</a>
     */
    public ApiResponse<TransferDomainResponse> transferDomainWithHttpInfo(String domainName, IncomingTransferDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = transferDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<TransferDomainResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Transfer Domain, without blocking: what {@link #transferDomain} returns, once the api answered.
     * Used to transfer a domain name to your account
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} transferDomain would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/transferDomain/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<TransferDomainResponse>> transferDomainAsync(String domainName, IncomingTransferDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = transferDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<TransferDomainResponse>(){}.getType();
        return localVarApiClient.<TransferDomainResponse, com.realtimeregister.ProcessResponse<TransferDomainResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What transferDomain would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/transferDomain/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse transferDomainAsQuote(String domainName, IncomingTransferDomainCommand command) throws ApiException {
        return transferDomainAsQuoteWithHttpInfo(domainName, command).getData();
    }

    /**
     * {@link #transferDomainAsQuote}, with the status and the headers of the answer.
     *
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> transferDomainAsQuoteWithHttpInfo(String domainName, IncomingTransferDomainCommand command) throws ApiException {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        // this command carries the customer in its body; fill in the client's when the
        // caller left it unset, and never overwrite - or demand a client-level customer
        // for - one they set themselves. Filled into the json the request is sent as, never
        // into the caller's command: one reused through a client for another customer must
        // not carry this one's
        if (command != null && command.getCustomer() == null) {
            com.google.gson.JsonObject filled = com.realtimeregister.JSON.serializeToTree(command).getAsJsonObject();
            filled.addProperty("customer", localVarApiClient.requireCustomer());
            localVarPostBody = filled;
        }
        String localVarPath = "/domains/{domainName}/transfer"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for updateDomain
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">API reference</a>
     */
    private okhttp3.Call updateDomainCall(String domainName, UpdateDomainCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateDomainCallWithSelection(null, domainName, command);
    }

    private okhttp3.Call updateDomainCallWithSelection(String rtrFields, String domainName, UpdateDomainCommand command) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/domains/{domainName}/update"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Update Domain
     * Used to update a domain name. Only specified fields are updated, to remove an optional field specify it as empty.
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the DomainResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<DomainResponse> updateDomain(String domainName, UpdateDomainCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateDomainWithHttpInfo(domainName, command));
    }

    /**
     * Update Domain
     * Used to update a domain name. Only specified fields are updated, to remove an optional field specify it as empty.
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">API reference</a>
     */
    public ApiResponse<DomainResponse> updateDomainWithHttpInfo(String domainName, UpdateDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<DomainResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Update Domain, without blocking: what {@link #updateDomain} returns, once the api answered.
     * Used to update a domain name. Only specified fields are updated, to remove an optional field specify it as empty.
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateDomain would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<DomainResponse>> updateDomainAsync(String domainName, UpdateDomainCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateDomainCall(domainName, command);
        Type localVarReturnType = new TypeToken<DomainResponse>(){}.getType();
        return localVarApiClient.<DomainResponse, com.realtimeregister.ProcessResponse<DomainResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What updateDomain would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse updateDomainAsQuote(String domainName, UpdateDomainCommand command) throws ApiException {
        return updateDomainAsQuoteWithHttpInfo(domainName, command).getData();
    }

    /**
     * {@link #updateDomainAsQuote}, with the status and the headers of the answer.
     *
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> updateDomainAsQuoteWithHttpInfo(String domainName, UpdateDomainCommand command) throws ApiException {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/domains/{domainName}/update"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for updateDomainZone
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/domains/updateDomainZone/">API reference</a>
     */
    private okhttp3.Call updateDomainZoneCall(String domainName, UpdateZoneCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateDomainZoneCallWithSelection(null, domainName, command);
    }

    private okhttp3.Call updateDomainZoneCallWithSelection(String rtrFields, String domainName, UpdateZoneCommand command) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/domains/{domainName}/zone/update"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        final String[] localVarAccepts = {
            "application/json"
        };
        final String localVarAccept = localVarApiClient.selectHeaderAccept(localVarAccepts);
        if (localVarAccept != null) {
            localVarHeaderParams.put("Accept", localVarAccept);
        }

        final String[] localVarContentTypes = {
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Update domain DNS zone
     * Used to update the managed DNS zone of a domain, without having to look up the ID of the zone. Behaves the same as updating the DNS zone by its ID.
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/updateDomainZone/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> updateDomainZone(String domainName, UpdateZoneCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateDomainZoneWithHttpInfo(domainName, command));
    }

    /**
     * Update domain DNS zone
     * Used to update the managed DNS zone of a domain, without having to look up the ID of the zone. Behaves the same as updating the DNS zone by its ID.
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/updateDomainZone/">API reference</a>
     */
    public ApiResponse<Void> updateDomainZoneWithHttpInfo(String domainName, UpdateZoneCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateDomainZoneCall(domainName, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Update domain DNS zone, without blocking: what {@link #updateDomainZone} returns, once the api answered.
     * Used to update the managed DNS zone of a domain, without having to look up the ID of the zone. Behaves the same as updating the DNS zone by its ID.
     * @param domainName The domain name (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateDomainZone would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/domains/updateDomainZone/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> updateDomainZoneAsync(String domainName, UpdateZoneCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateDomainZoneCall(domainName, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
}
