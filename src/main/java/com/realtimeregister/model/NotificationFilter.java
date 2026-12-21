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
import java.time.OffsetDateTime;
import java.util.Arrays;

/**
 * The fields listNotifications filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listNotifications}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * NotificationFilter.params().filter(NotificationFilter.eventType.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class NotificationFilter {

  private NotificationFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<NotificationFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<NotificationFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<NotificationFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>eventType</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<NotificationFilter> eventType =
      new com.realtimeregister.Filter.TextField<NotificationFilter>("eventType");

  /**
   * <code>notificationType</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<NotificationFilter> notificationType =
      new com.realtimeregister.Filter.TextField<NotificationFilter>("notificationType");

  /**
   * <code>id</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, NotificationFilter> id =
      new com.realtimeregister.Filter.NumberField<Long, NotificationFilter>("id");

  /**
   * <code>process</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, NotificationFilter> process =
      new com.realtimeregister.Filter.NumberField<Long, NotificationFilter>("process");

  /**
   * <code>fireDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<NotificationFilter> fireDate =
      new com.realtimeregister.Filter.TimeField<NotificationFilter>("fireDate");

  /**
   * <code>readDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<NotificationFilter> readDate =
      new com.realtimeregister.Filter.TimeField<NotificationFilter>("readDate");

  /**
   * <code>acknowledgeDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<NotificationFilter> acknowledgeDate =
      new com.realtimeregister.Filter.TimeField<NotificationFilter>("acknowledgeDate");

  /**
   * <code>message</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<NotificationFilter> message =
      new com.realtimeregister.Filter.TextField<NotificationFilter>("message");

  /**
   * <code>reason</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<NotificationFilter> reason =
      new com.realtimeregister.Filter.TextField<NotificationFilter>("reason");

  /**
   * <code>isAsync</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<NotificationFilter> isAsync =
      new com.realtimeregister.Filter.BooleanField<NotificationFilter>("isAsync");
}

