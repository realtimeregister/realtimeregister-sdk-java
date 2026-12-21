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
import java.time.OffsetDateTime;
import java.util.Arrays;

/**
 * The fields listBrands filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listBrands}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * BrandFilter.params().filter(BrandFilter.handle.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class BrandFilter {

  private BrandFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<BrandFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<BrandFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<BrandFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>handle</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> handle =
      new com.realtimeregister.Filter.TextField<BrandFilter>("handle");

  /**
   * <code>locale</code>, an enum value. One of <code>en-US</code>, <code>nl-NL</code>, <code>ko-KR</code>, <code>tr-TR</code>, <code>it-IT</code>, <code>fr-FR</code>, <code>uk-UA</code>, <code>da-DK</code>, <code>es-ES</code>, <code>pt-PT</code>, <code>de-DE</code>, <code>fi-FI</code>, <code>et-ET</code>, <code>ru-RU</code>, <code>sv-SE</code>, <code>nb-NO</code>, <code>hi-IN</code>, <code>id-ID</code>, <code>ja-JP</code>, <code>nl-BE</code>, <code>pl-PL</code>, <code>lt-LT</code>, <code>pt-BR</code>, <code>ro-RO</code>. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<String, BrandFilter> locale =
      new com.realtimeregister.Filter.EnumField<String, BrandFilter>("locale");

  /**
   * <code>hideOptionalTerms</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<BrandFilter> hideOptionalTerms =
      new com.realtimeregister.Filter.BooleanField<BrandFilter>("hideOptionalTerms");

  /**
   * <code>organization</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> organization =
      new com.realtimeregister.Filter.TextField<BrandFilter>("organization");

  /**
   * <code>addressLine</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> addressLine =
      new com.realtimeregister.Filter.TextField<BrandFilter>("addressLine");

  /**
   * <code>postalCode</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> postalCode =
      new com.realtimeregister.Filter.TextField<BrandFilter>("postalCode");

  /**
   * <code>city</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> city =
      new com.realtimeregister.Filter.TextField<BrandFilter>("city");

  /**
   * <code>state</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> state =
      new com.realtimeregister.Filter.TextField<BrandFilter>("state");

  /**
   * <code>country</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> country =
      new com.realtimeregister.Filter.TextField<BrandFilter>("country");

  /**
   * <code>contactUrl</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> contactUrl =
      new com.realtimeregister.Filter.TextField<BrandFilter>("contactUrl");

  /**
   * <code>url</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> url =
      new com.realtimeregister.Filter.TextField<BrandFilter>("url");

  /**
   * <code>email</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> email =
      new com.realtimeregister.Filter.TextField<BrandFilter>("email");

  /**
   * <code>contactEmail</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> contactEmail =
      new com.realtimeregister.Filter.TextField<BrandFilter>("contactEmail");

  /**
   * <code>replyToEmail</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> replyToEmail =
      new com.realtimeregister.Filter.TextField<BrandFilter>("replyToEmail");

  /**
   * <code>voice</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> voice =
      new com.realtimeregister.Filter.TextField<BrandFilter>("voice");

  /**
   * <code>fax</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> fax =
      new com.realtimeregister.Filter.TextField<BrandFilter>("fax");

  /**
   * <code>privacyContact</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> privacyContact =
      new com.realtimeregister.Filter.TextField<BrandFilter>("privacyContact");

  /**
   * <code>abuseContact</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> abuseContact =
      new com.realtimeregister.Filter.TextField<BrandFilter>("abuseContact");

  /**
   * <code>createdDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<BrandFilter> createdDate =
      new com.realtimeregister.Filter.TimeField<BrandFilter>("createdDate");

  /**
   * <code>updatedDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<BrandFilter> updatedDate =
      new com.realtimeregister.Filter.TimeField<BrandFilter>("updatedDate");

  /**
   * <code>spfInvalidSince</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<BrandFilter> spfInvalidSince =
      new com.realtimeregister.Filter.TimeField<BrandFilter>("spfInvalidSince");

  /**
   * <code>dkimInvalidSince</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<BrandFilter> dkimInvalidSince =
      new com.realtimeregister.Filter.TimeField<BrandFilter>("dkimInvalidSince");

  /**
   * <code>dkimSelector</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<BrandFilter> dkimSelector =
      new com.realtimeregister.Filter.TextField<BrandFilter>("dkimSelector");
}

