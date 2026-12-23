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
import com.realtimeregister.model.ChangeNotificationPayload;
import com.realtimeregister.model.DomainNotification;
import com.realtimeregister.model.TransferType;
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
 * A notification about the transfer of a domain
 */

public class TransferDomainNotification extends DomainNotification {
  static final String SERIALIZED_NAME_PAYLOAD = "payload";
  // no field of its own - the parent's holds the value (see the getter below)

  static final String SERIALIZED_NAME_REQUESTED_DATE = "requestedDate";
  @SerializedName(SERIALIZED_NAME_REQUESTED_DATE)
  @Nullable
  private OffsetDateTime requestedDate;

  static final String SERIALIZED_NAME_ACTION_DATE = "actionDate";
  @SerializedName(SERIALIZED_NAME_ACTION_DATE)
  @Nullable
  private OffsetDateTime actionDate;

  static final String SERIALIZED_NAME_EXPIRY_DATE = "expiryDate";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE)
  @Nullable
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_TRANSFER_TYPE = "transferType";
  @SerializedName(SERIALIZED_NAME_TRANSFER_TYPE)
  @Nullable
  private TransferType transferType;

  public TransferDomainNotification() {
  }

  public TransferDomainNotification payload(@Nullable ChangeNotificationPayload payload) {
    super.setPayload(payload);
    return this;
  }

  /**
   * The properties that changed, on a transfer that changed properties of the domain.
   * @return payload
   */
  @Nullable
  // this class narrows the parent's property. A field of its own would be a second
  // field of the same json name, which gson refuses for the whole class; the parent's field
  // holds the value instead, read as this type (JSON.createGson registers the reader)
  @Override
  public ChangeNotificationPayload getPayload() {
    return (ChangeNotificationPayload) super.getPayload();
  }

  public void setPayload(@Nullable ChangeNotificationPayload payload) {
    super.setPayload(payload);
  }


  public TransferDomainNotification requestedDate(@Nullable OffsetDateTime requestedDate) {
    this.requestedDate = requestedDate;
    return this;
  }

  /**
   * The date the transfer was requested
   * @return requestedDate
   */
  @Nullable
  public OffsetDateTime getRequestedDate() {
    return requestedDate;
  }

  public void setRequestedDate(@Nullable OffsetDateTime requestedDate) {
    this.requestedDate = requestedDate;
  }


  public TransferDomainNotification actionDate(@Nullable OffsetDateTime actionDate) {
    this.actionDate = actionDate;
    return this;
  }

  /**
   * The date by which a pending transfer is acted on automatically, or the date the transfer was completed
   * @return actionDate
   */
  @Nullable
  public OffsetDateTime getActionDate() {
    return actionDate;
  }

  public void setActionDate(@Nullable OffsetDateTime actionDate) {
    this.actionDate = actionDate;
  }


  public TransferDomainNotification expiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * The end of the validity period of the domain, if the transfer changes it
   * @return expiryDate
   */
  @Nullable
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public TransferDomainNotification transferType(@Nullable TransferType transferType) {
    this.transferType = transferType;
    return this;
  }

  /**
   * The type of transfer
   * @return transferType
   */
  @Nullable
  public TransferType getTransferType() {
    return transferType;
  }

  public void setTransferType(@Nullable TransferType transferType) {
    this.transferType = transferType;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TransferDomainNotification transferDomainNotification = (TransferDomainNotification) o;
    return Objects.equals(this.getPayload(), transferDomainNotification.getPayload()) &&
        Objects.equals(this.requestedDate, transferDomainNotification.requestedDate) &&
        Objects.equals(this.actionDate, transferDomainNotification.actionDate) &&
        Objects.equals(this.expiryDate, transferDomainNotification.expiryDate) &&
        Objects.equals(this.transferType, transferDomainNotification.transferType) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(getPayload(), requestedDate, actionDate, expiryDate, transferType, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TransferDomainNotification {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    payload: ").append(toIndentedString(getPayload())).append("\n");
    sb.append("    requestedDate: ").append(toIndentedString(requestedDate)).append("\n");
    sb.append("    actionDate: ").append(toIndentedString(actionDate)).append("\n");
    sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
    sb.append("    transferType: ").append(toIndentedString(transferType)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "fireDate", "readDate", "acknowledgeDate", "deliveryDate", "message", "reason", "customer", "process", "payload", "eventType", "statusDetail", "notificationType", "isAsync", "processIdentifier", "processType", "domainName", "subjectStatus", "requestedDate", "actionDate", "expiryDate", "transferType"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "fireDate", "message", "eventType", "notificationType", "isAsync", "domainName", "subjectStatus"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to TransferDomainNotification
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!TransferDomainNotification.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in TransferDomainNotification is not found in the empty JSON string", TransferDomainNotification.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : TransferDomainNotification.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!TransferDomainNotification.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'TransferDomainNotification' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<TransferDomainNotification> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(TransferDomainNotification.class));

       return (TypeAdapter<T>) new TypeAdapter<TransferDomainNotification>() {
           @Override
           public void write(JsonWriter out, TransferDomainNotification value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public TransferDomainNotification read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

