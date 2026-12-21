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
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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
 * The payload of a generic Notification with eventType RefundBillableEvent
 */

public class RefundProcessesNotificationPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_REFUNDED_AMOUNTS = "refundedAmounts";
  @SerializedName(SERIALIZED_NAME_REFUNDED_AMOUNTS)
  @Nullable
  private Map<String, Long> refundedAmounts;

  static final String SERIALIZED_NAME_AMOUNT = "amount";
  @SerializedName(SERIALIZED_NAME_AMOUNT)
  @Nullable
  private Long amount;

  public RefundProcessesNotificationPayload() {
  }

  public RefundProcessesNotificationPayload refundedAmounts(@Nullable Map<String, Long> refundedAmounts) {
    this.refundedAmounts = refundedAmounts;
    return this;
  }

  public RefundProcessesNotificationPayload putRefundedAmountsItem(String key, Long refundedAmountsItem) {
    if (this.refundedAmounts == null) {
      this.refundedAmounts = new HashMap<>();
    }
    this.refundedAmounts.put(key, refundedAmountsItem);
    return this;
  }

  /**
   * The refunded amount, in cents, by process ID
   * @return refundedAmounts
   */
  @Nullable
  public Map<String, Long> getRefundedAmounts() {
    return refundedAmounts;
  }

  public void setRefundedAmounts(@Nullable Map<String, Long> refundedAmounts) {
    this.refundedAmounts = refundedAmounts;
  }


  public RefundProcessesNotificationPayload amount(@Nullable Long amount) {
    this.amount = amount;
    return this;
  }

  /**
   * The amount requested to refund, in cents
   * @return amount
   */
  @Nullable
  public Long getAmount() {
    return amount;
  }

  public void setAmount(@Nullable Long amount) {
    this.amount = amount;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RefundProcessesNotificationPayload refundProcessesNotificationPayload = (RefundProcessesNotificationPayload) o;
    return Objects.equals(this.refundedAmounts, refundProcessesNotificationPayload.refundedAmounts) &&
        Objects.equals(this.amount, refundProcessesNotificationPayload.amount) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(refundedAmounts, amount, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RefundProcessesNotificationPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    refundedAmounts: ").append(toIndentedString(refundedAmounts)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "refundedAmounts", "amount"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to RefundProcessesNotificationPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!RefundProcessesNotificationPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in RefundProcessesNotificationPayload is not found in the empty JSON string", RefundProcessesNotificationPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!RefundProcessesNotificationPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'RefundProcessesNotificationPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<RefundProcessesNotificationPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(RefundProcessesNotificationPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<RefundProcessesNotificationPayload>() {
           @Override
           public void write(JsonWriter out, RefundProcessesNotificationPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public RefundProcessesNotificationPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

