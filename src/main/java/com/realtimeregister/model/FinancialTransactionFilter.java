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
 * The fields listFinancialTransactions filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listFinancialTransactions}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * FinancialTransactionFilter.params().filter(FinancialTransactionFilter.id.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class FinancialTransactionFilter {

  private FinancialTransactionFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<FinancialTransactionFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<FinancialTransactionFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<FinancialTransactionFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>id</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, FinancialTransactionFilter> id =
      new com.realtimeregister.Filter.NumberField<Long, FinancialTransactionFilter>("id");

  /**
   * <code>date</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<FinancialTransactionFilter> date =
      new com.realtimeregister.Filter.TimeField<FinancialTransactionFilter>("date");

  /**
   * <code>amount</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, FinancialTransactionFilter> amount =
      new com.realtimeregister.Filter.NumberField<Long, FinancialTransactionFilter>("amount");

  /**
   * <code>processId</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, FinancialTransactionFilter> processId =
      new com.realtimeregister.Filter.NumberField<Long, FinancialTransactionFilter>("processId");

  /**
   * <code>processType</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<FinancialTransactionFilter> processType =
      new com.realtimeregister.Filter.TextField<FinancialTransactionFilter>("processType");

  /**
   * <code>processAction</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<FinancialTransactionFilter> processAction =
      new com.realtimeregister.Filter.TextField<FinancialTransactionFilter>("processAction");

  /**
   * <code>processIdentifier</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<FinancialTransactionFilter> processIdentifier =
      new com.realtimeregister.Filter.TextField<FinancialTransactionFilter>("processIdentifier");

  /**
   * <code>billableAmount</code>, a list of values, each an integer. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, FinancialTransactionFilter> billableAmount =
      new com.realtimeregister.Filter.NumberField<Long, FinancialTransactionFilter>("billableAmount");

  /**
   * <code>billableProduct</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<FinancialTransactionFilter> billableProduct =
      new com.realtimeregister.Filter.TextField<FinancialTransactionFilter>("billableProduct");

  /**
   * <code>billableAction</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<FinancialTransactionFilter> billableAction =
      new com.realtimeregister.Filter.TextField<FinancialTransactionFilter>("billableAction");

  /**
   * <code>billableProviderName</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<FinancialTransactionFilter> billableProviderName =
      new com.realtimeregister.Filter.TextField<FinancialTransactionFilter>("billableProviderName");

  /**
   * <code>currency</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<FinancialTransactionFilter> currency =
      new com.realtimeregister.Filter.TextField<FinancialTransactionFilter>("currency");
}

