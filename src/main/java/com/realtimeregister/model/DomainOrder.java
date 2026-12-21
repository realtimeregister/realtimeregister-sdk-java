/*
 * Realtime Register API client, for version 2.18.0 of the api.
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
 * How {@code listDomains} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class DomainOrder {

  private DomainOrder() {
  }

  /**
   * By domainName, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> domainName =
      new com.realtimeregister.Filter.Order<>("domainName");

  /**
   * By domainName, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> domainNameDesc =
      new com.realtimeregister.Filter.Order<>("-domainName");

  /**
   * By createdDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> createdDate =
      new com.realtimeregister.Filter.Order<>("createdDate");

  /**
   * By createdDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> createdDateDesc =
      new com.realtimeregister.Filter.Order<>("-createdDate");

  /**
   * By updatedDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> updatedDate =
      new com.realtimeregister.Filter.Order<>("updatedDate");

  /**
   * By updatedDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> updatedDateDesc =
      new com.realtimeregister.Filter.Order<>("-updatedDate");

  /**
   * By expiryDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> expiryDate =
      new com.realtimeregister.Filter.Order<>("expiryDate");

  /**
   * By expiryDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> expiryDateDesc =
      new com.realtimeregister.Filter.Order<>("-expiryDate");

  /**
   * By registrant, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> registrant =
      new com.realtimeregister.Filter.Order<>("registrant");

  /**
   * By registrant, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> registrantDesc =
      new com.realtimeregister.Filter.Order<>("-registrant");

  /**
   * By brand, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> brand =
      new com.realtimeregister.Filter.Order<>("brand");

  /**
   * By brand, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> brandDesc =
      new com.realtimeregister.Filter.Order<>("-brand");

  /**
   * By autoRenew, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> autoRenew =
      new com.realtimeregister.Filter.Order<>("autoRenew");

  /**
   * By autoRenew, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> autoRenewDesc =
      new com.realtimeregister.Filter.Order<>("-autoRenew");

  /**
   * By languageCode, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> languageCode =
      new com.realtimeregister.Filter.Order<>("languageCode");

  /**
   * By languageCode, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> languageCodeDesc =
      new com.realtimeregister.Filter.Order<>("-languageCode");

  /**
   * By tld, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> tld =
      new com.realtimeregister.Filter.Order<>("tld");

  /**
   * By tld, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> tldDesc =
      new com.realtimeregister.Filter.Order<>("-tld");

  /**
   * By sld, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> sld =
      new com.realtimeregister.Filter.Order<>("sld");

  /**
   * By sld, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> sldDesc =
      new com.realtimeregister.Filter.Order<>("-sld");

  /**
   * By registryAccount, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> registryAccount =
      new com.realtimeregister.Filter.Order<>("registryAccount");

  /**
   * By registryAccount, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> registryAccountDesc =
      new com.realtimeregister.Filter.Order<>("-registryAccount");

  /**
   * By registry, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> registry =
      new com.realtimeregister.Filter.Order<>("registry");

  /**
   * By registry, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> registryDesc =
      new com.realtimeregister.Filter.Order<>("-registry");

  /**
   * By zone, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> zone =
      new com.realtimeregister.Filter.Order<>("zone");

  /**
   * By zone, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> zoneDesc =
      new com.realtimeregister.Filter.Order<>("-zone");

  /**
   * By template, ascending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> template =
      new com.realtimeregister.Filter.Order<>("template");

  /**
   * By template, descending.
   */
  public static final com.realtimeregister.Filter.Order<DomainFilter> templateDesc =
      new com.realtimeregister.Filter.Order<>("-template");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<DomainFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

