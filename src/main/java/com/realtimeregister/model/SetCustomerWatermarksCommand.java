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
 * The command of a billing watermarks process.
 */

public class SetCustomerWatermarksCommand {
  static final String SERIALIZED_NAME_WATERMARKS = "watermarks";
  @SerializedName(SERIALIZED_NAME_WATERMARKS)
  @Nullable
  private Set<Long> watermarks;

  public SetCustomerWatermarksCommand() {
  }

  public SetCustomerWatermarksCommand watermarks(@Nullable Set<Long> watermarks) {
    this.watermarks = watermarks;
    return this;
  }

  public SetCustomerWatermarksCommand addWatermarksItem(Long watermarksItem) {
    if (this.watermarks == null) {
      this.watermarks = new LinkedHashSet<>();
    }
    this.watermarks.add(watermarksItem);
    return this;
  }

  /**
   * Get watermarks
   * @return watermarks
   */
  @Nullable
  public Set<Long> getWatermarks() {
    return watermarks;
  }

  public void setWatermarks(@Nullable Set<Long> watermarks) {
    this.watermarks = watermarks;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SetCustomerWatermarksCommand setCustomerWatermarksCommand = (SetCustomerWatermarksCommand) o;
    return Objects.equals(this.watermarks, setCustomerWatermarksCommand.watermarks);
  }

  @Override
  public int hashCode() {
    return Objects.hash(watermarks);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SetCustomerWatermarksCommand {\n");
    sb.append("    watermarks: ").append(toIndentedString(watermarks)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("watermarks"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SetCustomerWatermarksCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SetCustomerWatermarksCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SetCustomerWatermarksCommand is not found in the empty JSON string", SetCustomerWatermarksCommand.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the optional json data is an array if present
      if (jsonObj.get("watermarks") != null && !jsonObj.get("watermarks").isJsonNull() && !jsonObj.get("watermarks").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `watermarks` to be an array in the JSON string but got `%s`", jsonObj.get("watermarks").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SetCustomerWatermarksCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SetCustomerWatermarksCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SetCustomerWatermarksCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SetCustomerWatermarksCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<SetCustomerWatermarksCommand>() {
           @Override
           public void write(JsonWriter out, SetCustomerWatermarksCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SetCustomerWatermarksCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

