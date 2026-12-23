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
import com.realtimeregister.model.ValidateContactVerificationCommand;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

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
 * Command to validate a contact.
 */

public class ValidateContactCommand {
  static final String SERIALIZED_NAME_CATEGORIES = "categories";
  @SerializedName(SERIALIZED_NAME_CATEGORIES)
  @Nullable
  private Set<String> categories;

  static final String SERIALIZED_NAME_VERIFICATIONS = "verifications";
  @SerializedName(SERIALIZED_NAME_VERIFICATIONS)
  @Nullable
  private List<ValidateContactVerificationCommand> verifications;

  public ValidateContactCommand() {
  }

  public ValidateContactCommand categories(@Nullable Set<String> categories) {
    this.categories = categories;
    return this;
  }

  public ValidateContactCommand addCategoriesItem(String categoriesItem) {
    if (this.categories == null) {
      this.categories = new LinkedHashSet<>();
    }
    this.categories.add(categoriesItem);
    return this;
  }

  /**
   * List of categories to validate, may be omitted when verifications are given
   * @return categories
   */
  @Nullable
  public Set<String> getCategories() {
    return categories;
  }

  public void setCategories(@Nullable Set<String> categories) {
    this.categories = categories;
  }


  public ValidateContactCommand verifications(@Nullable List<ValidateContactVerificationCommand> verifications) {
    this.verifications = verifications;
    return this;
  }

  public ValidateContactCommand addVerificationsItem(ValidateContactVerificationCommand verificationsItem) {
    if (this.verifications == null) {
      this.verifications = new ArrayList<>();
    }
    this.verifications.add(verificationsItem);
    return this;
  }

  /**
   * List of verifications to request, may be omitted when categories are given
   * @return verifications
   */
  @Nullable
  public List<ValidateContactVerificationCommand> getVerifications() {
    return verifications;
  }

  public void setVerifications(@Nullable List<ValidateContactVerificationCommand> verifications) {
    this.verifications = verifications;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ValidateContactCommand validateContactCommand = (ValidateContactCommand) o;
    return Objects.equals(this.categories, validateContactCommand.categories) &&
        Objects.equals(this.verifications, validateContactCommand.verifications);
  }

  @Override
  public int hashCode() {
    return Objects.hash(categories, verifications);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ValidateContactCommand {\n");
    sb.append("    categories: ").append(toIndentedString(categories)).append("\n");
    sb.append("    verifications: ").append(toIndentedString(verifications)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("categories", "verifications"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ValidateContactCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ValidateContactCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ValidateContactCommand is not found in the empty JSON string", ValidateContactCommand.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the optional json data is an array if present
      if (jsonObj.get("categories") != null && !jsonObj.get("categories").isJsonNull() && !jsonObj.get("categories").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `categories` to be an array in the JSON string but got `%s`", jsonObj.get("categories").toString()));
      }
      if (jsonObj.get("verifications") != null && !jsonObj.get("verifications").isJsonNull()) {
        JsonArray jsonArrayverifications = jsonObj.getAsJsonArray("verifications");
        if (jsonArrayverifications != null) {
          // ensure the json data is an array
          if (!jsonObj.get("verifications").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `verifications` to be an array in the JSON string but got `%s`", jsonObj.get("verifications").toString()));
          }

          // validate the optional field `verifications` (array)
          for (int i = 0; i < jsonArrayverifications.size(); i++) {
            ValidateContactVerificationCommand.validateJsonElement(jsonArrayverifications.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ValidateContactCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ValidateContactCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ValidateContactCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ValidateContactCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<ValidateContactCommand>() {
           @Override
           public void write(JsonWriter out, ValidateContactCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ValidateContactCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

