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
 * The status of the process: <ul><li><code>NEW</code> - New</li><li><code>VALIDATED</code> - Validated</li><li><code>RUNNING</code> - Running</li><li><code>COMPLETED</code> - Completed</li><li><code>INVALID</code> - Invalid</li><li><code>CANCELLED</code> - Cancelled</li><li><code>FAILED</code> - Failed</li><li><code>IN_DOUBT</code> - In unresolved error state</li><li><code>SCHEDULED</code> - Scheduled</li><li><code>SUSPENDED</code> - Suspended</li></ul>
 */
@JsonAdapter(ProcessStatus.Adapter.class)
public enum ProcessStatus {
  
  NEW("NEW"),
  
  VALIDATED("VALIDATED"),
  
  RUNNING("RUNNING"),
  
  COMPLETED("COMPLETED"),
  
  INVALID("INVALID"),
  
  CANCELLED("CANCELLED"),
  
  FAILED("FAILED"),
  
  IN_DOUBT("IN_DOUBT"),
  
  SCHEDULED("SCHEDULED"),
  
  SUSPENDED("SUSPENDED"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  ProcessStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ProcessStatus fromValue(String value) {
    for (ProcessStatus b : ProcessStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<ProcessStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final ProcessStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ProcessStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ProcessStatus.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ProcessStatus.fromValue(value);
  }
}

