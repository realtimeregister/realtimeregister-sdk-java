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
 * The command of a billing credit process.
 */

public class CreditPaymentCommand {
  static final String SERIALIZED_NAME_REASON = "reason";
  @SerializedName(SERIALIZED_NAME_REASON)
  private String reason;

  static final String SERIALIZED_NAME_CHARGEBACK = "chargeback";
  @SerializedName(SERIALIZED_NAME_CHARGEBACK)
  @Nullable
  private Boolean chargeback;

  static final String SERIALIZED_NAME_AMOUNT = "amount";
  @SerializedName(SERIALIZED_NAME_AMOUNT)
  @Nullable
  private Long amount;

  static final String SERIALIZED_NAME_COSTS = "costs";
  @SerializedName(SERIALIZED_NAME_COSTS)
  @Nullable
  private Long costs;

  static final String SERIALIZED_NAME_ALLOW_NEGATIVE_BALANCE = "allowNegativeBalance";
  @SerializedName(SERIALIZED_NAME_ALLOW_NEGATIVE_BALANCE)
  @Nullable
  private Boolean allowNegativeBalance;

  public CreditPaymentCommand() {
  }

  public CreditPaymentCommand reason(String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * Get reason
   * @return reason
   */
  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }


  public CreditPaymentCommand chargeback(@Nullable Boolean chargeback) {
    this.chargeback = chargeback;
    return this;
  }

  /**
   * Get chargeback
   * @return chargeback
   */
  @Nullable
  public Boolean getChargeback() {
    return chargeback;
  }

  public void setChargeback(@Nullable Boolean chargeback) {
    this.chargeback = chargeback;
  }


  public CreditPaymentCommand amount(@Nullable Long amount) {
    this.amount = amount;
    return this;
  }

  /**
   * The amount to credit, in cents
   * @return amount
   */
  @Nullable
  public Long getAmount() {
    return amount;
  }

  public void setAmount(@Nullable Long amount) {
    this.amount = amount;
  }


  public CreditPaymentCommand costs(@Nullable Long costs) {
    this.costs = costs;
    return this;
  }

  /**
   * The costs of the credit, in cents
   * @return costs
   */
  @Nullable
  public Long getCosts() {
    return costs;
  }

  public void setCosts(@Nullable Long costs) {
    this.costs = costs;
  }


  public CreditPaymentCommand allowNegativeBalance(@Nullable Boolean allowNegativeBalance) {
    this.allowNegativeBalance = allowNegativeBalance;
    return this;
  }

  /**
   * Get allowNegativeBalance
   * @return allowNegativeBalance
   */
  @Nullable
  public Boolean getAllowNegativeBalance() {
    return allowNegativeBalance;
  }

  public void setAllowNegativeBalance(@Nullable Boolean allowNegativeBalance) {
    this.allowNegativeBalance = allowNegativeBalance;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreditPaymentCommand creditPaymentCommand = (CreditPaymentCommand) o;
    return Objects.equals(this.reason, creditPaymentCommand.reason) &&
        Objects.equals(this.chargeback, creditPaymentCommand.chargeback) &&
        Objects.equals(this.amount, creditPaymentCommand.amount) &&
        Objects.equals(this.costs, creditPaymentCommand.costs) &&
        Objects.equals(this.allowNegativeBalance, creditPaymentCommand.allowNegativeBalance);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reason, chargeback, amount, costs, allowNegativeBalance);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreditPaymentCommand {\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    chargeback: ").append(toIndentedString(chargeback)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    costs: ").append(toIndentedString(costs)).append("\n");
    sb.append("    allowNegativeBalance: ").append(toIndentedString(allowNegativeBalance)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("reason", "chargeback", "amount", "costs", "allowNegativeBalance"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("reason"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreditPaymentCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreditPaymentCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CreditPaymentCommand is not found in the empty JSON string", CreditPaymentCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreditPaymentCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("reason").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `reason` to be a primitive type in the JSON string but got `%s`", jsonObj.get("reason").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreditPaymentCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreditPaymentCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreditPaymentCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreditPaymentCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<CreditPaymentCommand>() {
           @Override
           public void write(JsonWriter out, CreditPaymentCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreditPaymentCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

