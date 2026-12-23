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
 * What a {@code fields} selection of {@code ValidationCategory} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class ValidationCategoryFields {

  private ValidationCategoryFields() {
  }

  public static final com.realtimeregister.Filter.Selected<ValidationCategoryFields> name =
      new com.realtimeregister.Filter.Selected<>("name");

  public static final com.realtimeregister.Filter.Selected<ValidationCategoryFields> description =
      new com.realtimeregister.Filter.Selected<>("description");

  public static final com.realtimeregister.Filter.Selected<ValidationCategoryFields> fields =
      new com.realtimeregister.Filter.Selected<>("fields");

  public static final com.realtimeregister.Filter.Selected<ValidationCategoryFields> terms =
      new com.realtimeregister.Filter.Selected<>("terms");

  public static final com.realtimeregister.Filter.Selected<ValidationCategoryFields> maxAge =
      new com.realtimeregister.Filter.Selected<>("maxAge");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<ValidationCategoryFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

