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
import com.realtimeregister.model.NotificationPayload;
import com.realtimeregister.model.Quote;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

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
 * The payload of a DomainExpiryReportNotification
 */

public class DomainExpiryNotificationPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_RENEW_DOMAINS = "renewDomains";
  @SerializedName(SERIALIZED_NAME_RENEW_DOMAINS)
  @Nullable
  private Map<String, OffsetDateTime> renewDomains;

  static final String SERIALIZED_NAME_RENEW_QUOTES = "renewQuotes";
  @SerializedName(SERIALIZED_NAME_RENEW_QUOTES)
  @Nullable
  private Map<String, Quote> renewQuotes;

  static final String SERIALIZED_NAME_EXPIRE_DOMAINS = "expireDomains";
  @SerializedName(SERIALIZED_NAME_EXPIRE_DOMAINS)
  @Nullable
  private Map<String, OffsetDateTime> expireDomains;

  static final String SERIALIZED_NAME_RENEWAL_WINDOWS = "renewalWindows";
  @SerializedName(SERIALIZED_NAME_RENEWAL_WINDOWS)
  @Nullable
  private Map<String, OffsetDateTime> renewalWindows;

  static final String SERIALIZED_NAME_PREMIUM_DOMAINS = "premiumDomains";
  @SerializedName(SERIALIZED_NAME_PREMIUM_DOMAINS)
  @Nullable
  private Set<String> premiumDomains;

  static final String SERIALIZED_NAME_CURRENT_CREDIT = "currentCredit";
  @SerializedName(SERIALIZED_NAME_CURRENT_CREDIT)
  @Nullable
  private Map<String, Long> currentCredit;

  static final String SERIALIZED_NAME_ESTIMATED_CREDIT = "estimatedCredit";
  @SerializedName(SERIALIZED_NAME_ESTIMATED_CREDIT)
  @Nullable
  private Map<String, Long> estimatedCredit;

  static final String SERIALIZED_NAME_TOTAL_IN_PRIMARY_CURRENCY = "totalInPrimaryCurrency";
  @SerializedName(SERIALIZED_NAME_TOTAL_IN_PRIMARY_CURRENCY)
  @Nullable
  private Map<String, Long> totalInPrimaryCurrency;

  static final String SERIALIZED_NAME_CREDIT_CRITICAL = "creditCritical";
  @SerializedName(SERIALIZED_NAME_CREDIT_CRITICAL)
  @Nullable
  private Boolean creditCritical;

  static final String SERIALIZED_NAME_QUOTE_TOTAL = "quoteTotal";
  @SerializedName(SERIALIZED_NAME_QUOTE_TOTAL)
  @Nullable
  private Map<String, Long> quoteTotal;

  public DomainExpiryNotificationPayload() {
  }

  public DomainExpiryNotificationPayload renewDomains(@Nullable Map<String, OffsetDateTime> renewDomains) {
    this.renewDomains = renewDomains;
    return this;
  }

  public DomainExpiryNotificationPayload putRenewDomainsItem(String key, OffsetDateTime renewDomainsItem) {
    if (this.renewDomains == null) {
      this.renewDomains = new HashMap<>();
    }
    this.renewDomains.put(key, renewDomainsItem);
    return this;
  }

  /**
   * The domains that will be renewed automatically: their expiry date, by domain name
   * @return renewDomains
   */
  @Nullable
  public Map<String, OffsetDateTime> getRenewDomains() {
    return renewDomains;
  }

  public void setRenewDomains(@Nullable Map<String, OffsetDateTime> renewDomains) {
    this.renewDomains = renewDomains;
  }


  public DomainExpiryNotificationPayload renewQuotes(@Nullable Map<String, Quote> renewQuotes) {
    this.renewQuotes = renewQuotes;
    return this;
  }

  public DomainExpiryNotificationPayload putRenewQuotesItem(String key, Quote renewQuotesItem) {
    if (this.renewQuotes == null) {
      this.renewQuotes = new HashMap<>();
    }
    this.renewQuotes.put(key, renewQuotesItem);
    return this;
  }

  /**
   * The renewal quote of each domain that will be renewed, by domain name
   * @return renewQuotes
   */
  @Nullable
  public Map<String, Quote> getRenewQuotes() {
    return renewQuotes;
  }

  public void setRenewQuotes(@Nullable Map<String, Quote> renewQuotes) {
    this.renewQuotes = renewQuotes;
  }


  public DomainExpiryNotificationPayload expireDomains(@Nullable Map<String, OffsetDateTime> expireDomains) {
    this.expireDomains = expireDomains;
    return this;
  }

  public DomainExpiryNotificationPayload putExpireDomainsItem(String key, OffsetDateTime expireDomainsItem) {
    if (this.expireDomains == null) {
      this.expireDomains = new HashMap<>();
    }
    this.expireDomains.put(key, expireDomainsItem);
    return this;
  }

  /**
   * The domains that will expire: their expiry date, by domain name
   * @return expireDomains
   */
  @Nullable
  public Map<String, OffsetDateTime> getExpireDomains() {
    return expireDomains;
  }

  public void setExpireDomains(@Nullable Map<String, OffsetDateTime> expireDomains) {
    this.expireDomains = expireDomains;
  }


  public DomainExpiryNotificationPayload renewalWindows(@Nullable Map<String, OffsetDateTime> renewalWindows) {
    this.renewalWindows = renewalWindows;
    return this;
  }

  public DomainExpiryNotificationPayload putRenewalWindowsItem(String key, OffsetDateTime renewalWindowsItem) {
    if (this.renewalWindows == null) {
      this.renewalWindows = new HashMap<>();
    }
    this.renewalWindows.put(key, renewalWindowsItem);
    return this;
  }

  /**
   * The date before which each domain that will expire has to be renewed (its expiry date minus the expiry date offset of its registry), by domain name
   * @return renewalWindows
   */
  @Nullable
  public Map<String, OffsetDateTime> getRenewalWindows() {
    return renewalWindows;
  }

  public void setRenewalWindows(@Nullable Map<String, OffsetDateTime> renewalWindows) {
    this.renewalWindows = renewalWindows;
  }


  public DomainExpiryNotificationPayload premiumDomains(@Nullable Set<String> premiumDomains) {
    this.premiumDomains = premiumDomains;
    return this;
  }

  public DomainExpiryNotificationPayload addPremiumDomainsItem(String premiumDomainsItem) {
    if (this.premiumDomains == null) {
      this.premiumDomains = new LinkedHashSet<>();
    }
    this.premiumDomains.add(premiumDomainsItem);
    return this;
  }

  /**
   * The premium domains in the report
   * @return premiumDomains
   */
  @Nullable
  public Set<String> getPremiumDomains() {
    return premiumDomains;
  }

  public void setPremiumDomains(@Nullable Set<String> premiumDomains) {
    this.premiumDomains = premiumDomains;
  }


  public DomainExpiryNotificationPayload currentCredit(@Nullable Map<String, Long> currentCredit) {
    this.currentCredit = currentCredit;
    return this;
  }

  public DomainExpiryNotificationPayload putCurrentCreditItem(String key, Long currentCreditItem) {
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


  public DomainExpiryNotificationPayload estimatedCredit(@Nullable Map<String, Long> estimatedCredit) {
    this.estimatedCredit = estimatedCredit;
    return this;
  }

  public DomainExpiryNotificationPayload putEstimatedCreditItem(String key, Long estimatedCreditItem) {
    if (this.estimatedCredit == null) {
      this.estimatedCredit = new HashMap<>();
    }
    this.estimatedCredit.put(key, estimatedCreditItem);
    return this;
  }

  /**
   * The estimated balance of each account of the customer at the end of the reporting period, in cents, by currency
   * @return estimatedCredit
   */
  @Nullable
  public Map<String, Long> getEstimatedCredit() {
    return estimatedCredit;
  }

  public void setEstimatedCredit(@Nullable Map<String, Long> estimatedCredit) {
    this.estimatedCredit = estimatedCredit;
  }


  public DomainExpiryNotificationPayload totalInPrimaryCurrency(@Nullable Map<String, Long> totalInPrimaryCurrency) {
    this.totalInPrimaryCurrency = totalInPrimaryCurrency;
    return this;
  }

  public DomainExpiryNotificationPayload putTotalInPrimaryCurrencyItem(String key, Long totalInPrimaryCurrencyItem) {
    if (this.totalInPrimaryCurrency == null) {
      this.totalInPrimaryCurrency = new HashMap<>();
    }
    this.totalInPrimaryCurrency.put(key, totalInPrimaryCurrencyItem);
    return this;
  }

  /**
   * The total of the renewal quotes in the primary currency of the customer: a single entry, the amount in cents by currency. Null when the customer has no primary currency.
   * @return totalInPrimaryCurrency
   */
  @Nullable
  public Map<String, Long> getTotalInPrimaryCurrency() {
    return totalInPrimaryCurrency;
  }

  public void setTotalInPrimaryCurrency(@Nullable Map<String, Long> totalInPrimaryCurrency) {
    this.totalInPrimaryCurrency = totalInPrimaryCurrency;
  }


  public DomainExpiryNotificationPayload creditCritical(@Nullable Boolean creditCritical) {
    this.creditCritical = creditCritical;
    return this;
  }

  /**
   * Whether the estimated balance is too low to cover the renewals
   * @return creditCritical
   */
  @Nullable
  public Boolean getCreditCritical() {
    return creditCritical;
  }

  public void setCreditCritical(@Nullable Boolean creditCritical) {
    this.creditCritical = creditCritical;
  }


  public DomainExpiryNotificationPayload quoteTotal(@Nullable Map<String, Long> quoteTotal) {
    this.quoteTotal = quoteTotal;
    return this;
  }

  public DomainExpiryNotificationPayload putQuoteTotalItem(String key, Long quoteTotalItem) {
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
    DomainExpiryNotificationPayload domainExpiryNotificationPayload = (DomainExpiryNotificationPayload) o;
    return Objects.equals(this.renewDomains, domainExpiryNotificationPayload.renewDomains) &&
        Objects.equals(this.renewQuotes, domainExpiryNotificationPayload.renewQuotes) &&
        Objects.equals(this.expireDomains, domainExpiryNotificationPayload.expireDomains) &&
        Objects.equals(this.renewalWindows, domainExpiryNotificationPayload.renewalWindows) &&
        Objects.equals(this.premiumDomains, domainExpiryNotificationPayload.premiumDomains) &&
        Objects.equals(this.currentCredit, domainExpiryNotificationPayload.currentCredit) &&
        Objects.equals(this.estimatedCredit, domainExpiryNotificationPayload.estimatedCredit) &&
        Objects.equals(this.totalInPrimaryCurrency, domainExpiryNotificationPayload.totalInPrimaryCurrency) &&
        Objects.equals(this.creditCritical, domainExpiryNotificationPayload.creditCritical) &&
        Objects.equals(this.quoteTotal, domainExpiryNotificationPayload.quoteTotal) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(renewDomains, renewQuotes, expireDomains, renewalWindows, premiumDomains, currentCredit, estimatedCredit, totalInPrimaryCurrency, creditCritical, quoteTotal, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DomainExpiryNotificationPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    renewDomains: ").append(toIndentedString(renewDomains)).append("\n");
    sb.append("    renewQuotes: ").append(toIndentedString(renewQuotes)).append("\n");
    sb.append("    expireDomains: ").append(toIndentedString(expireDomains)).append("\n");
    sb.append("    renewalWindows: ").append(toIndentedString(renewalWindows)).append("\n");
    sb.append("    premiumDomains: ").append(toIndentedString(premiumDomains)).append("\n");
    sb.append("    currentCredit: ").append(toIndentedString(currentCredit)).append("\n");
    sb.append("    estimatedCredit: ").append(toIndentedString(estimatedCredit)).append("\n");
    sb.append("    totalInPrimaryCurrency: ").append(toIndentedString(totalInPrimaryCurrency)).append("\n");
    sb.append("    creditCritical: ").append(toIndentedString(creditCritical)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "renewDomains", "renewQuotes", "expireDomains", "renewalWindows", "premiumDomains", "currentCredit", "estimatedCredit", "totalInPrimaryCurrency", "creditCritical", "quoteTotal"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DomainExpiryNotificationPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DomainExpiryNotificationPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DomainExpiryNotificationPayload is not found in the empty JSON string", DomainExpiryNotificationPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the optional json data is an array if present
      if (jsonObj.get("premiumDomains") != null && !jsonObj.get("premiumDomains").isJsonNull() && !jsonObj.get("premiumDomains").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `premiumDomains` to be an array in the JSON string but got `%s`", jsonObj.get("premiumDomains").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DomainExpiryNotificationPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DomainExpiryNotificationPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DomainExpiryNotificationPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DomainExpiryNotificationPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<DomainExpiryNotificationPayload>() {
           @Override
           public void write(JsonWriter out, DomainExpiryNotificationPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DomainExpiryNotificationPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

