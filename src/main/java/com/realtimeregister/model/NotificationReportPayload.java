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
import com.realtimeregister.model.NotificationPayload;
import java.io.IOException;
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
 * The payload of a NotificationReport
 */

public class NotificationReportPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_FAILED = "failed";
  @SerializedName(SERIALIZED_NAME_FAILED)
  @Nullable
  private Map<String, String> failed;

  static final String SERIALIZED_NAME_TOTAL = "total";
  @SerializedName(SERIALIZED_NAME_TOTAL)
  @Nullable
  private Integer total;

  static final String SERIALIZED_NAME_TOTAL_SUCCEEDED = "totalSucceeded";
  @SerializedName(SERIALIZED_NAME_TOTAL_SUCCEEDED)
  @Nullable
  private Integer totalSucceeded;

  static final String SERIALIZED_NAME_TOTAL_FAILED = "totalFailed";
  @SerializedName(SERIALIZED_NAME_TOTAL_FAILED)
  @Nullable
  private Integer totalFailed;

  public NotificationReportPayload() {
  }

  public NotificationReportPayload failed(@Nullable Map<String, String> failed) {
    this.failed = failed;
    return this;
  }

  public NotificationReportPayload putFailedItem(String key, String failedItem) {
    if (this.failed == null) {
      this.failed = new HashMap<>();
    }
    this.failed.put(key, failedItem);
    return this;
  }

  /**
   * The mails that failed: the reason, by domain name
   * @return failed
   */
  @Nullable
  public Map<String, String> getFailed() {
    return failed;
  }

  public void setFailed(@Nullable Map<String, String> failed) {
    this.failed = failed;
  }


  public NotificationReportPayload total(@Nullable Integer total) {
    this.total = total;
    return this;
  }

  /**
   * The number of mails sent
   * @return total
   */
  @Nullable
  public Integer getTotal() {
    return total;
  }

  public void setTotal(@Nullable Integer total) {
    this.total = total;
  }


  public NotificationReportPayload totalSucceeded(@Nullable Integer totalSucceeded) {
    this.totalSucceeded = totalSucceeded;
    return this;
  }

  /**
   * The number of mails that succeeded
   * @return totalSucceeded
   */
  @Nullable
  public Integer getTotalSucceeded() {
    return totalSucceeded;
  }

  public void setTotalSucceeded(@Nullable Integer totalSucceeded) {
    this.totalSucceeded = totalSucceeded;
  }


  public NotificationReportPayload totalFailed(@Nullable Integer totalFailed) {
    this.totalFailed = totalFailed;
    return this;
  }

  /**
   * The number of mails that failed
   * @return totalFailed
   */
  @Nullable
  public Integer getTotalFailed() {
    return totalFailed;
  }

  public void setTotalFailed(@Nullable Integer totalFailed) {
    this.totalFailed = totalFailed;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    NotificationReportPayload notificationReportPayload = (NotificationReportPayload) o;
    return Objects.equals(this.failed, notificationReportPayload.failed) &&
        Objects.equals(this.total, notificationReportPayload.total) &&
        Objects.equals(this.totalSucceeded, notificationReportPayload.totalSucceeded) &&
        Objects.equals(this.totalFailed, notificationReportPayload.totalFailed) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(failed, total, totalSucceeded, totalFailed, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class NotificationReportPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    failed: ").append(toIndentedString(failed)).append("\n");
    sb.append("    total: ").append(toIndentedString(total)).append("\n");
    sb.append("    totalSucceeded: ").append(toIndentedString(totalSucceeded)).append("\n");
    sb.append("    totalFailed: ").append(toIndentedString(totalFailed)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "failed", "total", "totalSucceeded", "totalFailed"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to NotificationReportPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!NotificationReportPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in NotificationReportPayload is not found in the empty JSON string", NotificationReportPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!NotificationReportPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'NotificationReportPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<NotificationReportPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(NotificationReportPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<NotificationReportPayload>() {
           @Override
           public void write(JsonWriter out, NotificationReportPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public NotificationReportPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

