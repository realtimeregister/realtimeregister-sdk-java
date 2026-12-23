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

import com.realtimeregister.model.AuthKeyResponse;
import com.realtimeregister.model.Certificate;
import com.realtimeregister.model.CertificateFormat;
import com.realtimeregister.model.CertificateResponse;
import com.realtimeregister.model.CertificatesList;
import com.realtimeregister.model.CsrInfoResponse;
import com.realtimeregister.model.DecodeCsrCommand;
import com.realtimeregister.model.GenerateAuthKeyCommand;
import com.realtimeregister.model.ImportCertificateCommand;
import com.realtimeregister.model.InternalSRSDetails;
import com.realtimeregister.model.ProviderUnavailable;
import com.realtimeregister.model.ReissueCertificateCommand;
import com.realtimeregister.model.RenewCertificateCommand;
import com.realtimeregister.model.RequestCertificateCommand;
import com.realtimeregister.model.RevokeCertificateCommand;
import com.realtimeregister.model.ScheduleValidationCallCommand;
import com.realtimeregister.model.SendSubscriberAgreementCommand;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.SslProduct;
import com.realtimeregister.model.SslProductsList;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * The Ssl operations: {@code client.ssl()} of a {@link RealtimeRegisterClient}.
 */
public final class SslApi {
    private final ApiClient localVarApiClient;

    SslApi(ApiClient apiClient) {
        this.localVarApiClient = apiClient;
    }

    /**
     * Build call for decodeCsr
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/decodeCsr/">API reference</a>
     */
    private okhttp3.Call decodeCsrCall(DecodeCsrCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return decodeCsrCallWithSelection(null, command);
    }

    private okhttp3.Call decodeCsrCallWithSelection(String rtrFields, DecodeCsrCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/decodecsr";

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
     * Decode CSR
     * Used to decode a Certificate Signing Request.
     * @param command  (required)
     * @return CsrInfoResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/decodeCsr/">API reference</a>
     */
    public CsrInfoResponse decodeCsr(DecodeCsrCommand command) throws ApiException {
        ApiResponse<CsrInfoResponse> localVarResp = decodeCsrWithHttpInfo(command);
        return localVarResp.getData();
    }

    /**
     * Decode CSR
     * Used to decode a Certificate Signing Request.
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/decodeCsr/">API reference</a>
     */
    public ApiResponse<CsrInfoResponse> decodeCsrWithHttpInfo(DecodeCsrCommand command) throws ApiException {
        okhttp3.Call localVarCall = decodeCsrCall(command);
        Type localVarReturnType = new TypeToken<CsrInfoResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Decode CSR, without blocking: what {@link #decodeCsr} returns, once the api answered.
     * Used to decode a Certificate Signing Request.
     * @param command  (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} decodeCsr would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/decodeCsr/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<CsrInfoResponse> decodeCsrAsync(DecodeCsrCommand command) throws ApiException {
        okhttp3.Call localVarCall = decodeCsrCall(command);
        Type localVarReturnType = new TypeToken<CsrInfoResponse>(){}.getType();
        return localVarApiClient.<CsrInfoResponse, CsrInfoResponse>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for downloadCertificate
     * @param certificateId The certificate ID (required)
     * @param format The format to download the certificate in (optional)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/downloadCertificate/">API reference</a>
     */
    private okhttp3.Call downloadCertificateCall(Long certificateId, @Nullable CertificateFormat format) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return downloadCertificateCallWithSelection(null, certificateId, format);
    }

    private okhttp3.Call downloadCertificateCallWithSelection(String rtrFields, Long certificateId, @Nullable CertificateFormat format) {
        if (certificateId == null) {
            throw new IllegalArgumentException("certificateId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/ssl/certificates/{certificateId}/download"
            .replace("{" + "certificateId" + "}", localVarApiClient.pathSegment("certificateId", certificateId.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        if (format != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("format", format));
        }

        final String[] localVarAccepts = {
            "application/octet-stream",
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { certificateId, format, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Download
     * Used to download a certificate
     * @param certificateId The certificate ID (required)
     * @param format The format to download the certificate in (optional)
     * @return the content itself, as bytes: the api sends it base64 encoded ({@code format: byte}) and this method
     *     decodes it, so the bytes are what the description below says the body decodes to and can be written to a
     *     file as they are. A body that is not base64 throws ApiException.
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/downloadCertificate/">API reference</a>
     */
    public byte[] downloadCertificate(Long certificateId, @Nullable CertificateFormat format) throws ApiException {
        ApiResponse<byte[]> localVarResp = downloadCertificateWithHttpInfo(certificateId, format);
        return localVarResp.getData();
    }

    /**
     * Download
     * Used to download a certificate
     * @param certificateId The certificate ID (required)
     * @param format The format to download the certificate in (optional)
     * @return the answer with its status and headers: the data is the content itself, the bytes the
     *     base64 the api sends ({@code format: byte}) decodes to
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/downloadCertificate/">API reference</a>
     */
    public ApiResponse<byte[]> downloadCertificateWithHttpInfo(Long certificateId, @Nullable CertificateFormat format) throws ApiException {
        okhttp3.Call localVarCall = downloadCertificateCall(certificateId, format);
        // format: byte - the wire carries base64, the caller gets the bytes it encodes
        ApiResponse<byte[]> localVarEncoded = localVarApiClient.execute(localVarCall, new TypeToken<byte[]>(){}.getType());
        return new ApiResponse<byte[]>(localVarEncoded.getStatusCode(), localVarEncoded.getHeaders(), com.realtimeregister.Extras.decodeBase64Body(localVarEncoded));
    }

    /**
     * Download, without blocking: what {@link #downloadCertificate} returns, once the api answered.
     * Used to download a certificate
     * @param certificateId The certificate ID (required)
     * @param format The format to download the certificate in (optional)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} downloadCertificate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/downloadCertificate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<byte[]> downloadCertificateAsync(Long certificateId, @Nullable CertificateFormat format) throws ApiException {
        okhttp3.Call localVarCall = downloadCertificateCall(certificateId, format);
        Type localVarReturnType = new TypeToken<byte[]>(){}.getType();
        return localVarApiClient.<byte[], byte[]>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.Extras.decodeBase64Body(localVarResponse));
    }
    /**
     * Build call for generateAuthKey
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/generateAuthKey/">API reference</a>
     */
    private okhttp3.Call generateAuthKeyCall(GenerateAuthKeyCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return generateAuthKeyCallWithSelection(null, command);
    }

    private okhttp3.Call generateAuthKeyCallWithSelection(String rtrFields, GenerateAuthKeyCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/authkey";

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
     * Generate authKey
     * Used to generate an authKey for immediate issuance certificates.
     * @param command  (required)
     * @return AuthKeyResponse
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/generateAuthKey/">API reference</a>
     */
    public AuthKeyResponse generateAuthKey(GenerateAuthKeyCommand command) throws ApiException {
        ApiResponse<AuthKeyResponse> localVarResp = generateAuthKeyWithHttpInfo(command);
        return localVarResp.getData();
    }

    /**
     * Generate authKey
     * Used to generate an authKey for immediate issuance certificates.
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/generateAuthKey/">API reference</a>
     */
    public ApiResponse<AuthKeyResponse> generateAuthKeyWithHttpInfo(GenerateAuthKeyCommand command) throws ApiException {
        okhttp3.Call localVarCall = generateAuthKeyCall(command);
        Type localVarReturnType = new TypeToken<AuthKeyResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Generate authKey, without blocking: what {@link #generateAuthKey} returns, once the api answered.
     * Used to generate an authKey for immediate issuance certificates.
     * @param command  (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} generateAuthKey would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/generateAuthKey/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<AuthKeyResponse> generateAuthKeyAsync(GenerateAuthKeyCommand command) throws ApiException {
        okhttp3.Call localVarCall = generateAuthKeyCall(command);
        Type localVarReturnType = new TypeToken<AuthKeyResponse>(){}.getType();
        return localVarApiClient.<AuthKeyResponse, AuthKeyResponse>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for getCertificate
     * @param certificateId The certificate ID (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/getCertificate/">API reference</a>
     */
    private okhttp3.Call getCertificateCall(Long certificateId) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getCertificateCallWithSelection(null, certificateId);
    }

    private okhttp3.Call getCertificateCallWithSelection(String rtrFields, Long certificateId) {
        if (certificateId == null) {
            throw new IllegalArgumentException("certificateId is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/ssl/certificates/{certificateId}"
            .replace("{" + "certificateId" + "}", localVarApiClient.pathSegment("certificateId", certificateId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { certificateId, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get
     * Used to get information about a certificate
     * @param certificateId The certificate ID (required)
     * @return Certificate
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/getCertificate/">API reference</a>
     */
    public Certificate getCertificate(Long certificateId) throws ApiException {
        ApiResponse<Certificate> localVarResp = getCertificateWithHttpInfo(certificateId);
        return localVarResp.getData();
    }

    /**
     * Get
     * Used to get information about a certificate
     * @param certificateId The certificate ID (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/getCertificate/">API reference</a>
     */
    public ApiResponse<Certificate> getCertificateWithHttpInfo(Long certificateId) throws ApiException {
        okhttp3.Call localVarCall = getCertificateCall(certificateId);
        Type localVarReturnType = new TypeToken<Certificate>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get, without blocking: what {@link #getCertificate} returns, once the api answered.
     * Used to get information about a certificate
     * @param certificateId The certificate ID (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getCertificate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/getCertificate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<Certificate> getCertificateAsync(Long certificateId) throws ApiException {
        okhttp3.Call localVarCall = getCertificateCall(certificateId);
        Type localVarReturnType = new TypeToken<Certificate>(){}.getType();
        return localVarApiClient.<Certificate, Certificate>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getCertificate with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseCertificate} is Certificate with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getCertificate for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/getCertificate/">API reference</a>
     */
    public com.realtimeregister.model.SparseCertificate getCertificateSparse(Long certificateId, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CertificateFields>> fields) throws ApiException {
        return getCertificateSparseWithHttpInfo(certificateId, fields).getData();
    }

    /**
     * {@link #getCertificateSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getCertificate for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseCertificate> getCertificateSparseWithHttpInfo(Long certificateId, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CertificateFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getCertificateSparse requires a fields selection; call getCertificate for the whole model");
        }
        okhttp3.Call localVarCall = getCertificateCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), certificateId);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseCertificate>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for getSslProduct
     * @param product SSL product identifier (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/getSslProduct/">API reference</a>
     */
    private okhttp3.Call getSslProductCall(String product) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return getSslProductCallWithSelection(null, product);
    }

    private okhttp3.Call getSslProductCallWithSelection(String rtrFields, String product) {
        if (product == null) {
            throw new IllegalArgumentException("product is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/ssl/products/{product}"
            .replace("{" + "product" + "}", localVarApiClient.pathSegment("product", product.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { product, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Get SSL Product
     * Used to get information about a SSL product
     * @param product SSL product identifier (required)
     * @return SslProduct
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/getSslProduct/">API reference</a>
     */
    public SslProduct getSslProduct(String product) throws ApiException {
        ApiResponse<SslProduct> localVarResp = getSslProductWithHttpInfo(product);
        return localVarResp.getData();
    }

    /**
     * Get SSL Product
     * Used to get information about a SSL product
     * @param product SSL product identifier (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/getSslProduct/">API reference</a>
     */
    public ApiResponse<SslProduct> getSslProductWithHttpInfo(String product) throws ApiException {
        okhttp3.Call localVarCall = getSslProductCall(product);
        Type localVarReturnType = new TypeToken<SslProduct>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Get SSL Product, without blocking: what {@link #getSslProduct} returns, once the api answered.
     * Used to get information about a SSL product
     * @param product SSL product identifier (required)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} getSslProduct would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/getSslProduct/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<SslProduct> getSslProductAsync(String product) throws ApiException {
        okhttp3.Call localVarCall = getSslProductCall(product);
        Type localVarReturnType = new TypeToken<SslProduct>(){}.getType();
        return localVarApiClient.<SslProduct, SslProduct>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * getSslProduct with a {@code fields} selection, which answers with a different
     * shape: {@link com.realtimeregister.model.SparseSslProduct} is SslProduct with
     * every property optional, as the api sends only what was selected.
     *
     * @param fields the selection, at least one - call getSslProduct for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/getSslProduct/">API reference</a>
     */
    public com.realtimeregister.model.SparseSslProduct getSslProductSparse(String product, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SslProductFields>> fields) throws ApiException {
        return getSslProductSparseWithHttpInfo(product, fields).getData();
    }

    /**
     * {@link #getSslProductSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call getSslProduct for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseSslProduct> getSslProductSparseWithHttpInfo(String product, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SslProductFields>> fields) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("getSslProductSparse requires a fields selection; call getSslProduct for the whole model");
        }
        okhttp3.Call localVarCall = getSslProductCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), product);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseSslProduct>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * getSslProduct, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain getSslProduct never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param product SSL product identifier (required)
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public SslProduct getSslProductCached(String product) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "getSslProduct", product);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<SslProduct>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                SslProduct cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        SslProduct result = getSslProduct(product);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for importCertificate
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/importCertificate/">API reference</a>
     */
    private okhttp3.Call importCertificateCall(ImportCertificateCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return importCertificateCallWithSelection(null, command);
    }

    private okhttp3.Call importCertificateCallWithSelection(String rtrFields, ImportCertificateCommand command) {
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
        String localVarPath = "/ssl/import";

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
     * Import SSL certificate
     * Existing SSL certificates can be imported when migrating to Realtime Register. This can help maintain a complete overview of your certificates.
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/importCertificate/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> importCertificate(ImportCertificateCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(importCertificateWithHttpInfo(command));
    }

    /**
     * Import SSL certificate
     * Existing SSL certificates can be imported when migrating to Realtime Register. This can help maintain a complete overview of your certificates.
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/importCertificate/">API reference</a>
     */
    public ApiResponse<Void> importCertificateWithHttpInfo(ImportCertificateCommand command) throws ApiException {
        okhttp3.Call localVarCall = importCertificateCall(command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Import SSL certificate, without blocking: what {@link #importCertificate} returns, once the api answered.
     * Existing SSL certificates can be imported when migrating to Realtime Register. This can help maintain a complete overview of your certificates.
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} importCertificate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/importCertificate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> importCertificateAsync(ImportCertificateCommand command) throws ApiException {
        okhttp3.Call localVarCall = importCertificateCall(command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for listCertificates
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listCertificates/">API reference</a>
     */
    private okhttp3.Call listCertificatesCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CertificateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.CertificateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listCertificatesCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listCertificatesCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CertificateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.CertificateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/ssl/certificates";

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
     * List certificates
     * Used to list and search certificates. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>domainName</td><td>String</td><td>✓</td></tr><tr><td>validationType</td><td>Enum</td><td>✓</td></tr><tr><td>certificateType</td><td>Enum</td><td>✓</td></tr><tr><td>product</td><td>String</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>department</td><td>String</td><td>✓</td></tr><tr><td>providerId</td><td>String</td><td>✓</td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>startDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>expiryDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>subscriptionEndDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>contact</td><td>String</td><td>✓</td></tr><tr><td>coc</td><td>String</td><td>✓</td></tr><tr><td>status</td><td>Enum</td><td>✓</td></tr><tr><td>publicKeyAlgorithm</td><td>Enum</td><td>✓</td></tr><tr><td>publicKeySize</td><td>Integer</td><td>✓</td></tr><tr><td>fingerprint</td><td>String</td><td>✓</td></tr><tr><td>process</td><td>Integer</td><td>✓</td></tr><tr><td>addressLine</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>san</td><td>List &lt;String&gt;</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.CertificateFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return CertificatesList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listCertificates/">API reference</a>
     */
    private CertificatesList listCertificates(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CertificateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.CertificateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<CertificatesList> localVarResp = listCertificatesWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List certificates
     * Used to list and search certificates. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>domainName</td><td>String</td><td>✓</td></tr><tr><td>validationType</td><td>Enum</td><td>✓</td></tr><tr><td>certificateType</td><td>Enum</td><td>✓</td></tr><tr><td>product</td><td>String</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>department</td><td>String</td><td>✓</td></tr><tr><td>providerId</td><td>String</td><td>✓</td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>startDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>expiryDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>subscriptionEndDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>contact</td><td>String</td><td>✓</td></tr><tr><td>coc</td><td>String</td><td>✓</td></tr><tr><td>status</td><td>Enum</td><td>✓</td></tr><tr><td>publicKeyAlgorithm</td><td>Enum</td><td>✓</td></tr><tr><td>publicKeySize</td><td>Integer</td><td>✓</td></tr><tr><td>fingerprint</td><td>String</td><td>✓</td></tr><tr><td>process</td><td>Integer</td><td>✓</td></tr><tr><td>addressLine</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>san</td><td>List &lt;String&gt;</td><td></td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.CertificateFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listCertificates/">API reference</a>
     */
    private ApiResponse<CertificatesList> listCertificatesWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CertificateFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.CertificateFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listCertificatesCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<CertificatesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listCertificatesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listCertificates for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseCertificatesList> listCertificatesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CertificateFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.CertificateFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.CertificateFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listCertificatesSparse requires a fields selection; call listCertificates for the whole model");
        }
        okhttp3.Call localVarCall = listCertificatesCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseCertificatesList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List certificates, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseCertificatesList} is CertificatesList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseCertificatesList page = client.ssl().listCertificatesSparse(List.of(CertificateFields.fromText("...")),
     *         CertificateFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listCertificates for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listCertificates/">API reference</a>
     */
    public com.realtimeregister.model.SparseCertificatesList listCertificatesSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CertificateFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.CertificateFilter> params) throws ApiException {
        return listCertificatesSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listCertificatesSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listCertificates for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseCertificatesList> listCertificatesSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CertificateFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.CertificateFilter> params) throws ApiException {
        return listCertificatesSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List certificates: one page.
     * Used to list and search certificates. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>id</td><td>Integer</td><td>✓</td></tr><tr><td>domainName</td><td>String</td><td>✓</td></tr><tr><td>validationType</td><td>Enum</td><td>✓</td></tr><tr><td>certificateType</td><td>Enum</td><td>✓</td></tr><tr><td>product</td><td>String</td><td>✓</td></tr><tr><td>organization</td><td>String</td><td>✓</td></tr><tr><td>department</td><td>String</td><td>✓</td></tr><tr><td>providerId</td><td>String</td><td>✓</td></tr><tr><td>postalCode</td><td>String</td><td>✓</td></tr><tr><td>city</td><td>String</td><td>✓</td></tr><tr><td>state</td><td>String</td><td>✓</td></tr><tr><td>country</td><td>String</td><td>✓</td></tr><tr><td>startDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>expiryDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>subscriptionEndDate</td><td>Timestamp</td><td>✓</td></tr><tr><td>contact</td><td>String</td><td>✓</td></tr><tr><td>coc</td><td>String</td><td>✓</td></tr><tr><td>status</td><td>Enum</td><td>✓</td></tr><tr><td>publicKeyAlgorithm</td><td>Enum</td><td>✓</td></tr><tr><td>publicKeySize</td><td>Integer</td><td>✓</td></tr><tr><td>fingerprint</td><td>String</td><td>✓</td></tr><tr><td>process</td><td>Integer</td><td>✓</td></tr><tr><td>addressLine</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>san</td><td>List &lt;String&gt;</td><td></td></tr></table>
     *
     * <pre>{@code
     * CertificatesList page = client.ssl().listCertificates(CertificateFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.CertificateFilter} and
     * {@code CertificateFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listCertificatesPages}; every record, page by page, {@code listCertificatesAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listCertificates/">API reference</a>
     */
    public CertificatesList listCertificates(com.realtimeregister.ListingParams<com.realtimeregister.model.CertificateFilter> params) throws ApiException {
        return listCertificates(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listCertificates}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<CertificatesList> listCertificatesWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.CertificateFilter> params) throws ApiException {
        return listCertificatesWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listCertificates} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listCertificates would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<CertificatesList> listCertificatesAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.CertificateFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listCertificatesCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<CertificatesList>(){}.getType();
        return localVarApiClient.<CertificatesList, CertificatesList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listCertificates matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countCertificates() throws ApiException {
        return countCertificates(null, null);
    }

    /**
     * How many records listCertificates matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countCertificates(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CertificateFilter>> filter) throws ApiException {
        return countCertificates(filter, null);
    }

    /**
     * How many records listCertificates matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countCertificates(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.CertificateFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listCertificates(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listCertificates: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listCertificates, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listCertificates would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportCertificates}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<CertificatesList> listCertificatesPages(com.realtimeregister.ListingParams<com.realtimeregister.model.CertificateFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<CertificatesList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private CertificatesList pending;

            private void advance() {
                if (finished || pending != null) return;
                CertificatesList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listCertificates(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public CertificatesList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                CertificatesList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listCertificates, page by page as the loop asks for them: the records
     * of {@link #listCertificatesPages}, one after the other.
     *
     * <pre>{@code
     * for (Certificate each : client.ssl().listCertificatesAll(CertificateFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.Certificate> listCertificatesAll(com.realtimeregister.ListingParams<com.realtimeregister.model.CertificateFilter> params) {
        final Iterable<CertificatesList> pages = listCertificatesPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.Certificate>() {
            private final java.util.Iterator<CertificatesList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.Certificate> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.Certificate next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listCertificates to {@code sink} as it arrives, unparsed: one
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
    public long exportCertificatesTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CertificateFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.CertificateFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportCertificatesCall(fields, params);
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
                throw new ApiException("the export of listCertificates could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportCertificatesCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CertificateFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.CertificateFilter> params) {
        String localVarPath = "/ssl/certificates";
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
     * Every record listCertificates matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listCertificates would throw.
     *
     * <pre>{@code
     * try (Stream<SparseCertificate> records = client.ssl().exportCertificates(
     *         List.of(CertificateFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseCertificate> exportCertificates(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CertificateFields>> fields) {
        return exportCertificates(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportCertificates}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseCertificate> exportCertificates(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.CertificateFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.CertificateFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportCertificates requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportCertificatesCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseCertificate> records = new java.util.Iterator<com.realtimeregister.model.SparseCertificate>() {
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
                return new ApiException("the export of listCertificates could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseCertificate next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseCertificate.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseCertificate: " + notItsShape.getMessage(), notItsShape);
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
     * Build call for listDcvEmailAddresses
     * @param domainName The domain name (required)
     * @param product The product to get the email addresses for, this determines the certificate authority that is asked (optional)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listDcvEmailAddresses/">API reference</a>
     */
    private okhttp3.Call listDcvEmailAddressesCall(String domainName, @Nullable String product) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listDcvEmailAddressesCallWithSelection(null, domainName, product);
    }

    private okhttp3.Call listDcvEmailAddressesCallWithSelection(String rtrFields, String domainName, @Nullable String product) {
        if (domainName == null) {
            throw new IllegalArgumentException("domainName is required");
        }
        Object localVarPostBody = null;
        String localVarPath = "/ssl/dcvemailaddresslist/{domainName}"
            .replace("{" + "domainName" + "}", localVarApiClient.pathSegment("domainName", domainName.toString()));

        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        if (rtrFields != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("fields", rtrFields));
        }
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();

        if (product != null) {
            localVarQueryParams.addAll(localVarApiClient.parameterToPair("product", product));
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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { domainName, product, });
        return localVarApiClient.buildCall(localVarPath, "GET", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * List DCV email addresses
     * Used to get a list of the email addresses that can be used for email based domain control validation
     * @param domainName The domain name (required)
     * @param product The product to get the email addresses for, this determines the certificate authority that is asked (optional)
     * @return List&lt;String&gt;
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listDcvEmailAddresses/">API reference</a>
     */
    public List<String> listDcvEmailAddresses(String domainName, @Nullable String product) throws ApiException {
        ApiResponse<List<String>> localVarResp = listDcvEmailAddressesWithHttpInfo(domainName, product);
        return localVarResp.getData();
    }

    /**
     * List DCV email addresses
     * Used to get a list of the email addresses that can be used for email based domain control validation
     * @param domainName The domain name (required)
     * @param product The product to get the email addresses for, this determines the certificate authority that is asked (optional)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listDcvEmailAddresses/">API reference</a>
     */
    public ApiResponse<List<String>> listDcvEmailAddressesWithHttpInfo(String domainName, @Nullable String product) throws ApiException {
        okhttp3.Call localVarCall = listDcvEmailAddressesCall(domainName, product);
        Type localVarReturnType = new TypeToken<List<String>>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List DCV email addresses, without blocking: what {@link #listDcvEmailAddresses} returns, once the api answered.
     * Used to get a list of the email addresses that can be used for email based domain control validation
     * @param domainName The domain name (required)
     * @param product The product to get the email addresses for, this determines the certificate authority that is asked (optional)
     * @return a future that completes with the answer,
     *     or exceptionally with the {@link ApiException} listDcvEmailAddresses would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listDcvEmailAddresses/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<List<String>> listDcvEmailAddressesAsync(String domainName, @Nullable String product) throws ApiException {
        okhttp3.Call localVarCall = listDcvEmailAddressesCall(domainName, product);
        Type localVarReturnType = new TypeToken<List<String>>(){}.getType();
        return localVarApiClient.<List<String>, List<String>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for listSslProducts
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listSslProducts/">API reference</a>
     */
    private okhttp3.Call listSslProductsCall(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SslProductFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SslProductFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return listSslProductsCallWithSelection(null, filter, order, offset, limit, q, total, export);
    }

    private okhttp3.Call listSslProductsCallWithSelection(String rtrFields, @Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SslProductFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SslProductFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) {
        Object localVarPostBody = null;
        String localVarPath = "/ssl/products";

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
     * List SSL Products
     * Used to list ssl products. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>product</td><td>String</td><td>✓</td></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>validationType</td><td>Enum</td><td>✓</td></tr><tr><td>certificateType</td><td>Enum</td><td>✓</td></tr><tr><td>features</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>periods</td><td>List &lt;Integer&gt;</td><td></td></tr><tr><td>renewFrom</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>warranty</td><td>Integer</td><td>✓</td></tr><tr><td>issueTime</td><td>String</td><td>✓</td></tr><tr><td>includedDomains</td><td>Integer</td><td>✓</td></tr><tr><td>maxDomains</td><td>Integer</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.SslProductFilter}; they fit this listing alone.
     * @param filter The filter conditions, built from field handles (see {@link com.realtimeregister.Filter}): each is sent as one query parameter, in the order given, and the same field may repeat. (optional)
     * @param order The field to use for ordering, default differs per listing. When prefixed with a minus sign ("-") ordering will be descending. To order by multiple fields, pass them as a comma separated list ("order=-createdDate,domainName"); they are applied in the order they appear. For backwards compatibility the parameter may also be repeated ("order=-createdDate&amp;order=domainName"). (optional)
     * @param offset The offset to start at (optional, default to 0)
     * @param limit The number of entities to request, defaults to 10. A count only query can be done with a limit of 0. (optional, default to 10)
     * @param q Generic search over all fields (optional)
     * @param total The default is to return a total count of all matched entities in the result, if this is not necessary it can be omitted with this flag. This will result in a speed improvement (optional, default to true)
     * @param export When true all records will be returned. Cannot be used in combination with <code>limit</code> and/or <code>offset</code> parameters. For exports the default field selection consists only of identifying fields, to add other fields use the <code>fields</code> parameter (optional, default to false)
     * @return SslProductsList
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listSslProducts/">API reference</a>
     */
    private SslProductsList listSslProducts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SslProductFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SslProductFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        ApiResponse<SslProductsList> localVarResp = listSslProductsWithHttpInfo(filter, order, offset, limit, q, total, export);
        return localVarResp.getData();
    }

    /**
     * List SSL Products
     * Used to list ssl products. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>product</td><td>String</td><td>✓</td></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>validationType</td><td>Enum</td><td>✓</td></tr><tr><td>certificateType</td><td>Enum</td><td>✓</td></tr><tr><td>features</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>periods</td><td>List &lt;Integer&gt;</td><td></td></tr><tr><td>renewFrom</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>warranty</td><td>Integer</td><td>✓</td></tr><tr><td>issueTime</td><td>String</td><td>✓</td></tr><tr><td>includedDomains</td><td>Integer</td><td>✓</td></tr><tr><td>maxDomains</td><td>Integer</td><td>✓</td></tr></table>
     * <p>Filter with the typed field handles of {@link com.realtimeregister.model.SslProductFilter}; they fit this listing alone.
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
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listSslProducts/">API reference</a>
     */
    private ApiResponse<SslProductsList> listSslProductsWithHttpInfo(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SslProductFilter>> filter, @Nullable List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SslProductFilter>> order, @Nullable Integer offset, @Nullable Integer limit, @Nullable String q, @Nullable Boolean total, @Nullable Boolean export) throws ApiException {
        okhttp3.Call localVarCall = listSslProductsCall(filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<SslProductsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * {@link #listSslProductsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listSslProducts for the whole model
     * @return the answer, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    private ApiResponse<com.realtimeregister.model.SparseSslProductsList> listSslProductsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SslProductFields>> fields, List<com.realtimeregister.Filter<com.realtimeregister.model.SslProductFilter>> filter, List<com.realtimeregister.Filter.Order<com.realtimeregister.model.SslProductFilter>> order, Integer offset, Integer limit, String q, Boolean total, Boolean export) throws ApiException {
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("listSslProductsSparse requires a fields selection; call listSslProducts for the whole model");
        }
        okhttp3.Call localVarCall = listSslProductsCallWithSelection(com.realtimeregister.Filter.fieldsText(fields), filter, order, offset, limit, q, total, export);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.SparseSslProductsList>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * List SSL Products, with a {@code fields} selection, which answers with a different shape:
     * {@link com.realtimeregister.model.SparseSslProductsList} is SslProductsList with every property
     * optional, as the api sends only what was selected.
     *
     * <pre>{@code
     * SparseSslProductsList page = client.ssl().listSslProductsSparse(List.of(SslProductFields.fromText("...")),
     *         SslProductFilter.params().limit(10).build());
     * }</pre>
     *
     * @param fields the selection, at least one - call listSslProducts for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listSslProducts/">API reference</a>
     */
    public com.realtimeregister.model.SparseSslProductsList listSslProductsSparse(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SslProductFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.SslProductFilter> params) throws ApiException {
        return listSslProductsSparseWithHttpInfo(fields, params).getData();
    }

    /**
     * {@code listSslProductsSparse}, with the status and the headers of the answer.
     *
     * @param fields the selection, at least one - call listSslProducts for the whole model
     * @param params the listing's filter, order, page and query
     * @return the page, holding what was selected
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.SparseSslProductsList> listSslProductsSparseWithHttpInfo(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SslProductFields>> fields, com.realtimeregister.ListingParams<com.realtimeregister.model.SslProductFilter> params) throws ApiException {
        return listSslProductsSparseWithHttpInfo(fields, params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * List SSL Products: one page.
     * Used to list ssl products. <p>The request parameters are expected in the generic listing request format, available filter and order fields are listed below. <table><tr><th>Name</th><th>Type</th><th>Sortable</th></tr><tr><td>product</td><td>String</td><td>✓</td></tr><tr><td>brand</td><td>String</td><td>✓</td></tr><tr><td>name</td><td>String</td><td>✓</td></tr><tr><td>validationType</td><td>Enum</td><td>✓</td></tr><tr><td>certificateType</td><td>Enum</td><td>✓</td></tr><tr><td>features</td><td>List &lt;Enum&gt;</td><td></td></tr><tr><td>periods</td><td>List &lt;Integer&gt;</td><td></td></tr><tr><td>renewFrom</td><td>List &lt;String&gt;</td><td></td></tr><tr><td>warranty</td><td>Integer</td><td>✓</td></tr><tr><td>issueTime</td><td>String</td><td>✓</td></tr><tr><td>includedDomains</td><td>Integer</td><td>✓</td></tr><tr><td>maxDomains</td><td>Integer</td><td>✓</td></tr></table>
     *
     * <pre>{@code
     * SslProductsList page = client.ssl().listSslProducts(SslProductFilter.params().limit(10).build());
     * }</pre>
     *
     * <p>The conditions and the order come from {@link com.realtimeregister.model.SslProductFilter} and
     * {@code SslProductFilter.params()}, and fit this listing alone. Every page after this one is
     * {@link #listSslProductsPages}; every record, page by page, {@code listSslProductsAll}.
     *
     * @param params the listing's filter, order, page and query; {@code ListingParams.none()} for the api's defaults
     * @return the page
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/listSslProducts/">API reference</a>
     */
    public SslProductsList listSslProducts(com.realtimeregister.ListingParams<com.realtimeregister.model.SslProductFilter> params) throws ApiException {
        return listSslProducts(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listSslProducts}, with the status and the headers of the answer.
     *
     * @param params the listing's filter, order, page and query
     * @return the page, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<SslProductsList> listSslProductsWithHttpInfo(com.realtimeregister.ListingParams<com.realtimeregister.model.SslProductFilter> params) throws ApiException {
        return listSslProductsWithHttpInfo(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
    }

    /**
     * {@code listSslProducts} without blocking.
     *
     * @param params the listing's filter, order, page and query
     * @return a future that completes with the page, or exceptionally with the
     *     {@link ApiException} listSslProducts would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public java.util.concurrent.CompletableFuture<SslProductsList> listSslProductsAsync(com.realtimeregister.ListingParams<com.realtimeregister.model.SslProductFilter> params) throws ApiException {
        okhttp3.Call localVarCall = listSslProductsCall(params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        Type localVarReturnType = new TypeToken<SslProductsList>(){}.getType();
        return localVarApiClient.<SslProductsList, SslProductsList>executeFuture(localVarCall, localVarReturnType, ApiResponse::getData);
    }

    /**
     * How many records listSslProducts matches, without reading any. It asks with
     * {@code limit=0}, which the api answers with the count alone.
     *
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countSslProducts() throws ApiException {
        return countSslProducts(null, null);
    }

    /**
     * How many records listSslProducts matches, without reading any: {@code filter} selects
     * them as it does on the listing.
     *
     * @param filter the conditions, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countSslProducts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SslProductFilter>> filter) throws ApiException {
        return countSslProducts(filter, null);
    }

    /**
     * How many records listSslProducts matches, without reading any: {@code filter} and
     * {@code q} select them as they do on the listing.
     *
     * @param filter the conditions, or null for none
     * @param q the free-text query, or null for none
     * @return the number of records
     * @throws ApiException when the api answers with an error or without a count, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public long countSslProducts(@Nullable List<com.realtimeregister.Filter<com.realtimeregister.model.SslProductFilter>> filter, @Nullable String q) throws ApiException {
        Long total = listSslProducts(filter, null, null, 0, q, null, null).getPagination().getTotal();
        if (total == null) {
            throw new ApiException("listSslProducts: the api's answer to a count holds no total");
        }
        return total;
    }

    /**
     * Every page of listSslProducts, one request per page as the loop asks for it. The walk
     * starts at the {@code offset} of {@code params} and moves on by the records each page
     * held; only the first request asks for the count. A failure surfaces from the loop as
     * the {@link ApiException} listSslProducts would throw.
     *
     * <p>The pages are not a snapshot: a record created or deleted during the walk can
     * shift the pages after it. For every record at one moment, use
     * {@code exportSslProducts}.
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the pages, fetched as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<SslProductsList> listSslProductsPages(com.realtimeregister.ListingParams<com.realtimeregister.model.SslProductFilter> params) {
        // refused here, not at the first page the loop asks for
        final int startOffset = params.getOffset() == null ? 0 : params.getOffset();
        return () -> new java.util.Iterator<SslProductsList>() {
            private int position = startOffset;
            private Long knownTotal;
            private boolean first = true;
            private boolean finished;
            private SslProductsList pending;

            private void advance() {
                if (finished || pending != null) return;
                SslProductsList listing;
                try {
                    // the first request counts unless the caller said not to - the api's
                    // default - and every later one goes out with total=false
                    listing = listSslProducts(params.getFilter(), params.getOrder(), position, params.getLimit(), params.getQ(), first ? params.getTotal() : Boolean.FALSE, null);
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
            public SslProductsList next() {
                advance();
                if (pending == null) throw new java.util.NoSuchElementException();
                SslProductsList page = pending;
                pending = null;
                return page;
            }
        };
    }

    /**
     * Every record of listSslProducts, page by page as the loop asks for them: the records
     * of {@link #listSslProductsPages}, one after the other.
     *
     * <pre>{@code
     * for (SslProduct each : client.ssl().listSslProductsAll(SslProductFilter.params().limit(100).build())) {
     *     System.out.println(each);
     * }
     * }</pre>
     *
     * @param params the listing's filter, order, page size and query, and where to start
     * @return the records, fetched a page at a time as they are iterated
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public Iterable<com.realtimeregister.model.SslProduct> listSslProductsAll(com.realtimeregister.ListingParams<com.realtimeregister.model.SslProductFilter> params) {
        final Iterable<SslProductsList> pages = listSslProductsPages(params);
        return () -> new java.util.Iterator<com.realtimeregister.model.SslProduct>() {
            private final java.util.Iterator<SslProductsList> page = pages.iterator();
            private java.util.Iterator<? extends com.realtimeregister.model.SslProduct> records = java.util.Collections.emptyIterator();

            @Override
            public boolean hasNext() {
                while (!records.hasNext() && page.hasNext()) {
                    records = page.next().getEntities().iterator();
                }
                return records.hasNext();
            }

            @Override
            public com.realtimeregister.model.SslProduct next() {
                if (!hasNext()) throw new java.util.NoSuchElementException();
                return records.next();
            }
        };
    }

    /**
     * Writes the export of listSslProducts to {@code sink} as it arrives, unparsed: one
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
    public long exportSslProductsTo(java.io.OutputStream sink, java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SslProductFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.SslProductFilter> params) throws ApiException {
        okhttp3.Call streamCall = exportSslProductsCall(fields, params);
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
                throw new ApiException("the export of listSslProducts could not be read: the body ended before the `]` closing its entities: the export was cut off",
                        null, streamResponse.code(), streamResponse.headers().toMultimap());
            }
            return written;
        } catch (java.io.IOException error) {
            throw new ApiException.TransportException(error);
        }
    }

    /** The {@code export=true} request of the export variants. */
    private okhttp3.Call exportSslProductsCall(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SslProductFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.SslProductFilter> params) {
        String localVarPath = "/ssl/products";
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
     * Every record listSslProducts matches, in one request: the export, its records parsed
     * off the answer one at a time as the stream is read, so it is never held whole. A
     * record holds its identifying field and what {@code fields} selects.
     *
     * <p>The stream holds a connection: close it, or read it to the end. A failure surfaces
     * from the stream as the {@link ApiException} listSslProducts would throw.
     *
     * <pre>{@code
     * try (Stream<SparseSslProduct> records = client.ssl().exportSslProducts(
     *         List.of(SslProductFields.fromText("...")))) {
     *     records.forEach(System.out::println);
     * }
     * }</pre>
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseSslProduct> exportSslProducts(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SslProductFields>> fields) {
        return exportSslProducts(fields, com.realtimeregister.ExportParams.none());
    }

    /**
     * {@code exportSslProducts}, of the records {@code params} selects.
     *
     * @param fields the selection, at least one: the api sends only the identifying field without it
     * @param params the filter, order and query
     * @return the records, read as the stream is
     * @throws IllegalArgumentException when {@code fields} is empty, or the request cannot otherwise be sent as given, before anything is sent
     */
    public java.util.stream.Stream<com.realtimeregister.model.SparseSslProduct> exportSslProducts(java.util.List<com.realtimeregister.Filter.Selected<com.realtimeregister.model.SslProductFields>> fields, com.realtimeregister.ExportParams<com.realtimeregister.model.SslProductFilter> params) {
        // an export answers with the identifying field alone unless the call names the fields it wants, so a record is a selection either way - naming them is how the caller knows which ones are there
        if (fields == null || fields.isEmpty()) {
            throw new IllegalArgumentException("exportSslProducts requires a `fields` selection");
        }
        final okhttp3.Call streamCall = exportSslProductsCall(fields, params);
        // the request goes out when the stream is first read, and closing the stream releases it
        final okhttp3.Response[] opened = new okhttp3.Response[1];
        java.util.Iterator<com.realtimeregister.model.SparseSslProduct> records = new java.util.Iterator<com.realtimeregister.model.SparseSslProduct>() {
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
                return new ApiException("the export of listSslProducts could not be read: " + why, cause,
                        opened[0].code(), opened[0].headers().toMultimap());
            }

            @Override
            public boolean hasNext() {
                pull();
                return !elements.isEmpty();
            }

            @Override
            public com.realtimeregister.model.SparseSslProduct next() {
                pull();
                if (elements.isEmpty()) throw new java.util.NoSuchElementException();
                try {
                    return com.realtimeregister.JSON.getGson().fromJson((com.google.gson.JsonElement) elements.poll(), com.realtimeregister.model.SparseSslProduct.class);
                } catch (RuntimeException notItsShape) {
                    throw unreadable("a row is not a SparseSslProduct: " + notItsShape.getMessage(), notItsShape);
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
     * listSslProducts, answered from the client's cache for up to 86400 seconds, as the api
     * declares for this reference data. The plain listSslProducts never touches the cache.
     * The cache holds the answer as json, so changing a returned model changes nothing
     * cached; {@link RealtimeRegisterClient.Builder#cache} chooses where it is kept.
     *
     * @param params the listing's filter, order, page and query
     * @return the answer
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public SslProductsList listSslProductsCached(com.realtimeregister.ListingParams<com.realtimeregister.model.SslProductFilter> params) throws ApiException {
        String key = com.realtimeregister.Extras.cacheKey(localVarApiClient.getBasePath(), localVarApiClient.getCustomer(), "listSslProducts", params.getFilter(), params.getOrder(), params.getOffset(), params.getLimit(), params.getQ(), params.getTotal(), null);
        com.realtimeregister.CacheProvider provider = localVarApiClient.getCache();
        java.lang.reflect.Type cacheType = new com.google.gson.reflect.TypeToken<SslProductsList>() { }.getType();
        String hit = provider.get(key);
        if (hit != null) {
            try {
                SslProductsList cached = com.realtimeregister.JSON.getGson().fromJson(hit, cacheType);
                if (cached != null) {
                    return cached;
                }
            } catch (RuntimeException unreadable) {
                // an entry this client cannot read - another version's, or a store's damage -
                // is a miss: the api is asked and the entry written again
            }
        }
        SslProductsList result = listSslProducts(params);
        provider.put(key, com.realtimeregister.JSON.getGson().toJson(result, cacheType), java.time.Duration.ofSeconds(86400));
        return result;
    }
    /**
     * Build call for reissueCertificate
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/reissueCertificate/">API reference</a>
     */
    private okhttp3.Call reissueCertificateCall(Long certificateId, ReissueCertificateCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return reissueCertificateCallWithSelection(null, certificateId, command);
    }

    private okhttp3.Call reissueCertificateCallWithSelection(String rtrFields, Long certificateId, ReissueCertificateCommand command) {
        if (certificateId == null) {
            throw new IllegalArgumentException("certificateId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/certificates/{certificateId}/reissue"
            .replace("{" + "certificateId" + "}", localVarApiClient.pathSegment("certificateId", certificateId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { certificateId, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Reissue
     * Used to reissue a certificate
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the CertificateResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/reissueCertificate/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<CertificateResponse> reissueCertificate(Long certificateId, ReissueCertificateCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(reissueCertificateWithHttpInfo(certificateId, command));
    }

    /**
     * Reissue
     * Used to reissue a certificate
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/reissueCertificate/">API reference</a>
     */
    public ApiResponse<CertificateResponse> reissueCertificateWithHttpInfo(Long certificateId, ReissueCertificateCommand command) throws ApiException {
        okhttp3.Call localVarCall = reissueCertificateCall(certificateId, command);
        Type localVarReturnType = new TypeToken<CertificateResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Reissue, without blocking: what {@link #reissueCertificate} returns, once the api answered.
     * Used to reissue a certificate
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} reissueCertificate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/reissueCertificate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<CertificateResponse>> reissueCertificateAsync(Long certificateId, ReissueCertificateCommand command) throws ApiException {
        okhttp3.Call localVarCall = reissueCertificateCall(certificateId, command);
        Type localVarReturnType = new TypeToken<CertificateResponse>(){}.getType();
        return localVarApiClient.<CertificateResponse, com.realtimeregister.ProcessResponse<CertificateResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What reissueCertificate would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/reissueCertificate/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse reissueCertificateAsQuote(Long certificateId, ReissueCertificateCommand command) throws ApiException {
        return reissueCertificateAsQuoteWithHttpInfo(certificateId, command).getData();
    }

    /**
     * {@link #reissueCertificateAsQuote}, with the status and the headers of the answer.
     *
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> reissueCertificateAsQuoteWithHttpInfo(Long certificateId, ReissueCertificateCommand command) throws ApiException {
        if (certificateId == null) {
            throw new IllegalArgumentException("certificateId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/certificates/{certificateId}/reissue"
            .replace("{" + "certificateId" + "}", localVarApiClient.pathSegment("certificateId", certificateId.toString()));
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { certificateId, });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for renewCertificate
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/renewCertificate/">API reference</a>
     */
    private okhttp3.Call renewCertificateCall(Long certificateId, RenewCertificateCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return renewCertificateCallWithSelection(null, certificateId, command);
    }

    private okhttp3.Call renewCertificateCallWithSelection(String rtrFields, Long certificateId, RenewCertificateCommand command) {
        if (certificateId == null) {
            throw new IllegalArgumentException("certificateId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/certificates/{certificateId}/renew"
            .replace("{" + "certificateId" + "}", localVarApiClient.pathSegment("certificateId", certificateId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { certificateId, });
        return localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Renew
     * Used to renew a certificate that is about to expire
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the CertificateResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/renewCertificate/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<CertificateResponse> renewCertificate(Long certificateId, RenewCertificateCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(renewCertificateWithHttpInfo(certificateId, command));
    }

    /**
     * Renew
     * Used to renew a certificate that is about to expire
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/renewCertificate/">API reference</a>
     */
    public ApiResponse<CertificateResponse> renewCertificateWithHttpInfo(Long certificateId, RenewCertificateCommand command) throws ApiException {
        okhttp3.Call localVarCall = renewCertificateCall(certificateId, command);
        Type localVarReturnType = new TypeToken<CertificateResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Renew, without blocking: what {@link #renewCertificate} returns, once the api answered.
     * Used to renew a certificate that is about to expire
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} renewCertificate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/renewCertificate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<CertificateResponse>> renewCertificateAsync(Long certificateId, RenewCertificateCommand command) throws ApiException {
        okhttp3.Call localVarCall = renewCertificateCall(certificateId, command);
        Type localVarReturnType = new TypeToken<CertificateResponse>(){}.getType();
        return localVarApiClient.<CertificateResponse, com.realtimeregister.ProcessResponse<CertificateResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What renewCertificate would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/renewCertificate/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse renewCertificateAsQuote(Long certificateId, RenewCertificateCommand command) throws ApiException {
        return renewCertificateAsQuoteWithHttpInfo(certificateId, command).getData();
    }

    /**
     * {@link #renewCertificateAsQuote}, with the status and the headers of the answer.
     *
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> renewCertificateAsQuoteWithHttpInfo(Long certificateId, RenewCertificateCommand command) throws ApiException {
        if (certificateId == null) {
            throw new IllegalArgumentException("certificateId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/certificates/{certificateId}/renew"
            .replace("{" + "certificateId" + "}", localVarApiClient.pathSegment("certificateId", certificateId.toString()));
        List<Pair> localVarQueryParams = new ArrayList<Pair>();
        // the api's native quote form: the identical request, priced not executed
        localVarQueryParams.addAll(localVarApiClient.parameterToPair("quote", "true"));
        Map<String, String> localVarHeaderParams = new HashMap<String, String>();
        localVarHeaderParams.put("Accept", "application/json");
        localVarHeaderParams.put("Content-Type", "application/json");
        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { certificateId, });
        okhttp3.Call localVarCall = localVarApiClient.buildCall(localVarPath, "POST", localVarQueryParams, localVarPostBody, localVarHeaderParams);
        Type localVarReturnType = new TypeToken<com.realtimeregister.model.QuoteResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }
    /**
     * Build call for requestCertificate
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/requestCertificate/">API reference</a>
     */
    private okhttp3.Call requestCertificateCall(RequestCertificateCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return requestCertificateCallWithSelection(null, command);
    }

    private okhttp3.Call requestCertificateCallWithSelection(String rtrFields, RequestCertificateCommand command) {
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
        String localVarPath = "/ssl/certificates";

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
     * Request
     * Used to request a certificate
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the CertificateResponse,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/requestCertificate/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<CertificateResponse> requestCertificate(RequestCertificateCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(requestCertificateWithHttpInfo(command));
    }

    /**
     * Request
     * Used to request a certificate
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/requestCertificate/">API reference</a>
     */
    public ApiResponse<CertificateResponse> requestCertificateWithHttpInfo(RequestCertificateCommand command) throws ApiException {
        okhttp3.Call localVarCall = requestCertificateCall(command);
        Type localVarReturnType = new TypeToken<CertificateResponse>(){}.getType();
        return localVarApiClient.execute(localVarCall, localVarReturnType);
    }

    /**
     * Request, without blocking: what {@link #requestCertificate} returns, once the api answered.
     * Used to request a certificate
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} requestCertificate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/requestCertificate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<CertificateResponse>> requestCertificateAsync(RequestCertificateCommand command) throws ApiException {
        okhttp3.Call localVarCall = requestCertificateCall(command);
        Type localVarReturnType = new TypeToken<CertificateResponse>(){}.getType();
        return localVarApiClient.<CertificateResponse, com.realtimeregister.ProcessResponse<CertificateResponse>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }

    /**
     * What requestCertificate would cost, without running it: the same request, which the api
     * answers with a {@link com.realtimeregister.model.QuoteResponse} and does not execute. Its quote's
     * lines are what {@link RealtimeRegisterClient#commandBillables} turns into the
     * {@code billables} that consent to the charge.
     *
     * @param command  (required)
     * @return the price
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/requestCertificate/">API reference</a>
     */
    public com.realtimeregister.model.QuoteResponse requestCertificateAsQuote(RequestCertificateCommand command) throws ApiException {
        return requestCertificateAsQuoteWithHttpInfo(command).getData();
    }

    /**
     * {@link #requestCertificateAsQuote}, with the status and the headers of the answer.
     *
     * @param command  (required)
     * @return the price, with its status and headers
     * @throws ApiException when the api answers with an error, or does not answer
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     */
    public ApiResponse<com.realtimeregister.model.QuoteResponse> requestCertificateAsQuoteWithHttpInfo(RequestCertificateCommand command) throws ApiException {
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
        String localVarPath = "/ssl/certificates";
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
     * Build call for revokeCertificate
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/revokeCertificate/">API reference</a>
     */
    private okhttp3.Call revokeCertificateCall(Long certificateId, RevokeCertificateCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return revokeCertificateCallWithSelection(null, certificateId, command);
    }

    private okhttp3.Call revokeCertificateCallWithSelection(String rtrFields, Long certificateId, RevokeCertificateCommand command) {
        if (certificateId == null) {
            throw new IllegalArgumentException("certificateId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/ssl/certificates/{certificateId}"
            .replace("{" + "certificateId" + "}", localVarApiClient.pathSegment("certificateId", certificateId.toString()));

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

        com.realtimeregister.Extras.refuseUnrecognized(new Object[] { certificateId, });
        return localVarApiClient.buildCall(localVarPath, "DELETE", localVarQueryParams, localVarPostBody, localVarHeaderParams);
    }

    /**
     * Revoke
     * Used to revoke a certificate
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return the command's process: {@code getResult()} is the body - none, this command answers without one,
     *     {@code getProcessId()} the X-Process-Id that ties notifications and GET /processes/{processId} to this call,
     *     and {@code isAsync()} is true when the api answered 202: it accepted the command and a notification follows
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/revokeCertificate/">API reference</a>
     */
    public com.realtimeregister.ProcessResponse<Void> revokeCertificate(Long certificateId, RevokeCertificateCommand command) throws ApiException {
        return com.realtimeregister.ProcessResponse.of(revokeCertificateWithHttpInfo(certificateId, command));
    }

    /**
     * Revoke
     * Used to revoke a certificate
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/revokeCertificate/">API reference</a>
     */
    public ApiResponse<Void> revokeCertificateWithHttpInfo(Long certificateId, RevokeCertificateCommand command) throws ApiException {
        okhttp3.Call localVarCall = revokeCertificateCall(certificateId, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Revoke, without blocking: what {@link #revokeCertificate} returns, once the api answered.
     * Used to revoke a certificate
     * @param certificateId The certificate ID (required)
     * @param command  (required)
     * @return a future that completes with the command's {@link com.realtimeregister.ProcessResponse},
     *     or exceptionally with the {@link ApiException} revokeCertificate would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/revokeCertificate/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<com.realtimeregister.ProcessResponse<Void>> revokeCertificateAsync(Long certificateId, RevokeCertificateCommand command) throws ApiException {
        okhttp3.Call localVarCall = revokeCertificateCall(certificateId, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, com.realtimeregister.ProcessResponse<Void>>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> com.realtimeregister.ProcessResponse.of(localVarResponse));
    }
    /**
     * Build call for scheduleValidationCall
     * @param processId The process ID (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/scheduleValidationCall/">API reference</a>
     */
    private okhttp3.Call scheduleValidationCallCall(Long processId, ScheduleValidationCallCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return scheduleValidationCallCallWithSelection(null, processId, command);
    }

    private okhttp3.Call scheduleValidationCallCallWithSelection(String rtrFields, Long processId, ScheduleValidationCallCommand command) {
        if (processId == null) {
            throw new IllegalArgumentException("processId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/processes/{processId}/schedule-validation-call"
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
     * Schedule validation call
     * Used to schedule a validation call. This call is only available for Sectigo products.
     * @param processId The process ID (required)
     * @param command  (required)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/scheduleValidationCall/">API reference</a>
     */
    public void scheduleValidationCall(Long processId, ScheduleValidationCallCommand command) throws ApiException {
        scheduleValidationCallWithHttpInfo(processId, command);
    }

    /**
     * Schedule validation call
     * Used to schedule a validation call. This call is only available for Sectigo products.
     * @param processId The process ID (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/scheduleValidationCall/">API reference</a>
     */
    public ApiResponse<Void> scheduleValidationCallWithHttpInfo(Long processId, ScheduleValidationCallCommand command) throws ApiException {
        okhttp3.Call localVarCall = scheduleValidationCallCall(processId, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Schedule validation call, without blocking: what {@link #scheduleValidationCall} returns, once the api answered.
     * Used to schedule a validation call. This call is only available for Sectigo products.
     * @param processId The process ID (required)
     * @param command  (required)
     * @return a future that completes with null,
     *     or exceptionally with the {@link ApiException} scheduleValidationCall would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/scheduleValidationCall/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<@Nullable Void> scheduleValidationCallAsync(Long processId, ScheduleValidationCallCommand command) throws ApiException {
        okhttp3.Call localVarCall = scheduleValidationCallCall(processId, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, Void>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
    /**
     * Build call for sendSubscriberAgreement
     * @param processId The process ID (required)
     * @param command  (required)
     * @return Call to execute
     * @see <a href="https://realtimeregister.com/docs/api/ssl/sendSubscriberAgreement/">API reference</a>
     */
    private okhttp3.Call sendSubscriberAgreementCall(Long processId, SendSubscriberAgreementCommand command) {
        // `fields` is not a parameter of this operation: a full read that accepts a
        // selection is a full read that can be handed a body it cannot parse. The sparse
        // twin passes one through the helper below.
        return sendSubscriberAgreementCallWithSelection(null, processId, command);
    }

    private okhttp3.Call sendSubscriberAgreementCallWithSelection(String rtrFields, Long processId, SendSubscriberAgreementCommand command) {
        if (processId == null) {
            throw new IllegalArgumentException("processId is required");
        }
        if (command == null) {
            throw new IllegalArgumentException("command is required");
        }
        Object localVarPostBody = command;
        String localVarPath = "/processes/{processId}/send-subscriber-agreement"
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
     * Send subscriber agreement
     * Used to send a subscriber agreement for a certificate. This call is only available for Sectigo products.
     * @param processId The process ID (required)
     * @param command  (required)
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/sendSubscriberAgreement/">API reference</a>
     */
    public void sendSubscriberAgreement(Long processId, SendSubscriberAgreementCommand command) throws ApiException {
        sendSubscriberAgreementWithHttpInfo(processId, command);
    }

    /**
     * Send subscriber agreement
     * Used to send a subscriber agreement for a certificate. This call is only available for Sectigo products.
     * @param processId The process ID (required)
     * @param command  (required)
     * @return the answer with its status and headers
     * @throws ApiException If fail to call the API, e.g. server error or cannot deserialize the response body
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/sendSubscriberAgreement/">API reference</a>
     */
    public ApiResponse<Void> sendSubscriberAgreementWithHttpInfo(Long processId, SendSubscriberAgreementCommand command) throws ApiException {
        okhttp3.Call localVarCall = sendSubscriberAgreementCall(processId, command);
        return localVarApiClient.execute(localVarCall);
    }

    /**
     * Send subscriber agreement, without blocking: what {@link #sendSubscriberAgreement} returns, once the api answered.
     * Used to send a subscriber agreement for a certificate. This call is only available for Sectigo products.
     * @param processId The process ID (required)
     * @param command  (required)
     * @return a future that completes with null,
     *     or exceptionally with the {@link ApiException} sendSubscriberAgreement would throw. Cancelling it cancels the request.
     * @throws IllegalArgumentException when the request cannot be sent as given, before anything is sent
     * @see <a href="https://realtimeregister.com/docs/api/ssl/sendSubscriberAgreement/">API reference</a>
     */
    public java.util.concurrent.CompletableFuture<@Nullable Void> sendSubscriberAgreementAsync(Long processId, SendSubscriberAgreementCommand command) throws ApiException {
        okhttp3.Call localVarCall = sendSubscriberAgreementCall(processId, command);
        Type localVarReturnType = null;
        return localVarApiClient.<Void, Void>executeFuture(localVarCall, localVarReturnType,
                localVarResponse -> localVarResponse.getData());
    }
}
