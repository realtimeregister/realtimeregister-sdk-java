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
import com.realtimeregister.model.ProcessLog;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
 * Response returned when transferring a domain.
 */

public class TransferDomainResponse {
  static final String SERIALIZED_NAME_DOMAIN_NAME = "domainName";
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAME)
  private String domainName;

  static final String SERIALIZED_NAME_EXPIRY_DATE = "expiryDate";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE)
  @Nullable
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_REQUESTED_DATE = "requestedDate";
  @SerializedName(SERIALIZED_NAME_REQUESTED_DATE)
  private OffsetDateTime requestedDate;

  static final String SERIALIZED_NAME_ACTION_DATE = "actionDate";
  @SerializedName(SERIALIZED_NAME_ACTION_DATE)
  @Nullable
  private OffsetDateTime actionDate;

  static final String SERIALIZED_NAME_REGISTRAR = "registrar";
  @SerializedName(SERIALIZED_NAME_REGISTRAR)
  @Nullable
  private String registrar;

  static final String SERIALIZED_NAME_TYPE = "type";
  @SerializedName(SERIALIZED_NAME_TYPE)
  private String type;

  static final String SERIALIZED_NAME_LOG = "log";
  @SerializedName(SERIALIZED_NAME_LOG)
  @Nullable
  private List<ProcessLog> log;

  static final String SERIALIZED_NAME_PROCESS_ID = "processId";
  @SerializedName(SERIALIZED_NAME_PROCESS_ID)
  private Long processId;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  private String status;

  public TransferDomainResponse() {
  }

  public TransferDomainResponse domainName(String domainName) {
    this.domainName = domainName;
    return this;
  }

  /**
   * The domain name
   * @return domainName
   */
  public String getDomainName() {
    return domainName;
  }

  public void setDomainName(String domainName) {
    this.domainName = domainName;
  }


  public TransferDomainResponse expiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * The expiry date of the domain name
   * @return expiryDate
   */
  @Nullable
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public TransferDomainResponse requestedDate(OffsetDateTime requestedDate) {
    this.requestedDate = requestedDate;
    return this;
  }

  /**
   * The date the transfer was initiated
   * @return requestedDate
   */
  public OffsetDateTime getRequestedDate() {
    return requestedDate;
  }

  public void setRequestedDate(OffsetDateTime requestedDate) {
    this.requestedDate = requestedDate;
  }


  public TransferDomainResponse actionDate(@Nullable OffsetDateTime actionDate) {
    this.actionDate = actionDate;
    return this;
  }

  /**
   * The date the current status will expire
   * @return actionDate
   */
  @Nullable
  public OffsetDateTime getActionDate() {
    return actionDate;
  }

  public void setActionDate(@Nullable OffsetDateTime actionDate) {
    this.actionDate = actionDate;
  }


  public TransferDomainResponse registrar(@Nullable String registrar) {
    this.registrar = registrar;
    return this;
  }

  /**
   * The name of the new registrar, only available if this is an outgoing transfer
   * @return registrar
   */
  @Nullable
  public String getRegistrar() {
    return registrar;
  }

  public void setRegistrar(@Nullable String registrar) {
    this.registrar = registrar;
  }


  public TransferDomainResponse type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The type of transfer: <ul><li><code>IN</code> - Transfer to your account</li><li><code>OUT</code> - Transfer away from your account</li></ul>
   * @return type
   */
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }


  public TransferDomainResponse log(@Nullable List<ProcessLog> log) {
    this.log = log;
    return this;
  }

  public TransferDomainResponse addLogItem(ProcessLog logItem) {
    if (this.log == null) {
      this.log = new ArrayList<>();
    }
    this.log.add(logItem);
    return this;
  }

  /**
   * The log messages recorded during the transfer
   * @return log
   */
  @Nullable
  public List<ProcessLog> getLog() {
    return log;
  }

  public void setLog(@Nullable List<ProcessLog> log) {
    this.log = log;
  }


  public TransferDomainResponse processId(Long processId) {
    this.processId = processId;
    return this;
  }

  /**
   * The process ID of the transfer
   * @return processId
   */
  public Long getProcessId() {
    return processId;
  }

  public void setProcessId(Long processId) {
    this.processId = processId;
  }


  public TransferDomainResponse status(String status) {
    this.status = status;
    return this;
  }

  /**
   * The status of the transfer: <ul><li><code>pendingfoa</code> - Transfer is pending approval from authorized contact</li><li><code>pendingvalidation</code> - Transfer is pending registrant validation</li><li><code>pending</code> - Transfer is pending at the registry</li><li><code>approved</code> - Transfer has been approved by authorized contact</li><li><code>cancelled</code> - Transfer has been cancelled by customer</li><li><code>rejected</code> - Transfer has been rejected by registry or registrant</li><li><code>failed</code> - Transfer has failed</li><li><code>completed</code> - Transfer is completed</li></ul>
   * @return status
   */
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TransferDomainResponse transferDomainResponse = (TransferDomainResponse) o;
    return Objects.equals(this.domainName, transferDomainResponse.domainName) &&
        Objects.equals(this.expiryDate, transferDomainResponse.expiryDate) &&
        Objects.equals(this.requestedDate, transferDomainResponse.requestedDate) &&
        Objects.equals(this.actionDate, transferDomainResponse.actionDate) &&
        Objects.equals(this.registrar, transferDomainResponse.registrar) &&
        Objects.equals(this.type, transferDomainResponse.type) &&
        Objects.equals(this.log, transferDomainResponse.log) &&
        Objects.equals(this.processId, transferDomainResponse.processId) &&
        Objects.equals(this.status, transferDomainResponse.status);
  }

  @Override
  public int hashCode() {
    return Objects.hash(domainName, expiryDate, requestedDate, actionDate, registrar, type, log, processId, status);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TransferDomainResponse {\n");
    sb.append("    domainName: ").append(toIndentedString(domainName)).append("\n");
    sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
    sb.append("    requestedDate: ").append(toIndentedString(requestedDate)).append("\n");
    sb.append("    actionDate: ").append(toIndentedString(actionDate)).append("\n");
    sb.append("    registrar: ").append(toIndentedString(registrar)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    log: ").append(toIndentedString(log)).append("\n");
    sb.append("    processId: ").append(toIndentedString(processId)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("domainName", "expiryDate", "requestedDate", "actionDate", "registrar", "type", "log", "processId", "status"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("domainName", "requestedDate", "type", "processId", "status"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to TransferDomainResponse
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!TransferDomainResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in TransferDomainResponse is not found in the empty JSON string", TransferDomainResponse.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : TransferDomainResponse.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("domainName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("domainName").toString()));
      }
      if ((jsonObj.get("registrar") != null && !jsonObj.get("registrar").isJsonNull()) && !jsonObj.get("registrar").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registrar` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registrar").toString()));
      }
      if (!jsonObj.get("type").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObj.get("type").toString()));
      }
      if (jsonObj.get("log") != null && !jsonObj.get("log").isJsonNull()) {
        JsonArray jsonArraylog = jsonObj.getAsJsonArray("log");
        if (jsonArraylog != null) {
          // ensure the json data is an array
          if (!jsonObj.get("log").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `log` to be an array in the JSON string but got `%s`", jsonObj.get("log").toString()));
          }

          // validate the optional field `log` (array)
          for (int i = 0; i < jsonArraylog.size(); i++) {
            ProcessLog.validateJsonElement(jsonArraylog.get(i));
          };
        }
      }
      if (!jsonObj.get("status").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `status` to be a primitive type in the JSON string but got `%s`", jsonObj.get("status").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!TransferDomainResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'TransferDomainResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<TransferDomainResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(TransferDomainResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<TransferDomainResponse>() {
           @Override
           public void write(JsonWriter out, TransferDomainResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public TransferDomainResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

