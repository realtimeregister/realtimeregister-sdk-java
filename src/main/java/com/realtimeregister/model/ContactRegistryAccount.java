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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
 * The contact object at a registry
 */

public class ContactRegistryAccount {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  private String id;

  static final String SERIALIZED_NAME_AUTH_CODE = "authCode";
  @SerializedName(SERIALIZED_NAME_AUTH_CODE)
  @Nullable
  private String authCode;

  static final String SERIALIZED_NAME_ROID = "roid";
  @SerializedName(SERIALIZED_NAME_ROID)
  @Nullable
  private String roid;

  static final String SERIALIZED_NAME_INTENDED_USAGE = "intendedUsage";
  @SerializedName(SERIALIZED_NAME_INTENDED_USAGE)
  @Nullable
  private List<String> intendedUsage;

  static final String SERIALIZED_NAME_REGISTRY = "registry";
  @SerializedName(SERIALIZED_NAME_REGISTRY)
  private String registry;

  static final String SERIALIZED_NAME_REGISTRY_ACCOUNT = "registryAccount";
  @SerializedName(SERIALIZED_NAME_REGISTRY_ACCOUNT)
  private String registryAccount;

  public ContactRegistryAccount() {
  }

  public ContactRegistryAccount id(String id) {
    this.id = id;
    return this;
  }

  /**
   * The contact ID at the registry
   * @return id
   */
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }


  public ContactRegistryAccount authCode(@Nullable String authCode) {
    this.authCode = authCode;
    return this;
  }

  /**
   * The auth code of the contact
   * @return authCode
   */
  @Nullable
  public String getAuthCode() {
    return authCode;
  }

  public void setAuthCode(@Nullable String authCode) {
    this.authCode = authCode;
  }


  public ContactRegistryAccount roid(@Nullable String roid) {
    this.roid = roid;
    return this;
  }

  /**
   * The registry Repository Object Identifier
   * @return roid
   */
  @Nullable
  public String getRoid() {
    return roid;
  }

  public void setRoid(@Nullable String roid) {
    this.roid = roid;
  }


  public ContactRegistryAccount intendedUsage(@Nullable List<String> intendedUsage) {
    this.intendedUsage = intendedUsage;
    return this;
  }

  public ContactRegistryAccount addIntendedUsageItem(String intendedUsageItem) {
    if (this.intendedUsage == null) {
      this.intendedUsage = new ArrayList<>();
    }
    this.intendedUsage.add(intendedUsageItem);
    return this;
  }

  /**
   * The allowed usages for this contact
   * @return intendedUsage
   */
  @Nullable
  public List<String> getIntendedUsage() {
    return intendedUsage;
  }

  public void setIntendedUsage(@Nullable List<String> intendedUsage) {
    this.intendedUsage = intendedUsage;
  }


  public ContactRegistryAccount registry(String registry) {
    this.registry = registry;
    return this;
  }

  /**
   * The registry
   * @return registry
   */
  public String getRegistry() {
    return registry;
  }

  public void setRegistry(String registry) {
    this.registry = registry;
  }


  public ContactRegistryAccount registryAccount(String registryAccount) {
    this.registryAccount = registryAccount;
    return this;
  }

  /**
   * The registry account
   * @return registryAccount
   */
  public String getRegistryAccount() {
    return registryAccount;
  }

  public void setRegistryAccount(String registryAccount) {
    this.registryAccount = registryAccount;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ContactRegistryAccount contactRegistryAccount = (ContactRegistryAccount) o;
    return Objects.equals(this.id, contactRegistryAccount.id) &&
        Objects.equals(this.authCode, contactRegistryAccount.authCode) &&
        Objects.equals(this.roid, contactRegistryAccount.roid) &&
        Objects.equals(this.intendedUsage, contactRegistryAccount.intendedUsage) &&
        Objects.equals(this.registry, contactRegistryAccount.registry) &&
        Objects.equals(this.registryAccount, contactRegistryAccount.registryAccount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, authCode, roid, intendedUsage, registry, registryAccount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ContactRegistryAccount {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    authCode: ").append(toIndentedString(authCode)).append("\n");
    sb.append("    roid: ").append(toIndentedString(roid)).append("\n");
    sb.append("    intendedUsage: ").append(toIndentedString(intendedUsage)).append("\n");
    sb.append("    registry: ").append(toIndentedString(registry)).append("\n");
    sb.append("    registryAccount: ").append(toIndentedString(registryAccount)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "authCode", "roid", "intendedUsage", "registry", "registryAccount"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "registry", "registryAccount"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ContactRegistryAccount
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ContactRegistryAccount.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ContactRegistryAccount is not found in the empty JSON string", ContactRegistryAccount.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ContactRegistryAccount.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("id").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `id` to be a primitive type in the JSON string but got `%s`", jsonObj.get("id").toString()));
      }
      if ((jsonObj.get("authCode") != null && !jsonObj.get("authCode").isJsonNull()) && !jsonObj.get("authCode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `authCode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("authCode").toString()));
      }
      if ((jsonObj.get("roid") != null && !jsonObj.get("roid").isJsonNull()) && !jsonObj.get("roid").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `roid` to be a primitive type in the JSON string but got `%s`", jsonObj.get("roid").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("intendedUsage") != null && !jsonObj.get("intendedUsage").isJsonNull() && !jsonObj.get("intendedUsage").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `intendedUsage` to be an array in the JSON string but got `%s`", jsonObj.get("intendedUsage").toString()));
      }
      if (!jsonObj.get("registry").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registry` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registry").toString()));
      }
      if (!jsonObj.get("registryAccount").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryAccount` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryAccount").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ContactRegistryAccount.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ContactRegistryAccount' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ContactRegistryAccount> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ContactRegistryAccount.class));

       return (TypeAdapter<T>) new TypeAdapter<ContactRegistryAccount>() {
           @Override
           public void write(JsonWriter out, ContactRegistryAccount value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ContactRegistryAccount read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

