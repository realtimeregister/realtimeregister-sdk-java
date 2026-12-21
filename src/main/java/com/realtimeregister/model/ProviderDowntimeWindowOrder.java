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
 * How {@code listProviderDowntimeWindows} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class ProviderDowntimeWindowOrder {

  private ProviderDowntimeWindowOrder() {
  }

  /**
   * By id, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderDowntimeWindowFilter> id =
      new com.realtimeregister.Filter.Order<>("id");

  /**
   * By id, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderDowntimeWindowFilter> idDesc =
      new com.realtimeregister.Filter.Order<>("-id");

  /**
   * By startDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderDowntimeWindowFilter> startDate =
      new com.realtimeregister.Filter.Order<>("startDate");

  /**
   * By startDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderDowntimeWindowFilter> startDateDesc =
      new com.realtimeregister.Filter.Order<>("-startDate");

  /**
   * By endDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderDowntimeWindowFilter> endDate =
      new com.realtimeregister.Filter.Order<>("endDate");

  /**
   * By endDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderDowntimeWindowFilter> endDateDesc =
      new com.realtimeregister.Filter.Order<>("-endDate");

  /**
   * By name, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderDowntimeWindowFilter> name =
      new com.realtimeregister.Filter.Order<>("name");

  /**
   * By name, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderDowntimeWindowFilter> nameDesc =
      new com.realtimeregister.Filter.Order<>("-name");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<ProviderDowntimeWindowFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

