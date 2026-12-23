/*
 * Realtime Register API client, for version 2.18.1 of the api.
 * Generated from the api's description: a change belongs there, not here.
 */


package com.realtimeregister.model;

import java.util.Objects;
import org.jspecify.annotations.Nullable;
import com.google.gson.annotations.SerializedName;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * The way a process can be resumed: <ul><li><code>PROVIDER</code> - Provider</li><li><code>TIMER</code> - Timer</li><li><code>MANUAL</code> - Manual</li><li><code>INTERNAL</code> - Internal</li><li><code>RESEND</code> - Resend is allowed</li><li><code>CANCEL</code> - Cancel is allowed</li></ul>
 */
@JsonAdapter(ResumeType.Adapter.class)
public enum ResumeType {
  
  PROVIDER("PROVIDER"),
  
  TIMER("TIMER"),
  
  MANUAL("MANUAL"),
  
  INTERNAL("INTERNAL"),
  
  RESEND("RESEND"),
  
  CANCEL("CANCEL"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  ResumeType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ResumeType fromValue(String value) {
    for (ResumeType b : ResumeType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<ResumeType> {
    @Override
    public void write(final JsonWriter jsonWriter, final ResumeType enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ResumeType read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ResumeType.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ResumeType.fromValue(value);
  }
}

