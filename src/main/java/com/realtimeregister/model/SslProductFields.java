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
 * What a {@code fields} selection of {@code SslProduct} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class SslProductFields {

  private SslProductFields() {
  }

  public static final com.realtimeregister.Filter.Selected<SslProductFields> product =
      new com.realtimeregister.Filter.Selected<>("product");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> brand =
      new com.realtimeregister.Filter.Selected<>("brand");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> name =
      new com.realtimeregister.Filter.Selected<>("name");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> validationType =
      new com.realtimeregister.Filter.Selected<>("validationType");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> certificateType =
      new com.realtimeregister.Filter.Selected<>("certificateType");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> warranty =
      new com.realtimeregister.Filter.Selected<>("warranty");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> issueTime =
      new com.realtimeregister.Filter.Selected<>("issueTime");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> includedDomains =
      new com.realtimeregister.Filter.Selected<>("includedDomains");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> maxDomains =
      new com.realtimeregister.Filter.Selected<>("maxDomains");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> renewalWindow =
      new com.realtimeregister.Filter.Selected<>("renewalWindow");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> features =
      new com.realtimeregister.Filter.Selected<>("features");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> requiredFields =
      new com.realtimeregister.Filter.Selected<>("requiredFields");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> optionalFields =
      new com.realtimeregister.Filter.Selected<>("optionalFields");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> periods =
      new com.realtimeregister.Filter.Selected<>("periods");

  public static final com.realtimeregister.Filter.Selected<SslProductFields> renewFrom =
      new com.realtimeregister.Filter.Selected<>("renewFrom");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<SslProductFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

