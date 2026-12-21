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
 * How {@code listProcesses} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class ProcessOrder {

  private ProcessOrder() {
  }

  /**
   * By status, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> status =
      new com.realtimeregister.Filter.Order<>("status");

  /**
   * By status, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> statusDesc =
      new com.realtimeregister.Filter.Order<>("-status");

  /**
   * By statusDetail, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> statusDetail =
      new com.realtimeregister.Filter.Order<>("statusDetail");

  /**
   * By statusDetail, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> statusDetailDesc =
      new com.realtimeregister.Filter.Order<>("-statusDetail");

  /**
   * By id, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> id =
      new com.realtimeregister.Filter.Order<>("id");

  /**
   * By id, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> idDesc =
      new com.realtimeregister.Filter.Order<>("-id");

  /**
   * By createdDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> createdDate =
      new com.realtimeregister.Filter.Order<>("createdDate");

  /**
   * By createdDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> createdDateDesc =
      new com.realtimeregister.Filter.Order<>("-createdDate");

  /**
   * By updatedDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> updatedDate =
      new com.realtimeregister.Filter.Order<>("updatedDate");

  /**
   * By updatedDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> updatedDateDesc =
      new com.realtimeregister.Filter.Order<>("-updatedDate");

  /**
   * By startedDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> startedDate =
      new com.realtimeregister.Filter.Order<>("startedDate");

  /**
   * By startedDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> startedDateDesc =
      new com.realtimeregister.Filter.Order<>("-startedDate");

  /**
   * By type, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> type =
      new com.realtimeregister.Filter.Order<>("type");

  /**
   * By type, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> typeDesc =
      new com.realtimeregister.Filter.Order<>("-type");

  /**
   * By action, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> action =
      new com.realtimeregister.Filter.Order<>("action");

  /**
   * By action, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> actionDesc =
      new com.realtimeregister.Filter.Order<>("-action");

  /**
   * By identifier, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> identifier =
      new com.realtimeregister.Filter.Order<>("identifier");

  /**
   * By identifier, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> identifierDesc =
      new com.realtimeregister.Filter.Order<>("-identifier");

  /**
   * By userLogin, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> userLogin =
      new com.realtimeregister.Filter.Order<>("userLogin");

  /**
   * By userLogin, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> userLoginDesc =
      new com.realtimeregister.Filter.Order<>("-userLogin");

  /**
   * By accountLogin, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> accountLogin =
      new com.realtimeregister.Filter.Order<>("accountLogin");

  /**
   * By accountLogin, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> accountLoginDesc =
      new com.realtimeregister.Filter.Order<>("-accountLogin");

  /**
   * By refunded, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> refunded =
      new com.realtimeregister.Filter.Order<>("refunded");

  /**
   * By refunded, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProcessFilter> refundedDesc =
      new com.realtimeregister.Filter.Order<>("-refunded");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<ProcessFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

