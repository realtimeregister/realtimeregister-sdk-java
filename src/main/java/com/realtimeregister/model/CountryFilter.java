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
 * The fields listCountries filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listCountries}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * CountryFilter.params().filter(CountryFilter.code.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class CountryFilter {

  private CountryFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<CountryFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<CountryFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<CountryFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>code</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CountryFilter> code =
      new com.realtimeregister.Filter.TextField<CountryFilter>("code");

  /**
   * <code>name</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CountryFilter> name =
      new com.realtimeregister.Filter.TextField<CountryFilter>("name");
}

