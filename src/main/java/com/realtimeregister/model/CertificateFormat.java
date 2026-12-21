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
 * The format to download the certificate in: <ul><li><code>ZIP</code> - A zip archive holding the certificate and its chain, one directory per server type</li><li><code>CRT</code> - The certificate as PEM text</li><li><code>CSR</code> - The certificate signing request as PEM text</li><li><code>PKCS7</code> - The certificate and its chain as a PKCS#7 container in PEM text</li><li><code>CA</code> - A json array of {Filename, Certificate} entries holding the chain</li><li><code>CA_BUNDLE</code> - The chain as PEM text</li><li><code>FULLCHAIN</code> - The certificate followed by its chain as PEM text</li></ul>
 */
@JsonAdapter(CertificateFormat.Adapter.class)
public enum CertificateFormat {
  
  ZIP("ZIP"),
  
  CRT("CRT"),
  
  CSR("CSR"),
  
  PKCS7("PKCS7"),
  
  CA("CA"),
  
  CA_BUNDLE("CA_BUNDLE"),
  
  FULLCHAIN("FULLCHAIN"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  CertificateFormat(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static CertificateFormat fromValue(String value) {
    for (CertificateFormat b : CertificateFormat.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<CertificateFormat> {
    @Override
    public void write(final JsonWriter jsonWriter, final CertificateFormat enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public CertificateFormat read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return CertificateFormat.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    CertificateFormat.fromValue(value);
  }
}

