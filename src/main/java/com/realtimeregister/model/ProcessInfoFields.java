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
 * What a {@code fields} selection of {@code ProcessInfo} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class ProcessInfoFields {

  private ProcessInfoFields() {
  }

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> reservation =
      new com.realtimeregister.Filter.Selected<>("reservation");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> transaction =
      new com.realtimeregister.Filter.Selected<>("transaction");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> refund =
      new com.realtimeregister.Filter.Selected<>("refund");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> command =
      new com.realtimeregister.Filter.Selected<>("command");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> id =
      new com.realtimeregister.Filter.Selected<>("id");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> user =
      new com.realtimeregister.Filter.Selected<>("user");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> status =
      new com.realtimeregister.Filter.Selected<>("status");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> createdDate =
      new com.realtimeregister.Filter.Selected<>("createdDate");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> updatedDate =
      new com.realtimeregister.Filter.Selected<>("updatedDate");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> startedDate =
      new com.realtimeregister.Filter.Selected<>("startedDate");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> type =
      new com.realtimeregister.Filter.Selected<>("type");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> identifier =
      new com.realtimeregister.Filter.Selected<>("identifier");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> action =
      new com.realtimeregister.Filter.Selected<>("action");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> resumeTypes =
      new com.realtimeregister.Filter.Selected<>("resumeTypes");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> billables =
      new com.realtimeregister.Filter.Selected<>("billables");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> error =
      new com.realtimeregister.Filter.Selected<>("error");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> statusDetail =
      new com.realtimeregister.Filter.Selected<>("statusDetail");

  public static final com.realtimeregister.Filter.Selected<ProcessInfoFields> commandType =
      new com.realtimeregister.Filter.Selected<>("commandType");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<ProcessInfoFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

