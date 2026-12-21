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
 * What a {@code fields} selection of {@code SiteLockSite} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class SiteLockSiteFields {

  private SiteLockSiteFields() {
  }

  public static final com.realtimeregister.Filter.Selected<SiteLockSiteFields> createdDate =
      new com.realtimeregister.Filter.Selected<>("createdDate");

  public static final com.realtimeregister.Filter.Selected<SiteLockSiteFields> updatedDate =
      new com.realtimeregister.Filter.Selected<>("updatedDate");

  public static final com.realtimeregister.Filter.Selected<SiteLockSiteFields> account =
      new com.realtimeregister.Filter.Selected<>("account");

  public static final com.realtimeregister.Filter.Selected<SiteLockSiteFields> domainName =
      new com.realtimeregister.Filter.Selected<>("domainName");

  public static final com.realtimeregister.Filter.Selected<SiteLockSiteFields> plan =
      new com.realtimeregister.Filter.Selected<>("plan");

  public static final com.realtimeregister.Filter.Selected<SiteLockSiteFields> renewalDate =
      new com.realtimeregister.Filter.Selected<>("renewalDate");

  public static final com.realtimeregister.Filter.Selected<SiteLockSiteFields> addOns =
      new com.realtimeregister.Filter.Selected<>("addOns");

  public static final com.realtimeregister.Filter.Selected<SiteLockSiteFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<SiteLockSiteFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

