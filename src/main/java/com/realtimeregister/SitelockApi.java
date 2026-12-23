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

import com.realtimeregister.model.CreateSiteLockAccountCommand;
import com.realtimeregister.model.CreateSiteLockSiteCommand;
import com.realtimeregister.model.InternalSRSDetails;
import com.realtimeregister.model.ResetSiteLockAccountPasswordCommand;
import com.realtimeregister.model.SiteLockAccount;
import com.realtimeregister.model.SiteLockAccountsList;
import com.realtimeregister.model.SiteLockSite;
import com.realtimeregister.model.SiteLockSitesList;
import com.realtimeregister.model.SiteLockSsoResponse;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.UpdateSiteLockSiteCommand;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Sitelock operations: {@code client.sitelock()} of a {@link RealtimeRegisterClient}.
 */
public final class SitelockApi {
    private final ApiClient localVarApiClient;

    SitelockApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for createSiteLockAccount
     * @param username The username of the account (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockAccount/">API reference</a>
     */
    private okhttp3.Call createSiteLockAccountCall(String username, CreateSiteLockAccountCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return createSiteLockAccountCallWithSelection(null, username, command);
    }

    private okhttp3.Call createSiteLockAccountCallWithSelection(String rtrFields, String username, CreateSiteLockAccountCommand command) {
        if (username == null) {
            throw new IllegalArgumentException("username is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/sitelock/accounts/{username}"
            .replace("{" + "username" + "}", localVarApiClient.pathSegment("username", username.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { username, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Create Account
     * Used to create a new SiteLock account with a site
     * @param username The username of the account (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockAccount/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> createSiteLockAccount(String username, CreateSiteLockAccountCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(createSiteLockAccountWithHttpInfo(username, command));
    }

    /**
     * Create Account
     * Used to create a new SiteLock account with a site
     * @param username The username of the account (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockAccount/">API reference</a>
     */
    public ApiResponse<Void> createSiteLockAccountWithHttpInfo(String username, CreateSiteLockAccountCommand command) throws ApiException {
        okhttp3.Call localVarCall = createSiteLockAccountCall(username, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Create Account, without blocking: what {@link #createSiteLockAccount} returns, once the api answered.
     * Used to create a new SiteLock account with a site
     * @param username The username of the account (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} createSiteLockAccount would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockAccount/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> createSiteLockAccountAsync(String username, CreateSiteLockAccountCommand command) throws ApiException {
        okhttp3.Call localVarCall = createSiteLockAccountCall(username, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What createSiteLockAccount would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param username The username of the account (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockAccount/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse createSiteLockAccountAsQuote(String username, CreateSiteLockAccountCommand command) throws ApiException {
        return createSiteLockAccountAsQuoteWithHttpInfo(username, command).getData();
    }

    /**
     * {@link #createSiteLockAccountAsQuote}, with the status and the headers of the answer.
     *
     * @param username The username of the account (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> createSiteLockAccountAsQuoteWithHttpInfo(String username, CreateSiteLockAccountCommand command) throws ApiException {
        if (username == null) {
            throw new IllegalArgumentException("username is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/sitelock/accounts/{username}"
            .replace("{" + "username" + "}", localVarApiClient.pathSegment("username", username.toString()));
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { username, });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for createSiteLockSite
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockSite/">API reference</a>
     */
    private okhttp3.Call createSiteLockSiteCall(String domainName, CreateSiteLockSiteCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return createSiteLockSiteCallWithSelection(null, domainName, command);
    }

    private okhttp3.Call createSiteLockSiteCallWithSelection(String rtrFields, String domainName, CreateSiteLockSiteCommand command) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/sitelock/sites/{domainName}"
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
     * Create Site
     * Used to create a new SiteLock site
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockSite/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> createSiteLockSite(String domainName, CreateSiteLockSiteCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(createSiteLockSiteWithHttpInfo(domainName, command));
    }

    /**
     * Create Site
     * Used to create a new SiteLock site
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockSite/">API reference</a>
     */
    public ApiResponse<Void> createSiteLockSiteWithHttpInfo(String domainName, CreateSiteLockSiteCommand command) throws ApiException {
        okhttp3.Call localVarCall = createSiteLockSiteCall(domainName, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Create Site, without blocking: what {@link #createSiteLockSite} returns, once the api answered.
     * Used to create a new SiteLock site
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} createSiteLockSite would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockSite/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> createSiteLockSiteAsync(String domainName, CreateSiteLockSiteCommand command) throws ApiException {
        okhttp3.Call localVarCall = createSiteLockSiteCall(domainName, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What createSiteLockSite would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockSite/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse createSiteLockSiteAsQuote(String domainName, CreateSiteLockSiteCommand command) throws ApiException {
        return createSiteLockSiteAsQuoteWithHttpInfo(domainName, command).getData();
    }

    /**
     * {@link #createSiteLockSiteAsQuote}, with the status and the headers of the answer.
     *
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> createSiteLockSiteAsQuoteWithHttpInfo(String domainName, CreateSiteLockSiteCommand command) throws ApiException {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/sitelock/sites/{domainName}"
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
     * Build call for createSiteLockSso
     * @param username The username of the account (required)
     * @param site The site to open after signing on (optional)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockSso/">API reference</a>
     */
    private okhttp3.Call createSiteLockSsoCall(String username, @Nullable String site) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return createSiteLockSsoCallWithSelection(null, username, site);
    }

    private okhttp3.Call createSiteLockSsoCallWithSelection(String rtrFields, String username, @Nullable String site) {
        if (username == null) {
            throw new IllegalArgumentException("username is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/sitelock/accounts/{username}/sso"
            .replace("{" + "username" + "}", localVarApiClient.pathSegment("username", username.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        if (site != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("site", site));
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { username, site, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Create SiteLock SSO
     * Used to create a single sign-on SiteLock url to login with.
     * @param username The username of the account (required)
     * @param site The site to open after signing on (optional)
     * @return SiteLockSsoResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockSso/">API reference</a>
     */
    public SiteLockSsoResponse createSiteLockSso(String username, @Nullable String site) throws ApiException {
        ApiResponse<SiteLockSsoResponse> localVarResp = createSiteLockSsoWithHttpInfo(username, site);
        return localVarResp.getData();
    }

    /**
     * Create SiteLock SSO
     * Used to create a single sign-on SiteLock url to login with.
     * @param username The username of the account (required)
     * @param site The site to open after signing on (optional)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockSso/">API reference</a>
     */
    public ApiResponse<SiteLockSsoResponse> createSiteLockSsoWithHttpInfo(String username, @Nullable String site) throws ApiException {
        okhttp3.Call localVarCall = createSiteLockSsoCall(username, site);
        Type localVarReturnType = new TypeToken<SiteLockSsoResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Create SiteLock SSO, without blocking: what {@link #createSiteLockSso} returns, once the api answered.
     * Used to create a single sign-on SiteLock url to login with.
     * @param username The username of the account (required)
     * @param site The site to open after signing on (optional)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} createSiteLockSso would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/createSiteLockSso/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<SiteLockSsoResponse> createSiteLockSsoAsync(String username, @Nullable String site) throws ApiException {
        okhttp3.Call localVarCall = createSiteLockSsoCall(username, site);
        Type localVarReturnType = new TypeToken<SiteLockSsoResponse>(){}.getType();
        return localVarApiClient.<SiteLockSsoResponse, SiteLockSsoResponse>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for deleteSiteLockAccount
     * @param username The username of the account (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/deleteSiteLockAccount/">API reference</a>
     */
    private okhttp3.Call deleteSiteLockAccountCall(String username) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return deleteSiteLockAccountCallWithSelection(null, username);
    }

    private okhttp3.Call deleteSiteLockAccountCallWithSelection(String rtrFields, String username) {
        if (username == null) {
            throw new IllegalArgumentException("username is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/sitelock/accounts/{username}"
            .replace("{" + "username" + "}", localVarApiClient.pathSegment("username", username.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { username, });
        return localVarApiClient.buildCall(localVarPath, "DELETE", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Delete SiteLock account
     * Used to delete a SiteLock account, all sites must be removed before a account can be deleted.
     * @param username The username of the account (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/deleteSiteLockAccount/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> deleteSiteLockAccount(String username) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(deleteSiteLockAccountWithHttpInfo(username));
    }

    /**
     * Delete SiteLock account
     * Used to delete a SiteLock account, all sites must be removed before a account can be deleted.
     * @param username The username of the account (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/deleteSiteLockAccount/">API reference</a>
     */
    public ApiResponse<Void> deleteSiteLockAccountWithHttpInfo(String username) throws ApiException {
        okhttp3.Call localVarCall = deleteSiteLockAccountCall(username);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Delete SiteLock account, without blocking: what {@link #deleteSiteLockAccount} returns, once the api answered.
     * Used to delete a SiteLock account, all sites must be removed before a account can be deleted.
     * @param username The username of the account (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} deleteSiteLockAccount would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/deleteSiteLockAccount/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> deleteSiteLockAccountAsync(String username) throws ApiException {
        okhttp3.Call localVarCall = deleteSiteLockAccountCall(username);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for deleteSiteLockSite
     * @param domainName The domain name of the site (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/deleteSiteLockSite/">API reference</a>
     */
    private okhttp3.Call deleteSiteLockSiteCall(String domainName) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return deleteSiteLockSiteCallWithSelection(null, domainName);
    }

    private okhttp3.Call deleteSiteLockSiteCallWithSelection(String rtrFields, String domainName) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/sitelock/sites/{domainName}"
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
     * Delete SiteLock site
     * Used to delete a SiteLock site and all its addOns
     * @param domainName The domain name of the site (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/deleteSiteLockSite/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> deleteSiteLockSite(String domainName) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(deleteSiteLockSiteWithHttpInfo(domainName));
    }

    /**
     * Delete SiteLock site
     * Used to delete a SiteLock site and all its addOns
     * @param domainName The domain name of the site (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/deleteSiteLockSite/">API reference</a>
     */
    public ApiResponse<Void> deleteSiteLockSiteWithHttpInfo(String domainName) throws ApiException {
        okhttp3.Call localVarCall = deleteSiteLockSiteCall(domainName);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Delete SiteLock site, without blocking: what {@link #deleteSiteLockSite} returns, once the api answered.
     * Used to delete a SiteLock site and all its addOns
     * @param domainName The domain name of the site (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} deleteSiteLockSite would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/deleteSiteLockSite/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> deleteSiteLockSiteAsync(String domainName) throws ApiException {
        okhttp3.Call localVarCall = deleteSiteLockSiteCall(domainName);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for getSiteLockAccount
     * @param username The username of the account (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/getSiteLockAccount/">API reference</a>
     */
    private okhttp3.Call getSiteLockAccountCall(String username) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getSiteLockAccountCallWithSelection(null, username);
    }

    private okhttp3.Call getSiteLockAccountCallWithSelection(String rtrFields, String username) {
        if (username == null) {
            throw new IllegalArgumentException("username is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/sitelock/accounts/{username}"
            .replace("{" + "username" + "}", localVarApiClient.pathSegment("username", username.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { username, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get SiteLock account
     * Used to get a SiteLock account
     * @param username The username of the account (required)
     * @return SiteLockAccount
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/getSiteLockAccount/">API reference</a>
     */
    public SiteLockAccount getSiteLockAccount(String username) throws ApiException {
        ApiResponse<SiteLockAccount> localVarResp = getSiteLockAccountWithHttpInfo(username);
        return localVarResp.getData();
    }

    /**
     * Get SiteLock account
     * Used to get a SiteLock account
     * @param username The username of the account (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/getSiteLockAccount/">API reference</a>
     */
    public ApiResponse<SiteLockAccount> getSiteLockAccountWithHttpInfo(String username) throws ApiException {
        okhttp3.Call localVarCall = getSiteLockAccountCall(username);
        Type localVarReturnType = new TypeToken<SiteLockAccount>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get SiteLock account, without blocking: what {@link #getSiteLockAccount} returns, once the api answered.
     * Used to get a SiteLock account
     * @param username The username of the account (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getSiteLockAccount would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/getSiteLockAccount/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<SiteLockAccount> getSiteLockAccountAsync(String username) throws ApiException {
        okhttp3.Call localVarCall = getSiteLockAccountCall(username);
        Type localVarReturnType = new TypeToken<SiteLockAccount>(){}.getType();
        return localVarApiClient.<SiteLockAccount, SiteLockAccount>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getSiteLockAccount with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseSiteLockAccount} is SiteLockAccount with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getSiteLockAccount for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/getSiteLockAccount/">API reference</a>
     */
    public com.realtimeregister.model.SparseSiteLockAccount getSiteLockAccountSparse(String username, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockAccountFields>> fields) throws ApiException {
        return getSiteLockAccountSparseWithHttpInfo(username, fields).getData();
    }

    /**
     * {@link #getSiteLockAccountSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getSiteLockAccount for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseSiteLockAccount> getSiteLockAccountSparseWithHttpInfo(String username, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockAccountFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getSiteLockAccountSparse requires a fields selection; call getSiteLockAccount for the whole model");
        }
        okhttp3.Call localVarCall = getSiteLockAccountCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), username);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseSiteLockAccount>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for getSiteLockSite
     * @param domainName The domain name of the site (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/getSiteLockSite/">API reference</a>
     */
    private okhttp3.Call getSiteLockSiteCall(String domainName) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getSiteLockSiteCallWithSelection(null, domainName);
    }

    private okhttp3.Call getSiteLockSiteCallWithSelection(String rtrFields, String domainName) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/sitelock/sites/{domainName}"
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
     * Get SiteLock site
     * Used to get a SiteLock site
     * @param domainName The domain name of the site (required)
     * @return SiteLockSite
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/getSiteLockSite/">API reference</a>
     */
    public SiteLockSite getSiteLockSite(String domainName) throws ApiException {
        ApiResponse<SiteLockSite> localVarResp = getSiteLockSiteWithHttpInfo(domainName);
        return localVarResp.getData();
    }

    /**
     * Get SiteLock site
     * Used to get a SiteLock site
     * @param domainName The domain name of the site (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/getSiteLockSite/">API reference</a>
     */
    public ApiResponse<SiteLockSite> getSiteLockSiteWithHttpInfo(String domainName) throws ApiException {
        okhttp3.Call localVarCall = getSiteLockSiteCall(domainName);
        Type localVarReturnType = new TypeToken<SiteLockSite>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get SiteLock site, without blocking: what {@link #getSiteLockSite} returns, once the api answered.
     * Used to get a SiteLock site
     * @param domainName The domain name of the site (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getSiteLockSite would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/getSiteLockSite/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<SiteLockSite> getSiteLockSiteAsync(String domainName) throws ApiException {
        okhttp3.Call localVarCall = getSiteLockSiteCall(domainName);
        Type localVarReturnType = new TypeToken<SiteLockSite>(){}.getType();
        return localVarApiClient.<SiteLockSite, SiteLockSite>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getSiteLockSite with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseSiteLockSite} is SiteLockSite with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getSiteLockSite for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/getSiteLockSite/">API reference</a>
     */
    public com.realtimeregister.model.SparseSiteLockSite getSiteLockSiteSparse(String domainName, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockSiteFields>> fields) throws ApiException {
        return getSiteLockSiteSparseWithHttpInfo(domainName, fields).getData();
    }

    /**
     * {@link #getSiteLockSiteSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getSiteLockSite for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseSiteLockSite> getSiteLockSiteSparseWithHttpInfo(String domainName, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockSiteFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getSiteLockSiteSparse requires a fields selection; call getSiteLockSite for the whole model");
        }
        okhttp3.Call localVarCall = getSiteLockSiteCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), domainName);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseSiteLockSite>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for listSiteLockAccounts
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/listSiteLockAccounts/">API reference</a>
     */
    private okhttp3.Call listSiteLockAccountsCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockAccountFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SiteLockAccountFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listSiteLockAccountsCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listSiteLockAccountsCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockAccountFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SiteLockAccountFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/sitelock/accounts";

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
     * List SiteLock accounts
     * Used to list SiteLock accounts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>username</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>site</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>plan</td><td>String</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.SiteLockAccountFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return SiteLockAccountsList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/listSiteLockAccounts/">API reference</a>
     */
    private SiteLockAccountsList listSiteLockAccounts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockAccountFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SiteLockAccountFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<SiteLockAccountsList> localVarResp = listSiteLockAccountsWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List SiteLock accounts
     * Used to list SiteLock accounts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>username</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>site</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>plan</td><td>String</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.SiteLockAccountFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/listSiteLockAccounts/">API reference</a>
     */
    private ApiResponse<SiteLockAccountsList> listSiteLockAccountsWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockAccountFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SiteLockAccountFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listSiteLockAccountsCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<SiteLockAccountsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listSiteLockAccountsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listSiteLockAccounts for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseSiteLockAccountsList> listSiteLockAccountsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockAccountFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockAccountFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SiteLockAccountFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listSiteLockAccountsSparse requires a fields selection; call listSiteLockAccounts for the whole model");
        }
        okhttp3.Call localVarCall = listSiteLockAccountsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseSiteLockAccountsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List SiteLock accounts, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseSiteLockAccountsList} is SiteLockAccountsList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseSiteLockAccountsList page = client.sitelock().listSiteLockAccountsSparse(List.of(SiteLockAccountFields.fromText("...")),
     *         SiteLockAccountFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listSiteLockAccounts for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/listSiteLockAccounts/">API reference</a>
     */
    public com.realtimeregister.model.SparseSiteLockAccountsList listSiteLockAccountsSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockAccountFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockAccountFilter> params) throws ApiException {
        return listSiteLockAccountsSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listSiteLockAccountsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listSiteLockAccounts for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseSiteLockAccountsList> listSiteLockAccountsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockAccountFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockAccountFilter> params) throws ApiException {
        return listSiteLockAccountsSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List SiteLock accounts: one page.
     * Used to list SiteLock accounts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>username</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>site</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>plan</td><td>String</td><td></td></tr></table>
     *
     * <pre>{@code
     * SiteLockAccountsList page = client.sitelock().listSiteLockAccounts(SiteLockAccountFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.SiteLockAccountFilter} and
     * {@code SiteLockAccountFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listSiteLockAccountsPages}; every record, page by page, {@code listSiteLockAccountsAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/listSiteLockAccounts/">API reference</a>
     */
    public SiteLockAccountsList listSiteLockAccounts(com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockAccountFilter> params) throws ApiException {
        return listSiteLockAccounts(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listSiteLockAccounts}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<SiteLockAccountsList> listSiteLockAccountsWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockAccountFilter> params) throws ApiException {
        return listSiteLockAccountsWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listSiteLockAccounts} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listSiteLockAccounts would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<SiteLockAccountsList> listSiteLockAccountsAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockAccountFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listSiteLockAccountsCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<SiteLockAccountsList>(){}.getType();
        return localVarApiClient.<SiteLockAccountsList, SiteLockAccountsList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listSiteLockAccounts matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countSiteLockAccounts() throws ApiException {
        return countSiteLockAccounts(null, null);
    }

    /**
     * How many records listSiteLockAccounts matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countSiteLockAccounts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockAccountFilter>> filter) throws ApiException {
        return countSiteLockAccounts(filter, null);
    }

    /**
     * How many records listSiteLockAccounts matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countSiteLockAccounts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockAccountFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listSiteLockAccounts(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listSiteLockAccounts: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listSiteLockAccounts, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listSiteLockAccounts would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportSiteLockAccounts}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<SiteLockAccountsList> listSiteLockAccountsPages(com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockAccountFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<SiteLockAccountsList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private SiteLockAccountsList pending;

            private void advance() {
                if (finished || pending != null) return;
                SiteLockAccountsList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listSiteLockAccounts(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public SiteLockAccountsList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                SiteLockAccountsList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listSiteLockAccounts, page by page as the loop asks for them: the records
     * of {@link #listSiteLockAccountsPages}, one after the other.
     *
     * <pre>{@code
     * for (SiteLockAccount each : client.sitelock().listSiteLockAccountsAll(SiteLockAccountFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.SiteLockAccount> listSiteLockAccountsAll(com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockAccountFilter> params) {
        final Iterable<SiteLockAccountsList> pages = listSiteLockAccountsPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.SiteLockAccount>() {
            private final java.util.Iterator<SiteLockAccountsList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.SiteLockAccount> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.SiteLockAccount next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listSiteLockAccounts to {@code sink} as it arrives, unparsed: one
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
    public long exportSiteLockAccountsTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockAccountFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.SiteLockAccountFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportSiteLockAccountsCall(fields, params);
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
                throw new ApiException("the export of listSiteLockAccounts could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportSiteLockAccountsCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockAccountFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.SiteLockAccountFilter> params) {
        String localVarPath = "/sitelock/accounts";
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
     * Every record listSiteLockAccounts matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listSiteLockAccounts would throw.
     *
     * <pre>{@code
     * try (Stream<SparseSiteLockAccount> records = client.sitelock().exportSiteLockAccounts(
     *         List.of(SiteLockAccountFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseSiteLockAccount> exportSiteLockAccounts(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockAccountFields>> fields) {
        return exportSiteLockAccounts(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportSiteLockAccounts}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseSiteLockAccount> exportSiteLockAccounts(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockAccountFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.SiteLockAccountFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportSiteLockAccounts requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportSiteLockAccountsCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseSiteLockAccount> records = new java.util.Iterator<com.realtimeregister.model.SparseSiteLockAccount>() {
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
                return new ApiException("the export of listSiteLockAccounts could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseSiteLockAccount next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseSiteLockAccount.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseSiteLockAccount: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for listSiteLockSites
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/listSiteLockSites/">API reference</a>
     */
    private okhttp3.Call listSiteLockSitesCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockSiteFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SiteLockSiteFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listSiteLockSitesCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listSiteLockSitesCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockSiteFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SiteLockSiteFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/sitelock/sites";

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
     * List SiteLock sites
     * Used to list SiteLock sites. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>domainName</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>renewalDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>account</td><td>String</td><td>✓</td></tr><tr><td>plan</td><td>String</td><td>✓</td></tr><tr><td>addOnId</td><td>List &lt;Integer&gt;</td><td></td></tr><tr><td>addOnRenewalDate</td><td>List &lt;Timestamp&gt;</td><td></td></tr><tr><td>addOnProduct</td><td>String</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.SiteLockSiteFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return SiteLockSitesList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/listSiteLockSites/">API reference</a>
     */
    private SiteLockSitesList listSiteLockSites(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockSiteFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SiteLockSiteFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<SiteLockSitesList> localVarResp = listSiteLockSitesWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List SiteLock sites
     * Used to list SiteLock sites. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>domainName</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>renewalDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>account</td><td>String</td><td>✓</td></tr><tr><td>plan</td><td>String</td><td>✓</td></tr><tr><td>addOnId</td><td>List &lt;Integer&gt;</td><td></td></tr><tr><td>addOnRenewalDate</td><td>List &lt;Timestamp&gt;</td><td></td></tr><tr><td>addOnProduct</td><td>String</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.SiteLockSiteFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/listSiteLockSites/">API reference</a>
     */
    private ApiResponse<SiteLockSitesList> listSiteLockSitesWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockSiteFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SiteLockSiteFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listSiteLockSitesCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<SiteLockSitesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listSiteLockSitesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listSiteLockSites for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseSiteLockSitesList> listSiteLockSitesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockSiteFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockSiteFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SiteLockSiteFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listSiteLockSitesSparse requires a fields selection; call listSiteLockSites for the whole model");
        }
        okhttp3.Call localVarCall = listSiteLockSitesCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseSiteLockSitesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List SiteLock sites, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseSiteLockSitesList} is SiteLockSitesList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseSiteLockSitesList page = client.sitelock().listSiteLockSitesSparse(List.of(SiteLockSiteFields.fromText("...")),
     *         SiteLockSiteFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listSiteLockSites for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/listSiteLockSites/">API reference</a>
     */
    public com.realtimeregister.model.SparseSiteLockSitesList listSiteLockSitesSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockSiteFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockSiteFilter> params) throws ApiException {
        return listSiteLockSitesSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listSiteLockSitesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listSiteLockSites for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseSiteLockSitesList> listSiteLockSitesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockSiteFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockSiteFilter> params) throws ApiException {
        return listSiteLockSitesSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List SiteLock sites: one page.
     * Used to list SiteLock sites. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>domainName</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>renewalDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>account</td><td>String</td><td>✓</td></tr><tr><td>plan</td><td>String</td><td>✓</td></tr><tr><td>addOnId</td><td>List &lt;Integer&gt;</td><td></td></tr><tr><td>addOnRenewalDate</td><td>List &lt;Timestamp&gt;</td><td></td></tr><tr><td>addOnProduct</td><td>String</td><td></td></tr></table>
     *
     * <pre>{@code
     * SiteLockSitesList page = client.sitelock().listSiteLockSites(SiteLockSiteFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.SiteLockSiteFilter} and
     * {@code SiteLockSiteFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listSiteLockSitesPages}; every record, page by page, {@code listSiteLockSitesAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/listSiteLockSites/">API reference</a>
     */
    public SiteLockSitesList listSiteLockSites(com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockSiteFilter> params) throws ApiException {
        return listSiteLockSites(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listSiteLockSites}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<SiteLockSitesList> listSiteLockSitesWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockSiteFilter> params) throws ApiException {
        return listSiteLockSitesWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listSiteLockSites} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listSiteLockSites would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<SiteLockSitesList> listSiteLockSitesAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockSiteFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listSiteLockSitesCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<SiteLockSitesList>(){}.getType();
        return localVarApiClient.<SiteLockSitesList, SiteLockSitesList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listSiteLockSites matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countSiteLockSites() throws ApiException {
        return countSiteLockSites(null, null);
    }

    /**
     * How many records listSiteLockSites matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countSiteLockSites(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockSiteFilter>> filter) throws ApiException {
        return countSiteLockSites(filter, null);
    }

    /**
     * How many records listSiteLockSites matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countSiteLockSites(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SiteLockSiteFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listSiteLockSites(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listSiteLockSites: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listSiteLockSites, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listSiteLockSites would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportSiteLockSites}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<SiteLockSitesList> listSiteLockSitesPages(com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockSiteFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<SiteLockSitesList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private SiteLockSitesList pending;

            private void advance() {
                if (finished || pending != null) return;
                SiteLockSitesList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listSiteLockSites(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public SiteLockSitesList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                SiteLockSitesList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listSiteLockSites, page by page as the loop asks for them: the records
     * of {@link #listSiteLockSitesPages}, one after the other.
     *
     * <pre>{@code
     * for (SiteLockSite each : client.sitelock().listSiteLockSitesAll(SiteLockSiteFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.SiteLockSite> listSiteLockSitesAll(com.realtimeregister.ListingParams<com.realtimeregister.model.SiteLockSiteFilter> params) {
        final Iterable<SiteLockSitesList> pages = listSiteLockSitesPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.SiteLockSite>() {
            private final java.util.Iterator<SiteLockSitesList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.SiteLockSite> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.SiteLockSite next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listSiteLockSites to {@code sink} as it arrives, unparsed: one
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
    public long exportSiteLockSitesTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockSiteFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.SiteLockSiteFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportSiteLockSitesCall(fields, params);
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
                throw new ApiException("the export of listSiteLockSites could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportSiteLockSitesCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockSiteFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.SiteLockSiteFilter> params) {
        String localVarPath = "/sitelock/sites";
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
     * Every record listSiteLockSites matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listSiteLockSites would throw.
     *
     * <pre>{@code
     * try (Stream<SparseSiteLockSite> records = client.sitelock().exportSiteLockSites(
     *         List.of(SiteLockSiteFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseSiteLockSite> exportSiteLockSites(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockSiteFields>> fields) {
        return exportSiteLockSites(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportSiteLockSites}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseSiteLockSite> exportSiteLockSites(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SiteLockSiteFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.SiteLockSiteFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportSiteLockSites requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportSiteLockSitesCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseSiteLockSite> records = new java.util.Iterator<com.realtimeregister.model.SparseSiteLockSite>() {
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
                return new ApiException("the export of listSiteLockSites could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseSiteLockSite next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseSiteLockSite.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseSiteLockSite: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for resetSiteLockAccountPassword
     * @param username The username of the account (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/resetSiteLockAccountPassword/">API reference</a>
     */
    private okhttp3.Call resetSiteLockAccountPasswordCall(String username, ResetSiteLockAccountPasswordCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return resetSiteLockAccountPasswordCallWithSelection(null, username, command);
    }

    private okhttp3.Call resetSiteLockAccountPasswordCallWithSelection(String rtrFields, String username, ResetSiteLockAccountPasswordCommand command) {
        if (username == null) {
            throw new IllegalArgumentException("username is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/sitelock/accounts/{username}/resetpassword"
            .replace("{" + "username" + "}", localVarApiClient.pathSegment("username", username.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { username, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Account password reset
     * Used to reset the password of a sitelock account.
     * @param username The username of the account (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/resetSiteLockAccountPassword/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> resetSiteLockAccountPassword(String username, ResetSiteLockAccountPasswordCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(resetSiteLockAccountPasswordWithHttpInfo(username, command));
    }

    /**
     * Account password reset
     * Used to reset the password of a sitelock account.
     * @param username The username of the account (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/resetSiteLockAccountPassword/">API reference</a>
     */
    public ApiResponse<Void> resetSiteLockAccountPasswordWithHttpInfo(String username, ResetSiteLockAccountPasswordCommand command) throws ApiException {
        okhttp3.Call localVarCall = resetSiteLockAccountPasswordCall(username, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Account password reset, without blocking: what {@link #resetSiteLockAccountPassword} returns, once the api answered.
     * Used to reset the password of a sitelock account.
     * @param username The username of the account (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} resetSiteLockAccountPassword would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/resetSiteLockAccountPassword/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> resetSiteLockAccountPasswordAsync(String username, ResetSiteLockAccountPasswordCommand command) throws ApiException {
        okhttp3.Call localVarCall = resetSiteLockAccountPasswordCall(username, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for updateSiteLockSite
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/updateSiteLockSite/">API reference</a>
     */
    private okhttp3.Call updateSiteLockSiteCall(String domainName, UpdateSiteLockSiteCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateSiteLockSiteCallWithSelection(null, domainName, command);
    }

    private okhttp3.Call updateSiteLockSiteCallWithSelection(String rtrFields, String domainName, UpdateSiteLockSiteCommand command) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/sitelock/sites/{domainName}/update"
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
     * Update Site
     * Used to update a SiteLock site
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/updateSiteLockSite/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> updateSiteLockSite(String domainName, UpdateSiteLockSiteCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateSiteLockSiteWithHttpInfo(domainName, command));
    }

    /**
     * Update Site
     * Used to update a SiteLock site
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/updateSiteLockSite/">API reference</a>
     */
    public ApiResponse<Void> updateSiteLockSiteWithHttpInfo(String domainName, UpdateSiteLockSiteCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateSiteLockSiteCall(domainName, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Update Site, without blocking: what {@link #updateSiteLockSite} returns, once the api answered.
     * Used to update a SiteLock site
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateSiteLockSite would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/updateSiteLockSite/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> updateSiteLockSiteAsync(String domainName, UpdateSiteLockSiteCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateSiteLockSiteCall(domainName, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What updateSiteLockSite would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/sitelock/updateSiteLockSite/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse updateSiteLockSiteAsQuote(String domainName, UpdateSiteLockSiteCommand command) throws ApiException {
        return updateSiteLockSiteAsQuoteWithHttpInfo(domainName, command).getData();
    }

    /**
     * {@link #updateSiteLockSiteAsQuote}, with the status and the headers of the answer.
     *
     * @param domainName The domain name of the site (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> updateSiteLockSiteAsQuoteWithHttpInfo(String domainName, UpdateSiteLockSiteCommand command) throws ApiException {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/sitelock/sites/{domainName}/update"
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
}
