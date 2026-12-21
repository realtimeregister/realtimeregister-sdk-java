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
import com.realtimeregister.model.SslCertificatePayload;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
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
 * The payload of an SslCertificateExpiryReportNotification
 */

public class SslCertificateExpiryNotificationPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_EXPIRE_CERTIFICATES = "expireCertificates";
  @SerializedName(SERIALIZED_NAME_EXPIRE_CERTIFICATES)
  @Nullable
  private List<SslCertificatePayload> expireCertificates;

  static final String SERIALIZED_NAME_REMAINING_DAYS = "remainingDays";
  @SerializedName(SERIALIZED_NAME_REMAINING_DAYS)
  @Nullable
  private Integer remainingDays;

  public SslCertificateExpiryNotificationPayload() {
  }

  public SslCertificateExpiryNotificationPayload expireCertificates(@Nullable List<SslCertificatePayload> expireCertificates) {
    this.expireCertificates = expireCertificates;
    return this;
  }

  public SslCertificateExpiryNotificationPayload addExpireCertificatesItem(SslCertificatePayload expireCertificatesItem) {
    if (this.expireCertificates == null) {
      this.expireCertificates = new ArrayList<>();
    }
    this.expireCertificates.add(expireCertificatesItem);
    return this;
  }

  /**
   * The certificates that will expire
   * @return expireCertificates
   */
  @Nullable
  public List<SslCertificatePayload> getExpireCertificates() {
    return expireCertificates;
  }

  public void setExpireCertificates(@Nullable List<SslCertificatePayload> expireCertificates) {
    this.expireCertificates = expireCertificates;
  }


  public SslCertificateExpiryNotificationPayload remainingDays(@Nullable Integer remainingDays) {
    this.remainingDays = remainingDays;
    return this;
  }

  /**
   * The maximum validity period of a certificate issued today, in days
   * @return remainingDays
   */
  @Nullable
  public Integer getRemainingDays() {
    return remainingDays;
  }

  public void setRemainingDays(@Nullable Integer remainingDays) {
    this.remainingDays = remainingDays;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SslCertificateExpiryNotificationPayload sslCertificateExpiryNotificationPayload = (SslCertificateExpiryNotificationPayload) o;
    return Objects.equals(this.expireCertificates, sslCertificateExpiryNotificationPayload.expireCertificates) &&
        Objects.equals(this.remainingDays, sslCertificateExpiryNotificationPayload.remainingDays) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(expireCertificates, remainingDays, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SslCertificateExpiryNotificationPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    expireCertificates: ").append(toIndentedString(expireCertificates)).append("\n");
    sb.append("    remainingDays: ").append(toIndentedString(remainingDays)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "expireCertificates", "remainingDays"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SslCertificateExpiryNotificationPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SslCertificateExpiryNotificationPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SslCertificateExpiryNotificationPayload is not found in the empty JSON string", SslCertificateExpiryNotificationPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (jsonObj.get("expireCertificates") != null && !jsonObj.get("expireCertificates").isJsonNull()) {
        JsonArray jsonArrayexpireCertificates = jsonObj.getAsJsonArray("expireCertificates");
        if (jsonArrayexpireCertificates != null) {
          // ensure the json data is an array
          if (!jsonObj.get("expireCertificates").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `expireCertificates` to be an array in the JSON string but got `%s`", jsonObj.get("expireCertificates").toString()));
          }

          // validate the optional field `expireCertificates` (array)
          for (int i = 0; i < jsonArrayexpireCertificates.size(); i++) {
            SslCertificatePayload.validateJsonElement(jsonArrayexpireCertificates.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SslCertificateExpiryNotificationPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SslCertificateExpiryNotificationPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SslCertificateExpiryNotificationPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SslCertificateExpiryNotificationPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<SslCertificateExpiryNotificationPayload>() {
           @Override
           public void write(JsonWriter out, SslCertificateExpiryNotificationPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SslCertificateExpiryNotificationPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

