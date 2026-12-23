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
import com.realtimeregister.model.ContactIntendedUsage;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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
 * Command to add registry-specific properties to a contact.
 */

public class AddContactRegistryPropertiesCommand {
  static final String SERIALIZED_NAME_PROPERTIES = "properties";
  @SerializedName(SERIALIZED_NAME_PROPERTIES)
  private Map<String, String> properties;

  static final String SERIALIZED_NAME_INTENDED_USAGE = "intendedUsage";
  @SerializedName(SERIALIZED_NAME_INTENDED_USAGE)
  @Nullable
  private ContactIntendedUsage intendedUsage;

  public AddContactRegistryPropertiesCommand() {
  }

  public AddContactRegistryPropertiesCommand properties(Map<String, String> properties) {
    this.properties = properties;
    return this;
  }

  public AddContactRegistryPropertiesCommand putPropertiesItem(String key, String propertiesItem) {
    if (this.properties == null) {
      this.properties = new HashMap<>();
    }
    this.properties.put(key, propertiesItem);
    return this;
  }

  /**
   * Contact registry properties, map of property name and property value
   * @return properties
   */
  public Map<String, String> getProperties() {
    return properties;
  }

  public void setProperties(Map<String, String> properties) {
    this.properties = properties;
  }


  public AddContactRegistryPropertiesCommand intendedUsage(@Nullable ContactIntendedUsage intendedUsage) {
    this.intendedUsage = intendedUsage;
    return this;
  }

  /**
   * The intended usage for the contact, defaults to "REGISTRANT"
   * @return intendedUsage
   */
  @Nullable
  public ContactIntendedUsage getIntendedUsage() {
    return intendedUsage;
  }

  public void setIntendedUsage(@Nullable ContactIntendedUsage intendedUsage) {
    this.intendedUsage = intendedUsage;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AddContactRegistryPropertiesCommand addContactRegistryPropertiesCommand = (AddContactRegistryPropertiesCommand) o;
    return Objects.equals(this.properties, addContactRegistryPropertiesCommand.properties) &&
        Objects.equals(this.intendedUsage, addContactRegistryPropertiesCommand.intendedUsage);
  }

  @Override
  public int hashCode() {
    return Objects.hash(properties, intendedUsage);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AddContactRegistryPropertiesCommand {\n");
    sb.append("    properties: ").append(toIndentedString(properties)).append("\n");
    sb.append("    intendedUsage: ").append(toIndentedString(intendedUsage)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("properties", "intendedUsage"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("properties"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to AddContactRegistryPropertiesCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!AddContactRegistryPropertiesCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in AddContactRegistryPropertiesCommand is not found in the empty JSON string", AddContactRegistryPropertiesCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : AddContactRegistryPropertiesCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `intendedUsage`
      if (jsonObj.get("intendedUsage") != null && !jsonObj.get("intendedUsage").isJsonNull()) {
        ContactIntendedUsage.validateJsonElement(jsonObj.get("intendedUsage"));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!AddContactRegistryPropertiesCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'AddContactRegistryPropertiesCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<AddContactRegistryPropertiesCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(AddContactRegistryPropertiesCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<AddContactRegistryPropertiesCommand>() {
           @Override
           public void write(JsonWriter out, AddContactRegistryPropertiesCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public AddContactRegistryPropertiesCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

