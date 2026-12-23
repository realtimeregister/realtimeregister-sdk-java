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
 * Method used to validate a contact.
 */
@JsonAdapter(ContactVerificationMethod.Adapter.class)
public enum ContactVerificationMethod {
  
  REACHABILITY("REACHABILITY"),
  
  ELECTRONIC_DOCUMENT("ELECTRONIC_DOCUMENT"),
  
  PHYSICAL_DOCUMENT("PHYSICAL_DOCUMENT"),
  
  EID_AUTH("EID_AUTH"),
  
  TRANSACTION("TRANSACTION"),
  
  DATA("DATA"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  ContactVerificationMethod(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ContactVerificationMethod fromValue(String value) {
    for (ContactVerificationMethod b : ContactVerificationMethod.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<ContactVerificationMethod> {
    @Override
    public void write(final JsonWriter jsonWriter, final ContactVerificationMethod enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ContactVerificationMethod read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ContactVerificationMethod.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ContactVerificationMethod.fromValue(value);
  }
}

