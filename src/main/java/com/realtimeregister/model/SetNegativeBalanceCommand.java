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
import java.math.BigDecimal;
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
 * The command of a billing negativeBalance process.
 */

public class SetNegativeBalanceCommand {
  static final String SERIALIZED_NAME_MINIMUM_MARKUP = "minimumMarkup";
  @SerializedName(SERIALIZED_NAME_MINIMUM_MARKUP)
  private Long minimumMarkup;

  static final String SERIALIZED_NAME_LIMIT = "limit";
  @SerializedName(SERIALIZED_NAME_LIMIT)
  private Long limit;

  static final String SERIALIZED_NAME_SOFT_LIMIT = "softLimit";
  @SerializedName(SERIALIZED_NAME_SOFT_LIMIT)
  private Long softLimit;

  static final String SERIALIZED_NAME_ACCOUNT_LOCK = "accountLock";
  @SerializedName(SERIALIZED_NAME_ACCOUNT_LOCK)
  private Integer accountLock;

  static final String SERIALIZED_NAME_CURRENCY = "currency";
  @SerializedName(SERIALIZED_NAME_CURRENCY)
  private String currency;

  static final String SERIALIZED_NAME_MARKUP = "markup";
  @SerializedName(SERIALIZED_NAME_MARKUP)
  private Map<String, BigDecimal> markup;

  public SetNegativeBalanceCommand() {
  }

  public SetNegativeBalanceCommand minimumMarkup(Long minimumMarkup) {
    this.minimumMarkup = minimumMarkup;
    return this;
  }

  /**
   * The minimum markup on a negative balance, in cents
   * minimum: 0
   * @return minimumMarkup
   */
  public Long getMinimumMarkup() {
    return minimumMarkup;
  }

  public void setMinimumMarkup(Long minimumMarkup) {
    this.minimumMarkup = minimumMarkup;
  }


  public SetNegativeBalanceCommand limit(Long limit) {
    this.limit = limit;
    return this;
  }

  /**
   * The negative balance limit, in cents
   * minimum: 0
   * @return limit
   */
  public Long getLimit() {
    return limit;
  }

  public void setLimit(Long limit) {
    this.limit = limit;
  }


  public SetNegativeBalanceCommand softLimit(Long softLimit) {
    this.softLimit = softLimit;
    return this;
  }

  /**
   * The soft negative balance limit, in cents
   * minimum: 0
   * @return softLimit
   */
  public Long getSoftLimit() {
    return softLimit;
  }

  public void setSoftLimit(Long softLimit) {
    this.softLimit = softLimit;
  }


  public SetNegativeBalanceCommand accountLock(Integer accountLock) {
    this.accountLock = accountLock;
    return this;
  }

  /**
   * Get accountLock
   * minimum: 1
   * @return accountLock
   */
  public Integer getAccountLock() {
    return accountLock;
  }

  public void setAccountLock(Integer accountLock) {
    this.accountLock = accountLock;
  }


  public SetNegativeBalanceCommand currency(String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * Get currency
   * @return currency
   */
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
  }


  public SetNegativeBalanceCommand markup(Map<String, BigDecimal> markup) {
    this.markup = markup;
    return this;
  }

  public SetNegativeBalanceCommand putMarkupItem(String key, BigDecimal markupItem) {
    if (this.markup == null) {
      this.markup = new HashMap<>();
    }
    this.markup.put(key, markupItem);
    return this;
  }

  /**
   * Get markup
   * @return markup
   */
  public Map<String, BigDecimal> getMarkup() {
    return markup;
  }

  public void setMarkup(Map<String, BigDecimal> markup) {
    this.markup = markup;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SetNegativeBalanceCommand setNegativeBalanceCommand = (SetNegativeBalanceCommand) o;
    return Objects.equals(this.minimumMarkup, setNegativeBalanceCommand.minimumMarkup) &&
        Objects.equals(this.limit, setNegativeBalanceCommand.limit) &&
        Objects.equals(this.softLimit, setNegativeBalanceCommand.softLimit) &&
        Objects.equals(this.accountLock, setNegativeBalanceCommand.accountLock) &&
        Objects.equals(this.currency, setNegativeBalanceCommand.currency) &&
        Objects.equals(this.markup, setNegativeBalanceCommand.markup);
  }

  @Override
  public int hashCode() {
    return Objects.hash(minimumMarkup, limit, softLimit, accountLock, currency, markup);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SetNegativeBalanceCommand {\n");
    sb.append("    minimumMarkup: ").append(toIndentedString(minimumMarkup)).append("\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
    sb.append("    softLimit: ").append(toIndentedString(softLimit)).append("\n");
    sb.append("    accountLock: ").append(toIndentedString(accountLock)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("    markup: ").append(toIndentedString(markup)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("minimumMarkup", "limit", "softLimit", "accountLock", "currency", "markup"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("minimumMarkup", "limit", "softLimit", "accountLock", "currency", "markup"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SetNegativeBalanceCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SetNegativeBalanceCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SetNegativeBalanceCommand is not found in the empty JSON string", SetNegativeBalanceCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : SetNegativeBalanceCommand.openapiRequiredFields) {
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
       if (!SetNegativeBalanceCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SetNegativeBalanceCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SetNegativeBalanceCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SetNegativeBalanceCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<SetNegativeBalanceCommand>() {
           @Override
           public void write(JsonWriter out, SetNegativeBalanceCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SetNegativeBalanceCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

