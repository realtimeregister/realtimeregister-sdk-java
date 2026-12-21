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
 * The command of a registry-contact delete process.
 */

public class DeleteContactRegistryAccountCommand {
  static final String SERIALIZED_NAME_REGISTRY = "registry";
  @SerializedName(SERIALIZED_NAME_REGISTRY)
  private String registry;

  static final String SERIALIZED_NAME_REGISTRY_ACCOUNT = "registryAccount";
  @SerializedName(SERIALIZED_NAME_REGISTRY_ACCOUNT)
  private String registryAccount;

  static final String SERIALIZED_NAME_REGISTRY_ACCOUNT_CONTACT_ID = "registryAccountContactId";
  @SerializedName(SERIALIZED_NAME_REGISTRY_ACCOUNT_CONTACT_ID)
  private String registryAccountContactId;

  public DeleteContactRegistryAccountCommand() {
  }

  public DeleteContactRegistryAccountCommand registry(String registry) {
    this.registry = registry;
    return this;
  }

  /**
   * Get registry
   * @return registry
   */
  public String getRegistry() {
    return registry;
  }

  public void setRegistry(String registry) {
    this.registry = registry;
  }


  public DeleteContactRegistryAccountCommand registryAccount(String registryAccount) {
    this.registryAccount = registryAccount;
    return this;
  }

  /**
   * Get registryAccount
   * @return registryAccount
   */
  public String getRegistryAccount() {
    return registryAccount;
  }

  public void setRegistryAccount(String registryAccount) {
    this.registryAccount = registryAccount;
  }


  public DeleteContactRegistryAccountCommand registryAccountContactId(String registryAccountContactId) {
    this.registryAccountContactId = registryAccountContactId;
    return this;
  }

  /**
   * Get registryAccountContactId
   * @return registryAccountContactId
   */
  public String getRegistryAccountContactId() {
    return registryAccountContactId;
  }

  public void setRegistryAccountContactId(String registryAccountContactId) {
    this.registryAccountContactId = registryAccountContactId;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DeleteContactRegistryAccountCommand deleteContactRegistryAccountCommand = (DeleteContactRegistryAccountCommand) o;
    return Objects.equals(this.registry, deleteContactRegistryAccountCommand.registry) &&
        Objects.equals(this.registryAccount, deleteContactRegistryAccountCommand.registryAccount) &&
        Objects.equals(this.registryAccountContactId, deleteContactRegistryAccountCommand.registryAccountContactId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(registry, registryAccount, registryAccountContactId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DeleteContactRegistryAccountCommand {\n");
    sb.append("    registry: ").append(toIndentedString(registry)).append("\n");
    sb.append("    registryAccount: ").append(toIndentedString(registryAccount)).append("\n");
    sb.append("    registryAccountContactId: ").append(toIndentedString(registryAccountContactId)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("registry", "registryAccount", "registryAccountContactId"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("registry", "registryAccount", "registryAccountContactId"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DeleteContactRegistryAccountCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DeleteContactRegistryAccountCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DeleteContactRegistryAccountCommand is not found in the empty JSON string", DeleteContactRegistryAccountCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DeleteContactRegistryAccountCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("registry").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registry` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registry").toString()));
      }
      if (!jsonObj.get("registryAccount").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryAccount` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryAccount").toString()));
      }
      if (!jsonObj.get("registryAccountContactId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryAccountContactId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryAccountContactId").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DeleteContactRegistryAccountCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DeleteContactRegistryAccountCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DeleteContactRegistryAccountCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DeleteContactRegistryAccountCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<DeleteContactRegistryAccountCommand>() {
           @Override
           public void write(JsonWriter out, DeleteContactRegistryAccountCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DeleteContactRegistryAccountCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

