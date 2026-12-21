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
 * DNSSEC delegation signer (DS) data.
 */

public class DsData {
  static final String SERIALIZED_NAME_KEY_TAG = "keyTag";
  @SerializedName(SERIALIZED_NAME_KEY_TAG)
  private Integer keyTag;

  static final String SERIALIZED_NAME_ALGORITHM = "algorithm";
  @SerializedName(SERIALIZED_NAME_ALGORITHM)
  private Integer algorithm;

  static final String SERIALIZED_NAME_DIGEST_TYPE = "digestType";
  @SerializedName(SERIALIZED_NAME_DIGEST_TYPE)
  private Integer digestType;

  static final String SERIALIZED_NAME_DIGEST = "digest";
  @SerializedName(SERIALIZED_NAME_DIGEST)
  private String digest;

  public DsData() {
  }

  public DsData keyTag(Integer keyTag) {
    this.keyTag = keyTag;
    return this;
  }

  /**
   * DNSSEC key tag
   * @return keyTag
   */
  public Integer getKeyTag() {
    return keyTag;
  }

  public void setKeyTag(Integer keyTag) {
    this.keyTag = keyTag;
  }


  public DsData algorithm(Integer algorithm) {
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


  public DsData digestType(Integer digestType) {
    this.digestType = digestType;
    return this;
  }

  /**
   * The DNSSEC digest type <ul><li><code>1</code> - SHA-1</li><li><code>2</code> - SHA-256</li><li><code>3</code> - GOST R 34.11-94</li><li><code>4</code> - SHA-384</li></ul>
   * @return digestType
   */
  public Integer getDigestType() {
    return digestType;
  }

  public void setDigestType(Integer digestType) {
    this.digestType = digestType;
  }


  public DsData digest(String digest) {
    this.digest = digest;
    return this;
  }

  /**
   * DNSSEC digest
   * @return digest
   */
  public String getDigest() {
    return digest;
  }

  public void setDigest(String digest) {
    this.digest = digest;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DsData dsData = (DsData) o;
    return Objects.equals(this.keyTag, dsData.keyTag) &&
        Objects.equals(this.algorithm, dsData.algorithm) &&
        Objects.equals(this.digestType, dsData.digestType) &&
        Objects.equals(this.digest, dsData.digest);
  }

  @Override
  public int hashCode() {
    return Objects.hash(keyTag, algorithm, digestType, digest);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DsData {\n");
    sb.append("    keyTag: ").append(toIndentedString(keyTag)).append("\n");
    sb.append("    algorithm: ").append(toIndentedString(algorithm)).append("\n");
    sb.append("    digestType: ").append(toIndentedString(digestType)).append("\n");
    sb.append("    digest: ").append(toIndentedString(digest)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("keyTag", "algorithm", "digestType", "digest"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("keyTag", "algorithm", "digestType", "digest"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DsData
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DsData.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DsData is not found in the empty JSON string", DsData.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DsData.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("digest").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `digest` to be a primitive type in the JSON string but got `%s`", jsonObj.get("digest").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DsData.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DsData' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DsData> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DsData.class));

       return (TypeAdapter<T>) new TypeAdapter<DsData>() {
           @Override
           public void write(JsonWriter out, DsData value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DsData read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

