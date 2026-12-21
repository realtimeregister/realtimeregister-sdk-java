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
 * Type of document provided as proof during contact validation.
 */
@JsonAdapter(ContactVerificationProof.Adapter.class)
public enum ContactVerificationProof {
  
  LOG_RECORD("LOG_RECORD"),
  
  ID_CARD("ID_CARD"),
  
  PASSPORT("PASSPORT"),
  
  POPULATION_REGISTER("POPULATION_REGISTER"),
  
  RESIDENCE_PERMIT("RESIDENCE_PERMIT"),
  
  DRIVERS_LICENCE("DRIVERS_LICENCE"),
  
  COMPANY_REGISTER("COMPANY_REGISTER"),
  
  COMPANY_STATEMENT("COMPANY_STATEMENT"),
  
  BANK_ACCOUNT("BANK_ACCOUNT"),
  
  ONLINE_PAYMENT_ACCOUNT("ONLINE_PAYMENT_ACCOUNT"),
  
  UTILITY_ACCOUNT("UTILITY_ACCOUNT"),
  
  BANK_STATEMENT("BANK_STATEMENT"),
  
  TAX_STATEMENT("TAX_STATEMENT"),
  
  ADDRESS_DATABASE("ADDRESS_DATABASE"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  ContactVerificationProof(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ContactVerificationProof fromValue(String value) {
    for (ContactVerificationProof b : ContactVerificationProof.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<ContactVerificationProof> {
    @Override
    public void write(final JsonWriter jsonWriter, final ContactVerificationProof enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ContactVerificationProof read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ContactVerificationProof.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ContactVerificationProof.fromValue(value);
  }
}

