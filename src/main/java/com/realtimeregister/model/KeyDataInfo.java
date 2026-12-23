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
import com.realtimeregister.model.DsDataInfo;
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
 * DNSSEC key data as known at the registry
 */

public class KeyDataInfo {
  static final String SERIALIZED_NAME_FLAGS = "flags";
  @SerializedName(SERIALIZED_NAME_FLAGS)
  @Nullable
  private Integer flags;

  static final String SERIALIZED_NAME_PROTOCOL = "protocol";
  @SerializedName(SERIALIZED_NAME_PROTOCOL)
  @Nullable
  private Integer protocol;

  static final String SERIALIZED_NAME_ALGORITHM = "algorithm";
  @SerializedName(SERIALIZED_NAME_ALGORITHM)
  @Nullable
  private Integer algorithm;

  static final String SERIALIZED_NAME_PUBLIC_KEY = "publicKey";
  @SerializedName(SERIALIZED_NAME_PUBLIC_KEY)
  @Nullable
  private String publicKey;

  static final String SERIALIZED_NAME_DS_DATA = "dsData";
  @SerializedName(SERIALIZED_NAME_DS_DATA)
  @Nullable
  private DsDataInfo dsData;

  public KeyDataInfo() {
  }

  public KeyDataInfo flags(@Nullable Integer flags) {
    this.flags = flags;
    return this;
  }

  /**
   * The DNSSEC flags
   * @return flags
   */
  @Nullable
  public Integer getFlags() {
    return flags;
  }

  public void setFlags(@Nullable Integer flags) {
    this.flags = flags;
  }


  public KeyDataInfo protocol(@Nullable Integer protocol) {
    this.protocol = protocol;
    return this;
  }

  /**
   * The DNSSEC protocol
   * @return protocol
   */
  @Nullable
  public Integer getProtocol() {
    return protocol;
  }

  public void setProtocol(@Nullable Integer protocol) {
    this.protocol = protocol;
  }


  public KeyDataInfo algorithm(@Nullable Integer algorithm) {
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


  public KeyDataInfo publicKey(@Nullable String publicKey) {
    this.publicKey = publicKey;
    return this;
  }

  /**
   * The base64 encoded public key
   * @return publicKey
   */
  @Nullable
  public String getPublicKey() {
    return publicKey;
  }

  public void setPublicKey(@Nullable String publicKey) {
    this.publicKey = publicKey;
  }


  public KeyDataInfo dsData(@Nullable DsDataInfo dsData) {
    this.dsData = dsData;
    return this;
  }

  /**
   * The DS data record corresponding to this key
   * @return dsData
   */
  @Nullable
  public DsDataInfo getDsData() {
    return dsData;
  }

  public void setDsData(@Nullable DsDataInfo dsData) {
    this.dsData = dsData;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    KeyDataInfo keyDataInfo = (KeyDataInfo) o;
    return Objects.equals(this.flags, keyDataInfo.flags) &&
        Objects.equals(this.protocol, keyDataInfo.protocol) &&
        Objects.equals(this.algorithm, keyDataInfo.algorithm) &&
        Objects.equals(this.publicKey, keyDataInfo.publicKey) &&
        Objects.equals(this.dsData, keyDataInfo.dsData);
  }

  @Override
  public int hashCode() {
    return Objects.hash(flags, protocol, algorithm, publicKey, dsData);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class KeyDataInfo {\n");
    sb.append("    flags: ").append(toIndentedString(flags)).append("\n");
    sb.append("    protocol: ").append(toIndentedString(protocol)).append("\n");
    sb.append("    algorithm: ").append(toIndentedString(algorithm)).append("\n");
    sb.append("    publicKey: ").append(toIndentedString(publicKey)).append("\n");
    sb.append("    dsData: ").append(toIndentedString(dsData)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("flags", "protocol", "algorithm", "publicKey", "dsData"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to KeyDataInfo
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!KeyDataInfo.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in KeyDataInfo is not found in the empty JSON string", KeyDataInfo.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("publicKey") != null && !jsonObj.get("publicKey").isJsonNull()) && !jsonObj.get("publicKey").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `publicKey` to be a primitive type in the JSON string but got `%s`", jsonObj.get("publicKey").toString()));
      }
      // validate the optional field `dsData`
      if (jsonObj.get("dsData") != null && !jsonObj.get("dsData").isJsonNull()) {
        DsDataInfo.validateJsonElement(jsonObj.get("dsData"));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!KeyDataInfo.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'KeyDataInfo' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<KeyDataInfo> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(KeyDataInfo.class));

       return (TypeAdapter<T>) new TypeAdapter<KeyDataInfo>() {
           @Override
           public void write(JsonWriter out, KeyDataInfo value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public KeyDataInfo read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

