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

import com.realtimeregister.model.AddContactRegistryPropertiesCommand;
import com.realtimeregister.model.Contact;
import com.realtimeregister.model.ContactsList;
import com.realtimeregister.model.CountriesList;
import com.realtimeregister.model.Country;
import com.realtimeregister.model.CreateContactCommand;
import com.realtimeregister.model.InternalSRSDetails;
import com.realtimeregister.model.SplitContactCommand;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.UpdateContactCommand;
import com.realtimeregister.model.UpdateContactRegistryPropertiesCommand;
import com.realtimeregister.model.ValidateContactCommand;
import com.realtimeregister.model.ValidationCategoriesList;
import com.realtimeregister.model.ValidationCategory;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Contacts operations: {@code client.contacts()} of a {@link RealtimeRegisterClient}.
 */
public final class ContactsApi {
    private final ApiClient localVarApiClient;

    ContactsApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for addContactRegistryProperties
     * @param handle The contact handle (required)
     * @param registry The name of the registry (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/addContactRegistryProperties/">API reference</a>
     */
    private okhttp3.Call addContactRegistryPropertiesCall(String handle, String registry, AddContactRegistryPropertiesCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return addContactRegistryPropertiesCallWithSelection(null, handle, registry, command);
    }

    private okhttp3.Call addContactRegistryPropertiesCallWithSelection(String rtrFields, String handle, String registry, AddContactRegistryPropertiesCommand command) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        if (registry == null) {
            throw new IllegalArgumentException("registry is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/contacts/{handle}/{registry}"
            .replace("{" + "handle" + "}", localVarApiClient.pathSegment("handle", handle.toString()))
            .replace("{" + "registry" + "}", localVarApiClient.pathSegment("registry", registry.toString()))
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { handle, registry, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Add contact registry properties
     * Used to add contact registry properties, available properties can be dynamically listed using the <a href="https://realtimeregister.com/docs/api/providers/infoTld/">tld info</a> call. Also an overview is provided on the <a href="https://dm.realtimeregister.com/docs/api/tlds/metadata#contactProperties">properties overview</a> page.
     * @param handle The contact handle (required)
     * @param registry The name of the registry (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/addContactRegistryProperties/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> addContactRegistryProperties(String handle, String registry, AddContactRegistryPropertiesCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(addContactRegistryPropertiesWithHttpInfo(handle, registry, command));
    }

    /**
     * Add contact registry properties
     * Used to add contact registry properties, available properties can be dynamically listed using the <a href="https://realtimeregister.com/docs/api/providers/infoTld/">tld info</a> call. Also an overview is provided on the <a href="https://dm.realtimeregister.com/docs/api/tlds/metadata#contactProperties">properties overview</a> page.
     * @param handle The contact handle (required)
     * @param registry The name of the registry (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/addContactRegistryProperties/">API reference</a>
     */
    public ApiResponse<Void> addContactRegistryPropertiesWithHttpInfo(String handle, String registry, AddContactRegistryPropertiesCommand command) throws ApiException {
        okhttp3.Call localVarCall = addContactRegistryPropertiesCall(handle, registry, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Add contact registry properties, without blocking: what {@link #addContactRegistryProperties} returns, once the api answered.
     * Used to add contact registry properties, available properties can be dynamically listed using the <a href="https://realtimeregister.com/docs/api/providers/infoTld/">tld info</a> call. Also an overview is provided on the <a href="https://dm.realtimeregister.com/docs/api/tlds/metadata#contactProperties">properties overview</a> page.
     * @param handle The contact handle (required)
     * @param registry The name of the registry (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} addContactRegistryProperties would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/addContactRegistryProperties/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> addContactRegistryPropertiesAsync(String handle, String registry, AddContactRegistryPropertiesCommand command) throws ApiException {
        okhttp3.Call localVarCall = addContactRegistryPropertiesCall(handle, registry, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for createContact
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/createContact/">API reference</a>
     */
    private okhttp3.Call createContactCall(String handle, CreateContactCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return createContactCallWithSelection(null, handle, command);
    }

    private okhttp3.Call createContactCallWithSelection(String rtrFields, String handle, CreateContactCommand command) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/contacts/{handle}"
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
     * Create Contact
     * Used to create a contact
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/createContact/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> createContact(String handle, CreateContactCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(createContactWithHttpInfo(handle, command));
    }

    /**
     * Create Contact
     * Used to create a contact
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/createContact/">API reference</a>
     */
    public ApiResponse<Void> createContactWithHttpInfo(String handle, CreateContactCommand command) throws ApiException {
        okhttp3.Call localVarCall = createContactCall(handle, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Create Contact, without blocking: what {@link #createContact} returns, once the api answered.
     * Used to create a contact
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} createContact would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/createContact/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> createContactAsync(String handle, CreateContactCommand command) throws ApiException {
        okhttp3.Call localVarCall = createContactCall(handle, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for deleteContact
     * @param handle The contact handle (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/deleteContact/">API reference</a>
     */
    private okhttp3.Call deleteContactCall(String handle) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return deleteContactCallWithSelection(null, handle);
    }

    private okhttp3.Call deleteContactCallWithSelection(String rtrFields, String handle) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/contacts/{handle}"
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
     * Delete contact
     * Used to delete a contact
     * @param handle The contact handle (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/deleteContact/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> deleteContact(String handle) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(deleteContactWithHttpInfo(handle));
    }

    /**
     * Delete contact
     * Used to delete a contact
     * @param handle The contact handle (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/deleteContact/">API reference</a>
     */
    public ApiResponse<Void> deleteContactWithHttpInfo(String handle) throws ApiException {
        okhttp3.Call localVarCall = deleteContactCall(handle);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Delete contact, without blocking: what {@link #deleteContact} returns, once the api answered.
     * Used to delete a contact
     * @param handle The contact handle (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} deleteContact would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/deleteContact/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> deleteContactAsync(String handle) throws ApiException {
        okhttp3.Call localVarCall = deleteContactCall(handle);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for getContact
     * @param handle The contact handle (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getContact/">API reference</a>
     */
    private okhttp3.Call getContactCall(String handle) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getContactCallWithSelection(null, handle);
    }

    private okhttp3.Call getContactCallWithSelection(String rtrFields, String handle) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/contacts/{handle}"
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
     * Get contact
     * Used to get a contact
     * @param handle The contact handle (required)
     * @return Contact
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getContact/">API reference</a>
     */
    public Contact getContact(String handle) throws ApiException {
        ApiResponse<Contact> localVarResp = getContactWithHttpInfo(handle);
        return localVarResp.getData();
    }

    /**
     * Get contact
     * Used to get a contact
     * @param handle The contact handle (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getContact/">API reference</a>
     */
    public ApiResponse<Contact> getContactWithHttpInfo(String handle) throws ApiException {
        okhttp3.Call localVarCall = getContactCall(handle);
        Type localVarReturnType = new TypeToken<Contact>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get contact, without blocking: what {@link #getContact} returns, once the api answered.
     * Used to get a contact
     * @param handle The contact handle (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getContact would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getContact/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<Contact> getContactAsync(String handle) throws ApiException {
        okhttp3.Call localVarCall = getContactCall(handle);
        Type localVarReturnType = new TypeToken<Contact>(){}.getType();
        return localVarApiClient.<Contact, Contact>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getContact with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseContact} is Contact with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getContact for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getContact/">API reference</a>
     */
    public com.realtimeregister.model.SparseContact getContactSparse(String handle, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ContactFields>> fields) throws ApiException {
        return getContactSparseWithHttpInfo(handle, fields).getData();
    }

    /**
     * {@link #getContactSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getContact for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseContact> getContactSparseWithHttpInfo(String handle, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ContactFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getContactSparse requires a fields selection; call getContact for the whole model");
        }
        okhttp3.Call localVarCall = getContactCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), handle);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseContact>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for getCountry
     * @param code The ISO 3166-1 alpha-2 country code (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getCountry/">API reference</a>
     */
    private okhttp3.Call getCountryCall(String code) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getCountryCallWithSelection(null, code);
    }

    private okhttp3.Call getCountryCallWithSelection(String rtrFields, String code) {
        if (code == null) {
            throw new IllegalArgumentException("code is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/countries/{code}"
            .replace("{" + "code" + "}", localVarApiClient.pathSegment("code", code.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { code, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get country
     * Used to get a country
     * @param code The ISO 3166-1 alpha-2 country code (required)
     * @return Country
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getCountry/">API reference</a>
     */
    public Country getCountry(String code) throws ApiException {
        ApiResponse<Country> localVarResp = getCountryWithHttpInfo(code);
        return localVarResp.getData();
    }

    /**
     * Get country
     * Used to get a country
     * @param code The ISO 3166-1 alpha-2 country code (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getCountry/">API reference</a>
     */
    public ApiResponse<Country> getCountryWithHttpInfo(String code) throws ApiException {
        okhttp3.Call localVarCall = getCountryCall(code);
        Type localVarReturnType = new TypeToken<Country>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get country, without blocking: what {@link #getCountry} returns, once the api answered.
     * Used to get a country
     * @param code The ISO 3166-1 alpha-2 country code (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getCountry would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getCountry/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<Country> getCountryAsync(String code) throws ApiException {
        okhttp3.Call localVarCall = getCountryCall(code);
        Type localVarReturnType = new TypeToken<Country>(){}.getType();
        return localVarApiClient.<Country, Country>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getCountry with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseCountry} is Country with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getCountry for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getCountry/">API reference</a>
     */
    public com.realtimeregister.model.SparseCountry getCountrySparse(String code, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CountryFields>> fields) throws ApiException {
        return getCountrySparseWithHttpInfo(code, fields).getData();
    }

    /**
     * {@link #getCountrySparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getCountry for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseCountry> getCountrySparseWithHttpInfo(String code, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CountryFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getCountrySparse requires a fields selection; call getCountry for the whole model");
        }
        okhttp3.Call localVarCall = getCountryCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), code);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseCountry>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * getCountry, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain getCountry never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param code The ISO 3166-1 alpha-2 country code (required)
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Country getCountryCached(String code) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "getCountry", code);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<Country>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                Country cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        Country result = getCountry(code);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for getValidationCategory
     * @param category The validation category name (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getValidationCategory/">API reference</a>
     */
    private okhttp3.Call getValidationCategoryCall(String category) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getValidationCategoryCallWithSelection(null, category);
    }

    private okhttp3.Call getValidationCategoryCallWithSelection(String rtrFields, String category) {
        if (category == null) {
            throw new IllegalArgumentException("category is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/validation/categories/{category}"
            .replace("{" + "category" + "}", localVarApiClient.pathSegment("category", category.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { category, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get validation category
     * Used to get a validation category
     * @param category The validation category name (required)
     * @return ValidationCategory
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getValidationCategory/">API reference</a>
     */
    public ValidationCategory getValidationCategory(String category) throws ApiException {
        ApiResponse<ValidationCategory> localVarResp = getValidationCategoryWithHttpInfo(category);
        return localVarResp.getData();
    }

    /**
     * Get validation category
     * Used to get a validation category
     * @param category The validation category name (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getValidationCategory/">API reference</a>
     */
    public ApiResponse<ValidationCategory> getValidationCategoryWithHttpInfo(String category) throws ApiException {
        okhttp3.Call localVarCall = getValidationCategoryCall(category);
        Type localVarReturnType = new TypeToken<ValidationCategory>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get validation category, without blocking: what {@link #getValidationCategory} returns, once the api answered.
     * Used to get a validation category
     * @param category The validation category name (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getValidationCategory would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getValidationCategory/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<ValidationCategory> getValidationCategoryAsync(String category) throws ApiException {
        okhttp3.Call localVarCall = getValidationCategoryCall(category);
        Type localVarReturnType = new TypeToken<ValidationCategory>(){}.getType();
        return localVarApiClient.<ValidationCategory, ValidationCategory>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getValidationCategory with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseValidationCategory} is ValidationCategory with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getValidationCategory for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/getValidationCategory/">API reference</a>
     */
    public com.realtimeregister.model.SparseValidationCategory getValidationCategorySparse(String category, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ValidationCategoryFields>> fields) throws ApiException {
        return getValidationCategorySparseWithHttpInfo(category, fields).getData();
    }

    /**
     * {@link #getValidationCategorySparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getValidationCategory for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseValidationCategory> getValidationCategorySparseWithHttpInfo(String category, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ValidationCategoryFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getValidationCategorySparse requires a fields selection; call getValidationCategory for the whole model");
        }
        okhttp3.Call localVarCall = getValidationCategoryCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), category);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseValidationCategory>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * getValidationCategory, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain getValidationCategory never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param category The validation category name (required)
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ValidationCategory getValidationCategoryCached(String category) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "getValidationCategory", category);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<ValidationCategory>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                ValidationCategory cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        ValidationCategory result = getValidationCategory(category);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for listContacts
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listContacts/">API reference</a>
     */
    private okhttp3.Call listContactsCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ContactFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ContactFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listContactsCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listContactsCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ContactFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ContactFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/contacts"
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
     * List contacts
     * Used to list and search contacts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>addressLine</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>handle</td><td>String</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>registries</td><td>String</td><td></td></tr><tr><td>email</td><td>String</td><td>✓</td></tr><tr><td>voice</td><td>String</td><td>✓</td></tr><tr><td>fax</td><td>String</td><td>✓</td></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>validation</td><td>String</td><td></td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>disclosedFields</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>verificationClaims</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>verificationSource</td><td>String</td><td></td></tr><tr><td>verificationDate</td><td>Timestamp</td><td></td></tr><tr><td>verificationMethod</td><td>Enum</td><td></td></tr><tr><td>verificationProof</td><td>Enum</td><td></td></tr><tr><td>verificationExternalId</td><td>String</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.ContactFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return ContactsList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listContacts/">API reference</a>
     */
    private ContactsList listContacts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ContactFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ContactFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<ContactsList> localVarResp = listContactsWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List contacts
     * Used to list and search contacts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>addressLine</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>handle</td><td>String</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>registries</td><td>String</td><td></td></tr><tr><td>email</td><td>String</td><td>✓</td></tr><tr><td>voice</td><td>String</td><td>✓</td></tr><tr><td>fax</td><td>String</td><td>✓</td></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>validation</td><td>String</td><td></td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>disclosedFields</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>verificationClaims</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>verificationSource</td><td>String</td><td></td></tr><tr><td>verificationDate</td><td>Timestamp</td><td></td></tr><tr><td>verificationMethod</td><td>Enum</td><td></td></tr><tr><td>verificationProof</td><td>Enum</td><td></td></tr><tr><td>verificationExternalId</td><td>String</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.ContactFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listContacts/">API reference</a>
     */
    private ApiResponse<ContactsList> listContactsWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ContactFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ContactFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listContactsCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<ContactsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listContactsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listContacts for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseContactsList> listContactsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ContactFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.ContactFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ContactFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listContactsSparse requires a fields selection; call listContacts for the whole model");
        }
        okhttp3.Call localVarCall = listContactsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseContactsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List contacts, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseContactsList} is ContactsList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseContactsList page = client.contacts().listContactsSparse(List.of(ContactFields.fromText("...")),
     *         ContactFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listContacts for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listContacts/">API reference</a>
     */
    public com.realtimeregister.model.SparseContactsList listContactsSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ContactFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.ContactFilter> params) throws ApiException {
        return listContactsSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listContactsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listContacts for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseContactsList> listContactsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ContactFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.ContactFilter> params) throws ApiException {
        return listContactsSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List contacts: one page.
     * Used to list and search contacts. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>addressLine</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>handle</td><td>String</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>registries</td><td>String</td><td></td></tr><tr><td>email</td><td>String</td><td>✓</td></tr><tr><td>voice</td><td>String</td><td>✓</td></tr><tr><td>fax</td><td>String</td><td>✓</td></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>validation</td><td>String</td><td></td></tr><tr><td>createdDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>updatedDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>disclosedFields</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>verificationClaims</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>verificationSource</td><td>String</td><td></td></tr><tr><td>verificationDate</td><td>Timestamp</td><td></td></tr><tr><td>verificationMethod</td><td>Enum</td><td></td></tr><tr><td>verificationProof</td><td>Enum</td><td></td></tr><tr><td>verificationExternalId</td><td>String</td><td></td></tr></table>
     *
     * <pre>{@code
     * ContactsList page = client.contacts().listContacts(ContactFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.ContactFilter} and
     * {@code ContactFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listContactsPages}; every record, page by page, {@code listContactsAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listContacts/">API reference</a>
     */
    public ContactsList listContacts(com.realtimeregister.ListingParams<com.realtimeregister.model.ContactFilter> params) throws ApiException {
        return listContacts(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listContacts}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<ContactsList> listContactsWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.ContactFilter> params) throws ApiException {
        return listContactsWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listContacts} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listContacts would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<ContactsList> listContactsAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.ContactFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listContactsCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<ContactsList>(){}.getType();
        return localVarApiClient.<ContactsList, ContactsList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listContacts matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countContacts() throws ApiException {
        return countContacts(null, null);
    }

    /**
     * How many records listContacts matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countContacts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ContactFilter>> filter) throws ApiException {
        return countContacts(filter, null);
    }

    /**
     * How many records listContacts matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countContacts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ContactFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listContacts(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listContacts: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listContacts, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listContacts would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportContacts}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<ContactsList> listContactsPages(com.realtimeregister.ListingParams<com.realtimeregister.model.ContactFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<ContactsList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private ContactsList pending;

            private void advance() {
                if (finished || pending != null) return;
                ContactsList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listContacts(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public ContactsList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                ContactsList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listContacts, page by page as the loop asks for them: the records
     * of {@link #listContactsPages}, one after the other.
     *
     * <pre>{@code
     * for (Contact each : client.contacts().listContactsAll(ContactFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.Contact> listContactsAll(com.realtimeregister.ListingParams<com.realtimeregister.model.ContactFilter> params) {
        final Iterable<ContactsList> pages = listContactsPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.Contact>() {
            private final java.util.Iterator<ContactsList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.Contact> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.Contact next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listContacts to {@code sink} as it arrives, unparsed: one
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
    public long exportContactsTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ContactFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ContactFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportContactsCall(fields, params);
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
                throw new ApiException("the export of listContacts could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportContactsCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ContactFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ContactFilter> params) {
        String localVarPath = "/customers/{customer}/contacts"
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
     * Every record listContacts matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listContacts would throw.
     *
     * <pre>{@code
     * try (Stream<SparseContact> records = client.contacts().exportContacts(
     *         List.of(ContactFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseContact> exportContacts(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ContactFields>> fields) {
        return exportContacts(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportContacts}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseContact> exportContacts(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ContactFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ContactFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportContacts requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportContactsCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseContact> records = new java.util.Iterator<com.realtimeregister.model.SparseContact>() {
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
                return new ApiException("the export of listContacts could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseContact next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseContact.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseContact: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for listCountries
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listCountries/">API reference</a>
     */
    private okhttp3.Call listCountriesCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CountryFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.CountryFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listCountriesCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listCountriesCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CountryFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.CountryFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/countries";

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
     * List countries
     * Used to list and search countries. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>code</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.CountryFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return CountriesList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listCountries/">API reference</a>
     */
    private CountriesList listCountries(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CountryFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.CountryFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<CountriesList> localVarResp = listCountriesWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List countries
     * Used to list and search countries. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>code</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.CountryFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listCountries/">API reference</a>
     */
    private ApiResponse<CountriesList> listCountriesWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CountryFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.CountryFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listCountriesCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<CountriesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listCountriesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listCountries for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseCountriesList> listCountriesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CountryFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.CountryFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.CountryFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listCountriesSparse requires a fields selection; call listCountries for the whole model");
        }
        okhttp3.Call localVarCall = listCountriesCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseCountriesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List countries, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseCountriesList} is CountriesList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseCountriesList page = client.contacts().listCountriesSparse(List.of(CountryFields.fromText("...")),
     *         CountryFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listCountries for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listCountries/">API reference</a>
     */
    public com.realtimeregister.model.SparseCountriesList listCountriesSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CountryFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.CountryFilter> params) throws ApiException {
        return listCountriesSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listCountriesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listCountries for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseCountriesList> listCountriesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CountryFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.CountryFilter> params) throws ApiException {
        return listCountriesSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List countries: one page.
     * Used to list and search countries. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>code</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * CountriesList page = client.contacts().listCountries(CountryFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.CountryFilter} and
     * {@code CountryFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listCountriesPages}; every record, page by page, {@code listCountriesAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listCountries/">API reference</a>
     */
    public CountriesList listCountries(com.realtimeregister.ListingParams<com.realtimeregister.model.CountryFilter> params) throws ApiException {
        return listCountries(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listCountries}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<CountriesList> listCountriesWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.CountryFilter> params) throws ApiException {
        return listCountriesWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listCountries} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listCountries would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<CountriesList> listCountriesAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.CountryFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listCountriesCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<CountriesList>(){}.getType();
        return localVarApiClient.<CountriesList, CountriesList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listCountries matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countCountries() throws ApiException {
        return countCountries(null, null);
    }

    /**
     * How many records listCountries matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countCountries(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CountryFilter>> filter) throws ApiException {
        return countCountries(filter, null);
    }

    /**
     * How many records listCountries matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countCountries(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CountryFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listCountries(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listCountries: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listCountries, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listCountries would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportCountries}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<CountriesList> listCountriesPages(com.realtimeregister.ListingParams<com.realtimeregister.model.CountryFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<CountriesList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private CountriesList pending;

            private void advance() {
                if (finished || pending != null) return;
                CountriesList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listCountries(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public CountriesList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                CountriesList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listCountries, page by page as the loop asks for them: the records
     * of {@link #listCountriesPages}, one after the other.
     *
     * <pre>{@code
     * for (Country each : client.contacts().listCountriesAll(CountryFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.Country> listCountriesAll(com.realtimeregister.ListingParams<com.realtimeregister.model.CountryFilter> params) {
        final Iterable<CountriesList> pages = listCountriesPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.Country>() {
            private final java.util.Iterator<CountriesList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.Country> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.Country next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listCountries to {@code sink} as it arrives, unparsed: one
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
    public long exportCountriesTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CountryFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.CountryFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportCountriesCall(fields, params);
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
                throw new ApiException("the export of listCountries could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportCountriesCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CountryFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.CountryFilter> params) {
        String localVarPath = "/countries";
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
     * Every record listCountries matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listCountries would throw.
     *
     * <pre>{@code
     * try (Stream<SparseCountry> records = client.contacts().exportCountries(
     *         List.of(CountryFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseCountry> exportCountries(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CountryFields>> fields) {
        return exportCountries(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportCountries}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseCountry> exportCountries(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CountryFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.CountryFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportCountries requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportCountriesCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseCountry> records = new java.util.Iterator<com.realtimeregister.model.SparseCountry>() {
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
                return new ApiException("the export of listCountries could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseCountry next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseCountry.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseCountry: " + notItsShape.getMessage(), notItsShape);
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
     * listCountries, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain listCountries never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param params the listing's filter, order, page and query
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public CountriesList listCountriesCached(com.realtimeregister.ListingParams<com.realtimeregister.model.CountryFilter> params) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "listCountries", params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<CountriesList>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                CountriesList cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        CountriesList result = listCountries(params);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for listValidationCategories
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listValidationCategories/">API reference</a>
     */
    private okhttp3.Call listValidationCategoriesCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ValidationCategoryFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ValidationCategoryFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listValidationCategoriesCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listValidationCategoriesCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ValidationCategoryFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ValidationCategoryFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/validation/categories";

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
     * List validation categories
     * Used to list and search validation categories. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.ValidationCategoryFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return ValidationCategoriesList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listValidationCategories/">API reference</a>
     */
    private ValidationCategoriesList listValidationCategories(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ValidationCategoryFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ValidationCategoryFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<ValidationCategoriesList> localVarResp = listValidationCategoriesWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List validation categories
     * Used to list and search validation categories. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.ValidationCategoryFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listValidationCategories/">API reference</a>
     */
    private ApiResponse<ValidationCategoriesList> listValidationCategoriesWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ValidationCategoryFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ValidationCategoryFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listValidationCategoriesCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<ValidationCategoriesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listValidationCategoriesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listValidationCategories for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseValidationCategoriesList> listValidationCategoriesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ValidationCategoryFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.ValidationCategoryFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.ValidationCategoryFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listValidationCategoriesSparse requires a fields selection; call listValidationCategories for the whole model");
        }
        okhttp3.Call localVarCall = listValidationCategoriesCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseValidationCategoriesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List validation categories, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseValidationCategoriesList} is ValidationCategoriesList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseValidationCategoriesList page = client.contacts().listValidationCategoriesSparse(List.of(ValidationCategoryFields.fromText("...")),
     *         ValidationCategoryFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listValidationCategories for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listValidationCategories/">API reference</a>
     */
    public com.realtimeregister.model.SparseValidationCategoriesList listValidationCategoriesSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ValidationCategoryFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.ValidationCategoryFilter> params) throws ApiException {
        return listValidationCategoriesSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listValidationCategoriesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listValidationCategories for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseValidationCategoriesList> listValidationCategoriesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ValidationCategoryFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.ValidationCategoryFilter> params) throws ApiException {
        return listValidationCategoriesSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List validation categories: one page.
     * Used to list and search validation categories. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>name</td><td>String</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * ValidationCategoriesList page = client.contacts().listValidationCategories(ValidationCategoryFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.ValidationCategoryFilter} and
     * {@code ValidationCategoryFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listValidationCategoriesPages}; every record, page by page, {@code listValidationCategoriesAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/listValidationCategories/">API reference</a>
     */
    public ValidationCategoriesList listValidationCategories(com.realtimeregister.ListingParams<com.realtimeregister.model.ValidationCategoryFilter> params) throws ApiException {
        return listValidationCategories(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listValidationCategories}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<ValidationCategoriesList> listValidationCategoriesWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.ValidationCategoryFilter> params) throws ApiException {
        return listValidationCategoriesWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listValidationCategories} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listValidationCategories would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<ValidationCategoriesList> listValidationCategoriesAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.ValidationCategoryFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listValidationCategoriesCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<ValidationCategoriesList>(){}.getType();
        return localVarApiClient.<ValidationCategoriesList, ValidationCategoriesList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listValidationCategories matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countValidationCategories() throws ApiException {
        return countValidationCategories(null, null);
    }

    /**
     * How many records listValidationCategories matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countValidationCategories(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ValidationCategoryFilter>> filter) throws ApiException {
        return countValidationCategories(filter, null);
    }

    /**
     * How many records listValidationCategories matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countValidationCategories(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.ValidationCategoryFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listValidationCategories(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listValidationCategories: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listValidationCategories, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listValidationCategories would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportValidationCategories}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<ValidationCategoriesList> listValidationCategoriesPages(com.realtimeregister.ListingParams<com.realtimeregister.model.ValidationCategoryFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<ValidationCategoriesList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private ValidationCategoriesList pending;

            private void advance() {
                if (finished || pending != null) return;
                ValidationCategoriesList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listValidationCategories(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public ValidationCategoriesList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                ValidationCategoriesList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listValidationCategories, page by page as the loop asks for them: the records
     * of {@link #listValidationCategoriesPages}, one after the other.
     *
     * <pre>{@code
     * for (ValidationCategory each : client.contacts().listValidationCategoriesAll(ValidationCategoryFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.ValidationCategory> listValidationCategoriesAll(com.realtimeregister.ListingParams<com.realtimeregister.model.ValidationCategoryFilter> params) {
        final Iterable<ValidationCategoriesList> pages = listValidationCategoriesPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.ValidationCategory>() {
            private final java.util.Iterator<ValidationCategoriesList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.ValidationCategory> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.ValidationCategory next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listValidationCategories to {@code sink} as it arrives, unparsed: one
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
    public long exportValidationCategoriesTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ValidationCategoryFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ValidationCategoryFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportValidationCategoriesCall(fields, params);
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
                throw new ApiException("the export of listValidationCategories could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportValidationCategoriesCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ValidationCategoryFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ValidationCategoryFilter> params) {
        String localVarPath = "/validation/categories";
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
     * Every record listValidationCategories matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listValidationCategories would throw.
     *
     * <pre>{@code
     * try (Stream<SparseValidationCategory> records = client.contacts().exportValidationCategories(
     *         List.of(ValidationCategoryFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseValidationCategory> exportValidationCategories(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ValidationCategoryFields>> fields) {
        return exportValidationCategories(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportValidationCategories}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseValidationCategory> exportValidationCategories(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.ValidationCategoryFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.ValidationCategoryFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportValidationCategories requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportValidationCategoriesCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseValidationCategory> records = new java.util.Iterator<com.realtimeregister.model.SparseValidationCategory>() {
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
                return new ApiException("the export of listValidationCategories could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseValidationCategory next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseValidationCategory.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseValidationCategory: " + notItsShape.getMessage(), notItsShape);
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
     * listValidationCategories, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain listValidationCategories never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param params the listing's filter, order, page and query
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ValidationCategoriesList listValidationCategoriesCached(com.realtimeregister.ListingParams<com.realtimeregister.model.ValidationCategoryFilter> params) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "listValidationCategories", params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<ValidationCategoriesList>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                ValidationCategoriesList cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        ValidationCategoriesList result = listValidationCategories(params);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for splitContact
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/splitContact/">API reference</a>
     */
    private okhttp3.Call splitContactCall(String handle, SplitContactCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return splitContactCallWithSelection(null, handle, command);
    }

    private okhttp3.Call splitContactCallWithSelection(String rtrFields, String handle, SplitContactCommand command) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/contacts/{handle}/split"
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
     * Split Contact
     * Used to split a contact in two separate contacts. Main purpose is to enable updates to a contact when a registry does not allow a specific update without having to update all domains using the contact. In this case the "split" can be used to separate the prohibiting registries to a new contact, enabling the existing contact to be updated. <p>The new contact will have the same contact details and validations are copied. Additional properties will be moved to the new contact for the selected registries, others will stay at the old contact. <p>All domains from the selected registries, using the old contact, will be updated to use the new contact. No actual change is made at the registry. <p>This method can also be used to duplicate a contact while retaining its validations.
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/splitContact/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> splitContact(String handle, SplitContactCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(splitContactWithHttpInfo(handle, command));
    }

    /**
     * Split Contact
     * Used to split a contact in two separate contacts. Main purpose is to enable updates to a contact when a registry does not allow a specific update without having to update all domains using the contact. In this case the "split" can be used to separate the prohibiting registries to a new contact, enabling the existing contact to be updated. <p>The new contact will have the same contact details and validations are copied. Additional properties will be moved to the new contact for the selected registries, others will stay at the old contact. <p>All domains from the selected registries, using the old contact, will be updated to use the new contact. No actual change is made at the registry. <p>This method can also be used to duplicate a contact while retaining its validations.
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/splitContact/">API reference</a>
     */
    public ApiResponse<Void> splitContactWithHttpInfo(String handle, SplitContactCommand command) throws ApiException {
        okhttp3.Call localVarCall = splitContactCall(handle, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Split Contact, without blocking: what {@link #splitContact} returns, once the api answered.
     * Used to split a contact in two separate contacts. Main purpose is to enable updates to a contact when a registry does not allow a specific update without having to update all domains using the contact. In this case the "split" can be used to separate the prohibiting registries to a new contact, enabling the existing contact to be updated. <p>The new contact will have the same contact details and validations are copied. Additional properties will be moved to the new contact for the selected registries, others will stay at the old contact. <p>All domains from the selected registries, using the old contact, will be updated to use the new contact. No actual change is made at the registry. <p>This method can also be used to duplicate a contact while retaining its validations.
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} splitContact would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/splitContact/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> splitContactAsync(String handle, SplitContactCommand command) throws ApiException {
        okhttp3.Call localVarCall = splitContactCall(handle, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for updateContact
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/updateContact/">API reference</a>
     */
    private okhttp3.Call updateContactCall(String handle, UpdateContactCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateContactCallWithSelection(null, handle, command);
    }

    private okhttp3.Call updateContactCallWithSelection(String rtrFields, String handle, UpdateContactCommand command) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/contacts/{handle}/update"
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
     * Update Contact
     * Used to update a contact. Only specified fields are updated, to remove an optional field specify it as empty.
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/updateContact/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> updateContact(String handle, UpdateContactCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateContactWithHttpInfo(handle, command));
    }

    /**
     * Update Contact
     * Used to update a contact. Only specified fields are updated, to remove an optional field specify it as empty.
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/updateContact/">API reference</a>
     */
    public ApiResponse<Void> updateContactWithHttpInfo(String handle, UpdateContactCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateContactCall(handle, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Update Contact, without blocking: what {@link #updateContact} returns, once the api answered.
     * Used to update a contact. Only specified fields are updated, to remove an optional field specify it as empty.
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateContact would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/updateContact/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> updateContactAsync(String handle, UpdateContactCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateContactCall(handle, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for updateContactRegistryProperties
     * @param handle The contact handle (required)
     * @param registry The name of the registry (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/updateContactRegistryProperties/">API reference</a>
     */
    private okhttp3.Call updateContactRegistryPropertiesCall(String handle, String registry, UpdateContactRegistryPropertiesCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return updateContactRegistryPropertiesCallWithSelection(null, handle, registry, command);
    }

    private okhttp3.Call updateContactRegistryPropertiesCallWithSelection(String rtrFields, String handle, String registry, UpdateContactRegistryPropertiesCommand command) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        if (registry == null) {
            throw new IllegalArgumentException("registry is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/contacts/{handle}/{registry}/update"
            .replace("{" + "handle" + "}", localVarApiClient.pathSegment("handle", handle.toString()))
            .replace("{" + "registry" + "}", localVarApiClient.pathSegment("registry", registry.toString()))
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { handle, registry, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Update contact registry properties
     * Used to update contact registry properties, available properties can be dynamically listed using the <a href="https://realtimeregister.com/docs/api/providers/infoTld/">tld info</a> call. Also an overview is provided on the <a href="https://dm.realtimeregister.com/app/support/metadata#tab-contactProperties">properties overview</a> page.
     * @param handle The contact handle (required)
     * @param registry The name of the registry (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/updateContactRegistryProperties/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> updateContactRegistryProperties(String handle, String registry, UpdateContactRegistryPropertiesCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(updateContactRegistryPropertiesWithHttpInfo(handle, registry, command));
    }

    /**
     * Update contact registry properties
     * Used to update contact registry properties, available properties can be dynamically listed using the <a href="https://realtimeregister.com/docs/api/providers/infoTld/">tld info</a> call. Also an overview is provided on the <a href="https://dm.realtimeregister.com/app/support/metadata#tab-contactProperties">properties overview</a> page.
     * @param handle The contact handle (required)
     * @param registry The name of the registry (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/updateContactRegistryProperties/">API reference</a>
     */
    public ApiResponse<Void> updateContactRegistryPropertiesWithHttpInfo(String handle, String registry, UpdateContactRegistryPropertiesCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateContactRegistryPropertiesCall(handle, registry, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Update contact registry properties, without blocking: what {@link #updateContactRegistryProperties} returns, once the api answered.
     * Used to update contact registry properties, available properties can be dynamically listed using the <a href="https://realtimeregister.com/docs/api/providers/infoTld/">tld info</a> call. Also an overview is provided on the <a href="https://dm.realtimeregister.com/app/support/metadata#tab-contactProperties">properties overview</a> page.
     * @param handle The contact handle (required)
     * @param registry The name of the registry (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} updateContactRegistryProperties would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/updateContactRegistryProperties/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> updateContactRegistryPropertiesAsync(String handle, String registry, UpdateContactRegistryPropertiesCommand command) throws ApiException {
        okhttp3.Call localVarCall = updateContactRegistryPropertiesCall(handle, registry, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for validateContact
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/contacts/validateContact/">API reference</a>
     */
    private okhttp3.Call validateContactCall(String handle, ValidateContactCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return validateContactCallWithSelection(null, handle, command);
    }

    private okhttp3.Call validateContactCallWithSelection(String rtrFields, String handle, ValidateContactCommand command) {
        if (handle == null) {
            throw new IllegalArgumentException("handle is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/customers/{customer}/contacts/{handle}/validate"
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
     * Validate contact
     * Used to start preemptive validation of a contact or send a reminder for an active contact validation.
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/validateContact/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> validateContact(String handle, ValidateContactCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(validateContactWithHttpInfo(handle, command));
    }

    /**
     * Validate contact
     * Used to start preemptive validation of a contact or send a reminder for an active contact validation.
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/validateContact/">API reference</a>
     */
    public ApiResponse<Void> validateContactWithHttpInfo(String handle, ValidateContactCommand command) throws ApiException {
        okhttp3.Call localVarCall = validateContactCall(handle, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Validate contact, without blocking: what {@link #validateContact} returns, once the api answered.
     * Used to start preemptive validation of a contact or send a reminder for an active contact validation.
     * @param handle The contact handle (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} validateContact would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/contacts/validateContact/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> validateContactAsync(String handle, ValidateContactCommand command) throws ApiException {
        okhttp3.Call localVarCall = validateContactCall(handle, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
}
