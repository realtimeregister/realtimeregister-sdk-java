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
 * DNS zone configuration supplied with an update-domain command.
 */

public class UpdateDomainCommandZone {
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

  static final String SERIALIZED_NAME_MANAGED = "managed";
  @SerializedName(SERIALIZED_NAME_MANAGED)
  @Nullable
  private Boolean managed;

  public UpdateDomainCommandZone() {
  }

  public UpdateDomainCommandZone service(@Nullable DnsService service) {
    this.service = service;
    return this;
  }

  /**
   * DNS service to provision, defaults to BASIC for new zone, otherwise the service of the existing managed zone
   * @return service
   */
  @Nullable
  public DnsService getService() {
    return service;
  }

  public void setService(@Nullable DnsService service) {
    this.service = service;
  }


  public UpdateDomainCommandZone template(@Nullable String template) {
    this.template = template;
    return this;
  }

  /**
   * The template to use, removes any existing records/master
   * @return template
   */
  @Nullable
  public String getTemplate() {
    return template;
  }

  public void setTemplate(@Nullable String template) {
    this.template = template;
  }


  public UpdateDomainCommandZone link(@Nullable Boolean link) {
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


  public UpdateDomainCommandZone master(@Nullable String master) {
    this.master = master;
    return this;
  }

  /**
   * The IP address of the (hidden) master, removes any existing records/template
   * @return master
   */
  @Nullable
  public String getMaster() {
    return master;
  }

  public void setMaster(@Nullable String master) {
    this.master = master;
  }


  public UpdateDomainCommandZone dnssec(@Nullable Boolean dnssec) {
    this.dnssec = dnssec;
    return this;
  }

  /**
   * DNSSEC signing service for zone
   * @return dnssec
   */
  @Nullable
  public Boolean getDnssec() {
    return dnssec;
  }

  public void setDnssec(@Nullable Boolean dnssec) {
    this.dnssec = dnssec;
  }


  public UpdateDomainCommandZone managed(@Nullable Boolean managed) {
    this.managed = managed;
    return this;
  }

  /**
   * Used to convert a managed zone to unmanaged by specifying as 'false'
   * @return managed
   */
  @Nullable
  public Boolean getManaged() {
    return managed;
  }

  public void setManaged(@Nullable Boolean managed) {
    this.managed = managed;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UpdateDomainCommandZone updateDomainCommandZone = (UpdateDomainCommandZone) o;
    return Objects.equals(this.service, updateDomainCommandZone.service) &&
        Objects.equals(this.template, updateDomainCommandZone.template) &&
        Objects.equals(this.link, updateDomainCommandZone.link) &&
        Objects.equals(this.master, updateDomainCommandZone.master) &&
        Objects.equals(this.dnssec, updateDomainCommandZone.dnssec) &&
        Objects.equals(this.managed, updateDomainCommandZone.managed);
  }

  @Override
  public int hashCode() {
    return Objects.hash(service, template, link, master, dnssec, managed);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateDomainCommandZone {\n");
    sb.append("    service: ").append(toIndentedString(service)).append("\n");
    sb.append("    template: ").append(toIndentedString(template)).append("\n");
    sb.append("    link: ").append(toIndentedString(link)).append("\n");
    sb.append("    master: ").append(toIndentedString(master)).append("\n");
    sb.append("    dnssec: ").append(toIndentedString(dnssec)).append("\n");
    sb.append("    managed: ").append(toIndentedString(managed)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("service", "template", "link", "master", "dnssec", "managed"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to UpdateDomainCommandZone
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!UpdateDomainCommandZone.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in UpdateDomainCommandZone is not found in the empty JSON string", UpdateDomainCommandZone.openapiRequiredFields.toString()));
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
       if (!UpdateDomainCommandZone.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'UpdateDomainCommandZone' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<UpdateDomainCommandZone> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(UpdateDomainCommandZone.class));

       return (TypeAdapter<T>) new TypeAdapter<UpdateDomainCommandZone>() {
           @Override
           public void write(JsonWriter out, UpdateDomainCommandZone value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public UpdateDomainCommandZone read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

