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
 * RegistryStatus
 */
@JsonAdapter(RegistryStatus.Adapter.class)
public enum RegistryStatus {
  
  CLIENT_APPROVED("CLIENT_APPROVED"),
  
  CLIENT_CANCELLED("CLIENT_CANCELLED"),
  
  CLIENT_REJECTED("CLIENT_REJECTED"),
  
  SERVER_REJECTED("SERVER_REJECTED"),
  
  PENDING("PENDING"),
  
  SERVER_APPROVED("SERVER_APPROVED"),
  
  SERVER_CANCELLED("SERVER_CANCELLED"),
  
  APPROVAL_REQUIRED("APPROVAL_REQUIRED"),
  
  APPROVAL_REQUESTED("APPROVAL_REQUESTED"),
  
  COMPLETED("COMPLETED"),
  
  FAILED("FAILED"),
  
  CANCELLED("CANCELLED"),
  
  RESTORE_REPORT_REQUIRED("RESTORE_REPORT_REQUIRED"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  RegistryStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static RegistryStatus fromValue(String value) {
    for (RegistryStatus b : RegistryStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<RegistryStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final RegistryStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public RegistryStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return RegistryStatus.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    RegistryStatus.fromValue(value);
  }
}

