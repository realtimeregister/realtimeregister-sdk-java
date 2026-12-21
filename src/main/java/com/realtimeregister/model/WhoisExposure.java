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
 * Indication of the data publicly exposed over whois, port 43 and web: <ul><li><code>NONE</code> - No registrant data is exposed</li><li><code>LIMITED</code> - Part of the registrant data is exposed</li><li><code>FULL</code> - All registrant data is exposed</li><li><code>UNKNOWN</code> - The exposure is not known</li></ul>
 */
@JsonAdapter(WhoisExposure.Adapter.class)
public enum WhoisExposure {
  
  NONE("NONE"),
  
  LIMITED("LIMITED"),
  
  FULL("FULL"),
  
  UNKNOWN("UNKNOWN"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  WhoisExposure(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static WhoisExposure fromValue(String value) {
    for (WhoisExposure b : WhoisExposure.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<WhoisExposure> {
    @Override
    public void write(final JsonWriter jsonWriter, final WhoisExposure enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public WhoisExposure read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return WhoisExposure.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    WhoisExposure.fromValue(value);
  }
}

