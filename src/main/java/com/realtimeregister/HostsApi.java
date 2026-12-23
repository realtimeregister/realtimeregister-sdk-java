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

import com.realtimeregister.model.CreateHostCommand;
import com.realtimeregister.model.Host;
import com.realtimeregister.model.HostsList;
import com.realtimeregister.model.InternalSRSDetails;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.UpdateHostCommand;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Hosts operations: {@code client.hosts()} of a {@link RealtimeRegisterClient}.
 */
public final class HostsApi {
    private final ApiClient localVarApiClient;

    HostsApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for createHost
     * @param hostName The host name (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/hosts/createHost/">API reference</a>
     */
    private okhttp3.Call createHostCall(String hostName, CreateHostCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return createHostCallWithSelection(null, hostName, command);
    }

    private okhttp3.Call createHostCallWithSelection(String rtrFields, String hostName, CreateHostCommand command) {
        if (hostName == null) {
            throw new IllegalArgumentException("hostName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/hosts/{hostName}"
            .replace("{" + "hostName" + "}", localVarApiClient.pathSegment("hostName", hostName.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { hostName, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Create a host
     * Used to create a host
     * @param hostName The host name (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/createHost/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> createHost(String hostName, CreateHostCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(createHostWithHttpInfo(hostName, command));
    }

    /**
     * Create a host
     * Used to create a host
     * @param hostName The host name (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/createHost/">API reference</a>
     */
    public ApiResponse<Void> createHostWithHttpInfo(String hostName, CreateHostCommand command) throws ApiException {
        okhttp3.Call localVarCall = createHostCall(hostName, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Create a host, without blocking: what {@link #createHost} returns, once the api answered.
     * Used to create a host
     * @param hostName The host name (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} createHost would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/createHost/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> createHostAsync(String hostName, CreateHostCommand command) throws ApiException {
        okhttp3.Call localVarCall = createHostCall(hostName, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for deleteHost
     * @param hostName The host name (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/hosts/deleteHost/">API reference</a>
     */
    private okhttp3.Call deleteHostCall(String hostName) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return deleteHostCallWithSelection(null, hostName);
    }

    private okhttp3.Call deleteHostCallWithSelection(String rtrFields, String hostName) {
        if (hostName == null) {
            throw new IllegalArgumentException("hostName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/hosts/{hostName}"
            .replace("{" + "hostName" + "}", localVarApiClient.pathSegment("hostName", hostName.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { hostName, });
        return localVarApiClient.buildCall(localVarPath, "DELETE", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Delete host
     * Used to delete a host
     * @param hostName The host name (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/deleteHost/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> deleteHost(String hostName) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(deleteHostWithHttpInfo(hostName));
    }

    /**
     * Delete host
     * Used to delete a host
     * @param hostName The host name (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/deleteHost/">API reference</a>
     */
    public ApiResponse<Void> deleteHostWithHttpInfo(String hostName) throws ApiException {
        okhttp3.Call localVarCall = deleteHostCall(hostName);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Delete host, without blocking: what {@link #deleteHost} returns, once the api answered.
     * Used to delete a host
     * @param hostName The host name (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} deleteHost would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/deleteHost/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> deleteHostAsync(String hostName) throws ApiException {
        okhttp3.Call localVarCall = deleteHostCall(hostName);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for getHost
     * @param hostName The host name (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/hosts/getHost/">API reference</a>
     */
    private okhttp3.Call getHostCall(String hostName) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getHostCallWithSelection(null, hostName);
    }

    private okhttp3.Call getHostCallWithSelection(String rtrFields, String hostName) {
        if (hostName == null) {
            throw new IllegalArgumentException("hostName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/hosts/{hostName}"
            .replace("{" + "hostName" + "}", localVarApiClient.pathSegment("hostName", hostName.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { hostName, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get host
     * Used to get a host
     * @param hostName The host name (required)
     * @return Host
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/getHost/">API reference</a>
     */
    public Host getHost(String hostName) throws ApiException {
        ApiResponse<Host> localVarResp = getHostWithHttpInfo(hostName);
        return localVarResp.getData();
    }

    /**
     * Get host
     * Used to get a host
     * @param hostName The host name (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/getHost/">API reference</a>
     */
    public ApiResponse<Host> getHostWithHttpInfo(String hostName) throws ApiException {
        okhttp3.Call localVarCall = getHostCall(hostName);
        Type localVarReturnType = new TypeToken<Host>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get host, without blocking: what {@link #getHost} returns, once the api answered.
     * Used to get a host
     * @param hostName The host name (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getHost would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/getHost/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<Host> getHostAsync(String hostName) throws ApiException {
        okhttp3.Call localVarCall = getHostCall(hostName);
        Type localVarReturnType = new TypeToken<Host>(){}.getType();
        return localVarApiClient.<Host, Host>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getHost with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseHost} is Host with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getHost for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/getHost/">API reference</a>
     */
    public com.realtimeregister.model.SparseHost getHostSparse(String hostName, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.HostFields>> fields) throws ApiException {
        return getHostSparseWithHttpInfo(hostName, fields).getData();
    }

    /**
     * {@link #getHostSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getHost for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseHost> getHostSparseWithHttpInfo(String hostName, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.HostFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getHostSparse requires a fields selection; call getHost for the whole model");
        }
        okhttp3.Call localVarCall = getHostCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), hostName);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseHost>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for listHosts
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/hosts/listHosts/">API reference</a>
     */
    private okhttp3.Call listHostsCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.HostFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.HostFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listHostsCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listHostsCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.HostFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.HostFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/hosts";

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
     * List hosts
     * Used to list and search hosts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>hostName</td><td>String</td><td>✓</td></tr><tr><td>domain</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.HostFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return HostsList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/listHosts/">API reference</a>
     */
    private HostsList listHosts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.HostFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.HostFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<HostsList> localVarResp = listHostsWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List hosts
     * Used to list and search hosts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>hostName</td><td>String</td><td>✓</td></tr><tr><td>domain</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.HostFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/hosts/listHosts/">API reference</a>
     */
    private ApiResponse<HostsList> listHostsWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.HostFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.HostFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listHostsCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<HostsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listHostsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listHosts for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseHostsList> listHostsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.HostFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.HostFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.HostFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listHostsSparse requires a fields selection; call listHosts for the whole model");
        }
        okhttp3.Call localVarCall = listHostsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseHostsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List hosts, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseHostsList} is HostsList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseHostsList page = client.hosts().listHostsSparse(List.of(HostFields.fromText("...")),
     *         HostFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listHosts for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/listHosts/">API reference</a>
     */
    public com.realtimeregister.model.SparseHostsList listHostsSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.HostFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.HostFilter> params) throws ApiException {
        return listHostsSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listHostsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listHosts for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseHostsList> listHostsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.HostFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.HostFilter> params) throws ApiException {
        return listHostsSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List hosts: one page.
     * Used to list and search hosts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>hostName</td><td>String</td><td>✓</td></tr><tr><td>domain</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * HostsList page = client.hosts().listHosts(HostFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.HostFilter} and
     * {@code HostFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listHostsPages}; every record, page by page, {@code listHostsAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/listHosts/">API reference</a>
     */
    public HostsList listHosts(com.realtimeregister.ListingParams<com.realtimeregister.model.HostFilter> params) throws ApiException {
        return listHosts(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listHosts}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<HostsList> listHostsWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.HostFilter> params) throws ApiException {
        return listHostsWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listHosts} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listHosts would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<HostsList> listHostsAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.HostFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listHostsCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<HostsList>(){}.getType();
        return localVarApiClient.<HostsList, HostsList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listHosts matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countHosts() throws ApiException {
        return countHosts(null, null);
    }

    /**
     * How many records listHosts matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countHosts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.HostFilter>> filter) throws ApiException {
        return countHosts(filter, null);
    }

    /**
     * How many records listHosts matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countHosts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.HostFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listHosts(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listHosts: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listHosts, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listHosts would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportHosts}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<HostsList> listHostsPages(com.realtimeregister.ListingParams<com.realtimeregister.model.HostFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<HostsList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private HostsList pending;

            private void advance() {
                if (finished || pending != null) return;
                HostsList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listHosts(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public HostsList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                HostsList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listHosts, page by page as the loop asks for them: the records
     * of {@link #listHostsPages}, one after the other.
     *
     * <pre>{@code
     * for (Host each : client.hosts().listHostsAll(HostFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.Host> listHostsAll(com.realtimeregister.ListingParams<com.realtimeregister.model.HostFilter> params) {
        final Iterable<HostsList> pages = listHostsPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.Host>() {
            private final java.util.Iterator<HostsList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.Host> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.Host next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listHosts to {@code sink} as it arrives, unparsed: one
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
    public long exportHostsTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.HostFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.HostFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportHostsCall(fields, params);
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
                throw new ApiException("the export of listHosts could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportHostsCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.HostFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.HostFilter> params) {
        String localVarPath = "/hosts";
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
     * Every record listHosts matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listHosts would throw.
     *
     * <pre>{@code
     * try (Stream<SparseHost> records = client.hosts().exportHosts(
     *         List.of(HostFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseHost> exportHosts(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.HostFields>> fields) {
        return exportHosts(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportHosts}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseHost> exportHosts(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.HostFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.HostFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportHosts requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportHostsCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseHost> records = new java.util.Iterator<com.realtimeregister.model.SparseHost>() {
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
                return new ApiException("the export of listHosts could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseHost next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseHost.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseHost: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for updateHost
     * @param hostName The host name (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/hosts/updateHost/">API reference</a>
     */
    private okhttp3.Call updateHostCall(String hostName, UpdateHostCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateHostCallWithSelection(null, hostName, command);
    }

    private okhttp3.Call updateHostCallWithSelection(String rtrFields, String hostName, UpdateHostCommand command) {
        if (hostName == null) {
            throw new IllegalArgumentException("hostName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/hosts/{hostName}/update"
            .replace("{" + "hostName" + "}", localVarApiClient.pathSegment("hostName", hostName.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { hostName, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Update host
     * Used to update a host.
     * @param hostName The host name (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/updateHost/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> updateHost(String hostName, UpdateHostCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateHostWithHttpInfo(hostName, command));
    }

    /**
     * Update host
     * Used to update a host.
     * @param hostName The host name (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/updateHost/">API reference</a>
     */
    public ApiResponse<Void> updateHostWithHttpInfo(String hostName, UpdateHostCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateHostCall(hostName, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Update host, without blocking: what {@link #updateHost} returns, once the api answered.
     * Used to update a host.
     * @param hostName The host name (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateHost would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/hosts/updateHost/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> updateHostAsync(String hostName, UpdateHostCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateHostCall(hostName, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
}
