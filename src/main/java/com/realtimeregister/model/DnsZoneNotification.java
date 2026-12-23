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
import com.realtimeregister.model.DnsZoneNotificationPayload;
import com.realtimeregister.model.Notification;
import java.io.IOException;
import java.time.OffsetDateTime;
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
 * A notification about a DNS zone
 */

public class DnsZoneNotification extends Notification {
  static final String SERIALIZED_NAME_PAYLOAD = "payload";
  // no field of its own - the parent's holds the value (see the getter below)

  static final String SERIALIZED_NAME_ZONE_ID = "zoneId";
  @SerializedName(SERIALIZED_NAME_ZONE_ID)
  private Long zoneId;

  static final String SERIALIZED_NAME_SERVICE = "service";
  @SerializedName(SERIALIZED_NAME_SERVICE)
  private DnsService service;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  private String name;

  static final String SERIALIZED_NAME_SUBJECT_STATUS = "subjectStatus";
  @SerializedName(SERIALIZED_NAME_SUBJECT_STATUS)
  private String subjectStatus;

  public DnsZoneNotification() {
  }

  public DnsZoneNotification payload(@Nullable DnsZoneNotificationPayload payload) {
    super.setPayload(payload);
    return this;
  }

  /**
   * The DNSSEC key data, on a key rollover that is pending or failed.
   * @return payload
   */
  @Nullable
  // this class narrows the parent's property. A field of its own would be a second
  // field of the same json name, which gson refuses for the whole class; the parent's field
  // holds the value instead, read as this type (JSON.createGson registers the reader)
  @Override
  public DnsZoneNotificationPayload getPayload() {
    return (DnsZoneNotificationPayload) super.getPayload();
  }

  public void setPayload(@Nullable DnsZoneNotificationPayload payload) {
    super.setPayload(payload);
  }


  public DnsZoneNotification zoneId(Long zoneId) {
    this.zoneId = zoneId;
    return this;
  }

  /**
   * The ID of the zone
   * @return zoneId
   */
  public Long getZoneId() {
    return zoneId;
  }

  public void setZoneId(Long zoneId) {
    this.zoneId = zoneId;
  }


  public DnsZoneNotification service(DnsService service) {
    this.service = service;
    return this;
  }

  /**
   * The service of the zone
   * @return service
   */
  public DnsService getService() {
    return service;
  }

  public void setService(DnsService service) {
    this.service = service;
  }


  public DnsZoneNotification name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the zone
   * @return name
   */
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  public DnsZoneNotification subjectStatus(String subjectStatus) {
    this.subjectStatus = subjectStatus;
    return this;
  }

  /**
   * The status of the zone at the time of the event, one of: <code>NEW</code>, <code>OK</code>, <code>PENDING</code>, <code>COMPLETED</code>, <code>FAILED</code>
   * @return subjectStatus
   */
  public String getSubjectStatus() {
    return subjectStatus;
  }

  public void setSubjectStatus(String subjectStatus) {
    this.subjectStatus = subjectStatus;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DnsZoneNotification dnsZoneNotification = (DnsZoneNotification) o;
    return Objects.equals(this.getPayload(), dnsZoneNotification.getPayload()) &&
        Objects.equals(this.zoneId, dnsZoneNotification.zoneId) &&
        Objects.equals(this.service, dnsZoneNotification.service) &&
        Objects.equals(this.name, dnsZoneNotification.name) &&
        Objects.equals(this.subjectStatus, dnsZoneNotification.subjectStatus) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(getPayload(), zoneId, service, name, subjectStatus, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DnsZoneNotification {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    payload: ").append(toIndentedString(getPayload())).append("\n");
    sb.append("    zoneId: ").append(toIndentedString(zoneId)).append("\n");
    sb.append("    service: ").append(toIndentedString(service)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    subjectStatus: ").append(toIndentedString(subjectStatus)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "fireDate", "readDate", "acknowledgeDate", "deliveryDate", "message", "reason", "customer", "process", "payload", "eventType", "statusDetail", "notificationType", "isAsync", "processIdentifier", "processType", "zoneId", "service", "name", "subjectStatus"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("zoneId", "service", "name", "subjectStatus", "id", "fireDate", "message", "eventType", "notificationType", "isAsync"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DnsZoneNotification
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DnsZoneNotification.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DnsZoneNotification is not found in the empty JSON string", DnsZoneNotification.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DnsZoneNotification.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DnsZoneNotification.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DnsZoneNotification' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DnsZoneNotification> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DnsZoneNotification.class));

       return (TypeAdapter<T>) new TypeAdapter<DnsZoneNotification>() {
           @Override
           public void write(JsonWriter out, DnsZoneNotification value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DnsZoneNotification read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

