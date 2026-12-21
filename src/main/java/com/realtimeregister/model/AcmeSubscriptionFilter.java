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
import com.realtimeregister.model.AcmeSubscriptionStatus;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;

/**
 * The fields listAcmeSubscriptions filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listAcmeSubscriptions}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * AcmeSubscriptionFilter.params().filter(AcmeSubscriptionFilter.id.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class AcmeSubscriptionFilter {

  private AcmeSubscriptionFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<AcmeSubscriptionFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<AcmeSubscriptionFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>id</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, AcmeSubscriptionFilter> id =
      new com.realtimeregister.Filter.NumberField<Long, AcmeSubscriptionFilter>("id");

  /**
   * <code>domainNames</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter> domainNames =
      new com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter>("domainNames");

  /**
   * <code>product</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter> product =
      new com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter>("product");

  /**
   * <code>organization</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter> organization =
      new com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter>("organization");

  /**
   * <code>postalCode</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter> postalCode =
      new com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter>("postalCode");

  /**
   * <code>city</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter> city =
      new com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter>("city");

  /**
   * <code>state</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter> state =
      new com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter>("state");

  /**
   * <code>address</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter> address =
      new com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter>("address");

  /**
   * <code>status</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<AcmeSubscriptionStatus, AcmeSubscriptionFilter> status =
      new com.realtimeregister.Filter.EnumField<AcmeSubscriptionStatus, AcmeSubscriptionFilter>("status");

  /**
   * <code>country</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter> country =
      new com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter>("country");

  /**
   * <code>expiryDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<AcmeSubscriptionFilter> expiryDate =
      new com.realtimeregister.Filter.TimeField<AcmeSubscriptionFilter>("expiryDate");

  /**
   * <code>createdDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<AcmeSubscriptionFilter> createdDate =
      new com.realtimeregister.Filter.TimeField<AcmeSubscriptionFilter>("createdDate");

  /**
   * <code>updatedDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<AcmeSubscriptionFilter> updatedDate =
      new com.realtimeregister.Filter.TimeField<AcmeSubscriptionFilter>("updatedDate");

  /**
   * <code>period</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Integer, AcmeSubscriptionFilter> period =
      new com.realtimeregister.Filter.NumberField<Integer, AcmeSubscriptionFilter>("period");

  /**
   * <code>directoryUrl</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter> directoryUrl =
      new com.realtimeregister.Filter.TextField<AcmeSubscriptionFilter>("directoryUrl");

  /**
   * <code>autoRenew</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<AcmeSubscriptionFilter> autoRenew =
      new com.realtimeregister.Filter.BooleanField<AcmeSubscriptionFilter>("autoRenew");

  /**
   * <code>orgValidUntil</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<AcmeSubscriptionFilter> orgValidUntil =
      new com.realtimeregister.Filter.TimeField<AcmeSubscriptionFilter>("orgValidUntil");
}

