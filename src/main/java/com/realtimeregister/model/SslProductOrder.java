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
 * How {@code listSslProducts} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class SslProductOrder {

  private SslProductOrder() {
  }

  /**
   * By product, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> product =
      new com.realtimeregister.Filter.Order<>("product");

  /**
   * By product, descending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> productDesc =
      new com.realtimeregister.Filter.Order<>("-product");

  /**
   * By brand, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> brand =
      new com.realtimeregister.Filter.Order<>("brand");

  /**
   * By brand, descending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> brandDesc =
      new com.realtimeregister.Filter.Order<>("-brand");

  /**
   * By name, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> name =
      new com.realtimeregister.Filter.Order<>("name");

  /**
   * By name, descending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> nameDesc =
      new com.realtimeregister.Filter.Order<>("-name");

  /**
   * By validationType, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> validationType =
      new com.realtimeregister.Filter.Order<>("validationType");

  /**
   * By validationType, descending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> validationTypeDesc =
      new com.realtimeregister.Filter.Order<>("-validationType");

  /**
   * By certificateType, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> certificateType =
      new com.realtimeregister.Filter.Order<>("certificateType");

  /**
   * By certificateType, descending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> certificateTypeDesc =
      new com.realtimeregister.Filter.Order<>("-certificateType");

  /**
   * By warranty, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> warranty =
      new com.realtimeregister.Filter.Order<>("warranty");

  /**
   * By warranty, descending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> warrantyDesc =
      new com.realtimeregister.Filter.Order<>("-warranty");

  /**
   * By issueTime, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> issueTime =
      new com.realtimeregister.Filter.Order<>("issueTime");

  /**
   * By issueTime, descending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> issueTimeDesc =
      new com.realtimeregister.Filter.Order<>("-issueTime");

  /**
   * By includedDomains, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> includedDomains =
      new com.realtimeregister.Filter.Order<>("includedDomains");

  /**
   * By includedDomains, descending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> includedDomainsDesc =
      new com.realtimeregister.Filter.Order<>("-includedDomains");

  /**
   * By maxDomains, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> maxDomains =
      new com.realtimeregister.Filter.Order<>("maxDomains");

  /**
   * By maxDomains, descending.
   */
  public static final com.realtimeregister.Filter.Order<SslProductFilter> maxDomainsDesc =
      new com.realtimeregister.Filter.Order<>("-maxDomains");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<SslProductFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

