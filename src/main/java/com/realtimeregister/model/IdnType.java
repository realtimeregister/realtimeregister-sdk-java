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
 * The IDN standard the TLD applies: <ul><li><code>IDNA2003</code> - IDNA2003</li><li><code>IDNA2008</code> - IDNA2008</li><li><code>UTS46</code> - UTS46</li><li><code>UTS46_2003</code> - UTS46 in 2003 mode</li><li><code>UTS46_2003_TRANSITIONAL</code> - UTS46 in 2003 transitional mode</li><li><code>IDNT</code> - IDNT</li></ul>
 */
@JsonAdapter(IdnType.Adapter.class)
public enum IdnType {
  
  IDNA2003("IDNA2003"),
  
  IDNA2008("IDNA2008"),
  
  UTS46("UTS46"),
  
  UTS46_2003("UTS46_2003"),
  
  UTS46_2003_TRANSITIONAL("UTS46_2003_TRANSITIONAL"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  IdnType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static IdnType fromValue(String value) {
    for (IdnType b : IdnType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<IdnType> {
    @Override
    public void write(final JsonWriter jsonWriter, final IdnType enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public IdnType read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return IdnType.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    IdnType.fromValue(value);
  }
}

