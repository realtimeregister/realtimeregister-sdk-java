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
 * The recursion type for recursive registry calls: <ul><li><code>NONE</code> - No recursion</li><li><code>AUTHCODE</code> - No recursion, also no partial info when auth code is invalid</li><li><code>ALL</code> - All (Hosts &amp; Contacts)</li><li><code>CONTACTS</code> - Contacts used on the domain are queried</li><li><code>HOSTS</code> - Child hosts of the domain are queried</li></ul>
 */
@JsonAdapter(RecursiveType.Adapter.class)
public enum RecursiveType {
  
  AUTHCODE("AUTHCODE"),
  
  NONE("NONE"),
  
  ALL("ALL"),
  
  CONTACTS("CONTACTS"),
  
  HOSTS("HOSTS"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  RecursiveType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static RecursiveType fromValue(String value) {
    for (RecursiveType b : RecursiveType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<RecursiveType> {
    @Override
    public void write(final JsonWriter jsonWriter, final RecursiveType enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public RecursiveType read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return RecursiveType.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    RecursiveType.fromValue(value);
  }
}

