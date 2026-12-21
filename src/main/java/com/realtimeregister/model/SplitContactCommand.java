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
 * Command to split a contact.
 */

public class SplitContactCommand {
  static final String SERIALIZED_NAME_NEW_HANDLE = "newHandle";
  @SerializedName(SERIALIZED_NAME_NEW_HANDLE)
  private String newHandle;

  static final String SERIALIZED_NAME_REGISTRIES = "registries";
  @SerializedName(SERIALIZED_NAME_REGISTRIES)
  @Nullable
  private List<String> registries;

  public SplitContactCommand() {
  }

  public SplitContactCommand newHandle(String newHandle) {
    this.newHandle = newHandle;
    return this;
  }

  /**
   * The handle for the new contact
   * @return newHandle
   */
  public String getNewHandle() {
    return newHandle;
  }

  public void setNewHandle(String newHandle) {
    this.newHandle = newHandle;
  }


  public SplitContactCommand registries(@Nullable List<String> registries) {
    this.registries = registries;
    return this;
  }

  public SplitContactCommand addRegistriesItem(String registriesItem) {
    if (this.registries == null) {
      this.registries = new ArrayList<>();
    }
    this.registries.add(registriesItem);
    return this;
  }

  /**
   * The registries to move to the new contact
   * @return registries
   */
  @Nullable
  public List<String> getRegistries() {
    return registries;
  }

  public void setRegistries(@Nullable List<String> registries) {
    this.registries = registries;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SplitContactCommand splitContactCommand = (SplitContactCommand) o;
    return Objects.equals(this.newHandle, splitContactCommand.newHandle) &&
        Objects.equals(this.registries, splitContactCommand.registries);
  }

  @Override
  public int hashCode() {
    return Objects.hash(newHandle, registries);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SplitContactCommand {\n");
    sb.append("    newHandle: ").append(toIndentedString(newHandle)).append("\n");
    sb.append("    registries: ").append(toIndentedString(registries)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("newHandle", "registries"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("newHandle"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SplitContactCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SplitContactCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SplitContactCommand is not found in the empty JSON string", SplitContactCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : SplitContactCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("newHandle").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `newHandle` to be a primitive type in the JSON string but got `%s`", jsonObj.get("newHandle").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("registries") != null && !jsonObj.get("registries").isJsonNull() && !jsonObj.get("registries").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registries` to be an array in the JSON string but got `%s`", jsonObj.get("registries").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SplitContactCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SplitContactCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SplitContactCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SplitContactCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<SplitContactCommand>() {
           @Override
           public void write(JsonWriter out, SplitContactCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SplitContactCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

