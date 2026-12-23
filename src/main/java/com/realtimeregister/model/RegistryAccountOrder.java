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
 * How {@code listRegistryAccounts} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class RegistryAccountOrder {

  private RegistryAccountOrder() {
  }

  /**
   * By registry, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> registry =
      new com.realtimeregister.Filter.Order<>("registry");

  /**
   * By registry, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> registryDesc =
      new com.realtimeregister.Filter.Order<>("-registry");

  /**
   * By name, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> name =
      new com.realtimeregister.Filter.Order<>("name");

  /**
   * By name, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> nameDesc =
      new com.realtimeregister.Filter.Order<>("-name");

  /**
   * By loginName, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> loginName =
      new com.realtimeregister.Filter.Order<>("loginName");

  /**
   * By loginName, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> loginNameDesc =
      new com.realtimeregister.Filter.Order<>("-loginName");

  /**
   * By sendWdrpNotifications, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> sendWdrpNotifications =
      new com.realtimeregister.Filter.Order<>("sendWdrpNotifications");

  /**
   * By sendWdrpNotifications, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> sendWdrpNotificationsDesc =
      new com.realtimeregister.Filter.Order<>("-sendWdrpNotifications");

  /**
   * By sendErrpNotifications, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> sendErrpNotifications =
      new com.realtimeregister.Filter.Order<>("sendErrpNotifications");

  /**
   * By sendErrpNotifications, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> sendErrpNotificationsDesc =
      new com.realtimeregister.Filter.Order<>("-sendErrpNotifications");

  /**
   * By showRdapReseller, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> showRdapReseller =
      new com.realtimeregister.Filter.Order<>("showRdapReseller");

  /**
   * By showRdapReseller, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> showRdapResellerDesc =
      new com.realtimeregister.Filter.Order<>("-showRdapReseller");

  /**
   * By ianaId, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> ianaId =
      new com.realtimeregister.Filter.Order<>("ianaId");

  /**
   * By ianaId, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> ianaIdDesc =
      new com.realtimeregister.Filter.Order<>("-ianaId");

  /**
   * By registrarIdentifier, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> registrarIdentifier =
      new com.realtimeregister.Filter.Order<>("registrarIdentifier");

  /**
   * By registrarIdentifier, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> registrarIdentifierDesc =
      new com.realtimeregister.Filter.Order<>("-registrarIdentifier");

  /**
   * By registrarSignature, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> registrarSignature =
      new com.realtimeregister.Filter.Order<>("registrarSignature");

  /**
   * By registrarSignature, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> registrarSignatureDesc =
      new com.realtimeregister.Filter.Order<>("-registrarSignature");

  /**
   * By renamedHostDomain, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> renamedHostDomain =
      new com.realtimeregister.Filter.Order<>("renamedHostDomain");

  /**
   * By renamedHostDomain, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> renamedHostDomainDesc =
      new com.realtimeregister.Filter.Order<>("-renamedHostDomain");

  /**
   * By validationCategory, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> validationCategory =
      new com.realtimeregister.Filter.Order<>("validationCategory");

  /**
   * By validationCategory, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> validationCategoryDesc =
      new com.realtimeregister.Filter.Order<>("-validationCategory");

  /**
   * By registrantChangeApprovalRequired, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> registrantChangeApprovalRequired =
      new com.realtimeregister.Filter.Order<>("registrantChangeApprovalRequired");

  /**
   * By registrantChangeApprovalRequired, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> registrantChangeApprovalRequiredDesc =
      new com.realtimeregister.Filter.Order<>("-registrantChangeApprovalRequired");

  /**
   * By registrantChangeTransferLock, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> registrantChangeTransferLock =
      new com.realtimeregister.Filter.Order<>("registrantChangeTransferLock");

  /**
   * By registrantChangeTransferLock, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> registrantChangeTransferLockDesc =
      new com.realtimeregister.Filter.Order<>("-registrantChangeTransferLock");

  /**
   * By allowDesignatedAgent, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> allowDesignatedAgent =
      new com.realtimeregister.Filter.Order<>("allowDesignatedAgent");

  /**
   * By allowDesignatedAgent, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> allowDesignatedAgentDesc =
      new com.realtimeregister.Filter.Order<>("-allowDesignatedAgent");

  /**
   * By owner, ascending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> owner =
      new com.realtimeregister.Filter.Order<>("owner");

  /**
   * By owner, descending.
   */
  public static final com.realtimeregister.Filter.Order<RegistryAccountFilter> ownerDesc =
      new com.realtimeregister.Filter.Order<>("-owner");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<RegistryAccountFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

