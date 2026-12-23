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
 * How {@code listCertificates} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class CertificateOrder {

  private CertificateOrder() {
  }

  /**
   * By id, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> id =
      new com.realtimeregister.Filter.Order<>("id");

  /**
   * By id, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> idDesc =
      new com.realtimeregister.Filter.Order<>("-id");

  /**
   * By domainName, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> domainName =
      new com.realtimeregister.Filter.Order<>("domainName");

  /**
   * By domainName, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> domainNameDesc =
      new com.realtimeregister.Filter.Order<>("-domainName");

  /**
   * By validationType, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> validationType =
      new com.realtimeregister.Filter.Order<>("validationType");

  /**
   * By validationType, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> validationTypeDesc =
      new com.realtimeregister.Filter.Order<>("-validationType");

  /**
   * By certificateType, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> certificateType =
      new com.realtimeregister.Filter.Order<>("certificateType");

  /**
   * By certificateType, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> certificateTypeDesc =
      new com.realtimeregister.Filter.Order<>("-certificateType");

  /**
   * By product, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> product =
      new com.realtimeregister.Filter.Order<>("product");

  /**
   * By product, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> productDesc =
      new com.realtimeregister.Filter.Order<>("-product");

  /**
   * By organization, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> organization =
      new com.realtimeregister.Filter.Order<>("organization");

  /**
   * By organization, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> organizationDesc =
      new com.realtimeregister.Filter.Order<>("-organization");

  /**
   * By department, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> department =
      new com.realtimeregister.Filter.Order<>("department");

  /**
   * By department, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> departmentDesc =
      new com.realtimeregister.Filter.Order<>("-department");

  /**
   * By providerId, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> providerId =
      new com.realtimeregister.Filter.Order<>("providerId");

  /**
   * By providerId, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> providerIdDesc =
      new com.realtimeregister.Filter.Order<>("-providerId");

  /**
   * By postalCode, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> postalCode =
      new com.realtimeregister.Filter.Order<>("postalCode");

  /**
   * By postalCode, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> postalCodeDesc =
      new com.realtimeregister.Filter.Order<>("-postalCode");

  /**
   * By city, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> city =
      new com.realtimeregister.Filter.Order<>("city");

  /**
   * By city, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> cityDesc =
      new com.realtimeregister.Filter.Order<>("-city");

  /**
   * By state, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> state =
      new com.realtimeregister.Filter.Order<>("state");

  /**
   * By state, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> stateDesc =
      new com.realtimeregister.Filter.Order<>("-state");

  /**
   * By country, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> country =
      new com.realtimeregister.Filter.Order<>("country");

  /**
   * By country, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> countryDesc =
      new com.realtimeregister.Filter.Order<>("-country");

  /**
   * By startDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> startDate =
      new com.realtimeregister.Filter.Order<>("startDate");

  /**
   * By startDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> startDateDesc =
      new com.realtimeregister.Filter.Order<>("-startDate");

  /**
   * By expiryDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> expiryDate =
      new com.realtimeregister.Filter.Order<>("expiryDate");

  /**
   * By expiryDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> expiryDateDesc =
      new com.realtimeregister.Filter.Order<>("-expiryDate");

  /**
   * By subscriptionEndDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> subscriptionEndDate =
      new com.realtimeregister.Filter.Order<>("subscriptionEndDate");

  /**
   * By subscriptionEndDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> subscriptionEndDateDesc =
      new com.realtimeregister.Filter.Order<>("-subscriptionEndDate");

  /**
   * By contact, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> contact =
      new com.realtimeregister.Filter.Order<>("contact");

  /**
   * By contact, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> contactDesc =
      new com.realtimeregister.Filter.Order<>("-contact");

  /**
   * By coc, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> coc =
      new com.realtimeregister.Filter.Order<>("coc");

  /**
   * By coc, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> cocDesc =
      new com.realtimeregister.Filter.Order<>("-coc");

  /**
   * By status, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> status =
      new com.realtimeregister.Filter.Order<>("status");

  /**
   * By status, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> statusDesc =
      new com.realtimeregister.Filter.Order<>("-status");

  /**
   * By publicKeyAlgorithm, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> publicKeyAlgorithm =
      new com.realtimeregister.Filter.Order<>("publicKeyAlgorithm");

  /**
   * By publicKeyAlgorithm, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> publicKeyAlgorithmDesc =
      new com.realtimeregister.Filter.Order<>("-publicKeyAlgorithm");

  /**
   * By publicKeySize, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> publicKeySize =
      new com.realtimeregister.Filter.Order<>("publicKeySize");

  /**
   * By publicKeySize, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> publicKeySizeDesc =
      new com.realtimeregister.Filter.Order<>("-publicKeySize");

  /**
   * By fingerprint, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> fingerprint =
      new com.realtimeregister.Filter.Order<>("fingerprint");

  /**
   * By fingerprint, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> fingerprintDesc =
      new com.realtimeregister.Filter.Order<>("-fingerprint");

  /**
   * By process, ascending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> process =
      new com.realtimeregister.Filter.Order<>("process");

  /**
   * By process, descending.
   */
  public static final com.realtimeregister.Filter.Order<CertificateFilter> processDesc =
      new com.realtimeregister.Filter.Order<>("-process");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<CertificateFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

