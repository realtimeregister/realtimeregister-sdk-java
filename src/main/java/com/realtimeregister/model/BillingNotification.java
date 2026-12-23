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
import com.realtimeregister.model.Notification;
import com.realtimeregister.model.StringBasedNotificationPayload;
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
 * A notification about the balance of the account of the customer
 */

public class BillingNotification extends Notification {
  static final String SERIALIZED_NAME_PAYLOAD = "payload";
  // no field of its own - the parent's holds the value (see the getter below)

  static final String SERIALIZED_NAME_WATERMARK = "watermark";
  @SerializedName(SERIALIZED_NAME_WATERMARK)
  @Nullable
  private Long watermark;

  static final String SERIALIZED_NAME_CURRENCY = "currency";
  @SerializedName(SERIALIZED_NAME_CURRENCY)
  @Nullable
  private String currency;

  static final String SERIALIZED_NAME_BALANCE = "balance";
  @SerializedName(SERIALIZED_NAME_BALANCE)
  @Nullable
  private Long balance;

  static final String SERIALIZED_NAME_NEGATIVE_SINCE_DATE = "negativeSinceDate";
  @SerializedName(SERIALIZED_NAME_NEGATIVE_SINCE_DATE)
  @Nullable
  private OffsetDateTime negativeSinceDate;

  static final String SERIALIZED_NAME_NEGATIVE_CURRENCY = "negativeCurrency";
  @SerializedName(SERIALIZED_NAME_NEGATIVE_CURRENCY)
  @Nullable
  private String negativeCurrency;

  static final String SERIALIZED_NAME_NEGATIVE_LIMIT = "negativeLimit";
  @SerializedName(SERIALIZED_NAME_NEGATIVE_LIMIT)
  @Nullable
  private Long negativeLimit;

  static final String SERIALIZED_NAME_NEGATIVE_SOFT_LIMIT = "negativeSoftLimit";
  @SerializedName(SERIALIZED_NAME_NEGATIVE_SOFT_LIMIT)
  @Nullable
  private Long negativeSoftLimit;

  static final String SERIALIZED_NAME_DAYS_UNTIL_LOCKED = "daysUntilLocked";
  @SerializedName(SERIALIZED_NAME_DAYS_UNTIL_LOCKED)
  @Nullable
  private Integer daysUntilLocked;

  public BillingNotification() {
  }

  public BillingNotification payload(@Nullable StringBasedNotificationPayload payload) {
    super.setPayload(payload);
    return this;
  }

  /**
   * Only on the notifications for the sales department; carries no fields of its own.
   * @return payload
   */
  @Nullable
  // this class narrows the parent's property. A field of its own would be a second
  // field of the same json name, which gson refuses for the whole class; the parent's field
  // holds the value instead, read as this type (JSON.createGson registers the reader)
  @Override
  public StringBasedNotificationPayload getPayload() {
    return (StringBasedNotificationPayload) super.getPayload();
  }

  public void setPayload(@Nullable StringBasedNotificationPayload payload) {
    super.setPayload(payload);
  }


  public BillingNotification watermark(@Nullable Long watermark) {
    this.watermark = watermark;
    return this;
  }

  /**
   * The balance watermark that was reached, in cents (WatermarkReachedEvent)
   * @return watermark
   */
  @Nullable
  public Long getWatermark() {
    return watermark;
  }

  public void setWatermark(@Nullable Long watermark) {
    this.watermark = watermark;
  }


  public BillingNotification currency(@Nullable String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * The currency of the account
   * @return currency
   */
  @Nullable
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(@Nullable String currency) {
    this.currency = currency;
  }


  public BillingNotification balance(@Nullable Long balance) {
    this.balance = balance;
    return this;
  }

  /**
   * The balance of the account, in cents (NegativeBalanceEvent)
   * @return balance
   */
  @Nullable
  public Long getBalance() {
    return balance;
  }

  public void setBalance(@Nullable Long balance) {
    this.balance = balance;
  }


  public BillingNotification negativeSinceDate(@Nullable OffsetDateTime negativeSinceDate) {
    this.negativeSinceDate = negativeSinceDate;
    return this;
  }

  /**
   * The date the balance of the account became negative (NegativeBalanceEvent)
   * @return negativeSinceDate
   */
  @Nullable
  public OffsetDateTime getNegativeSinceDate() {
    return negativeSinceDate;
  }

  public void setNegativeSinceDate(@Nullable OffsetDateTime negativeSinceDate) {
    this.negativeSinceDate = negativeSinceDate;
  }


  public BillingNotification negativeCurrency(@Nullable String negativeCurrency) {
    this.negativeCurrency = negativeCurrency;
    return this;
  }

  /**
   * The currency of the negative balance settings
   * @return negativeCurrency
   */
  @Nullable
  public String getNegativeCurrency() {
    return negativeCurrency;
  }

  public void setNegativeCurrency(@Nullable String negativeCurrency) {
    this.negativeCurrency = negativeCurrency;
  }


  public BillingNotification negativeLimit(@Nullable Long negativeLimit) {
    this.negativeLimit = negativeLimit;
    return this;
  }

  /**
   * The negative balance limit of the account, in cents
   * @return negativeLimit
   */
  @Nullable
  public Long getNegativeLimit() {
    return negativeLimit;
  }

  public void setNegativeLimit(@Nullable Long negativeLimit) {
    this.negativeLimit = negativeLimit;
  }


  public BillingNotification negativeSoftLimit(@Nullable Long negativeSoftLimit) {
    this.negativeSoftLimit = negativeSoftLimit;
    return this;
  }

  /**
   * The soft negative balance limit of the account, in cents
   * @return negativeSoftLimit
   */
  @Nullable
  public Long getNegativeSoftLimit() {
    return negativeSoftLimit;
  }

  public void setNegativeSoftLimit(@Nullable Long negativeSoftLimit) {
    this.negativeSoftLimit = negativeSoftLimit;
  }


  public BillingNotification daysUntilLocked(@Nullable Integer daysUntilLocked) {
    this.daysUntilLocked = daysUntilLocked;
    return this;
  }

  /**
   * The number of days until the account is locked
   * @return daysUntilLocked
   */
  @Nullable
  public Integer getDaysUntilLocked() {
    return daysUntilLocked;
  }

  public void setDaysUntilLocked(@Nullable Integer daysUntilLocked) {
    this.daysUntilLocked = daysUntilLocked;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BillingNotification billingNotification = (BillingNotification) o;
    return Objects.equals(this.getPayload(), billingNotification.getPayload()) &&
        Objects.equals(this.watermark, billingNotification.watermark) &&
        Objects.equals(this.currency, billingNotification.currency) &&
        Objects.equals(this.balance, billingNotification.balance) &&
        Objects.equals(this.negativeSinceDate, billingNotification.negativeSinceDate) &&
        Objects.equals(this.negativeCurrency, billingNotification.negativeCurrency) &&
        Objects.equals(this.negativeLimit, billingNotification.negativeLimit) &&
        Objects.equals(this.negativeSoftLimit, billingNotification.negativeSoftLimit) &&
        Objects.equals(this.daysUntilLocked, billingNotification.daysUntilLocked) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(getPayload(), watermark, currency, balance, negativeSinceDate, negativeCurrency, negativeLimit, negativeSoftLimit, daysUntilLocked, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BillingNotification {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    payload: ").append(toIndentedString(getPayload())).append("\n");
    sb.append("    watermark: ").append(toIndentedString(watermark)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("    balance: ").append(toIndentedString(balance)).append("\n");
    sb.append("    negativeSinceDate: ").append(toIndentedString(negativeSinceDate)).append("\n");
    sb.append("    negativeCurrency: ").append(toIndentedString(negativeCurrency)).append("\n");
    sb.append("    negativeLimit: ").append(toIndentedString(negativeLimit)).append("\n");
    sb.append("    negativeSoftLimit: ").append(toIndentedString(negativeSoftLimit)).append("\n");
    sb.append("    daysUntilLocked: ").append(toIndentedString(daysUntilLocked)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "fireDate", "readDate", "acknowledgeDate", "deliveryDate", "message", "reason", "customer", "process", "payload", "eventType", "statusDetail", "notificationType", "isAsync", "processIdentifier", "processType", "watermark", "currency", "balance", "negativeSinceDate", "negativeCurrency", "negativeLimit", "negativeSoftLimit", "daysUntilLocked"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "fireDate", "message", "eventType", "notificationType", "isAsync"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to BillingNotification
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!BillingNotification.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in BillingNotification is not found in the empty JSON string", BillingNotification.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : BillingNotification.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!BillingNotification.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'BillingNotification' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<BillingNotification> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(BillingNotification.class));

       return (TypeAdapter<T>) new TypeAdapter<BillingNotification>() {
           @Override
           public void write(JsonWriter out, BillingNotification value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public BillingNotification read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

