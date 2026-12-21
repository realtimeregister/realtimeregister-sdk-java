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
 * How {@code listProviders} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class ProviderOrder {

  private ProviderOrder() {
  }

  /**
   * By name, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderFilter> name =
      new com.realtimeregister.Filter.Order<>("name");

  /**
   * By name, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderFilter> nameDesc =
      new com.realtimeregister.Filter.Order<>("-name");

  /**
   * By providerType, ascending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderFilter> providerType =
      new com.realtimeregister.Filter.Order<>("providerType");

  /**
   * By providerType, descending.
   */
  public static final com.realtimeregister.Filter.Order<ProviderFilter> providerTypeDesc =
      new com.realtimeregister.Filter.Order<>("-providerType");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<ProviderFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

