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
 * How {@code listBrandTemplates} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class BrandTemplateOrder {

  private BrandTemplateOrder() {
  }

  /**
   * By name, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandTemplateFilter> name =
      new com.realtimeregister.Filter.Order<>("name");

  /**
   * By name, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandTemplateFilter> nameDesc =
      new com.realtimeregister.Filter.Order<>("-name");

  /**
   * By subject, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandTemplateFilter> subject =
      new com.realtimeregister.Filter.Order<>("subject");

  /**
   * By subject, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandTemplateFilter> subjectDesc =
      new com.realtimeregister.Filter.Order<>("-subject");

  /**
   * By text, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandTemplateFilter> text =
      new com.realtimeregister.Filter.Order<>("text");

  /**
   * By text, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandTemplateFilter> textDesc =
      new com.realtimeregister.Filter.Order<>("-text");

  /**
   * By html, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandTemplateFilter> html =
      new com.realtimeregister.Filter.Order<>("html");

  /**
   * By html, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandTemplateFilter> htmlDesc =
      new com.realtimeregister.Filter.Order<>("-html");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<BrandTemplateFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

