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
import com.realtimeregister.model.ProviderDowntime;
import com.realtimeregister.model.ProviderDowntimesList;
import com.realtimeregister.model.ProvidersList;
import com.realtimeregister.model.Registry;
import com.realtimeregister.model.RegistryAccount;
import com.realtimeregister.model.RegistryAccountsList;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.TldInfo;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Providers operations: {@code client.providers()} of a {@link RealtimeRegisterClient}.
 */
public final class ProvidersApi {
    private final ApiClient localVarApiClient;

    ProvidersApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for getProvider
     * @param name The name of the provider (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/providers/getProvider/">API reference</a>
     */
    private okhttp3.Call getProviderCall(String name) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getProviderCallWithSelection(null, name);
    }

    private okhttp3.Call getProviderCallWithSelection(String rtrFields, String name) {
        if (name == null) {
            throw new IllegalArgumentException("name is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/providers/REGISTRY/{name}"
            .replace("{" + "name" + "}", localVarApiClient.pathSegment("name", name.toString()));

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
     * Get provider
     * Used to get a provider
     * @param name The name of the provider (required)
     * @return Registry
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getProvider/">API reference</a>
     */
    public Registry getProvider(String name) throws ApiException {
        ApiResponse<Registry> localVarResp = getProviderWithHttpInfo(name);
        return localVarResp.getData();
    }

    /**
     * Get provider
     * Used to get a provider
     * @param name The name of the provider (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getProvider/">API reference</a>
     */
    public ApiResponse<Registry> getProviderWithHttpInfo(String name) throws ApiException {
        okhttp3.Call localVarCall = getProviderCall(name);
        Type localVarReturnType = new TypeToken<Registry>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get provider, without blocking: what {@link #getProvider} returns, once the api answered.
     * Used to get a provider
     * @param name The name of the provider (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getProvider would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getProvider/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<Registry> getProviderAsync(String name) throws ApiException {
        okhttp3.Call localVarCall = getProviderCall(name);
        Type localVarReturnType = new TypeToken<Registry>(){}.getType();
        return localVarApiClient.<Registry, Registry>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getProvider with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseRegistry} is Registry with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getProvider for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getProvider/">API reference</a>
     */
    public com.realtimeregister.model.SparseRegistry getProviderSparse(String name, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryFields>> fields) throws ApiException {
        return getProviderSparseWithHttpInfo(name, fields).getData();
    }

    /**
     * {@link #getProviderSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getProvider for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseRegistry> getProviderSparseWithHttpInfo(String name, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getProviderSparse requires a fields selection; call getProvider for the whole model");
        }
        okhttp3.Call localVarCall = getProviderCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), name);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseRegistry>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * getProvider, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain getProvider never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param name The name of the provider (required)
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Registry getProviderCached(String name) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "getProvider", name);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<Registry>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                Registry cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        Registry result = getProvider(name);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for getProviderDowntimeWindow
     * @param id The downtime ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/providers/getProviderDowntimeWindow/">API reference</a>
     */
    private okhttp3.Call getProviderDowntimeWindowCall(Long id) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getProviderDowntimeWindowCallWithSelection(null, id);
    }

    private okhttp3.Call getProviderDowntimeWindowCallWithSelection(String rtrFields, Long id) {
        if (id == null) {
            throw new IllegalArgumentException("id is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/providers/downtime/{id}"
            .replace("{" + "id" + "}", localVarApiClient.pathSegment("id", id.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { id, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get provider downtime
     * Used to get a provider downtime window
     * @param id The downtime ID (required)
     * @return ProviderDowntime
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getProviderDowntimeWindow/">API reference</a>
     */
    public ProviderDowntime getProviderDowntimeWindow(Long id) throws ApiException {
        ApiResponse<ProviderDowntime> localVarResp = getProviderDowntimeWindowWithHttpInfo(id);
        return localVarResp.getData();
    }

    /**
     * Get provider downtime
     * Used to get a provider downtime window
     * @param id The downtime ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getProviderDowntimeWindow/">API reference</a>
     */
    public ApiResponse<ProviderDowntime> getProviderDowntimeWindowWithHttpInfo(Long id) throws ApiException {
        okhttp3.Call localVarCall = getProviderDowntimeWindowCall(id);
        Type localVarReturnType = new TypeToken<ProviderDowntime>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get provider downtime, without blocking: what {@link #getProviderDowntimeWindow} returns, once the api answered.
     * Used to get a provider downtime window
     * @param id The downtime ID (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getProviderDowntimeWindow would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getProviderDowntimeWindow/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<ProviderDowntime> getProviderDowntimeWindowAsync(Long id) throws ApiException {
        okhttp3.Call localVarCall = getProviderDowntimeWindowCall(id);
        Type localVarReturnType = new TypeToken<ProviderDowntime>(){}.getType();
        return localVarApiClient.<ProviderDowntime, ProviderDowntime>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getProviderDowntimeWindow with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseProviderDowntime} is ProviderDowntime with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getProviderDowntimeWindow for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getProviderDowntimeWindow/">API reference</a>
     */
    public com.realtimeregister.model.SparseProviderDowntime getProviderDowntimeWindowSparse(Long id, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProviderDowntimeFields>> fields) throws ApiException {
        return getProviderDowntimeWindowSparseWithHttpInfo(id, fields).getData();
    }

    /**
     * {@link #getProviderDowntimeWindowSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getProviderDowntimeWindow for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseProviderDowntime> getProviderDowntimeWindowSparseWithHttpInfo(Long id, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProviderDowntimeFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getProviderDowntimeWindowSparse requires a fields selection; call getProviderDowntimeWindow for the whole model");
        }
        okhttp3.Call localVarCall = getProviderDowntimeWindowCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), id);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseProviderDowntime>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for getRegistryAccount
     * @param registry The name of the registry (required)
     * @param loginName The registry account login name (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/providers/getRegistryAccount/">API reference</a>
     */
    private okhttp3.Call getRegistryAccountCall(String registry, String loginName) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getRegistryAccountCallWithSelection(null, registry, loginName);
    }

    private okhttp3.Call getRegistryAccountCallWithSelection(String rtrFields, String registry, String loginName) {
        if (registry == null) {
            throw new IllegalArgumentException("registry is required");
        }
        if (loginName == null) {
            throw new IllegalArgumentException("loginName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/registryAccounts/{registry}/{loginName}"
            .replace("{" + "registry" + "}", localVarApiClient.pathSegment("registry", registry.toString()))
            .replace("{" + "loginName" + "}", localVarApiClient.pathSegment("loginName", loginName.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { registry, loginName, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get registry account
     * Used to get a registry account
     * @param registry The name of the registry (required)
     * @param loginName The registry account login name (required)
     * @return RegistryAccount
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getRegistryAccount/">API reference</a>
     */
    public RegistryAccount getRegistryAccount(String registry, String loginName) throws ApiException {
        ApiResponse<RegistryAccount> localVarResp = getRegistryAccountWithHttpInfo(registry, loginName);
        return localVarResp.getData();
    }

    /**
     * Get registry account
     * Used to get a registry account
     * @param registry The name of the registry (required)
     * @param loginName The registry account login name (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getRegistryAccount/">API reference</a>
     */
    public ApiResponse<RegistryAccount> getRegistryAccountWithHttpInfo(String registry, String loginName) throws ApiException {
        okhttp3.Call localVarCall = getRegistryAccountCall(registry, loginName);
        Type localVarReturnType = new TypeToken<RegistryAccount>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get registry account, without blocking: what {@link #getRegistryAccount} returns, once the api answered.
     * Used to get a registry account
     * @param registry The name of the registry (required)
     * @param loginName The registry account login name (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getRegistryAccount would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getRegistryAccount/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<RegistryAccount> getRegistryAccountAsync(String registry, String loginName) throws ApiException {
        okhttp3.Call localVarCall = getRegistryAccountCall(registry, loginName);
        Type localVarReturnType = new TypeToken<RegistryAccount>(){}.getType();
        return localVarApiClient.<RegistryAccount, RegistryAccount>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getRegistryAccount with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseRegistryAccount} is RegistryAccount with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getRegistryAccount for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/getRegistryAccount/">API reference</a>
     */
    public com.realtimeregister.model.SparseRegistryAccount getRegistryAccountSparse(String registry, String loginName, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryAccountFields>> fields) throws ApiException {
        return getRegistryAccountSparseWithHttpInfo(registry, loginName, fields).getData();
    }

    /**
     * {@link #getRegistryAccountSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getRegistryAccount for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseRegistryAccount> getRegistryAccountSparseWithHttpInfo(String registry, String loginName, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryAccountFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getRegistryAccountSparse requires a fields selection; call getRegistryAccount for the whole model");
        }
        okhttp3.Call localVarCall = getRegistryAccountCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), registry, loginName);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseRegistryAccount>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * getRegistryAccount, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain getRegistryAccount never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param registry The name of the registry (required)
     * @param loginName The registry account login name (required)
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public RegistryAccount getRegistryAccountCached(String registry, String loginName) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "getRegistryAccount", registry, loginName);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<RegistryAccount>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                RegistryAccount cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        RegistryAccount result = getRegistryAccount(registry, loginName);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for infoTld
     * @param tld The tld without any dot (.) (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/providers/infoTld/">API reference</a>
     */
    private okhttp3.Call infoTldCall(String tld) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return infoTldCallWithSelection(null, tld);
    }

    private okhttp3.Call infoTldCallWithSelection(String rtrFields, String tld) {
        if (tld == null) {
            throw new IllegalArgumentException("tld is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/tlds/{tld}/info"
            .replace("{" + "tld" + "}", localVarApiClient.pathSegment("tld", tld.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { tld, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Tld info
     * Used to get TLD metadata.
     * @param tld The tld without any dot (.) (required)
     * @return TldInfo
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/infoTld/">API reference</a>
     */
    public TldInfo infoTld(String tld) throws ApiException {
        ApiResponse<TldInfo> localVarResp = infoTldWithHttpInfo(tld);
        return localVarResp.getData();
    }

    /**
     * Tld info
     * Used to get TLD metadata.
     * @param tld The tld without any dot (.) (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/infoTld/">API reference</a>
     */
    public ApiResponse<TldInfo> infoTldWithHttpInfo(String tld) throws ApiException {
        okhttp3.Call localVarCall = infoTldCall(tld);
        Type localVarReturnType = new TypeToken<TldInfo>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Tld info, without blocking: what {@link #infoTld} returns, once the api answered.
     * Used to get TLD metadata.
     * @param tld The tld without any dot (.) (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} infoTld would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/infoTld/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<TldInfo> infoTldAsync(String tld) throws ApiException {
        okhttp3.Call localVarCall = infoTldCall(tld);
        Type localVarReturnType = new TypeToken<TldInfo>(){}.getType();
        return localVarApiClient.<TldInfo, TldInfo>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }

    /**
     * infoTld, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain infoTld never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param tld The tld without any dot (.) (required)
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public TldInfo infoTldCached(String tld) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "infoTld", tld);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<TldInfo>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                TldInfo cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        TldInfo result = infoTld(tld);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for listProviderDowntimeWindows
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/providers/listProviderDowntimeWindows/">API reference</a>
     */
    private okhttp3.Call listProviderDowntimeWindowsCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderDowntimeWindowFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProviderDowntimeWindowFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listProviderDowntimeWindowsCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listProviderDowntimeWindowsCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderDowntimeWindowFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProviderDowntimeWindowFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/providers/downtime";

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
     * List provider downtime windows
     * Used to list and search provider downtime windows. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>startDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>endDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.ProviderDowntimeWindowFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return ProviderDowntimesList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/listProviderDowntimeWindows/">API reference</a>
     */
    private ProviderDowntimesList listProviderDowntimeWindows(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderDowntimeWindowFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProviderDowntimeWindowFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<ProviderDowntimesList> localVarResp = listProviderDowntimeWindowsWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List provider downtime windows
     * Used to list and search provider downtime windows. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>startDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>endDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.ProviderDowntimeWindowFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/providers/listProviderDowntimeWindows/">API reference</a>
     */
    private ApiResponse<ProviderDowntimesList> listProviderDowntimeWindowsWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderDowntimeWindowFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProviderDowntimeWindowFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listProviderDowntimeWindowsCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<ProviderDowntimesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listProviderDowntimeWindowsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listProviderDowntimeWindows for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseProviderDowntimesList> listProviderDowntimeWindowsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProviderDowntimeFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderDowntimeWindowFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProviderDowntimeWindowFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listProviderDowntimeWindowsSparse requires a fields selection; call listProviderDowntimeWindows for the whole model");
        }
        okhttp3.Call localVarCall = listProviderDowntimeWindowsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseProviderDowntimesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List provider downtime windows, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseProviderDowntimesList} is ProviderDowntimesList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseProviderDowntimesList page = client.providers().listProviderDowntimeWindowsSparse(List.of(ProviderDowntimeFields.fromText("...")),
     *         ProviderDowntimeWindowFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listProviderDowntimeWindows for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/listProviderDowntimeWindows/">API reference</a>
     */
    public com.realtimeregister.model.SparseProviderDowntimesList listProviderDowntimeWindowsSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProviderDowntimeFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) throws ApiException {
        return listProviderDowntimeWindowsSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listProviderDowntimeWindowsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listProviderDowntimeWindows for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseProviderDowntimesList> listProviderDowntimeWindowsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProviderDowntimeFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) throws ApiException {
        return listProviderDowntimeWindowsSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List provider downtime windows: one page.
     * Used to list and search provider downtime windows. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>startDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>endDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * ProviderDowntimesList page = client.providers().listProviderDowntimeWindows(ProviderDowntimeWindowFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.ProviderDowntimeWindowFilter} and
     * {@code ProviderDowntimeWindowFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listProviderDowntimeWindowsPages}; every record, page by page, {@code listProviderDowntimeWindowsAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/listProviderDowntimeWindows/">API reference</a>
     */
    public ProviderDowntimesList listProviderDowntimeWindows(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) throws ApiException {
        return listProviderDowntimeWindows(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listProviderDowntimeWindows}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<ProviderDowntimesList> listProviderDowntimeWindowsWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) throws ApiException {
        return listProviderDowntimeWindowsWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listProviderDowntimeWindows} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listProviderDowntimeWindows would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<ProviderDowntimesList> listProviderDowntimeWindowsAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listProviderDowntimeWindowsCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<ProviderDowntimesList>(){}.getType();
        return localVarApiClient.<ProviderDowntimesList, ProviderDowntimesList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listProviderDowntimeWindows matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countProviderDowntimeWindows() throws ApiException {
        return countProviderDowntimeWindows(null, null);
    }

    /**
     * How many records listProviderDowntimeWindows matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countProviderDowntimeWindows(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderDowntimeWindowFilter>> filter) throws ApiException {
        return countProviderDowntimeWindows(filter, null);
    }

    /**
     * How many records listProviderDowntimeWindows matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countProviderDowntimeWindows(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderDowntimeWindowFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listProviderDowntimeWindows(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listProviderDowntimeWindows: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listProviderDowntimeWindows, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listProviderDowntimeWindows would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportProviderDowntimeWindows}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<ProviderDowntimesList> listProviderDowntimeWindowsPages(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<ProviderDowntimesList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private ProviderDowntimesList pending;

            private void advance() {
                if (finished || pending != null) return;
                ProviderDowntimesList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listProviderDowntimeWindows(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public ProviderDowntimesList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                ProviderDowntimesList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listProviderDowntimeWindows, page by page as the loop asks for them: the records
     * of {@link #listProviderDowntimeWindowsPages}, one after the other.
     *
     * <pre>{@code
     * for (ProviderDowntime each : client.providers().listProviderDowntimeWindowsAll(ProviderDowntimeWindowFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.ProviderDowntime> listProviderDowntimeWindowsAll(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) {
        final Iterable<ProviderDowntimesList> pages = listProviderDowntimeWindowsPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.ProviderDowntime>() {
            private final java.util.Iterator<ProviderDowntimesList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.ProviderDowntime> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.ProviderDowntime next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listProviderDowntimeWindows to {@code sink} as it arrives, unparsed: one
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
    public long exportProviderDowntimeWindowsTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProviderDowntimeFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportProviderDowntimeWindowsCall(fields, params);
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
                throw new ApiException("the export of listProviderDowntimeWindows could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportProviderDowntimeWindowsCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProviderDowntimeFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) {
        String localVarPath = "/providers/downtime";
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
     * Every record listProviderDowntimeWindows matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listProviderDowntimeWindows would throw.
     *
     * <pre>{@code
     * try (Stream<SparseProviderDowntime> records = client.providers().exportProviderDowntimeWindows(
     *         List.of(ProviderDowntimeFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseProviderDowntime> exportProviderDowntimeWindows(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProviderDowntimeFields>> fields) {
        return exportProviderDowntimeWindows(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportProviderDowntimeWindows}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseProviderDowntime> exportProviderDowntimeWindows(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ProviderDowntimeFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportProviderDowntimeWindows requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportProviderDowntimeWindowsCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseProviderDowntime> records = new java.util.Iterator<com.realtimeregister.model.SparseProviderDowntime>() {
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
                return new ApiException("the export of listProviderDowntimeWindows could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseProviderDowntime next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseProviderDowntime.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseProviderDowntime: " + notItsShape.getMessage(), notItsShape);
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
     * listProviderDowntimeWindows, answered from the client's cache for up to 1800 seconds, as the api
     * declares for this reference data. The plain listProviderDowntimeWindows never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param params the listing's filter, order, page and query
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ProviderDowntimesList listProviderDowntimeWindowsCached(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderDowntimeWindowFilter> params) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "listProviderDowntimeWindows", params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<ProviderDowntimesList>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                ProviderDowntimesList cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        ProviderDowntimesList result = listProviderDowntimeWindows(params);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(1800));
        return result;
    }
    /**
     * Build call for listProviders
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/providers/listProviders/">API reference</a>
     */
    private okhttp3.Call listProvidersCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProviderFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listProvidersCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listProvidersCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProviderFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/providers";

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
     * List providers
     * Used to list and search providers. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>providerType</td><td>Enum</td><td>✓</td></tr><tr><td>tlds</td><td>List &lt;String&gt;</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.ProviderFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return ProvidersList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/listProviders/">API reference</a>
     */
    private ProvidersList listProviders(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProviderFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<ProvidersList> localVarResp = listProvidersWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List providers
     * Used to list and search providers. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>providerType</td><td>Enum</td><td>✓</td></tr><tr><td>tlds</td><td>List &lt;String&gt;</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.ProviderFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/providers/listProviders/">API reference</a>
     */
    private ApiResponse<ProvidersList> listProvidersWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProviderFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listProvidersCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<ProvidersList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listProvidersSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listProviders for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseProvidersList> listProvidersSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ProviderFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listProvidersSparse requires a fields selection; call listProviders for the whole model");
        }
        okhttp3.Call localVarCall = listProvidersCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseProvidersList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List providers, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseProvidersList} is ProvidersList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseProvidersList page = client.providers().listProvidersSparse(List.of(RegistryFields.fromText("...")),
     *         ProviderFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listProviders for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/listProviders/">API reference</a>
     */
    public com.realtimeregister.model.SparseProvidersList listProvidersSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderFilter> params) throws ApiException {
        return listProvidersSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listProvidersSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listProviders for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseProvidersList> listProvidersSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderFilter> params) throws ApiException {
        return listProvidersSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List providers: one page.
     * Used to list and search providers. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>providerType</td><td>Enum</td><td>✓</td></tr><tr><td>tlds</td><td>List &lt;String&gt;</td><td></td></tr></table>
     *
     * <pre>{@code
     * ProvidersList page = client.providers().listProviders(ProviderFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.ProviderFilter} and
     * {@code ProviderFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listProvidersPages}; every record, page by page, {@code listProvidersAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/listProviders/">API reference</a>
     */
    public ProvidersList listProviders(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderFilter> params) throws ApiException {
        return listProviders(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listProviders}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<ProvidersList> listProvidersWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderFilter> params) throws ApiException {
        return listProvidersWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listProviders} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listProviders would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<ProvidersList> listProvidersAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listProvidersCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<ProvidersList>(){}.getType();
        return localVarApiClient.<ProvidersList, ProvidersList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listProviders matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countProviders() throws ApiException {
        return countProviders(null, null);
    }

    /**
     * How many records listProviders matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countProviders(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderFilter>> filter) throws ApiException {
        return countProviders(filter, null);
    }

    /**
     * How many records listProviders matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countProviders(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ProviderFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listProviders(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listProviders: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listProviders, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listProviders would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportProviders}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<ProvidersList> listProvidersPages(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<ProvidersList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private ProvidersList pending;

            private void advance() {
                if (finished || pending != null) return;
                ProvidersList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listProviders(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public ProvidersList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                ProvidersList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listProviders, page by page as the loop asks for them: the records
     * of {@link #listProvidersPages}, one after the other.
     *
     * <pre>{@code
     * for (Registry each : client.providers().listProvidersAll(ProviderFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.Registry> listProvidersAll(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderFilter> params) {
        final Iterable<ProvidersList> pages = listProvidersPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.Registry>() {
            private final java.util.Iterator<ProvidersList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.Registry> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.Registry next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listProviders to {@code sink} as it arrives, unparsed: one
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
    public long exportProvidersTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ProviderFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportProvidersCall(fields, params);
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
                throw new ApiException("the export of listProviders could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportProvidersCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ProviderFilter> params) {
        String localVarPath = "/providers";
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
     * Every record listProviders matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listProviders would throw.
     *
     * <pre>{@code
     * try (Stream<SparseRegistry> records = client.providers().exportProviders(
     *         List.of(RegistryFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseRegistry> exportProviders(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryFields>> fields) {
        return exportProviders(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportProviders}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseRegistry> exportProviders(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ProviderFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportProviders requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportProvidersCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseRegistry> records = new java.util.Iterator<com.realtimeregister.model.SparseRegistry>() {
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
                return new ApiException("the export of listProviders could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseRegistry next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseRegistry.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseRegistry: " + notItsShape.getMessage(), notItsShape);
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
     * listProviders, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain listProviders never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param params the listing's filter, order, page and query
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ProvidersList listProvidersCached(com.realtimeregister.ListingParams<com.realtimeregister.model.ProviderFilter> params) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "listProviders", params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<ProvidersList>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                ProvidersList cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        ProvidersList result = listProviders(params);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for listRegistryAccounts
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/providers/listRegistryAccounts/">API reference</a>
     */
    private okhttp3.Call listRegistryAccountsCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.RegistryAccountFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.RegistryAccountFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listRegistryAccountsCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listRegistryAccountsCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.RegistryAccountFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.RegistryAccountFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/registryAccounts";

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
     * List registry accounts
     * Used to list and search registry accounts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>registry</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>loginName</td><td>String</td><td>✓</td></tr><tr><td>sendWdrpNotifications</td><td>Boolean</td><td>✓</td></tr><tr><td>sendErrpNotifications</td><td>Boolean</td><td>✓</td></tr><tr><td>showRdapReseller</td><td>Boolean</td><td>✓</td></tr><tr><td>ianaId</td><td>Integer</td><td>✓</td></tr><tr><td>registrarIdentifier</td><td>String</td><td>✓</td></tr><tr><td>registrarSignature</td><td>String</td><td>✓</td></tr><tr><td>renamedHostDomain</td><td>String</td><td>✓</td></tr><tr><td>validationCategory</td><td>String</td><td>✓</td></tr><tr><td>registrantChangeApprovalRequired</td><td>Boolean</td><td>✓</td></tr><tr><td>registrantChangeTransferLock</td><td>Boolean</td><td>✓</td></tr><tr><td>allowDesignatedAgent</td><td>Enum</td><td>✓</td></tr><tr><td>owner</td><td>String</td><td>✓</td></tr><tr><td>tlds</td><td>List &lt;String&gt;</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.RegistryAccountFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return RegistryAccountsList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/listRegistryAccounts/">API reference</a>
     */
    private RegistryAccountsList listRegistryAccounts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.RegistryAccountFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.RegistryAccountFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<RegistryAccountsList> localVarResp = listRegistryAccountsWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List registry accounts
     * Used to list and search registry accounts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>registry</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>loginName</td><td>String</td><td>✓</td></tr><tr><td>sendWdrpNotifications</td><td>Boolean</td><td>✓</td></tr><tr><td>sendErrpNotifications</td><td>Boolean</td><td>✓</td></tr><tr><td>showRdapReseller</td><td>Boolean</td><td>✓</td></tr><tr><td>ianaId</td><td>Integer</td><td>✓</td></tr><tr><td>registrarIdentifier</td><td>String</td><td>✓</td></tr><tr><td>registrarSignature</td><td>String</td><td>✓</td></tr><tr><td>renamedHostDomain</td><td>String</td><td>✓</td></tr><tr><td>validationCategory</td><td>String</td><td>✓</td></tr><tr><td>registrantChangeApprovalRequired</td><td>Boolean</td><td>✓</td></tr><tr><td>registrantChangeTransferLock</td><td>Boolean</td><td>✓</td></tr><tr><td>allowDesignatedAgent</td><td>Enum</td><td>✓</td></tr><tr><td>owner</td><td>String</td><td>✓</td></tr><tr><td>tlds</td><td>List &lt;String&gt;</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.RegistryAccountFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/providers/listRegistryAccounts/">API reference</a>
     */
    private ApiResponse<RegistryAccountsList> listRegistryAccountsWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.RegistryAccountFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.RegistryAccountFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listRegistryAccountsCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<RegistryAccountsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listRegistryAccountsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listRegistryAccounts for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseRegistryAccountsList> listRegistryAccountsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryAccountFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.RegistryAccountFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.RegistryAccountFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listRegistryAccountsSparse requires a fields selection; call listRegistryAccounts for the whole model");
        }
        okhttp3.Call localVarCall = listRegistryAccountsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseRegistryAccountsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List registry accounts, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseRegistryAccountsList} is RegistryAccountsList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseRegistryAccountsList page = client.providers().listRegistryAccountsSparse(List.of(RegistryAccountFields.fromText("...")),
     *         RegistryAccountFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listRegistryAccounts for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/listRegistryAccounts/">API reference</a>
     */
    public com.realtimeregister.model.SparseRegistryAccountsList listRegistryAccountsSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryAccountFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.RegistryAccountFilter> params) throws ApiException {
        return listRegistryAccountsSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listRegistryAccountsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listRegistryAccounts for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseRegistryAccountsList> listRegistryAccountsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryAccountFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.RegistryAccountFilter> params) throws ApiException {
        return listRegistryAccountsSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List registry accounts: one page.
     * Used to list and search registry accounts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>registry</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>loginName</td><td>String</td><td>✓</td></tr><tr><td>sendWdrpNotifications</td><td>Boolean</td><td>✓</td></tr><tr><td>sendErrpNotifications</td><td>Boolean</td><td>✓</td></tr><tr><td>showRdapReseller</td><td>Boolean</td><td>✓</td></tr><tr><td>ianaId</td><td>Integer</td><td>✓</td></tr><tr><td>registrarIdentifier</td><td>String</td><td>✓</td></tr><tr><td>registrarSignature</td><td>String</td><td>✓</td></tr><tr><td>renamedHostDomain</td><td>String</td><td>✓</td></tr><tr><td>validationCategory</td><td>String</td><td>✓</td></tr><tr><td>registrantChangeApprovalRequired</td><td>Boolean</td><td>✓</td></tr><tr><td>registrantChangeTransferLock</td><td>Boolean</td><td>✓</td></tr><tr><td>allowDesignatedAgent</td><td>Enum</td><td>✓</td></tr><tr><td>owner</td><td>String</td><td>✓</td></tr><tr><td>tlds</td><td>List &lt;String&gt;</td><td></td></tr></table>
     *
     * <pre>{@code
     * RegistryAccountsList page = client.providers().listRegistryAccounts(RegistryAccountFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.RegistryAccountFilter} and
     * {@code RegistryAccountFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listRegistryAccountsPages}; every record, page by page, {@code listRegistryAccountsAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/providers/listRegistryAccounts/">API reference</a>
     */
    public RegistryAccountsList listRegistryAccounts(com.realtimeregister.ListingParams<com.realtimeregister.model.RegistryAccountFilter> params) throws ApiException {
        return listRegistryAccounts(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listRegistryAccounts}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<RegistryAccountsList> listRegistryAccountsWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.RegistryAccountFilter> params) throws ApiException {
        return listRegistryAccountsWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listRegistryAccounts} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listRegistryAccounts would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<RegistryAccountsList> listRegistryAccountsAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.RegistryAccountFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listRegistryAccountsCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<RegistryAccountsList>(){}.getType();
        return localVarApiClient.<RegistryAccountsList, RegistryAccountsList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listRegistryAccounts matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countRegistryAccounts() throws ApiException {
        return countRegistryAccounts(null, null);
    }

    /**
     * How many records listRegistryAccounts matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countRegistryAccounts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.RegistryAccountFilter>> filter) throws ApiException {
        return countRegistryAccounts(filter, null);
    }

    /**
     * How many records listRegistryAccounts matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countRegistryAccounts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.RegistryAccountFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listRegistryAccounts(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listRegistryAccounts: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listRegistryAccounts, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listRegistryAccounts would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportRegistryAccounts}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<RegistryAccountsList> listRegistryAccountsPages(com.realtimeregister.ListingParams<com.realtimeregister.model.RegistryAccountFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<RegistryAccountsList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private RegistryAccountsList pending;

            private void advance() {
                if (finished || pending != null) return;
                RegistryAccountsList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listRegistryAccounts(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public RegistryAccountsList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                RegistryAccountsList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listRegistryAccounts, page by page as the loop asks for them: the records
     * of {@link #listRegistryAccountsPages}, one after the other.
     *
     * <pre>{@code
     * for (RegistryAccount each : client.providers().listRegistryAccountsAll(RegistryAccountFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.RegistryAccount> listRegistryAccountsAll(com.realtimeregister.ListingParams<com.realtimeregister.model.RegistryAccountFilter> params) {
        final Iterable<RegistryAccountsList> pages = listRegistryAccountsPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.RegistryAccount>() {
            private final java.util.Iterator<RegistryAccountsList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.RegistryAccount> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.RegistryAccount next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listRegistryAccounts to {@code sink} as it arrives, unparsed: one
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
    public long exportRegistryAccountsTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryAccountFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.RegistryAccountFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportRegistryAccountsCall(fields, params);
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
                throw new ApiException("the export of listRegistryAccounts could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportRegistryAccountsCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryAccountFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.RegistryAccountFilter> params) {
        String localVarPath = "/registryAccounts";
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
     * Every record listRegistryAccounts matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listRegistryAccounts would throw.
     *
     * <pre>{@code
     * try (Stream<SparseRegistryAccount> records = client.providers().exportRegistryAccounts(
     *         List.of(RegistryAccountFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseRegistryAccount> exportRegistryAccounts(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryAccountFields>> fields) {
        return exportRegistryAccounts(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportRegistryAccounts}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseRegistryAccount> exportRegistryAccounts(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.RegistryAccountFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.RegistryAccountFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportRegistryAccounts requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportRegistryAccountsCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseRegistryAccount> records = new java.util.Iterator<com.realtimeregister.model.SparseRegistryAccount>() {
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
                return new ApiException("the export of listRegistryAccounts could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseRegistryAccount next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseRegistryAccount.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseRegistryAccount: " + notItsShape.getMessage(), notItsShape);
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
     * listRegistryAccounts, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain listRegistryAccounts never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param params the listing's filter, order, page and query
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public RegistryAccountsList listRegistryAccountsCached(com.realtimeregister.ListingParams<com.realtimeregister.model.RegistryAccountFilter> params) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "listRegistryAccounts", params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<RegistryAccountsList>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                RegistryAccountsList cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        RegistryAccountsList result = listRegistryAccounts(params);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
}
