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
 * An optional feature of an SSL product.
 */
@JsonAdapter(SslProductFeature.Adapter.class)
public enum SslProductFeature {
  
  REISSUE("REISSUE"),
  
  WILDCARD("WILDCARD"),
  
  WWW_INCLUDED("WWW_INCLUDED"),
  
  NON_WWW_INCLUDED("NON_WWW_INCLUDED"),
  
  OCSP_MUST_STAPLE("OCSP_MUST_STAPLE"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  SslProductFeature(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static SslProductFeature fromValue(String value) {
    for (SslProductFeature b : SslProductFeature.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<SslProductFeature> {
    @Override
    public void write(final JsonWriter jsonWriter, final SslProductFeature enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public SslProductFeature read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return SslProductFeature.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    SslProductFeature.fromValue(value);
  }
}

