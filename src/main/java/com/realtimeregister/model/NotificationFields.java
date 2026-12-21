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
import java.io.IOException;
import java.util.Arrays;

/**
 * What a {@code fields} selection of {@code Notification} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class NotificationFields {

  private NotificationFields() {
  }

  public static final com.realtimeregister.Filter.Selected<NotificationFields> id =
      new com.realtimeregister.Filter.Selected<>("id");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> fireDate =
      new com.realtimeregister.Filter.Selected<>("fireDate");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> readDate =
      new com.realtimeregister.Filter.Selected<>("readDate");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> acknowledgeDate =
      new com.realtimeregister.Filter.Selected<>("acknowledgeDate");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> deliveryDate =
      new com.realtimeregister.Filter.Selected<>("deliveryDate");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> message =
      new com.realtimeregister.Filter.Selected<>("message");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> reason =
      new com.realtimeregister.Filter.Selected<>("reason");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> process =
      new com.realtimeregister.Filter.Selected<>("process");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> payload =
      new com.realtimeregister.Filter.Selected<>("payload");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> eventType =
      new com.realtimeregister.Filter.Selected<>("eventType");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> statusDetail =
      new com.realtimeregister.Filter.Selected<>("statusDetail");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> notificationType =
      new com.realtimeregister.Filter.Selected<>("notificationType");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> isAsync =
      new com.realtimeregister.Filter.Selected<>("isAsync");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> processIdentifier =
      new com.realtimeregister.Filter.Selected<>("processIdentifier");

  public static final com.realtimeregister.Filter.Selected<NotificationFields> processType =
      new com.realtimeregister.Filter.Selected<>("processType");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<NotificationFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

