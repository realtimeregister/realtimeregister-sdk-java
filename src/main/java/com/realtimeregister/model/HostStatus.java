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
 * Status of a host.
 */
@JsonAdapter(HostStatus.Adapter.class)
public enum HostStatus {
  
  OK("OK"),
  
  INACTIVE("INACTIVE"),
  
  LINKED("LINKED"),
  
  PENDING_CREATE("PENDING_CREATE"),
  
  PENDING_TRANSFER("PENDING_TRANSFER"),
  
  PENDING_UPDATE("PENDING_UPDATE"),
  
  CLIENT_UPDATE_PROHIBITED("CLIENT_UPDATE_PROHIBITED"),
  
  SERVER_UPDATE_PROHIBITED("SERVER_UPDATE_PROHIBITED"),
  
  PENDING_DELETE("PENDING_DELETE"),
  
  CLIENT_DELETE_PROHIBITED("CLIENT_DELETE_PROHIBITED"),
  
  SERVER_DELETE_PROHIBITED("SERVER_DELETE_PROHIBITED"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  HostStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static HostStatus fromValue(String value) {
    for (HostStatus b : HostStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<HostStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final HostStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public HostStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return HostStatus.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    HostStatus.fromValue(value);
  }
}

