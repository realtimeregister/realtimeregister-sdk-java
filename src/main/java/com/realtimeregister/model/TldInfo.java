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
import com.realtimeregister.model.TldMetadata;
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
 * TLD metadata
 */

public class TldInfo {
  static final String SERIALIZED_NAME_METADATA = "metadata";
  @SerializedName(SERIALIZED_NAME_METADATA)
  private TldMetadata metadata;

  static final String SERIALIZED_NAME_PROVIDER = "provider";
  @SerializedName(SERIALIZED_NAME_PROVIDER)
  private String provider;

  static final String SERIALIZED_NAME_APPLICABLE_FOR = "applicableFor";
  @SerializedName(SERIALIZED_NAME_APPLICABLE_FOR)
  private List<String> applicableFor;

  public TldInfo() {
  }

  public TldInfo metadata(TldMetadata metadata) {
    this.metadata = metadata;
    return this;
  }

  /**
   * The metadata for the TLD
   * @return metadata
   */
  public TldMetadata getMetadata() {
    return metadata;
  }

  public void setMetadata(TldMetadata metadata) {
    this.metadata = metadata;
  }


  public TldInfo provider(String provider) {
    this.provider = provider;
    return this;
  }

  /**
   * The provider which offers this tld
   * @return provider
   */
  public String getProvider() {
    return provider;
  }

  public void setProvider(String provider) {
    this.provider = provider;
  }


  public TldInfo applicableFor(List<String> applicableFor) {
    this.applicableFor = applicableFor;
    return this;
  }

  public TldInfo addApplicableForItem(String applicableForItem) {
    if (this.applicableFor == null) {
      this.applicableFor = new ArrayList<>();
    }
    this.applicableFor.add(applicableForItem);
    return this;
  }

  /**
   * Domain extensions which have the same metadata, may contain multiple levels (e.g. "es" and "com.es")
   * @return applicableFor
   */
  public List<String> getApplicableFor() {
    return applicableFor;
  }

  public void setApplicableFor(List<String> applicableFor) {
    this.applicableFor = applicableFor;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TldInfo tldInfo = (TldInfo) o;
    return Objects.equals(this.metadata, tldInfo.metadata) &&
        Objects.equals(this.provider, tldInfo.provider) &&
        Objects.equals(this.applicableFor, tldInfo.applicableFor);
  }

  @Override
  public int hashCode() {
    return Objects.hash(metadata, provider, applicableFor);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TldInfo {\n");
    sb.append("    metadata: ").append(toIndentedString(metadata)).append("\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    applicableFor: ").append(toIndentedString(applicableFor)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("metadata", "provider", "applicableFor"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("metadata", "provider", "applicableFor"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to TldInfo
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!TldInfo.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in TldInfo is not found in the empty JSON string", TldInfo.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : TldInfo.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `metadata`
      TldMetadata.validateJsonElement(jsonObj.get("metadata"));
      if (!jsonObj.get("provider").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `provider` to be a primitive type in the JSON string but got `%s`", jsonObj.get("provider").toString()));
      }
      // ensure the required json array is present
      if (jsonObj.get("applicableFor") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("applicableFor").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `applicableFor` to be an array in the JSON string but got `%s`", jsonObj.get("applicableFor").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!TldInfo.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'TldInfo' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<TldInfo> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(TldInfo.class));

       return (TypeAdapter<T>) new TypeAdapter<TldInfo>() {
           @Override
           public void write(JsonWriter out, TldInfo value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public TldInfo read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

