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
 * What a {@code fields} selection of {@code Country} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class CountryFields {

  private CountryFields() {
  }

  public static final com.realtimeregister.Filter.Selected<CountryFields> postalCodePattern =
      new com.realtimeregister.Filter.Selected<>("postalCodePattern");

  public static final com.realtimeregister.Filter.Selected<CountryFields> postalCodeExample =
      new com.realtimeregister.Filter.Selected<>("postalCodeExample");

  public static final com.realtimeregister.Filter.Selected<CountryFields> code =
      new com.realtimeregister.Filter.Selected<>("code");

  public static final com.realtimeregister.Filter.Selected<CountryFields> name =
      new com.realtimeregister.Filter.Selected<>("name");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<CountryFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

