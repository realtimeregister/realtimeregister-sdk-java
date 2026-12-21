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
 * The scope for the usage of a contact: <ul><li><code>REGISTRY</code> - The contact is stored at the registry</li><li><code>REGISTRY_PARTIAL</code> - Part of the contact is stored at the registry</li><li><code>REGISTRAR</code> - The contact is only stored at the registrar</li><li><code>IGNORED</code> - The contact is not used</li></ul>
 */
@JsonAdapter(ContactScope.Adapter.class)
public enum ContactScope {
  
  REGISTRY("REGISTRY"),
  
  REGISTRY_PARTIAL("REGISTRY_PARTIAL"),
  
  REGISTRAR("REGISTRAR"),
  
  IGNORED("IGNORED"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  ContactScope(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ContactScope fromValue(String value) {
    for (ContactScope b : ContactScope.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<ContactScope> {
    @Override
    public void write(final JsonWriter jsonWriter, final ContactScope enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ContactScope read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ContactScope.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ContactScope.fromValue(value);
  }
}

