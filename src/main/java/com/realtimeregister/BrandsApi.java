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

import com.realtimeregister.model.Brand;
import com.realtimeregister.model.BrandLocale;
import com.realtimeregister.model.BrandTemplate;
import com.realtimeregister.model.BrandTemplateName;
import com.realtimeregister.model.BrandTemplatePreview;
import com.realtimeregister.model.BrandTemplatesList;
import com.realtimeregister.model.BrandsList;
import com.realtimeregister.model.CreateBrandCommand;
import com.realtimeregister.model.InternalSRSDetails;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.UpdateBrandCommand;
import com.realtimeregister.model.UpdateBrandTemplateCommand;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Brands operations: {@code client.brands()} of a {@link RealtimeRegisterClient}.
 */
public final class BrandsApi {
    private final ApiClient localVarApiClient;

    BrandsApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for createBrand
     * @param handle The brand handle (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/brands/createBrand/">API reference</a>
     */
    private okhttp3.Call createBrandCall(String handle, CreateBrandCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return createBrandCallWithSelection(null, handle, command);
    }

    private okhttp3.Call createBrandCallWithSelection(String rtrFields, String handle, CreateBrandCommand command) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/brands/{handle}"
            .replace("{" + "handle" + "}", localVarApiClient.pathSegment("handle", handle.toString()))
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { handle, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Create Brand
     * Used to create a new brand
     * @param handle The brand handle (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/createBrand/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> createBrand(String handle, CreateBrandCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(createBrandWithHttpInfo(handle, command));
    }

    /**
     * Create Brand
     * Used to create a new brand
     * @param handle The brand handle (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/createBrand/">API reference</a>
     */
    public ApiResponse<Void> createBrandWithHttpInfo(String handle, CreateBrandCommand command) throws ApiException {
        okhttp3.Call localVarCall = createBrandCall(handle, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Create Brand, without blocking: what {@link #createBrand} returns, once the api answered.
     * Used to create a new brand
     * @param handle The brand handle (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} createBrand would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/createBrand/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> createBrandAsync(String handle, CreateBrandCommand command) throws ApiException {
        okhttp3.Call localVarCall = createBrandCall(handle, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for deleteBrand
     * @param handle The brand handle (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/brands/deleteBrand/">API reference</a>
     */
    private okhttp3.Call deleteBrandCall(String handle) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return deleteBrandCallWithSelection(null, handle);
    }

    private okhttp3.Call deleteBrandCallWithSelection(String rtrFields, String handle) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/brands/{handle}"
            .replace("{" + "handle" + "}", localVarApiClient.pathSegment("handle", handle.toString()))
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { handle, });
        return localVarApiClient.buildCall(localVarPath, "DELETE", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Delete Brand
     * Used to delete a brand
     * @param handle The brand handle (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/deleteBrand/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> deleteBrand(String handle) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(deleteBrandWithHttpInfo(handle));
    }

    /**
     * Delete Brand
     * Used to delete a brand
     * @param handle The brand handle (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/deleteBrand/">API reference</a>
     */
    public ApiResponse<Void> deleteBrandWithHttpInfo(String handle) throws ApiException {
        okhttp3.Call localVarCall = deleteBrandCall(handle);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Delete Brand, without blocking: what {@link #deleteBrand} returns, once the api answered.
     * Used to delete a brand
     * @param handle The brand handle (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} deleteBrand would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/deleteBrand/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> deleteBrandAsync(String handle) throws ApiException {
        okhttp3.Call localVarCall = deleteBrandCall(handle);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for getBrand
     * @param handle The brand handle (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/brands/getBrand/">API reference</a>
     */
    private okhttp3.Call getBrandCall(String handle) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getBrandCallWithSelection(null, handle);
    }

    private okhttp3.Call getBrandCallWithSelection(String rtrFields, String handle) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/brands/{handle}"
            .replace("{" + "handle" + "}", localVarApiClient.pathSegment("handle", handle.toString()))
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { handle, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get Brand
     * Used to get a brand
     * @param handle The brand handle (required)
     * @return Brand
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/getBrand/">API reference</a>
     */
    public Brand getBrand(String handle) throws ApiException {
        ApiResponse<Brand> localVarResp = getBrandWithHttpInfo(handle);
        return localVarResp.getData();
    }

    /**
     * Get Brand
     * Used to get a brand
     * @param handle The brand handle (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/getBrand/">API reference</a>
     */
    public ApiResponse<Brand> getBrandWithHttpInfo(String handle) throws ApiException {
        okhttp3.Call localVarCall = getBrandCall(handle);
        Type localVarReturnType = new TypeToken<Brand>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get Brand, without blocking: what {@link #getBrand} returns, once the api answered.
     * Used to get a brand
     * @param handle The brand handle (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getBrand would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/getBrand/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<Brand> getBrandAsync(String handle) throws ApiException {
        okhttp3.Call localVarCall = getBrandCall(handle);
        Type localVarReturnType = new TypeToken<Brand>(){}.getType();
        return localVarApiClient.<Brand, Brand>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getBrand with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseBrand} is Brand with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getBrand for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/getBrand/">API reference</a>
     */
    public com.realtimeregister.model.SparseBrand getBrandSparse(String handle, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandFields>> fields) throws ApiException {
        return getBrandSparseWithHttpInfo(handle, fields).getData();
    }

    /**
     * {@link #getBrandSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getBrand for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseBrand> getBrandSparseWithHttpInfo(String handle, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getBrandSparse requires a fields selection; call getBrand for the whole model");
        }
        okhttp3.Call localVarCall = getBrandCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), handle);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseBrand>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for getBrandTemplate
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/brands/getBrandTemplate/">API reference</a>
     */
    private okhttp3.Call getBrandTemplateCall(String brand, BrandTemplateName name) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getBrandTemplateCallWithSelection(null, brand, name);
    }

    private okhttp3.Call getBrandTemplateCallWithSelection(String rtrFields, String brand, BrandTemplateName name) {
        if (brand == null) {
            throw new IllegalArgumentException("brand is required");
        }
        if (name == null) {
            throw new IllegalArgumentException("name is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/brands/{brand}/templates/{name}"
            .replace("{" + "brand" + "}", localVarApiClient.pathSegment("brand", brand.toString()))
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { brand, name, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get Brand template
     * Used to retrieve a brand's template
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @return BrandTemplate
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/getBrandTemplate/">API reference</a>
     */
    public BrandTemplate getBrandTemplate(String brand, BrandTemplateName name) throws ApiException {
        ApiResponse<BrandTemplate> localVarResp = getBrandTemplateWithHttpInfo(brand, name);
        return localVarResp.getData();
    }

    /**
     * Get Brand template
     * Used to retrieve a brand's template
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/getBrandTemplate/">API reference</a>
     */
    public ApiResponse<BrandTemplate> getBrandTemplateWithHttpInfo(String brand, BrandTemplateName name) throws ApiException {
        okhttp3.Call localVarCall = getBrandTemplateCall(brand, name);
        Type localVarReturnType = new TypeToken<BrandTemplate>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get Brand template, without blocking: what {@link #getBrandTemplate} returns, once the api answered.
     * Used to retrieve a brand's template
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getBrandTemplate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/getBrandTemplate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<BrandTemplate> getBrandTemplateAsync(String brand, BrandTemplateName name) throws ApiException {
        okhttp3.Call localVarCall = getBrandTemplateCall(brand, name);
        Type localVarReturnType = new TypeToken<BrandTemplate>(){}.getType();
        return localVarApiClient.<BrandTemplate, BrandTemplate>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getBrandTemplate with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseBrandTemplate} is BrandTemplate with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getBrandTemplate for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/getBrandTemplate/">API reference</a>
     */
    public com.realtimeregister.model.SparseBrandTemplate getBrandTemplateSparse(String brand, BrandTemplateName name, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandTemplateFields>> fields) throws ApiException {
        return getBrandTemplateSparseWithHttpInfo(brand, name, fields).getData();
    }

    /**
     * {@link #getBrandTemplateSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getBrandTemplate for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseBrandTemplate> getBrandTemplateSparseWithHttpInfo(String brand, BrandTemplateName name, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandTemplateFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getBrandTemplateSparse requires a fields selection; call getBrandTemplate for the whole model");
        }
        okhttp3.Call localVarCall = getBrandTemplateCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), brand, name);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseBrandTemplate>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for listBrandTemplates
     * @param brand The handle of the brand (required)
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/brands/listBrandTemplates/">API reference</a>
     */
    private okhttp3.Call listBrandTemplatesCall(String brand, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandTemplateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.BrandTemplateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listBrandTemplatesCallWithSelection(null, brand, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listBrandTemplatesCallWithSelection(String rtrFields, String brand, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandTemplateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.BrandTemplateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        if (brand == null) {
            throw new IllegalArgumentException("brand is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/brands/{brand}/templates"
            .replace("{" + "brand" + "}", localVarApiClient.pathSegment("brand", brand.toString()))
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { brand, filter, order, offset, limit, q, total, export, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * List brand templates
     * Used to list and search a brand's templates. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>Enum</td><td>✓</td></tr><tr><td>subject</td><td>String</td><td>✓</td></tr><tr><td>text</td><td>String</td><td>✓</td></tr><tr><td>html</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.BrandTemplateFilter}; they fit this listing alone.
     * @param brand The handle of the brand (required)
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return BrandTemplatesList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/listBrandTemplates/">API reference</a>
     */
    private BrandTemplatesList listBrandTemplates(String brand, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandTemplateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.BrandTemplateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<BrandTemplatesList> localVarResp = listBrandTemplatesWithHttpInfo(brand, filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List brand templates
     * Used to list and search a brand's templates. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>Enum</td><td>✓</td></tr><tr><td>subject</td><td>String</td><td>✓</td></tr><tr><td>text</td><td>String</td><td>✓</td></tr><tr><td>html</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.BrandTemplateFilter}; they fit this listing alone.
     * @param brand The handle of the brand (required)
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
     * @see <a href="https://realtimeregister.com/docs/api/brands/listBrandTemplates/">API reference</a>
     */
    private ApiResponse<BrandTemplatesList> listBrandTemplatesWithHttpInfo(String brand, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandTemplateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.BrandTemplateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listBrandTemplatesCall(brand, filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<BrandTemplatesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listBrandTemplatesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listBrandTemplates for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseBrandTemplatesList> listBrandTemplatesSparseWithHttpInfo(String brand, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandTemplateFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.BrandTemplateFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.BrandTemplateFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listBrandTemplatesSparse requires a fields selection; call listBrandTemplates for the whole model");
        }
        okhttp3.Call localVarCall = listBrandTemplatesCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), brand, filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseBrandTemplatesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List brand templates, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseBrandTemplatesList} is BrandTemplatesList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseBrandTemplatesList page = client.brands().listBrandTemplatesSparse(brand, List.of(BrandTemplateFields.fromText("...")),
     *         BrandTemplateFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listBrandTemplates for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/listBrandTemplates/">API reference</a>
     */
    public com.realtimeregister.model.SparseBrandTemplatesList listBrandTemplatesSparse(String brand, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandTemplateFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.BrandTemplateFilter> params) throws ApiException {
        return listBrandTemplatesSparseWithHttpInfo(brand, fields, params).getData();
    }

    /**
     * {@code listBrandTemplatesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listBrandTemplates for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseBrandTemplatesList> listBrandTemplatesSparseWithHttpInfo(String brand, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandTemplateFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.BrandTemplateFilter> params) throws ApiException {
        return listBrandTemplatesSparseWithHttpInfo(brand, fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List brand templates: one page.
     * Used to list and search a brand's templates. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>Enum</td><td>✓</td></tr><tr><td>subject</td><td>String</td><td>✓</td></tr><tr><td>text</td><td>String</td><td>✓</td></tr><tr><td>html</td><td>String</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * BrandTemplatesList page = client.brands().listBrandTemplates(brand, BrandTemplateFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.BrandTemplateFilter} and
     * {@code BrandTemplateFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listBrandTemplatesPages}; every record, page by page, {@code listBrandTemplatesAll}.
     *
     * @param brand The handle of the brand (required)
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/listBrandTemplates/">API reference</a>
     */
    public BrandTemplatesList listBrandTemplates(String brand, com.realtimeregister.ListingParams<com.realtimeregister.model.BrandTemplateFilter> params) throws ApiException {
        return listBrandTemplates(brand, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listBrandTemplates}, with the status and the headers of the answer.
     *
     * @param brand The handle of the brand (required)
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<BrandTemplatesList> listBrandTemplatesWithHttpInfo(String brand, com.realtimeregister.ListingParams<com.realtimeregister.model.BrandTemplateFilter> params) throws ApiException {
        return listBrandTemplatesWithHttpInfo(brand, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listBrandTemplates} without blocking.
     *
     * @param brand The handle of the brand (required)
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listBrandTemplates would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<BrandTemplatesList> listBrandTemplatesAsync(String brand, com.realtimeregister.ListingParams<com.realtimeregister.model.BrandTemplateFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listBrandTemplatesCall(brand, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<BrandTemplatesList>(){}.getType();
        return localVarApiClient.<BrandTemplatesList, BrandTemplatesList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listBrandTemplates matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countBrandTemplates(String brand) throws ApiException {
        return countBrandTemplates(brand, null, null);
    }

    /**
     * How many records listBrandTemplates matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countBrandTemplates(String brand, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandTemplateFilter>> filter) throws ApiException {
        return countBrandTemplates(brand, filter, null);
    }

    /**
     * How many records listBrandTemplates matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countBrandTemplates(String brand, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandTemplateFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listBrandTemplates(brand, filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listBrandTemplates: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listBrandTemplates, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listBrandTemplates would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportBrandTemplates}.
     *
     * @param brand The handle of the brand (required)
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<BrandTemplatesList> listBrandTemplatesPages(String brand, com.realtimeregister.ListingParams<com.realtimeregister.model.BrandTemplateFilter> params) {
        // refused here, not at the first page the loop asks for
        if (brand == null) {
            throw new IllegalArgumentException("brand is required");
        }
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<BrandTemplatesList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private BrandTemplatesList pending;

            private void advance() {
                if (finished || pending != null) return;
                BrandTemplatesList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listBrandTemplates(brand, params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public BrandTemplatesList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                BrandTemplatesList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listBrandTemplates, page by page as the loop asks for them: the records
     * of {@link #listBrandTemplatesPages}, one after the other.
     *
     * <pre>{@code
     * for (BrandTemplate each : client.brands().listBrandTemplatesAll(brand, BrandTemplateFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param brand The handle of the brand (required)
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.BrandTemplate> listBrandTemplatesAll(String brand, com.realtimeregister.ListingParams<com.realtimeregister.model.BrandTemplateFilter> params) {
        final Iterable<BrandTemplatesList> pages = listBrandTemplatesPages(brand, params);
        return () -> new java.util.Iterator<com.realtimeregister.model.BrandTemplate>() {
            private final java.util.Iterator<BrandTemplatesList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.BrandTemplate> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.BrandTemplate next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listBrandTemplates to {@code sink} as it arrives, unparsed: one
     * {@code export=true} request for every matching record, the bytes exactly what the api
     * sent. For putting an export on disk or through a pipe; {@code fields} is optional here,
     * as nothing is parsed.
     *
     * @param brand The handle of the brand (required)
     * @param sink where the body goes; it stays open, the caller's to close
     * @param fields the selection, or an empty list for the api's own
     * @param params the filter, order and query
     * @return the number of bytes written
     * @throws ApiException when the api answers with an error, or does not answer, or the
     *         body ends before the export does (the bytes that came stay written)
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long exportBrandTemplatesTo(java.io.OutputStream sink, String brand, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandTemplateFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.BrandTemplateFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportBrandTemplatesCall(brand, fields, params);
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
                throw new ApiException("the export of listBrandTemplates could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportBrandTemplatesCall(String brand, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandTemplateFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.BrandTemplateFilter> params) {
        if (brand == null) {
            throw new IllegalArgumentException("brand is required");
        }
        String localVarPath = "/customers/{customer}/brands/{brand}/templates"
            .replace("{" + "brand" + "}", localVarApiClient.pathSegment("brand", brand.toString()))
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
     * Every record listBrandTemplates matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listBrandTemplates would throw.
     *
     * <pre>{@code
     * try (Stream<SparseBrandTemplate> records = client.brands().exportBrandTemplates(brand, 
     *         List.of(BrandTemplateFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param brand The handle of the brand (required)
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseBrandTemplate> exportBrandTemplates(String brand, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandTemplateFields>> fields) {
        return exportBrandTemplates(brand, fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportBrandTemplates}, of the records {@code params} selects.
     *
     * @param brand The handle of the brand (required)
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseBrandTemplate> exportBrandTemplates(String brand, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandTemplateFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.BrandTemplateFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportBrandTemplates requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportBrandTemplatesCall(brand, fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseBrandTemplate> records = new java.util.Iterator<com.realtimeregister.model.SparseBrandTemplate>() {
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
                return new ApiException("the export of listBrandTemplates could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseBrandTemplate next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseBrandTemplate.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseBrandTemplate: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for listBrands
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/brands/listBrands/">API reference</a>
     */
    private okhttp3.Call listBrandsCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.BrandFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listBrandsCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listBrandsCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.BrandFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/brands"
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
     * List Brands
     * Used to list and search brands. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>handle</td><td>String</td><td>✓</td></tr><tr><td>locale</td><td>Enum</td><td>✓</td></tr><tr><td>hideOptionalTerms</td><td>Boolean</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>addressLine</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>contactUrl</td><td>String</td><td>✓</td></tr><tr><td>url</td><td>String</td><td>✓</td></tr><tr><td>email</td><td>String</td><td>✓</td></tr><tr><td>contactEmail</td><td>String</td><td>✓</td></tr><tr><td>replyToEmail</td><td>String</td><td>✓</td></tr><tr><td>voice</td><td>String</td><td>✓</td></tr><tr><td>fax</td><td>String</td><td>✓</td></tr><tr><td>privacyContact</td><td>String</td><td>✓</td></tr><tr><td>abuseContact</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>spfInvalidSince</td><td>Timestamp</td><td>✓</td></tr><tr><td>dkimInvalidSince</td><td>Timestamp</td><td>✓</td></tr><tr><td>dkimSelector</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.BrandFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return BrandsList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/listBrands/">API reference</a>
     */
    private BrandsList listBrands(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.BrandFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<BrandsList> localVarResp = listBrandsWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List Brands
     * Used to list and search brands. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>handle</td><td>String</td><td>✓</td></tr><tr><td>locale</td><td>Enum</td><td>✓</td></tr><tr><td>hideOptionalTerms</td><td>Boolean</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>addressLine</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>contactUrl</td><td>String</td><td>✓</td></tr><tr><td>url</td><td>String</td><td>✓</td></tr><tr><td>email</td><td>String</td><td>✓</td></tr><tr><td>contactEmail</td><td>String</td><td>✓</td></tr><tr><td>replyToEmail</td><td>String</td><td>✓</td></tr><tr><td>voice</td><td>String</td><td>✓</td></tr><tr><td>fax</td><td>String</td><td>✓</td></tr><tr><td>privacyContact</td><td>String</td><td>✓</td></tr><tr><td>abuseContact</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>spfInvalidSince</td><td>Timestamp</td><td>✓</td></tr><tr><td>dkimInvalidSince</td><td>Timestamp</td><td>✓</td></tr><tr><td>dkimSelector</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.BrandFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/brands/listBrands/">API reference</a>
     */
    private ApiResponse<BrandsList> listBrandsWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.BrandFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listBrandsCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<BrandsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listBrandsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listBrands for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseBrandsList> listBrandsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.BrandFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.BrandFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listBrandsSparse requires a fields selection; call listBrands for the whole model");
        }
        okhttp3.Call localVarCall = listBrandsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseBrandsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List Brands, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseBrandsList} is BrandsList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseBrandsList page = client.brands().listBrandsSparse(List.of(BrandFields.fromText("...")),
     *         BrandFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listBrands for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/listBrands/">API reference</a>
     */
    public com.realtimeregister.model.SparseBrandsList listBrandsSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.BrandFilter> params) throws ApiException {
        return listBrandsSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listBrandsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listBrands for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseBrandsList> listBrandsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.BrandFilter> params) throws ApiException {
        return listBrandsSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List Brands: one page.
     * Used to list and search brands. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>handle</td><td>String</td><td>✓</td></tr><tr><td>locale</td><td>Enum</td><td>✓</td></tr><tr><td>hideOptionalTerms</td><td>Boolean</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>addressLine</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>contactUrl</td><td>String</td><td>✓</td></tr><tr><td>url</td><td>String</td><td>✓</td></tr><tr><td>email</td><td>String</td><td>✓</td></tr><tr><td>contactEmail</td><td>String</td><td>✓</td></tr><tr><td>replyToEmail</td><td>String</td><td>✓</td></tr><tr><td>voice</td><td>String</td><td>✓</td></tr><tr><td>fax</td><td>String</td><td>✓</td></tr><tr><td>privacyContact</td><td>String</td><td>✓</td></tr><tr><td>abuseContact</td><td>String</td><td>✓</td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>spfInvalidSince</td><td>Timestamp</td><td>✓</td></tr><tr><td>dkimInvalidSince</td><td>Timestamp</td><td>✓</td></tr><tr><td>dkimSelector</td><td>String</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * BrandsList page = client.brands().listBrands(BrandFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.BrandFilter} and
     * {@code BrandFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listBrandsPages}; every record, page by page, {@code listBrandsAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/listBrands/">API reference</a>
     */
    public BrandsList listBrands(com.realtimeregister.ListingParams<com.realtimeregister.model.BrandFilter> params) throws ApiException {
        return listBrands(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listBrands}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<BrandsList> listBrandsWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.BrandFilter> params) throws ApiException {
        return listBrandsWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listBrands} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listBrands would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<BrandsList> listBrandsAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.BrandFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listBrandsCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<BrandsList>(){}.getType();
        return localVarApiClient.<BrandsList, BrandsList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listBrands matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countBrands() throws ApiException {
        return countBrands(null, null);
    }

    /**
     * How many records listBrands matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countBrands(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandFilter>> filter) throws ApiException {
        return countBrands(filter, null);
    }

    /**
     * How many records listBrands matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countBrands(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.BrandFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listBrands(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listBrands: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listBrands, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listBrands would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportBrands}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<BrandsList> listBrandsPages(com.realtimeregister.ListingParams<com.realtimeregister.model.BrandFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<BrandsList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private BrandsList pending;

            private void advance() {
                if (finished || pending != null) return;
                BrandsList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listBrands(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public BrandsList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                BrandsList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listBrands, page by page as the loop asks for them: the records
     * of {@link #listBrandsPages}, one after the other.
     *
     * <pre>{@code
     * for (Brand each : client.brands().listBrandsAll(BrandFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.Brand> listBrandsAll(com.realtimeregister.ListingParams<com.realtimeregister.model.BrandFilter> params) {
        final Iterable<BrandsList> pages = listBrandsPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.Brand>() {
            private final java.util.Iterator<BrandsList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.Brand> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.Brand next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listBrands to {@code sink} as it arrives, unparsed: one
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
    public long exportBrandsTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.BrandFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportBrandsCall(fields, params);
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
                throw new ApiException("the export of listBrands could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportBrandsCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.BrandFilter> params) {
        String localVarPath = "/customers/{customer}/brands"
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
     * Every record listBrands matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listBrands would throw.
     *
     * <pre>{@code
     * try (Stream<SparseBrand> records = client.brands().exportBrands(
     *         List.of(BrandFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseBrand> exportBrands(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandFields>> fields) {
        return exportBrands(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportBrands}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseBrand> exportBrands(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.BrandFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.BrandFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportBrands requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportBrandsCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseBrand> records = new java.util.Iterator<com.realtimeregister.model.SparseBrand>() {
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
                return new ApiException("the export of listBrands could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseBrand next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseBrand.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseBrand: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for listLocales
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/brands/listLocales/">API reference</a>
     */
    private okhttp3.Call listLocalesCall() {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listLocalesCallWithSelection(null);
    }

    private okhttp3.Call listLocalesCallWithSelection(String rtrFields) {
        Object localVarPostBody = null;
        String localVarPath = "/brands/locales";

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * List locales
     * List all possibles locales than can be used in brand templates
     * @return List&lt;BrandLocale&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/listLocales/">API reference</a>
     */
    public List<BrandLocale> listLocales() throws ApiException {
        ApiResponse<List<BrandLocale>> localVarResp = listLocalesWithHttpInfo();
        return localVarResp.getData();
    }

    /**
     * List locales
     * List all possibles locales than can be used in brand templates
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/listLocales/">API reference</a>
     */
    public ApiResponse<List<BrandLocale>> listLocalesWithHttpInfo() throws ApiException {
        okhttp3.Call localVarCall = listLocalesCall();
        Type localVarReturnType = new TypeToken<List<BrandLocale>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List locales, without blocking: what {@link #listLocales} returns, once the api answered.
     * List all possibles locales than can be used in brand templates
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} listLocales would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/listLocales/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<List<BrandLocale>> listLocalesAsync() throws ApiException {
        okhttp3.Call localVarCall = listLocalesCall();
        Type localVarReturnType = new TypeToken<List<BrandLocale>>(){}.getType();
        return localVarApiClient.<List<BrandLocale>, List<BrandLocale>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }

    /**
     * listLocales, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain listLocales never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public List<BrandLocale> listLocalesCached() throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "listLocales");
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<List<BrandLocale>>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                List<BrandLocale> cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        List<BrandLocale> result = listLocales();
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for previewBrandTemplate
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @param context The context to request a preview for (optional)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/brands/previewBrandTemplate/">API reference</a>
     */
    private okhttp3.Call previewBrandTemplateCall(String brand, BrandTemplateName name, @Nullable String context) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return previewBrandTemplateCallWithSelection(null, brand, name, context);
    }

    private okhttp3.Call previewBrandTemplateCallWithSelection(String rtrFields, String brand, BrandTemplateName name, @Nullable String context) {
        if (brand == null) {
            throw new IllegalArgumentException("brand is required");
        }
        if (name == null) {
            throw new IllegalArgumentException("name is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/brands/{brand}/templates/{name}/preview"
            .replace("{" + "brand" + "}", localVarApiClient.pathSegment("brand", brand.toString()))
            .replace("{" + "name" + "}", localVarApiClient.pathSegment("name", name.toString()))
            // the customer is client-level configuration, not an argument: the parameter
            // was lifted out of the signature and the {customer} segment is filled in here
            .replace("{" + "customer" + "}", localVarApiClient.pathSegment("customer", localVarApiClient.requireCustomer()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        if (context != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("context", context));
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { brand, name, context, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Preview Brand template
     * Used to preview a brand's template, preview is available for all templates except HEADER and FOOTER templates
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @param context The context to request a preview for (optional)
     * @return BrandTemplatePreview
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/previewBrandTemplate/">API reference</a>
     */
    public BrandTemplatePreview previewBrandTemplate(String brand, BrandTemplateName name, @Nullable String context) throws ApiException {
        ApiResponse<BrandTemplatePreview> localVarResp = previewBrandTemplateWithHttpInfo(brand, name, context);
        return localVarResp.getData();
    }

    /**
     * Preview Brand template
     * Used to preview a brand's template, preview is available for all templates except HEADER and FOOTER templates
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @param context The context to request a preview for (optional)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/previewBrandTemplate/">API reference</a>
     */
    public ApiResponse<BrandTemplatePreview> previewBrandTemplateWithHttpInfo(String brand, BrandTemplateName name, @Nullable String context) throws ApiException {
        okhttp3.Call localVarCall = previewBrandTemplateCall(brand, name, context);
        Type localVarReturnType = new TypeToken<BrandTemplatePreview>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Preview Brand template, without blocking: what {@link #previewBrandTemplate} returns, once the api answered.
     * Used to preview a brand's template, preview is available for all templates except HEADER and FOOTER templates
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @param context The context to request a preview for (optional)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} previewBrandTemplate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/previewBrandTemplate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<BrandTemplatePreview> previewBrandTemplateAsync(String brand, BrandTemplateName name, @Nullable String context) throws ApiException {
        okhttp3.Call localVarCall = previewBrandTemplateCall(brand, name, context);
        Type localVarReturnType = new TypeToken<BrandTemplatePreview>(){}.getType();
        return localVarApiClient.<BrandTemplatePreview, BrandTemplatePreview>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for updateBrand
     * @param handle The brand handle (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/brands/updateBrand/">API reference</a>
     */
    private okhttp3.Call updateBrandCall(String handle, UpdateBrandCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateBrandCallWithSelection(null, handle, command);
    }

    private okhttp3.Call updateBrandCallWithSelection(String rtrFields, String handle, UpdateBrandCommand command) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/brands/{handle}/update"
            .replace("{" + "handle" + "}", localVarApiClient.pathSegment("handle", handle.toString()))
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { handle, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Update Brand
     * Used to update an existing brand. Only specified fields are updated, to remove an optional field specify it as an empty string ("")
     * @param handle The brand handle (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/updateBrand/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> updateBrand(String handle, UpdateBrandCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateBrandWithHttpInfo(handle, command));
    }

    /**
     * Update Brand
     * Used to update an existing brand. Only specified fields are updated, to remove an optional field specify it as an empty string ("")
     * @param handle The brand handle (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/updateBrand/">API reference</a>
     */
    public ApiResponse<Void> updateBrandWithHttpInfo(String handle, UpdateBrandCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateBrandCall(handle, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Update Brand, without blocking: what {@link #updateBrand} returns, once the api answered.
     * Used to update an existing brand. Only specified fields are updated, to remove an optional field specify it as an empty string ("")
     * @param handle The brand handle (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateBrand would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/updateBrand/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> updateBrandAsync(String handle, UpdateBrandCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateBrandCall(handle, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for updateBrandTemplate
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/brands/updateBrandTemplate/">API reference</a>
     */
    private okhttp3.Call updateBrandTemplateCall(String brand, BrandTemplateName name, UpdateBrandTemplateCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateBrandTemplateCallWithSelection(null, brand, name, command);
    }

    private okhttp3.Call updateBrandTemplateCallWithSelection(String rtrFields, String brand, BrandTemplateName name, UpdateBrandTemplateCommand command) {
        if (brand == null) {
            throw new IllegalArgumentException("brand is required");
        }
        if (name == null) {
            throw new IllegalArgumentException("name is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/brands/{brand}/templates/{name}/update"
            .replace("{" + "brand" + "}", localVarApiClient.pathSegment("brand", brand.toString()))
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { brand, name, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Update brand template
     * Used to update a template for in the brand
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/updateBrandTemplate/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> updateBrandTemplate(String brand, BrandTemplateName name, UpdateBrandTemplateCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateBrandTemplateWithHttpInfo(brand, name, command));
    }

    /**
     * Update brand template
     * Used to update a template for in the brand
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/updateBrandTemplate/">API reference</a>
     */
    public ApiResponse<Void> updateBrandTemplateWithHttpInfo(String brand, BrandTemplateName name, UpdateBrandTemplateCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateBrandTemplateCall(brand, name, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Update brand template, without blocking: what {@link #updateBrandTemplate} returns, once the api answered.
     * Used to update a template for in the brand
     * @param brand The handle of the brand (required)
     * @param name The name of the template (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateBrandTemplate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/brands/updateBrandTemplate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> updateBrandTemplateAsync(String brand, BrandTemplateName name, UpdateBrandTemplateCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateBrandTemplateCall(brand, name, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
}
