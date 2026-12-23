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

import com.realtimeregister.model.InternalSRSDetails;
import com.realtimeregister.model.ProcessInfo;
import com.realtimeregister.model.ProcessesList;
import com.realtimeregister.model.ProviderUnavailable;
import com.realtimeregister.model.ResendCertificateRequestCommand;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.WarningResponse;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Processes operations: {@code client.processes()} of a {@link RealtimeRegisterClient}.
 */
public final class ProcessesApi {
    private final ApiClient localVarApiClient;

    ProcessesApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for cancelProcess
     * @param processId The process ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/processes/cancelProcess/">API reference</a>
     */
    private okhttp3.Call cancelProcessCall(Long processId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return cancelProcessCallWithSelection(null, processId);
    }

    private okhttp3.Call cancelProcessCallWithSelection(String rtrFields, Long processId) {
        if (processId == null) {
            throw new IllegalArgumentException("processId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/processes/{processId}"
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { processId, });
        return localVarApiClient.buildCall(localVarPath, "DELETE", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Cancel process
     * Used to cancel a process. A process can be cancelled when the resumeType "CANCEL" is set.
     * @param processId The process ID (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/cancelProcess/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> cancelProcess(Long processId) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(cancelProcessWithHttpInfo(processId));
    }

    /**
     * Cancel process
     * Used to cancel a process. A process can be cancelled when the resumeType "CANCEL" is set.
     * @param processId The process ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/cancelProcess/">API reference</a>
     */
    public ApiResponse<Void> cancelProcessWithHttpInfo(Long processId) throws ApiException {
        okhttp3.Call localVarCall = cancelProcessCall(processId);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Cancel process, without blocking: what {@link #cancelProcess} returns, once the api answered.
     * Used to cancel a process. A process can be cancelled when the resumeType "CANCEL" is set.
     * @param processId The process ID (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} cancelProcess would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/cancelProcess/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> cancelProcessAsync(Long processId) throws ApiException {
        okhttp3.Call localVarCall = cancelProcessCall(processId);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for getProcess
     * @param processId The process ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/processes/getProcess/">API reference</a>
     */
    private okhttp3.Call getProcessCall(Long processId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getProcessCallWithSelection(null, processId);
    }

    private okhttp3.Call getProcessCallWithSelection(String rtrFields, Long processId) {
        if (processId == null) {
            throw new IllegalArgumentException("processId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/processes/{processId}"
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { processId, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get process
     * Used to get a process
     * @param processId The process ID (required)
     * @return ProcessInfo
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/getProcess/">API reference</a>
     */
    public ProcessInfo getProcess(Long processId) throws ApiException {
        ApiResponse<ProcessInfo> localVarResp = getProcessWithHttpInfo(processId);
        return localVarResp.getData();
    }

    /**
     * Get process
     * Used to get a process
     * @param processId The process ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/getProcess/">API reference</a>
     */
    public ApiResponse<ProcessInfo> getProcessWithHttpInfo(Long processId) throws ApiException {
        okhttp3.Call localVarCall = getProcessCall(processId);
        Type localVarReturnType = new TypeToken<ProcessInfo>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get process, without blocking: what {@link #getProcess} returns, once the api answered.
     * Used to get a process
     * @param processId The process ID (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getProcess would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/getProcess/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<ProcessInfo> getProcessAsync(Long processId) throws ApiException {
        okhttp3.Call localVarCall = getProcessCall(processId);
        Type localVarReturnType = new TypeToken<ProcessInfo>(){}.getType();
        return localVarApiClient.<ProcessInfo, ProcessInfo>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getProcess with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseProcessInfo} is ProcessInfo with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getProcess for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/getProcess/">API reference</a>
     */
    public com.realtimeregister.model.SparseProcessInfo getProcessSparse(Long processId, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProcessInfoFields>> fields) throws ApiException {
        return getProcessSparseWithHttpInfo(processId, fields).getData();
    }

    /**
     * {@link #getProcessSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getProcess for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseProcessInfo> getProcessSparseWithHttpInfo(Long processId, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProcessInfoFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getProcessSparse requires a fields selection; call getProcess for the whole model");
        }
        okhttp3.Call localVarCall = getProcessCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), processId);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseProcessInfo>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for infoProcess
     * @param processId The process ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/processes/infoProcess/">API reference</a>
     */
    private okhttp3.Call infoProcessCall(Long processId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return infoProcessCallWithSelection(null, processId);
    }

    private okhttp3.Call infoProcessCallWithSelection(String rtrFields, Long processId) {
        if (processId == null) {
            throw new IllegalArgumentException("processId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/processes/{processId}/info"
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { processId, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Info process
     * Used to get context specific info on a process. <p>The response to this request depends on the process type, currently only certificate and ACME request info responses are supported.
     * @param processId The process ID (required)
     * @return Object
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/infoProcess/">API reference</a>
     */
    public Object infoProcess(Long processId) throws ApiException {
        ApiResponse<Object> localVarResp = infoProcessWithHttpInfo(processId);
        return localVarResp.getData();
    }

    /**
     * Info process
     * Used to get context specific info on a process. <p>The response to this request depends on the process type, currently only certificate and ACME request info responses are supported.
     * @param processId The process ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/infoProcess/">API reference</a>
     */
    public ApiResponse<Object> infoProcessWithHttpInfo(Long processId) throws ApiException {
        okhttp3.Call localVarCall = infoProcessCall(processId);
        Type localVarReturnType = new TypeToken<Object>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Info process, without blocking: what {@link #infoProcess} returns, once the api answered.
     * Used to get context specific info on a process. <p>The response to this request depends on the process type, currently only certificate and ACME request info responses are supported.
     * @param processId The process ID (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} infoProcess would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/infoProcess/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<Object> infoProcessAsync(Long processId) throws ApiException {
        okhttp3.Call localVarCall = infoProcessCall(processId);
        Type localVarReturnType = new TypeToken<Object>(){}.getType();
        return localVarApiClient.<Object, Object>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for listProcesses
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/processes/listProcesses/">API reference</a>
     */
    private okhttp3.Call listProcessesCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProcessFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProcessFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listProcessesCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listProcessesCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProcessFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProcessFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/processes";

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
     * List processes
     * Used to list and search processes. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>status</td><td>Enum</td><td>✓</td></tr><tr><td>statusDetail</td><td>String</td><td>✓</td></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>startedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>error</td><td>String</td><td></td></tr><tr><td>type</td><td>String</td><td>✓</td></tr><tr><td>action</td><td>String</td><td>✓</td></tr><tr><td>identifier</td><td>String</td><td>✓</td></tr><tr><td>userLogin</td><td>String</td><td>✓</td></tr><tr><td>accountLogin</td><td>String</td><td>✓</td></tr><tr><td>billableAction</td><td>String</td><td></td></tr><tr><td>billableProduct</td><td>String</td><td></td></tr><tr><td>billableProvider</td><td>String</td><td></td></tr><tr><td>billableQuantity</td><td>Integer</td><td></td></tr><tr><td>refunded</td><td>Boolean</td><td>✓</td></tr><tr><td>detailStatus</td><td>Enum</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.ProcessFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return ProcessesList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/listProcesses/">API reference</a>
     */
    private ProcessesList listProcesses(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProcessFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProcessFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<ProcessesList> localVarResp = listProcessesWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List processes
     * Used to list and search processes. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>status</td><td>Enum</td><td>✓</td></tr><tr><td>statusDetail</td><td>String</td><td>✓</td></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>startedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>error</td><td>String</td><td></td></tr><tr><td>type</td><td>String</td><td>✓</td></tr><tr><td>action</td><td>String</td><td>✓</td></tr><tr><td>identifier</td><td>String</td><td>✓</td></tr><tr><td>userLogin</td><td>String</td><td>✓</td></tr><tr><td>accountLogin</td><td>String</td><td>✓</td></tr><tr><td>billableAction</td><td>String</td><td></td></tr><tr><td>billableProduct</td><td>String</td><td></td></tr><tr><td>billableProvider</td><td>String</td><td></td></tr><tr><td>billableQuantity</td><td>Integer</td><td></td></tr><tr><td>refunded</td><td>Boolean</td><td>✓</td></tr><tr><td>detailStatus</td><td>Enum</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.ProcessFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/processes/listProcesses/">API reference</a>
     */
    private ApiResponse<ProcessesList> listProcessesWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProcessFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProcessFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listProcessesCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<ProcessesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listProcessesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listProcesses for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseProcessesList> listProcessesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProcessInfoFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.ProcessFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProcessFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listProcessesSparse requires a fields selection; call listProcesses for the whole model");
        }
        okhttp3.Call localVarCall = listProcessesCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseProcessesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List processes, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseProcessesList} is ProcessesList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseProcessesList page = client.processes().listProcessesSparse(List.of(ProcessInfoFields.fromText("...")),
     *         ProcessFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listProcesses for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/listProcesses/">API reference</a>
     */
    public com.realtimeregister.model.SparseProcessesList listProcessesSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProcessInfoFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.ProcessFilter> params) throws ApiException {
        return listProcessesSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listProcessesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listProcesses for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseProcessesList> listProcessesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProcessInfoFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.ProcessFilter> params) throws ApiException {
        return listProcessesSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List processes: one page.
     * Used to list and search processes. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>status</td><td>Enum</td><td>✓</td></tr><tr><td>statusDetail</td><td>String</td><td>✓</td></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>startedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>error</td><td>String</td><td></td></tr><tr><td>type</td><td>String</td><td>✓</td></tr><tr><td>action</td><td>String</td><td>✓</td></tr><tr><td>identifier</td><td>String</td><td>✓</td></tr><tr><td>userLogin</td><td>String</td><td>✓</td></tr><tr><td>accountLogin</td><td>String</td><td>✓</td></tr><tr><td>billableAction</td><td>String</td><td></td></tr><tr><td>billableProduct</td><td>String</td><td></td></tr><tr><td>billableProvider</td><td>String</td><td></td></tr><tr><td>billableQuantity</td><td>Integer</td><td></td></tr><tr><td>refunded</td><td>Boolean</td><td>✓</td></tr><tr><td>detailStatus</td><td>Enum</td><td></td></tr></table>
     *
     * <pre>{@code
     * ProcessesList page = client.processes().listProcesses(ProcessFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.ProcessFilter} and
     * {@code ProcessFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listProcessesPages}; every record, page by page, {@code listProcessesAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/listProcesses/">API reference</a>
     */
    public ProcessesList listProcesses(com.realtimeregister.ListingParams<com.realtimeregister.model.ProcessFilter> params) throws ApiException {
        return listProcesses(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listProcesses}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<ProcessesList> listProcessesWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.ProcessFilter> params) throws ApiException {
        return listProcessesWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listProcesses} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listProcesses would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<ProcessesList> listProcessesAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.ProcessFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listProcessesCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<ProcessesList>(){}.getType();
        return localVarApiClient.<ProcessesList, ProcessesList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listProcesses matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countProcesses() throws ApiException {
        return countProcesses(null, null);
    }

    /**
     * How many records listProcesses matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countProcesses(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProcessFilter>> filter) throws ApiException {
        return countProcesses(filter, null);
    }

    /**
     * How many records listProcesses matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countProcesses(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProcessFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listProcesses(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listProcesses: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listProcesses, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listProcesses would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportProcesses}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<ProcessesList> listProcessesPages(com.realtimeregister.ListingParams<com.realtimeregister.model.ProcessFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<ProcessesList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private ProcessesList pending;

            private void advance() {
                if (finished || pending != null) return;
                ProcessesList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listProcesses(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public ProcessesList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                ProcessesList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listProcesses, page by page as the loop asks for them: the records
     * of {@link #listProcessesPages}, one after the other.
     *
     * <pre>{@code
     * for (ProcessInfo each : client.processes().listProcessesAll(ProcessFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.ProcessInfo> listProcessesAll(com.realtimeregister.ListingParams<com.realtimeregister.model.ProcessFilter> params) {
        final Iterable<ProcessesList> pages = listProcessesPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.ProcessInfo>() {
            private final java.util.Iterator<ProcessesList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.ProcessInfo> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.ProcessInfo next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listProcesses to {@code sink} as it arrives, unparsed: one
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
    public long exportProcessesTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProcessInfoFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ProcessFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportProcessesCall(fields, params);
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
                throw new ApiException("the export of listProcesses could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportProcessesCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProcessInfoFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ProcessFilter> params) {
        String localVarPath = "/processes";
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
     * Every record listProcesses matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listProcesses would throw.
     *
     * <pre>{@code
     * try (Stream<SparseProcessInfo> records = client.processes().exportProcesses(
     *         List.of(ProcessInfoFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseProcessInfo> exportProcesses(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProcessInfoFields>> fields) {
        return exportProcesses(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportProcesses}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseProcessInfo> exportProcesses(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProcessInfoFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ProcessFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportProcesses requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportProcessesCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseProcessInfo> records = new java.util.Iterator<com.realtimeregister.model.SparseProcessInfo>() {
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
                return new ApiException("the export of listProcesses could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseProcessInfo next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseProcessInfo.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseProcessInfo: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for resendProcess
     * @param processId The process ID (required)
     * @param command  (optional)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/processes/resendProcess/">API reference</a>
     */
    private okhttp3.Call resendProcessCall(Long processId, @Nullable ResendCertificateRequestCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return resendProcessCallWithSelection(null, processId, command);
    }

    private okhttp3.Call resendProcessCallWithSelection(String rtrFields, Long processId, @Nullable ResendCertificateRequestCommand command) {
        if (processId == null) {
            throw new IllegalArgumentException("processId is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/processes/{processId}/resend"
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
            "application/json"
        };
        final String localVarContentType = localVarApiClient.selectHeaderContentType(localVarContentTypes);
        if (localVarContentType != null) {
            localVarHeaderParams.put("Content-Type", localVarContentType);
        }

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { processId, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Resend process
     * Used to resend the request the process is pending on, e.g. a FOA mail to a registrant. A process can be resent when the resumeType "RESEND" is set.
     * @param processId The process ID (required)
     * @param command  (optional)
     * @return the command's process: {@code getResult()} is the WarningResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/resendProcess/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<WarningResponse> resendProcess(Long processId, @Nullable ResendCertificateRequestCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(resendProcessWithHttpInfo(processId, command));
    }

    /**
     * Resend process
     * Used to resend the request the process is pending on, e.g. a FOA mail to a registrant. A process can be resent when the resumeType "RESEND" is set.
     * @param processId The process ID (required)
     * @param command  (optional)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/resendProcess/">API reference</a>
     */
    public ApiResponse<WarningResponse> resendProcessWithHttpInfo(Long processId, @Nullable ResendCertificateRequestCommand command) throws ApiException {
        okhttp3.Call localVarCall = resendProcessCall(processId, command);
        Type localVarReturnType = new TypeToken<WarningResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Resend process, without blocking: what {@link #resendProcess} returns, once the api answered.
     * Used to resend the request the process is pending on, e.g. a FOA mail to a registrant. A process can be resent when the resumeType "RESEND" is set.
     * @param processId The process ID (required)
     * @param command  (optional)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} resendProcess would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/processes/resendProcess/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<WarningResponse>> resendProcessAsync(Long processId, @Nullable ResendCertificateRequestCommand command) throws ApiException {
        okhttp3.Call localVarCall = resendProcessCall(processId, command);
        Type localVarReturnType = new TypeToken<WarningResponse>(){}.getType();
        return localVarApiClient.<WarningResponse, com.realtimeregister.ProcessResponse<WarningResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
}
