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
 * DNSSEC key data.
 */

public class KeyData {
  static final String SERIALIZED_NAME_FLAGS = "flags";
  @SerializedName(SERIALIZED_NAME_FLAGS)
  private Integer flags;

  static final String SERIALIZED_NAME_PROTOCOL = "protocol";
  @SerializedName(SERIALIZED_NAME_PROTOCOL)
  private Integer protocol;

  static final String SERIALIZED_NAME_ALGORITHM = "algorithm";
  @SerializedName(SERIALIZED_NAME_ALGORITHM)
  private Integer algorithm;

  static final String SERIALIZED_NAME_PUBLIC_KEY = "publicKey";
  @SerializedName(SERIALIZED_NAME_PUBLIC_KEY)
  private String publicKey;

  public KeyData() {
  }

  public KeyData flags(Integer flags) {
    this.flags = flags;
    return this;
  }

  /**
   * The DNSSEC flags: <ul><li><code>256</code> - Zone Signing Key (ZSK)</li><li><code>257</code> - Key Signing Key (KSK)</li></ul>
   * @return flags
   */
  public Integer getFlags() {
    return flags;
  }

  public void setFlags(Integer flags) {
    this.flags = flags;
  }


  public KeyData protocol(Integer protocol) {
    this.protocol = protocol;
    return this;
  }

  /**
   * The DNSSEC protocol: <ul><li><code>3</code> - Next Secure v3 (NSEC3)</li></ul>
   * <p>The api's default is {@code 3}: the client does not send it for you.
   * @return protocol
   */
  public Integer getProtocol() {
    return protocol;
  }

  public void setProtocol(Integer protocol) {
    this.protocol = protocol;
  }


  public KeyData algorithm(Integer algorithm) {
    this.algorithm = algorithm;
    return this;
  }

  /**
   * The DNSSEC algorithm <ul><li><code>3</code> - DSA/SHA1</li><li><code>5</code> - RSA/SHA-1</li><li><code>6</code> - DSA-NSEC3-SHA1</li><li><code>7</code> - RSASHA1-NSEC3-SHA1</li><li><code>8</code> - RSA/SHA-256</li><li><code>10</code> - RSA/SHA-512</li><li><code>12</code> - GOST R 34.10-2001</li><li><code>13</code> - ECDSA Curve P-256 with SHA-256</li><li><code>14</code> - ECDSA Curve P-384 with SHA-384</li><li><code>15</code> - Ed25519</li><li><code>16</code> - Ed448</li><li><code>17</code> - SM2 signing algorithm with SM3 hashing algorithm</li><li><code>23</code> - GOST R 34.10.2012</li></ul>
   * @return algorithm
   */
  public Integer getAlgorithm() {
    return algorithm;
  }

  public void setAlgorithm(Integer algorithm) {
    this.algorithm = algorithm;
  }


  public KeyData publicKey(String publicKey) {
    this.publicKey = publicKey;
    return this;
  }

  /**
   * The base64 encoded public key
   * @return publicKey
   */
  public String getPublicKey() {
    return publicKey;
  }

  public void setPublicKey(String publicKey) {
    this.publicKey = publicKey;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    KeyData keyData = (KeyData) o;
    return Objects.equals(this.flags, keyData.flags) &&
        Objects.equals(this.protocol, keyData.protocol) &&
        Objects.equals(this.algorithm, keyData.algorithm) &&
        Objects.equals(this.publicKey, keyData.publicKey);
  }

  @Override
  public int hashCode() {
    return Objects.hash(flags, protocol, algorithm, publicKey);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class KeyData {\n");
    sb.append("    flags: ").append(toIndentedString(flags)).append("\n");
    sb.append("    protocol: ").append(toIndentedString(protocol)).append("\n");
    sb.append("    algorithm: ").append(toIndentedString(algorithm)).append("\n");
    sb.append("    publicKey: ").append(toIndentedString(publicKey)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("flags", "protocol", "algorithm", "publicKey"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("flags", "protocol", "algorithm", "publicKey"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to KeyData
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!KeyData.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in KeyData is not found in the empty JSON string", KeyData.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : KeyData.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("publicKey").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `publicKey` to be a primitive type in the JSON string but got `%s`", jsonObj.get("publicKey").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!KeyData.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'KeyData' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<KeyData> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(KeyData.class));

       return (TypeAdapter<T>) new TypeAdapter<KeyData>() {
           @Override
           public void write(JsonWriter out, KeyData value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public KeyData read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

