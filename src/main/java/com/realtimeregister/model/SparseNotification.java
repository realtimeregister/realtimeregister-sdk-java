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
import com.realtimeregister.model.NotificationPayload;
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
 * A notification. <p>Listed below are the generic notification fields. The eventType tells which type of notification it is, and so which fields it adds and which payload it carries. <p>The shape a <code>fields</code> selection answers with: Notification with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full Notification and its guarantees back.
 */

public class SparseNotification {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @Nullable
  private Long id;

  static final String SERIALIZED_NAME_FIRE_DATE = "fireDate";
  @SerializedName(SERIALIZED_NAME_FIRE_DATE)
  @Nullable
  private OffsetDateTime fireDate;

  static final String SERIALIZED_NAME_READ_DATE = "readDate";
  @SerializedName(SERIALIZED_NAME_READ_DATE)
  @Nullable
  private OffsetDateTime readDate;

  static final String SERIALIZED_NAME_ACKNOWLEDGE_DATE = "acknowledgeDate";
  @SerializedName(SERIALIZED_NAME_ACKNOWLEDGE_DATE)
  @Nullable
  private OffsetDateTime acknowledgeDate;

  static final String SERIALIZED_NAME_DELIVERY_DATE = "deliveryDate";
  @SerializedName(SERIALIZED_NAME_DELIVERY_DATE)
  @Nullable
  private OffsetDateTime deliveryDate;

  static final String SERIALIZED_NAME_MESSAGE = "message";
  @SerializedName(SERIALIZED_NAME_MESSAGE)
  @Nullable
  private String message;

  static final String SERIALIZED_NAME_REASON = "reason";
  @SerializedName(SERIALIZED_NAME_REASON)
  @Nullable
  private String reason;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  static final String SERIALIZED_NAME_PROCESS = "process";
  @SerializedName(SERIALIZED_NAME_PROCESS)
  @Nullable
  private Long process;

  static final String SERIALIZED_NAME_PAYLOAD = "payload";
  @SerializedName(SERIALIZED_NAME_PAYLOAD)
  @Nullable
  private NotificationPayload payload;

  static final String SERIALIZED_NAME_EVENT_TYPE = "eventType";
  @SerializedName(SERIALIZED_NAME_EVENT_TYPE)
  @Nullable
  private String eventType;

  static final String SERIALIZED_NAME_STATUS_DETAIL = "statusDetail";
  @SerializedName(SERIALIZED_NAME_STATUS_DETAIL)
  @Nullable
  private String statusDetail;

  static final String SERIALIZED_NAME_NOTIFICATION_TYPE = "notificationType";
  @SerializedName(SERIALIZED_NAME_NOTIFICATION_TYPE)
  @Nullable
  private String notificationType;

  static final String SERIALIZED_NAME_IS_ASYNC = "isAsync";
  @SerializedName(SERIALIZED_NAME_IS_ASYNC)
  @Nullable
  private Boolean isAsync;

  static final String SERIALIZED_NAME_PROCESS_IDENTIFIER = "processIdentifier";
  @SerializedName(SERIALIZED_NAME_PROCESS_IDENTIFIER)
  @Nullable
  private String processIdentifier;

  static final String SERIALIZED_NAME_PROCESS_TYPE = "processType";
  @SerializedName(SERIALIZED_NAME_PROCESS_TYPE)
  @Nullable
  private String processType;

  public SparseNotification() {
  }

  public SparseNotification id(@Nullable Long id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the notification
   * @return id
   */
  @Nullable
  public Long getId() {
    return id;
  }

  public void setId(@Nullable Long id) {
    this.id = id;
  }


  public SparseNotification fireDate(@Nullable OffsetDateTime fireDate) {
    this.fireDate = fireDate;
    return this;
  }

  /**
   * The date the notification was fired
   * @return fireDate
   */
  @Nullable
  public OffsetDateTime getFireDate() {
    return fireDate;
  }

  public void setFireDate(@Nullable OffsetDateTime fireDate) {
    this.fireDate = fireDate;
  }


  public SparseNotification readDate(@Nullable OffsetDateTime readDate) {
    this.readDate = readDate;
    return this;
  }

  /**
   * The date the notification was read
   * @return readDate
   */
  @Nullable
  public OffsetDateTime getReadDate() {
    return readDate;
  }

  public void setReadDate(@Nullable OffsetDateTime readDate) {
    this.readDate = readDate;
  }


  public SparseNotification acknowledgeDate(@Nullable OffsetDateTime acknowledgeDate) {
    this.acknowledgeDate = acknowledgeDate;
    return this;
  }

  /**
   * The date the notification was acknowledged
   * @return acknowledgeDate
   */
  @Nullable
  public OffsetDateTime getAcknowledgeDate() {
    return acknowledgeDate;
  }

  public void setAcknowledgeDate(@Nullable OffsetDateTime acknowledgeDate) {
    this.acknowledgeDate = acknowledgeDate;
  }


  public SparseNotification deliveryDate(@Nullable OffsetDateTime deliveryDate) {
    this.deliveryDate = deliveryDate;
    return this;
  }

  /**
   * The date the notification was delivered (via webhook)
   * @return deliveryDate
   */
  @Nullable
  public OffsetDateTime getDeliveryDate() {
    return deliveryDate;
  }

  public void setDeliveryDate(@Nullable OffsetDateTime deliveryDate) {
    this.deliveryDate = deliveryDate;
  }


  public SparseNotification message(@Nullable String message) {
    this.message = message;
    return this;
  }

  /**
   * The message of the notification
   * @return message
   */
  @Nullable
  public String getMessage() {
    return message;
  }

  public void setMessage(@Nullable String message) {
    this.message = message;
  }


  public SparseNotification reason(@Nullable String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * The reason of the notification
   * @return reason
   */
  @Nullable
  public String getReason() {
    return reason;
  }

  public void setReason(@Nullable String reason) {
    this.reason = reason;
  }


  public SparseNotification customer(@Nullable String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer the notification belongs to
   * @return customer
   */
  @Nullable
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(@Nullable String customer) {
    this.customer = customer;
  }


  public SparseNotification process(@Nullable Long process) {
    this.process = process;
    return this;
  }

  /**
   * The ID of the process the notification was triggered from
   * @return process
   */
  @Nullable
  public Long getProcess() {
    return process;
  }

  public void setProcess(@Nullable Long process) {
    this.process = process;
  }


  public SparseNotification payload(@Nullable NotificationPayload payload) {
    this.payload = payload;
    return this;
  }

  /**
   * The payload of the notification. Its type depends on the eventType; the schema of an event type narrows it down to that type.
   * @return payload
   */
  @Nullable
  public NotificationPayload getPayload() {
    return payload;
  }

  public void setPayload(@Nullable NotificationPayload payload) {
    this.payload = payload;
  }


  public SparseNotification eventType(@Nullable String eventType) {
    this.eventType = eventType;
    return this;
  }

  /**
   * The event type of the notification, which determines its notification type and payload
   * @return eventType
   */
  @Nullable
  public String getEventType() {
    return eventType;
  }

  public void setEventType(@Nullable String eventType) {
    this.eventType = eventType;
  }


  public SparseNotification statusDetail(@Nullable String statusDetail) {
    this.statusDetail = statusDetail;
    return this;
  }

  /**
   * Status detail of the subject at the time of the event
   * @return statusDetail
   */
  @Nullable
  public String getStatusDetail() {
    return statusDetail;
  }

  public void setStatusDetail(@Nullable String statusDetail) {
    this.statusDetail = statusDetail;
  }


  public SparseNotification notificationType(@Nullable String notificationType) {
    this.notificationType = notificationType;
    return this;
  }

  /**
   * The notification type
   * @return notificationType
   */
  @Nullable
  public String getNotificationType() {
    return notificationType;
  }

  public void setNotificationType(@Nullable String notificationType) {
    this.notificationType = notificationType;
  }


  public SparseNotification isAsync(@Nullable Boolean isAsync) {
    this.isAsync = isAsync;
    return this;
  }

  /**
   * Flag indicating if the notification relates to an asynchronous event. An asynchronous event is any event which was not immediately completed or an event triggered by the system.
   * @return isAsync
   */
  @Nullable
  public Boolean getIsAsync() {
    return isAsync;
  }

  public void setIsAsync(@Nullable Boolean isAsync) {
    this.isAsync = isAsync;
  }


  public SparseNotification processIdentifier(@Nullable String processIdentifier) {
    this.processIdentifier = processIdentifier;
    return this;
  }

  /**
   * The process identifier (i.e. domain name, host name, contact handle)
   * @return processIdentifier
   */
  @Nullable
  public String getProcessIdentifier() {
    return processIdentifier;
  }

  public void setProcessIdentifier(@Nullable String processIdentifier) {
    this.processIdentifier = processIdentifier;
  }


  public SparseNotification processType(@Nullable String processType) {
    this.processType = processType;
    return this;
  }

  /**
   * The process type (i.e. domain, host, contact)
   * @return processType
   */
  @Nullable
  public String getProcessType() {
    return processType;
  }

  public void setProcessType(@Nullable String processType) {
    this.processType = processType;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseNotification sparseNotification = (SparseNotification) o;
    return Objects.equals(this.id, sparseNotification.id) &&
        Objects.equals(this.fireDate, sparseNotification.fireDate) &&
        Objects.equals(this.readDate, sparseNotification.readDate) &&
        Objects.equals(this.acknowledgeDate, sparseNotification.acknowledgeDate) &&
        Objects.equals(this.deliveryDate, sparseNotification.deliveryDate) &&
        Objects.equals(this.message, sparseNotification.message) &&
        Objects.equals(this.reason, sparseNotification.reason) &&
        Objects.equals(this.customer, sparseNotification.customer) &&
        Objects.equals(this.process, sparseNotification.process) &&
        Objects.equals(this.payload, sparseNotification.payload) &&
        Objects.equals(this.eventType, sparseNotification.eventType) &&
        Objects.equals(this.statusDetail, sparseNotification.statusDetail) &&
        Objects.equals(this.notificationType, sparseNotification.notificationType) &&
        Objects.equals(this.isAsync, sparseNotification.isAsync) &&
        Objects.equals(this.processIdentifier, sparseNotification.processIdentifier) &&
        Objects.equals(this.processType, sparseNotification.processType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, fireDate, readDate, acknowledgeDate, deliveryDate, message, reason, customer, process, payload, eventType, statusDetail, notificationType, isAsync, processIdentifier, processType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseNotification {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    fireDate: ").append(toIndentedString(fireDate)).append("\n");
    sb.append("    readDate: ").append(toIndentedString(readDate)).append("\n");
    sb.append("    acknowledgeDate: ").append(toIndentedString(acknowledgeDate)).append("\n");
    sb.append("    deliveryDate: ").append(toIndentedString(deliveryDate)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    process: ").append(toIndentedString(process)).append("\n");
    sb.append("    payload: ").append(toIndentedString(payload)).append("\n");
    sb.append("    eventType: ").append(toIndentedString(eventType)).append("\n");
    sb.append("    statusDetail: ").append(toIndentedString(statusDetail)).append("\n");
    sb.append("    notificationType: ").append(toIndentedString(notificationType)).append("\n");
    sb.append("    isAsync: ").append(toIndentedString(isAsync)).append("\n");
    sb.append("    processIdentifier: ").append(toIndentedString(processIdentifier)).append("\n");
    sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "fireDate", "readDate", "acknowledgeDate", "deliveryDate", "message", "reason", "customer", "process", "payload", "eventType", "statusDetail", "notificationType", "isAsync", "processIdentifier", "processType"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseNotification
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseNotification.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseNotification is not found in the empty JSON string", SparseNotification.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("message") != null && !jsonObj.get("message").isJsonNull()) && !jsonObj.get("message").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `message` to be a primitive type in the JSON string but got `%s`", jsonObj.get("message").toString()));
      }
      if ((jsonObj.get("reason") != null && !jsonObj.get("reason").isJsonNull()) && !jsonObj.get("reason").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `reason` to be a primitive type in the JSON string but got `%s`", jsonObj.get("reason").toString()));
      }
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      // validate the optional field `payload`
      if (jsonObj.get("payload") != null && !jsonObj.get("payload").isJsonNull()) {
        NotificationPayload.validateJsonElement(jsonObj.get("payload"));
      }
      if ((jsonObj.get("eventType") != null && !jsonObj.get("eventType").isJsonNull()) && !jsonObj.get("eventType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `eventType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("eventType").toString()));
      }
      if ((jsonObj.get("statusDetail") != null && !jsonObj.get("statusDetail").isJsonNull()) && !jsonObj.get("statusDetail").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `statusDetail` to be a primitive type in the JSON string but got `%s`", jsonObj.get("statusDetail").toString()));
      }
      if ((jsonObj.get("notificationType") != null && !jsonObj.get("notificationType").isJsonNull()) && !jsonObj.get("notificationType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `notificationType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("notificationType").toString()));
      }
      if ((jsonObj.get("processIdentifier") != null && !jsonObj.get("processIdentifier").isJsonNull()) && !jsonObj.get("processIdentifier").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `processIdentifier` to be a primitive type in the JSON string but got `%s`", jsonObj.get("processIdentifier").toString()));
      }
      if ((jsonObj.get("processType") != null && !jsonObj.get("processType").isJsonNull()) && !jsonObj.get("processType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `processType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("processType").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseNotification.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseNotification' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseNotification> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseNotification.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseNotification>() {
           @Override
           public void write(JsonWriter out, SparseNotification value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseNotification read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

