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
import com.realtimeregister.model.RegistryStatus;
import java.io.IOException;
import java.time.OffsetDateTime;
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
 * The command of a domain outgoingTransfer process.
 */

public class OutgoingTransferDomainCommand {
  static final String SERIALIZED_NAME_REGISTRAR = "registrar";
  @SerializedName(SERIALIZED_NAME_REGISTRAR)
  @Nullable
  private String registrar;

  static final String SERIALIZED_NAME_REQUEST_DATE = "requestDate";
  @SerializedName(SERIALIZED_NAME_REQUEST_DATE)
  @Nullable
  private OffsetDateTime requestDate;

  static final String SERIALIZED_NAME_ACTION_DATE = "actionDate";
  @SerializedName(SERIALIZED_NAME_ACTION_DATE)
  @Nullable
  private OffsetDateTime actionDate;

  static final String SERIALIZED_NAME_EXPIRY_DATE = "expiryDate";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE)
  @Nullable
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @Nullable
  private RegistryStatus status;

  public OutgoingTransferDomainCommand() {
  }

  public OutgoingTransferDomainCommand registrar(@Nullable String registrar) {
    this.registrar = registrar;
    return this;
  }

  /**
   * Get registrar
   * @return registrar
   */
  @Nullable
  public String getRegistrar() {
    return registrar;
  }

  public void setRegistrar(@Nullable String registrar) {
    this.registrar = registrar;
  }


  public OutgoingTransferDomainCommand requestDate(@Nullable OffsetDateTime requestDate) {
    this.requestDate = requestDate;
    return this;
  }

  /**
   * Get requestDate
   * @return requestDate
   */
  @Nullable
  public OffsetDateTime getRequestDate() {
    return requestDate;
  }

  public void setRequestDate(@Nullable OffsetDateTime requestDate) {
    this.requestDate = requestDate;
  }


  public OutgoingTransferDomainCommand actionDate(@Nullable OffsetDateTime actionDate) {
    this.actionDate = actionDate;
    return this;
  }

  /**
   * Get actionDate
   * @return actionDate
   */
  @Nullable
  public OffsetDateTime getActionDate() {
    return actionDate;
  }

  public void setActionDate(@Nullable OffsetDateTime actionDate) {
    this.actionDate = actionDate;
  }


  public OutgoingTransferDomainCommand expiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * Get expiryDate
   * @return expiryDate
   */
  @Nullable
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public OutgoingTransferDomainCommand status(@Nullable RegistryStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Get status
   * @return status
   */
  @Nullable
  public RegistryStatus getStatus() {
    return status;
  }

  public void setStatus(@Nullable RegistryStatus status) {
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
    OutgoingTransferDomainCommand outgoingTransferDomainCommand = (OutgoingTransferDomainCommand) o;
    return Objects.equals(this.registrar, outgoingTransferDomainCommand.registrar) &&
        Objects.equals(this.requestDate, outgoingTransferDomainCommand.requestDate) &&
        Objects.equals(this.actionDate, outgoingTransferDomainCommand.actionDate) &&
        Objects.equals(this.expiryDate, outgoingTransferDomainCommand.expiryDate) &&
        Objects.equals(this.status, outgoingTransferDomainCommand.status);
  }

  @Override
  public int hashCode() {
    return Objects.hash(registrar, requestDate, actionDate, expiryDate, status);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OutgoingTransferDomainCommand {\n");
    sb.append("    registrar: ").append(toIndentedString(registrar)).append("\n");
    sb.append("    requestDate: ").append(toIndentedString(requestDate)).append("\n");
    sb.append("    actionDate: ").append(toIndentedString(actionDate)).append("\n");
    sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("registrar", "requestDate", "actionDate", "expiryDate", "status"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to OutgoingTransferDomainCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!OutgoingTransferDomainCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in OutgoingTransferDomainCommand is not found in the empty JSON string", OutgoingTransferDomainCommand.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("registrar") != null && !jsonObj.get("registrar").isJsonNull()) && !jsonObj.get("registrar").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registrar` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registrar").toString()));
      }
      // validate the optional field `status`
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull()) {
        RegistryStatus.validateJsonElement(jsonObj.get("status"));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!OutgoingTransferDomainCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'OutgoingTransferDomainCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<OutgoingTransferDomainCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(OutgoingTransferDomainCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<OutgoingTransferDomainCommand>() {
           @Override
           public void write(JsonWriter out, OutgoingTransferDomainCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public OutgoingTransferDomainCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

