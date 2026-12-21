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
 * The contact role <ul><li><code>ADMIN</code> - Administrative contact</li><li><code>BILLING</code> - Billing contact</li><li><code>TECH</code> - Technical contact</li></ul>
 */
@JsonAdapter(ContactRole.Adapter.class)
public enum ContactRole {
  
  ADMIN("ADMIN"),
  
  TECH("TECH"),
  
  BILLING("BILLING"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  ContactRole(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ContactRole fromValue(String value) {
    for (ContactRole b : ContactRole.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<ContactRole> {
    @Override
    public void write(final JsonWriter jsonWriter, final ContactRole enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ContactRole read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ContactRole.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ContactRole.fromValue(value);
  }
}

