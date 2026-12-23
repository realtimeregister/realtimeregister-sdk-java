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
 * What a {@code fields} selection of {@code AcmeSubscription} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class AcmeSubscriptionFields {

  private AcmeSubscriptionFields() {
  }

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> id =
      new com.realtimeregister.Filter.Selected<>("id");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> provider =
      new com.realtimeregister.Filter.Selected<>("provider");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> product =
      new com.realtimeregister.Filter.Selected<>("product");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> organization =
      new com.realtimeregister.Filter.Selected<>("organization");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> address =
      new com.realtimeregister.Filter.Selected<>("address");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> city =
      new com.realtimeregister.Filter.Selected<>("city");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> state =
      new com.realtimeregister.Filter.Selected<>("state");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> postalCode =
      new com.realtimeregister.Filter.Selected<>("postalCode");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> country =
      new com.realtimeregister.Filter.Selected<>("country");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> approver =
      new com.realtimeregister.Filter.Selected<>("approver");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> expiryDate =
      new com.realtimeregister.Filter.Selected<>("expiryDate");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> createdDate =
      new com.realtimeregister.Filter.Selected<>("createdDate");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> updatedDate =
      new com.realtimeregister.Filter.Selected<>("updatedDate");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> period =
      new com.realtimeregister.Filter.Selected<>("period");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> directoryUrl =
      new com.realtimeregister.Filter.Selected<>("directoryUrl");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> autoRenew =
      new com.realtimeregister.Filter.Selected<>("autoRenew");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> orgValidUntil =
      new com.realtimeregister.Filter.Selected<>("orgValidUntil");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> status =
      new com.realtimeregister.Filter.Selected<>("status");

  public static final com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> domainNames =
      new com.realtimeregister.Filter.Selected<>("domainNames");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<AcmeSubscriptionFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

