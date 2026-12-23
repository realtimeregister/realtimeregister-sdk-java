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
 * What a {@code fields} selection of {@code DnsTemplate} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class DnsTemplateFields {

  private DnsTemplateFields() {
  }

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> createdDate =
      new com.realtimeregister.Filter.Selected<>("createdDate");

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> updatedDate =
      new com.realtimeregister.Filter.Selected<>("updatedDate");

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> name =
      new com.realtimeregister.Filter.Selected<>("name");

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> hostMaster =
      new com.realtimeregister.Filter.Selected<>("hostMaster");

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> refresh =
      new com.realtimeregister.Filter.Selected<>("refresh");

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> retry =
      new com.realtimeregister.Filter.Selected<>("retry");

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> expire =
      new com.realtimeregister.Filter.Selected<>("expire");

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> ttl =
      new com.realtimeregister.Filter.Selected<>("ttl");

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> defaultRecords =
      new com.realtimeregister.Filter.Selected<>("defaultRecords");

  public static final com.realtimeregister.Filter.Selected<DnsTemplateFields> records =
      new com.realtimeregister.Filter.Selected<>("records");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<DnsTemplateFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

