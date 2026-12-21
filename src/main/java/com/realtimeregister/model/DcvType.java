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
 * The validation type used for a DCV entry <ul><li><code>EMAIL</code> - Email</li><li><code>FILE</code> - File</li><li><code>DNS</code> - DNS</li></ul>
 */
@JsonAdapter(DcvType.Adapter.class)
public enum DcvType {
  
  EMAIL("EMAIL"),
  
  FILE("FILE"),
  
  DNS("DNS"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  DcvType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static DcvType fromValue(String value) {
    for (DcvType b : DcvType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<DcvType> {
    @Override
    public void write(final JsonWriter jsonWriter, final DcvType enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public DcvType read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return DcvType.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    DcvType.fromValue(value);
  }
}

