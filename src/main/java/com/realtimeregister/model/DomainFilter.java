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
import com.realtimeregister.model.DnsService;
import com.realtimeregister.model.DomainStatus;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;

/**
 * The fields listDomains filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listDomains}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * DomainFilter.params().filter(DomainFilter.domainName.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class DomainFilter {

  private DomainFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<DomainFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<DomainFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<DomainFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>domainName</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> domainName =
      new com.realtimeregister.Filter.TextField<DomainFilter>("domainName");

  /**
   * <code>createdDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<DomainFilter> createdDate =
      new com.realtimeregister.Filter.TimeField<DomainFilter>("createdDate");

  /**
   * <code>updatedDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<DomainFilter> updatedDate =
      new com.realtimeregister.Filter.TimeField<DomainFilter>("updatedDate");

  /**
   * <code>expiryDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<DomainFilter> expiryDate =
      new com.realtimeregister.Filter.TimeField<DomainFilter>("expiryDate");

  /**
   * <code>registrant</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> registrant =
      new com.realtimeregister.Filter.TextField<DomainFilter>("registrant");

  /**
   * <code>brand</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> brand =
      new com.realtimeregister.Filter.TextField<DomainFilter>("brand");

  /**
   * <code>autoRenew</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<DomainFilter> autoRenew =
      new com.realtimeregister.Filter.BooleanField<DomainFilter>("autoRenew");

  /**
   * <code>childHosts</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> childHosts =
      new com.realtimeregister.Filter.TextField<DomainFilter>("childHosts");

  /**
   * <code>languageCode</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> languageCode =
      new com.realtimeregister.Filter.TextField<DomainFilter>("languageCode");

  /**
   * <code>ns</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> ns =
      new com.realtimeregister.Filter.TextField<DomainFilter>("ns");

  /**
   * <code>publicKey</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> publicKey =
      new com.realtimeregister.Filter.TextField<DomainFilter>("publicKey");

  /**
   * <code>status</code>, a list of values, each an enum value. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.EnumField<DomainStatus, DomainFilter> status =
      new com.realtimeregister.Filter.EnumField<DomainStatus, DomainFilter>("status");

  /**
   * <code>admin</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> admin =
      new com.realtimeregister.Filter.TextField<DomainFilter>("admin");

  /**
   * <code>billing</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> billing =
      new com.realtimeregister.Filter.TextField<DomainFilter>("billing");

  /**
   * <code>tech</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> tech =
      new com.realtimeregister.Filter.TextField<DomainFilter>("tech");

  /**
   * <code>dnsSec</code>, a boolean.
   */
  public static final com.realtimeregister.Filter.BooleanField<DomainFilter> dnsSec =
      new com.realtimeregister.Filter.BooleanField<DomainFilter>("dnsSec");

  /**
   * <code>privacyProtect</code>, a boolean.
   */
  public static final com.realtimeregister.Filter.BooleanField<DomainFilter> privacyProtect =
      new com.realtimeregister.Filter.BooleanField<DomainFilter>("privacyProtect");

  /**
   * <code>premium</code>, a boolean.
   */
  public static final com.realtimeregister.Filter.BooleanField<DomainFilter> premium =
      new com.realtimeregister.Filter.BooleanField<DomainFilter>("premium");

  /**
   * <code>gateway</code>, a boolean.
   */
  public static final com.realtimeregister.Filter.BooleanField<DomainFilter> gateway =
      new com.realtimeregister.Filter.BooleanField<DomainFilter>("gateway");

  /**
   * <code>tld</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> tld =
      new com.realtimeregister.Filter.TextField<DomainFilter>("tld");

  /**
   * <code>sld</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> sld =
      new com.realtimeregister.Filter.TextField<DomainFilter>("sld");

  /**
   * <code>autoRenewPeriod</code>, an integer.
   */
  public static final com.realtimeregister.Filter.NumberField<Integer, DomainFilter> autoRenewPeriod =
      new com.realtimeregister.Filter.NumberField<Integer, DomainFilter>("autoRenewPeriod");

  /**
   * <code>registryAccount</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> registryAccount =
      new com.realtimeregister.Filter.TextField<DomainFilter>("registryAccount");

  /**
   * <code>registry</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> registry =
      new com.realtimeregister.Filter.TextField<DomainFilter>("registry");

  /**
   * <code>zone</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<DnsService, DomainFilter> zone =
      new com.realtimeregister.Filter.EnumField<DnsService, DomainFilter>("zone");

  /**
   * <code>template</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<DomainFilter> template =
      new com.realtimeregister.Filter.TextField<DomainFilter>("template");
}

