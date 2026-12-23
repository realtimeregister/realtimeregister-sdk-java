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
 * How {@code listDnsTemplates} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class DnsTemplateOrder {

  private DnsTemplateOrder() {
  }

  /**
   * By name, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsTemplateFilter> name =
      new com.realtimeregister.Filter.Order<>("name");

  /**
   * By name, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsTemplateFilter> nameDesc =
      new com.realtimeregister.Filter.Order<>("-name");

  /**
   * By createdDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsTemplateFilter> createdDate =
      new com.realtimeregister.Filter.Order<>("createdDate");

  /**
   * By createdDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsTemplateFilter> createdDateDesc =
      new com.realtimeregister.Filter.Order<>("-createdDate");

  /**
   * By updatedDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsTemplateFilter> updatedDate =
      new com.realtimeregister.Filter.Order<>("updatedDate");

  /**
   * By updatedDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsTemplateFilter> updatedDateDesc =
      new com.realtimeregister.Filter.Order<>("-updatedDate");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<DnsTemplateFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

