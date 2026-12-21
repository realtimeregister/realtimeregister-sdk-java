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
import com.realtimeregister.model.CertificateStatus;
import com.realtimeregister.model.CertificateType;
import com.realtimeregister.model.PublicKeyAlgorithm;
import com.realtimeregister.model.SslValidationType;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;

/**
 * The fields listCertificates filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listCertificates}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * CertificateFilter.params().filter(CertificateFilter.id.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class CertificateFilter {

  private CertificateFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<CertificateFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<CertificateFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<CertificateFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>id</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, CertificateFilter> id =
      new com.realtimeregister.Filter.NumberField<Long, CertificateFilter>("id");

  /**
   * <code>domainName</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> domainName =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("domainName");

  /**
   * <code>validationType</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<SslValidationType, CertificateFilter> validationType =
      new com.realtimeregister.Filter.EnumField<SslValidationType, CertificateFilter>("validationType");

  /**
   * <code>certificateType</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<CertificateType, CertificateFilter> certificateType =
      new com.realtimeregister.Filter.EnumField<CertificateType, CertificateFilter>("certificateType");

  /**
   * <code>product</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> product =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("product");

  /**
   * <code>organization</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> organization =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("organization");

  /**
   * <code>department</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> department =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("department");

  /**
   * <code>providerId</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> providerId =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("providerId");

  /**
   * <code>postalCode</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> postalCode =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("postalCode");

  /**
   * <code>city</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> city =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("city");

  /**
   * <code>state</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> state =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("state");

  /**
   * <code>country</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> country =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("country");

  /**
   * <code>startDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<CertificateFilter> startDate =
      new com.realtimeregister.Filter.TimeField<CertificateFilter>("startDate");

  /**
   * <code>expiryDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<CertificateFilter> expiryDate =
      new com.realtimeregister.Filter.TimeField<CertificateFilter>("expiryDate");

  /**
   * <code>subscriptionEndDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<CertificateFilter> subscriptionEndDate =
      new com.realtimeregister.Filter.TimeField<CertificateFilter>("subscriptionEndDate");

  /**
   * <code>contact</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> contact =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("contact");

  /**
   * <code>coc</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> coc =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("coc");

  /**
   * <code>status</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<CertificateStatus, CertificateFilter> status =
      new com.realtimeregister.Filter.EnumField<CertificateStatus, CertificateFilter>("status");

  /**
   * <code>publicKeyAlgorithm</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<PublicKeyAlgorithm, CertificateFilter> publicKeyAlgorithm =
      new com.realtimeregister.Filter.EnumField<PublicKeyAlgorithm, CertificateFilter>("publicKeyAlgorithm");

  /**
   * <code>publicKeySize</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Integer, CertificateFilter> publicKeySize =
      new com.realtimeregister.Filter.NumberField<Integer, CertificateFilter>("publicKeySize");

  /**
   * <code>fingerprint</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> fingerprint =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("fingerprint");

  /**
   * <code>process</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Long, CertificateFilter> process =
      new com.realtimeregister.Filter.NumberField<Long, CertificateFilter>("process");

  /**
   * <code>addressLine</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> addressLine =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("addressLine");

  /**
   * <code>san</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<CertificateFilter> san =
      new com.realtimeregister.Filter.TextField<CertificateFilter>("san");
}

