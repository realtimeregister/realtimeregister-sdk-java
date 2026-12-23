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
import com.realtimeregister.model.ApprovalType;
import java.io.IOException;
import java.util.Arrays;

/**
 * The fields listRegistryAccounts filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listRegistryAccounts}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * RegistryAccountFilter.params().filter(RegistryAccountFilter.registry.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class RegistryAccountFilter {

  private RegistryAccountFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<RegistryAccountFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<RegistryAccountFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<RegistryAccountFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>registry</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<RegistryAccountFilter> registry =
      new com.realtimeregister.Filter.TextField<RegistryAccountFilter>("registry");

  /**
   * <code>name</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<RegistryAccountFilter> name =
      new com.realtimeregister.Filter.TextField<RegistryAccountFilter>("name");

  /**
   * <code>loginName</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<RegistryAccountFilter> loginName =
      new com.realtimeregister.Filter.TextField<RegistryAccountFilter>("loginName");

  /**
   * <code>sendWdrpNotifications</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<RegistryAccountFilter> sendWdrpNotifications =
      new com.realtimeregister.Filter.BooleanField<RegistryAccountFilter>("sendWdrpNotifications");

  /**
   * <code>sendErrpNotifications</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<RegistryAccountFilter> sendErrpNotifications =
      new com.realtimeregister.Filter.BooleanField<RegistryAccountFilter>("sendErrpNotifications");

  /**
   * <code>showRdapReseller</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<RegistryAccountFilter> showRdapReseller =
      new com.realtimeregister.Filter.BooleanField<RegistryAccountFilter>("showRdapReseller");

  /**
   * <code>ianaId</code>, an integer. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.NumberField<Integer, RegistryAccountFilter> ianaId =
      new com.realtimeregister.Filter.NumberField<Integer, RegistryAccountFilter>("ianaId");

  /**
   * <code>registrarIdentifier</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<RegistryAccountFilter> registrarIdentifier =
      new com.realtimeregister.Filter.TextField<RegistryAccountFilter>("registrarIdentifier");

  /**
   * <code>registrarSignature</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<RegistryAccountFilter> registrarSignature =
      new com.realtimeregister.Filter.TextField<RegistryAccountFilter>("registrarSignature");

  /**
   * <code>renamedHostDomain</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<RegistryAccountFilter> renamedHostDomain =
      new com.realtimeregister.Filter.TextField<RegistryAccountFilter>("renamedHostDomain");

  /**
   * <code>validationCategory</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<RegistryAccountFilter> validationCategory =
      new com.realtimeregister.Filter.TextField<RegistryAccountFilter>("validationCategory");

  /**
   * <code>registrantChangeApprovalRequired</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<RegistryAccountFilter> registrantChangeApprovalRequired =
      new com.realtimeregister.Filter.BooleanField<RegistryAccountFilter>("registrantChangeApprovalRequired");

  /**
   * <code>registrantChangeTransferLock</code>, a boolean. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.BooleanField<RegistryAccountFilter> registrantChangeTransferLock =
      new com.realtimeregister.Filter.BooleanField<RegistryAccountFilter>("registrantChangeTransferLock");

  /**
   * <code>allowDesignatedAgent</code>, an enum value. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.EnumField<ApprovalType, RegistryAccountFilter> allowDesignatedAgent =
      new com.realtimeregister.Filter.EnumField<ApprovalType, RegistryAccountFilter>("allowDesignatedAgent");

  /**
   * <code>owner</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<RegistryAccountFilter> owner =
      new com.realtimeregister.Filter.TextField<RegistryAccountFilter>("owner");

  /**
   * <code>tlds</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<RegistryAccountFilter> tlds =
      new com.realtimeregister.Filter.TextField<RegistryAccountFilter>("tlds");
}

