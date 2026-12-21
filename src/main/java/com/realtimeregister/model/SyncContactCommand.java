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
 * The command of a contact sync process.
 */

public class SyncContactCommand {
  static final String SERIALIZED_NAME_REGISTRY_NAME = "registryName";
  @SerializedName(SERIALIZED_NAME_REGISTRY_NAME)
  @Nullable
  private String registryName;

  static final String SERIALIZED_NAME_REGISTRY_ACCOUNT_LOGIN_NAME = "registryAccountLoginName";
  @SerializedName(SERIALIZED_NAME_REGISTRY_ACCOUNT_LOGIN_NAME)
  @Nullable
  private String registryAccountLoginName;

  static final String SERIALIZED_NAME_REGISTRY_ACCOUNT_CONTACT_ID = "registryAccountContactId";
  @SerializedName(SERIALIZED_NAME_REGISTRY_ACCOUNT_CONTACT_ID)
  @Nullable
  private String registryAccountContactId;

  static final String SERIALIZED_NAME_BRAND = "brand";
  @SerializedName(SERIALIZED_NAME_BRAND)
  @Nullable
  private String brand;

  public SyncContactCommand() {
  }

  public SyncContactCommand registryName(@Nullable String registryName) {
    this.registryName = registryName;
    return this;
  }

  /**
   * Get registryName
   * @return registryName
   */
  @Nullable
  public String getRegistryName() {
    return registryName;
  }

  public void setRegistryName(@Nullable String registryName) {
    this.registryName = registryName;
  }


  public SyncContactCommand registryAccountLoginName(@Nullable String registryAccountLoginName) {
    this.registryAccountLoginName = registryAccountLoginName;
    return this;
  }

  /**
   * Get registryAccountLoginName
   * @return registryAccountLoginName
   */
  @Nullable
  public String getRegistryAccountLoginName() {
    return registryAccountLoginName;
  }

  public void setRegistryAccountLoginName(@Nullable String registryAccountLoginName) {
    this.registryAccountLoginName = registryAccountLoginName;
  }


  public SyncContactCommand registryAccountContactId(@Nullable String registryAccountContactId) {
    this.registryAccountContactId = registryAccountContactId;
    return this;
  }

  /**
   * Get registryAccountContactId
   * @return registryAccountContactId
   */
  @Nullable
  public String getRegistryAccountContactId() {
    return registryAccountContactId;
  }

  public void setRegistryAccountContactId(@Nullable String registryAccountContactId) {
    this.registryAccountContactId = registryAccountContactId;
  }


  public SyncContactCommand brand(@Nullable String brand) {
    this.brand = brand;
    return this;
  }

  /**
   * Get brand
   * @return brand
   */
  @Nullable
  public String getBrand() {
    return brand;
  }

  public void setBrand(@Nullable String brand) {
    this.brand = brand;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SyncContactCommand syncContactCommand = (SyncContactCommand) o;
    return Objects.equals(this.registryName, syncContactCommand.registryName) &&
        Objects.equals(this.registryAccountLoginName, syncContactCommand.registryAccountLoginName) &&
        Objects.equals(this.registryAccountContactId, syncContactCommand.registryAccountContactId) &&
        Objects.equals(this.brand, syncContactCommand.brand);
  }

  @Override
  public int hashCode() {
    return Objects.hash(registryName, registryAccountLoginName, registryAccountContactId, brand);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SyncContactCommand {\n");
    sb.append("    registryName: ").append(toIndentedString(registryName)).append("\n");
    sb.append("    registryAccountLoginName: ").append(toIndentedString(registryAccountLoginName)).append("\n");
    sb.append("    registryAccountContactId: ").append(toIndentedString(registryAccountContactId)).append("\n");
    sb.append("    brand: ").append(toIndentedString(brand)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("registryName", "registryAccountLoginName", "registryAccountContactId", "brand"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SyncContactCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SyncContactCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SyncContactCommand is not found in the empty JSON string", SyncContactCommand.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("registryName") != null && !jsonObj.get("registryName").isJsonNull()) && !jsonObj.get("registryName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryName").toString()));
      }
      if ((jsonObj.get("registryAccountLoginName") != null && !jsonObj.get("registryAccountLoginName").isJsonNull()) && !jsonObj.get("registryAccountLoginName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryAccountLoginName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryAccountLoginName").toString()));
      }
      if ((jsonObj.get("registryAccountContactId") != null && !jsonObj.get("registryAccountContactId").isJsonNull()) && !jsonObj.get("registryAccountContactId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryAccountContactId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryAccountContactId").toString()));
      }
      if ((jsonObj.get("brand") != null && !jsonObj.get("brand").isJsonNull()) && !jsonObj.get("brand").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `brand` to be a primitive type in the JSON string but got `%s`", jsonObj.get("brand").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SyncContactCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SyncContactCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SyncContactCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SyncContactCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<SyncContactCommand>() {
           @Override
           public void write(JsonWriter out, SyncContactCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SyncContactCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

