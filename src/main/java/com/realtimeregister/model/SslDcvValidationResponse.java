/*
 * Realtime Register API client, for version 2.18.0 of the api.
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
import com.realtimeregister.model.CaaRecordStatus;
import com.realtimeregister.model.DcvType;
import com.realtimeregister.model.DnsRecordType;
import com.realtimeregister.model.RiskStatus;
import com.realtimeregister.model.ValidationStatus;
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
 * SslDcvValidationResponse
 */

public class SslDcvValidationResponse {
  static final String SERIALIZED_NAME_COMMON_NAME = "commonName";
  @SerializedName(SERIALIZED_NAME_COMMON_NAME)
  @Nullable
  private String commonName;

  static final String SERIALIZED_NAME_TYPE = "type";
  @SerializedName(SERIALIZED_NAME_TYPE)
  @Nullable
  private DcvType type;

  static final String SERIALIZED_NAME_EMAIL = "email";
  @SerializedName(SERIALIZED_NAME_EMAIL)
  @Nullable
  private String email;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @Nullable
  private ValidationStatus status;

  static final String SERIALIZED_NAME_DNS_RECORD = "dnsRecord";
  @SerializedName(SERIALIZED_NAME_DNS_RECORD)
  @Nullable
  private String dnsRecord;

  static final String SERIALIZED_NAME_DNS_TYPE = "dnsType";
  @SerializedName(SERIALIZED_NAME_DNS_TYPE)
  @Nullable
  private DnsRecordType dnsType;

  static final String SERIALIZED_NAME_DNS_CONTENTS = "dnsContents";
  @SerializedName(SERIALIZED_NAME_DNS_CONTENTS)
  @Nullable
  private String dnsContents;

  static final String SERIALIZED_NAME_FILE_LOCATION = "fileLocation";
  @SerializedName(SERIALIZED_NAME_FILE_LOCATION)
  @Nullable
  private String fileLocation;

  static final String SERIALIZED_NAME_FILE_CONTENTS = "fileContents";
  @SerializedName(SERIALIZED_NAME_FILE_CONTENTS)
  @Nullable
  private String fileContents;

  static final String SERIALIZED_NAME_CAA_RECORD_STATUS = "caaRecordStatus";
  @SerializedName(SERIALIZED_NAME_CAA_RECORD_STATUS)
  @Nullable
  private CaaRecordStatus caaRecordStatus;

  static final String SERIALIZED_NAME_RISK_STATUS = "riskStatus";
  @SerializedName(SERIALIZED_NAME_RISK_STATUS)
  @Nullable
  private RiskStatus riskStatus;

  public SslDcvValidationResponse() {
  }

  public SslDcvValidationResponse commonName(@Nullable String commonName) {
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


  public SslDcvValidationResponse type(@Nullable DcvType type) {
    this.type = type;
    return this;
  }

  /**
   * Get type
   * @return type
   */
  @Nullable
  public DcvType getType() {
    return type;
  }

  public void setType(@Nullable DcvType type) {
    this.type = type;
  }


  public SslDcvValidationResponse email(@Nullable String email) {
    this.email = email;
    return this;
  }

  /**
   * Get email
   * @return email
   */
  @Nullable
  public String getEmail() {
    return email;
  }

  public void setEmail(@Nullable String email) {
    this.email = email;
  }


  public SslDcvValidationResponse status(@Nullable ValidationStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
   */
  @Nullable
  public ValidationStatus getStatus() {
    return status;
  }

  public void setStatus(@Nullable ValidationStatus status) {
    this.status = status;
  }


  public SslDcvValidationResponse dnsRecord(@Nullable String dnsRecord) {
    this.dnsRecord = dnsRecord;
    return this;
  }

  /**
   * Get dnsRecord
   * @return dnsRecord
   */
  @Nullable
  public String getDnsRecord() {
    return dnsRecord;
  }

  public void setDnsRecord(@Nullable String dnsRecord) {
    this.dnsRecord = dnsRecord;
  }


  public SslDcvValidationResponse dnsType(@Nullable DnsRecordType dnsType) {
    this.dnsType = dnsType;
    return this;
  }

  /**
   * Get dnsType
   * @return dnsType
   */
  @Nullable
  public DnsRecordType getDnsType() {
    return dnsType;
  }

  public void setDnsType(@Nullable DnsRecordType dnsType) {
    this.dnsType = dnsType;
  }


  public SslDcvValidationResponse dnsContents(@Nullable String dnsContents) {
    this.dnsContents = dnsContents;
    return this;
  }

  /**
   * Get dnsContents
   * @return dnsContents
   */
  @Nullable
  public String getDnsContents() {
    return dnsContents;
  }

  public void setDnsContents(@Nullable String dnsContents) {
    this.dnsContents = dnsContents;
  }


  public SslDcvValidationResponse fileLocation(@Nullable String fileLocation) {
    this.fileLocation = fileLocation;
    return this;
  }

  /**
   * Get fileLocation
   * @return fileLocation
   */
  @Nullable
  public String getFileLocation() {
    return fileLocation;
  }

  public void setFileLocation(@Nullable String fileLocation) {
    this.fileLocation = fileLocation;
  }


  public SslDcvValidationResponse fileContents(@Nullable String fileContents) {
    this.fileContents = fileContents;
    return this;
  }

  /**
   * Get fileContents
   * @return fileContents
   */
  @Nullable
  public String getFileContents() {
    return fileContents;
  }

  public void setFileContents(@Nullable String fileContents) {
    this.fileContents = fileContents;
  }


  public SslDcvValidationResponse caaRecordStatus(@Nullable CaaRecordStatus caaRecordStatus) {
    this.caaRecordStatus = caaRecordStatus;
    return this;
  }

  /**
   * Get caaRecordStatus
   * @return caaRecordStatus
   */
  @Nullable
  public CaaRecordStatus getCaaRecordStatus() {
    return caaRecordStatus;
  }

  public void setCaaRecordStatus(@Nullable CaaRecordStatus caaRecordStatus) {
    this.caaRecordStatus = caaRecordStatus;
  }


  public SslDcvValidationResponse riskStatus(@Nullable RiskStatus riskStatus) {
    this.riskStatus = riskStatus;
    return this;
  }

  /**
   * Get riskStatus
   * @return riskStatus
   */
  @Nullable
  public RiskStatus getRiskStatus() {
    return riskStatus;
  }

  public void setRiskStatus(@Nullable RiskStatus riskStatus) {
    this.riskStatus = riskStatus;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SslDcvValidationResponse sslDcvValidationResponse = (SslDcvValidationResponse) o;
    return Objects.equals(this.commonName, sslDcvValidationResponse.commonName) &&
        Objects.equals(this.type, sslDcvValidationResponse.type) &&
        Objects.equals(this.email, sslDcvValidationResponse.email) &&
        Objects.equals(this.status, sslDcvValidationResponse.status) &&
        Objects.equals(this.dnsRecord, sslDcvValidationResponse.dnsRecord) &&
        Objects.equals(this.dnsType, sslDcvValidationResponse.dnsType) &&
        Objects.equals(this.dnsContents, sslDcvValidationResponse.dnsContents) &&
        Objects.equals(this.fileLocation, sslDcvValidationResponse.fileLocation) &&
        Objects.equals(this.fileContents, sslDcvValidationResponse.fileContents) &&
        Objects.equals(this.caaRecordStatus, sslDcvValidationResponse.caaRecordStatus) &&
        Objects.equals(this.riskStatus, sslDcvValidationResponse.riskStatus);
  }

  @Override
  public int hashCode() {
    return Objects.hash(commonName, type, email, status, dnsRecord, dnsType, dnsContents, fileLocation, fileContents, caaRecordStatus, riskStatus);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SslDcvValidationResponse {\n");
    sb.append("    commonName: ").append(toIndentedString(commonName)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    dnsRecord: ").append(toIndentedString(dnsRecord)).append("\n");
    sb.append("    dnsType: ").append(toIndentedString(dnsType)).append("\n");
    sb.append("    dnsContents: ").append(toIndentedString(dnsContents)).append("\n");
    sb.append("    fileLocation: ").append(toIndentedString(fileLocation)).append("\n");
    sb.append("    fileContents: ").append(toIndentedString(fileContents)).append("\n");
    sb.append("    caaRecordStatus: ").append(toIndentedString(caaRecordStatus)).append("\n");
    sb.append("    riskStatus: ").append(toIndentedString(riskStatus)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("commonName", "type", "email", "status", "dnsRecord", "dnsType", "dnsContents", "fileLocation", "fileContents", "caaRecordStatus", "riskStatus"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SslDcvValidationResponse
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SslDcvValidationResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SslDcvValidationResponse is not found in the empty JSON string", SslDcvValidationResponse.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("commonName") != null && !jsonObj.get("commonName").isJsonNull()) && !jsonObj.get("commonName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `commonName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("commonName").toString()));
      }
      // validate the optional field `type`
      if (jsonObj.get("type") != null && !jsonObj.get("type").isJsonNull()) {
        DcvType.validateJsonElement(jsonObj.get("type"));
      }
      if ((jsonObj.get("email") != null && !jsonObj.get("email").isJsonNull()) && !jsonObj.get("email").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `email` to be a primitive type in the JSON string but got `%s`", jsonObj.get("email").toString()));
      }
      // validate the optional field `status`
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull()) {
        ValidationStatus.validateJsonElement(jsonObj.get("status"));
      }
      if ((jsonObj.get("dnsRecord") != null && !jsonObj.get("dnsRecord").isJsonNull()) && !jsonObj.get("dnsRecord").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dnsRecord` to be a primitive type in the JSON string but got `%s`", jsonObj.get("dnsRecord").toString()));
      }
      // validate the optional field `dnsType`
      if (jsonObj.get("dnsType") != null && !jsonObj.get("dnsType").isJsonNull()) {
        DnsRecordType.validateJsonElement(jsonObj.get("dnsType"));
      }
      if ((jsonObj.get("dnsContents") != null && !jsonObj.get("dnsContents").isJsonNull()) && !jsonObj.get("dnsContents").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dnsContents` to be a primitive type in the JSON string but got `%s`", jsonObj.get("dnsContents").toString()));
      }
      if ((jsonObj.get("fileLocation") != null && !jsonObj.get("fileLocation").isJsonNull()) && !jsonObj.get("fileLocation").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fileLocation` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fileLocation").toString()));
      }
      if ((jsonObj.get("fileContents") != null && !jsonObj.get("fileContents").isJsonNull()) && !jsonObj.get("fileContents").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fileContents` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fileContents").toString()));
      }
      // validate the optional field `caaRecordStatus`
      if (jsonObj.get("caaRecordStatus") != null && !jsonObj.get("caaRecordStatus").isJsonNull()) {
        CaaRecordStatus.validateJsonElement(jsonObj.get("caaRecordStatus"));
      }
      // validate the optional field `riskStatus`
      if (jsonObj.get("riskStatus") != null && !jsonObj.get("riskStatus").isJsonNull()) {
        RiskStatus.validateJsonElement(jsonObj.get("riskStatus"));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SslDcvValidationResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SslDcvValidationResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SslDcvValidationResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SslDcvValidationResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<SslDcvValidationResponse>() {
           @Override
           public void write(JsonWriter out, SslDcvValidationResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SslDcvValidationResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

