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
import com.realtimeregister.model.BulkPushBrandOption;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashSet;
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
 * The command of a customer bulkPushTransfer process.
 */

public class BulkPushTransferCommand {
  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  private String customer;

  static final String SERIALIZED_NAME_FROM_CUSTOMER = "fromCustomer";
  @SerializedName(SERIALIZED_NAME_FROM_CUSTOMER)
  private String fromCustomer;

  static final String SERIALIZED_NAME_PREFIX = "prefix";
  @SerializedName(SERIALIZED_NAME_PREFIX)
  @Nullable
  private String prefix;

  static final String SERIALIZED_NAME_BRAND_HANDLING = "brandHandling";
  @SerializedName(SERIALIZED_NAME_BRAND_HANDLING)
  private BulkPushBrandOption brandHandling;

  static final String SERIALIZED_NAME_BRAND_TO_USE = "brandToUse";
  @SerializedName(SERIALIZED_NAME_BRAND_TO_USE)
  @Nullable
  private String brandToUse;

  static final String SERIALIZED_NAME_DOMAIN_NAMES = "domainNames";
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAMES)
  private Set<String> domainNames;

  public BulkPushTransferCommand() {
  }

  public BulkPushTransferCommand customer(String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * Get customer
   * @return customer
   */
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(String customer) {
    this.customer = customer;
  }


  public BulkPushTransferCommand fromCustomer(String fromCustomer) {
    this.fromCustomer = fromCustomer;
    return this;
  }

  /**
   * Get fromCustomer
   * @return fromCustomer
   */
  public String getFromCustomer() {
    return fromCustomer;
  }

  public void setFromCustomer(String fromCustomer) {
    this.fromCustomer = fromCustomer;
  }


  public BulkPushTransferCommand prefix(@Nullable String prefix) {
    this.prefix = prefix;
    return this;
  }

  /**
   * Get prefix
   * @return prefix
   */
  @Nullable
  public String getPrefix() {
    return prefix;
  }

  public void setPrefix(@Nullable String prefix) {
    this.prefix = prefix;
  }


  public BulkPushTransferCommand brandHandling(BulkPushBrandOption brandHandling) {
    this.brandHandling = brandHandling;
    return this;
  }

  /**
   * Get brandHandling
   * @return brandHandling
   */
  public BulkPushBrandOption getBrandHandling() {
    return brandHandling;
  }

  public void setBrandHandling(BulkPushBrandOption brandHandling) {
    this.brandHandling = brandHandling;
  }


  public BulkPushTransferCommand brandToUse(@Nullable String brandToUse) {
    this.brandToUse = brandToUse;
    return this;
  }

  /**
   * Get brandToUse
   * @return brandToUse
   */
  @Nullable
  public String getBrandToUse() {
    return brandToUse;
  }

  public void setBrandToUse(@Nullable String brandToUse) {
    this.brandToUse = brandToUse;
  }


  public BulkPushTransferCommand domainNames(Set<String> domainNames) {
    this.domainNames = domainNames;
    return this;
  }

  public BulkPushTransferCommand addDomainNamesItem(String domainNamesItem) {
    if (this.domainNames == null) {
      this.domainNames = new LinkedHashSet<>();
    }
    this.domainNames.add(domainNamesItem);
    return this;
  }

  /**
   * Get domainNames
   * @return domainNames
   */
  public Set<String> getDomainNames() {
    return domainNames;
  }

  public void setDomainNames(Set<String> domainNames) {
    this.domainNames = domainNames;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BulkPushTransferCommand bulkPushTransferCommand = (BulkPushTransferCommand) o;
    return Objects.equals(this.customer, bulkPushTransferCommand.customer) &&
        Objects.equals(this.fromCustomer, bulkPushTransferCommand.fromCustomer) &&
        Objects.equals(this.prefix, bulkPushTransferCommand.prefix) &&
        Objects.equals(this.brandHandling, bulkPushTransferCommand.brandHandling) &&
        Objects.equals(this.brandToUse, bulkPushTransferCommand.brandToUse) &&
        Objects.equals(this.domainNames, bulkPushTransferCommand.domainNames);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customer, fromCustomer, prefix, brandHandling, brandToUse, domainNames);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BulkPushTransferCommand {\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    fromCustomer: ").append(toIndentedString(fromCustomer)).append("\n");
    sb.append("    prefix: ").append(toIndentedString(prefix)).append("\n");
    sb.append("    brandHandling: ").append(toIndentedString(brandHandling)).append("\n");
    sb.append("    brandToUse: ").append(toIndentedString(brandToUse)).append("\n");
    sb.append("    domainNames: ").append(toIndentedString(domainNames)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("customer", "fromCustomer", "prefix", "brandHandling", "brandToUse", "domainNames"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("customer", "fromCustomer", "brandHandling", "domainNames"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to BulkPushTransferCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!BulkPushTransferCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in BulkPushTransferCommand is not found in the empty JSON string", BulkPushTransferCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : BulkPushTransferCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if (!jsonObj.get("fromCustomer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fromCustomer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fromCustomer").toString()));
      }
      if ((jsonObj.get("prefix") != null && !jsonObj.get("prefix").isJsonNull()) && !jsonObj.get("prefix").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `prefix` to be a primitive type in the JSON string but got `%s`", jsonObj.get("prefix").toString()));
      }
      // validate the required field `brandHandling`
      BulkPushBrandOption.validateJsonElement(jsonObj.get("brandHandling"));
      if ((jsonObj.get("brandToUse") != null && !jsonObj.get("brandToUse").isJsonNull()) && !jsonObj.get("brandToUse").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `brandToUse` to be a primitive type in the JSON string but got `%s`", jsonObj.get("brandToUse").toString()));
      }
      // ensure the required json array is present
      if (jsonObj.get("domainNames") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("domainNames").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainNames` to be an array in the JSON string but got `%s`", jsonObj.get("domainNames").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!BulkPushTransferCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'BulkPushTransferCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<BulkPushTransferCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(BulkPushTransferCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<BulkPushTransferCommand>() {
           @Override
           public void write(JsonWriter out, BulkPushTransferCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public BulkPushTransferCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

