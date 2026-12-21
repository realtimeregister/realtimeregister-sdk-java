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
 * What a {@code fields} selection of {@code BrandTemplate} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class BrandTemplateFields {

  private BrandTemplateFields() {
  }

  public static final com.realtimeregister.Filter.Selected<BrandTemplateFields> contexts =
      new com.realtimeregister.Filter.Selected<>("contexts");

  public static final com.realtimeregister.Filter.Selected<BrandTemplateFields> brand =
      new com.realtimeregister.Filter.Selected<>("brand");

  public static final com.realtimeregister.Filter.Selected<BrandTemplateFields> name =
      new com.realtimeregister.Filter.Selected<>("name");

  public static final com.realtimeregister.Filter.Selected<BrandTemplateFields> subject =
      new com.realtimeregister.Filter.Selected<>("subject");

  public static final com.realtimeregister.Filter.Selected<BrandTemplateFields> text =
      new com.realtimeregister.Filter.Selected<>("text");

  public static final com.realtimeregister.Filter.Selected<BrandTemplateFields> html =
      new com.realtimeregister.Filter.Selected<>("html");

  public static final com.realtimeregister.Filter.Selected<BrandTemplateFields> media =
      new com.realtimeregister.Filter.Selected<>("media");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<BrandTemplateFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

