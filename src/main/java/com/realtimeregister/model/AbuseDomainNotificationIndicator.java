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
 * An abuse indicator found for a domain
 */

public class AbuseDomainNotificationIndicator {
  static final String SERIALIZED_NAME_CATEGORY = "category";
  @SerializedName(SERIALIZED_NAME_CATEGORY)
  private String category;

  static final String SERIALIZED_NAME_DETAILS = "details";
  @SerializedName(SERIALIZED_NAME_DETAILS)
  @Nullable
  private String details;

  static final String SERIALIZED_NAME_FEED = "feed";
  @SerializedName(SERIALIZED_NAME_FEED)
  private String feed;

  static final String SERIALIZED_NAME_INDICATOR = "indicator";
  @SerializedName(SERIALIZED_NAME_INDICATOR)
  private String indicator;

  static final String SERIALIZED_NAME_RISK = "risk";
  @SerializedName(SERIALIZED_NAME_RISK)
  private String risk;

  static final String SERIALIZED_NAME_TYPE = "type";
  @SerializedName(SERIALIZED_NAME_TYPE)
  private String type;

  public AbuseDomainNotificationIndicator() {
  }

  public AbuseDomainNotificationIndicator category(String category) {
    this.category = category;
    return this;
  }

  /**
   * The category of the abuse
   * @return category
   */
  public String getCategory() {
    return category;
  }

  public void setCategory(String category) {
    this.category = category;
  }


  public AbuseDomainNotificationIndicator details(@Nullable String details) {
    this.details = details;
    return this;
  }

  /**
   * A URL with the details of the abuse
   * @return details
   */
  @Nullable
  public String getDetails() {
    return details;
  }

  public void setDetails(@Nullable String details) {
    this.details = details;
  }


  public AbuseDomainNotificationIndicator feed(String feed) {
    this.feed = feed;
    return this;
  }

  /**
   * The name of the feed that reported the abuse
   * @return feed
   */
  public String getFeed() {
    return feed;
  }

  public void setFeed(String feed) {
    this.feed = feed;
  }


  public AbuseDomainNotificationIndicator indicator(String indicator) {
    this.indicator = indicator;
    return this;
  }

  /**
   * The indicator, for example the URL that was flagged
   * @return indicator
   */
  public String getIndicator() {
    return indicator;
  }

  public void setIndicator(String indicator) {
    this.indicator = indicator;
  }


  public AbuseDomainNotificationIndicator risk(String risk) {
    this.risk = risk;
    return this;
  }

  /**
   * The risk level
   * @return risk
   */
  public String getRisk() {
    return risk;
  }

  public void setRisk(String risk) {
    this.risk = risk;
  }


  public AbuseDomainNotificationIndicator type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The type of the indicator
   * @return type
   */
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AbuseDomainNotificationIndicator abuseDomainNotificationIndicator = (AbuseDomainNotificationIndicator) o;
    return Objects.equals(this.category, abuseDomainNotificationIndicator.category) &&
        Objects.equals(this.details, abuseDomainNotificationIndicator.details) &&
        Objects.equals(this.feed, abuseDomainNotificationIndicator.feed) &&
        Objects.equals(this.indicator, abuseDomainNotificationIndicator.indicator) &&
        Objects.equals(this.risk, abuseDomainNotificationIndicator.risk) &&
        Objects.equals(this.type, abuseDomainNotificationIndicator.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(category, details, feed, indicator, risk, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AbuseDomainNotificationIndicator {\n");
    sb.append("    category: ").append(toIndentedString(category)).append("\n");
    sb.append("    details: ").append(toIndentedString(details)).append("\n");
    sb.append("    feed: ").append(toIndentedString(feed)).append("\n");
    sb.append("    indicator: ").append(toIndentedString(indicator)).append("\n");
    sb.append("    risk: ").append(toIndentedString(risk)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("category", "details", "feed", "indicator", "risk", "type"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("category", "feed", "indicator", "risk", "type"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to AbuseDomainNotificationIndicator
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!AbuseDomainNotificationIndicator.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in AbuseDomainNotificationIndicator is not found in the empty JSON string", AbuseDomainNotificationIndicator.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : AbuseDomainNotificationIndicator.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("category").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `category` to be a primitive type in the JSON string but got `%s`", jsonObj.get("category").toString()));
      }
      if ((jsonObj.get("details") != null && !jsonObj.get("details").isJsonNull()) && !jsonObj.get("details").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `details` to be a primitive type in the JSON string but got `%s`", jsonObj.get("details").toString()));
      }
      if (!jsonObj.get("feed").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `feed` to be a primitive type in the JSON string but got `%s`", jsonObj.get("feed").toString()));
      }
      if (!jsonObj.get("indicator").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `indicator` to be a primitive type in the JSON string but got `%s`", jsonObj.get("indicator").toString()));
      }
      if (!jsonObj.get("risk").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `risk` to be a primitive type in the JSON string but got `%s`", jsonObj.get("risk").toString()));
      }
      if (!jsonObj.get("type").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObj.get("type").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!AbuseDomainNotificationIndicator.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'AbuseDomainNotificationIndicator' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<AbuseDomainNotificationIndicator> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(AbuseDomainNotificationIndicator.class));

       return (TypeAdapter<T>) new TypeAdapter<AbuseDomainNotificationIndicator>() {
           @Override
           public void write(JsonWriter out, AbuseDomainNotificationIndicator value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public AbuseDomainNotificationIndicator read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

