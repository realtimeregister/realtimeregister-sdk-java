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
import com.realtimeregister.model.BrandTemplateMedia;
import com.realtimeregister.model.BrandTemplateName;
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
 * A brand template <p>The shape a <code>fields</code> selection answers with: BrandTemplate with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full BrandTemplate and its guarantees back.
 */

public class SparseBrandTemplate {
  static final String SERIALIZED_NAME_CONTEXTS = "contexts";
  @SerializedName(SERIALIZED_NAME_CONTEXTS)
  @Nullable
  private List<String> contexts;

  static final String SERIALIZED_NAME_BRAND = "brand";
  @SerializedName(SERIALIZED_NAME_BRAND)
  @Nullable
  private String brand;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @Nullable
  private BrandTemplateName name;

  static final String SERIALIZED_NAME_SUBJECT = "subject";
  @SerializedName(SERIALIZED_NAME_SUBJECT)
  @Nullable
  private String subject;

  static final String SERIALIZED_NAME_TEXT = "text";
  @SerializedName(SERIALIZED_NAME_TEXT)
  @Nullable
  private String text;

  static final String SERIALIZED_NAME_HTML = "html";
  @SerializedName(SERIALIZED_NAME_HTML)
  @Nullable
  private String html;

  static final String SERIALIZED_NAME_MEDIA = "media";
  @SerializedName(SERIALIZED_NAME_MEDIA)
  @Nullable
  private Map<String, BrandTemplateMedia> media;

  public SparseBrandTemplate() {
  }

  public SparseBrandTemplate contexts(@Nullable List<String> contexts) {
    this.contexts = contexts;
    return this;
  }

  public SparseBrandTemplate addContextsItem(String contextsItem) {
    if (this.contexts == null) {
      this.contexts = new ArrayList<>();
    }
    this.contexts.add(contextsItem);
    return this;
  }

  /**
   * List of contexts in which this template can be used, "base" is the default, other contexts specify specific registries with a different base template
   * @return contexts
   */
  @Nullable
  public List<String> getContexts() {
    return contexts;
  }

  public void setContexts(@Nullable List<String> contexts) {
    this.contexts = contexts;
  }


  public SparseBrandTemplate brand(@Nullable String brand) {
    this.brand = brand;
    return this;
  }

  /**
   * The handle of the brand the template belongs to
   * @return brand
   */
  @Nullable
  public String getBrand() {
    return brand;
  }

  public void setBrand(@Nullable String brand) {
    this.brand = brand;
  }


  public SparseBrandTemplate name(@Nullable BrandTemplateName name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the template
   * @return name
   */
  @Nullable
  public BrandTemplateName getName() {
    return name;
  }

  public void setName(@Nullable BrandTemplateName name) {
    this.name = name;
  }


  public SparseBrandTemplate subject(@Nullable String subject) {
    this.subject = subject;
    return this;
  }

  /**
   * The subject, in case of a mail template
   * @return subject
   */
  @Nullable
  public String getSubject() {
    return subject;
  }

  public void setSubject(@Nullable String subject) {
    this.subject = subject;
  }


  public SparseBrandTemplate text(@Nullable String text) {
    this.text = text;
    return this;
  }

  /**
   * The plain text template, in case of a mail template
   * @return text
   */
  @Nullable
  public String getText() {
    return text;
  }

  public void setText(@Nullable String text) {
    this.text = text;
  }


  public SparseBrandTemplate html(@Nullable String html) {
    this.html = html;
    return this;
  }

  /**
   * The HTML template
   * @return html
   */
  @Nullable
  public String getHtml() {
    return html;
  }

  public void setHtml(@Nullable String html) {
    this.html = html;
  }


  public SparseBrandTemplate media(@Nullable Map<String, BrandTemplateMedia> media) {
    this.media = media;
    return this;
  }

  public SparseBrandTemplate putMediaItem(String key, BrandTemplateMedia mediaItem) {
    if (this.media == null) {
      this.media = new HashMap<>();
    }
    this.media.put(key, mediaItem);
    return this;
  }

  /**
   * Media embedded in the template, keyed by name
   * @return media
   */
  @Nullable
  public Map<String, BrandTemplateMedia> getMedia() {
    return media;
  }

  public void setMedia(@Nullable Map<String, BrandTemplateMedia> media) {
    this.media = media;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseBrandTemplate sparseBrandTemplate = (SparseBrandTemplate) o;
    return Objects.equals(this.contexts, sparseBrandTemplate.contexts) &&
        Objects.equals(this.brand, sparseBrandTemplate.brand) &&
        Objects.equals(this.name, sparseBrandTemplate.name) &&
        Objects.equals(this.subject, sparseBrandTemplate.subject) &&
        Objects.equals(this.text, sparseBrandTemplate.text) &&
        Objects.equals(this.html, sparseBrandTemplate.html) &&
        Objects.equals(this.media, sparseBrandTemplate.media);
  }

  @Override
  public int hashCode() {
    return Objects.hash(contexts, brand, name, subject, text, html, media);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseBrandTemplate {\n");
    sb.append("    contexts: ").append(toIndentedString(contexts)).append("\n");
    sb.append("    brand: ").append(toIndentedString(brand)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    subject: ").append(toIndentedString(subject)).append("\n");
    sb.append("    text: ").append(toIndentedString(text)).append("\n");
    sb.append("    html: ").append(toIndentedString(html)).append("\n");
    sb.append("    media: ").append(toIndentedString(media)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("contexts", "brand", "name", "subject", "text", "html", "media"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseBrandTemplate
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseBrandTemplate.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseBrandTemplate is not found in the empty JSON string", SparseBrandTemplate.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the optional json data is an array if present
      if (jsonObj.get("contexts") != null && !jsonObj.get("contexts").isJsonNull() && !jsonObj.get("contexts").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `contexts` to be an array in the JSON string but got `%s`", jsonObj.get("contexts").toString()));
      }
      if ((jsonObj.get("brand") != null && !jsonObj.get("brand").isJsonNull()) && !jsonObj.get("brand").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `brand` to be a primitive type in the JSON string but got `%s`", jsonObj.get("brand").toString()));
      }
      // validate the optional field `name`
      if (jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) {
        BrandTemplateName.validateJsonElement(jsonObj.get("name"));
      }
      if ((jsonObj.get("subject") != null && !jsonObj.get("subject").isJsonNull()) && !jsonObj.get("subject").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `subject` to be a primitive type in the JSON string but got `%s`", jsonObj.get("subject").toString()));
      }
      if ((jsonObj.get("text") != null && !jsonObj.get("text").isJsonNull()) && !jsonObj.get("text").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `text` to be a primitive type in the JSON string but got `%s`", jsonObj.get("text").toString()));
      }
      if ((jsonObj.get("html") != null && !jsonObj.get("html").isJsonNull()) && !jsonObj.get("html").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `html` to be a primitive type in the JSON string but got `%s`", jsonObj.get("html").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseBrandTemplate.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseBrandTemplate' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseBrandTemplate> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseBrandTemplate.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseBrandTemplate>() {
           @Override
           public void write(JsonWriter out, SparseBrandTemplate value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseBrandTemplate read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

