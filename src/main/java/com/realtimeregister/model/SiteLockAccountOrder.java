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
 * How {@code listSiteLockAccounts} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class SiteLockAccountOrder {

  private SiteLockAccountOrder() {
  }

  /**
   * By brand, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockAccountFilter> brand =
      new com.realtimeregister.Filter.Order<>("brand");

  /**
   * By brand, descending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockAccountFilter> brandDesc =
      new com.realtimeregister.Filter.Order<>("-brand");

  /**
   * By username, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockAccountFilter> username =
      new com.realtimeregister.Filter.Order<>("username");

  /**
   * By username, descending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockAccountFilter> usernameDesc =
      new com.realtimeregister.Filter.Order<>("-username");

  /**
   * By createdDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockAccountFilter> createdDate =
      new com.realtimeregister.Filter.Order<>("createdDate");

  /**
   * By createdDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockAccountFilter> createdDateDesc =
      new com.realtimeregister.Filter.Order<>("-createdDate");

  /**
   * By updatedDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockAccountFilter> updatedDate =
      new com.realtimeregister.Filter.Order<>("updatedDate");

  /**
   * By updatedDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<SiteLockAccountFilter> updatedDateDesc =
      new com.realtimeregister.Filter.Order<>("-updatedDate");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<SiteLockAccountFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

