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
 * Categorization specific to GDPR compliance: <ul><li><code>EU_BASED</code> - The registry is based in the EU</li><li><code>ADEQUACY</code> - The registry is in a country with an adequacy decision</li><li><code>DATA_EXPORT</code> - Data is exported outside the EU</li><li><code>UNKNOWN</code> - The category is not known</li></ul>
 */
@JsonAdapter(GdprCategory.Adapter.class)
public enum GdprCategory {
  
  EU_BASED("EU_BASED"),
  
  ADEQUACY("ADEQUACY"),
  
  DATA_EXPORT("DATA_EXPORT"),
  
  UNKNOWN("UNKNOWN"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  GdprCategory(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static GdprCategory fromValue(String value) {
    for (GdprCategory b : GdprCategory.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<GdprCategory> {
    @Override
    public void write(final JsonWriter jsonWriter, final GdprCategory enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public GdprCategory read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return GdprCategory.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    GdprCategory.fromValue(value);
  }
}

