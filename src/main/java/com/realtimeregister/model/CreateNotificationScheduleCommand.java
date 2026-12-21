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
import com.realtimeregister.model.NotificationSchedule;
import java.io.IOException;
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
 * The command of a notificationSchedule create process.
 */

public class CreateNotificationScheduleCommand {
  static final String SERIALIZED_NAME_EVENT_TYPE = "eventType";
  @SerializedName(SERIALIZED_NAME_EVENT_TYPE)
  private String eventType;

  static final String SERIALIZED_NAME_SCHEDULE = "schedule";
  @SerializedName(SERIALIZED_NAME_SCHEDULE)
  private NotificationSchedule schedule;

  static final String SERIALIZED_NAME_PERIOD_START_OFFSET = "periodStartOffset";
  @SerializedName(SERIALIZED_NAME_PERIOD_START_OFFSET)
  private Integer periodStartOffset;

  static final String SERIALIZED_NAME_PERIOD_END_OFFSET = "periodEndOffset";
  @SerializedName(SERIALIZED_NAME_PERIOD_END_OFFSET)
  private Integer periodEndOffset;

  public CreateNotificationScheduleCommand() {
  }

  public CreateNotificationScheduleCommand eventType(String eventType) {
    this.eventType = eventType;
    return this;
  }

  /**
   * Get eventType
   * @return eventType
   */
  public String getEventType() {
    return eventType;
  }

  public void setEventType(String eventType) {
    this.eventType = eventType;
  }


  public CreateNotificationScheduleCommand schedule(NotificationSchedule schedule) {
    this.schedule = schedule;
    return this;
  }

  /**
   * Get schedule
   * @return schedule
   */
  public NotificationSchedule getSchedule() {
    return schedule;
  }

  public void setSchedule(NotificationSchedule schedule) {
    this.schedule = schedule;
  }


  public CreateNotificationScheduleCommand periodStartOffset(Integer periodStartOffset) {
    this.periodStartOffset = periodStartOffset;
    return this;
  }

  /**
   * The offset of the period start date, in days
   * minimum: 0
   * maximum: 90
   * @return periodStartOffset
   */
  public Integer getPeriodStartOffset() {
    return periodStartOffset;
  }

  public void setPeriodStartOffset(Integer periodStartOffset) {
    this.periodStartOffset = periodStartOffset;
  }


  public CreateNotificationScheduleCommand periodEndOffset(Integer periodEndOffset) {
    this.periodEndOffset = periodEndOffset;
    return this;
  }

  /**
   * The offset of the period end date, in days
   * minimum: 1
   * maximum: 90
   * @return periodEndOffset
   */
  public Integer getPeriodEndOffset() {
    return periodEndOffset;
  }

  public void setPeriodEndOffset(Integer periodEndOffset) {
    this.periodEndOffset = periodEndOffset;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateNotificationScheduleCommand createNotificationScheduleCommand = (CreateNotificationScheduleCommand) o;
    return Objects.equals(this.eventType, createNotificationScheduleCommand.eventType) &&
        Objects.equals(this.schedule, createNotificationScheduleCommand.schedule) &&
        Objects.equals(this.periodStartOffset, createNotificationScheduleCommand.periodStartOffset) &&
        Objects.equals(this.periodEndOffset, createNotificationScheduleCommand.periodEndOffset);
  }

  @Override
  public int hashCode() {
    return Objects.hash(eventType, schedule, periodStartOffset, periodEndOffset);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateNotificationScheduleCommand {\n");
    sb.append("    eventType: ").append(toIndentedString(eventType)).append("\n");
    sb.append("    schedule: ").append(toIndentedString(schedule)).append("\n");
    sb.append("    periodStartOffset: ").append(toIndentedString(periodStartOffset)).append("\n");
    sb.append("    periodEndOffset: ").append(toIndentedString(periodEndOffset)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("eventType", "schedule", "periodStartOffset", "periodEndOffset"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("eventType", "schedule", "periodStartOffset", "periodEndOffset"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateNotificationScheduleCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateNotificationScheduleCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CreateNotificationScheduleCommand is not found in the empty JSON string", CreateNotificationScheduleCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreateNotificationScheduleCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("eventType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `eventType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("eventType").toString()));
      }
      // validate the required field `schedule`
      NotificationSchedule.validateJsonElement(jsonObj.get("schedule"));
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreateNotificationScheduleCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateNotificationScheduleCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateNotificationScheduleCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateNotificationScheduleCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateNotificationScheduleCommand>() {
           @Override
           public void write(JsonWriter out, CreateNotificationScheduleCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreateNotificationScheduleCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

