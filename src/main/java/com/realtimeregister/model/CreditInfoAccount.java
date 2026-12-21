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
 * The credit for one currency account
 */

public class CreditInfoAccount {
  static final String SERIALIZED_NAME_CURRENCY = "currency";
  @SerializedName(SERIALIZED_NAME_CURRENCY)
  private String currency;

  static final String SERIALIZED_NAME_BALANCE = "balance";
  @SerializedName(SERIALIZED_NAME_BALANCE)
  private Long balance;

  static final String SERIALIZED_NAME_RESERVATION = "reservation";
  @SerializedName(SERIALIZED_NAME_RESERVATION)
  private Long reservation;

  static final String SERIALIZED_NAME_LOCKED = "locked";
  @SerializedName(SERIALIZED_NAME_LOCKED)
  private Long locked;

  static final String SERIALIZED_NAME_PRIMARY = "primary";
  @SerializedName(SERIALIZED_NAME_PRIMARY)
  @Nullable
  private Boolean primary;

  public CreditInfoAccount() {
  }

  public CreditInfoAccount currency(String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * The currency
   * @return currency
   */
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
  }


  public CreditInfoAccount balance(Long balance) {
    this.balance = balance;
    return this;
  }

  /**
   * The balance in the specified currency account, in cents
   * @return balance
   */
  public Long getBalance() {
    return balance;
  }

  public void setBalance(Long balance) {
    this.balance = balance;
  }


  public CreditInfoAccount reservation(Long reservation) {
    this.reservation = reservation;
    return this;
  }

  /**
   * The reservation in the specified currency account, in cents. This corresponds to funds reserved for in-process transactions
   * @return reservation
   */
  public Long getReservation() {
    return reservation;
  }

  public void setReservation(Long reservation) {
    this.reservation = reservation;
  }


  public CreditInfoAccount locked(Long locked) {
    this.locked = locked;
    return this;
  }

  /**
   * The locked funds in the specified currency, in cents. This will get credited to the customers account when it gets approved by the authorised person
   * @return locked
   */
  public Long getLocked() {
    return locked;
  }

  public void setLocked(Long locked) {
    this.locked = locked;
  }


  public CreditInfoAccount primary(@Nullable Boolean primary) {
    this.primary = primary;
    return this;
  }

  /**
   * Whether this is the primary currency account
   * @return primary
   */
  @Nullable
  public Boolean getPrimary() {
    return primary;
  }

  public void setPrimary(@Nullable Boolean primary) {
    this.primary = primary;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreditInfoAccount creditInfoAccount = (CreditInfoAccount) o;
    return Objects.equals(this.currency, creditInfoAccount.currency) &&
        Objects.equals(this.balance, creditInfoAccount.balance) &&
        Objects.equals(this.reservation, creditInfoAccount.reservation) &&
        Objects.equals(this.locked, creditInfoAccount.locked) &&
        Objects.equals(this.primary, creditInfoAccount.primary);
  }

  @Override
  public int hashCode() {
    return Objects.hash(currency, balance, reservation, locked, primary);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreditInfoAccount {\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("    balance: ").append(toIndentedString(balance)).append("\n");
    sb.append("    reservation: ").append(toIndentedString(reservation)).append("\n");
    sb.append("    locked: ").append(toIndentedString(locked)).append("\n");
    sb.append("    primary: ").append(toIndentedString(primary)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("currency", "balance", "reservation", "locked", "primary"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("currency", "balance", "reservation", "locked"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreditInfoAccount
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreditInfoAccount.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CreditInfoAccount is not found in the empty JSON string", CreditInfoAccount.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreditInfoAccount.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("currency").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `currency` to be a primitive type in the JSON string but got `%s`", jsonObj.get("currency").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreditInfoAccount.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreditInfoAccount' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreditInfoAccount> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreditInfoAccount.class));

       return (TypeAdapter<T>) new TypeAdapter<CreditInfoAccount>() {
           @Override
           public void write(JsonWriter out, CreditInfoAccount value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreditInfoAccount read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

