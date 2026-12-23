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
import java.time.OffsetDateTime;
import java.util.Arrays;

/**
 * The fields listSiteLockSites filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listSiteLockSites}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * SiteLockSiteFilter.params().filter(SiteLockSiteFilter.domainName.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class SiteLockSiteFilter {

  private SiteLockSiteFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<SiteLockSiteFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<SiteLockSiteFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<SiteLockSiteFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>domainName</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<SiteLockSiteFilter> domainName =
      new com.realtimeregister.Filter.TextField<SiteLockSiteFilter>("domainName");

  /**
   * <code>createdDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<SiteLockSiteFilter> createdDate =
      new com.realtimeregister.Filter.TimeField<SiteLockSiteFilter>("createdDate");

  /**
   * <code>updatedDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<SiteLockSiteFilter> updatedDate =
      new com.realtimeregister.Filter.TimeField<SiteLockSiteFilter>("updatedDate");

  /**
   * <code>renewalDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<SiteLockSiteFilter> renewalDate =
      new com.realtimeregister.Filter.TimeField<SiteLockSiteFilter>("renewalDate");

  /**
   * <code>account</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<SiteLockSiteFilter> account =
      new com.realtimeregister.Filter.TextField<SiteLockSiteFilter>("account");

  /**
   * <code>plan</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<SiteLockSiteFilter> plan =
      new com.realtimeregister.Filter.TextField<SiteLockSiteFilter>("plan");

  /**
   * <code>addOnId</code>, a list of values, each an integer. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, SiteLockSiteFilter> addOnId =
      new com.realtimeregister.Filter.NumberField<Long, SiteLockSiteFilter>("addOnId");

  /**
   * <code>addOnRenewalDate</code>, a list of values, each a timestamp. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TimeField<SiteLockSiteFilter> addOnRenewalDate =
      new com.realtimeregister.Filter.TimeField<SiteLockSiteFilter>("addOnRenewalDate");

  /**
   * <code>addOnProduct</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<SiteLockSiteFilter> addOnProduct =
      new com.realtimeregister.Filter.TextField<SiteLockSiteFilter>("addOnProduct");
}

