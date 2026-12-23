/*
 * Realtime Register API client, for version 2.18.1 of the api.
 * Generated from the api's description: a change belongs there, not here.
 */


package com.realtimeregister;

import com.realtimeregister.ApiClient;
import com.realtimeregister.ApiException;
import com.realtimeregister.ApiResponse;
import com.realtimeregister.Pair;

import com.google.gson.reflect.TypeToken;

import com.realtimeregister.model.AcmeCredentials;
import com.realtimeregister.model.AcmeSubscription;
import com.realtimeregister.model.AcmeSubscriptionsList;
import com.realtimeregister.model.CreateACMESubscriptionCommand;
import com.realtimeregister.model.InternalSRSDetails;
import com.realtimeregister.model.RenewACMESubscriptionCommand;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.UpdateACMESubscriptionCommand;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Acme operations: {@code client.acme()} of a {@link RealtimeRegisterClient}.
 */
public final class AcmeApi {
    private final ApiClient localVarApiClient;

    AcmeApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for createAcmeSubscription
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/acme/createAcmeSubscription/">API reference</a>
     */
    private okhttp3.Call createAcmeSubscriptionCall(CreateACMESubscriptionCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return createAcmeSubscriptionCallWithSelection(null, command);
    }

    private okhttp3.Call createAcmeSubscriptionCallWithSelection(String rtrFields, CreateACMESubscriptionCommand command) {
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
        String localVarPath = "/ssl/acme";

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Create ACME Subscription
     * Used to create an ACME subscription
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the AcmeCredentials,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/createAcmeSubscription/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<AcmeCredentials> createAcmeSubscription(CreateACMESubscriptionCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(createAcmeSubscriptionWithHttpInfo(command));
    }

    /**
     * Create ACME Subscription
     * Used to create an ACME subscription
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/createAcmeSubscription/">API reference</a>
     */
    public ApiResponse<AcmeCredentials> createAcmeSubscriptionWithHttpInfo(CreateACMESubscriptionCommand command) throws ApiException {
        okhttp3.Call localVarCall = createAcmeSubscriptionCall(command);
        Type localVarReturnType = new TypeToken<AcmeCredentials>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create ACME Subscription, without blocking: what {@link #createAcmeSubscription} returns, once the api answered.
     * Used to create an ACME subscription
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} createAcmeSubscription would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/createAcmeSubscription/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<AcmeCredentials>> createAcmeSubscriptionAsync(CreateACMESubscriptionCommand command) throws ApiException {
        okhttp3.Call localVarCall = createAcmeSubscriptionCall(command);
        Type localVarReturnType = new TypeToken<AcmeCredentials>(){}.getType();
        return localVarApiClient.<AcmeCredentials, com.realtimeregister.ProcessResponse<AcmeCredentials>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What createAcmeSubscription would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/createAcmeSubscription/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse createAcmeSubscriptionAsQuote(CreateACMESubscriptionCommand command) throws ApiException {
        return createAcmeSubscriptionAsQuoteWithHttpInfo(command).getData();
    }

    /**
     * {@link #createAcmeSubscriptionAsQuote}, with the status and the headers of the answer.
     *
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> createAcmeSubscriptionAsQuoteWithHttpInfo(CreateACMESubscriptionCommand command) throws ApiException {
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
        String localVarPath = "/ssl/acme";
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for deleteAcmeSubscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/acme/deleteAcmeSubscription/">API reference</a>
     */
    private okhttp3.Call deleteAcmeSubscriptionCall(Long acmeSubscriptionId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return deleteAcmeSubscriptionCallWithSelection(null, acmeSubscriptionId);
    }

    private okhttp3.Call deleteAcmeSubscriptionCallWithSelection(String rtrFields, Long acmeSubscriptionId) {
        if (acmeSubscriptionId == null) {
            throw new IllegalArgumentException("acmeSubscriptionId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/ssl/acme/{acmeSubscriptionId}"
            .replace("{" + "acmeSubscriptionId" + "}", localVarApiClient.pathSegment("acmeSubscriptionId", acmeSubscriptionId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { acmeSubscriptionId, });
        return localVarApiClient.buildCall(localVarPath, "DELETE", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Delete ACME Subscription
     * Used to delete an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/deleteAcmeSubscription/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> deleteAcmeSubscription(Long acmeSubscriptionId) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(deleteAcmeSubscriptionWithHttpInfo(acmeSubscriptionId));
    }

    /**
     * Delete ACME Subscription
     * Used to delete an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/deleteAcmeSubscription/">API reference</a>
     */
    public ApiResponse<Void> deleteAcmeSubscriptionWithHttpInfo(Long acmeSubscriptionId) throws ApiException {
        okhttp3.Call localVarCall = deleteAcmeSubscriptionCall(acmeSubscriptionId);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Delete ACME Subscription, without blocking: what {@link #deleteAcmeSubscription} returns, once the api answered.
     * Used to delete an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} deleteAcmeSubscription would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/deleteAcmeSubscription/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> deleteAcmeSubscriptionAsync(Long acmeSubscriptionId) throws ApiException {
        okhttp3.Call localVarCall = deleteAcmeSubscriptionCall(acmeSubscriptionId);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for getAcmeSubscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/acme/getAcmeSubscription/">API reference</a>
     */
    private okhttp3.Call getAcmeSubscriptionCall(Long acmeSubscriptionId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getAcmeSubscriptionCallWithSelection(null, acmeSubscriptionId);
    }

    private okhttp3.Call getAcmeSubscriptionCallWithSelection(String rtrFields, Long acmeSubscriptionId) {
        if (acmeSubscriptionId == null) {
            throw new IllegalArgumentException("acmeSubscriptionId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/ssl/acme/{acmeSubscriptionId}"
            .replace("{" + "acmeSubscriptionId" + "}", localVarApiClient.pathSegment("acmeSubscriptionId", acmeSubscriptionId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { acmeSubscriptionId, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get
     * Used to get information about an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return AcmeSubscription
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/getAcmeSubscription/">API reference</a>
     */
    public AcmeSubscription getAcmeSubscription(Long acmeSubscriptionId) throws ApiException {
        ApiResponse<AcmeSubscription> localVarResp = getAcmeSubscriptionWithHttpInfo(acmeSubscriptionId);
        return localVarResp.getData();
    }

    /**
     * Get
     * Used to get information about an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/getAcmeSubscription/">API reference</a>
     */
    public ApiResponse<AcmeSubscription> getAcmeSubscriptionWithHttpInfo(Long acmeSubscriptionId) throws ApiException {
        okhttp3.Call localVarCall = getAcmeSubscriptionCall(acmeSubscriptionId);
        Type localVarReturnType = new TypeToken<AcmeSubscription>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get, without blocking: what {@link #getAcmeSubscription} returns, once the api answered.
     * Used to get information about an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getAcmeSubscription would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/getAcmeSubscription/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<AcmeSubscription> getAcmeSubscriptionAsync(Long acmeSubscriptionId) throws ApiException {
        okhttp3.Call localVarCall = getAcmeSubscriptionCall(acmeSubscriptionId);
        Type localVarReturnType = new TypeToken<AcmeSubscription>(){}.getType();
        return localVarApiClient.<AcmeSubscription, AcmeSubscription>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getAcmeSubscription with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseAcmeSubscription} is AcmeSubscription with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getAcmeSubscription for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/getAcmeSubscription/">API reference</a>
     */
    public com.realtimeregister.model.SparseAcmeSubscription getAcmeSubscriptionSparse(Long acmeSubscriptionId, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.AcmeSubscriptionFields>> fields) throws ApiException {
        return getAcmeSubscriptionSparseWithHttpInfo(acmeSubscriptionId, fields).getData();
    }

    /**
     * {@link #getAcmeSubscriptionSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getAcmeSubscription for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseAcmeSubscription> getAcmeSubscriptionSparseWithHttpInfo(Long acmeSubscriptionId, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.AcmeSubscriptionFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getAcmeSubscriptionSparse requires a fields selection; call getAcmeSubscription for the whole model");
        }
        okhttp3.Call localVarCall = getAcmeSubscriptionCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), acmeSubscriptionId);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseAcmeSubscription>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for listAcmeSubscriptions
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/acme/listAcmeSubscriptions/">API reference</a>
     */
    private okhttp3.Call listAcmeSubscriptionsCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.AcmeSubscriptionFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.AcmeSubscriptionFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listAcmeSubscriptionsCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listAcmeSubscriptionsCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.AcmeSubscriptionFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.AcmeSubscriptionFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/ssl/acme";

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
     * List ACME Subscriptions
     * Used to list and search ACME subscriptions. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>domainNames</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>product</td><td>String</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>address</td><td>String</td><td>✓</td></tr><tr><td>status</td><td>Enum</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>expiryDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>period</td><td>Integer</td><td>✓</td></tr><tr><td>directoryUrl</td><td>String</td><td>✓</td></tr><tr><td>autoRenew</td><td>Boolean</td><td>✓</td></tr><tr><td>orgValidUntil</td><td>Timestamp</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.AcmeSubscriptionFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return AcmeSubscriptionsList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/listAcmeSubscriptions/">API reference</a>
     */
    private AcmeSubscriptionsList listAcmeSubscriptions(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.AcmeSubscriptionFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.AcmeSubscriptionFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<AcmeSubscriptionsList> localVarResp = listAcmeSubscriptionsWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List ACME Subscriptions
     * Used to list and search ACME subscriptions. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>domainNames</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>product</td><td>String</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>address</td><td>String</td><td>✓</td></tr><tr><td>status</td><td>Enum</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>expiryDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>period</td><td>Integer</td><td>✓</td></tr><tr><td>directoryUrl</td><td>String</td><td>✓</td></tr><tr><td>autoRenew</td><td>Boolean</td><td>✓</td></tr><tr><td>orgValidUntil</td><td>Timestamp</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.AcmeSubscriptionFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/acme/listAcmeSubscriptions/">API reference</a>
     */
    private ApiResponse<AcmeSubscriptionsList> listAcmeSubscriptionsWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.AcmeSubscriptionFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.AcmeSubscriptionFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listAcmeSubscriptionsCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<AcmeSubscriptionsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listAcmeSubscriptionsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listAcmeSubscriptions for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseAcmeSubscriptionsList> listAcmeSubscriptionsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.AcmeSubscriptionFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.AcmeSubscriptionFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.AcmeSubscriptionFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listAcmeSubscriptionsSparse requires a fields selection; call listAcmeSubscriptions for the whole model");
        }
        okhttp3.Call localVarCall = listAcmeSubscriptionsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseAcmeSubscriptionsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List ACME Subscriptions, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseAcmeSubscriptionsList} is AcmeSubscriptionsList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseAcmeSubscriptionsList page = client.acme().listAcmeSubscriptionsSparse(List.of(AcmeSubscriptionFields.fromText("...")),
     *         AcmeSubscriptionFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listAcmeSubscriptions for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/listAcmeSubscriptions/">API reference</a>
     */
    public com.realtimeregister.model.SparseAcmeSubscriptionsList listAcmeSubscriptionsSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.AcmeSubscriptionFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.AcmeSubscriptionFilter> params) throws ApiException {
        return listAcmeSubscriptionsSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listAcmeSubscriptionsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listAcmeSubscriptions for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseAcmeSubscriptionsList> listAcmeSubscriptionsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.AcmeSubscriptionFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.AcmeSubscriptionFilter> params) throws ApiException {
        return listAcmeSubscriptionsSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List ACME Subscriptions: one page.
     * Used to list and search ACME subscriptions. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>domainNames</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>product</td><td>String</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>address</td><td>String</td><td>✓</td></tr><tr><td>status</td><td>Enum</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>expiryDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>period</td><td>Integer</td><td>✓</td></tr><tr><td>directoryUrl</td><td>String</td><td>✓</td></tr><tr><td>autoRenew</td><td>Boolean</td><td>✓</td></tr><tr><td>orgValidUntil</td><td>Timestamp</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * AcmeSubscriptionsList page = client.acme().listAcmeSubscriptions(AcmeSubscriptionFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.AcmeSubscriptionFilter} and
     * {@code AcmeSubscriptionFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listAcmeSubscriptionsPages}; every record, page by page, {@code listAcmeSubscriptionsAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/listAcmeSubscriptions/">API reference</a>
     */
    public AcmeSubscriptionsList listAcmeSubscriptions(com.realtimeregister.ListingParams<com.realtimeregister.model.AcmeSubscriptionFilter> params) throws ApiException {
        return listAcmeSubscriptions(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listAcmeSubscriptions}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<AcmeSubscriptionsList> listAcmeSubscriptionsWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.AcmeSubscriptionFilter> params) throws ApiException {
        return listAcmeSubscriptionsWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listAcmeSubscriptions} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listAcmeSubscriptions would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<AcmeSubscriptionsList> listAcmeSubscriptionsAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.AcmeSubscriptionFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listAcmeSubscriptionsCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<AcmeSubscriptionsList>(){}.getType();
        return localVarApiClient.<AcmeSubscriptionsList, AcmeSubscriptionsList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listAcmeSubscriptions matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countAcmeSubscriptions() throws ApiException {
        return countAcmeSubscriptions(null, null);
    }

    /**
     * How many records listAcmeSubscriptions matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countAcmeSubscriptions(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.AcmeSubscriptionFilter>> filter) throws ApiException {
        return countAcmeSubscriptions(filter, null);
    }

    /**
     * How many records listAcmeSubscriptions matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countAcmeSubscriptions(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.AcmeSubscriptionFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listAcmeSubscriptions(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listAcmeSubscriptions: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listAcmeSubscriptions, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listAcmeSubscriptions would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportAcmeSubscriptions}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<AcmeSubscriptionsList> listAcmeSubscriptionsPages(com.realtimeregister.ListingParams<com.realtimeregister.model.AcmeSubscriptionFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<AcmeSubscriptionsList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private AcmeSubscriptionsList pending;

            private void advance() {
                if (finished || pending != null) return;
                AcmeSubscriptionsList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listAcmeSubscriptions(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public AcmeSubscriptionsList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                AcmeSubscriptionsList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listAcmeSubscriptions, page by page as the loop asks for them: the records
     * of {@link #listAcmeSubscriptionsPages}, one after the other.
     *
     * <pre>{@code
     * for (AcmeSubscription each : client.acme().listAcmeSubscriptionsAll(AcmeSubscriptionFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.AcmeSubscription> listAcmeSubscriptionsAll(com.realtimeregister.ListingParams<com.realtimeregister.model.AcmeSubscriptionFilter> params) {
        final Iterable<AcmeSubscriptionsList> pages = listAcmeSubscriptionsPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.AcmeSubscription>() {
            private final java.util.Iterator<AcmeSubscriptionsList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.AcmeSubscription> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.AcmeSubscription next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listAcmeSubscriptions to {@code sink} as it arrives, unparsed: one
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
    public long exportAcmeSubscriptionsTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.AcmeSubscriptionFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.AcmeSubscriptionFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportAcmeSubscriptionsCall(fields, params);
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
                throw new ApiException("the export of listAcmeSubscriptions could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportAcmeSubscriptionsCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.AcmeSubscriptionFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.AcmeSubscriptionFilter> params) {
        String localVarPath = "/ssl/acme";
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
     * Every record listAcmeSubscriptions matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listAcmeSubscriptions would throw.
     *
     * <pre>{@code
     * try (Stream<SparseAcmeSubscription> records = client.acme().exportAcmeSubscriptions(
     *         List.of(AcmeSubscriptionFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseAcmeSubscription> exportAcmeSubscriptions(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.AcmeSubscriptionFields>> fields) {
        return exportAcmeSubscriptions(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportAcmeSubscriptions}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseAcmeSubscription> exportAcmeSubscriptions(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.AcmeSubscriptionFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.AcmeSubscriptionFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportAcmeSubscriptions requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportAcmeSubscriptionsCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseAcmeSubscription> records = new java.util.Iterator<com.realtimeregister.model.SparseAcmeSubscription>() {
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
                return new ApiException("the export of listAcmeSubscriptions could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseAcmeSubscription next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseAcmeSubscription.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseAcmeSubscription: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for recreateAcmeCredentials
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/acme/recreateAcmeCredentials/">API reference</a>
     */
    private okhttp3.Call recreateAcmeCredentialsCall(Long acmeSubscriptionId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return recreateAcmeCredentialsCallWithSelection(null, acmeSubscriptionId);
    }

    private okhttp3.Call recreateAcmeCredentialsCallWithSelection(String rtrFields, Long acmeSubscriptionId) {
        if (acmeSubscriptionId == null) {
            throw new IllegalArgumentException("acmeSubscriptionId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/ssl/acme/{acmeSubscriptionId}/credentials"
            .replace("{" + "acmeSubscriptionId" + "}", localVarApiClient.pathSegment("acmeSubscriptionId", acmeSubscriptionId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { acmeSubscriptionId, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Recreate/Get ACME credentials
     * Used to retrieve ACME subscription credentials for the subscription in case they are lost. For Sectigo the existing credentials are returned, for other brands new credentials are created and the old are invalidated.
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return AcmeCredentials
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/recreateAcmeCredentials/">API reference</a>
     */
    public AcmeCredentials recreateAcmeCredentials(Long acmeSubscriptionId) throws ApiException {
        ApiResponse<AcmeCredentials> localVarResp = recreateAcmeCredentialsWithHttpInfo(acmeSubscriptionId);
        return localVarResp.getData();
    }

    /**
     * Recreate/Get ACME credentials
     * Used to retrieve ACME subscription credentials for the subscription in case they are lost. For Sectigo the existing credentials are returned, for other brands new credentials are created and the old are invalidated.
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/recreateAcmeCredentials/">API reference</a>
     */
    public ApiResponse<AcmeCredentials> recreateAcmeCredentialsWithHttpInfo(Long acmeSubscriptionId) throws ApiException {
        okhttp3.Call localVarCall = recreateAcmeCredentialsCall(acmeSubscriptionId);
        Type localVarReturnType = new TypeToken<AcmeCredentials>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Recreate/Get ACME credentials, without blocking: what {@link #recreateAcmeCredentials} returns, once the api answered.
     * Used to retrieve ACME subscription credentials for the subscription in case they are lost. For Sectigo the existing credentials are returned, for other brands new credentials are created and the old are invalidated.
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} recreateAcmeCredentials would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/recreateAcmeCredentials/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<AcmeCredentials> recreateAcmeCredentialsAsync(Long acmeSubscriptionId) throws ApiException {
        okhttp3.Call localVarCall = recreateAcmeCredentialsCall(acmeSubscriptionId);
        Type localVarReturnType = new TypeToken<AcmeCredentials>(){}.getType();
        return localVarApiClient.<AcmeCredentials, AcmeCredentials>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for renewAcmeSubscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/acme/renewAcmeSubscription/">API reference</a>
     */
    private okhttp3.Call renewAcmeSubscriptionCall(Long acmeSubscriptionId, RenewACMESubscriptionCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return renewAcmeSubscriptionCallWithSelection(null, acmeSubscriptionId, command);
    }

    private okhttp3.Call renewAcmeSubscriptionCallWithSelection(String rtrFields, Long acmeSubscriptionId, RenewACMESubscriptionCommand command) {
        if (acmeSubscriptionId == null) {
            throw new IllegalArgumentException("acmeSubscriptionId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/acme/{acmeSubscriptionId}/renew"
            .replace("{" + "acmeSubscriptionId" + "}", localVarApiClient.pathSegment("acmeSubscriptionId", acmeSubscriptionId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { acmeSubscriptionId, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Renew ACME Subscription
     * Used to renew an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/renewAcmeSubscription/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> renewAcmeSubscription(Long acmeSubscriptionId, RenewACMESubscriptionCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(renewAcmeSubscriptionWithHttpInfo(acmeSubscriptionId, command));
    }

    /**
     * Renew ACME Subscription
     * Used to renew an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/renewAcmeSubscription/">API reference</a>
     */
    public ApiResponse<Void> renewAcmeSubscriptionWithHttpInfo(Long acmeSubscriptionId, RenewACMESubscriptionCommand command) throws ApiException {
        okhttp3.Call localVarCall = renewAcmeSubscriptionCall(acmeSubscriptionId, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Renew ACME Subscription, without blocking: what {@link #renewAcmeSubscription} returns, once the api answered.
     * Used to renew an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} renewAcmeSubscription would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/renewAcmeSubscription/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> renewAcmeSubscriptionAsync(Long acmeSubscriptionId, RenewACMESubscriptionCommand command) throws ApiException {
        okhttp3.Call localVarCall = renewAcmeSubscriptionCall(acmeSubscriptionId, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What renewAcmeSubscription would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/renewAcmeSubscription/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse renewAcmeSubscriptionAsQuote(Long acmeSubscriptionId, RenewACMESubscriptionCommand command) throws ApiException {
        return renewAcmeSubscriptionAsQuoteWithHttpInfo(acmeSubscriptionId, command).getData();
    }

    /**
     * {@link #renewAcmeSubscriptionAsQuote}, with the status and the headers of the answer.
     *
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> renewAcmeSubscriptionAsQuoteWithHttpInfo(Long acmeSubscriptionId, RenewACMESubscriptionCommand command) throws ApiException {
        if (acmeSubscriptionId == null) {
            throw new IllegalArgumentException("acmeSubscriptionId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/acme/{acmeSubscriptionId}/renew"
            .replace("{" + "acmeSubscriptionId" + "}", localVarApiClient.pathSegment("acmeSubscriptionId", acmeSubscriptionId.toString()));
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { acmeSubscriptionId, });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for updateAcmeSubscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/acme/updateAcmeSubscription/">API reference</a>
     */
    private okhttp3.Call updateAcmeSubscriptionCall(Long acmeSubscriptionId, UpdateACMESubscriptionCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateAcmeSubscriptionCallWithSelection(null, acmeSubscriptionId, command);
    }

    private okhttp3.Call updateAcmeSubscriptionCallWithSelection(String rtrFields, Long acmeSubscriptionId, UpdateACMESubscriptionCommand command) {
        if (acmeSubscriptionId == null) {
            throw new IllegalArgumentException("acmeSubscriptionId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/acme/{acmeSubscriptionId}/update"
            .replace("{" + "acmeSubscriptionId" + "}", localVarApiClient.pathSegment("acmeSubscriptionId", acmeSubscriptionId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { acmeSubscriptionId, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Update ACME Subscription
     * Used to update an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/updateAcmeSubscription/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> updateAcmeSubscription(Long acmeSubscriptionId, UpdateACMESubscriptionCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateAcmeSubscriptionWithHttpInfo(acmeSubscriptionId, command));
    }

    /**
     * Update ACME Subscription
     * Used to update an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/updateAcmeSubscription/">API reference</a>
     */
    public ApiResponse<Void> updateAcmeSubscriptionWithHttpInfo(Long acmeSubscriptionId, UpdateACMESubscriptionCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateAcmeSubscriptionCall(acmeSubscriptionId, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Update ACME Subscription, without blocking: what {@link #updateAcmeSubscription} returns, once the api answered.
     * Used to update an ACME subscription
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateAcmeSubscription would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/updateAcmeSubscription/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> updateAcmeSubscriptionAsync(Long acmeSubscriptionId, UpdateACMESubscriptionCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateAcmeSubscriptionCall(acmeSubscriptionId, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What updateAcmeSubscription would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/acme/updateAcmeSubscription/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse updateAcmeSubscriptionAsQuote(Long acmeSubscriptionId, UpdateACMESubscriptionCommand command) throws ApiException {
        return updateAcmeSubscriptionAsQuoteWithHttpInfo(acmeSubscriptionId, command).getData();
    }

    /**
     * {@link #updateAcmeSubscriptionAsQuote}, with the status and the headers of the answer.
     *
     * @param acmeSubscriptionId The ID of the ACME subscription (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> updateAcmeSubscriptionAsQuoteWithHttpInfo(Long acmeSubscriptionId, UpdateACMESubscriptionCommand command) throws ApiException {
        if (acmeSubscriptionId == null) {
            throw new IllegalArgumentException("acmeSubscriptionId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/acme/{acmeSubscriptionId}/update"
            .replace("{" + "acmeSubscriptionId" + "}", localVarApiClient.pathSegment("acmeSubscriptionId", acmeSubscriptionId.toString()));
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { acmeSubscriptionId, });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
}
