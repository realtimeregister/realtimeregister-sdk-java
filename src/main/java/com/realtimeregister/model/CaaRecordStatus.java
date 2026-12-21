/*
 * Realtime Register API client, for version 2.18.0 of the api.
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
 * CaaRecordStatus
 */
@JsonAdapter(CaaRecordStatus.Adapter.class)
public enum CaaRecordStatus {
  
  UNKNOWN("UNKNOWN"),
  
  VALID("VALID"),
  
  INVALID("INVALID"),
  
  WAITING("WAITING"),
  
  EMPTY("EMPTY"),
  
  TIMEOUT("TIMEOUT"),
  
  UNRECOGNIZED_CRITICAL_TAG("UNRECOGNIZED_CRITICAL_TAG"),
  
  MALFORMED_RESPONSE("MALFORMED_RESPONSE"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  CaaRecordStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static CaaRecordStatus fromValue(String value) {
    for (CaaRecordStatus b : CaaRecordStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<CaaRecordStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final CaaRecordStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public CaaRecordStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return CaaRecordStatus.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    CaaRecordStatus.fromValue(value);
  }
}

