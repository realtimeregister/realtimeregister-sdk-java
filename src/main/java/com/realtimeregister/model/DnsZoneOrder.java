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
 * How {@code listDnsZones} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class DnsZoneOrder {

  private DnsZoneOrder() {
  }

  /**
   * By id, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> id =
      new com.realtimeregister.Filter.Order<>("id");

  /**
   * By id, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> idDesc =
      new com.realtimeregister.Filter.Order<>("-id");

  /**
   * By name, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> name =
      new com.realtimeregister.Filter.Order<>("name");

  /**
   * By name, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> nameDesc =
      new com.realtimeregister.Filter.Order<>("-name");

  /**
   * By createdDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> createdDate =
      new com.realtimeregister.Filter.Order<>("createdDate");

  /**
   * By createdDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> createdDateDesc =
      new com.realtimeregister.Filter.Order<>("-createdDate");

  /**
   * By updatedDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> updatedDate =
      new com.realtimeregister.Filter.Order<>("updatedDate");

  /**
   * By updatedDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> updatedDateDesc =
      new com.realtimeregister.Filter.Order<>("-updatedDate");

  /**
   * By deletionDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> deletionDate =
      new com.realtimeregister.Filter.Order<>("deletionDate");

  /**
   * By deletionDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> deletionDateDesc =
      new com.realtimeregister.Filter.Order<>("-deletionDate");

  /**
   * By service, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> service =
      new com.realtimeregister.Filter.Order<>("service");

  /**
   * By service, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> serviceDesc =
      new com.realtimeregister.Filter.Order<>("-service");

  /**
   * By template, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> template =
      new com.realtimeregister.Filter.Order<>("template");

  /**
   * By template, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> templateDesc =
      new com.realtimeregister.Filter.Order<>("-template");

  /**
   * By master, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> master =
      new com.realtimeregister.Filter.Order<>("master");

  /**
   * By master, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> masterDesc =
      new com.realtimeregister.Filter.Order<>("-master");

  /**
   * By dnssec, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> dnssec =
      new com.realtimeregister.Filter.Order<>("dnssec");

  /**
   * By dnssec, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> dnssecDesc =
      new com.realtimeregister.Filter.Order<>("-dnssec");

  /**
   * By managed, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> managed =
      new com.realtimeregister.Filter.Order<>("managed");

  /**
   * By managed, descending.
   */
  public static final com.realtimeregister.Filter.Order<DnsZoneFilter> managedDesc =
      new com.realtimeregister.Filter.Order<>("-managed");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<DnsZoneFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

