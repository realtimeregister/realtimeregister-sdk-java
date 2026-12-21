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
import java.time.OffsetDateTime;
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
 * A validation category the contact has validated
 */

public class ContactValidation {
  static final String SERIALIZED_NAME_VALIDATED_ON = "validatedOn";
  @SerializedName(SERIALIZED_NAME_VALIDATED_ON)
  private OffsetDateTime validatedOn;

  static final String SERIALIZED_NAME_VALIDATED_BY = "validatedBy";
  @SerializedName(SERIALIZED_NAME_VALIDATED_BY)
  @Nullable
  private String validatedBy;

  static final String SERIALIZED_NAME_VALIDATED_FROM = "validatedFrom";
  @SerializedName(SERIALIZED_NAME_VALIDATED_FROM)
  @Nullable
  private String validatedFrom;

  static final String SERIALIZED_NAME_VERSION = "version";
  @SerializedName(SERIALIZED_NAME_VERSION)
  private Integer version;

  static final String SERIALIZED_NAME_CATEGORY = "category";
  @SerializedName(SERIALIZED_NAME_CATEGORY)
  @Nullable
  private String category;

  public ContactValidation() {
  }

  public ContactValidation validatedOn(OffsetDateTime validatedOn) {
    this.validatedOn = validatedOn;
    return this;
  }

  /**
   * The date the contact has validated this category
   * @return validatedOn
   */
  public OffsetDateTime getValidatedOn() {
    return validatedOn;
  }

  public void setValidatedOn(OffsetDateTime validatedOn) {
    this.validatedOn = validatedOn;
  }


  public ContactValidation validatedBy(@Nullable String validatedBy) {
    this.validatedBy = validatedBy;
    return this;
  }

  /**
   * Who validated the category
   * @return validatedBy
   */
  @Nullable
  public String getValidatedBy() {
    return validatedBy;
  }

  public void setValidatedBy(@Nullable String validatedBy) {
    this.validatedBy = validatedBy;
  }


  public ContactValidation validatedFrom(@Nullable String validatedFrom) {
    this.validatedFrom = validatedFrom;
    return this;
  }

  /**
   * The address the validation was performed from
   * @return validatedFrom
   */
  @Nullable
  public String getValidatedFrom() {
    return validatedFrom;
  }

  public void setValidatedFrom(@Nullable String validatedFrom) {
    this.validatedFrom = validatedFrom;
  }


  public ContactValidation version(Integer version) {
    this.version = version;
    return this;
  }

  /**
   * The version of the category terms the contact has validated
   * @return version
   */
  public Integer getVersion() {
    return version;
  }

  public void setVersion(Integer version) {
    this.version = version;
  }


  public ContactValidation category(@Nullable String category) {
    this.category = category;
    return this;
  }

  /**
   * The validation category
   * @return category
   */
  @Nullable
  public String getCategory() {
    return category;
  }

  public void setCategory(@Nullable String category) {
    this.category = category;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ContactValidation contactValidation = (ContactValidation) o;
    return Objects.equals(this.validatedOn, contactValidation.validatedOn) &&
        Objects.equals(this.validatedBy, contactValidation.validatedBy) &&
        Objects.equals(this.validatedFrom, contactValidation.validatedFrom) &&
        Objects.equals(this.version, contactValidation.version) &&
        Objects.equals(this.category, contactValidation.category);
  }

  @Override
  public int hashCode() {
    return Objects.hash(validatedOn, validatedBy, validatedFrom, version, category);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ContactValidation {\n");
    sb.append("    validatedOn: ").append(toIndentedString(validatedOn)).append("\n");
    sb.append("    validatedBy: ").append(toIndentedString(validatedBy)).append("\n");
    sb.append("    validatedFrom: ").append(toIndentedString(validatedFrom)).append("\n");
    sb.append("    version: ").append(toIndentedString(version)).append("\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("validatedOn", "validatedBy", "validatedFrom", "version", "category"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("validatedOn", "version"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ContactValidation
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ContactValidation.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ContactValidation is not found in the empty JSON string", ContactValidation.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ContactValidation.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("validatedBy") != null && !jsonObj.get("validatedBy").isJsonNull()) && !jsonObj.get("validatedBy").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `validatedBy` to be a primitive type in the JSON string but got `%s`", jsonObj.get("validatedBy").toString()));
      }
      if ((jsonObj.get("validatedFrom") != null && !jsonObj.get("validatedFrom").isJsonNull()) && !jsonObj.get("validatedFrom").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `validatedFrom` to be a primitive type in the JSON string but got `%s`", jsonObj.get("validatedFrom").toString()));
      }
      if ((jsonObj.get("category") != null && !jsonObj.get("category").isJsonNull()) && !jsonObj.get("category").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `category` to be a primitive type in the JSON string but got `%s`", jsonObj.get("category").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ContactValidation.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ContactValidation' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ContactValidation> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ContactValidation.class));

       return (TypeAdapter<T>) new TypeAdapter<ContactValidation>() {
           @Override
           public void write(JsonWriter out, ContactValidation value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ContactValidation read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

