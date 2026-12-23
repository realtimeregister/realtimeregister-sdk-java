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
 * The ACME external account binding credentials
 */

public class AcmeCredentials {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @Nullable
  private Long id;

  static final String SERIALIZED_NAME_DIRECTORY_URL = "directoryUrl";
  @SerializedName(SERIALIZED_NAME_DIRECTORY_URL)
  private String directoryUrl;

  static final String SERIALIZED_NAME_ACCOUNT_KEY = "accountKey";
  @SerializedName(SERIALIZED_NAME_ACCOUNT_KEY)
  private String accountKey;

  static final String SERIALIZED_NAME_HMAC_KEY = "hmacKey";
  @SerializedName(SERIALIZED_NAME_HMAC_KEY)
  private String hmacKey;

  public AcmeCredentials() {
  }

  public AcmeCredentials id(@Nullable Long id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the subscription, only returned when the subscription is created
   * @return id
   */
  @Nullable
  public Long getId() {
    return id;
  }

  public void setId(@Nullable Long id) {
    this.id = id;
  }


  public AcmeCredentials directoryUrl(String directoryUrl) {
    this.directoryUrl = directoryUrl;
    return this;
  }

  /**
   * The ACME directory URL
   * @return directoryUrl
   */
  public String getDirectoryUrl() {
    return directoryUrl;
  }

  public void setDirectoryUrl(String directoryUrl) {
    this.directoryUrl = directoryUrl;
  }


  public AcmeCredentials accountKey(String accountKey) {
    this.accountKey = accountKey;
    return this;
  }

  /**
   * Key identifier for the external account binding. Securely store this credential, it is only returned in this call.
   * @return accountKey
   */
  public String getAccountKey() {
    return accountKey;
  }

  public void setAccountKey(String accountKey) {
    this.accountKey = accountKey;
  }


  public AcmeCredentials hmacKey(String hmacKey) {
    this.hmacKey = hmacKey;
    return this;
  }

  /**
   * HMAC key for the external account binding. Securely store this credential, it is only returned in this call.
   * @return hmacKey
   */
  public String getHmacKey() {
    return hmacKey;
  }

  public void setHmacKey(String hmacKey) {
    this.hmacKey = hmacKey;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AcmeCredentials acmeCredentials = (AcmeCredentials) o;
    return Objects.equals(this.id, acmeCredentials.id) &&
        Objects.equals(this.directoryUrl, acmeCredentials.directoryUrl) &&
        Objects.equals(this.accountKey, acmeCredentials.accountKey) &&
        Objects.equals(this.hmacKey, acmeCredentials.hmacKey);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, directoryUrl, accountKey, hmacKey);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AcmeCredentials {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    directoryUrl: ").append(toIndentedString(directoryUrl)).append("\n");
    sb.append("    accountKey: ").append(toIndentedString(accountKey)).append("\n");
    sb.append("    hmacKey: ").append(toIndentedString(hmacKey)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "directoryUrl", "accountKey", "hmacKey"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("directoryUrl", "accountKey", "hmacKey"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to AcmeCredentials
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!AcmeCredentials.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in AcmeCredentials is not found in the empty JSON string", AcmeCredentials.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : AcmeCredentials.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("directoryUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `directoryUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("directoryUrl").toString()));
      }
      if (!jsonObj.get("accountKey").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `accountKey` to be a primitive type in the JSON string but got `%s`", jsonObj.get("accountKey").toString()));
      }
      if (!jsonObj.get("hmacKey").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `hmacKey` to be a primitive type in the JSON string but got `%s`", jsonObj.get("hmacKey").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!AcmeCredentials.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'AcmeCredentials' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<AcmeCredentials> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(AcmeCredentials.class));

       return (TypeAdapter<T>) new TypeAdapter<AcmeCredentials>() {
           @Override
           public void write(JsonWriter out, AcmeCredentials value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public AcmeCredentials read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

