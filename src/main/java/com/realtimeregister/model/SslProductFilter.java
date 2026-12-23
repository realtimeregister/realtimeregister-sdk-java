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
import com.realtimeregister.model.CertificateType;
import com.realtimeregister.model.SslProductFeature;
import com.realtimeregister.model.SslValidationType;
import java.io.IOException;
import java.util.Arrays;

/**
 * The fields listSslProducts filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listSslProducts}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * SslProductFilter.params().filter(SslProductFilter.product.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class SslProductFilter {

  private SslProductFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<SslProductFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<SslProductFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<SslProductFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>product</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<SslProductFilter> product =
      new com.realtimeregister.Filter.TextField<SslProductFilter>("product");

  /**
   * <code>brand</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<SslProductFilter> brand =
      new com.realtimeregister.Filter.TextField<SslProductFilter>("brand");

  /**
   * <code>name</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<SslProductFilter> name =
      new com.realtimeregister.Filter.TextField<SslProductFilter>("name");

  /**
   * <code>validationType</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<SslValidationType, SslProductFilter> validationType =
      new com.realtimeregister.Filter.EnumField<SslValidationType, SslProductFilter>("validationType");

  /**
   * <code>certificateType</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<CertificateType, SslProductFilter> certificateType =
      new com.realtimeregister.Filter.EnumField<CertificateType, SslProductFilter>("certificateType");

  /**
   * <code>features</code>, a list of values, each an enum value. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.EnumField<SslProductFeature, SslProductFilter> features =
      new com.realtimeregister.Filter.EnumField<SslProductFeature, SslProductFilter>("features");

  /**
   * <code>periods</code>, a list of values, each an integer. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.NumberField<Integer, SslProductFilter> periods =
      new com.realtimeregister.Filter.NumberField<Integer, SslProductFilter>("periods");

  /**
   * <code>renewFrom</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<SslProductFilter> renewFrom =
      new com.realtimeregister.Filter.TextField<SslProductFilter>("renewFrom");

  /**
   * <code>warranty</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, SslProductFilter> warranty =
      new com.realtimeregister.Filter.NumberField<Long, SslProductFilter>("warranty");

  /**
   * <code>issueTime</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<SslProductFilter> issueTime =
      new com.realtimeregister.Filter.TextField<SslProductFilter>("issueTime");

  /**
   * <code>includedDomains</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, SslProductFilter> includedDomains =
      new com.realtimeregister.Filter.NumberField<Long, SslProductFilter>("includedDomains");

  /**
   * <code>maxDomains</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, SslProductFilter> maxDomains =
      new com.realtimeregister.Filter.NumberField<Long, SslProductFilter>("maxDomains");
}

