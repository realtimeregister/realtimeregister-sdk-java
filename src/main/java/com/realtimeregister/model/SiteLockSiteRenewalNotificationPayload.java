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
import com.realtimeregister.model.Quote;
import com.realtimeregister.model.SiteLockSitePayload;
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
 * The payload of a SiteLockSiteRenewalReportNotification
 */

public class SiteLockSiteRenewalNotificationPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_RENEW_SITES = "renewSites";
  @SerializedName(SERIALIZED_NAME_RENEW_SITES)
  @Nullable
  private Map<String, SiteLockSitePayload> renewSites;

  static final String SERIALIZED_NAME_RENEW_QUOTES = "renewQuotes";
  @SerializedName(SERIALIZED_NAME_RENEW_QUOTES)
  @Nullable
  private Map<String, Quote> renewQuotes;

  static final String SERIALIZED_NAME_CURRENT_CREDIT = "currentCredit";
  @SerializedName(SERIALIZED_NAME_CURRENT_CREDIT)
  @Nullable
  private Map<String, Long> currentCredit;

  static final String SERIALIZED_NAME_QUOTE_TOTAL = "quoteTotal";
  @SerializedName(SERIALIZED_NAME_QUOTE_TOTAL)
  @Nullable
  private Map<String, Long> quoteTotal;

  public SiteLockSiteRenewalNotificationPayload() {
  }

  public SiteLockSiteRenewalNotificationPayload renewSites(@Nullable Map<String, SiteLockSitePayload> renewSites) {
    this.renewSites = renewSites;
    return this;
  }

  public SiteLockSiteRenewalNotificationPayload putRenewSitesItem(String key, SiteLockSitePayload renewSitesItem) {
    if (this.renewSites == null) {
      this.renewSites = new HashMap<>();
    }
    this.renewSites.put(key, renewSitesItem);
    return this;
  }

  /**
   * The sites that will be renewed, by domain name
   * @return renewSites
   */
  @Nullable
  public Map<String, SiteLockSitePayload> getRenewSites() {
    return renewSites;
  }

  public void setRenewSites(@Nullable Map<String, SiteLockSitePayload> renewSites) {
    this.renewSites = renewSites;
  }


  public SiteLockSiteRenewalNotificationPayload renewQuotes(@Nullable Map<String, Quote> renewQuotes) {
    this.renewQuotes = renewQuotes;
    return this;
  }

  public SiteLockSiteRenewalNotificationPayload putRenewQuotesItem(String key, Quote renewQuotesItem) {
    if (this.renewQuotes == null) {
      this.renewQuotes = new HashMap<>();
    }
    this.renewQuotes.put(key, renewQuotesItem);
    return this;
  }

  /**
   * The renewal quote of each site that will be renewed, by domain name
   * @return renewQuotes
   */
  @Nullable
  public Map<String, Quote> getRenewQuotes() {
    return renewQuotes;
  }

  public void setRenewQuotes(@Nullable Map<String, Quote> renewQuotes) {
    this.renewQuotes = renewQuotes;
  }


  public SiteLockSiteRenewalNotificationPayload currentCredit(@Nullable Map<String, Long> currentCredit) {
    this.currentCredit = currentCredit;
    return this;
  }

  public SiteLockSiteRenewalNotificationPayload putCurrentCreditItem(String key, Long currentCreditItem) {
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


  public SiteLockSiteRenewalNotificationPayload quoteTotal(@Nullable Map<String, Long> quoteTotal) {
    this.quoteTotal = quoteTotal;
    return this;
  }

  public SiteLockSiteRenewalNotificationPayload putQuoteTotalItem(String key, Long quoteTotalItem) {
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
    SiteLockSiteRenewalNotificationPayload siteLockSiteRenewalNotificationPayload = (SiteLockSiteRenewalNotificationPayload) o;
    return Objects.equals(this.renewSites, siteLockSiteRenewalNotificationPayload.renewSites) &&
        Objects.equals(this.renewQuotes, siteLockSiteRenewalNotificationPayload.renewQuotes) &&
        Objects.equals(this.currentCredit, siteLockSiteRenewalNotificationPayload.currentCredit) &&
        Objects.equals(this.quoteTotal, siteLockSiteRenewalNotificationPayload.quoteTotal) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(renewSites, renewQuotes, currentCredit, quoteTotal, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SiteLockSiteRenewalNotificationPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    renewSites: ").append(toIndentedString(renewSites)).append("\n");
    sb.append("    renewQuotes: ").append(toIndentedString(renewQuotes)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "renewSites", "renewQuotes", "currentCredit", "quoteTotal"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SiteLockSiteRenewalNotificationPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SiteLockSiteRenewalNotificationPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SiteLockSiteRenewalNotificationPayload is not found in the empty JSON string", SiteLockSiteRenewalNotificationPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SiteLockSiteRenewalNotificationPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SiteLockSiteRenewalNotificationPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SiteLockSiteRenewalNotificationPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SiteLockSiteRenewalNotificationPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<SiteLockSiteRenewalNotificationPayload>() {
           @Override
           public void write(JsonWriter out, SiteLockSiteRenewalNotificationPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SiteLockSiteRenewalNotificationPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

