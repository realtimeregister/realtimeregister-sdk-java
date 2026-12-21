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
import com.realtimeregister.model.DnsRecordType;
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
 * A DNS record
 */

public class DnsRecordCommand {
  static final String SERIALIZED_NAME_TYPE = "type";
  @SerializedName(SERIALIZED_NAME_TYPE)
  private DnsRecordType type;

  static final String SERIALIZED_NAME_CONTENT = "content";
  @SerializedName(SERIALIZED_NAME_CONTENT)
  private String content;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  private String name;

  static final String SERIALIZED_NAME_TTL = "ttl";
  @SerializedName(SERIALIZED_NAME_TTL)
  @Nullable
  private Integer ttl;

  static final String SERIALIZED_NAME_PRIO = "prio";
  @SerializedName(SERIALIZED_NAME_PRIO)
  @Nullable
  private Integer prio;

  public DnsRecordCommand() {
  }

  public DnsRecordCommand type(DnsRecordType type) {
    this.type = type;
    return this;
  }

  /**
   * The record type
   * @return type
   */
  public DnsRecordType getType() {
    return type;
  }

  public void setType(DnsRecordType type) {
    this.type = type;
  }


  public DnsRecordCommand content(String content) {
    this.content = content;
    return this;
  }

  /**
   * Type specific content of the record
   * @return content
   */
  public String getContent() {
    return content;
  }

  public void setContent(String content) {
    this.content = content;
  }


  public DnsRecordCommand name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The record name. ##DOMAIN## will be replaced by the domain name to which this template will be applied
   * @return name
   */
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  public DnsRecordCommand ttl(@Nullable Integer ttl) {
    this.ttl = ttl;
    return this;
  }

  /**
   * The duration that the record may be cached, in seconds (if not set, the default ttl of the template is used)
   * minimum: 60
   * maximum: 2419200
   * @return ttl
   */
  @Nullable
  public Integer getTtl() {
    return ttl;
  }

  public void setTtl(@Nullable Integer ttl) {
    this.ttl = ttl;
  }


  public DnsRecordCommand prio(@Nullable Integer prio) {
    this.prio = prio;
    return this;
  }

  /**
   * The priority, mandatory if "type" is MX or SRV
   * minimum: 0
   * maximum: 65535
   * @return prio
   */
  @Nullable
  public Integer getPrio() {
    return prio;
  }

  public void setPrio(@Nullable Integer prio) {
    this.prio = prio;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DnsRecordCommand dnsRecordCommand = (DnsRecordCommand) o;
    return Objects.equals(this.type, dnsRecordCommand.type) &&
        Objects.equals(this.content, dnsRecordCommand.content) &&
        Objects.equals(this.name, dnsRecordCommand.name) &&
        Objects.equals(this.ttl, dnsRecordCommand.ttl) &&
        Objects.equals(this.prio, dnsRecordCommand.prio);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, content, name, ttl, prio);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DnsRecordCommand {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    content: ").append(toIndentedString(content)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    ttl: ").append(toIndentedString(ttl)).append("\n");
    sb.append("    prio: ").append(toIndentedString(prio)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "content", "name", "ttl", "prio"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "content", "name"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DnsRecordCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DnsRecordCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DnsRecordCommand is not found in the empty JSON string", DnsRecordCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DnsRecordCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `type`
      DnsRecordType.validateJsonElement(jsonObj.get("type"));
      if (!jsonObj.get("content").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `content` to be a primitive type in the JSON string but got `%s`", jsonObj.get("content").toString()));
      }
      if (!jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DnsRecordCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DnsRecordCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DnsRecordCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DnsRecordCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<DnsRecordCommand>() {
           @Override
           public void write(JsonWriter out, DnsRecordCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DnsRecordCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

