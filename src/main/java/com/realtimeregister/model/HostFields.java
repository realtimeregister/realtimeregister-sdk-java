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
 * What a {@code fields} selection of {@code Host} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class HostFields {

  private HostFields() {
  }

  public static final com.realtimeregister.Filter.Selected<HostFields> hostName =
      new com.realtimeregister.Filter.Selected<>("hostName");

  public static final com.realtimeregister.Filter.Selected<HostFields> createdDate =
      new com.realtimeregister.Filter.Selected<>("createdDate");

  public static final com.realtimeregister.Filter.Selected<HostFields> updatedDate =
      new com.realtimeregister.Filter.Selected<>("updatedDate");

  public static final com.realtimeregister.Filter.Selected<HostFields> addresses =
      new com.realtimeregister.Filter.Selected<>("addresses");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<HostFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

