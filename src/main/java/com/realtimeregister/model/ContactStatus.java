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
 * Status of a contact.
 */
@JsonAdapter(ContactStatus.Adapter.class)
public enum ContactStatus {
  
  OK("OK"),
  
  PENDING_TRANSFER("PENDING_TRANSFER"),
  
  CLIENT_TRANSFER_PROHIBITED("CLIENT_TRANSFER_PROHIBITED"),
  
  SERVER_TRANSFER_PROHIBITED("SERVER_TRANSFER_PROHIBITED"),
  
  PENDING_UPDATE("PENDING_UPDATE"),
  
  CLIENT_UPDATE_PROHIBITED("CLIENT_UPDATE_PROHIBITED"),
  
  SERVER_UPDATE_PROHIBITED("SERVER_UPDATE_PROHIBITED"),
  
  PENDING_DELETE("PENDING_DELETE"),
  
  CLIENT_DELETE_PROHIBITED("CLIENT_DELETE_PROHIBITED"),
  
  SERVER_DELETE_PROHIBITED("SERVER_DELETE_PROHIBITED"),
  
  PENDING_CREATE("PENDING_CREATE"),
  
  LINKED("LINKED"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  ContactStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ContactStatus fromValue(String value) {
    for (ContactStatus b : ContactStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<ContactStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final ContactStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ContactStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ContactStatus.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ContactStatus.fromValue(value);
  }
}

