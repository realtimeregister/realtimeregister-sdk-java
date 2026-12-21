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
 * What a {@code fields} selection of {@code Customer} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class CustomerFields {

  private CustomerFields() {
  }

  public static final com.realtimeregister.Filter.Selected<CustomerFields> handle =
      new com.realtimeregister.Filter.Selected<>("handle");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> organization =
      new com.realtimeregister.Filter.Selected<>("organization");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> name =
      new com.realtimeregister.Filter.Selected<>("name");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> gender =
      new com.realtimeregister.Filter.Selected<>("gender");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> addressLine =
      new com.realtimeregister.Filter.Selected<>("addressLine");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> postalCode =
      new com.realtimeregister.Filter.Selected<>("postalCode");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> city =
      new com.realtimeregister.Filter.Selected<>("city");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> state =
      new com.realtimeregister.Filter.Selected<>("state");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> country =
      new com.realtimeregister.Filter.Selected<>("country");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> email =
      new com.realtimeregister.Filter.Selected<>("email");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> voice =
      new com.realtimeregister.Filter.Selected<>("voice");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> fax =
      new com.realtimeregister.Filter.Selected<>("fax");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> vatNumber =
      new com.realtimeregister.Filter.Selected<>("vatNumber");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> coc =
      new com.realtimeregister.Filter.Selected<>("coc");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> active =
      new com.realtimeregister.Filter.Selected<>("active");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> createdDate =
      new com.realtimeregister.Filter.Selected<>("createdDate");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> updatedDate =
      new com.realtimeregister.Filter.Selected<>("updatedDate");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> roles =
      new com.realtimeregister.Filter.Selected<>("roles");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> features =
      new com.realtimeregister.Filter.Selected<>("features");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> defaultPrivacyProtectSetting =
      new com.realtimeregister.Filter.Selected<>("defaultPrivacyProtectSetting");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> abuseContact =
      new com.realtimeregister.Filter.Selected<>("abuseContact");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> dataProtectionOfficer =
      new com.realtimeregister.Filter.Selected<>("dataProtectionOfficer");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> gdprRepresentative =
      new com.realtimeregister.Filter.Selected<>("gdprRepresentative");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> allowInternalTransfer =
      new com.realtimeregister.Filter.Selected<>("allowInternalTransfer");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> autoAddClientTransferProhibited =
      new com.realtimeregister.Filter.Selected<>("autoAddClientTransferProhibited");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> pleskAccount =
      new com.realtimeregister.Filter.Selected<>("pleskAccount");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> webhookSettings =
      new com.realtimeregister.Filter.Selected<>("webhookSettings");

  public static final com.realtimeregister.Filter.Selected<CustomerFields> permissions =
      new com.realtimeregister.Filter.Selected<>("permissions");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<CustomerFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

