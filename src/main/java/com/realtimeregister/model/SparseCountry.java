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
 * A country <p>The shape a <code>fields</code> selection answers with: Country with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full Country and its guarantees back.
 */

public class SparseCountry {
  static final String SERIALIZED_NAME_POSTAL_CODE_PATTERN = "postalCodePattern";
  @SerializedName(SERIALIZED_NAME_POSTAL_CODE_PATTERN)
  @Nullable
  private String postalCodePattern;

  static final String SERIALIZED_NAME_POSTAL_CODE_EXAMPLE = "postalCodeExample";
  @SerializedName(SERIALIZED_NAME_POSTAL_CODE_EXAMPLE)
  @Nullable
  private String postalCodeExample;

  static final String SERIALIZED_NAME_CODE = "code";
  @SerializedName(SERIALIZED_NAME_CODE)
  @Nullable
  private String code;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  public SparseCountry() {
  }

  public SparseCountry postalCodePattern(@Nullable String postalCodePattern) {
    this.postalCodePattern = postalCodePattern;
    return this;
  }

  /**
   * The postal code validation regular expression pattern
   * @return postalCodePattern
   */
  @Nullable
  public String getPostalCodePattern() {
    return postalCodePattern;
  }

  public void setPostalCodePattern(@Nullable String postalCodePattern) {
    this.postalCodePattern = postalCodePattern;
  }


  public SparseCountry postalCodeExample(@Nullable String postalCodeExample) {
    this.postalCodeExample = postalCodeExample;
    return this;
  }

  /**
   * A example postal code
   * @return postalCodeExample
   */
  @Nullable
  public String getPostalCodeExample() {
    return postalCodeExample;
  }

  public void setPostalCodeExample(@Nullable String postalCodeExample) {
    this.postalCodeExample = postalCodeExample;
  }


  public SparseCountry code(@Nullable String code) {
    this.code = code;
    return this;
  }

  /**
   * The ISO 3166-1 alpha-2 country code
   * @return code
   */
  @Nullable
  public String getCode() {
    return code;
  }

  public void setCode(@Nullable String code) {
    this.code = code;
  }


  public SparseCountry name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * The ISO 3166-1 english country name
   * @return name
   */
  @Nullable
  public String getName() {
    return name;
  }

  public void setName(@Nullable String name) {
    this.name = name;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseCountry sparseCountry = (SparseCountry) o;
    return Objects.equals(this.postalCodePattern, sparseCountry.postalCodePattern) &&
        Objects.equals(this.postalCodeExample, sparseCountry.postalCodeExample) &&
        Objects.equals(this.code, sparseCountry.code) &&
        Objects.equals(this.name, sparseCountry.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(postalCodePattern, postalCodeExample, code, name);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseCountry {\n");
    sb.append("    postalCodePattern: ").append(toIndentedString(postalCodePattern)).append("\n");
    sb.append("    postalCodeExample: ").append(toIndentedString(postalCodeExample)).append("\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("postalCodePattern", "postalCodeExample", "code", "name"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseCountry
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseCountry.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseCountry is not found in the empty JSON string", SparseCountry.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("postalCodePattern") != null && !jsonObj.get("postalCodePattern").isJsonNull()) && !jsonObj.get("postalCodePattern").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `postalCodePattern` to be a primitive type in the JSON string but got `%s`", jsonObj.get("postalCodePattern").toString()));
      }
      if ((jsonObj.get("postalCodeExample") != null && !jsonObj.get("postalCodeExample").isJsonNull()) && !jsonObj.get("postalCodeExample").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `postalCodeExample` to be a primitive type in the JSON string but got `%s`", jsonObj.get("postalCodeExample").toString()));
      }
      if ((jsonObj.get("code") != null && !jsonObj.get("code").isJsonNull()) && !jsonObj.get("code").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `code` to be a primitive type in the JSON string but got `%s`", jsonObj.get("code").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseCountry.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseCountry' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseCountry> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseCountry.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseCountry>() {
           @Override
           public void write(JsonWriter out, SparseCountry value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseCountry read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

