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
import com.realtimeregister.model.AbuseDomainNotificationIndicator;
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
 * The payload of an AbuseDomainEvent: the abuse indicators found for the domain
 */

public class AbuseDomainNotificationPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_INDICATORS = "indicators";
  @SerializedName(SERIALIZED_NAME_INDICATORS)
  private List<AbuseDomainNotificationIndicator> indicators;

  public AbuseDomainNotificationPayload() {
  }

  public AbuseDomainNotificationPayload indicators(List<AbuseDomainNotificationIndicator> indicators) {
    this.indicators = indicators;
    return this;
  }

  public AbuseDomainNotificationPayload addIndicatorsItem(AbuseDomainNotificationIndicator indicatorsItem) {
    if (this.indicators == null) {
      this.indicators = new ArrayList<>();
    }
    this.indicators.add(indicatorsItem);
    return this;
  }

  /**
   * The abuse indicators found for the domain
   * @return indicators
   */
  public List<AbuseDomainNotificationIndicator> getIndicators() {
    return indicators;
  }

  public void setIndicators(List<AbuseDomainNotificationIndicator> indicators) {
    this.indicators = indicators;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AbuseDomainNotificationPayload abuseDomainNotificationPayload = (AbuseDomainNotificationPayload) o;
    return Objects.equals(this.indicators, abuseDomainNotificationPayload.indicators) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(indicators, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AbuseDomainNotificationPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    indicators: ").append(toIndentedString(indicators)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "indicators"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("indicators"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to AbuseDomainNotificationPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!AbuseDomainNotificationPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in AbuseDomainNotificationPayload is not found in the empty JSON string", AbuseDomainNotificationPayload.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : AbuseDomainNotificationPayload.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (jsonObj.get("indicators") != null) {
        if (!jsonObj.get("indicators").isJsonArray()) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `indicators` to be an array in the JSON string but got `%s`", jsonObj.get("indicators").toString()));
        }
        JsonArray jsonArrayindicators = jsonObj.getAsJsonArray("indicators");
        // validate the required field `indicators` (array)
        for (int i = 0; i < jsonArrayindicators.size(); i++) {
          AbuseDomainNotificationIndicator.validateJsonElement(jsonArrayindicators.get(i));
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!AbuseDomainNotificationPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'AbuseDomainNotificationPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<AbuseDomainNotificationPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(AbuseDomainNotificationPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<AbuseDomainNotificationPayload>() {
           @Override
           public void write(JsonWriter out, AbuseDomainNotificationPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public AbuseDomainNotificationPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

