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
import java.util.Arrays;

/**
 * How {@code listNotifications} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class NotificationOrder {

  private NotificationOrder() {
  }

  /**
   * By eventType, ascending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> eventType =
      new com.realtimeregister.Filter.Order<>("eventType");

  /**
   * By eventType, descending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> eventTypeDesc =
      new com.realtimeregister.Filter.Order<>("-eventType");

  /**
   * By notificationType, ascending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> notificationType =
      new com.realtimeregister.Filter.Order<>("notificationType");

  /**
   * By notificationType, descending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> notificationTypeDesc =
      new com.realtimeregister.Filter.Order<>("-notificationType");

  /**
   * By id, ascending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> id =
      new com.realtimeregister.Filter.Order<>("id");

  /**
   * By id, descending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> idDesc =
      new com.realtimeregister.Filter.Order<>("-id");

  /**
   * By process, ascending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> process =
      new com.realtimeregister.Filter.Order<>("process");

  /**
   * By process, descending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> processDesc =
      new com.realtimeregister.Filter.Order<>("-process");

  /**
   * By fireDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> fireDate =
      new com.realtimeregister.Filter.Order<>("fireDate");

  /**
   * By fireDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> fireDateDesc =
      new com.realtimeregister.Filter.Order<>("-fireDate");

  /**
   * By readDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> readDate =
      new com.realtimeregister.Filter.Order<>("readDate");

  /**
   * By readDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> readDateDesc =
      new com.realtimeregister.Filter.Order<>("-readDate");

  /**
   * By acknowledgeDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> acknowledgeDate =
      new com.realtimeregister.Filter.Order<>("acknowledgeDate");

  /**
   * By acknowledgeDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> acknowledgeDateDesc =
      new com.realtimeregister.Filter.Order<>("-acknowledgeDate");

  /**
   * By message, ascending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> message =
      new com.realtimeregister.Filter.Order<>("message");

  /**
   * By message, descending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> messageDesc =
      new com.realtimeregister.Filter.Order<>("-message");

  /**
   * By reason, ascending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> reason =
      new com.realtimeregister.Filter.Order<>("reason");

  /**
   * By reason, descending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> reasonDesc =
      new com.realtimeregister.Filter.Order<>("-reason");

  /**
   * By isAsync, ascending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> isAsync =
      new com.realtimeregister.Filter.Order<>("isAsync");

  /**
   * By isAsync, descending.
   */
  public static final com.realtimeregister.Filter.Order<NotificationFilter> isAsyncDesc =
      new com.realtimeregister.Filter.Order<>("-isAsync");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<NotificationFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

