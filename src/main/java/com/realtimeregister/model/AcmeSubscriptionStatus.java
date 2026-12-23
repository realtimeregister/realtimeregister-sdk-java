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
 * The status of the ACME subscription <ul><li><code>ACTIVE</code> - ACME subscription is active</li><li><code>SUSPENDED</code> - ACME subscription is suspended</li><li><code>PENDING_ORGANIZATION_VALIDATION</code> - ACME subscription is pending completion of organization validation</li><li><code>REVOKED</code> - ACME subscription is revoked</li></ul>
 */
@JsonAdapter(AcmeSubscriptionStatus.Adapter.class)
public enum AcmeSubscriptionStatus {
  
  ACTIVE("ACTIVE"),
  
  SUSPENDED("SUSPENDED"),
  
  PENDING_ORGANIZATION_VALIDATION("PENDING_ORGANIZATION_VALIDATION"),
  
  REVOKED("REVOKED"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  AcmeSubscriptionStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static AcmeSubscriptionStatus fromValue(String value) {
    for (AcmeSubscriptionStatus b : AcmeSubscriptionStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<AcmeSubscriptionStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final AcmeSubscriptionStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public AcmeSubscriptionStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return AcmeSubscriptionStatus.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    AcmeSubscriptionStatus.fromValue(value);
  }
}

