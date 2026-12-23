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
 * A validated category
 */

public class ContactValidationCommand {
  static final String SERIALIZED_NAME_CATEGORY = "category";
  @SerializedName(SERIALIZED_NAME_CATEGORY)
  private String category;

  static final String SERIALIZED_NAME_TERMS_VERSION = "termsVersion";
  @SerializedName(SERIALIZED_NAME_TERMS_VERSION)
  private Integer termsVersion;

  static final String SERIALIZED_NAME_VALIDATED_ON = "validatedOn";
  @SerializedName(SERIALIZED_NAME_VALIDATED_ON)
  @Nullable
  private OffsetDateTime validatedOn;

  static final String SERIALIZED_NAME_VALIDATED_BY = "validatedBy";
  @SerializedName(SERIALIZED_NAME_VALIDATED_BY)
  private String validatedBy;

  public ContactValidationCommand() {
  }

  public ContactValidationCommand category(String category) {
    this.category = category;
    return this;
  }

  /**
   * The validated category
   * @return category
   */
  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }


  public ContactValidationCommand termsVersion(Integer termsVersion) {
    this.termsVersion = termsVersion;
    return this;
  }

  /**
   * The version of the terms presented to the end user during validation
   * @return termsVersion
   */
  public Integer getTermsVersion() {
    return termsVersion;
  }

  public void setTermsVersion(Integer termsVersion) {
    this.termsVersion = termsVersion;
  }


  public ContactValidationCommand validatedOn(@Nullable OffsetDateTime validatedOn) {
    this.validatedOn = validatedOn;
    return this;
  }

  /**
   * The date contact data was validated, defaults to current date and time
   * @return validatedOn
   */
  @Nullable
  public OffsetDateTime getValidatedOn() {
    return validatedOn;
  }

  public void setValidatedOn(@Nullable OffsetDateTime validatedOn) {
    this.validatedOn = validatedOn;
  }


  public ContactValidationCommand validatedBy(String validatedBy) {
    this.validatedBy = validatedBy;
    return this;
  }

  /**
   * The IP address of the client used to validate the contact
   * @return validatedBy
   */
  public String getValidatedBy() {
    return validatedBy;
  }

  public void setValidatedBy(String validatedBy) {
    this.validatedBy = validatedBy;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ContactValidationCommand contactValidationCommand = (ContactValidationCommand) o;
    return Objects.equals(this.category, contactValidationCommand.category) &&
        Objects.equals(this.termsVersion, contactValidationCommand.termsVersion) &&
        Objects.equals(this.validatedOn, contactValidationCommand.validatedOn) &&
        Objects.equals(this.validatedBy, contactValidationCommand.validatedBy);
  }

  @Override
  public int hashCode() {
    return Objects.hash(category, termsVersion, validatedOn, validatedBy);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ContactValidationCommand {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    termsVersion: ").append(toIndentedString(termsVersion)).append("\n");
    sb.append("    validatedOn: ").append(toIndentedString(validatedOn)).append("\n");
    sb.append("    validatedBy: ").append(toIndentedString(validatedBy)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("category", "termsVersion", "validatedOn", "validatedBy"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("category", "termsVersion", "validatedBy"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ContactValidationCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ContactValidationCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ContactValidationCommand is not found in the empty JSON string", ContactValidationCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ContactValidationCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("category").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `category` to be a primitive type in the JSON string but got `%s`", jsonObj.get("category").toString()));
      }
      if (!jsonObj.get("validatedBy").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `validatedBy` to be a primitive type in the JSON string but got `%s`", jsonObj.get("validatedBy").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ContactValidationCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ContactValidationCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ContactValidationCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ContactValidationCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<ContactValidationCommand>() {
           @Override
           public void write(JsonWriter out, ContactValidationCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ContactValidationCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

