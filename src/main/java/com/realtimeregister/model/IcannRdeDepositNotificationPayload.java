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
import com.realtimeregister.model.NotificationPayload;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.HashMap;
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
 * The payload of an IcannRdeDepositNotification
 */

public class IcannRdeDepositNotificationPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_ERROR = "error";
  @SerializedName(SERIALIZED_NAME_ERROR)
  @Nullable
  private Object error;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @Nullable
  private String status;

  static final String SERIALIZED_NAME_IANA_ID = "ianaId";
  @SerializedName(SERIALIZED_NAME_IANA_ID)
  @Nullable
  private Integer ianaId;

  static final String SERIALIZED_NAME_START_DATE = "startDate";
  @SerializedName(SERIALIZED_NAME_START_DATE)
  @Nullable
  private OffsetDateTime startDate;

  static final String SERIALIZED_NAME_END_DATE = "endDate";
  @SerializedName(SERIALIZED_NAME_END_DATE)
  @Nullable
  private OffsetDateTime endDate;

  static final String SERIALIZED_NAME_DOMAIN_COUNT_PER_TLD = "domainCountPerTld";
  @SerializedName(SERIALIZED_NAME_DOMAIN_COUNT_PER_TLD)
  @Nullable
  private Map<String, Integer> domainCountPerTld;

  static final String SERIALIZED_NAME_MAX_DOMAIN_ID = "maxDomainId";
  @SerializedName(SERIALIZED_NAME_MAX_DOMAIN_ID)
  @Nullable
  private Long maxDomainId;

  static final String SERIALIZED_NAME_INCREMENTAL = "incremental";
  @SerializedName(SERIALIZED_NAME_INCREMENTAL)
  @Nullable
  private Boolean incremental;

  static final String SERIALIZED_NAME_FILES = "files";
  @SerializedName(SERIALIZED_NAME_FILES)
  @Nullable
  private Map<String, Long> files;

  static final String SERIALIZED_NAME_DOMAIN_COUNT = "domainCount";
  @SerializedName(SERIALIZED_NAME_DOMAIN_COUNT)
  @Nullable
  private Integer domainCount;

  static final String SERIALIZED_NAME_CONTACT_COUNT = "contactCount";
  @SerializedName(SERIALIZED_NAME_CONTACT_COUNT)
  @Nullable
  private Integer contactCount;

  public IcannRdeDepositNotificationPayload() {
  }

  public IcannRdeDepositNotificationPayload error(@Nullable Object error) {
    this.error = error;
    return this;
  }

  /**
   * The Java exception the deposit failed with, as serialised, including its stack trace
   * @return error
   */
  @Nullable
  public Object getError() {
    return error;
  }

  public void setError(@Nullable Object error) {
    this.error = error;
  }


  public IcannRdeDepositNotificationPayload status(@Nullable String status) {
    this.status = status;
    return this;
  }

  /**
   * The status of the deposit
   * @return status
   */
  @Nullable
  public String getStatus() {
    return status;
  }

  public void setStatus(@Nullable String status) {
    this.status = status;
  }


  public IcannRdeDepositNotificationPayload ianaId(@Nullable Integer ianaId) {
    this.ianaId = ianaId;
    return this;
  }

  /**
   * The IANA ID of the registrar
   * @return ianaId
   */
  @Nullable
  public Integer getIanaId() {
    return ianaId;
  }

  public void setIanaId(@Nullable Integer ianaId) {
    this.ianaId = ianaId;
  }


  public IcannRdeDepositNotificationPayload startDate(@Nullable OffsetDateTime startDate) {
    this.startDate = startDate;
    return this;
  }

  /**
   * The start of the deposit
   * @return startDate
   */
  @Nullable
  public OffsetDateTime getStartDate() {
    return startDate;
  }

  public void setStartDate(@Nullable OffsetDateTime startDate) {
    this.startDate = startDate;
  }


  public IcannRdeDepositNotificationPayload endDate(@Nullable OffsetDateTime endDate) {
    this.endDate = endDate;
    return this;
  }

  /**
   * The end of the deposit
   * @return endDate
   */
  @Nullable
  public OffsetDateTime getEndDate() {
    return endDate;
  }

  public void setEndDate(@Nullable OffsetDateTime endDate) {
    this.endDate = endDate;
  }


  public IcannRdeDepositNotificationPayload domainCountPerTld(@Nullable Map<String, Integer> domainCountPerTld) {
    this.domainCountPerTld = domainCountPerTld;
    return this;
  }

  public IcannRdeDepositNotificationPayload putDomainCountPerTldItem(String key, Integer domainCountPerTldItem) {
    if (this.domainCountPerTld == null) {
      this.domainCountPerTld = new HashMap<>();
    }
    this.domainCountPerTld.put(key, domainCountPerTldItem);
    return this;
  }

  /**
   * The number of domains in the deposit, by TLD
   * @return domainCountPerTld
   */
  @Nullable
  public Map<String, Integer> getDomainCountPerTld() {
    return domainCountPerTld;
  }

  public void setDomainCountPerTld(@Nullable Map<String, Integer> domainCountPerTld) {
    this.domainCountPerTld = domainCountPerTld;
  }


  public IcannRdeDepositNotificationPayload maxDomainId(@Nullable Long maxDomainId) {
    this.maxDomainId = maxDomainId;
    return this;
  }

  /**
   * The highest domain ID in the deposit
   * @return maxDomainId
   */
  @Nullable
  public Long getMaxDomainId() {
    return maxDomainId;
  }

  public void setMaxDomainId(@Nullable Long maxDomainId) {
    this.maxDomainId = maxDomainId;
  }


  public IcannRdeDepositNotificationPayload incremental(@Nullable Boolean incremental) {
    this.incremental = incremental;
    return this;
  }

  /**
   * Whether the deposit is incremental
   * @return incremental
   */
  @Nullable
  public Boolean getIncremental() {
    return incremental;
  }

  public void setIncremental(@Nullable Boolean incremental) {
    this.incremental = incremental;
  }


  public IcannRdeDepositNotificationPayload files(@Nullable Map<String, Long> files) {
    this.files = files;
    return this;
  }

  public IcannRdeDepositNotificationPayload putFilesItem(String key, Long filesItem) {
    if (this.files == null) {
      this.files = new HashMap<>();
    }
    this.files.put(key, filesItem);
    return this;
  }

  /**
   * The files of the deposit: their size in bytes, by file name
   * @return files
   */
  @Nullable
  public Map<String, Long> getFiles() {
    return files;
  }

  public void setFiles(@Nullable Map<String, Long> files) {
    this.files = files;
  }


  public IcannRdeDepositNotificationPayload domainCount(@Nullable Integer domainCount) {
    this.domainCount = domainCount;
    return this;
  }

  /**
   * The number of domains in the deposit
   * @return domainCount
   */
  @Nullable
  public Integer getDomainCount() {
    return domainCount;
  }

  public void setDomainCount(@Nullable Integer domainCount) {
    this.domainCount = domainCount;
  }


  public IcannRdeDepositNotificationPayload contactCount(@Nullable Integer contactCount) {
    this.contactCount = contactCount;
    return this;
  }

  /**
   * The number of contacts in the deposit
   * @return contactCount
   */
  @Nullable
  public Integer getContactCount() {
    return contactCount;
  }

  public void setContactCount(@Nullable Integer contactCount) {
    this.contactCount = contactCount;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    IcannRdeDepositNotificationPayload icannRdeDepositNotificationPayload = (IcannRdeDepositNotificationPayload) o;
    return Objects.equals(this.error, icannRdeDepositNotificationPayload.error) &&
        Objects.equals(this.status, icannRdeDepositNotificationPayload.status) &&
        Objects.equals(this.ianaId, icannRdeDepositNotificationPayload.ianaId) &&
        Objects.equals(this.startDate, icannRdeDepositNotificationPayload.startDate) &&
        Objects.equals(this.endDate, icannRdeDepositNotificationPayload.endDate) &&
        Objects.equals(this.domainCountPerTld, icannRdeDepositNotificationPayload.domainCountPerTld) &&
        Objects.equals(this.maxDomainId, icannRdeDepositNotificationPayload.maxDomainId) &&
        Objects.equals(this.incremental, icannRdeDepositNotificationPayload.incremental) &&
        Objects.equals(this.files, icannRdeDepositNotificationPayload.files) &&
        Objects.equals(this.domainCount, icannRdeDepositNotificationPayload.domainCount) &&
        Objects.equals(this.contactCount, icannRdeDepositNotificationPayload.contactCount) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(error, status, ianaId, startDate, endDate, domainCountPerTld, maxDomainId, incremental, files, domainCount, contactCount, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class IcannRdeDepositNotificationPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    ianaId: ").append(toIndentedString(ianaId)).append("\n");
    sb.append("    startDate: ").append(toIndentedString(startDate)).append("\n");
    sb.append("    endDate: ").append(toIndentedString(endDate)).append("\n");
    sb.append("    domainCountPerTld: ").append(toIndentedString(domainCountPerTld)).append("\n");
    sb.append("    maxDomainId: ").append(toIndentedString(maxDomainId)).append("\n");
    sb.append("    incremental: ").append(toIndentedString(incremental)).append("\n");
    sb.append("    files: ").append(toIndentedString(files)).append("\n");
    sb.append("    domainCount: ").append(toIndentedString(domainCount)).append("\n");
    sb.append("    contactCount: ").append(toIndentedString(contactCount)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "error", "status", "ianaId", "startDate", "endDate", "domainCountPerTld", "maxDomainId", "incremental", "files", "domainCount", "contactCount"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to IcannRdeDepositNotificationPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!IcannRdeDepositNotificationPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in IcannRdeDepositNotificationPayload is not found in the empty JSON string", IcannRdeDepositNotificationPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull()) && !jsonObj.get("status").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `status` to be a primitive type in the JSON string but got `%s`", jsonObj.get("status").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!IcannRdeDepositNotificationPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'IcannRdeDepositNotificationPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<IcannRdeDepositNotificationPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(IcannRdeDepositNotificationPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<IcannRdeDepositNotificationPayload>() {
           @Override
           public void write(JsonWriter out, IcannRdeDepositNotificationPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public IcannRdeDepositNotificationPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

