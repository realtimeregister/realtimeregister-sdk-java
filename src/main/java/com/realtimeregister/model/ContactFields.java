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
 * What a {@code fields} selection of {@code Contact} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class ContactFields {

  private ContactFields() {
  }

  public static final com.realtimeregister.Filter.Selected<ContactFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  public static final com.realtimeregister.Filter.Selected<ContactFields> brand =
      new com.realtimeregister.Filter.Selected<>("brand");

  public static final com.realtimeregister.Filter.Selected<ContactFields> handle =
      new com.realtimeregister.Filter.Selected<>("handle");

  public static final com.realtimeregister.Filter.Selected<ContactFields> organization =
      new com.realtimeregister.Filter.Selected<>("organization");

  public static final com.realtimeregister.Filter.Selected<ContactFields> name =
      new com.realtimeregister.Filter.Selected<>("name");

  public static final com.realtimeregister.Filter.Selected<ContactFields> addressLine =
      new com.realtimeregister.Filter.Selected<>("addressLine");

  public static final com.realtimeregister.Filter.Selected<ContactFields> postalCode =
      new com.realtimeregister.Filter.Selected<>("postalCode");

  public static final com.realtimeregister.Filter.Selected<ContactFields> city =
      new com.realtimeregister.Filter.Selected<>("city");

  public static final com.realtimeregister.Filter.Selected<ContactFields> state =
      new com.realtimeregister.Filter.Selected<>("state");

  public static final com.realtimeregister.Filter.Selected<ContactFields> country =
      new com.realtimeregister.Filter.Selected<>("country");

  public static final com.realtimeregister.Filter.Selected<ContactFields> email =
      new com.realtimeregister.Filter.Selected<>("email");

  public static final com.realtimeregister.Filter.Selected<ContactFields> voice =
      new com.realtimeregister.Filter.Selected<>("voice");

  public static final com.realtimeregister.Filter.Selected<ContactFields> fax =
      new com.realtimeregister.Filter.Selected<>("fax");

  public static final com.realtimeregister.Filter.Selected<ContactFields> createdDate =
      new com.realtimeregister.Filter.Selected<>("createdDate");

  public static final com.realtimeregister.Filter.Selected<ContactFields> updatedDate =
      new com.realtimeregister.Filter.Selected<>("updatedDate");

  public static final com.realtimeregister.Filter.Selected<ContactFields> validations =
      new com.realtimeregister.Filter.Selected<>("validations");

  public static final com.realtimeregister.Filter.Selected<ContactFields> verifications =
      new com.realtimeregister.Filter.Selected<>("verifications");

  public static final com.realtimeregister.Filter.Selected<ContactFields> disclosedFields =
      new com.realtimeregister.Filter.Selected<>("disclosedFields");

  public static final com.realtimeregister.Filter.Selected<ContactFields> registries =
      new com.realtimeregister.Filter.Selected<>("registries");

  public static final com.realtimeregister.Filter.Selected<ContactFields> registryAccounts =
      new com.realtimeregister.Filter.Selected<>("registryAccounts");

  public static final com.realtimeregister.Filter.Selected<ContactFields> properties =
      new com.realtimeregister.Filter.Selected<>("properties");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<ContactFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

