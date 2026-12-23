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
 * DNSSEC DS data as known at the registry
 */

public class DsDataInfo {
  static final String SERIALIZED_NAME_KEY_TAG = "keyTag";
  @SerializedName(SERIALIZED_NAME_KEY_TAG)
  @Nullable
  private Integer keyTag;

  static final String SERIALIZED_NAME_ALGORITHM = "algorithm";
  @SerializedName(SERIALIZED_NAME_ALGORITHM)
  @Nullable
  private Integer algorithm;

  static final String SERIALIZED_NAME_DIGEST_TYPE = "digestType";
  @SerializedName(SERIALIZED_NAME_DIGEST_TYPE)
  @Nullable
  private Integer digestType;

  static final String SERIALIZED_NAME_DIGEST = "digest";
  @SerializedName(SERIALIZED_NAME_DIGEST)
  @Nullable
  private String digest;

  public DsDataInfo() {
  }

  public DsDataInfo keyTag(@Nullable Integer keyTag) {
    this.keyTag = keyTag;
    return this;
  }

  /**
   * DNSSEC key tag
   * @return keyTag
   */
  @Nullable
  public Integer getKeyTag() {
    return keyTag;
  }

  public void setKeyTag(@Nullable Integer keyTag) {
    this.keyTag = keyTag;
  }


  public DsDataInfo algorithm(@Nullable Integer algorithm) {
    this.algorithm = algorithm;
    return this;
  }

  /**
   * The DNSSEC algorithm
   * @return algorithm
   */
  @Nullable
  public Integer getAlgorithm() {
    return algorithm;
  }

  public void setAlgorithm(@Nullable Integer algorithm) {
    this.algorithm = algorithm;
  }


  public DsDataInfo digestType(@Nullable Integer digestType) {
    this.digestType = digestType;
    return this;
  }

  /**
   * The DNSSEC digest type
   * @return digestType
   */
  @Nullable
  public Integer getDigestType() {
    return digestType;
  }

  public void setDigestType(@Nullable Integer digestType) {
    this.digestType = digestType;
  }


  public DsDataInfo digest(@Nullable String digest) {
    this.digest = digest;
    return this;
  }

  /**
   * DNSSEC digest
   * @return digest
   */
  @Nullable
  public String getDigest() {
    return digest;
  }

  public void setDigest(@Nullable String digest) {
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
    DsDataInfo dsDataInfo = (DsDataInfo) o;
    return Objects.equals(this.keyTag, dsDataInfo.keyTag) &&
        Objects.equals(this.algorithm, dsDataInfo.algorithm) &&
        Objects.equals(this.digestType, dsDataInfo.digestType) &&
        Objects.equals(this.digest, dsDataInfo.digest);
  }

  @Override
  public int hashCode() {
    return Objects.hash(keyTag, algorithm, digestType, digest);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DsDataInfo {\n");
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
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DsDataInfo
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DsDataInfo.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DsDataInfo is not found in the empty JSON string", DsDataInfo.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("digest") != null && !jsonObj.get("digest").isJsonNull()) && !jsonObj.get("digest").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `digest` to be a primitive type in the JSON string but got `%s`", jsonObj.get("digest").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DsDataInfo.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DsDataInfo' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DsDataInfo> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DsDataInfo.class));

       return (TypeAdapter<T>) new TypeAdapter<DsDataInfo>() {
           @Override
           public void write(JsonWriter out, DsDataInfo value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DsDataInfo read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

