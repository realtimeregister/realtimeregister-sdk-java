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

import com.realtimeregister.model.ConversionCurrency;
import com.realtimeregister.model.CreditInfo;
import com.realtimeregister.model.Customer;
import com.realtimeregister.model.ExchangeRate;
import com.realtimeregister.model.FinancialTransaction;
import com.realtimeregister.model.FinancialTransactionsList;
import com.realtimeregister.model.InternalSRSDetails;
import com.realtimeregister.model.PriceList;
import com.realtimeregister.model.SrsError;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Financial operations: {@code client.financial()} of a {@link RealtimeRegisterClient}.
 */
public final class FinancialApi {
    private final ApiClient localVarApiClient;

    FinancialApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for getCredit
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/financial/getCredit/">API reference</a>
     */
    private okhttp3.Call getCreditCall() {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getCreditCallWithSelection(null);
    }

    private okhttp3.Call getCreditCallWithSelection(String rtrFields) {
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/credit"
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get credits
     * Used to retrieve the available credits of the customer account
     * @return CreditInfo
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getCredit/">API reference</a>
     */
    public CreditInfo getCredit() throws ApiException {
        ApiResponse<CreditInfo> localVarResp = getCreditWithHttpInfo();
        return localVarResp.getData();
    }

    /**
     * Get credits
     * Used to retrieve the available credits of the customer account
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getCredit/">API reference</a>
     */
    public ApiResponse<CreditInfo> getCreditWithHttpInfo() throws ApiException {
        okhttp3.Call localVarCall = getCreditCall();
        Type localVarReturnType = new TypeToken<CreditInfo>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get credits, without blocking: what {@link #getCredit} returns, once the api answered.
     * Used to retrieve the available credits of the customer account
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getCredit would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getCredit/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<CreditInfo> getCreditAsync() throws ApiException {
        okhttp3.Call localVarCall = getCreditCall();
        Type localVarReturnType = new TypeToken<CreditInfo>(){}.getType();
        return localVarApiClient.<CreditInfo, CreditInfo>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for getCustomer
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/financial/getCustomer/">API reference</a>
     */
    private okhttp3.Call getCustomerCall() {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getCustomerCallWithSelection(null);
    }

    private okhttp3.Call getCustomerCallWithSelection(String rtrFields) {
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}"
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get customer
     * Used to get the customer account
     * @return Customer
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getCustomer/">API reference</a>
     */
    public Customer getCustomer() throws ApiException {
        ApiResponse<Customer> localVarResp = getCustomerWithHttpInfo();
        return localVarResp.getData();
    }

    /**
     * Get customer
     * Used to get the customer account
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getCustomer/">API reference</a>
     */
    public ApiResponse<Customer> getCustomerWithHttpInfo() throws ApiException {
        okhttp3.Call localVarCall = getCustomerCall();
        Type localVarReturnType = new TypeToken<Customer>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get customer, without blocking: what {@link #getCustomer} returns, once the api answered.
     * Used to get the customer account
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getCustomer would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getCustomer/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<Customer> getCustomerAsync() throws ApiException {
        okhttp3.Call localVarCall = getCustomerCall();
        Type localVarReturnType = new TypeToken<Customer>(){}.getType();
        return localVarApiClient.<Customer, Customer>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getCustomer with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseCustomer} is Customer with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getCustomer for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getCustomer/">API reference</a>
     */
    public com.realtimeregister.model.SparseCustomer getCustomerSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CustomerFields>> fields) throws ApiException {
        return getCustomerSparseWithHttpInfo(fields).getData();
    }

    /**
     * {@link #getCustomerSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getCustomer for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseCustomer> getCustomerSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CustomerFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getCustomerSparse requires a fields selection; call getCustomer for the whole model");
        }
        okhttp3.Call localVarCall = getCustomerCallWithSelection(com.realtimeregister.Filter.fieldsText(fields));
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseCustomer>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for getExchangeRates
     * @param currency The currency to convert to (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/financial/getExchangeRates/">API reference</a>
     */
    private okhttp3.Call getExchangeRatesCall(ConversionCurrency currency) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getExchangeRatesCallWithSelection(null, currency);
    }

    private okhttp3.Call getExchangeRatesCallWithSelection(String rtrFields, ConversionCurrency currency) {
        if (currency == null) {
            throw new IllegalArgumentException("currency is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/exchangerates/{currency}"
            .replace("{" + "currency" + "}", localVarApiClient.pathSegment("currency", currency.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { currency, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get exchange rates
     * Used to get current exchange rates used when converting to the requested currency, only USD and EUR supported
     * @param currency The currency to convert to (required)
     * @return ExchangeRate
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getExchangeRates/">API reference</a>
     */
    public ExchangeRate getExchangeRates(ConversionCurrency currency) throws ApiException {
        ApiResponse<ExchangeRate> localVarResp = getExchangeRatesWithHttpInfo(currency);
        return localVarResp.getData();
    }

    /**
     * Get exchange rates
     * Used to get current exchange rates used when converting to the requested currency, only USD and EUR supported
     * @param currency The currency to convert to (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getExchangeRates/">API reference</a>
     */
    public ApiResponse<ExchangeRate> getExchangeRatesWithHttpInfo(ConversionCurrency currency) throws ApiException {
        okhttp3.Call localVarCall = getExchangeRatesCall(currency);
        Type localVarReturnType = new TypeToken<ExchangeRate>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get exchange rates, without blocking: what {@link #getExchangeRates} returns, once the api answered.
     * Used to get current exchange rates used when converting to the requested currency, only USD and EUR supported
     * @param currency The currency to convert to (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getExchangeRates would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getExchangeRates/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<ExchangeRate> getExchangeRatesAsync(ConversionCurrency currency) throws ApiException {
        okhttp3.Call localVarCall = getExchangeRatesCall(currency);
        Type localVarReturnType = new TypeToken<ExchangeRate>(){}.getType();
        return localVarApiClient.<ExchangeRate, ExchangeRate>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for getFinancialTransaction
     * @param id The transaction ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/financial/getFinancialTransaction/">API reference</a>
     */
    private okhttp3.Call getFinancialTransactionCall(Long id) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getFinancialTransactionCallWithSelection(null, id);
    }

    private okhttp3.Call getFinancialTransactionCallWithSelection(String rtrFields, Long id) {
        if (id == null) {
            throw new IllegalArgumentException("id is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/billing/financialtransactions/{id}"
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
     * Get financial transaction
     * Used to get a financial transaction
     * @param id The transaction ID (required)
     * @return FinancialTransaction
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getFinancialTransaction/">API reference</a>
     */
    public FinancialTransaction getFinancialTransaction(Long id) throws ApiException {
        ApiResponse<FinancialTransaction> localVarResp = getFinancialTransactionWithHttpInfo(id);
        return localVarResp.getData();
    }

    /**
     * Get financial transaction
     * Used to get a financial transaction
     * @param id The transaction ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getFinancialTransaction/">API reference</a>
     */
    public ApiResponse<FinancialTransaction> getFinancialTransactionWithHttpInfo(Long id) throws ApiException {
        okhttp3.Call localVarCall = getFinancialTransactionCall(id);
        Type localVarReturnType = new TypeToken<FinancialTransaction>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get financial transaction, without blocking: what {@link #getFinancialTransaction} returns, once the api answered.
     * Used to get a financial transaction
     * @param id The transaction ID (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getFinancialTransaction would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getFinancialTransaction/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<FinancialTransaction> getFinancialTransactionAsync(Long id) throws ApiException {
        okhttp3.Call localVarCall = getFinancialTransactionCall(id);
        Type localVarReturnType = new TypeToken<FinancialTransaction>(){}.getType();
        return localVarApiClient.<FinancialTransaction, FinancialTransaction>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getFinancialTransaction with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseFinancialTransaction} is FinancialTransaction with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getFinancialTransaction for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getFinancialTransaction/">API reference</a>
     */
    public com.realtimeregister.model.SparseFinancialTransaction getFinancialTransactionSparse(Long id, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.FinancialTransactionFields>> fields) throws ApiException {
        return getFinancialTransactionSparseWithHttpInfo(id, fields).getData();
    }

    /**
     * {@link #getFinancialTransactionSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getFinancialTransaction for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseFinancialTransaction> getFinancialTransactionSparseWithHttpInfo(Long id, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.FinancialTransactionFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getFinancialTransactionSparse requires a fields selection; call getFinancialTransaction for the whole model");
        }
        okhttp3.Call localVarCall = getFinancialTransactionCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), id);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseFinancialTransaction>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for getPriceList
     * @param currency The currency to convert to. The conversion is done using exchange rates that are updated daily (optional)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/financial/getPriceList/">API reference</a>
     */
    private okhttp3.Call getPriceListCall(@Nullable ConversionCurrency currency) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getPriceListCallWithSelection(null, currency);
    }

    private okhttp3.Call getPriceListCallWithSelection(String rtrFields, @Nullable ConversionCurrency currency) {
        Object localVarPostBody = null;
        String localVarPath = "/customers/{customer}/pricelist"
            // the customer is client-level configuration, not an argument: the parameter
            // was lifted out of the signature and the {customer} segment is filled in here
            .replace("{" + "customer" + "}", localVarApiClient.pathSegment("customer", localVarApiClient.requireCustomer()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        if (currency != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("currency", currency));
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { currency, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get pricelist
     * Used to get a topical list of prices for all products that are applicable for the specified customer
     * @param currency The currency to convert to. The conversion is done using exchange rates that are updated daily (optional)
     * @return PriceList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getPriceList/">API reference</a>
     */
    public PriceList getPriceList(@Nullable ConversionCurrency currency) throws ApiException {
        ApiResponse<PriceList> localVarResp = getPriceListWithHttpInfo(currency);
        return localVarResp.getData();
    }

    /**
     * Get pricelist
     * Used to get a topical list of prices for all products that are applicable for the specified customer
     * @param currency The currency to convert to. The conversion is done using exchange rates that are updated daily (optional)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getPriceList/">API reference</a>
     */
    public ApiResponse<PriceList> getPriceListWithHttpInfo(@Nullable ConversionCurrency currency) throws ApiException {
        okhttp3.Call localVarCall = getPriceListCall(currency);
        Type localVarReturnType = new TypeToken<PriceList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get pricelist, without blocking: what {@link #getPriceList} returns, once the api answered.
     * Used to get a topical list of prices for all products that are applicable for the specified customer
     * @param currency The currency to convert to. The conversion is done using exchange rates that are updated daily (optional)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getPriceList would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/getPriceList/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<PriceList> getPriceListAsync(@Nullable ConversionCurrency currency) throws ApiException {
        okhttp3.Call localVarCall = getPriceListCall(currency);
        Type localVarReturnType = new TypeToken<PriceList>(){}.getType();
        return localVarApiClient.<PriceList, PriceList>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }

    /**
     * getPriceList, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain getPriceList never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param currency The currency to convert to. The conversion is done using exchange rates that are updated daily (optional)
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public PriceList getPriceListCached(@Nullable ConversionCurrency currency) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "getPriceList", currency);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<PriceList>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                PriceList cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        PriceList result = getPriceList(currency);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for listExchangeRates
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/financial/listExchangeRates/">API reference</a>
     */
    private okhttp3.Call listExchangeRatesCall() {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listExchangeRatesCallWithSelection(null);
    }

    private okhttp3.Call listExchangeRatesCallWithSelection(String rtrFields) {
        Object localVarPostBody = null;
        String localVarPath = "/exchangerates";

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
     * List exchange rates
     * Used to list all available exchangerates
     * @return List&lt;ExchangeRate&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/listExchangeRates/">API reference</a>
     */
    public List<ExchangeRate> listExchangeRates() throws ApiException {
        ApiResponse<List<ExchangeRate>> localVarResp = listExchangeRatesWithHttpInfo();
        return localVarResp.getData();
    }

    /**
     * List exchange rates
     * Used to list all available exchangerates
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/listExchangeRates/">API reference</a>
     */
    public ApiResponse<List<ExchangeRate>> listExchangeRatesWithHttpInfo() throws ApiException {
        okhttp3.Call localVarCall = listExchangeRatesCall();
        Type localVarReturnType = new TypeToken<List<ExchangeRate>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List exchange rates, without blocking: what {@link #listExchangeRates} returns, once the api answered.
     * Used to list all available exchangerates
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} listExchangeRates would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/listExchangeRates/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<List<ExchangeRate>> listExchangeRatesAsync() throws ApiException {
        okhttp3.Call localVarCall = listExchangeRatesCall();
        Type localVarReturnType = new TypeToken<List<ExchangeRate>>(){}.getType();
        return localVarApiClient.<List<ExchangeRate>, List<ExchangeRate>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for listFinancialTransactions
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/financial/listFinancialTransactions/">API reference</a>
     */
    private okhttp3.Call listFinancialTransactionsCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.FinancialTransactionFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.FinancialTransactionFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listFinancialTransactionsCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listFinancialTransactionsCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.FinancialTransactionFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.FinancialTransactionFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/billing/financialtransactions";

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
     * List financial transactions
     * Used to list and search financial transactions. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>date</td><td>Timestamp</td><td>✓</td></tr><tr><td>amount</td><td>Integer</td><td>✓</td></tr><tr><td>processId</td><td>Integer</td><td>✓</td></tr><tr><td>processType</td><td>String</td><td>✓</td></tr><tr><td>processAction</td><td>String</td><td>✓</td></tr><tr><td>processIdentifier</td><td>String</td><td>✓</td></tr><tr><td>billableAmount</td><td>List &lt;Integer&gt;</td><td></td></tr><tr><td>billableProduct</td><td>String</td><td></td></tr><tr><td>billableAction</td><td>String</td><td></td></tr><tr><td>billableProviderName</td><td>String</td><td></td></tr><tr><td>currency</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.FinancialTransactionFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return FinancialTransactionsList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/listFinancialTransactions/">API reference</a>
     */
    private FinancialTransactionsList listFinancialTransactions(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.FinancialTransactionFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.FinancialTransactionFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<FinancialTransactionsList> localVarResp = listFinancialTransactionsWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List financial transactions
     * Used to list and search financial transactions. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>date</td><td>Timestamp</td><td>✓</td></tr><tr><td>amount</td><td>Integer</td><td>✓</td></tr><tr><td>processId</td><td>Integer</td><td>✓</td></tr><tr><td>processType</td><td>String</td><td>✓</td></tr><tr><td>processAction</td><td>String</td><td>✓</td></tr><tr><td>processIdentifier</td><td>String</td><td>✓</td></tr><tr><td>billableAmount</td><td>List &lt;Integer&gt;</td><td></td></tr><tr><td>billableProduct</td><td>String</td><td></td></tr><tr><td>billableAction</td><td>String</td><td></td></tr><tr><td>billableProviderName</td><td>String</td><td></td></tr><tr><td>currency</td><td>String</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.FinancialTransactionFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/financial/listFinancialTransactions/">API reference</a>
     */
    private ApiResponse<FinancialTransactionsList> listFinancialTransactionsWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.FinancialTransactionFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.FinancialTransactionFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listFinancialTransactionsCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<FinancialTransactionsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listFinancialTransactionsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listFinancialTransactions for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseFinancialTransactionsList> listFinancialTransactionsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.FinancialTransactionFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.FinancialTransactionFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.FinancialTransactionFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listFinancialTransactionsSparse requires a fields selection; call listFinancialTransactions for the whole model");
        }
        okhttp3.Call localVarCall = listFinancialTransactionsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseFinancialTransactionsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List financial transactions, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseFinancialTransactionsList} is FinancialTransactionsList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseFinancialTransactionsList page = client.financial().listFinancialTransactionsSparse(List.of(FinancialTransactionFields.fromText("...")),
     *         FinancialTransactionFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listFinancialTransactions for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/listFinancialTransactions/">API reference</a>
     */
    public com.realtimeregister.model.SparseFinancialTransactionsList listFinancialTransactionsSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.FinancialTransactionFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.FinancialTransactionFilter> params) throws ApiException {
        return listFinancialTransactionsSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listFinancialTransactionsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listFinancialTransactions for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseFinancialTransactionsList> listFinancialTransactionsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.FinancialTransactionFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.FinancialTransactionFilter> params) throws ApiException {
        return listFinancialTransactionsSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List financial transactions: one page.
     * Used to list and search financial transactions. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>date</td><td>Timestamp</td><td>✓</td></tr><tr><td>amount</td><td>Integer</td><td>✓</td></tr><tr><td>processId</td><td>Integer</td><td>✓</td></tr><tr><td>processType</td><td>String</td><td>✓</td></tr><tr><td>processAction</td><td>String</td><td>✓</td></tr><tr><td>processIdentifier</td><td>String</td><td>✓</td></tr><tr><td>billableAmount</td><td>List &lt;Integer&gt;</td><td></td></tr><tr><td>billableProduct</td><td>String</td><td></td></tr><tr><td>billableAction</td><td>String</td><td></td></tr><tr><td>billableProviderName</td><td>String</td><td></td></tr><tr><td>currency</td><td>String</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * FinancialTransactionsList page = client.financial().listFinancialTransactions(FinancialTransactionFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.FinancialTransactionFilter} and
     * {@code FinancialTransactionFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listFinancialTransactionsPages}; every record, page by page, {@code listFinancialTransactionsAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/financial/listFinancialTransactions/">API reference</a>
     */
    public FinancialTransactionsList listFinancialTransactions(com.realtimeregister.ListingParams<com.realtimeregister.model.FinancialTransactionFilter> params) throws ApiException {
        return listFinancialTransactions(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listFinancialTransactions}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<FinancialTransactionsList> listFinancialTransactionsWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.FinancialTransactionFilter> params) throws ApiException {
        return listFinancialTransactionsWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listFinancialTransactions} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listFinancialTransactions would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<FinancialTransactionsList> listFinancialTransactionsAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.FinancialTransactionFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listFinancialTransactionsCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<FinancialTransactionsList>(){}.getType();
        return localVarApiClient.<FinancialTransactionsList, FinancialTransactionsList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listFinancialTransactions matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countFinancialTransactions() throws ApiException {
        return countFinancialTransactions(null, null);
    }

    /**
     * How many records listFinancialTransactions matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countFinancialTransactions(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.FinancialTransactionFilter>> filter) throws ApiException {
        return countFinancialTransactions(filter, null);
    }

    /**
     * How many records listFinancialTransactions matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countFinancialTransactions(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.FinancialTransactionFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listFinancialTransactions(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listFinancialTransactions: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listFinancialTransactions, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listFinancialTransactions would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportFinancialTransactions}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<FinancialTransactionsList> listFinancialTransactionsPages(com.realtimeregister.ListingParams<com.realtimeregister.model.FinancialTransactionFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<FinancialTransactionsList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private FinancialTransactionsList pending;

            private void advance() {
                if (finished || pending != null) return;
                FinancialTransactionsList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listFinancialTransactions(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public FinancialTransactionsList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                FinancialTransactionsList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listFinancialTransactions, page by page as the loop asks for them: the records
     * of {@link #listFinancialTransactionsPages}, one after the other.
     *
     * <pre>{@code
     * for (FinancialTransaction each : client.financial().listFinancialTransactionsAll(FinancialTransactionFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.FinancialTransaction> listFinancialTransactionsAll(com.realtimeregister.ListingParams<com.realtimeregister.model.FinancialTransactionFilter> params) {
        final Iterable<FinancialTransactionsList> pages = listFinancialTransactionsPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.FinancialTransaction>() {
            private final java.util.Iterator<FinancialTransactionsList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.FinancialTransaction> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.FinancialTransaction next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listFinancialTransactions to {@code sink} as it arrives, unparsed: one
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
    public long exportFinancialTransactionsTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.FinancialTransactionFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.FinancialTransactionFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportFinancialTransactionsCall(fields, params);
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
                throw new ApiException("the export of listFinancialTransactions could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportFinancialTransactionsCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.FinancialTransactionFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.FinancialTransactionFilter> params) {
        String localVarPath = "/billing/financialtransactions";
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
     * Every record listFinancialTransactions matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listFinancialTransactions would throw.
     *
     * <pre>{@code
     * try (Stream<SparseFinancialTransaction> records = client.financial().exportFinancialTransactions(
     *         List.of(FinancialTransactionFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseFinancialTransaction> exportFinancialTransactions(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.FinancialTransactionFields>> fields) {
        return exportFinancialTransactions(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportFinancialTransactions}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseFinancialTransaction> exportFinancialTransactions(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.FinancialTransactionFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.FinancialTransactionFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportFinancialTransactions requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportFinancialTransactionsCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseFinancialTransaction> records = new java.util.Iterator<com.realtimeregister.model.SparseFinancialTransaction>() {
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
                return new ApiException("the export of listFinancialTransactions could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseFinancialTransaction next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseFinancialTransaction.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseFinancialTransaction: " + notItsShape.getMessage(), notItsShape);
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
}
