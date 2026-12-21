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
 * How {@code listAcmeSubscriptions} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class AcmeSubscriptionOrder {

  private AcmeSubscriptionOrder() {
  }

  /**
   * By id, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> id =
      new com.realtimeregister.Filter.Order<>("id");

  /**
   * By id, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> idDesc =
      new com.realtimeregister.Filter.Order<>("-id");

  /**
   * By product, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> product =
      new com.realtimeregister.Filter.Order<>("product");

  /**
   * By product, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> productDesc =
      new com.realtimeregister.Filter.Order<>("-product");

  /**
   * By organization, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> organization =
      new com.realtimeregister.Filter.Order<>("organization");

  /**
   * By organization, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> organizationDesc =
      new com.realtimeregister.Filter.Order<>("-organization");

  /**
   * By postalCode, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> postalCode =
      new com.realtimeregister.Filter.Order<>("postalCode");

  /**
   * By postalCode, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> postalCodeDesc =
      new com.realtimeregister.Filter.Order<>("-postalCode");

  /**
   * By city, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> city =
      new com.realtimeregister.Filter.Order<>("city");

  /**
   * By city, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> cityDesc =
      new com.realtimeregister.Filter.Order<>("-city");

  /**
   * By state, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> state =
      new com.realtimeregister.Filter.Order<>("state");

  /**
   * By state, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> stateDesc =
      new com.realtimeregister.Filter.Order<>("-state");

  /**
   * By address, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> address =
      new com.realtimeregister.Filter.Order<>("address");

  /**
   * By address, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> addressDesc =
      new com.realtimeregister.Filter.Order<>("-address");

  /**
   * By status, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> status =
      new com.realtimeregister.Filter.Order<>("status");

  /**
   * By status, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> statusDesc =
      new com.realtimeregister.Filter.Order<>("-status");

  /**
   * By country, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> country =
      new com.realtimeregister.Filter.Order<>("country");

  /**
   * By country, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> countryDesc =
      new com.realtimeregister.Filter.Order<>("-country");

  /**
   * By expiryDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> expiryDate =
      new com.realtimeregister.Filter.Order<>("expiryDate");

  /**
   * By expiryDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> expiryDateDesc =
      new com.realtimeregister.Filter.Order<>("-expiryDate");

  /**
   * By createdDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> createdDate =
      new com.realtimeregister.Filter.Order<>("createdDate");

  /**
   * By createdDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> createdDateDesc =
      new com.realtimeregister.Filter.Order<>("-createdDate");

  /**
   * By updatedDate, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> updatedDate =
      new com.realtimeregister.Filter.Order<>("updatedDate");

  /**
   * By updatedDate, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> updatedDateDesc =
      new com.realtimeregister.Filter.Order<>("-updatedDate");

  /**
   * By period, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> period =
      new com.realtimeregister.Filter.Order<>("period");

  /**
   * By period, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> periodDesc =
      new com.realtimeregister.Filter.Order<>("-period");

  /**
   * By directoryUrl, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> directoryUrl =
      new com.realtimeregister.Filter.Order<>("directoryUrl");

  /**
   * By directoryUrl, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> directoryUrlDesc =
      new com.realtimeregister.Filter.Order<>("-directoryUrl");

  /**
   * By autoRenew, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> autoRenew =
      new com.realtimeregister.Filter.Order<>("autoRenew");

  /**
   * By autoRenew, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> autoRenewDesc =
      new com.realtimeregister.Filter.Order<>("-autoRenew");

  /**
   * By orgValidUntil, ascending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> orgValidUntil =
      new com.realtimeregister.Filter.Order<>("orgValidUntil");

  /**
   * By orgValidUntil, descending.
   */
  public static final com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> orgValidUntilDesc =
      new com.realtimeregister.Filter.Order<>("-orgValidUntil");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<AcmeSubscriptionFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

