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
import com.realtimeregister.model.DnsRecord;
import com.realtimeregister.model.DnsService;
import com.realtimeregister.model.KeyData;
import java.io.IOException;
import java.time.OffsetDateTime;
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
 * A DNS zone
 */

public class DnsZone {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  private Long id;

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_DELETION_DATE = "deletionDate";
  @SerializedName(SERIALIZED_NAME_DELETION_DATE)
  @Nullable
  private OffsetDateTime deletionDate;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  private String customer;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  private String name;

  static final String SERIALIZED_NAME_SERVICE = "service";
  @SerializedName(SERIALIZED_NAME_SERVICE)
  private DnsService service;

  static final String SERIALIZED_NAME_TEMPLATE = "template";
  @SerializedName(SERIALIZED_NAME_TEMPLATE)
  @Nullable
  private String template;

  static final String SERIALIZED_NAME_MASTER = "master";
  @SerializedName(SERIALIZED_NAME_MASTER)
  @Nullable
  private String master;

  static final String SERIALIZED_NAME_NS = "ns";
  @SerializedName(SERIALIZED_NAME_NS)
  @Nullable
  private List<String> ns;

  static final String SERIALIZED_NAME_KEY_DATA = "keyData";
  @SerializedName(SERIALIZED_NAME_KEY_DATA)
  @Nullable
  private Set<KeyData> keyData;

  static final String SERIALIZED_NAME_DNSSEC = "dnssec";
  @SerializedName(SERIALIZED_NAME_DNSSEC)
  private Boolean dnssec;

  static final String SERIALIZED_NAME_MANAGED = "managed";
  @SerializedName(SERIALIZED_NAME_MANAGED)
  private Boolean managed;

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

  static final String SERIALIZED_NAME_DEFAULT_RECORDS = "defaultRecords";
  @SerializedName(SERIALIZED_NAME_DEFAULT_RECORDS)
  @Nullable
  private List<DnsRecord> defaultRecords;

  static final String SERIALIZED_NAME_RECORDS = "records";
  @SerializedName(SERIALIZED_NAME_RECORDS)
  @Nullable
  private List<DnsRecord> records;

  public DnsZone() {
  }

  public DnsZone id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * The DNS zone ID
   * @return id
   */
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }


  public DnsZone createdDate(OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the zone was created
   * @return createdDate
   */
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public DnsZone updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * The date the zone was last updated
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public DnsZone deletionDate(@Nullable OffsetDateTime deletionDate) {
    this.deletionDate = deletionDate;
    return this;
  }

  /**
   * The date the (previously managed) zone will be removed
   * @return deletionDate
   */
  @Nullable
  public OffsetDateTime getDeletionDate() {
    return deletionDate;
  }

  public void setDeletionDate(@Nullable OffsetDateTime deletionDate) {
    this.deletionDate = deletionDate;
  }


  public DnsZone customer(String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer handle
   * @return customer
   */
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(String customer) {
    this.customer = customer;
  }


  public DnsZone name(String name) {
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


  public DnsZone service(DnsService service) {
    this.service = service;
    return this;
  }

  /**
   * The DNS service of the zone
   * @return service
   */
  public DnsService getService() {
    return service;
  }

  public void setService(DnsService service) {
    this.service = service;
  }


  public DnsZone template(@Nullable String template) {
    this.template = template;
    return this;
  }

  /**
   * Name of the template the zone is linked to
   * @return template
   */
  @Nullable
  public String getTemplate() {
    return template;
  }

  public void setTemplate(@Nullable String template) {
    this.template = template;
  }


  public DnsZone master(@Nullable String master) {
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


  public DnsZone ns(@Nullable List<String> ns) {
    this.ns = ns;
    return this;
  }

  public DnsZone addNsItem(String nsItem) {
    if (this.ns == null) {
      this.ns = new ArrayList<>();
    }
    this.ns.add(nsItem);
    return this;
  }

  /**
   * List of name servers for the DNS zone
   * @return ns
   */
  @Nullable
  public List<String> getNs() {
    return ns;
  }

  public void setNs(@Nullable List<String> ns) {
    this.ns = ns;
  }


  public DnsZone keyData(@Nullable Set<KeyData> keyData) {
    this.keyData = keyData;
    return this;
  }

  public DnsZone addKeyDataItem(KeyData keyDataItem) {
    if (this.keyData == null) {
      this.keyData = new LinkedHashSet<>();
    }
    this.keyData.add(keyDataItem);
    return this;
  }

  /**
   * DNSSEC key data for the zone
   * @return keyData
   */
  @Nullable
  public Set<KeyData> getKeyData() {
    return keyData;
  }

  public void setKeyData(@Nullable Set<KeyData> keyData) {
    this.keyData = keyData;
  }


  public DnsZone dnssec(Boolean dnssec) {
    this.dnssec = dnssec;
    return this;
  }

  /**
   * Whether or not the zone is signed with DNSSEC
   * @return dnssec
   */
  public Boolean getDnssec() {
    return dnssec;
  }

  public void setDnssec(Boolean dnssec) {
    this.dnssec = dnssec;
  }


  public DnsZone managed(Boolean managed) {
    this.managed = managed;
    return this;
  }

  /**
   * Whether or not the zone is managed through the domain
   * @return managed
   */
  public Boolean getManaged() {
    return managed;
  }

  public void setManaged(Boolean managed) {
    this.managed = managed;
  }


  public DnsZone hostMaster(@Nullable String hostMaster) {
    this.hostMaster = hostMaster;
    return this;
  }

  /**
   * The email address of the hostmaster, absent on a zone with a master when records have not yet been synced
   * @return hostMaster
   */
  @Nullable
  public String getHostMaster() {
    return hostMaster;
  }

  public void setHostMaster(@Nullable String hostMaster) {
    this.hostMaster = hostMaster;
  }


  public DnsZone refresh(@Nullable Integer refresh) {
    this.refresh = refresh;
    return this;
  }

  /**
   * The time when the slave will try to refresh the zone from the master, in seconds, absent on a zone with a master when records have not yet been synced
   * @return refresh
   */
  @Nullable
  public Integer getRefresh() {
    return refresh;
  }

  public void setRefresh(@Nullable Integer refresh) {
    this.refresh = refresh;
  }


  public DnsZone retry(@Nullable Integer retry) {
    this.retry = retry;
    return this;
  }

  /**
   * The time between retries if the slave (secondary) fails to contact the master when refresh has expired, in seconds, absent on a zone with a master when records have not yet been synced
   * @return retry
   */
  @Nullable
  public Integer getRetry() {
    return retry;
  }

  public void setRetry(@Nullable Integer retry) {
    this.retry = retry;
  }


  public DnsZone expire(@Nullable Integer expire) {
    this.expire = expire;
    return this;
  }

  /**
   * Indicates when the zone data is no longer authoritative, in seconds, absent on a zone with a master when records have not yet been synced
   * @return expire
   */
  @Nullable
  public Integer getExpire() {
    return expire;
  }

  public void setExpire(@Nullable Integer expire) {
    this.expire = expire;
  }


  public DnsZone ttl(@Nullable Integer ttl) {
    this.ttl = ttl;
    return this;
  }

  /**
   * The duration that the record may be cached, in seconds, absent on a zone with a master when records have not yet been synced
   * @return ttl
   */
  @Nullable
  public Integer getTtl() {
    return ttl;
  }

  public void setTtl(@Nullable Integer ttl) {
    this.ttl = ttl;
  }


  public DnsZone defaultRecords(@Nullable List<DnsRecord> defaultRecords) {
    this.defaultRecords = defaultRecords;
    return this;
  }

  public DnsZone addDefaultRecordsItem(DnsRecord defaultRecordsItem) {
    if (this.defaultRecords == null) {
      this.defaultRecords = new ArrayList<>();
    }
    this.defaultRecords.add(defaultRecordsItem);
    return this;
  }

  /**
   * The default DNS records of the zone, absent on a zone with a master when records have not yet been synced
   * @return defaultRecords
   */
  @Nullable
  public List<DnsRecord> getDefaultRecords() {
    return defaultRecords;
  }

  public void setDefaultRecords(@Nullable List<DnsRecord> defaultRecords) {
    this.defaultRecords = defaultRecords;
  }


  public DnsZone records(@Nullable List<DnsRecord> records) {
    this.records = records;
    return this;
  }

  public DnsZone addRecordsItem(DnsRecord recordsItem) {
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
  public List<DnsRecord> getRecords() {
    return records;
  }

  public void setRecords(@Nullable List<DnsRecord> records) {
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
    DnsZone dnsZone = (DnsZone) o;
    return Objects.equals(this.id, dnsZone.id) &&
        Objects.equals(this.createdDate, dnsZone.createdDate) &&
        Objects.equals(this.updatedDate, dnsZone.updatedDate) &&
        Objects.equals(this.deletionDate, dnsZone.deletionDate) &&
        Objects.equals(this.customer, dnsZone.customer) &&
        Objects.equals(this.name, dnsZone.name) &&
        Objects.equals(this.service, dnsZone.service) &&
        Objects.equals(this.template, dnsZone.template) &&
        Objects.equals(this.master, dnsZone.master) &&
        Objects.equals(this.ns, dnsZone.ns) &&
        Objects.equals(this.keyData, dnsZone.keyData) &&
        Objects.equals(this.dnssec, dnsZone.dnssec) &&
        Objects.equals(this.managed, dnsZone.managed) &&
        Objects.equals(this.hostMaster, dnsZone.hostMaster) &&
        Objects.equals(this.refresh, dnsZone.refresh) &&
        Objects.equals(this.retry, dnsZone.retry) &&
        Objects.equals(this.expire, dnsZone.expire) &&
        Objects.equals(this.ttl, dnsZone.ttl) &&
        Objects.equals(this.defaultRecords, dnsZone.defaultRecords) &&
        Objects.equals(this.records, dnsZone.records);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, createdDate, updatedDate, deletionDate, customer, name, service, template, master, ns, keyData, dnssec, managed, hostMaster, refresh, retry, expire, ttl, defaultRecords, records);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DnsZone {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    deletionDate: ").append(toIndentedString(deletionDate)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    service: ").append(toIndentedString(service)).append("\n");
    sb.append("    template: ").append(toIndentedString(template)).append("\n");
    sb.append("    master: ").append(toIndentedString(master)).append("\n");
    sb.append("    ns: ").append(toIndentedString(ns)).append("\n");
    sb.append("    keyData: ").append(toIndentedString(keyData)).append("\n");
    sb.append("    dnssec: ").append(toIndentedString(dnssec)).append("\n");
    sb.append("    managed: ").append(toIndentedString(managed)).append("\n");
    sb.append("    hostMaster: ").append(toIndentedString(hostMaster)).append("\n");
    sb.append("    refresh: ").append(toIndentedString(refresh)).append("\n");
    sb.append("    retry: ").append(toIndentedString(retry)).append("\n");
    sb.append("    expire: ").append(toIndentedString(expire)).append("\n");
    sb.append("    ttl: ").append(toIndentedString(ttl)).append("\n");
    sb.append("    defaultRecords: ").append(toIndentedString(defaultRecords)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "createdDate", "updatedDate", "deletionDate", "customer", "name", "service", "template", "master", "ns", "keyData", "dnssec", "managed", "hostMaster", "refresh", "retry", "expire", "ttl", "defaultRecords", "records"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "createdDate", "customer", "name", "service", "dnssec", "managed"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DnsZone
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DnsZone.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DnsZone is not found in the empty JSON string", DnsZone.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DnsZone.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if (!jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      // validate the required field `service`
      DnsService.validateJsonElement(jsonObj.get("service"));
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
      if (jsonObj.get("keyData") != null && !jsonObj.get("keyData").isJsonNull()) {
        JsonArray jsonArraykeyData = jsonObj.getAsJsonArray("keyData");
        if (jsonArraykeyData != null) {
          // ensure the json data is an array
          if (!jsonObj.get("keyData").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `keyData` to be an array in the JSON string but got `%s`", jsonObj.get("keyData").toString()));
          }

          // validate the optional field `keyData` (array)
          for (int i = 0; i < jsonArraykeyData.size(); i++) {
            KeyData.validateJsonElement(jsonArraykeyData.get(i));
          };
        }
      }
      if ((jsonObj.get("hostMaster") != null && !jsonObj.get("hostMaster").isJsonNull()) && !jsonObj.get("hostMaster").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `hostMaster` to be a primitive type in the JSON string but got `%s`", jsonObj.get("hostMaster").toString()));
      }
      if (jsonObj.get("defaultRecords") != null && !jsonObj.get("defaultRecords").isJsonNull()) {
        JsonArray jsonArraydefaultRecords = jsonObj.getAsJsonArray("defaultRecords");
        if (jsonArraydefaultRecords != null) {
          // ensure the json data is an array
          if (!jsonObj.get("defaultRecords").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `defaultRecords` to be an array in the JSON string but got `%s`", jsonObj.get("defaultRecords").toString()));
          }

          // validate the optional field `defaultRecords` (array)
          for (int i = 0; i < jsonArraydefaultRecords.size(); i++) {
            DnsRecord.validateJsonElement(jsonArraydefaultRecords.get(i));
          };
        }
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
            DnsRecord.validateJsonElement(jsonArrayrecords.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DnsZone.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DnsZone' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DnsZone> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DnsZone.class));

       return (TypeAdapter<T>) new TypeAdapter<DnsZone>() {
           @Override
           public void write(JsonWriter out, DnsZone value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DnsZone read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

