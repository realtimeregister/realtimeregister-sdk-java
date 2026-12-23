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
 * A field that may be required or optional when ordering an SSL product.
 */
@JsonAdapter(SslProductField.Adapter.class)
public enum SslProductField {
  
  DCV("dcv"),
  
  ADDRESS("address"),
  
  POSTAL_CODE("postalCode"),
  
  SAN("san"),
  
  APPROVER("approver"),
  
  ORGANIZATION("organization"),
  
  DEPARTMENT("department"),
  
  CITY("city"),
  
  COC("coc"),
  
  SA_EMAIL("saEmail"),
  
  COUNTRY("country"),
  
  STATE("state"),
  
  DOMAIN_NAME("domainName"),
  
  AUTH_KEY("authKey"),
  
  UNIQUE_VALUE("uniqueValue"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  SslProductField(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static SslProductField fromValue(String value) {
    for (SslProductField b : SslProductField.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<SslProductField> {
    @Override
    public void write(final JsonWriter jsonWriter, final SslProductField enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public SslProductField read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return SslProductField.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    SslProductField.fromValue(value);
  }
}

