/*
 * Realtime Register API client, for version 2.18.1 of the api.
 * Generated from the api's description: a change belongs there, not here.
 */


package com.realtimeregister.model;

import java.util.Objects;
import org.jspecify.annotations.Nullable;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.realtimeregister.model.SslValidationResponse;
import java.io.IOException;
import java.util.Arrays;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonNull;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


/**
 * A requested, renewed or reissued certificate.
 */

public class CertificateResponse {
  static final String SERIALIZED_NAME_VALIDATIONS = "validations";
  @SerializedName(SERIALIZED_NAME_VALIDATIONS)
  @Nullable
  private SslValidationResponse validations;

  static final String SERIALIZED_NAME_REQUIRES_ATTENTION = "requiresAttention";
  @SerializedName(SERIALIZED_NAME_REQUIRES_ATTENTION)
  @Nullable
  private Boolean requiresAttention;

  static final String SERIALIZED_NAME_ONE_TIME_LINK = "oneTimeLink";
  @SerializedName(SERIALIZED_NAME_ONE_TIME_LINK)
  @Nullable
  private String oneTimeLink;

  static final String SERIALIZED_NAME_COMMON_NAME = "commonName";
  @SerializedName(SERIALIZED_NAME_COMMON_NAME)
  @Nullable
  private String commonName;

  static final String SERIALIZED_NAME_PROVIDER_ID = "providerId";
  @SerializedName(SERIALIZED_NAME_PROVIDER_ID)
  @Nullable
  private String providerId;

  static final String SERIALIZED_NAME_CERTIFICATE_ID = "certificateId";
  @SerializedName(SERIALIZED_NAME_CERTIFICATE_ID)
  @Nullable
  private Long certificateId;

  public CertificateResponse() {
  }

  public CertificateResponse validations(@Nullable SslValidationResponse validations) {
    this.validations = validations;
    return this;
  }

  /**
   * Get validations
   * @return validations
   */
  @Nullable
  public SslValidationResponse getValidations() {
    return validations;
  }

  public void setValidations(@Nullable SslValidationResponse validations) {
    this.validations = validations;
  }


  public CertificateResponse requiresAttention(@Nullable Boolean requiresAttention) {
    this.requiresAttention = requiresAttention;
    return this;
  }

  /**
   * Get requiresAttention
   * @return requiresAttention
   */
  @Nullable
  public Boolean getRequiresAttention() {
    return requiresAttention;
  }

  public void setRequiresAttention(@Nullable Boolean requiresAttention) {
    this.requiresAttention = requiresAttention;
  }


  public CertificateResponse oneTimeLink(@Nullable String oneTimeLink) {
    this.oneTimeLink = oneTimeLink;
    return this;
  }

  /**
   * Get oneTimeLink
   * @return oneTimeLink
   */
  @Nullable
  public String getOneTimeLink() {
    return oneTimeLink;
  }

  public void setOneTimeLink(@Nullable String oneTimeLink) {
    this.oneTimeLink = oneTimeLink;
  }


  public CertificateResponse commonName(@Nullable String commonName) {
    this.commonName = commonName;
    return this;
  }

  /**
   * Get commonName
   * @return commonName
   */
  @Nullable
  public String getCommonName() {
    return commonName;
  }

  public void setCommonName(@Nullable String commonName) {
    this.commonName = commonName;
  }


  public CertificateResponse providerId(@Nullable String providerId) {
    this.providerId = providerId;
    return this;
  }

  /**
   * Get providerId
   * @return providerId
   */
  @Nullable
  public String getProviderId() {
    return providerId;
  }

  public void setProviderId(@Nullable String providerId) {
    this.providerId = providerId;
  }


  public CertificateResponse certificateId(@Nullable Long certificateId) {
    this.certificateId = certificateId;
    return this;
  }

  /**
   * Get certificateId
   * @return certificateId
   */
  @Nullable
  public Long getCertificateId() {
    return certificateId;
  }

  public void setCertificateId(@Nullable Long certificateId) {
    this.certificateId = certificateId;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CertificateResponse certificateResponse = (CertificateResponse) o;
    return Objects.equals(this.validations, certificateResponse.validations) &&
        Objects.equals(this.requiresAttention, certificateResponse.requiresAttention) &&
        Objects.equals(this.oneTimeLink, certificateResponse.oneTimeLink) &&
        Objects.equals(this.commonName, certificateResponse.commonName) &&
        Objects.equals(this.providerId, certificateResponse.providerId) &&
        Objects.equals(this.certificateId, certificateResponse.certificateId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(validations, requiresAttention, oneTimeLink, commonName, providerId, certificateId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CertificateResponse {\n");
    sb.append("    validations: ").append(toIndentedString(validations)).append("\n");
    sb.append("    requiresAttention: ").append(toIndentedString(requiresAttention)).append("\n");
    sb.append("    oneTimeLink: ").append(toIndentedString(oneTimeLink)).append("\n");
    sb.append("    commonName: ").append(toIndentedString(commonName)).append("\n");
    sb.append("    providerId: ").append(toIndentedString(providerId)).append("\n");
    sb.append("    certificateId: ").append(toIndentedString(certificateId)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }


  private static HashSet<String> openapiFields;
  private static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>(Arrays.asList("validations", "requiresAttention", "oneTimeLink", "commonName", "providerId", "certificateId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CertificateResponse
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CertificateResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CertificateResponse is not found in the empty JSON string", CertificateResponse.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `validations`
      if (jsonObj.get("validations") != null && !jsonObj.get("validations").isJsonNull()) {
        SslValidationResponse.validateJsonElement(jsonObj.get("validations"));
      }
      if ((jsonObj.get("oneTimeLink") != null && !jsonObj.get("oneTimeLink").isJsonNull()) && !jsonObj.get("oneTimeLink").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `oneTimeLink` to be a primitive type in the JSON string but got `%s`", jsonObj.get("oneTimeLink").toString()));
      }
      if ((jsonObj.get("commonName") != null && !jsonObj.get("commonName").isJsonNull()) && !jsonObj.get("commonName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `commonName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("commonName").toString()));
      }
      if ((jsonObj.get("providerId") != null && !jsonObj.get("providerId").isJsonNull()) && !jsonObj.get("providerId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `providerId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("providerId").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CertificateResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CertificateResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CertificateResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CertificateResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<CertificateResponse>() {
           @Override
           public void write(JsonWriter out, CertificateResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CertificateResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

