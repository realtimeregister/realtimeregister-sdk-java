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
 * How {@code listBrands} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class BrandOrder {

  private BrandOrder() {
  }

  /**
   * By handle, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> handle =
      new com.realtimeregister.Filter.Order<>("handle");

  /**
   * By handle, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> handleDesc =
      new com.realtimeregister.Filter.Order<>("-handle");

  /**
   * By locale, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> locale =
      new com.realtimeregister.Filter.Order<>("locale");

  /**
   * By locale, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> localeDesc =
      new com.realtimeregister.Filter.Order<>("-locale");

  /**
   * By hideOptionalTerms, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> hideOptionalTerms =
      new com.realtimeregister.Filter.Order<>("hideOptionalTerms");

  /**
   * By hideOptionalTerms, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> hideOptionalTermsDesc =
      new com.realtimeregister.Filter.Order<>("-hideOptionalTerms");

  /**
   * By organization, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> organization =
      new com.realtimeregister.Filter.Order<>("organization");

  /**
   * By organization, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> organizationDesc =
      new com.realtimeregister.Filter.Order<>("-organization");

  /**
   * By postalCode, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> postalCode =
      new com.realtimeregister.Filter.Order<>("postalCode");

  /**
   * By postalCode, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> postalCodeDesc =
      new com.realtimeregister.Filter.Order<>("-postalCode");

  /**
   * By city, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> city =
      new com.realtimeregister.Filter.Order<>("city");

  /**
   * By city, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> cityDesc =
      new com.realtimeregister.Filter.Order<>("-city");

  /**
   * By state, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> state =
      new com.realtimeregister.Filter.Order<>("state");

  /**
   * By state, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> stateDesc =
      new com.realtimeregister.Filter.Order<>("-state");

  /**
   * By country, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> country =
      new com.realtimeregister.Filter.Order<>("country");

  /**
   * By country, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> countryDesc =
      new com.realtimeregister.Filter.Order<>("-country");

  /**
   * By contactUrl, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> contactUrl =
      new com.realtimeregister.Filter.Order<>("contactUrl");

  /**
   * By contactUrl, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> contactUrlDesc =
      new com.realtimeregister.Filter.Order<>("-contactUrl");

  /**
   * By url, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> url =
      new com.realtimeregister.Filter.Order<>("url");

  /**
   * By url, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> urlDesc =
      new com.realtimeregister.Filter.Order<>("-url");

  /**
   * By email, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> email =
      new com.realtimeregister.Filter.Order<>("email");

  /**
   * By email, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> emailDesc =
      new com.realtimeregister.Filter.Order<>("-email");

  /**
   * By contactEmail, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> contactEmail =
      new com.realtimeregister.Filter.Order<>("contactEmail");

  /**
   * By contactEmail, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> contactEmailDesc =
      new com.realtimeregister.Filter.Order<>("-contactEmail");

  /**
   * By replyToEmail, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> replyToEmail =
      new com.realtimeregister.Filter.Order<>("replyToEmail");

  /**
   * By replyToEmail, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> replyToEmailDesc =
      new com.realtimeregister.Filter.Order<>("-replyToEmail");

  /**
   * By voice, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> voice =
      new com.realtimeregister.Filter.Order<>("voice");

  /**
   * By voice, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> voiceDesc =
      new com.realtimeregister.Filter.Order<>("-voice");

  /**
   * By fax, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> fax =
      new com.realtimeregister.Filter.Order<>("fax");

  /**
   * By fax, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> faxDesc =
      new com.realtimeregister.Filter.Order<>("-fax");

  /**
   * By privacyContact, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> privacyContact =
      new com.realtimeregister.Filter.Order<>("privacyContact");

  /**
   * By privacyContact, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> privacyContactDesc =
      new com.realtimeregister.Filter.Order<>("-privacyContact");

  /**
   * By abuseContact, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> abuseContact =
      new com.realtimeregister.Filter.Order<>("abuseContact");

  /**
   * By abuseContact, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> abuseContactDesc =
      new com.realtimeregister.Filter.Order<>("-abuseContact");

  /**
   * By createdDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> createdDate =
      new com.realtimeregister.Filter.Order<>("createdDate");

  /**
   * By createdDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> createdDateDesc =
      new com.realtimeregister.Filter.Order<>("-createdDate");

  /**
   * By updatedDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> updatedDate =
      new com.realtimeregister.Filter.Order<>("updatedDate");

  /**
   * By updatedDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> updatedDateDesc =
      new com.realtimeregister.Filter.Order<>("-updatedDate");

  /**
   * By spfInvalidSince, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> spfInvalidSince =
      new com.realtimeregister.Filter.Order<>("spfInvalidSince");

  /**
   * By spfInvalidSince, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> spfInvalidSinceDesc =
      new com.realtimeregister.Filter.Order<>("-spfInvalidSince");

  /**
   * By dkimInvalidSince, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> dkimInvalidSince =
      new com.realtimeregister.Filter.Order<>("dkimInvalidSince");

  /**
   * By dkimInvalidSince, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> dkimInvalidSinceDesc =
      new com.realtimeregister.Filter.Order<>("-dkimInvalidSince");

  /**
   * By dkimSelector, ascending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> dkimSelector =
      new com.realtimeregister.Filter.Order<>("dkimSelector");

  /**
   * By dkimSelector, descending.
   */
  public static final com.realtimeregister.Filter.Order<BrandFilter> dkimSelectorDesc =
      new com.realtimeregister.Filter.Order<>("-dkimSelector");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<BrandFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

