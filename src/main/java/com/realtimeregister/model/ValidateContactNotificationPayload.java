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
import com.realtimeregister.model.NotificationPayload;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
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
 * The payload of a generic Notification with eventType ValidateContactEvent
 */

public class ValidateContactNotificationPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_INCLUDED_DOMAINS = "includedDomains";
  @SerializedName(SERIALIZED_NAME_INCLUDED_DOMAINS)
  @Nullable
  private List<String> includedDomains;

  public ValidateContactNotificationPayload() {
  }

  public ValidateContactNotificationPayload includedDomains(@Nullable List<String> includedDomains) {
    this.includedDomains = includedDomains;
    return this;
  }

  public ValidateContactNotificationPayload addIncludedDomainsItem(String includedDomainsItem) {
    if (this.includedDomains == null) {
      this.includedDomains = new ArrayList<>();
    }
    this.includedDomains.add(includedDomainsItem);
    return this;
  }

  /**
   * The domains that were pending the validation of the contact when it completed
   * @return includedDomains
   */
  @Nullable
  public List<String> getIncludedDomains() {
    return includedDomains;
  }

  public void setIncludedDomains(@Nullable List<String> includedDomains) {
    this.includedDomains = includedDomains;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ValidateContactNotificationPayload validateContactNotificationPayload = (ValidateContactNotificationPayload) o;
    return Objects.equals(this.includedDomains, validateContactNotificationPayload.includedDomains) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(includedDomains, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ValidateContactNotificationPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    includedDomains: ").append(toIndentedString(includedDomains)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "includedDomains"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ValidateContactNotificationPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ValidateContactNotificationPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ValidateContactNotificationPayload is not found in the empty JSON string", ValidateContactNotificationPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the optional json data is an array if present
      if (jsonObj.get("includedDomains") != null && !jsonObj.get("includedDomains").isJsonNull() && !jsonObj.get("includedDomains").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `includedDomains` to be an array in the JSON string but got `%s`", jsonObj.get("includedDomains").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ValidateContactNotificationPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ValidateContactNotificationPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ValidateContactNotificationPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ValidateContactNotificationPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<ValidateContactNotificationPayload>() {
           @Override
           public void write(JsonWriter out, ValidateContactNotificationPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ValidateContactNotificationPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

