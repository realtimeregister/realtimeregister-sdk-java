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
import com.realtimeregister.model.DnsRecordCommand;
import com.realtimeregister.model.DnsService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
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
 * Command to create a DNS zone.
 */

public class CreateZoneCommand {
  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  private String name;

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

  static final String SERIALIZED_NAME_NS = "ns";
  @SerializedName(SERIALIZED_NAME_NS)
  @Nullable
  private Set<String> ns;

  static final String SERIALIZED_NAME_HOST_MASTER = "hostMaster";
  @SerializedName(SERIALIZED_NAME_HOST_MASTER)
  @Nullable
  private String hostMaster;

  static final String SERIALIZED_NAME_REFRESH = "refresh";
  @SerializedName(SERIALIZED_NAME_REFRESH)
  @Nullable
  private Integer refresh;

  static final String SERIALIZED_NAME_RETRY = "retry";
  @SerializedName(SERIALIZED_NAME_RETRY)
  @Nullable
  private Integer retry;

  static final String SERIALIZED_NAME_EXPIRE = "expire";
  @SerializedName(SERIALIZED_NAME_EXPIRE)
  @Nullable
  private Integer expire;

  static final String SERIALIZED_NAME_TTL = "ttl";
  @SerializedName(SERIALIZED_NAME_TTL)
  @Nullable
  private Integer ttl;

  static final String SERIALIZED_NAME_DNSSEC = "dnssec";
  @SerializedName(SERIALIZED_NAME_DNSSEC)
  @Nullable
  private Boolean dnssec;

  static final String SERIALIZED_NAME_RECORDS = "records";
  @SerializedName(SERIALIZED_NAME_RECORDS)
  @Nullable
  private List<DnsRecordCommand> records;

  public CreateZoneCommand() {
  }

  public CreateZoneCommand name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the DNS zone
   * @return name
   */
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  public CreateZoneCommand service(@Nullable DnsService service) {
    this.service = service;
    return this;
  }

  /**
   * The DNS service to provision, defaults to BASIC
   * <p>The api's default is {@code DnsService.BASIC}: the client does not send it for you.
   * @return service
   */
  @Nullable
  public DnsService getService() {
    return service;
  }

  public void setService(@Nullable DnsService service) {
    this.service = service;
  }


  public CreateZoneCommand template(@Nullable String template) {
    this.template = template;
    return this;
  }

  /**
   * Name of the template to use
   * @return template
   */
  @Nullable
  public String getTemplate() {
    return template;
  }

  public void setTemplate(@Nullable String template) {
    this.template = template;
  }


  public CreateZoneCommand link(@Nullable Boolean link) {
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


  public CreateZoneCommand master(@Nullable String master) {
    this.master = master;
    return this;
  }

  /**
   * IP address of the (hidden) master
   * @return master
   */
  @Nullable
  public String getMaster() {
    return master;
  }

  public void setMaster(@Nullable String master) {
    this.master = master;
  }


  public CreateZoneCommand ns(@Nullable Set<String> ns) {
    this.ns = ns;
    return this;
  }

  public CreateZoneCommand addNsItem(String nsItem) {
    if (this.ns == null) {
      this.ns = new LinkedHashSet<>();
    }
    this.ns.add(nsItem);
    return this;
  }

  /**
   * List of name servers for the DNS zone
   * @return ns
   */
  @Nullable
  public Set<String> getNs() {
    return ns;
  }

  public void setNs(@Nullable Set<String> ns) {
    this.ns = ns;
  }


  public CreateZoneCommand hostMaster(@Nullable String hostMaster) {
    this.hostMaster = hostMaster;
    return this;
  }

  /**
   * The email address of the hostmaster
   * @return hostMaster
   */
  @Nullable
  public String getHostMaster() {
    return hostMaster;
  }

  public void setHostMaster(@Nullable String hostMaster) {
    this.hostMaster = hostMaster;
  }


  public CreateZoneCommand refresh(@Nullable Integer refresh) {
    this.refresh = refresh;
    return this;
  }

  /**
   * The time when the slave will try to refresh the zone from the master, in seconds
   * @return refresh
   */
  @Nullable
  public Integer getRefresh() {
    return refresh;
  }

  public void setRefresh(@Nullable Integer refresh) {
    this.refresh = refresh;
  }


  public CreateZoneCommand retry(@Nullable Integer retry) {
    this.retry = retry;
    return this;
  }

  /**
   * The time between retries if the slave (secondary) fails to contact the master when refresh has expired, in seconds
   * minimum: 1
   * @return retry
   */
  @Nullable
  public Integer getRetry() {
    return retry;
  }

  public void setRetry(@Nullable Integer retry) {
    this.retry = retry;
  }


  public CreateZoneCommand expire(@Nullable Integer expire) {
    this.expire = expire;
    return this;
  }

  /**
   * Indicates when the zone data is no longer authoritative, in seconds
   * minimum: 86400
   * maximum: 4838400
   * @return expire
   */
  @Nullable
  public Integer getExpire() {
    return expire;
  }

  public void setExpire(@Nullable Integer expire) {
    this.expire = expire;
  }


  public CreateZoneCommand ttl(@Nullable Integer ttl) {
    this.ttl = ttl;
    return this;
  }

  /**
   * The duration that the record may be cached, in seconds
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


  public CreateZoneCommand dnssec(@Nullable Boolean dnssec) {
    this.dnssec = dnssec;
    return this;
  }

  /**
   * Provision zone with DNSSEC
   * @return dnssec
   */
  @Nullable
  public Boolean getDnssec() {
    return dnssec;
  }

  public void setDnssec(@Nullable Boolean dnssec) {
    this.dnssec = dnssec;
  }


  public CreateZoneCommand records(@Nullable List<DnsRecordCommand> records) {
    this.records = records;
    return this;
  }

  public CreateZoneCommand addRecordsItem(DnsRecordCommand recordsItem) {
    if (this.records == null) {
      this.records = new ArrayList<>();
    }
    this.records.add(recordsItem);
    return this;
  }

  /**
   * The DNS records of the zone
   * @return records
   */
  @Nullable
  public List<DnsRecordCommand> getRecords() {
    return records;
  }

  public void setRecords(@Nullable List<DnsRecordCommand> records) {
    this.records = records;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateZoneCommand createZoneCommand = (CreateZoneCommand) o;
    return Objects.equals(this.name, createZoneCommand.name) &&
        Objects.equals(this.service, createZoneCommand.service) &&
        Objects.equals(this.template, createZoneCommand.template) &&
        Objects.equals(this.link, createZoneCommand.link) &&
        Objects.equals(this.master, createZoneCommand.master) &&
        Objects.equals(this.ns, createZoneCommand.ns) &&
        Objects.equals(this.hostMaster, createZoneCommand.hostMaster) &&
        Objects.equals(this.refresh, createZoneCommand.refresh) &&
        Objects.equals(this.retry, createZoneCommand.retry) &&
        Objects.equals(this.expire, createZoneCommand.expire) &&
        Objects.equals(this.ttl, createZoneCommand.ttl) &&
        Objects.equals(this.dnssec, createZoneCommand.dnssec) &&
        Objects.equals(this.records, createZoneCommand.records);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, service, template, link, master, ns, hostMaster, refresh, retry, expire, ttl, dnssec, records);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateZoneCommand {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    service: ").append(toIndentedString(service)).append("\n");
    sb.append("    template: ").append(toIndentedString(template)).append("\n");
    sb.append("    link: ").append(toIndentedString(link)).append("\n");
    sb.append("    master: ").append(toIndentedString(master)).append("\n");
    sb.append("    ns: ").append(toIndentedString(ns)).append("\n");
    sb.append("    hostMaster: ").append(toIndentedString(hostMaster)).append("\n");
    sb.append("    refresh: ").append(toIndentedString(refresh)).append("\n");
    sb.append("    retry: ").append(toIndentedString(retry)).append("\n");
    sb.append("    expire: ").append(toIndentedString(expire)).append("\n");
    sb.append("    ttl: ").append(toIndentedString(ttl)).append("\n");
    sb.append("    dnssec: ").append(toIndentedString(dnssec)).append("\n");
    sb.append("    records: ").append(toIndentedString(records)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("name", "service", "template", "link", "master", "ns", "hostMaster", "refresh", "retry", "expire", "ttl", "dnssec", "records"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("name"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateZoneCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateZoneCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CreateZoneCommand is not found in the empty JSON string", CreateZoneCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreateZoneCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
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
      // ensure the optional json data is an array if present
      if (jsonObj.get("ns") != null && !jsonObj.get("ns").isJsonNull() && !jsonObj.get("ns").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `ns` to be an array in the JSON string but got `%s`", jsonObj.get("ns").toString()));
      }
      if ((jsonObj.get("hostMaster") != null && !jsonObj.get("hostMaster").isJsonNull()) && !jsonObj.get("hostMaster").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `hostMaster` to be a primitive type in the JSON string but got `%s`", jsonObj.get("hostMaster").toString()));
      }
      if (jsonObj.get("records") != null && !jsonObj.get("records").isJsonNull()) {
        JsonArray jsonArrayrecords = jsonObj.getAsJsonArray("records");
        if (jsonArrayrecords != null) {
          // ensure the json data is an array
          if (!jsonObj.get("records").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `records` to be an array in the JSON string but got `%s`", jsonObj.get("records").toString()));
          }

          // validate the optional field `records` (array)
          for (int i = 0; i < jsonArrayrecords.size(); i++) {
            DnsRecordCommand.validateJsonElement(jsonArrayrecords.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreateZoneCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateZoneCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateZoneCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateZoneCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateZoneCommand>() {
           @Override
           public void write(JsonWriter out, CreateZoneCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreateZoneCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

