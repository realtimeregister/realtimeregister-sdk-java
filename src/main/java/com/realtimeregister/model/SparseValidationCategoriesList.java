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
import com.realtimeregister.model.Pagination;
import com.realtimeregister.model.SparseValidationCategory;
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
 * The response follows the generic listing response format, each item in the entities element is in the response format of the get request <p>The shape a <code>fields</code> selection answers with: ValidationCategoriesList with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full ValidationCategoriesList and its guarantees back.
 */

public class SparseValidationCategoriesList {
  static final String SERIALIZED_NAME_PAGINATION = "pagination";
  @SerializedName(SERIALIZED_NAME_PAGINATION)
  private Pagination pagination;

  static final String SERIALIZED_NAME_ENTITIES = "entities";
  @SerializedName(SERIALIZED_NAME_ENTITIES)
  private List<SparseValidationCategory> entities = new ArrayList<>();

  public SparseValidationCategoriesList() {
  }

  public SparseValidationCategoriesList pagination(Pagination pagination) {
    this.pagination = pagination;
    return this;
  }

  /**
   * Get pagination
   * @return pagination
   */
  public Pagination getPagination() {
    return pagination;
  }

  public void setPagination(Pagination pagination) {
    this.pagination = pagination;
  }


  public SparseValidationCategoriesList entities(List<SparseValidationCategory> entities) {
    this.entities = entities;
    return this;
  }

  public SparseValidationCategoriesList addEntitiesItem(SparseValidationCategory entitiesItem) {
    if (this.entities == null) {
      this.entities = new ArrayList<>();
    }
    this.entities.add(entitiesItem);
    return this;
  }

  /**
   * The validation categories matching the request
   * @return entities
   */
  public List<SparseValidationCategory> getEntities() {
    return entities;
  }

  public void setEntities(List<SparseValidationCategory> entities) {
    this.entities = entities;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseValidationCategoriesList sparseValidationCategoriesList = (SparseValidationCategoriesList) o;
    return Objects.equals(this.pagination, sparseValidationCategoriesList.pagination) &&
        Objects.equals(this.entities, sparseValidationCategoriesList.entities);
  }

  @Override
  public int hashCode() {
    return Objects.hash(pagination, entities);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseValidationCategoriesList {\n");
    sb.append("    pagination: ").append(toIndentedString(pagination)).append("\n");
    sb.append("    entities: ").append(toIndentedString(entities)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("pagination", "entities"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("pagination", "entities"));
    // the api leaves it out when a listing asks for no rows: that reads as no rows
    openapiRequiredFields.remove("entities");
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseValidationCategoriesList
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseValidationCategoriesList.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseValidationCategoriesList is not found in the empty JSON string", SparseValidationCategoriesList.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : SparseValidationCategoriesList.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `pagination`
      Pagination.validateJsonElement(jsonObj.get("pagination"));
      if (jsonObj.get("entities") != null) {
        if (!jsonObj.get("entities").isJsonArray()) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `entities` to be an array in the JSON string but got `%s`", jsonObj.get("entities").toString()));
        }
        JsonArray jsonArrayentities = jsonObj.getAsJsonArray("entities");
        // validate the required field `entities` (array)
        for (int i = 0; i < jsonArrayentities.size(); i++) {
          SparseValidationCategory.validateJsonElement(jsonArrayentities.get(i));
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseValidationCategoriesList.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseValidationCategoriesList' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseValidationCategoriesList> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseValidationCategoriesList.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseValidationCategoriesList>() {
           @Override
           public void write(JsonWriter out, SparseValidationCategoriesList value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseValidationCategoriesList read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

