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
import com.realtimeregister.model.ProcessStatus;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;

/**
 * The fields listProcesses filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listProcesses}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * ProcessFilter.params().filter(ProcessFilter.status.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class ProcessFilter {

  private ProcessFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<ProcessFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<ProcessFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<ProcessFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>status</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<ProcessStatus, ProcessFilter> status =
      new com.realtimeregister.Filter.EnumField<ProcessStatus, ProcessFilter>("status");

  /**
   * <code>statusDetail</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ProcessFilter> statusDetail =
      new com.realtimeregister.Filter.TextField<ProcessFilter>("statusDetail");

  /**
   * <code>id</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, ProcessFilter> id =
      new com.realtimeregister.Filter.NumberField<Long, ProcessFilter>("id");

  /**
   * <code>createdDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<ProcessFilter> createdDate =
      new com.realtimeregister.Filter.TimeField<ProcessFilter>("createdDate");

  /**
   * <code>updatedDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<ProcessFilter> updatedDate =
      new com.realtimeregister.Filter.TimeField<ProcessFilter>("updatedDate");

  /**
   * <code>startedDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<ProcessFilter> startedDate =
      new com.realtimeregister.Filter.TimeField<ProcessFilter>("startedDate");

  /**
   * <code>error</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<ProcessFilter> error =
      new com.realtimeregister.Filter.TextField<ProcessFilter>("error");

  /**
   * <code>type</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ProcessFilter> type =
      new com.realtimeregister.Filter.TextField<ProcessFilter>("type");

  /**
   * <code>action</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ProcessFilter> action =
      new com.realtimeregister.Filter.TextField<ProcessFilter>("action");

  /**
   * <code>identifier</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ProcessFilter> identifier =
      new com.realtimeregister.Filter.TextField<ProcessFilter>("identifier");

  /**
   * <code>userLogin</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ProcessFilter> userLogin =
      new com.realtimeregister.Filter.TextField<ProcessFilter>("userLogin");

  /**
   * <code>accountLogin</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ProcessFilter> accountLogin =
      new com.realtimeregister.Filter.TextField<ProcessFilter>("accountLogin");

  /**
   * <code>billableAction</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<ProcessFilter> billableAction =
      new com.realtimeregister.Filter.TextField<ProcessFilter>("billableAction");

  /**
   * <code>billableProduct</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<ProcessFilter> billableProduct =
      new com.realtimeregister.Filter.TextField<ProcessFilter>("billableProduct");

  /**
   * <code>billableProvider</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<ProcessFilter> billableProvider =
      new com.realtimeregister.Filter.TextField<ProcessFilter>("billableProvider");

  /**
   * <code>billableQuantity</code>, an integer.
   */
  public static final com.realtimeregister.Filter.NumberField<Integer, ProcessFilter> billableQuantity =
      new com.realtimeregister.Filter.NumberField<Integer, ProcessFilter>("billableQuantity");

  /**
   * <code>refunded</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<ProcessFilter> refunded =
      new com.realtimeregister.Filter.BooleanField<ProcessFilter>("refunded");

  /**
   * <code>detailStatus</code>, an enum value. One of <code>SSL_REQUIRES_ATTENTION</code>.
   */
  public static final com.realtimeregister.Filter.EnumField<String, ProcessFilter> detailStatus =
      new com.realtimeregister.Filter.EnumField<String, ProcessFilter>("detailStatus");
}

