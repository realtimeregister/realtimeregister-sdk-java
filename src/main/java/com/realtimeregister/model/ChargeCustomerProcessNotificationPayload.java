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
import com.realtimeregister.model.QuoteBillable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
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
 * The payload of a generic Notification with eventType ChargeCustomerEvent
 */

public class ChargeCustomerProcessNotificationPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_CURRENCY = "currency";
  @SerializedName(SERIALIZED_NAME_CURRENCY)
  @Nullable
  private String currency;

  static final String SERIALIZED_NAME_BILLABLES = "billables";
  @SerializedName(SERIALIZED_NAME_BILLABLES)
  @Nullable
  private List<QuoteBillable> billables;

  static final String SERIALIZED_NAME_NEGATIVE_CURRENCIES = "negativeCurrencies";
  @SerializedName(SERIALIZED_NAME_NEGATIVE_CURRENCIES)
  @Nullable
  private Set<String> negativeCurrencies;

  static final String SERIALIZED_NAME_TOTAL = "total";
  @SerializedName(SERIALIZED_NAME_TOTAL)
  @Nullable
  private Long total;

  static final String SERIALIZED_NAME_ACCOUNT_NEGATIVE_AFTER_CHARGE = "accountNegativeAfterCharge";
  @SerializedName(SERIALIZED_NAME_ACCOUNT_NEGATIVE_AFTER_CHARGE)
  @Nullable
  private Boolean accountNegativeAfterCharge;

  public ChargeCustomerProcessNotificationPayload() {
  }

  public ChargeCustomerProcessNotificationPayload currency(@Nullable String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * The currency of the charge
   * @return currency
   */
  @Nullable
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(@Nullable String currency) {
    this.currency = currency;
  }


  public ChargeCustomerProcessNotificationPayload billables(@Nullable List<QuoteBillable> billables) {
    this.billables = billables;
    return this;
  }

  public ChargeCustomerProcessNotificationPayload addBillablesItem(QuoteBillable billablesItem) {
    if (this.billables == null) {
      this.billables = new ArrayList<>();
    }
    this.billables.add(billablesItem);
    return this;
  }

  /**
   * The billables charged
   * @return billables
   */
  @Nullable
  public List<QuoteBillable> getBillables() {
    return billables;
  }

  public void setBillables(@Nullable List<QuoteBillable> billables) {
    this.billables = billables;
  }


  public ChargeCustomerProcessNotificationPayload negativeCurrencies(@Nullable Set<String> negativeCurrencies) {
    this.negativeCurrencies = negativeCurrencies;
    return this;
  }

  public ChargeCustomerProcessNotificationPayload addNegativeCurrenciesItem(String negativeCurrenciesItem) {
    if (this.negativeCurrencies == null) {
      this.negativeCurrencies = new LinkedHashSet<>();
    }
    this.negativeCurrencies.add(negativeCurrenciesItem);
    return this;
  }

  /**
   * The currencies of the accounts that have a negative balance after the charge
   * @return negativeCurrencies
   */
  @Nullable
  public Set<String> getNegativeCurrencies() {
    return negativeCurrencies;
  }

  public void setNegativeCurrencies(@Nullable Set<String> negativeCurrencies) {
    this.negativeCurrencies = negativeCurrencies;
  }


  public ChargeCustomerProcessNotificationPayload total(@Nullable Long total) {
    this.total = total;
    return this;
  }

  /**
   * The total of the charge, in cents
   * @return total
   */
  @Nullable
  public Long getTotal() {
    return total;
  }

  public void setTotal(@Nullable Long total) {
    this.total = total;
  }


  public ChargeCustomerProcessNotificationPayload accountNegativeAfterCharge(@Nullable Boolean accountNegativeAfterCharge) {
    this.accountNegativeAfterCharge = accountNegativeAfterCharge;
    return this;
  }

  /**
   * Whether an account has a negative balance after the charge
   * @return accountNegativeAfterCharge
   */
  @Nullable
  public Boolean getAccountNegativeAfterCharge() {
    return accountNegativeAfterCharge;
  }

  public void setAccountNegativeAfterCharge(@Nullable Boolean accountNegativeAfterCharge) {
    this.accountNegativeAfterCharge = accountNegativeAfterCharge;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ChargeCustomerProcessNotificationPayload chargeCustomerProcessNotificationPayload = (ChargeCustomerProcessNotificationPayload) o;
    return Objects.equals(this.currency, chargeCustomerProcessNotificationPayload.currency) &&
        Objects.equals(this.billables, chargeCustomerProcessNotificationPayload.billables) &&
        Objects.equals(this.negativeCurrencies, chargeCustomerProcessNotificationPayload.negativeCurrencies) &&
        Objects.equals(this.total, chargeCustomerProcessNotificationPayload.total) &&
        Objects.equals(this.accountNegativeAfterCharge, chargeCustomerProcessNotificationPayload.accountNegativeAfterCharge) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(currency, billables, negativeCurrencies, total, accountNegativeAfterCharge, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ChargeCustomerProcessNotificationPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("    billables: ").append(toIndentedString(billables)).append("\n");
    sb.append("    negativeCurrencies: ").append(toIndentedString(negativeCurrencies)).append("\n");
    sb.append("    total: ").append(toIndentedString(total)).append("\n");
    sb.append("    accountNegativeAfterCharge: ").append(toIndentedString(accountNegativeAfterCharge)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "currency", "billables", "negativeCurrencies", "total", "accountNegativeAfterCharge"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ChargeCustomerProcessNotificationPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ChargeCustomerProcessNotificationPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ChargeCustomerProcessNotificationPayload is not found in the empty JSON string", ChargeCustomerProcessNotificationPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("currency") != null && !jsonObj.get("currency").isJsonNull()) && !jsonObj.get("currency").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `currency` to be a primitive type in the JSON string but got `%s`", jsonObj.get("currency").toString()));
      }
      if (jsonObj.get("billables") != null && !jsonObj.get("billables").isJsonNull()) {
        JsonArray jsonArraybillables = jsonObj.getAsJsonArray("billables");
        if (jsonArraybillables != null) {
          // ensure the json data is an array
          if (!jsonObj.get("billables").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `billables` to be an array in the JSON string but got `%s`", jsonObj.get("billables").toString()));
          }

          // validate the optional field `billables` (array)
          for (int i = 0; i < jsonArraybillables.size(); i++) {
            QuoteBillable.validateJsonElement(jsonArraybillables.get(i));
          };
        }
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("negativeCurrencies") != null && !jsonObj.get("negativeCurrencies").isJsonNull() && !jsonObj.get("negativeCurrencies").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `negativeCurrencies` to be an array in the JSON string but got `%s`", jsonObj.get("negativeCurrencies").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ChargeCustomerProcessNotificationPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ChargeCustomerProcessNotificationPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ChargeCustomerProcessNotificationPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ChargeCustomerProcessNotificationPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<ChargeCustomerProcessNotificationPayload>() {
           @Override
           public void write(JsonWriter out, ChargeCustomerProcessNotificationPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ChargeCustomerProcessNotificationPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

