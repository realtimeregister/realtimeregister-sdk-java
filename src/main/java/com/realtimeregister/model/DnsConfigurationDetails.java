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
import com.realtimeregister.model.SrsError;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
 * The DNS records contain errors.
 */

public class DnsConfigurationDetails extends SrsError {
  static final String SERIALIZED_NAME_ERRORS = "errors";
  @SerializedName(SERIALIZED_NAME_ERRORS)
  @Nullable
  private Map<String, Map<String, List<String>>> errors;

  static final String SERIALIZED_NAME_CONFLICTS = "conflicts";
  @SerializedName(SERIALIZED_NAME_CONFLICTS)
  @Nullable
  private Map<String, Set<Integer>> conflicts;

  public DnsConfigurationDetails() {
  }

  public DnsConfigurationDetails errors(@Nullable Map<String, Map<String, List<String>>> errors) {
    this.errors = errors;
    return this;
  }

  public DnsConfigurationDetails putErrorsItem(String key, Map<String, List<String>> errorsItem) {
    if (this.errors == null) {
      this.errors = new HashMap<>();
    }
    this.errors.put(key, errorsItem);
    return this;
  }

  /**
   * DNS record errors, map of record index in request and the error(s) encounter in the record. The inner map contains the field(s) with the associated error message
   * @return errors
   */
  @Nullable
  public Map<String, Map<String, List<String>>> getErrors() {
    return errors;
  }

  public void setErrors(@Nullable Map<String, Map<String, List<String>>> errors) {
    this.errors = errors;
  }


  public DnsConfigurationDetails conflicts(@Nullable Map<String, Set<Integer>> conflicts) {
    this.conflicts = conflicts;
    return this;
  }

  public DnsConfigurationDetails putConflictsItem(String key, Set<Integer> conflictsItem) {
    if (this.conflicts == null) {
      this.conflicts = new HashMap<>();
    }
    this.conflicts.put(key, conflictsItem);
    return this;
  }

  /**
   * DNS record conflicts, map of record index in request and the list of record indexes of conflicting records
   * @return conflicts
   */
  @Nullable
  public Map<String, Set<Integer>> getConflicts() {
    return conflicts;
  }

  public void setConflicts(@Nullable Map<String, Set<Integer>> conflicts) {
    this.conflicts = conflicts;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DnsConfigurationDetails dnsConfigurationDetails = (DnsConfigurationDetails) o;
    return Objects.equals(this.errors, dnsConfigurationDetails.errors) &&
        Objects.equals(this.conflicts, dnsConfigurationDetails.conflicts) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(errors, conflicts, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DnsConfigurationDetails {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    errors: ").append(toIndentedString(errors)).append("\n");
    sb.append("    conflicts: ").append(toIndentedString(conflicts)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "message", "errors", "conflicts"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "message"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DnsConfigurationDetails
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DnsConfigurationDetails.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DnsConfigurationDetails is not found in the empty JSON string", DnsConfigurationDetails.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DnsConfigurationDetails.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DnsConfigurationDetails.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DnsConfigurationDetails' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DnsConfigurationDetails> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DnsConfigurationDetails.class));

       return (TypeAdapter<T>) new TypeAdapter<DnsConfigurationDetails>() {
           @Override
           public void write(JsonWriter out, DnsConfigurationDetails value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DnsConfigurationDetails read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

