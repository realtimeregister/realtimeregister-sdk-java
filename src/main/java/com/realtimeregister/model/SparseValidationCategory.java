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
import com.realtimeregister.model.ValidationTerms;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashSet;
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
 * A contact validation category <p>The shape a <code>fields</code> selection answers with: ValidationCategory with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full ValidationCategory and its guarantees back.
 */

public class SparseValidationCategory {
  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  static final String SERIALIZED_NAME_DESCRIPTION = "description";
  @SerializedName(SERIALIZED_NAME_DESCRIPTION)
  @Nullable
  private String description;

  static final String SERIALIZED_NAME_FIELDS = "fields";
  @SerializedName(SERIALIZED_NAME_FIELDS)
  @Nullable
  private Set<String> fields;

  static final String SERIALIZED_NAME_TERMS = "terms";
  @SerializedName(SERIALIZED_NAME_TERMS)
  @Nullable
  private Set<ValidationTerms> terms;

  static final String SERIALIZED_NAME_MAX_AGE = "maxAge";
  @SerializedName(SERIALIZED_NAME_MAX_AGE)
  @Nullable
  private Integer maxAge;

  public SparseValidationCategory() {
  }

  public SparseValidationCategory name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * The validation category name
   * @return name
   */
  @Nullable
  public String getName() {
    return name;
  }

  public void setName(@Nullable String name) {
    this.name = name;
  }


  public SparseValidationCategory description(@Nullable String description) {
    this.description = description;
    return this;
  }

  /**
   * The description of the validation category
   * @return description
   */
  @Nullable
  public String getDescription() {
    return description;
  }

  public void setDescription(@Nullable String description) {
    this.description = description;
  }


  public SparseValidationCategory fields(@Nullable Set<String> fields) {
    this.fields = fields;
    return this;
  }

  public SparseValidationCategory addFieldsItem(String fieldsItem) {
    if (this.fields == null) {
      this.fields = new LinkedHashSet<>();
    }
    this.fields.add(fieldsItem);
    return this;
  }

  /**
   * The contact fields which have to be validated, left out for a category that only requires accepting its terms
   * @return fields
   */
  @Nullable
  public Set<String> getFields() {
    return fields;
  }

  public void setFields(@Nullable Set<String> fields) {
    this.fields = fields;
  }


  public SparseValidationCategory terms(@Nullable Set<ValidationTerms> terms) {
    this.terms = terms;
    return this;
  }

  public SparseValidationCategory addTermsItem(ValidationTerms termsItem) {
    if (this.terms == null) {
      this.terms = new LinkedHashSet<>();
    }
    this.terms.add(termsItem);
    return this;
  }

  /**
   * The terms and conditions for the validation category
   * @return terms
   */
  @Nullable
  public Set<ValidationTerms> getTerms() {
    return terms;
  }

  public void setTerms(@Nullable Set<ValidationTerms> terms) {
    this.terms = terms;
  }


  public SparseValidationCategory maxAge(@Nullable Integer maxAge) {
    this.maxAge = maxAge;
    return this;
  }

  /**
   * The maximum age of a validation in days, after which the contact has to be validated again
   * @return maxAge
   */
  @Nullable
  public Integer getMaxAge() {
    return maxAge;
  }

  public void setMaxAge(@Nullable Integer maxAge) {
    this.maxAge = maxAge;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseValidationCategory sparseValidationCategory = (SparseValidationCategory) o;
    return Objects.equals(this.name, sparseValidationCategory.name) &&
        Objects.equals(this.description, sparseValidationCategory.description) &&
        Objects.equals(this.fields, sparseValidationCategory.fields) &&
        Objects.equals(this.terms, sparseValidationCategory.terms) &&
        Objects.equals(this.maxAge, sparseValidationCategory.maxAge);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, description, fields, terms, maxAge);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseValidationCategory {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    description: ").append(toIndentedString(description)).append("\n");
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
    sb.append("    terms: ").append(toIndentedString(terms)).append("\n");
    sb.append("    maxAge: ").append(toIndentedString(maxAge)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("name", "description", "fields", "terms", "maxAge"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseValidationCategory
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseValidationCategory.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseValidationCategory is not found in the empty JSON string", SparseValidationCategory.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("description") != null && !jsonObj.get("description").isJsonNull()) && !jsonObj.get("description").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `description` to be a primitive type in the JSON string but got `%s`", jsonObj.get("description").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("fields") != null && !jsonObj.get("fields").isJsonNull() && !jsonObj.get("fields").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fields` to be an array in the JSON string but got `%s`", jsonObj.get("fields").toString()));
      }
      if (jsonObj.get("terms") != null && !jsonObj.get("terms").isJsonNull()) {
        JsonArray jsonArrayterms = jsonObj.getAsJsonArray("terms");
        if (jsonArrayterms != null) {
          // ensure the json data is an array
          if (!jsonObj.get("terms").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `terms` to be an array in the JSON string but got `%s`", jsonObj.get("terms").toString()));
          }

          // validate the optional field `terms` (array)
          for (int i = 0; i < jsonArrayterms.size(); i++) {
            ValidationTerms.validateJsonElement(jsonArrayterms.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseValidationCategory.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseValidationCategory' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseValidationCategory> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseValidationCategory.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseValidationCategory>() {
           @Override
           public void write(JsonWriter out, SparseValidationCategory value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseValidationCategory read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

