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
 * The SSL certificate provider.
 */
@JsonAdapter(SslProvider.Adapter.class)
public enum SslProvider {
  
  XOLPHIN("XOLPHIN"),
  
  SECTIGO("SECTIGO"),
  
  DIGICERT("DIGICERT"),
  
  DIGICERT_2("DIGICERT_2"),
  
  DIGICERT_3("DIGICERT_3"),
  
  DIGICERT_4("DIGICERT_4"),
  
  DIGICERT_5("DIGICERT_5"),
  
  MOCKUP("MOCKUP"),
  
  EXTERNAL("EXTERNAL"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  SslProvider(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static SslProvider fromValue(String value) {
    for (SslProvider b : SslProvider.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<SslProvider> {
    @Override
    public void write(final JsonWriter jsonWriter, final SslProvider enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public SslProvider read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return SslProvider.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    SslProvider.fromValue(value);
  }
}

