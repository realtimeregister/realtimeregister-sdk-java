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
 * Type of premium support the TLD offers: <ul><li><code>NO</code> - Premium domains are not supported</li><li><code>REGULAR</code> - Premium domains are supported</li><li><code>CREATE_ONLY</code> - Premium pricing only applies on create</li><li><code>TRANSFER_FROM_REGISTRY</code> - Premium pricing is retrieved from the registry on transfer</li></ul>
 */
@JsonAdapter(PremiumSupport.Adapter.class)
public enum PremiumSupport {
  
  NO("NO"),
  
  REGULAR("REGULAR"),
  
  CREATE_ONLY("CREATE_ONLY"),
  
  TRANSFER_FROM_REGISTRY("TRANSFER_FROM_REGISTRY"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  PremiumSupport(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static PremiumSupport fromValue(String value) {
    for (PremiumSupport b : PremiumSupport.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<PremiumSupport> {
    @Override
    public void write(final JsonWriter jsonWriter, final PremiumSupport enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public PremiumSupport read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return PremiumSupport.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    PremiumSupport.fromValue(value);
  }
}

