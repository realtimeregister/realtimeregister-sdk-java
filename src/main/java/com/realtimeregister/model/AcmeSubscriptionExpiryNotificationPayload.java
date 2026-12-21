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
import com.realtimeregister.model.AcmeSubscriptionPayload;
import com.realtimeregister.model.NotificationPayload;
import com.realtimeregister.model.Quote;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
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
 * The payload of an AcmeSubscriptionExpiryReportNotification
 */

public class AcmeSubscriptionExpiryNotificationPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_RENEW_SUBSCRIPTIONS = "renewSubscriptions";
  @SerializedName(SERIALIZED_NAME_RENEW_SUBSCRIPTIONS)
  @Nullable
  private List<AcmeSubscriptionPayload> renewSubscriptions;

  static final String SERIALIZED_NAME_RENEW_QUOTES = "renewQuotes";
  @SerializedName(SERIALIZED_NAME_RENEW_QUOTES)
  @Nullable
  private Map<String, Quote> renewQuotes;

  static final String SERIALIZED_NAME_EXPIRE_SUBSCRIPTIONS = "expireSubscriptions";
  @SerializedName(SERIALIZED_NAME_EXPIRE_SUBSCRIPTIONS)
  @Nullable
  private List<AcmeSubscriptionPayload> expireSubscriptions;

  static final String SERIALIZED_NAME_CURRENT_CREDIT = "currentCredit";
  @SerializedName(SERIALIZED_NAME_CURRENT_CREDIT)
  @Nullable
  private Map<String, Long> currentCredit;

  static final String SERIALIZED_NAME_QUOTE_TOTAL = "quoteTotal";
  @SerializedName(SERIALIZED_NAME_QUOTE_TOTAL)
  @Nullable
  private Map<String, Long> quoteTotal;

  public AcmeSubscriptionExpiryNotificationPayload() {
  }

  public AcmeSubscriptionExpiryNotificationPayload renewSubscriptions(@Nullable List<AcmeSubscriptionPayload> renewSubscriptions) {
    this.renewSubscriptions = renewSubscriptions;
    return this;
  }

  public AcmeSubscriptionExpiryNotificationPayload addRenewSubscriptionsItem(AcmeSubscriptionPayload renewSubscriptionsItem) {
    if (this.renewSubscriptions == null) {
      this.renewSubscriptions = new ArrayList<>();
    }
    this.renewSubscriptions.add(renewSubscriptionsItem);
    return this;
  }

  /**
   * The subscriptions that will be renewed automatically
   * @return renewSubscriptions
   */
  @Nullable
  public List<AcmeSubscriptionPayload> getRenewSubscriptions() {
    return renewSubscriptions;
  }

  public void setRenewSubscriptions(@Nullable List<AcmeSubscriptionPayload> renewSubscriptions) {
    this.renewSubscriptions = renewSubscriptions;
  }


  public AcmeSubscriptionExpiryNotificationPayload renewQuotes(@Nullable Map<String, Quote> renewQuotes) {
    this.renewQuotes = renewQuotes;
    return this;
  }

  public AcmeSubscriptionExpiryNotificationPayload putRenewQuotesItem(String key, Quote renewQuotesItem) {
    if (this.renewQuotes == null) {
      this.renewQuotes = new HashMap<>();
    }
    this.renewQuotes.put(key, renewQuotesItem);
    return this;
  }

  /**
   * The renewal quote of each subscription that will be renewed, by subscription ID
   * @return renewQuotes
   */
  @Nullable
  public Map<String, Quote> getRenewQuotes() {
    return renewQuotes;
  }

  public void setRenewQuotes(@Nullable Map<String, Quote> renewQuotes) {
    this.renewQuotes = renewQuotes;
  }


  public AcmeSubscriptionExpiryNotificationPayload expireSubscriptions(@Nullable List<AcmeSubscriptionPayload> expireSubscriptions) {
    this.expireSubscriptions = expireSubscriptions;
    return this;
  }

  public AcmeSubscriptionExpiryNotificationPayload addExpireSubscriptionsItem(AcmeSubscriptionPayload expireSubscriptionsItem) {
    if (this.expireSubscriptions == null) {
      this.expireSubscriptions = new ArrayList<>();
    }
    this.expireSubscriptions.add(expireSubscriptionsItem);
    return this;
  }

  /**
   * The subscriptions that will expire
   * @return expireSubscriptions
   */
  @Nullable
  public List<AcmeSubscriptionPayload> getExpireSubscriptions() {
    return expireSubscriptions;
  }

  public void setExpireSubscriptions(@Nullable List<AcmeSubscriptionPayload> expireSubscriptions) {
    this.expireSubscriptions = expireSubscriptions;
  }


  public AcmeSubscriptionExpiryNotificationPayload currentCredit(@Nullable Map<String, Long> currentCredit) {
    this.currentCredit = currentCredit;
    return this;
  }

  public AcmeSubscriptionExpiryNotificationPayload putCurrentCreditItem(String key, Long currentCreditItem) {
    if (this.currentCredit == null) {
      this.currentCredit = new HashMap<>();
    }
    this.currentCredit.put(key, currentCreditItem);
    return this;
  }

  /**
   * The current balance of each account of the customer, in cents, by currency
   * @return currentCredit
   */
  @Nullable
  public Map<String, Long> getCurrentCredit() {
    return currentCredit;
  }

  public void setCurrentCredit(@Nullable Map<String, Long> currentCredit) {
    this.currentCredit = currentCredit;
  }


  public AcmeSubscriptionExpiryNotificationPayload quoteTotal(@Nullable Map<String, Long> quoteTotal) {
    this.quoteTotal = quoteTotal;
    return this;
  }

  public AcmeSubscriptionExpiryNotificationPayload putQuoteTotalItem(String key, Long quoteTotalItem) {
    if (this.quoteTotal == null) {
      this.quoteTotal = new HashMap<>();
    }
    this.quoteTotal.put(key, quoteTotalItem);
    return this;
  }

  /**
   * The total of the renewal quotes, in cents, by currency
   * @return quoteTotal
   */
  @Nullable
  public Map<String, Long> getQuoteTotal() {
    return quoteTotal;
  }

  public void setQuoteTotal(@Nullable Map<String, Long> quoteTotal) {
    this.quoteTotal = quoteTotal;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AcmeSubscriptionExpiryNotificationPayload acmeSubscriptionExpiryNotificationPayload = (AcmeSubscriptionExpiryNotificationPayload) o;
    return Objects.equals(this.renewSubscriptions, acmeSubscriptionExpiryNotificationPayload.renewSubscriptions) &&
        Objects.equals(this.renewQuotes, acmeSubscriptionExpiryNotificationPayload.renewQuotes) &&
        Objects.equals(this.expireSubscriptions, acmeSubscriptionExpiryNotificationPayload.expireSubscriptions) &&
        Objects.equals(this.currentCredit, acmeSubscriptionExpiryNotificationPayload.currentCredit) &&
        Objects.equals(this.quoteTotal, acmeSubscriptionExpiryNotificationPayload.quoteTotal) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(renewSubscriptions, renewQuotes, expireSubscriptions, currentCredit, quoteTotal, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AcmeSubscriptionExpiryNotificationPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    renewSubscriptions: ").append(toIndentedString(renewSubscriptions)).append("\n");
    sb.append("    renewQuotes: ").append(toIndentedString(renewQuotes)).append("\n");
    sb.append("    expireSubscriptions: ").append(toIndentedString(expireSubscriptions)).append("\n");
    sb.append("    currentCredit: ").append(toIndentedString(currentCredit)).append("\n");
    sb.append("    quoteTotal: ").append(toIndentedString(quoteTotal)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "renewSubscriptions", "renewQuotes", "expireSubscriptions", "currentCredit", "quoteTotal"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to AcmeSubscriptionExpiryNotificationPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!AcmeSubscriptionExpiryNotificationPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in AcmeSubscriptionExpiryNotificationPayload is not found in the empty JSON string", AcmeSubscriptionExpiryNotificationPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (jsonObj.get("renewSubscriptions") != null && !jsonObj.get("renewSubscriptions").isJsonNull()) {
        JsonArray jsonArrayrenewSubscriptions = jsonObj.getAsJsonArray("renewSubscriptions");
        if (jsonArrayrenewSubscriptions != null) {
          // ensure the json data is an array
          if (!jsonObj.get("renewSubscriptions").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `renewSubscriptions` to be an array in the JSON string but got `%s`", jsonObj.get("renewSubscriptions").toString()));
          }

          // validate the optional field `renewSubscriptions` (array)
          for (int i = 0; i < jsonArrayrenewSubscriptions.size(); i++) {
            AcmeSubscriptionPayload.validateJsonElement(jsonArrayrenewSubscriptions.get(i));
          };
        }
      }
      if (jsonObj.get("expireSubscriptions") != null && !jsonObj.get("expireSubscriptions").isJsonNull()) {
        JsonArray jsonArrayexpireSubscriptions = jsonObj.getAsJsonArray("expireSubscriptions");
        if (jsonArrayexpireSubscriptions != null) {
          // ensure the json data is an array
          if (!jsonObj.get("expireSubscriptions").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `expireSubscriptions` to be an array in the JSON string but got `%s`", jsonObj.get("expireSubscriptions").toString()));
          }

          // validate the optional field `expireSubscriptions` (array)
          for (int i = 0; i < jsonArrayexpireSubscriptions.size(); i++) {
            AcmeSubscriptionPayload.validateJsonElement(jsonArrayexpireSubscriptions.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!AcmeSubscriptionExpiryNotificationPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'AcmeSubscriptionExpiryNotificationPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<AcmeSubscriptionExpiryNotificationPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(AcmeSubscriptionExpiryNotificationPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<AcmeSubscriptionExpiryNotificationPayload>() {
           @Override
           public void write(JsonWriter out, AcmeSubscriptionExpiryNotificationPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public AcmeSubscriptionExpiryNotificationPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

