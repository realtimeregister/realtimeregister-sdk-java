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
 * Response of a domain availability check.
 */

public class CheckDomainResponse {
  static final String SERIALIZED_NAME_AVAILABLE = "available";
  @SerializedName(SERIALIZED_NAME_AVAILABLE)
  private Boolean available;

  static final String SERIALIZED_NAME_REASON = "reason";
  @SerializedName(SERIALIZED_NAME_REASON)
  @Nullable
  private String reason;

  static final String SERIALIZED_NAME_PREMIUM = "premium";
  @SerializedName(SERIALIZED_NAME_PREMIUM)
  @Nullable
  private Boolean premium;

  static final String SERIALIZED_NAME_PRICE = "price";
  @SerializedName(SERIALIZED_NAME_PRICE)
  @Nullable
  private Long price;

  static final String SERIALIZED_NAME_RENEW_PRICE = "renewPrice";
  @SerializedName(SERIALIZED_NAME_RENEW_PRICE)
  @Nullable
  private Long renewPrice;

  static final String SERIALIZED_NAME_CURRENCY = "currency";
  @SerializedName(SERIALIZED_NAME_CURRENCY)
  @Nullable
  private String currency;

  public CheckDomainResponse() {
  }

  public CheckDomainResponse available(Boolean available) {
    this.available = available;
    return this;
  }

  /**
   * Indicates whether the domain name is available
   * @return available
   */
  public Boolean getAvailable() {
    return available;
  }

  public void setAvailable(Boolean available) {
    this.available = available;
  }


  public CheckDomainResponse reason(@Nullable String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * If not available, the reason why the domain name is not available
   * @return reason
   */
  @Nullable
  public String getReason() {
    return reason;
  }

  public void setReason(@Nullable String reason) {
    this.reason = reason;
  }


  public CheckDomainResponse premium(@Nullable Boolean premium) {
    this.premium = premium;
    return this;
  }

  /**
   * Indicates whether the domain name is premium
   * @return premium
   */
  @Nullable
  public Boolean getPremium() {
    return premium;
  }

  public void setPremium(@Nullable Boolean premium) {
    this.premium = premium;
  }


  public CheckDomainResponse price(@Nullable Long price) {
    this.price = price;
    return this;
  }

  /**
   * The price for the action (if available create otherwise transfer) for the premium domain, in cents
   * @return price
   */
  @Nullable
  public Long getPrice() {
    return price;
  }

  public void setPrice(@Nullable Long price) {
    this.price = price;
  }


  public CheckDomainResponse renewPrice(@Nullable Long renewPrice) {
    this.renewPrice = renewPrice;
    return this;
  }

  /**
   * The price for the action renew for the premium domain, in cents
   * @return renewPrice
   */
  @Nullable
  public Long getRenewPrice() {
    return renewPrice;
  }

  public void setRenewPrice(@Nullable Long renewPrice) {
    this.renewPrice = renewPrice;
  }


  public CheckDomainResponse currency(@Nullable String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * The currency for the action for the premium domain
   * @return currency
   */
  @Nullable
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(@Nullable String currency) {
    this.currency = currency;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CheckDomainResponse checkDomainResponse = (CheckDomainResponse) o;
    return Objects.equals(this.available, checkDomainResponse.available) &&
        Objects.equals(this.reason, checkDomainResponse.reason) &&
        Objects.equals(this.premium, checkDomainResponse.premium) &&
        Objects.equals(this.price, checkDomainResponse.price) &&
        Objects.equals(this.renewPrice, checkDomainResponse.renewPrice) &&
        Objects.equals(this.currency, checkDomainResponse.currency);
  }

  @Override
  public int hashCode() {
    return Objects.hash(available, reason, premium, price, renewPrice, currency);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CheckDomainResponse {\n");
    sb.append("    available: ").append(toIndentedString(available)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    premium: ").append(toIndentedString(premium)).append("\n");
    sb.append("    price: ").append(toIndentedString(price)).append("\n");
    sb.append("    renewPrice: ").append(toIndentedString(renewPrice)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("available", "reason", "premium", "price", "renewPrice", "currency"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("available"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CheckDomainResponse
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CheckDomainResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CheckDomainResponse is not found in the empty JSON string", CheckDomainResponse.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CheckDomainResponse.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("reason") != null && !jsonObj.get("reason").isJsonNull()) && !jsonObj.get("reason").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `reason` to be a primitive type in the JSON string but got `%s`", jsonObj.get("reason").toString()));
      }
      if ((jsonObj.get("currency") != null && !jsonObj.get("currency").isJsonNull()) && !jsonObj.get("currency").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `currency` to be a primitive type in the JSON string but got `%s`", jsonObj.get("currency").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CheckDomainResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CheckDomainResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CheckDomainResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CheckDomainResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<CheckDomainResponse>() {
           @Override
           public void write(JsonWriter out, CheckDomainResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CheckDomainResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

