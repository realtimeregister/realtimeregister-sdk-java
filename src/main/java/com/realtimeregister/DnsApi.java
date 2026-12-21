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

import com.realtimeregister.model.CreateDnsZoneResponse;
import com.realtimeregister.model.CreateTemplateCommand;
import com.realtimeregister.model.CreateZoneCommand;
import com.realtimeregister.model.DnsTemplate;
import com.realtimeregister.model.DnsTemplatesList;
import com.realtimeregister.model.DnsZone;
import com.realtimeregister.model.DnsZoneStats;
import com.realtimeregister.model.DnsZonesList;
import com.realtimeregister.model.InternalSRSDetails;
import com.realtimeregister.model.ProviderUnavailable;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.UpdateTemplateCommand;
import com.realtimeregister.model.UpdateZoneCommand;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Dns operations: {@code client.dns()} of a {@link RealtimeRegisterClient}.
 */
public final class DnsApi {
    private final ApiClient localVarApiClient;

    DnsApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for ackDsUpdate
     * @param processId The process ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/ackDsUpdate/">API reference</a>
     */
    private okhttp3.Call ackDsUpdateCall(Long processId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return ackDsUpdateCallWithSelection(null, processId);
    }

    private okhttp3.Call ackDsUpdateCallWithSelection(String rtrFields, Long processId) {
        if (processId == null) {
            throw new IllegalArgumentException("processId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/processes/{processId}/ack-ds-update"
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
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Acknowledge DS update
     * Used to notify the DNS service the DS record / Key Data has been updated at the domain provider and the key rollover can continue. Only applicable to unmanaged zones.
     * @param processId The process ID (required)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/ackDsUpdate/">API reference</a>
     */
    public void ackDsUpdate(Long processId) throws ApiException {
        ackDsUpdateWithHttpInfo(processId);
    }

    /**
     * Acknowledge DS update
     * Used to notify the DNS service the DS record / Key Data has been updated at the domain provider and the key rollover can continue. Only applicable to unmanaged zones.
     * @param processId The process ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/ackDsUpdate/">API reference</a>
     */
    public ApiResponse<Void> ackDsUpdateWithHttpInfo(Long processId) throws ApiException {
        okhttp3.Call localVarCall = ackDsUpdateCall(processId);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Acknowledge DS update, without blocking: what {@link #ackDsUpdate} returns, once the api answered.
     * Used to notify the DNS service the DS record / Key Data has been updated at the domain provider and the key rollover can continue. Only applicable to unmanaged zones.
     * @param processId The process ID (required)
     * @return a future that completes with null,
     *     or exceptionally with the {@link ApiException} ackDsUpdate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/ackDsUpdate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<@Nullable Void> ackDsUpdateAsync(Long processId) throws ApiException {
        okhttp3.Call localVarCall = ackDsUpdateCall(processId);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, Void>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for createDnsTemplate
     * @param name The name of the template (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/createDnsTemplate/">API reference</a>
     */
    private okhttp3.Call createDnsTemplateCall(String name, CreateTemplateCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return createDnsTemplateCallWithSelection(null, name, command);
    }

    private okhttp3.Call createDnsTemplateCallWithSelection(String rtrFields, String name, CreateTemplateCommand command) {
        if (name == null) {
            throw new IllegalArgumentException("name is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/dnstemplates/{name}"
            .replace("{" + "name" + "}", localVarApiClient.pathSegment("name", name.toString()))
            // the customer is client-level configuration, not an argument: the parameter
            // was lifted out of the signature and the {customer} segment is filled in here
            .replace("{" + "customer" + "}", localVarApiClient.pathSegment("customer", localVarApiClient.requireCustomer()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { name, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Create DNS template
     * Used to create a DNS template. <p>DNS templates are used as a template of DNS-records to create/update Premium or Basic DNS-zones when creating/updating domains with a Premium or Basic DNS-zone.
     * @param name The name of the template (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/createDnsTemplate/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> createDnsTemplate(String name, CreateTemplateCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(createDnsTemplateWithHttpInfo(name, command));
    }

    /**
     * Create DNS template
     * Used to create a DNS template. <p>DNS templates are used as a template of DNS-records to create/update Premium or Basic DNS-zones when creating/updating domains with a Premium or Basic DNS-zone.
     * @param name The name of the template (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/createDnsTemplate/">API reference</a>
     */
    public ApiResponse<Void> createDnsTemplateWithHttpInfo(String name, CreateTemplateCommand command) throws ApiException {
        okhttp3.Call localVarCall = createDnsTemplateCall(name, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Create DNS template, without blocking: what {@link #createDnsTemplate} returns, once the api answered.
     * Used to create a DNS template. <p>DNS templates are used as a template of DNS-records to create/update Premium or Basic DNS-zones when creating/updating domains with a Premium or Basic DNS-zone.
     * @param name The name of the template (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} createDnsTemplate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/createDnsTemplate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> createDnsTemplateAsync(String name, CreateTemplateCommand command) throws ApiException {
        okhttp3.Call localVarCall = createDnsTemplateCall(name, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for createDnsZone
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/createDnsZone/">API reference</a>
     */
    private okhttp3.Call createDnsZoneCall(CreateZoneCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return createDnsZoneCallWithSelection(null, command);
    }

    private okhttp3.Call createDnsZoneCallWithSelection(String rtrFields, CreateZoneCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/dns/zones";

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
     * Create DNS zone
     * Used to create an unmanaged DNS zone, only one zone can exist per service. If a zone exists for the specified service that is pending deletion, the existing zone is removed immediately in order to allow the creation of the new zone. <p>For a description of the different DNS services and their capabilities, see our <a href="https://kb.realtimeregister.com/article/355-dns-zones">Knowledge Base</a>.
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the CreateDnsZoneResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/createDnsZone/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<CreateDnsZoneResponse> createDnsZone(CreateZoneCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(createDnsZoneWithHttpInfo(command));
    }

    /**
     * Create DNS zone
     * Used to create an unmanaged DNS zone, only one zone can exist per service. If a zone exists for the specified service that is pending deletion, the existing zone is removed immediately in order to allow the creation of the new zone. <p>For a description of the different DNS services and their capabilities, see our <a href="https://kb.realtimeregister.com/article/355-dns-zones">Knowledge Base</a>.
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/createDnsZone/">API reference</a>
     */
    public ApiResponse<CreateDnsZoneResponse> createDnsZoneWithHttpInfo(CreateZoneCommand command) throws ApiException {
        okhttp3.Call localVarCall = createDnsZoneCall(command);
        Type localVarReturnType = new TypeToken<CreateDnsZoneResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create DNS zone, without blocking: what {@link #createDnsZone} returns, once the api answered.
     * Used to create an unmanaged DNS zone, only one zone can exist per service. If a zone exists for the specified service that is pending deletion, the existing zone is removed immediately in order to allow the creation of the new zone. <p>For a description of the different DNS services and their capabilities, see our <a href="https://kb.realtimeregister.com/article/355-dns-zones">Knowledge Base</a>.
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} createDnsZone would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/createDnsZone/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<CreateDnsZoneResponse>> createDnsZoneAsync(CreateZoneCommand command) throws ApiException {
        okhttp3.Call localVarCall = createDnsZoneCall(command);
        Type localVarReturnType = new TypeToken<CreateDnsZoneResponse>(){}.getType();
        return localVarApiClient.<CreateDnsZoneResponse, com.realtimeregister.ProcessResponse<CreateDnsZoneResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for deleteDnsTemplate
     * @param name The name of the template (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/deleteDnsTemplate/">API reference</a>
     */
    private okhttp3.Call deleteDnsTemplateCall(String name) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return deleteDnsTemplateCallWithSelection(null, name);
    }

    private okhttp3.Call deleteDnsTemplateCallWithSelection(String rtrFields, String name) {
        if (name == null) {
            throw new IllegalArgumentException("name is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/dnstemplates/{name}"
            .replace("{" + "name" + "}", localVarApiClient.pathSegment("name", name.toString()))
            // the customer is client-level configuration, not an argument: the parameter
            // was lifted out of the signature and the {customer} segment is filled in here
            .replace("{" + "customer" + "}", localVarApiClient.pathSegment("customer", localVarApiClient.requireCustomer()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { name, });
        return localVarApiClient.buildCall(localVarPath, "DELETE", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Delete DNS template
     * Used to delete a DNS template
     * @param name The name of the template (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/deleteDnsTemplate/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> deleteDnsTemplate(String name) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(deleteDnsTemplateWithHttpInfo(name));
    }

    /**
     * Delete DNS template
     * Used to delete a DNS template
     * @param name The name of the template (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/deleteDnsTemplate/">API reference</a>
     */
    public ApiResponse<Void> deleteDnsTemplateWithHttpInfo(String name) throws ApiException {
        okhttp3.Call localVarCall = deleteDnsTemplateCall(name);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Delete DNS template, without blocking: what {@link #deleteDnsTemplate} returns, once the api answered.
     * Used to delete a DNS template
     * @param name The name of the template (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} deleteDnsTemplate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/deleteDnsTemplate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> deleteDnsTemplateAsync(String name) throws ApiException {
        okhttp3.Call localVarCall = deleteDnsTemplateCall(name);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for deleteDnsZone
     * @param zoneId The DNS zone ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/deleteDnsZone/">API reference</a>
     */
    private okhttp3.Call deleteDnsZoneCall(Long zoneId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return deleteDnsZoneCallWithSelection(null, zoneId);
    }

    private okhttp3.Call deleteDnsZoneCallWithSelection(String rtrFields, Long zoneId) {
        if (zoneId == null) {
            throw new IllegalArgumentException("zoneId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/dns/zones/{zoneId}"
            .replace("{" + "zoneId" + "}", localVarApiClient.pathSegment("zoneId", zoneId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { zoneId, });
        return localVarApiClient.buildCall(localVarPath, "DELETE", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Delete DNS zone
     * Used to delete a DNS zone. <p>Managed zones can only be removed through <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">domain update</a> and are automatically removed when the domain is deleted or transferred out.
     * @param zoneId The DNS zone ID (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/deleteDnsZone/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> deleteDnsZone(Long zoneId) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(deleteDnsZoneWithHttpInfo(zoneId));
    }

    /**
     * Delete DNS zone
     * Used to delete a DNS zone. <p>Managed zones can only be removed through <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">domain update</a> and are automatically removed when the domain is deleted or transferred out.
     * @param zoneId The DNS zone ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/deleteDnsZone/">API reference</a>
     */
    public ApiResponse<Void> deleteDnsZoneWithHttpInfo(Long zoneId) throws ApiException {
        okhttp3.Call localVarCall = deleteDnsZoneCall(zoneId);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Delete DNS zone, without blocking: what {@link #deleteDnsZone} returns, once the api answered.
     * Used to delete a DNS zone. <p>Managed zones can only be removed through <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">domain update</a> and are automatically removed when the domain is deleted or transferred out.
     * @param zoneId The DNS zone ID (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} deleteDnsZone would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/deleteDnsZone/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> deleteDnsZoneAsync(Long zoneId) throws ApiException {
        okhttp3.Call localVarCall = deleteDnsZoneCall(zoneId);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for getDnsTemplate
     * @param name The name of the template (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsTemplate/">API reference</a>
     */
    private okhttp3.Call getDnsTemplateCall(String name) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getDnsTemplateCallWithSelection(null, name);
    }

    private okhttp3.Call getDnsTemplateCallWithSelection(String rtrFields, String name) {
        if (name == null) {
            throw new IllegalArgumentException("name is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/dnstemplates/{name}"
            .replace("{" + "name" + "}", localVarApiClient.pathSegment("name", name.toString()))
            // the customer is client-level configuration, not an argument: the parameter
            // was lifted out of the signature and the {customer} segment is filled in here
            .replace("{" + "customer" + "}", localVarApiClient.pathSegment("customer", localVarApiClient.requireCustomer()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { name, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get template
     * Used to get a template
     * @param name The name of the template (required)
     * @return DnsTemplate
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsTemplate/">API reference</a>
     */
    public DnsTemplate getDnsTemplate(String name) throws ApiException {
        ApiResponse<DnsTemplate> localVarResp = getDnsTemplateWithHttpInfo(name);
        return localVarResp.getData();
    }

    /**
     * Get template
     * Used to get a template
     * @param name The name of the template (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsTemplate/">API reference</a>
     */
    public ApiResponse<DnsTemplate> getDnsTemplateWithHttpInfo(String name) throws ApiException {
        okhttp3.Call localVarCall = getDnsTemplateCall(name);
        Type localVarReturnType = new TypeToken<DnsTemplate>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get template, without blocking: what {@link #getDnsTemplate} returns, once the api answered.
     * Used to get a template
     * @param name The name of the template (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getDnsTemplate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsTemplate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<DnsTemplate> getDnsTemplateAsync(String name) throws ApiException {
        okhttp3.Call localVarCall = getDnsTemplateCall(name);
        Type localVarReturnType = new TypeToken<DnsTemplate>(){}.getType();
        return localVarApiClient.<DnsTemplate, DnsTemplate>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getDnsTemplate with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseDnsTemplate} is DnsTemplate with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getDnsTemplate for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsTemplate/">API reference</a>
     */
    public com.realtimeregister.model.SparseDnsTemplate getDnsTemplateSparse(String name, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsTemplateFields>> fields) throws ApiException {
        return getDnsTemplateSparseWithHttpInfo(name, fields).getData();
    }

    /**
     * {@link #getDnsTemplateSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getDnsTemplate for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseDnsTemplate> getDnsTemplateSparseWithHttpInfo(String name, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsTemplateFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getDnsTemplateSparse requires a fields selection; call getDnsTemplate for the whole model");
        }
        okhttp3.Call localVarCall = getDnsTemplateCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), name);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseDnsTemplate>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for getDnsZone
     * @param zoneId The DNS zone ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsZone/">API reference</a>
     */
    private okhttp3.Call getDnsZoneCall(Long zoneId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getDnsZoneCallWithSelection(null, zoneId);
    }

    private okhttp3.Call getDnsZoneCallWithSelection(String rtrFields, Long zoneId) {
        if (zoneId == null) {
            throw new IllegalArgumentException("zoneId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/dns/zones/{zoneId}"
            .replace("{" + "zoneId" + "}", localVarApiClient.pathSegment("zoneId", zoneId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { zoneId, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get DNS zone
     * Used to get a DNS zone. For managed zones this call is also available on the url <code>/domains/{domainName}/zone</code>.
     * @param zoneId The DNS zone ID (required)
     * @return DnsZone
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsZone/">API reference</a>
     */
    public DnsZone getDnsZone(Long zoneId) throws ApiException {
        ApiResponse<DnsZone> localVarResp = getDnsZoneWithHttpInfo(zoneId);
        return localVarResp.getData();
    }

    /**
     * Get DNS zone
     * Used to get a DNS zone. For managed zones this call is also available on the url <code>/domains/{domainName}/zone</code>.
     * @param zoneId The DNS zone ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsZone/">API reference</a>
     */
    public ApiResponse<DnsZone> getDnsZoneWithHttpInfo(Long zoneId) throws ApiException {
        okhttp3.Call localVarCall = getDnsZoneCall(zoneId);
        Type localVarReturnType = new TypeToken<DnsZone>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get DNS zone, without blocking: what {@link #getDnsZone} returns, once the api answered.
     * Used to get a DNS zone. For managed zones this call is also available on the url <code>/domains/{domainName}/zone</code>.
     * @param zoneId The DNS zone ID (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getDnsZone would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsZone/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<DnsZone> getDnsZoneAsync(Long zoneId) throws ApiException {
        okhttp3.Call localVarCall = getDnsZoneCall(zoneId);
        Type localVarReturnType = new TypeToken<DnsZone>(){}.getType();
        return localVarApiClient.<DnsZone, DnsZone>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getDnsZone with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseDnsZone} is DnsZone with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getDnsZone for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsZone/">API reference</a>
     */
    public com.realtimeregister.model.SparseDnsZone getDnsZoneSparse(Long zoneId, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneFields>> fields) throws ApiException {
        return getDnsZoneSparseWithHttpInfo(zoneId, fields).getData();
    }

    /**
     * {@link #getDnsZoneSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getDnsZone for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseDnsZone> getDnsZoneSparseWithHttpInfo(Long zoneId, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getDnsZoneSparse requires a fields selection; call getDnsZone for the whole model");
        }
        okhttp3.Call localVarCall = getDnsZoneCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), zoneId);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseDnsZone>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for getDnsZoneStatistics
     * @param zoneId The DNS zone ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsZoneStatistics/">API reference</a>
     */
    private okhttp3.Call getDnsZoneStatisticsCall(Long zoneId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getDnsZoneStatisticsCallWithSelection(null, zoneId);
    }

    private okhttp3.Call getDnsZoneStatisticsCallWithSelection(String rtrFields, Long zoneId) {
        if (zoneId == null) {
            throw new IllegalArgumentException("zoneId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/dns/zones/{zoneId}/stats"
            .replace("{" + "zoneId" + "}", localVarApiClient.pathSegment("zoneId", zoneId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { zoneId, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get DNS zone statistics
     * Used to get DNS zone statistics
     * @param zoneId The DNS zone ID (required)
     * @return DnsZoneStats
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsZoneStatistics/">API reference</a>
     */
    public DnsZoneStats getDnsZoneStatistics(Long zoneId) throws ApiException {
        ApiResponse<DnsZoneStats> localVarResp = getDnsZoneStatisticsWithHttpInfo(zoneId);
        return localVarResp.getData();
    }

    /**
     * Get DNS zone statistics
     * Used to get DNS zone statistics
     * @param zoneId The DNS zone ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsZoneStatistics/">API reference</a>
     */
    public ApiResponse<DnsZoneStats> getDnsZoneStatisticsWithHttpInfo(Long zoneId) throws ApiException {
        okhttp3.Call localVarCall = getDnsZoneStatisticsCall(zoneId);
        Type localVarReturnType = new TypeToken<DnsZoneStats>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get DNS zone statistics, without blocking: what {@link #getDnsZoneStatistics} returns, once the api answered.
     * Used to get DNS zone statistics
     * @param zoneId The DNS zone ID (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getDnsZoneStatistics would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsZoneStatistics/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<DnsZoneStats> getDnsZoneStatisticsAsync(Long zoneId) throws ApiException {
        okhttp3.Call localVarCall = getDnsZoneStatisticsCall(zoneId);
        Type localVarReturnType = new TypeToken<DnsZoneStats>(){}.getType();
        return localVarApiClient.<DnsZoneStats, DnsZoneStats>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getDnsZoneStatistics with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseDnsZoneStats} is DnsZoneStats with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getDnsZoneStatistics for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/getDnsZoneStatistics/">API reference</a>
     */
    public com.realtimeregister.model.SparseDnsZoneStats getDnsZoneStatisticsSparse(Long zoneId, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneStatsFields>> fields) throws ApiException {
        return getDnsZoneStatisticsSparseWithHttpInfo(zoneId, fields).getData();
    }

    /**
     * {@link #getDnsZoneStatisticsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getDnsZoneStatistics for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseDnsZoneStats> getDnsZoneStatisticsSparseWithHttpInfo(Long zoneId, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneStatsFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getDnsZoneStatisticsSparse requires a fields selection; call getDnsZoneStatistics for the whole model");
        }
        okhttp3.Call localVarCall = getDnsZoneStatisticsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), zoneId);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseDnsZoneStats>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for keyRolloverDnsZone
     * @param zoneId The DNS zone ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/keyRolloverDnsZone/">API reference</a>
     */
    private okhttp3.Call keyRolloverDnsZoneCall(Long zoneId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return keyRolloverDnsZoneCallWithSelection(null, zoneId);
    }

    private okhttp3.Call keyRolloverDnsZoneCallWithSelection(String rtrFields, Long zoneId) {
        if (zoneId == null) {
            throw new IllegalArgumentException("zoneId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/dns/zones/{zoneId}/key-rollover"
            .replace("{" + "zoneId" + "}", localVarApiClient.pathSegment("zoneId", zoneId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { zoneId, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Request a key rollover for a DNSSEC signed zone
     * Request a key rollover for a DNSSEC signed zone. Normally this is initiated by the DNS service when necessary, this call can however be used to initiate the process to test your key rollover automation for unmanaged zones.
     * @param zoneId The DNS zone ID (required)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/keyRolloverDnsZone/">API reference</a>
     */
    public void keyRolloverDnsZone(Long zoneId) throws ApiException {
        keyRolloverDnsZoneWithHttpInfo(zoneId);
    }

    /**
     * Request a key rollover for a DNSSEC signed zone
     * Request a key rollover for a DNSSEC signed zone. Normally this is initiated by the DNS service when necessary, this call can however be used to initiate the process to test your key rollover automation for unmanaged zones.
     * @param zoneId The DNS zone ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/keyRolloverDnsZone/">API reference</a>
     */
    public ApiResponse<Void> keyRolloverDnsZoneWithHttpInfo(Long zoneId) throws ApiException {
        okhttp3.Call localVarCall = keyRolloverDnsZoneCall(zoneId);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Request a key rollover for a DNSSEC signed zone, without blocking: what {@link #keyRolloverDnsZone} returns, once the api answered.
     * Request a key rollover for a DNSSEC signed zone. Normally this is initiated by the DNS service when necessary, this call can however be used to initiate the process to test your key rollover automation for unmanaged zones.
     * @param zoneId The DNS zone ID (required)
     * @return a future that completes with null,
     *     or exceptionally with the {@link ApiException} keyRolloverDnsZone would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/keyRolloverDnsZone/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<@Nullable Void> keyRolloverDnsZoneAsync(Long zoneId) throws ApiException {
        okhttp3.Call localVarCall = keyRolloverDnsZoneCall(zoneId);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, Void>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for listDnsTemplates
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/listDnsTemplates/">API reference</a>
     */
    private okhttp3.Call listDnsTemplatesCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsTemplateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DnsTemplateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listDnsTemplatesCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listDnsTemplatesCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsTemplateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DnsTemplateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/dnstemplates"
            // the customer is client-level configuration, not an argument: the parameter
            // was lifted out of the signature and the {customer} segment is filled in here
            .replace("{" + "customer" + "}", localVarApiClient.pathSegment("customer", localVarApiClient.requireCustomer()));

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
     * List templates
     * Used to list and search templates. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.DnsTemplateFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return DnsTemplatesList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/listDnsTemplates/">API reference</a>
     */
    private DnsTemplatesList listDnsTemplates(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsTemplateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DnsTemplateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<DnsTemplatesList> localVarResp = listDnsTemplatesWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List templates
     * Used to list and search templates. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.DnsTemplateFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/dns/listDnsTemplates/">API reference</a>
     */
    private ApiResponse<DnsTemplatesList> listDnsTemplatesWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsTemplateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DnsTemplateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listDnsTemplatesCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<DnsTemplatesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listDnsTemplatesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listDnsTemplates for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseDnsTemplatesList> listDnsTemplatesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsTemplateFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.DnsTemplateFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DnsTemplateFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listDnsTemplatesSparse requires a fields selection; call listDnsTemplates for the whole model");
        }
        okhttp3.Call localVarCall = listDnsTemplatesCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseDnsTemplatesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List templates, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseDnsTemplatesList} is DnsTemplatesList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseDnsTemplatesList page = client.dns().listDnsTemplatesSparse(List.of(DnsTemplateFields.fromText("...")),
     *         DnsTemplateFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listDnsTemplates for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/listDnsTemplates/">API reference</a>
     */
    public com.realtimeregister.model.SparseDnsTemplatesList listDnsTemplatesSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsTemplateFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.DnsTemplateFilter> params) throws ApiException {
        return listDnsTemplatesSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listDnsTemplatesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listDnsTemplates for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseDnsTemplatesList> listDnsTemplatesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsTemplateFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.DnsTemplateFilter> params) throws ApiException {
        return listDnsTemplatesSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List templates: one page.
     * Used to list and search templates. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * DnsTemplatesList page = client.dns().listDnsTemplates(DnsTemplateFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.DnsTemplateFilter} and
     * {@code DnsTemplateFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listDnsTemplatesPages}; every record, page by page, {@code listDnsTemplatesAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/listDnsTemplates/">API reference</a>
     */
    public DnsTemplatesList listDnsTemplates(com.realtimeregister.ListingParams<com.realtimeregister.model.DnsTemplateFilter> params) throws ApiException {
        return listDnsTemplates(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listDnsTemplates}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<DnsTemplatesList> listDnsTemplatesWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.DnsTemplateFilter> params) throws ApiException {
        return listDnsTemplatesWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listDnsTemplates} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listDnsTemplates would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<DnsTemplatesList> listDnsTemplatesAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.DnsTemplateFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listDnsTemplatesCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<DnsTemplatesList>(){}.getType();
        return localVarApiClient.<DnsTemplatesList, DnsTemplatesList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listDnsTemplates matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countDnsTemplates() throws ApiException {
        return countDnsTemplates(null, null);
    }

    /**
     * How many records listDnsTemplates matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countDnsTemplates(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsTemplateFilter>> filter) throws ApiException {
        return countDnsTemplates(filter, null);
    }

    /**
     * How many records listDnsTemplates matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countDnsTemplates(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsTemplateFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listDnsTemplates(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listDnsTemplates: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listDnsTemplates, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listDnsTemplates would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportDnsTemplates}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<DnsTemplatesList> listDnsTemplatesPages(com.realtimeregister.ListingParams<com.realtimeregister.model.DnsTemplateFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<DnsTemplatesList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private DnsTemplatesList pending;

            private void advance() {
                if (finished || pending != null) return;
                DnsTemplatesList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listDnsTemplates(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public DnsTemplatesList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                DnsTemplatesList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listDnsTemplates, page by page as the loop asks for them: the records
     * of {@link #listDnsTemplatesPages}, one after the other.
     *
     * <pre>{@code
     * for (DnsTemplate each : client.dns().listDnsTemplatesAll(DnsTemplateFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.DnsTemplate> listDnsTemplatesAll(com.realtimeregister.ListingParams<com.realtimeregister.model.DnsTemplateFilter> params) {
        final Iterable<DnsTemplatesList> pages = listDnsTemplatesPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.DnsTemplate>() {
            private final java.util.Iterator<DnsTemplatesList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.DnsTemplate> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.DnsTemplate next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listDnsTemplates to {@code sink} as it arrives, unparsed: one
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
    public long exportDnsTemplatesTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsTemplateFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.DnsTemplateFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportDnsTemplatesCall(fields, params);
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
                throw new ApiException("the export of listDnsTemplates could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportDnsTemplatesCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsTemplateFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.DnsTemplateFilter> params) {
        String localVarPath = "/customers/{customer}/dnstemplates"
            // the customer is client-level configuration, not an argument: the parameter
            // was lifted out of the signature and the {customer} segment is filled in here
            .replace("{" + "customer" + "}", localVarApiClient.pathSegment("customer", localVarApiClient.requireCustomer()));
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
     * Every record listDnsTemplates matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listDnsTemplates would throw.
     *
     * <pre>{@code
     * try (Stream<SparseDnsTemplate> records = client.dns().exportDnsTemplates(
     *         List.of(DnsTemplateFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseDnsTemplate> exportDnsTemplates(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsTemplateFields>> fields) {
        return exportDnsTemplates(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportDnsTemplates}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseDnsTemplate> exportDnsTemplates(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsTemplateFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.DnsTemplateFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportDnsTemplates requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportDnsTemplatesCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseDnsTemplate> records = new java.util.Iterator<com.realtimeregister.model.SparseDnsTemplate>() {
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
                return new ApiException("the export of listDnsTemplates could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseDnsTemplate next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseDnsTemplate.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseDnsTemplate: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for listDnsZones
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/listDnsZones/">API reference</a>
     */
    private okhttp3.Call listDnsZonesCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsZoneFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DnsZoneFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listDnsZonesCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listDnsZonesCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsZoneFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DnsZoneFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/dns/zones";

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
     * List DNS zones
     * Used to list and search DNS zones. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>deletionDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>service</td><td>Enum</td><td>✓</td></tr><tr><td>template</td><td>String</td><td>✓</td></tr><tr><td>master</td><td>String</td><td>✓</td></tr><tr><td>dnssec</td><td>Boolean</td><td>✓</td></tr><tr><td>ns</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>managed</td><td>Boolean</td><td>✓</td></tr><tr><td>content</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>publicKey</td><td>List &lt;String&gt;</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.DnsZoneFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return DnsZonesList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/listDnsZones/">API reference</a>
     */
    private DnsZonesList listDnsZones(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsZoneFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DnsZoneFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<DnsZonesList> localVarResp = listDnsZonesWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List DNS zones
     * Used to list and search DNS zones. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>deletionDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>service</td><td>Enum</td><td>✓</td></tr><tr><td>template</td><td>String</td><td>✓</td></tr><tr><td>master</td><td>String</td><td>✓</td></tr><tr><td>dnssec</td><td>Boolean</td><td>✓</td></tr><tr><td>ns</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>managed</td><td>Boolean</td><td>✓</td></tr><tr><td>content</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>publicKey</td><td>List &lt;String&gt;</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.DnsZoneFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/dns/listDnsZones/">API reference</a>
     */
    private ApiResponse<DnsZonesList> listDnsZonesWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsZoneFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DnsZoneFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listDnsZonesCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<DnsZonesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listDnsZonesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listDnsZones for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseDnsZonesList> listDnsZonesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.DnsZoneFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.DnsZoneFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listDnsZonesSparse requires a fields selection; call listDnsZones for the whole model");
        }
        okhttp3.Call localVarCall = listDnsZonesCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseDnsZonesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List DNS zones, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseDnsZonesList} is DnsZonesList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseDnsZonesList page = client.dns().listDnsZonesSparse(List.of(DnsZoneFields.fromText("...")),
     *         DnsZoneFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listDnsZones for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/listDnsZones/">API reference</a>
     */
    public com.realtimeregister.model.SparseDnsZonesList listDnsZonesSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.DnsZoneFilter> params) throws ApiException {
        return listDnsZonesSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listDnsZonesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listDnsZones for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseDnsZonesList> listDnsZonesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.DnsZoneFilter> params) throws ApiException {
        return listDnsZonesSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List DNS zones: one page.
     * Used to list and search DNS zones. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>deletionDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>service</td><td>Enum</td><td>✓</td></tr><tr><td>template</td><td>String</td><td>✓</td></tr><tr><td>master</td><td>String</td><td>✓</td></tr><tr><td>dnssec</td><td>Boolean</td><td>✓</td></tr><tr><td>ns</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>managed</td><td>Boolean</td><td>✓</td></tr><tr><td>content</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>publicKey</td><td>List &lt;String&gt;</td><td></td></tr></table>
     *
     * <pre>{@code
     * DnsZonesList page = client.dns().listDnsZones(DnsZoneFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.DnsZoneFilter} and
     * {@code DnsZoneFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listDnsZonesPages}; every record, page by page, {@code listDnsZonesAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/listDnsZones/">API reference</a>
     */
    public DnsZonesList listDnsZones(com.realtimeregister.ListingParams<com.realtimeregister.model.DnsZoneFilter> params) throws ApiException {
        return listDnsZones(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listDnsZones}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<DnsZonesList> listDnsZonesWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.DnsZoneFilter> params) throws ApiException {
        return listDnsZonesWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listDnsZones} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listDnsZones would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<DnsZonesList> listDnsZonesAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.DnsZoneFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listDnsZonesCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<DnsZonesList>(){}.getType();
        return localVarApiClient.<DnsZonesList, DnsZonesList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listDnsZones matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countDnsZones() throws ApiException {
        return countDnsZones(null, null);
    }

    /**
     * How many records listDnsZones matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countDnsZones(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsZoneFilter>> filter) throws ApiException {
        return countDnsZones(filter, null);
    }

    /**
     * How many records listDnsZones matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countDnsZones(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.DnsZoneFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listDnsZones(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listDnsZones: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listDnsZones, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listDnsZones would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportDnsZones}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<DnsZonesList> listDnsZonesPages(com.realtimeregister.ListingParams<com.realtimeregister.model.DnsZoneFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<DnsZonesList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private DnsZonesList pending;

            private void advance() {
                if (finished || pending != null) return;
                DnsZonesList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listDnsZones(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public DnsZonesList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                DnsZonesList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listDnsZones, page by page as the loop asks for them: the records
     * of {@link #listDnsZonesPages}, one after the other.
     *
     * <pre>{@code
     * for (DnsZone each : client.dns().listDnsZonesAll(DnsZoneFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.DnsZone> listDnsZonesAll(com.realtimeregister.ListingParams<com.realtimeregister.model.DnsZoneFilter> params) {
        final Iterable<DnsZonesList> pages = listDnsZonesPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.DnsZone>() {
            private final java.util.Iterator<DnsZonesList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.DnsZone> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.DnsZone next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listDnsZones to {@code sink} as it arrives, unparsed: one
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
    public long exportDnsZonesTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.DnsZoneFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportDnsZonesCall(fields, params);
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
                throw new ApiException("the export of listDnsZones could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportDnsZonesCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.DnsZoneFilter> params) {
        String localVarPath = "/dns/zones";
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
     * Every record listDnsZones matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listDnsZones would throw.
     *
     * <pre>{@code
     * try (Stream<SparseDnsZone> records = client.dns().exportDnsZones(
     *         List.of(DnsZoneFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseDnsZone> exportDnsZones(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneFields>> fields) {
        return exportDnsZones(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportDnsZones}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseDnsZone> exportDnsZones(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.DnsZoneFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.DnsZoneFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportDnsZones requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportDnsZonesCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseDnsZone> records = new java.util.Iterator<com.realtimeregister.model.SparseDnsZone>() {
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
                return new ApiException("the export of listDnsZones could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseDnsZone next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseDnsZone.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseDnsZone: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for retrieveDnsZone
     * @param zoneId The DNS zone ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/retrieveDnsZone/">API reference</a>
     */
    private okhttp3.Call retrieveDnsZoneCall(Long zoneId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return retrieveDnsZoneCallWithSelection(null, zoneId);
    }

    private okhttp3.Call retrieveDnsZoneCallWithSelection(String rtrFields, Long zoneId) {
        if (zoneId == null) {
            throw new IllegalArgumentException("zoneId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/dns/zones/{zoneId}/retrieve"
            .replace("{" + "zoneId" + "}", localVarApiClient.pathSegment("zoneId", zoneId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { zoneId, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Retrieve a zone from its master
     * Initiate a retrieval from the master. Normally this is initiated via DNS NOTIFY, this call can however be used for debugging purposes.
     * @param zoneId The DNS zone ID (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/retrieveDnsZone/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> retrieveDnsZone(Long zoneId) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(retrieveDnsZoneWithHttpInfo(zoneId));
    }

    /**
     * Retrieve a zone from its master
     * Initiate a retrieval from the master. Normally this is initiated via DNS NOTIFY, this call can however be used for debugging purposes.
     * @param zoneId The DNS zone ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/retrieveDnsZone/">API reference</a>
     */
    public ApiResponse<Void> retrieveDnsZoneWithHttpInfo(Long zoneId) throws ApiException {
        okhttp3.Call localVarCall = retrieveDnsZoneCall(zoneId);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Retrieve a zone from its master, without blocking: what {@link #retrieveDnsZone} returns, once the api answered.
     * Initiate a retrieval from the master. Normally this is initiated via DNS NOTIFY, this call can however be used for debugging purposes.
     * @param zoneId The DNS zone ID (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} retrieveDnsZone would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/retrieveDnsZone/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> retrieveDnsZoneAsync(Long zoneId) throws ApiException {
        okhttp3.Call localVarCall = retrieveDnsZoneCall(zoneId);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for updateDnsTemplate
     * @param name The name of the template (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/updateDnsTemplate/">API reference</a>
     */
    private okhttp3.Call updateDnsTemplateCall(String name, UpdateTemplateCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateDnsTemplateCallWithSelection(null, name, command);
    }

    private okhttp3.Call updateDnsTemplateCallWithSelection(String rtrFields, String name, UpdateTemplateCommand command) {
        if (name == null) {
            throw new IllegalArgumentException("name is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/dnstemplates/{name}/update"
            .replace("{" + "name" + "}", localVarApiClient.pathSegment("name", name.toString()))
            // the customer is client-level configuration, not an argument: the parameter
            // was lifted out of the signature and the {customer} segment is filled in here
            .replace("{" + "customer" + "}", localVarApiClient.pathSegment("customer", localVarApiClient.requireCustomer()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { name, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Update DNS template
     * Used to update a DNS template. <p>DNS templates can be linked to multiple zones. When a DNS-template is then updated, the update will be forced to all zones connected to that template.
     * @param name The name of the template (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/updateDnsTemplate/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> updateDnsTemplate(String name, UpdateTemplateCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateDnsTemplateWithHttpInfo(name, command));
    }

    /**
     * Update DNS template
     * Used to update a DNS template. <p>DNS templates can be linked to multiple zones. When a DNS-template is then updated, the update will be forced to all zones connected to that template.
     * @param name The name of the template (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/updateDnsTemplate/">API reference</a>
     */
    public ApiResponse<Void> updateDnsTemplateWithHttpInfo(String name, UpdateTemplateCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateDnsTemplateCall(name, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Update DNS template, without blocking: what {@link #updateDnsTemplate} returns, once the api answered.
     * Used to update a DNS template. <p>DNS templates can be linked to multiple zones. When a DNS-template is then updated, the update will be forced to all zones connected to that template.
     * @param name The name of the template (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateDnsTemplate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/updateDnsTemplate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> updateDnsTemplateAsync(String name, UpdateTemplateCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateDnsTemplateCall(name, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for updateDnsZone
     * @param zoneId The DNS zone ID (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/dns/updateDnsZone/">API reference</a>
     */
    private okhttp3.Call updateDnsZoneCall(Long zoneId, UpdateZoneCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateDnsZoneCallWithSelection(null, zoneId, command);
    }

    private okhttp3.Call updateDnsZoneCallWithSelection(String rtrFields, Long zoneId, UpdateZoneCommand command) {
        if (zoneId == null) {
            throw new IllegalArgumentException("zoneId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/dns/zones/{zoneId}/update"
            .replace("{" + "zoneId" + "}", localVarApiClient.pathSegment("zoneId", zoneId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { zoneId, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Update DNS zone
     * Used to update a DNS zone. For managed zones this call is also available on the url <code>/domains/{domainName}/zone/update</code>. <p>For managed zones the name servers and DNSSEC settings can only be changed through <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">domain update</a>.
     * @param zoneId The DNS zone ID (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/updateDnsZone/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> updateDnsZone(Long zoneId, UpdateZoneCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateDnsZoneWithHttpInfo(zoneId, command));
    }

    /**
     * Update DNS zone
     * Used to update a DNS zone. For managed zones this call is also available on the url <code>/domains/{domainName}/zone/update</code>. <p>For managed zones the name servers and DNSSEC settings can only be changed through <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">domain update</a>.
     * @param zoneId The DNS zone ID (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/updateDnsZone/">API reference</a>
     */
    public ApiResponse<Void> updateDnsZoneWithHttpInfo(Long zoneId, UpdateZoneCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateDnsZoneCall(zoneId, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Update DNS zone, without blocking: what {@link #updateDnsZone} returns, once the api answered.
     * Used to update a DNS zone. For managed zones this call is also available on the url <code>/domains/{domainName}/zone/update</code>. <p>For managed zones the name servers and DNSSEC settings can only be changed through <a href="https://realtimeregister.com/docs/api/domains/updateDomain/">domain update</a>.
     * @param zoneId The DNS zone ID (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateDnsZone would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/dns/updateDnsZone/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> updateDnsZoneAsync(Long zoneId, UpdateZoneCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateDnsZoneCall(zoneId, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
}
