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
import com.realtimeregister.model.HostAddressInfo;
import com.realtimeregister.model.HostStatus;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.LinkedHashSet;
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
 * A host as known at the registry
 */

public class HostInfo {
  static final String SERIALIZED_NAME_HOST_NAME = "hostName";
  @SerializedName(SERIALIZED_NAME_HOST_NAME)
  private String hostName;

  static final String SERIALIZED_NAME_ADDRESSES = "addresses";
  @SerializedName(SERIALIZED_NAME_ADDRESSES)
  @Nullable
  private Set<HostAddressInfo> addresses;

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  @Nullable
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @Nullable
  private Set<HostStatus> status;

  static final String SERIALIZED_NAME_SUPERORDINATE_DOMAIN = "superordinateDomain";
  @SerializedName(SERIALIZED_NAME_SUPERORDINATE_DOMAIN)
  @Nullable
  private String superordinateDomain;

  public HostInfo() {
  }

  public HostInfo hostName(String hostName) {
    this.hostName = hostName;
    return this;
  }

  /**
   * The host name
   * @return hostName
   */
  public String getHostName() {
    return hostName;
  }

  public void setHostName(String hostName) {
    this.hostName = hostName;
  }


  public HostInfo addresses(@Nullable Set<HostAddressInfo> addresses) {
    this.addresses = addresses;
    return this;
  }

  public HostInfo addAddressesItem(HostAddressInfo addressesItem) {
    if (this.addresses == null) {
      this.addresses = new LinkedHashSet<>();
    }
    this.addresses.add(addressesItem);
    return this;
  }

  /**
   * The IP addresses of the host
   * @return addresses
   */
  @Nullable
  public Set<HostAddressInfo> getAddresses() {
    return addresses;
  }

  public void setAddresses(@Nullable Set<HostAddressInfo> addresses) {
    this.addresses = addresses;
  }


  public HostInfo createdDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the host was created, when the registry returns it
   * @return createdDate
   */
  @Nullable
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public HostInfo updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * The date the host was last updated
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public HostInfo status(@Nullable Set<HostStatus> status) {
    this.status = status;
    return this;
  }

  public HostInfo addStatusItem(HostStatus statusItem) {
    if (this.status == null) {
      this.status = new LinkedHashSet<>();
    }
    this.status.add(statusItem);
    return this;
  }

  /**
   * The status of the host
   * @return status
   */
  @Nullable
  public Set<HostStatus> getStatus() {
    return status;
  }

  public void setStatus(@Nullable Set<HostStatus> status) {
    this.status = status;
  }


  public HostInfo superordinateDomain(@Nullable String superordinateDomain) {
    this.superordinateDomain = superordinateDomain;
    return this;
  }

  /**
   * The superordinate domain of the host
   * @return superordinateDomain
   */
  @Nullable
  public String getSuperordinateDomain() {
    return superordinateDomain;
  }

  public void setSuperordinateDomain(@Nullable String superordinateDomain) {
    this.superordinateDomain = superordinateDomain;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    HostInfo hostInfo = (HostInfo) o;
    return Objects.equals(this.hostName, hostInfo.hostName) &&
        Objects.equals(this.addresses, hostInfo.addresses) &&
        Objects.equals(this.createdDate, hostInfo.createdDate) &&
        Objects.equals(this.updatedDate, hostInfo.updatedDate) &&
        Objects.equals(this.status, hostInfo.status) &&
        Objects.equals(this.superordinateDomain, hostInfo.superordinateDomain);
  }

  @Override
  public int hashCode() {
    return Objects.hash(hostName, addresses, createdDate, updatedDate, status, superordinateDomain);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HostInfo {\n");
    sb.append("    hostName: ").append(toIndentedString(hostName)).append("\n");
    sb.append("    addresses: ").append(toIndentedString(addresses)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    superordinateDomain: ").append(toIndentedString(superordinateDomain)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("hostName", "addresses", "createdDate", "updatedDate", "status", "superordinateDomain"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("hostName"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to HostInfo
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!HostInfo.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in HostInfo is not found in the empty JSON string", HostInfo.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : HostInfo.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("hostName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `hostName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("hostName").toString()));
      }
      if (jsonObj.get("addresses") != null && !jsonObj.get("addresses").isJsonNull()) {
        JsonArray jsonArrayaddresses = jsonObj.getAsJsonArray("addresses");
        if (jsonArrayaddresses != null) {
          // ensure the json data is an array
          if (!jsonObj.get("addresses").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `addresses` to be an array in the JSON string but got `%s`", jsonObj.get("addresses").toString()));
          }

          // validate the optional field `addresses` (array)
          for (int i = 0; i < jsonArrayaddresses.size(); i++) {
            HostAddressInfo.validateJsonElement(jsonArrayaddresses.get(i));
          };
        }
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull() && !jsonObj.get("status").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `status` to be an array in the JSON string but got `%s`", jsonObj.get("status").toString()));
      }
      if ((jsonObj.get("superordinateDomain") != null && !jsonObj.get("superordinateDomain").isJsonNull()) && !jsonObj.get("superordinateDomain").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `superordinateDomain` to be a primitive type in the JSON string but got `%s`", jsonObj.get("superordinateDomain").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!HostInfo.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'HostInfo' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<HostInfo> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(HostInfo.class));

       return (TypeAdapter<T>) new TypeAdapter<HostInfo>() {
           @Override
           public void write(JsonWriter out, HostInfo value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public HostInfo read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

