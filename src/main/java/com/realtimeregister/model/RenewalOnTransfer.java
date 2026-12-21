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
 * Indicates if a renewal is charged when a transfer is initiated: <ul><li><code>RENEW_UNLESS_GRACE</code> - A renewal is charged unless the domain is in a grace period</li><li><code>NEW_PERIOD</code> - A new period is added and charged</li><li><code>NO_CHANGE</code> - The expiry date does not change and nothing is charged</li><li><code>RENEWAL</code> - A renewal is always charged</li></ul>
 */
@JsonAdapter(RenewalOnTransfer.Adapter.class)
public enum RenewalOnTransfer {
  
  RENEW_UNLESS_GRACE("RENEW_UNLESS_GRACE"),
  
  NEW_PERIOD("NEW_PERIOD"),
  
  NO_CHANGE("NO_CHANGE"),
  
  RENEWAL("RENEWAL"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  RenewalOnTransfer(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static RenewalOnTransfer fromValue(String value) {
    for (RenewalOnTransfer b : RenewalOnTransfer.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<RenewalOnTransfer> {
    @Override
    public void write(final JsonWriter jsonWriter, final RenewalOnTransfer enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public RenewalOnTransfer read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return RenewalOnTransfer.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    RenewalOnTransfer.fromValue(value);
  }
}

