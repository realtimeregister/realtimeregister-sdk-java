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
 * What a {@code fields} selection of {@code DnsZone} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class DnsZoneFields {

  private DnsZoneFields() {
  }

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> id =
      new com.realtimeregister.Filter.Selected<>("id");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> createdDate =
      new com.realtimeregister.Filter.Selected<>("createdDate");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> updatedDate =
      new com.realtimeregister.Filter.Selected<>("updatedDate");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> deletionDate =
      new com.realtimeregister.Filter.Selected<>("deletionDate");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> name =
      new com.realtimeregister.Filter.Selected<>("name");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> service =
      new com.realtimeregister.Filter.Selected<>("service");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> template =
      new com.realtimeregister.Filter.Selected<>("template");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> master =
      new com.realtimeregister.Filter.Selected<>("master");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> ns =
      new com.realtimeregister.Filter.Selected<>("ns");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> keyData =
      new com.realtimeregister.Filter.Selected<>("keyData");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> dnssec =
      new com.realtimeregister.Filter.Selected<>("dnssec");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> managed =
      new com.realtimeregister.Filter.Selected<>("managed");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> hostMaster =
      new com.realtimeregister.Filter.Selected<>("hostMaster");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> refresh =
      new com.realtimeregister.Filter.Selected<>("refresh");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> retry =
      new com.realtimeregister.Filter.Selected<>("retry");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> expire =
      new com.realtimeregister.Filter.Selected<>("expire");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> ttl =
      new com.realtimeregister.Filter.Selected<>("ttl");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> defaultRecords =
      new com.realtimeregister.Filter.Selected<>("defaultRecords");

  public static final com.realtimeregister.Filter.Selected<DnsZoneFields> records =
      new com.realtimeregister.Filter.Selected<>("records");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<DnsZoneFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

