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
import com.realtimeregister.model.ContactVerificationClaim;
import com.realtimeregister.model.ContactVerificationMethod;
import com.realtimeregister.model.ContactVerificationProof;
import com.realtimeregister.model.DisclosedField;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;

/**
 * The fields listContacts filters on, one field handle per field. A handle makes the conditions the listing's <code>filter</code> takes, with a method per operator its type allows; conditions on the same field may repeat.
 *
 * <p>The typed field handles of {@code listContacts}: each builds the
 * conditions its listing's {@code filter} takes, with one method per operator the field's
 * type allows, and conditions on the same field may repeat. This is not a data model: it
 * is never sent or read as json.
 *
 * <pre>{@code
 * ContactFilter.params().filter(ContactFilter.addressLine.isNull()).build()
 * }</pre>
 *
 * @see com.realtimeregister.Filter
 */
public final class ContactFilter {

  private ContactFilter() {
  }

  /**
   * The start of this listing's parameters: its conditions and order fit them, and no other
   * listing's do.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ListingParams.Builder<ContactFilter> params() {
    return com.realtimeregister.ListingParams.builder();
  }

  /**
   * The start of this listing's export parameters: what selects the records of an export.
   *
   * @return a builder with every parameter unset
   */
  public static com.realtimeregister.ExportParams.Builder<ContactFilter> exportParams() {
    return com.realtimeregister.ExportParams.builder();
  }

  /**
   * A text handle for a name only known as text: ASCII letters only.
   *
   * @throws IllegalArgumentException when the name is not ASCII letters
   */
  public static com.realtimeregister.Filter.TextField<ContactFilter> field(String name) {
    return new com.realtimeregister.Filter.TextField<>(name);
  }

  /**
   * <code>addressLine</code>, a list of values, each a string. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> addressLine =
      new com.realtimeregister.Filter.TextField<ContactFilter>("addressLine");

  /**
   * <code>handle</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> handle =
      new com.realtimeregister.Filter.TextField<ContactFilter>("handle");

  /**
   * <code>organization</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> organization =
      new com.realtimeregister.Filter.TextField<ContactFilter>("organization");

  /**
   * <code>name</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> name =
      new com.realtimeregister.Filter.TextField<ContactFilter>("name");

  /**
   * <code>postalCode</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> postalCode =
      new com.realtimeregister.Filter.TextField<ContactFilter>("postalCode");

  /**
   * <code>city</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> city =
      new com.realtimeregister.Filter.TextField<ContactFilter>("city");

  /**
   * <code>state</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> state =
      new com.realtimeregister.Filter.TextField<ContactFilter>("state");

  /**
   * <code>country</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> country =
      new com.realtimeregister.Filter.TextField<ContactFilter>("country");

  /**
   * <code>registries</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> registries =
      new com.realtimeregister.Filter.TextField<ContactFilter>("registries");

  /**
   * <code>email</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> email =
      new com.realtimeregister.Filter.TextField<ContactFilter>("email");

  /**
   * <code>voice</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> voice =
      new com.realtimeregister.Filter.TextField<ContactFilter>("voice");

  /**
   * <code>fax</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> fax =
      new com.realtimeregister.Filter.TextField<ContactFilter>("fax");

  /**
   * <code>brand</code>, a string. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> brand =
      new com.realtimeregister.Filter.TextField<ContactFilter>("brand");

  /**
   * <code>validation</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> validation =
      new com.realtimeregister.Filter.TextField<ContactFilter>("validation");

  /**
   * <code>createdDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<ContactFilter> createdDate =
      new com.realtimeregister.Filter.TimeField<ContactFilter>("createdDate");

  /**
   * <code>updatedDate</code>, a timestamp. The listing can also order by it.
   */
  public static final com.realtimeregister.Filter.TimeField<ContactFilter> updatedDate =
      new com.realtimeregister.Filter.TimeField<ContactFilter>("updatedDate");

  /**
   * <code>disclosedFields</code>, a list of values, each an enum value. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.EnumField<DisclosedField, ContactFilter> disclosedFields =
      new com.realtimeregister.Filter.EnumField<DisclosedField, ContactFilter>("disclosedFields");

  /**
   * <code>verificationClaims</code>, a list of values, each an enum value. A condition on a list matches an entity when any of its values matches; <code>ne</code> and <code>not_in</code> match when none does.
   */
  public static final com.realtimeregister.Filter.EnumField<ContactVerificationClaim, ContactFilter> verificationClaims =
      new com.realtimeregister.Filter.EnumField<ContactVerificationClaim, ContactFilter>("verificationClaims");

  /**
   * <code>verificationSource</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> verificationSource =
      new com.realtimeregister.Filter.TextField<ContactFilter>("verificationSource");

  /**
   * <code>verificationDate</code>, a timestamp.
   */
  public static final com.realtimeregister.Filter.TimeField<ContactFilter> verificationDate =
      new com.realtimeregister.Filter.TimeField<ContactFilter>("verificationDate");

  /**
   * <code>verificationMethod</code>, an enum value.
   */
  public static final com.realtimeregister.Filter.EnumField<ContactVerificationMethod, ContactFilter> verificationMethod =
      new com.realtimeregister.Filter.EnumField<ContactVerificationMethod, ContactFilter>("verificationMethod");

  /**
   * <code>verificationProof</code>, an enum value.
   */
  public static final com.realtimeregister.Filter.EnumField<ContactVerificationProof, ContactFilter> verificationProof =
      new com.realtimeregister.Filter.EnumField<ContactVerificationProof, ContactFilter>("verificationProof");

  /**
   * <code>verificationExternalId</code>, a string.
   */
  public static final com.realtimeregister.Filter.TextField<ContactFilter> verificationExternalId =
      new com.realtimeregister.Filter.TextField<ContactFilter>("verificationExternalId");
}

