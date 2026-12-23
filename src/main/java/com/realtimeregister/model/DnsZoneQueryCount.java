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
import java.io.IOException;
import java.math.BigDecimal;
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
 * DnsZoneQueryCount
 */

public class DnsZoneQueryCount {
  static final String SERIALIZED_NAME_DATE = "date";
  @SerializedName(SERIALIZED_NAME_DATE)
  @Nullable
  private String date;

  static final String SERIALIZED_NAME_QCOUNT = "qcount";
  @SerializedName(SERIALIZED_NAME_QCOUNT)
  @Nullable
  private BigDecimal qcount;

  static final String SERIALIZED_NAME_NXCOUNT = "nxcount";
  @SerializedName(SERIALIZED_NAME_NXCOUNT)
  @Nullable
  private BigDecimal nxcount;

  public DnsZoneQueryCount() {
  }

  public DnsZoneQueryCount date(@Nullable String date) {
    this.date = date;
    return this;
  }

  /**
   * Get date
   * @return date
   */
  @Nullable
  public String getDate() {
    return date;
  }

  public void setDate(@Nullable String date) {
    this.date = date;
  }


  public DnsZoneQueryCount qcount(@Nullable BigDecimal qcount) {
    this.qcount = qcount;
    return this;
  }

  /**
   * Get qcount
   * @return qcount
   */
  @Nullable
  public BigDecimal getQcount() {
    return qcount;
  }

  public void setQcount(@Nullable BigDecimal qcount) {
    this.qcount = qcount;
  }


  public DnsZoneQueryCount nxcount(@Nullable BigDecimal nxcount) {
    this.nxcount = nxcount;
    return this;
  }

  /**
   * Get nxcount
   * @return nxcount
   */
  @Nullable
  public BigDecimal getNxcount() {
    return nxcount;
  }

  public void setNxcount(@Nullable BigDecimal nxcount) {
    this.nxcount = nxcount;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DnsZoneQueryCount dnsZoneQueryCount = (DnsZoneQueryCount) o;
    return Objects.equals(this.date, dnsZoneQueryCount.date) &&
        Objects.equals(this.qcount, dnsZoneQueryCount.qcount) &&
        Objects.equals(this.nxcount, dnsZoneQueryCount.nxcount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(date, qcount, nxcount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DnsZoneQueryCount {\n");
    sb.append("    date: ").append(toIndentedString(date)).append("\n");
    sb.append("    qcount: ").append(toIndentedString(qcount)).append("\n");
    sb.append("    nxcount: ").append(toIndentedString(nxcount)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("date", "qcount", "nxcount"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DnsZoneQueryCount
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DnsZoneQueryCount.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DnsZoneQueryCount is not found in the empty JSON string", DnsZoneQueryCount.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("date") != null && !jsonObj.get("date").isJsonNull()) && !jsonObj.get("date").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `date` to be a primitive type in the JSON string but got `%s`", jsonObj.get("date").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DnsZoneQueryCount.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DnsZoneQueryCount' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DnsZoneQueryCount> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DnsZoneQueryCount.class));

       return (TypeAdapter<T>) new TypeAdapter<DnsZoneQueryCount>() {
           @Override
           public void write(JsonWriter out, DnsZoneQueryCount value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DnsZoneQueryCount read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

