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
 * What a {@code fields} selection of {@code RegistryAccount} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class RegistryAccountFields {

  private RegistryAccountFields() {
  }

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> name =
      new com.realtimeregister.Filter.Selected<>("name");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> loginName =
      new com.realtimeregister.Filter.Selected<>("loginName");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> sendWdrpNotifications =
      new com.realtimeregister.Filter.Selected<>("sendWdrpNotifications");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> sendErrpNotifications =
      new com.realtimeregister.Filter.Selected<>("sendErrpNotifications");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> showRdapReseller =
      new com.realtimeregister.Filter.Selected<>("showRdapReseller");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> tlds =
      new com.realtimeregister.Filter.Selected<>("tlds");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> ianaId =
      new com.realtimeregister.Filter.Selected<>("ianaId");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> registrarIdentifier =
      new com.realtimeregister.Filter.Selected<>("registrarIdentifier");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> registrarSignature =
      new com.realtimeregister.Filter.Selected<>("registrarSignature");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> renamedHostDomain =
      new com.realtimeregister.Filter.Selected<>("renamedHostDomain");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> validationCategory =
      new com.realtimeregister.Filter.Selected<>("validationCategory");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> registrantChangeApprovalRequired =
      new com.realtimeregister.Filter.Selected<>("registrantChangeApprovalRequired");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> registrantChangeTransferLock =
      new com.realtimeregister.Filter.Selected<>("registrantChangeTransferLock");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> allowDesignatedAgent =
      new com.realtimeregister.Filter.Selected<>("allowDesignatedAgent");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> owner =
      new com.realtimeregister.Filter.Selected<>("owner");

  public static final com.realtimeregister.Filter.Selected<RegistryAccountFields> registry =
      new com.realtimeregister.Filter.Selected<>("registry");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<RegistryAccountFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

