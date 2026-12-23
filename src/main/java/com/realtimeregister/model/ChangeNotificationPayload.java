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
import com.realtimeregister.model.NotificationPayload;
import java.io.IOException;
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
 * The payload of a DomainNotification or TransferDomainNotification, and of a generic Notification with eventType UpdateCustomerEvent, UpdateUserEvent, UserPasswordResetEvent or UpdateContactEvent
 */

public class ChangeNotificationPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_CHANGED_PROPERTIES_MAP = "changedPropertiesMap";
  @SerializedName(SERIALIZED_NAME_CHANGED_PROPERTIES_MAP)
  @Nullable
  private Map<String, List<String>> changedPropertiesMap;

  static final String SERIALIZED_NAME_EMPTY = "empty";
  @SerializedName(SERIALIZED_NAME_EMPTY)
  @Nullable
  private Boolean empty;

  public ChangeNotificationPayload() {
  }

  public ChangeNotificationPayload changedPropertiesMap(@Nullable Map<String, List<String>> changedPropertiesMap) {
    this.changedPropertiesMap = changedPropertiesMap;
    return this;
  }

  public ChangeNotificationPayload putChangedPropertiesMapItem(String key, List<String> changedPropertiesMapItem) {
    if (this.changedPropertiesMap == null) {
      this.changedPropertiesMap = new HashMap<>();
    }
    this.changedPropertiesMap.put(key, changedPropertiesMapItem);
    return this;
  }

  /**
   * The properties that changed, by name: an array of the old and the new value
   * @return changedPropertiesMap
   */
  @Nullable
  public Map<String, List<String>> getChangedPropertiesMap() {
    return changedPropertiesMap;
  }

  public void setChangedPropertiesMap(@Nullable Map<String, List<String>> changedPropertiesMap) {
    this.changedPropertiesMap = changedPropertiesMap;
  }


  public ChangeNotificationPayload empty(@Nullable Boolean empty) {
    this.empty = empty;
    return this;
  }

  /**
   * Whether no property changed
   * @return empty
   */
  @Nullable
  public Boolean getEmpty() {
    return empty;
  }

  public void setEmpty(@Nullable Boolean empty) {
    this.empty = empty;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ChangeNotificationPayload changeNotificationPayload = (ChangeNotificationPayload) o;
    return Objects.equals(this.changedPropertiesMap, changeNotificationPayload.changedPropertiesMap) &&
        Objects.equals(this.empty, changeNotificationPayload.empty) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(changedPropertiesMap, empty, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ChangeNotificationPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    changedPropertiesMap: ").append(toIndentedString(changedPropertiesMap)).append("\n");
    sb.append("    empty: ").append(toIndentedString(empty)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "changedPropertiesMap", "empty"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ChangeNotificationPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ChangeNotificationPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ChangeNotificationPayload is not found in the empty JSON string", ChangeNotificationPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ChangeNotificationPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ChangeNotificationPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ChangeNotificationPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ChangeNotificationPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<ChangeNotificationPayload>() {
           @Override
           public void write(JsonWriter out, ChangeNotificationPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ChangeNotificationPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

