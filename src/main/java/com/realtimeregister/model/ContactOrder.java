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
import java.util.Arrays;

/**
 * How {@code listContacts} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class ContactOrder {

  private ContactOrder() {
  }

  /**
   * By handle, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> handle =
      new com.realtimeregister.Filter.Order<>("handle");

  /**
   * By handle, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> handleDesc =
      new com.realtimeregister.Filter.Order<>("-handle");

  /**
   * By organization, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> organization =
      new com.realtimeregister.Filter.Order<>("organization");

  /**
   * By organization, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> organizationDesc =
      new com.realtimeregister.Filter.Order<>("-organization");

  /**
   * By name, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> name =
      new com.realtimeregister.Filter.Order<>("name");

  /**
   * By name, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> nameDesc =
      new com.realtimeregister.Filter.Order<>("-name");

  /**
   * By postalCode, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> postalCode =
      new com.realtimeregister.Filter.Order<>("postalCode");

  /**
   * By postalCode, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> postalCodeDesc =
      new com.realtimeregister.Filter.Order<>("-postalCode");

  /**
   * By city, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> city =
      new com.realtimeregister.Filter.Order<>("city");

  /**
   * By city, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> cityDesc =
      new com.realtimeregister.Filter.Order<>("-city");

  /**
   * By state, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> state =
      new com.realtimeregister.Filter.Order<>("state");

  /**
   * By state, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> stateDesc =
      new com.realtimeregister.Filter.Order<>("-state");

  /**
   * By country, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> country =
      new com.realtimeregister.Filter.Order<>("country");

  /**
   * By country, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> countryDesc =
      new com.realtimeregister.Filter.Order<>("-country");

  /**
   * By email, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> email =
      new com.realtimeregister.Filter.Order<>("email");

  /**
   * By email, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> emailDesc =
      new com.realtimeregister.Filter.Order<>("-email");

  /**
   * By voice, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> voice =
      new com.realtimeregister.Filter.Order<>("voice");

  /**
   * By voice, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> voiceDesc =
      new com.realtimeregister.Filter.Order<>("-voice");

  /**
   * By fax, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> fax =
      new com.realtimeregister.Filter.Order<>("fax");

  /**
   * By fax, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> faxDesc =
      new com.realtimeregister.Filter.Order<>("-fax");

  /**
   * By brand, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> brand =
      new com.realtimeregister.Filter.Order<>("brand");

  /**
   * By brand, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> brandDesc =
      new com.realtimeregister.Filter.Order<>("-brand");

  /**
   * By createdDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> createdDate =
      new com.realtimeregister.Filter.Order<>("createdDate");

  /**
   * By createdDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> createdDateDesc =
      new com.realtimeregister.Filter.Order<>("-createdDate");

  /**
   * By updatedDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> updatedDate =
      new com.realtimeregister.Filter.Order<>("updatedDate");

  /**
   * By updatedDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<ContactFilter> updatedDateDesc =
      new com.realtimeregister.Filter.Order<>("-updatedDate");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<ContactFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

