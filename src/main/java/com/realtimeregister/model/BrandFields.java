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
 * What a {@code fields} selection of {@code Brand} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class BrandFields {

  private BrandFields() {
  }

  public static final com.realtimeregister.Filter.Selected<BrandFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  public static final com.realtimeregister.Filter.Selected<BrandFields> handle =
      new com.realtimeregister.Filter.Selected<>("handle");

  public static final com.realtimeregister.Filter.Selected<BrandFields> organization =
      new com.realtimeregister.Filter.Selected<>("organization");

  public static final com.realtimeregister.Filter.Selected<BrandFields> addressLine =
      new com.realtimeregister.Filter.Selected<>("addressLine");

  public static final com.realtimeregister.Filter.Selected<BrandFields> postalCode =
      new com.realtimeregister.Filter.Selected<>("postalCode");

  public static final com.realtimeregister.Filter.Selected<BrandFields> city =
      new com.realtimeregister.Filter.Selected<>("city");

  public static final com.realtimeregister.Filter.Selected<BrandFields> state =
      new com.realtimeregister.Filter.Selected<>("state");

  public static final com.realtimeregister.Filter.Selected<BrandFields> country =
      new com.realtimeregister.Filter.Selected<>("country");

  public static final com.realtimeregister.Filter.Selected<BrandFields> email =
      new com.realtimeregister.Filter.Selected<>("email");

  public static final com.realtimeregister.Filter.Selected<BrandFields> contactEmail =
      new com.realtimeregister.Filter.Selected<>("contactEmail");

  public static final com.realtimeregister.Filter.Selected<BrandFields> replyToEmail =
      new com.realtimeregister.Filter.Selected<>("replyToEmail");

  public static final com.realtimeregister.Filter.Selected<BrandFields> contactUrl =
      new com.realtimeregister.Filter.Selected<>("contactUrl");

  public static final com.realtimeregister.Filter.Selected<BrandFields> url =
      new com.realtimeregister.Filter.Selected<>("url");

  public static final com.realtimeregister.Filter.Selected<BrandFields> voice =
      new com.realtimeregister.Filter.Selected<>("voice");

  public static final com.realtimeregister.Filter.Selected<BrandFields> fax =
      new com.realtimeregister.Filter.Selected<>("fax");

  public static final com.realtimeregister.Filter.Selected<BrandFields> privacyContact =
      new com.realtimeregister.Filter.Selected<>("privacyContact");

  public static final com.realtimeregister.Filter.Selected<BrandFields> createdDate =
      new com.realtimeregister.Filter.Selected<>("createdDate");

  public static final com.realtimeregister.Filter.Selected<BrandFields> updatedDate =
      new com.realtimeregister.Filter.Selected<>("updatedDate");

  public static final com.realtimeregister.Filter.Selected<BrandFields> locale =
      new com.realtimeregister.Filter.Selected<>("locale");

  public static final com.realtimeregister.Filter.Selected<BrandFields> abuseContact =
      new com.realtimeregister.Filter.Selected<>("abuseContact");

  public static final com.realtimeregister.Filter.Selected<BrandFields> hideOptionalTerms =
      new com.realtimeregister.Filter.Selected<>("hideOptionalTerms");

  public static final com.realtimeregister.Filter.Selected<BrandFields> spfInvalidSince =
      new com.realtimeregister.Filter.Selected<>("spfInvalidSince");

  public static final com.realtimeregister.Filter.Selected<BrandFields> dkimInvalidSince =
      new com.realtimeregister.Filter.Selected<>("dkimInvalidSince");

  public static final com.realtimeregister.Filter.Selected<BrandFields> missingMailRecordSince =
      new com.realtimeregister.Filter.Selected<>("missingMailRecordSince");

  public static final com.realtimeregister.Filter.Selected<BrandFields> dkimSelector =
      new com.realtimeregister.Filter.Selected<>("dkimSelector");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<BrandFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

