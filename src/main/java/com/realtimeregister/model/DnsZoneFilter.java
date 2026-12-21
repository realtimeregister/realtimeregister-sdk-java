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
import com.realtimeregister.model.DnsService;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;

/**
 * The fields listDnsZones filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listDnsZones}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * DnsZoneFilter.params().filter(DnsZoneFilter.id.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class DnsZoneFilter {

  private DnsZoneFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<DnsZoneFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<DnsZoneFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<DnsZoneFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>id</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, DnsZoneFilter> id =
      new com.realtimeregister.Filter.NumberField<Long, DnsZoneFilter>("id");

  /**
   * <code>name</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DnsZoneFilter> name =
      new com.realtimeregister.Filter.TextField<DnsZoneFilter>("name");

  /**
   * <code>createdDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<DnsZoneFilter> createdDate =
      new com.realtimeregister.Filter.TimeField<DnsZoneFilter>("createdDate");

  /**
   * <code>updatedDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<DnsZoneFilter> updatedDate =
      new com.realtimeregister.Filter.TimeField<DnsZoneFilter>("updatedDate");

  /**
   * <code>deletionDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<DnsZoneFilter> deletionDate =
      new com.realtimeregister.Filter.TimeField<DnsZoneFilter>("deletionDate");

  /**
   * <code>service</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<DnsService, DnsZoneFilter> service =
      new com.realtimeregister.Filter.EnumField<DnsService, DnsZoneFilter>("service");

  /**
   * <code>template</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DnsZoneFilter> template =
      new com.realtimeregister.Filter.TextField<DnsZoneFilter>("template");

  /**
   * <code>master</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DnsZoneFilter> master =
      new com.realtimeregister.Filter.TextField<DnsZoneFilter>("master");

  /**
   * <code>dnssec</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<DnsZoneFilter> dnssec =
      new com.realtimeregister.Filter.BooleanField<DnsZoneFilter>("dnssec");

  /**
   * <code>ns</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<DnsZoneFilter> ns =
      new com.realtimeregister.Filter.TextField<DnsZoneFilter>("ns");

  /**
   * <code>managed</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<DnsZoneFilter> managed =
      new com.realtimeregister.Filter.BooleanField<DnsZoneFilter>("managed");

  /**
   * <code>content</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<DnsZoneFilter> content =
      new com.realtimeregister.Filter.TextField<DnsZoneFilter>("content");

  /**
   * <code>publicKey</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<DnsZoneFilter> publicKey =
      new com.realtimeregister.Filter.TextField<DnsZoneFilter>("publicKey");
}

