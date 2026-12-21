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
import com.realtimeregister.model.DnsService;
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
 * DNS zone configuration supplied with a domain command.
 */

public class CommandZone {
  static final String SERIALIZED_NAME_SERVICE = "service";
  @SerializedName(SERIALIZED_NAME_SERVICE)
  @Nullable
  private DnsService service;

  static final String SERIALIZED_NAME_TEMPLATE = "template";
  @SerializedName(SERIALIZED_NAME_TEMPLATE)
  @Nullable
  private String template;

  static final String SERIALIZED_NAME_LINK = "link";
  @SerializedName(SERIALIZED_NAME_LINK)
  @Nullable
  private Boolean link;

  static final String SERIALIZED_NAME_MASTER = "master";
  @SerializedName(SERIALIZED_NAME_MASTER)
  @Nullable
  private String master;

  static final String SERIALIZED_NAME_DNSSEC = "dnssec";
  @SerializedName(SERIALIZED_NAME_DNSSEC)
  @Nullable
  private Boolean dnssec;

  public CommandZone() {
  }

  public CommandZone service(@Nullable DnsService service) {
    this.service = service;
    return this;
  }

  /**
   * DNS service to provision, defaults to BASIC
   * @return service
   */
  @Nullable
  public DnsService getService() {
    return service;
  }

  public void setService(@Nullable DnsService service) {
    this.service = service;
  }


  public CommandZone template(@Nullable String template) {
    this.template = template;
    return this;
  }

  /**
   * In case of a new zone, the template to use
   * @return template
   */
  @Nullable
  public String getTemplate() {
    return template;
  }

  public void setTemplate(@Nullable String template) {
    this.template = template;
  }


  public CommandZone link(@Nullable Boolean link) {
    this.link = link;
    return this;
  }

  /**
   * Unless false, the zone is linked to the template
   * @return link
   */
  @Nullable
  public Boolean getLink() {
    return link;
  }

  public void setLink(@Nullable Boolean link) {
    this.link = link;
  }


  public CommandZone master(@Nullable String master) {
    this.master = master;
    return this;
  }

  /**
   * In case of a new zone, the IP address of the (hidden) master
   * @return master
   */
  @Nullable
  public String getMaster() {
    return master;
  }

  public void setMaster(@Nullable String master) {
    this.master = master;
  }


  public CommandZone dnssec(@Nullable Boolean dnssec) {
    this.dnssec = dnssec;
    return this;
  }

  /**
   * In case of a new zone, provision zone with DNSSEC
   * @return dnssec
   */
  @Nullable
  public Boolean getDnssec() {
    return dnssec;
  }

  public void setDnssec(@Nullable Boolean dnssec) {
    this.dnssec = dnssec;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CommandZone commandZone = (CommandZone) o;
    return Objects.equals(this.service, commandZone.service) &&
        Objects.equals(this.template, commandZone.template) &&
        Objects.equals(this.link, commandZone.link) &&
        Objects.equals(this.master, commandZone.master) &&
        Objects.equals(this.dnssec, commandZone.dnssec);
  }

  @Override
  public int hashCode() {
    return Objects.hash(service, template, link, master, dnssec);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CommandZone {\n");
    sb.append("    service: ").append(toIndentedString(service)).append("\n");
    sb.append("    template: ").append(toIndentedString(template)).append("\n");
    sb.append("    link: ").append(toIndentedString(link)).append("\n");
    sb.append("    master: ").append(toIndentedString(master)).append("\n");
    sb.append("    dnssec: ").append(toIndentedString(dnssec)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("service", "template", "link", "master", "dnssec"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CommandZone
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CommandZone.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CommandZone is not found in the empty JSON string", CommandZone.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `service`
      if (jsonObj.get("service") != null && !jsonObj.get("service").isJsonNull()) {
        DnsService.validateJsonElement(jsonObj.get("service"));
      }
      if ((jsonObj.get("template") != null && !jsonObj.get("template").isJsonNull()) && !jsonObj.get("template").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `template` to be a primitive type in the JSON string but got `%s`", jsonObj.get("template").toString()));
      }
      if ((jsonObj.get("master") != null && !jsonObj.get("master").isJsonNull()) && !jsonObj.get("master").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `master` to be a primitive type in the JSON string but got `%s`", jsonObj.get("master").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CommandZone.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CommandZone' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CommandZone> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CommandZone.class));

       return (TypeAdapter<T>) new TypeAdapter<CommandZone>() {
           @Override
           public void write(JsonWriter out, CommandZone value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CommandZone read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

