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
 * Language of a certificate request.
 */
@JsonAdapter(CertificateRequestLanguage.Adapter.class)
public enum CertificateRequestLanguage {
  
  EN("EN"),
  
  NL("NL"),
  
  FR("FR"),
  
  CN("CN"),
  
  DE("DE"),
  
  IT("IT"),
  
  JP("JP"),
  
  KR("KR"),
  
  PT("PT"),
  
  RU("RU"),
  
  ES("ES"),
  
  DK("DK"),
  
  SV("SV"),
  
  TR("TR"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  CertificateRequestLanguage(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static CertificateRequestLanguage fromValue(String value) {
    for (CertificateRequestLanguage b : CertificateRequestLanguage.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<CertificateRequestLanguage> {
    @Override
    public void write(final JsonWriter jsonWriter, final CertificateRequestLanguage enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public CertificateRequestLanguage read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return CertificateRequestLanguage.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    CertificateRequestLanguage.fromValue(value);
  }
}

