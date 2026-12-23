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
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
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
 * The payload of a generic Notification with eventType InvalidBrandEvent
 */

public class InvalidBrandNotificationReportPayload extends NotificationPayload {
  static final String SERIALIZED_NAME_INVALID_SPF = "invalidSpf";
  @SerializedName(SERIALIZED_NAME_INVALID_SPF)
  @Nullable
  private Map<String, OffsetDateTime> invalidSpf;

  static final String SERIALIZED_NAME_INVALID_DKIM = "invalidDkim";
  @SerializedName(SERIALIZED_NAME_INVALID_DKIM)
  @Nullable
  private Map<String, OffsetDateTime> invalidDkim;

  static final String SERIALIZED_NAME_MISSING_MAIL_RECORD = "missingMailRecord";
  @SerializedName(SERIALIZED_NAME_MISSING_MAIL_RECORD)
  @Nullable
  private Map<String, OffsetDateTime> missingMailRecord;

  static final String SERIALIZED_NAME_RESET_EMAIL = "resetEmail";
  @SerializedName(SERIALIZED_NAME_RESET_EMAIL)
  @Nullable
  private Set<String> resetEmail;

  static final String SERIALIZED_NAME_EMPTY = "empty";
  @SerializedName(SERIALIZED_NAME_EMPTY)
  @Nullable
  private Boolean empty;

  public InvalidBrandNotificationReportPayload() {
  }

  public InvalidBrandNotificationReportPayload invalidSpf(@Nullable Map<String, OffsetDateTime> invalidSpf) {
    this.invalidSpf = invalidSpf;
    return this;
  }

  public InvalidBrandNotificationReportPayload putInvalidSpfItem(String key, OffsetDateTime invalidSpfItem) {
    if (this.invalidSpf == null) {
      this.invalidSpf = new HashMap<>();
    }
    this.invalidSpf.put(key, invalidSpfItem);
    return this;
  }

  /**
   * The brands with an invalid SPF record: the date the problem was first seen, by brand
   * @return invalidSpf
   */
  @Nullable
  public Map<String, OffsetDateTime> getInvalidSpf() {
    return invalidSpf;
  }

  public void setInvalidSpf(@Nullable Map<String, OffsetDateTime> invalidSpf) {
    this.invalidSpf = invalidSpf;
  }


  public InvalidBrandNotificationReportPayload invalidDkim(@Nullable Map<String, OffsetDateTime> invalidDkim) {
    this.invalidDkim = invalidDkim;
    return this;
  }

  public InvalidBrandNotificationReportPayload putInvalidDkimItem(String key, OffsetDateTime invalidDkimItem) {
    if (this.invalidDkim == null) {
      this.invalidDkim = new HashMap<>();
    }
    this.invalidDkim.put(key, invalidDkimItem);
    return this;
  }

  /**
   * The brands with an invalid DKIM record: the date the problem was first seen, by brand
   * @return invalidDkim
   */
  @Nullable
  public Map<String, OffsetDateTime> getInvalidDkim() {
    return invalidDkim;
  }

  public void setInvalidDkim(@Nullable Map<String, OffsetDateTime> invalidDkim) {
    this.invalidDkim = invalidDkim;
  }


  public InvalidBrandNotificationReportPayload missingMailRecord(@Nullable Map<String, OffsetDateTime> missingMailRecord) {
    this.missingMailRecord = missingMailRecord;
    return this;
  }

  public InvalidBrandNotificationReportPayload putMissingMailRecordItem(String key, OffsetDateTime missingMailRecordItem) {
    if (this.missingMailRecord == null) {
      this.missingMailRecord = new HashMap<>();
    }
    this.missingMailRecord.put(key, missingMailRecordItem);
    return this;
  }

  /**
   * The brands whose email domain has no MX, A or AAAA record: the date the problem was first seen, by brand
   * @return missingMailRecord
   */
  @Nullable
  public Map<String, OffsetDateTime> getMissingMailRecord() {
    return missingMailRecord;
  }

  public void setMissingMailRecord(@Nullable Map<String, OffsetDateTime> missingMailRecord) {
    this.missingMailRecord = missingMailRecord;
  }


  public InvalidBrandNotificationReportPayload resetEmail(@Nullable Set<String> resetEmail) {
    this.resetEmail = resetEmail;
    return this;
  }

  public InvalidBrandNotificationReportPayload addResetEmailItem(String resetEmailItem) {
    if (this.resetEmail == null) {
      this.resetEmail = new LinkedHashSet<>();
    }
    this.resetEmail.add(resetEmailItem);
    return this;
  }

  /**
   * The brands whose email settings were reset
   * @return resetEmail
   */
  @Nullable
  public Set<String> getResetEmail() {
    return resetEmail;
  }

  public void setResetEmail(@Nullable Set<String> resetEmail) {
    this.resetEmail = resetEmail;
  }


  public InvalidBrandNotificationReportPayload empty(@Nullable Boolean empty) {
    this.empty = empty;
    return this;
  }

  /**
   * Whether the report has no entries
   * @return empty
   */
  @Nullable
  public Boolean getEmpty() {
    return empty;
  }

  public void setEmpty(@Nullable Boolean empty) {
    this.empty = empty;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InvalidBrandNotificationReportPayload invalidBrandNotificationReportPayload = (InvalidBrandNotificationReportPayload) o;
    return Objects.equals(this.invalidSpf, invalidBrandNotificationReportPayload.invalidSpf) &&
        Objects.equals(this.invalidDkim, invalidBrandNotificationReportPayload.invalidDkim) &&
        Objects.equals(this.missingMailRecord, invalidBrandNotificationReportPayload.missingMailRecord) &&
        Objects.equals(this.resetEmail, invalidBrandNotificationReportPayload.resetEmail) &&
        Objects.equals(this.empty, invalidBrandNotificationReportPayload.empty) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(invalidSpf, invalidDkim, missingMailRecord, resetEmail, empty, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InvalidBrandNotificationReportPayload {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    invalidSpf: ").append(toIndentedString(invalidSpf)).append("\n");
    sb.append("    invalidDkim: ").append(toIndentedString(invalidDkim)).append("\n");
    sb.append("    missingMailRecord: ").append(toIndentedString(missingMailRecord)).append("\n");
    sb.append("    resetEmail: ").append(toIndentedString(resetEmail)).append("\n");
    sb.append("    empty: ").append(toIndentedString(empty)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("data", "invalidSpf", "invalidDkim", "missingMailRecord", "resetEmail", "empty"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to InvalidBrandNotificationReportPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!InvalidBrandNotificationReportPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in InvalidBrandNotificationReportPayload is not found in the empty JSON string", InvalidBrandNotificationReportPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the optional json data is an array if present
      if (jsonObj.get("resetEmail") != null && !jsonObj.get("resetEmail").isJsonNull() && !jsonObj.get("resetEmail").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `resetEmail` to be an array in the JSON string but got `%s`", jsonObj.get("resetEmail").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!InvalidBrandNotificationReportPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'InvalidBrandNotificationReportPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<InvalidBrandNotificationReportPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(InvalidBrandNotificationReportPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<InvalidBrandNotificationReportPayload>() {
           @Override
           public void write(JsonWriter out, InvalidBrandNotificationReportPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public InvalidBrandNotificationReportPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

