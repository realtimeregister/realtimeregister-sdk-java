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
 * A feature that can be enabled for a customer
 */
@JsonAdapter(CustomerFeature.Adapter.class)
public enum CustomerFeature {
  
  DOMAIN_ADD_PERIOD("DOMAIN_ADD_PERIOD"),
  
  DOMAIN_RENEW_PERIOD("DOMAIN_RENEW_PERIOD"),
  
  DOMAIN_AUTO_RENEW_PERIOD("DOMAIN_AUTO_RENEW_PERIOD"),
  
  DOMAIN_TRANSFER_PERIOD("DOMAIN_TRANSFER_PERIOD"),
  
  DOMAIN_EXCLUDE_PARKING("DOMAIN_EXCLUDE_PARKING"),
  
  DOMAIN_EXCLUDE_AFTERMARKET("DOMAIN_EXCLUDE_AFTERMARKET"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  CustomerFeature(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static CustomerFeature fromValue(String value) {
    for (CustomerFeature b : CustomerFeature.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<CustomerFeature> {
    @Override
    public void write(final JsonWriter jsonWriter, final CustomerFeature enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public CustomerFeature read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return CustomerFeature.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    CustomerFeature.fromValue(value);
  }
}

