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
import com.realtimeregister.model.DnsRecord;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
 * A DNS template <p>The shape a <code>fields</code> selection answers with: DnsTemplate with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full DnsTemplate and its guarantees back.
 */

public class SparseDnsTemplate {
  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  @Nullable
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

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

  public SparseDnsTemplate() {
  }

  public SparseDnsTemplate createdDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the template was created
   * @return createdDate
   */
  @Nullable
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public SparseDnsTemplate updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * The date the template was last updated
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public SparseDnsTemplate name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * Name of the template
   * @return name
   */
  @Nullable
  public String getName() {
    return name;
  }

  public void setName(@Nullable String name) {
    this.name = name;
  }


  public SparseDnsTemplate customer(@Nullable String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer handle
   * @return customer
   */
  @Nullable
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(@Nullable String customer) {
    this.customer = customer;
  }


  public SparseDnsTemplate hostMaster(@Nullable String hostMaster) {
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


  public SparseDnsTemplate refresh(@Nullable Integer refresh) {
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


  public SparseDnsTemplate retry(@Nullable Integer retry) {
    this.retry = retry;
    return this;
  }

  /**
   * The time between retries if the slave (secondary) fails to contact the master when refresh has expired, in seconds
   * @return retry
   */
  @Nullable
  public Integer getRetry() {
    return retry;
  }

  public void setRetry(@Nullable Integer retry) {
    this.retry = retry;
  }


  public SparseDnsTemplate expire(@Nullable Integer expire) {
    this.expire = expire;
    return this;
  }

  /**
   * Indicates when the zone data is no longer authoritative, in seconds
   * @return expire
   */
  @Nullable
  public Integer getExpire() {
    return expire;
  }

  public void setExpire(@Nullable Integer expire) {
    this.expire = expire;
  }


  public SparseDnsTemplate ttl(@Nullable Integer ttl) {
    this.ttl = ttl;
    return this;
  }

  /**
   * The duration that the record may be cached, in seconds
   * @return ttl
   */
  @Nullable
  public Integer getTtl() {
    return ttl;
  }

  public void setTtl(@Nullable Integer ttl) {
    this.ttl = ttl;
  }


  public SparseDnsTemplate defaultRecords(@Nullable List<DnsRecord> defaultRecords) {
    this.defaultRecords = defaultRecords;
    return this;
  }

  public SparseDnsTemplate addDefaultRecordsItem(DnsRecord defaultRecordsItem) {
    if (this.defaultRecords == null) {
      this.defaultRecords = new ArrayList<>();
    }
    this.defaultRecords.add(defaultRecordsItem);
    return this;
  }

  /**
   * Default DNS records
   * @return defaultRecords
   */
  @Nullable
  public List<DnsRecord> getDefaultRecords() {
    return defaultRecords;
  }

  public void setDefaultRecords(@Nullable List<DnsRecord> defaultRecords) {
    this.defaultRecords = defaultRecords;
  }


  public SparseDnsTemplate records(@Nullable List<DnsRecord> records) {
    this.records = records;
    return this;
  }

  public SparseDnsTemplate addRecordsItem(DnsRecord recordsItem) {
    if (this.records == null) {
      this.records = new ArrayList<>();
    }
    this.records.add(recordsItem);
    return this;
  }

  /**
   * DNS records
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
    SparseDnsTemplate sparseDnsTemplate = (SparseDnsTemplate) o;
    return Objects.equals(this.createdDate, sparseDnsTemplate.createdDate) &&
        Objects.equals(this.updatedDate, sparseDnsTemplate.updatedDate) &&
        Objects.equals(this.name, sparseDnsTemplate.name) &&
        Objects.equals(this.customer, sparseDnsTemplate.customer) &&
        Objects.equals(this.hostMaster, sparseDnsTemplate.hostMaster) &&
        Objects.equals(this.refresh, sparseDnsTemplate.refresh) &&
        Objects.equals(this.retry, sparseDnsTemplate.retry) &&
        Objects.equals(this.expire, sparseDnsTemplate.expire) &&
        Objects.equals(this.ttl, sparseDnsTemplate.ttl) &&
        Objects.equals(this.defaultRecords, sparseDnsTemplate.defaultRecords) &&
        Objects.equals(this.records, sparseDnsTemplate.records);
  }

  @Override
  public int hashCode() {
    return Objects.hash(createdDate, updatedDate, name, customer, hostMaster, refresh, retry, expire, ttl, defaultRecords, records);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseDnsTemplate {\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("createdDate", "updatedDate", "name", "customer", "hostMaster", "refresh", "retry", "expire", "ttl", "defaultRecords", "records"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseDnsTemplate
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseDnsTemplate.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseDnsTemplate is not found in the empty JSON string", SparseDnsTemplate.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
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
       if (!SparseDnsTemplate.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseDnsTemplate' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseDnsTemplate> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseDnsTemplate.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseDnsTemplate>() {
           @Override
           public void write(JsonWriter out, SparseDnsTemplate value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseDnsTemplate read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

