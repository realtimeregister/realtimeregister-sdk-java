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
 * What a {@code fields} selection of {@code Domain} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class DomainFields {

  private DomainFields() {
  }

  public static final com.realtimeregister.Filter.Selected<DomainFields> domainName =
      new com.realtimeregister.Filter.Selected<>("domainName");

  public static final com.realtimeregister.Filter.Selected<DomainFields> contacts =
      new com.realtimeregister.Filter.Selected<>("contacts");

  public static final com.realtimeregister.Filter.Selected<DomainFields> keyData =
      new com.realtimeregister.Filter.Selected<>("keyData");

  public static final com.realtimeregister.Filter.Selected<DomainFields> dsData =
      new com.realtimeregister.Filter.Selected<>("dsData");

  public static final com.realtimeregister.Filter.Selected<DomainFields> roid =
      new com.realtimeregister.Filter.Selected<>("roid");

  public static final com.realtimeregister.Filter.Selected<DomainFields> status =
      new com.realtimeregister.Filter.Selected<>("status");

  public static final com.realtimeregister.Filter.Selected<DomainFields> authcode =
      new com.realtimeregister.Filter.Selected<>("authcode");

  public static final com.realtimeregister.Filter.Selected<DomainFields> createdDate =
      new com.realtimeregister.Filter.Selected<>("createdDate");

  public static final com.realtimeregister.Filter.Selected<DomainFields> lastWdrpNotificationDate =
      new com.realtimeregister.Filter.Selected<>("lastWdrpNotificationDate");

  public static final com.realtimeregister.Filter.Selected<DomainFields> lastErrpNotificationDate =
      new com.realtimeregister.Filter.Selected<>("lastErrpNotificationDate");

  public static final com.realtimeregister.Filter.Selected<DomainFields> updatedDate =
      new com.realtimeregister.Filter.Selected<>("updatedDate");

  public static final com.realtimeregister.Filter.Selected<DomainFields> expiryDate =
      new com.realtimeregister.Filter.Selected<>("expiryDate");

  public static final com.realtimeregister.Filter.Selected<DomainFields> languageCode =
      new com.realtimeregister.Filter.Selected<>("languageCode");

  public static final com.realtimeregister.Filter.Selected<DomainFields> autoRenew =
      new com.realtimeregister.Filter.Selected<>("autoRenew");

  public static final com.realtimeregister.Filter.Selected<DomainFields> privacyContactId =
      new com.realtimeregister.Filter.Selected<>("privacyContactId");

  public static final com.realtimeregister.Filter.Selected<DomainFields> autoRenewPeriod =
      new com.realtimeregister.Filter.Selected<>("autoRenewPeriod");

  public static final com.realtimeregister.Filter.Selected<DomainFields> premiumCategory =
      new com.realtimeregister.Filter.Selected<>("premiumCategory");

  public static final com.realtimeregister.Filter.Selected<DomainFields> zone =
      new com.realtimeregister.Filter.Selected<>("zone");

  public static final com.realtimeregister.Filter.Selected<DomainFields> registrant =
      new com.realtimeregister.Filter.Selected<>("registrant");

  public static final com.realtimeregister.Filter.Selected<DomainFields> ns =
      new com.realtimeregister.Filter.Selected<>("ns");

  public static final com.realtimeregister.Filter.Selected<DomainFields> childHosts =
      new com.realtimeregister.Filter.Selected<>("childHosts");

  public static final com.realtimeregister.Filter.Selected<DomainFields> registryAccount =
      new com.realtimeregister.Filter.Selected<>("registryAccount");

  public static final com.realtimeregister.Filter.Selected<DomainFields> registry =
      new com.realtimeregister.Filter.Selected<>("registry");

  public static final com.realtimeregister.Filter.Selected<DomainFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  public static final com.realtimeregister.Filter.Selected<DomainFields> privacyProtect =
      new com.realtimeregister.Filter.Selected<>("privacyProtect");

  public static final com.realtimeregister.Filter.Selected<DomainFields> premium =
      new com.realtimeregister.Filter.Selected<>("premium");

  public static final com.realtimeregister.Filter.Selected<DomainFields> gateway =
      new com.realtimeregister.Filter.Selected<>("gateway");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<DomainFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

