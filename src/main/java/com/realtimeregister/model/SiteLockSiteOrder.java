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
 * How {@code listSiteLockSites} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class SiteLockSiteOrder {

  private SiteLockSiteOrder() {
  }

  /**
   * By domainName, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> domainName =
      new com.realtimeregister.Filter.Order<>("domainName");

  /**
   * By domainName, descending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> domainNameDesc =
      new com.realtimeregister.Filter.Order<>("-domainName");

  /**
   * By createdDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> createdDate =
      new com.realtimeregister.Filter.Order<>("createdDate");

  /**
   * By createdDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> createdDateDesc =
      new com.realtimeregister.Filter.Order<>("-createdDate");

  /**
   * By updatedDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> updatedDate =
      new com.realtimeregister.Filter.Order<>("updatedDate");

  /**
   * By updatedDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> updatedDateDesc =
      new com.realtimeregister.Filter.Order<>("-updatedDate");

  /**
   * By renewalDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> renewalDate =
      new com.realtimeregister.Filter.Order<>("renewalDate");

  /**
   * By renewalDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> renewalDateDesc =
      new com.realtimeregister.Filter.Order<>("-renewalDate");

  /**
   * By account, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> account =
      new com.realtimeregister.Filter.Order<>("account");

  /**
   * By account, descending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> accountDesc =
      new com.realtimeregister.Filter.Order<>("-account");

  /**
   * By plan, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> plan =
      new com.realtimeregister.Filter.Order<>("plan");

  /**
   * By plan, descending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockSiteFilter> planDesc =
      new com.realtimeregister.Filter.Order<>("-plan");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<SiteLockSiteFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

