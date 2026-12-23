/*
 * Realtime Register API client, for version 2.18.1 of the api.
 * Generated from the api's description: a change belongs there, not here.
 */


package com.realtimeregister.model;

import java.util.Objects;
import org.jspecify.annotations.Nullable;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Arrays;

/**
 * What a {@code fields} selection of {@code Certificate} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class CertificateFields {

  private CertificateFields() {
  }

  public static final com.realtimeregister.Filter.Selected<CertificateFields> id =
      new com.realtimeregister.Filter.Selected<>("id");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> provider =
      new com.realtimeregister.Filter.Selected<>("provider");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> contact =
      new com.realtimeregister.Filter.Selected<>("contact");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> validationType =
      new com.realtimeregister.Filter.Selected<>("validationType");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> certificateType =
      new com.realtimeregister.Filter.Selected<>("certificateType");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> product =
      new com.realtimeregister.Filter.Selected<>("product");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> csr =
      new com.realtimeregister.Filter.Selected<>("csr");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> domainName =
      new com.realtimeregister.Filter.Selected<>("domainName");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> organization =
      new com.realtimeregister.Filter.Selected<>("organization");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> department =
      new com.realtimeregister.Filter.Selected<>("department");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> addressLine =
      new com.realtimeregister.Filter.Selected<>("addressLine");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> city =
      new com.realtimeregister.Filter.Selected<>("city");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> state =
      new com.realtimeregister.Filter.Selected<>("state");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> postalCode =
      new com.realtimeregister.Filter.Selected<>("postalCode");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> country =
      new com.realtimeregister.Filter.Selected<>("country");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> coc =
      new com.realtimeregister.Filter.Selected<>("coc");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> properties =
      new com.realtimeregister.Filter.Selected<>("properties");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> providerId =
      new com.realtimeregister.Filter.Selected<>("providerId");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> process =
      new com.realtimeregister.Filter.Selected<>("process");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> expiryDate =
      new com.realtimeregister.Filter.Selected<>("expiryDate");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> startDate =
      new com.realtimeregister.Filter.Selected<>("startDate");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> subscriptionEndDate =
      new com.realtimeregister.Filter.Selected<>("subscriptionEndDate");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> san =
      new com.realtimeregister.Filter.Selected<>("san");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> status =
      new com.realtimeregister.Filter.Selected<>("status");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> publicKeyAlgorithm =
      new com.realtimeregister.Filter.Selected<>("publicKeyAlgorithm");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> publicKeySize =
      new com.realtimeregister.Filter.Selected<>("publicKeySize");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> certificate =
      new com.realtimeregister.Filter.Selected<>("certificate");

  public static final com.realtimeregister.Filter.Selected<CertificateFields> fingerprint =
      new com.realtimeregister.Filter.Selected<>("fingerprint");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<CertificateFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

