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
 * The balance of a registry account
 */

public class BalanceEntry {
  static final String SERIALIZED_NAME_LOGIN_NAME = "loginName";
  @SerializedName(SERIALIZED_NAME_LOGIN_NAME)
  @Nullable
  private String loginName;

  static final String SERIALIZED_NAME_PROVIDER = "provider";
  @SerializedName(SERIALIZED_NAME_PROVIDER)
  @Nullable
  private String provider;

  static final String SERIALIZED_NAME_CURRENCY = "currency";
  @SerializedName(SERIALIZED_NAME_CURRENCY)
  @Nullable
  private String currency;

  static final String SERIALIZED_NAME_CURRENT_BALANCE = "currentBalance";
  @SerializedName(SERIALIZED_NAME_CURRENT_BALANCE)
  @Nullable
  private Long currentBalance;

  public BalanceEntry() {
  }

  public BalanceEntry loginName(@Nullable String loginName) {
    this.loginName = loginName;
    return this;
  }

  /**
   * The login name of the registry account
   * @return loginName
   */
  @Nullable
  public String getLoginName() {
    return loginName;
  }

  public void setLoginName(@Nullable String loginName) {
    this.loginName = loginName;
  }


  public BalanceEntry provider(@Nullable String provider) {
    this.provider = provider;
    return this;
  }

  /**
   * The provider of the registry account
   * @return provider
   */
  @Nullable
  public String getProvider() {
    return provider;
  }

  public void setProvider(@Nullable String provider) {
    this.provider = provider;
  }


  public BalanceEntry currency(@Nullable String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * The currency of the balance
   * @return currency
   */
  @Nullable
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(@Nullable String currency) {
    this.currency = currency;
  }


  public BalanceEntry currentBalance(@Nullable Long currentBalance) {
    this.currentBalance = currentBalance;
    return this;
  }

  /**
   * The current balance, in cents
   * @return currentBalance
   */
  @Nullable
  public Long getCurrentBalance() {
    return currentBalance;
  }

  public void setCurrentBalance(@Nullable Long currentBalance) {
    this.currentBalance = currentBalance;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BalanceEntry balanceEntry = (BalanceEntry) o;
    return Objects.equals(this.loginName, balanceEntry.loginName) &&
        Objects.equals(this.provider, balanceEntry.provider) &&
        Objects.equals(this.currency, balanceEntry.currency) &&
        Objects.equals(this.currentBalance, balanceEntry.currentBalance);
  }

  @Override
  public int hashCode() {
    return Objects.hash(loginName, provider, currency, currentBalance);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BalanceEntry {\n");
    sb.append("    loginName: ").append(toIndentedString(loginName)).append("\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("    currentBalance: ").append(toIndentedString(currentBalance)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("loginName", "provider", "currency", "currentBalance"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to BalanceEntry
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!BalanceEntry.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in BalanceEntry is not found in the empty JSON string", BalanceEntry.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("loginName") != null && !jsonObj.get("loginName").isJsonNull()) && !jsonObj.get("loginName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `loginName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("loginName").toString()));
      }
      if ((jsonObj.get("provider") != null && !jsonObj.get("provider").isJsonNull()) && !jsonObj.get("provider").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `provider` to be a primitive type in the JSON string but got `%s`", jsonObj.get("provider").toString()));
      }
      if ((jsonObj.get("currency") != null && !jsonObj.get("currency").isJsonNull()) && !jsonObj.get("currency").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `currency` to be a primitive type in the JSON string but got `%s`", jsonObj.get("currency").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!BalanceEntry.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'BalanceEntry' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<BalanceEntry> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(BalanceEntry.class));

       return (TypeAdapter<T>) new TypeAdapter<BalanceEntry>() {
           @Override
           public void write(JsonWriter out, BalanceEntry value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public BalanceEntry read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

