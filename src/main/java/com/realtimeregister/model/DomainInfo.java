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
import com.realtimeregister.model.ContactInfo;
import com.realtimeregister.model.DomainContactInfo;
import com.realtimeregister.model.DomainStatus;
import com.realtimeregister.model.HostInfo;
import com.realtimeregister.model.KeyDataInfo;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonNull;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


/**
 * A domain as known at the registry
 */

public class DomainInfo {
  static final String SERIALIZED_NAME_DOMAIN_NAME = "domainName";
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAME)
  private String domainName;

  static final String SERIALIZED_NAME_PERIOD = "period";
  @SerializedName(SERIALIZED_NAME_PERIOD)
  @Nullable
  private Integer period;

  static final String SERIALIZED_NAME_NS = "ns";
  @SerializedName(SERIALIZED_NAME_NS)
  @Nullable
  private Set<HostInfo> ns;

  static final String SERIALIZED_NAME_CHILD_HOSTS = "childHosts";
  @SerializedName(SERIALIZED_NAME_CHILD_HOSTS)
  @Nullable
  private Set<HostInfo> childHosts;

  static final String SERIALIZED_NAME_REGISTRY_DOMAIN_ID = "registryDomainId";
  @SerializedName(SERIALIZED_NAME_REGISTRY_DOMAIN_ID)
  @Nullable
  private String registryDomainId;

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  @Nullable
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_EXPIRY_DATE = "expiryDate";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE)
  @Nullable
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_TRANSFER_DATE = "transferDate";
  @SerializedName(SERIALIZED_NAME_TRANSFER_DATE)
  @Nullable
  private OffsetDateTime transferDate;

  static final String SERIALIZED_NAME_LAST_OUTGOING_TRANSFER_DATE = "lastOutgoingTransferDate";
  @SerializedName(SERIALIZED_NAME_LAST_OUTGOING_TRANSFER_DATE)
  @Nullable
  private OffsetDateTime lastOutgoingTransferDate;

  static final String SERIALIZED_NAME_LAST_INCOMING_TRANSFER_DATE = "lastIncomingTransferDate";
  @SerializedName(SERIALIZED_NAME_LAST_INCOMING_TRANSFER_DATE)
  @Nullable
  private OffsetDateTime lastIncomingTransferDate;

  static final String SERIALIZED_NAME_REDEMPTION_PERIOD_END_DATE = "redemptionPeriodEndDate";
  @SerializedName(SERIALIZED_NAME_REDEMPTION_PERIOD_END_DATE)
  @Nullable
  private OffsetDateTime redemptionPeriodEndDate;

  static final String SERIALIZED_NAME_PENDING_DELETE_PERIOD_END_DATE = "pendingDeletePeriodEndDate";
  @SerializedName(SERIALIZED_NAME_PENDING_DELETE_PERIOD_END_DATE)
  @Nullable
  private OffsetDateTime pendingDeletePeriodEndDate;

  static final String SERIALIZED_NAME_AUTO_RENEW_GRACE_PERIOD_END_DATE = "autoRenewGracePeriodEndDate";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW_GRACE_PERIOD_END_DATE)
  @Nullable
  private OffsetDateTime autoRenewGracePeriodEndDate;

  static final String SERIALIZED_NAME_RENEW_GRACE_PERIOD_END_DATE = "renewGracePeriodEndDate";
  @SerializedName(SERIALIZED_NAME_RENEW_GRACE_PERIOD_END_DATE)
  @Nullable
  private OffsetDateTime renewGracePeriodEndDate;

  static final String SERIALIZED_NAME_ADD_GRACE_PERIOD_END_DATE = "addGracePeriodEndDate";
  @SerializedName(SERIALIZED_NAME_ADD_GRACE_PERIOD_END_DATE)
  @Nullable
  private OffsetDateTime addGracePeriodEndDate;

  static final String SERIALIZED_NAME_TRANSFER_GRACE_PERIOD_END_DATE = "transferGracePeriodEndDate";
  @SerializedName(SERIALIZED_NAME_TRANSFER_GRACE_PERIOD_END_DATE)
  @Nullable
  private OffsetDateTime transferGracePeriodEndDate;

  static final String SERIALIZED_NAME_TRANSFER_PROHIBITED_PERIOD_END_DATE = "transferProhibitedPeriodEndDate";
  @SerializedName(SERIALIZED_NAME_TRANSFER_PROHIBITED_PERIOD_END_DATE)
  @Nullable
  private OffsetDateTime transferProhibitedPeriodEndDate;

  static final String SERIALIZED_NAME_REGISTRAR = "registrar";
  @SerializedName(SERIALIZED_NAME_REGISTRAR)
  @Nullable
  private String registrar;

  static final String SERIALIZED_NAME_LAST_REGISTRAR = "lastRegistrar";
  @SerializedName(SERIALIZED_NAME_LAST_REGISTRAR)
  @Nullable
  private String lastRegistrar;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @Nullable
  private Set<DomainStatus> status;

  static final String SERIALIZED_NAME_LANGUAGE_CODE = "languageCode";
  @SerializedName(SERIALIZED_NAME_LANGUAGE_CODE)
  @Nullable
  private String languageCode;

  static final String SERIALIZED_NAME_AUTO_RENEW = "autoRenew";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW)
  @Nullable
  private Boolean autoRenew;

  static final String SERIALIZED_NAME_AUTH_CODE_VALID_END_DATE = "authCodeValidEndDate";
  @SerializedName(SERIALIZED_NAME_AUTH_CODE_VALID_END_DATE)
  @Nullable
  private OffsetDateTime authCodeValidEndDate;

  static final String SERIALIZED_NAME_AUTO_RENEW_PERIOD = "autoRenewPeriod";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW_PERIOD)
  @Nullable
  private Integer autoRenewPeriod;

  static final String SERIALIZED_NAME_DOMAIN_CONTACTS = "domainContacts";
  @SerializedName(SERIALIZED_NAME_DOMAIN_CONTACTS)
  @Nullable
  private Set<DomainContactInfo> domainContacts;

  static final String SERIALIZED_NAME_REGISTRANT = "registrant";
  @SerializedName(SERIALIZED_NAME_REGISTRANT)
  @Nullable
  private ContactInfo registrant;

  static final String SERIALIZED_NAME_AUTHCODE = "authcode";
  @SerializedName(SERIALIZED_NAME_AUTHCODE)
  @Nullable
  private String authcode;

  static final String SERIALIZED_NAME_KEY_DATA = "keyData";
  @SerializedName(SERIALIZED_NAME_KEY_DATA)
  @Nullable
  private Set<KeyDataInfo> keyData;

  public DomainInfo() {
  }

  public DomainInfo domainName(String domainName) {
    this.domainName = domainName;
    return this;
  }

  /**
   * Domain name
   * @return domainName
   */
  public String getDomainName() {
    return domainName;
  }

  public void setDomainName(String domainName) {
    this.domainName = domainName;
  }


  public DomainInfo period(@Nullable Integer period) {
    this.period = period;
    return this;
  }

  /**
   * The registration period of the domain in months
   * @return period
   */
  @Nullable
  public Integer getPeriod() {
    return period;
  }

  public void setPeriod(@Nullable Integer period) {
    this.period = period;
  }


  public DomainInfo ns(@Nullable Set<HostInfo> ns) {
    this.ns = ns;
    return this;
  }

  public DomainInfo addNsItem(HostInfo nsItem) {
    if (this.ns == null) {
      this.ns = new LinkedHashSet<>();
    }
    this.ns.add(nsItem);
    return this;
  }

  /**
   * Name servers
   * @return ns
   */
  @Nullable
  public Set<HostInfo> getNs() {
    return ns;
  }

  public void setNs(@Nullable Set<HostInfo> ns) {
    this.ns = ns;
  }


  public DomainInfo childHosts(@Nullable Set<HostInfo> childHosts) {
    this.childHosts = childHosts;
    return this;
  }

  public DomainInfo addChildHostsItem(HostInfo childHostsItem) {
    if (this.childHosts == null) {
      this.childHosts = new LinkedHashSet<>();
    }
    this.childHosts.add(childHostsItem);
    return this;
  }

  /**
   * Child hosts, some registries do not list all child hosts if there are many
   * @return childHosts
   */
  @Nullable
  public Set<HostInfo> getChildHosts() {
    return childHosts;
  }

  public void setChildHosts(@Nullable Set<HostInfo> childHosts) {
    this.childHosts = childHosts;
  }


  public DomainInfo registryDomainId(@Nullable String registryDomainId) {
    this.registryDomainId = registryDomainId;
    return this;
  }

  /**
   * Domain id at registry
   * @return registryDomainId
   */
  @Nullable
  public String getRegistryDomainId() {
    return registryDomainId;
  }

  public void setRegistryDomainId(@Nullable String registryDomainId) {
    this.registryDomainId = registryDomainId;
  }


  public DomainInfo createdDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * Created date
   * @return createdDate
   */
  @Nullable
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public DomainInfo expiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * Expiry date
   * @return expiryDate
   */
  @Nullable
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public DomainInfo updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * Updated date
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public DomainInfo transferDate(@Nullable OffsetDateTime transferDate) {
    this.transferDate = transferDate;
    return this;
  }

  /**
   * Transfer date
   * @return transferDate
   */
  @Nullable
  public OffsetDateTime getTransferDate() {
    return transferDate;
  }

  public void setTransferDate(@Nullable OffsetDateTime transferDate) {
    this.transferDate = transferDate;
  }


  public DomainInfo lastOutgoingTransferDate(@Nullable OffsetDateTime lastOutgoingTransferDate) {
    this.lastOutgoingTransferDate = lastOutgoingTransferDate;
    return this;
  }

  /**
   * Last outgoing transfer date
   * @return lastOutgoingTransferDate
   */
  @Nullable
  public OffsetDateTime getLastOutgoingTransferDate() {
    return lastOutgoingTransferDate;
  }

  public void setLastOutgoingTransferDate(@Nullable OffsetDateTime lastOutgoingTransferDate) {
    this.lastOutgoingTransferDate = lastOutgoingTransferDate;
  }


  public DomainInfo lastIncomingTransferDate(@Nullable OffsetDateTime lastIncomingTransferDate) {
    this.lastIncomingTransferDate = lastIncomingTransferDate;
    return this;
  }

  /**
   * Last incoming transfer date
   * @return lastIncomingTransferDate
   */
  @Nullable
  public OffsetDateTime getLastIncomingTransferDate() {
    return lastIncomingTransferDate;
  }

  public void setLastIncomingTransferDate(@Nullable OffsetDateTime lastIncomingTransferDate) {
    this.lastIncomingTransferDate = lastIncomingTransferDate;
  }


  public DomainInfo redemptionPeriodEndDate(@Nullable OffsetDateTime redemptionPeriodEndDate) {
    this.redemptionPeriodEndDate = redemptionPeriodEndDate;
    return this;
  }

  /**
   * Redemption period end date
   * @return redemptionPeriodEndDate
   */
  @Nullable
  public OffsetDateTime getRedemptionPeriodEndDate() {
    return redemptionPeriodEndDate;
  }

  public void setRedemptionPeriodEndDate(@Nullable OffsetDateTime redemptionPeriodEndDate) {
    this.redemptionPeriodEndDate = redemptionPeriodEndDate;
  }


  public DomainInfo pendingDeletePeriodEndDate(@Nullable OffsetDateTime pendingDeletePeriodEndDate) {
    this.pendingDeletePeriodEndDate = pendingDeletePeriodEndDate;
    return this;
  }

  /**
   * Pending delete period end date
   * @return pendingDeletePeriodEndDate
   */
  @Nullable
  public OffsetDateTime getPendingDeletePeriodEndDate() {
    return pendingDeletePeriodEndDate;
  }

  public void setPendingDeletePeriodEndDate(@Nullable OffsetDateTime pendingDeletePeriodEndDate) {
    this.pendingDeletePeriodEndDate = pendingDeletePeriodEndDate;
  }


  public DomainInfo autoRenewGracePeriodEndDate(@Nullable OffsetDateTime autoRenewGracePeriodEndDate) {
    this.autoRenewGracePeriodEndDate = autoRenewGracePeriodEndDate;
    return this;
  }

  /**
   * Auto renew grace period end date
   * @return autoRenewGracePeriodEndDate
   */
  @Nullable
  public OffsetDateTime getAutoRenewGracePeriodEndDate() {
    return autoRenewGracePeriodEndDate;
  }

  public void setAutoRenewGracePeriodEndDate(@Nullable OffsetDateTime autoRenewGracePeriodEndDate) {
    this.autoRenewGracePeriodEndDate = autoRenewGracePeriodEndDate;
  }


  public DomainInfo renewGracePeriodEndDate(@Nullable OffsetDateTime renewGracePeriodEndDate) {
    this.renewGracePeriodEndDate = renewGracePeriodEndDate;
    return this;
  }

  /**
   * Renew grace period end date
   * @return renewGracePeriodEndDate
   */
  @Nullable
  public OffsetDateTime getRenewGracePeriodEndDate() {
    return renewGracePeriodEndDate;
  }

  public void setRenewGracePeriodEndDate(@Nullable OffsetDateTime renewGracePeriodEndDate) {
    this.renewGracePeriodEndDate = renewGracePeriodEndDate;
  }


  public DomainInfo addGracePeriodEndDate(@Nullable OffsetDateTime addGracePeriodEndDate) {
    this.addGracePeriodEndDate = addGracePeriodEndDate;
    return this;
  }

  /**
   * Add grace period end date
   * @return addGracePeriodEndDate
   */
  @Nullable
  public OffsetDateTime getAddGracePeriodEndDate() {
    return addGracePeriodEndDate;
  }

  public void setAddGracePeriodEndDate(@Nullable OffsetDateTime addGracePeriodEndDate) {
    this.addGracePeriodEndDate = addGracePeriodEndDate;
  }


  public DomainInfo transferGracePeriodEndDate(@Nullable OffsetDateTime transferGracePeriodEndDate) {
    this.transferGracePeriodEndDate = transferGracePeriodEndDate;
    return this;
  }

  /**
   * Transfer grace period end date
   * @return transferGracePeriodEndDate
   */
  @Nullable
  public OffsetDateTime getTransferGracePeriodEndDate() {
    return transferGracePeriodEndDate;
  }

  public void setTransferGracePeriodEndDate(@Nullable OffsetDateTime transferGracePeriodEndDate) {
    this.transferGracePeriodEndDate = transferGracePeriodEndDate;
  }


  public DomainInfo transferProhibitedPeriodEndDate(@Nullable OffsetDateTime transferProhibitedPeriodEndDate) {
    this.transferProhibitedPeriodEndDate = transferProhibitedPeriodEndDate;
    return this;
  }

  /**
   * Transfer prohibited period end date
   * @return transferProhibitedPeriodEndDate
   */
  @Nullable
  public OffsetDateTime getTransferProhibitedPeriodEndDate() {
    return transferProhibitedPeriodEndDate;
  }

  public void setTransferProhibitedPeriodEndDate(@Nullable OffsetDateTime transferProhibitedPeriodEndDate) {
    this.transferProhibitedPeriodEndDate = transferProhibitedPeriodEndDate;
  }


  public DomainInfo registrar(@Nullable String registrar) {
    this.registrar = registrar;
    return this;
  }

  /**
   * Registrar which domain is registered with.
   * @return registrar
   */
  @Nullable
  public String getRegistrar() {
    return registrar;
  }

  public void setRegistrar(@Nullable String registrar) {
    this.registrar = registrar;
  }


  public DomainInfo lastRegistrar(@Nullable String lastRegistrar) {
    this.lastRegistrar = lastRegistrar;
    return this;
  }

  /**
   * Previous registrar which domain used to be registered with.
   * @return lastRegistrar
   */
  @Nullable
  public String getLastRegistrar() {
    return lastRegistrar;
  }

  public void setLastRegistrar(@Nullable String lastRegistrar) {
    this.lastRegistrar = lastRegistrar;
  }


  public DomainInfo status(@Nullable Set<DomainStatus> status) {
    this.status = status;
    return this;
  }

  public DomainInfo addStatusItem(DomainStatus statusItem) {
    if (this.status == null) {
      this.status = new LinkedHashSet<>();
    }
    this.status.add(statusItem);
    return this;
  }

  /**
   * The status of a domain
   * @return status
   */
  @Nullable
  public Set<DomainStatus> getStatus() {
    return status;
  }

  public void setStatus(@Nullable Set<DomainStatus> status) {
    this.status = status;
  }


  public DomainInfo languageCode(@Nullable String languageCode) {
    this.languageCode = languageCode;
    return this;
  }

  /**
   * Languagecode of domain
   * @return languageCode
   */
  @Nullable
  public String getLanguageCode() {
    return languageCode;
  }

  public void setLanguageCode(@Nullable String languageCode) {
    this.languageCode = languageCode;
  }


  public DomainInfo autoRenew(@Nullable Boolean autoRenew) {
    this.autoRenew = autoRenew;
    return this;
  }

  /**
   * Whether domain is being automatically renewed.
   * @return autoRenew
   */
  @Nullable
  public Boolean getAutoRenew() {
    return autoRenew;
  }

  public void setAutoRenew(@Nullable Boolean autoRenew) {
    this.autoRenew = autoRenew;
  }


  public DomainInfo authCodeValidEndDate(@Nullable OffsetDateTime authCodeValidEndDate) {
    this.authCodeValidEndDate = authCodeValidEndDate;
    return this;
  }

  /**
   * Authcode validity end date
   * @return authCodeValidEndDate
   */
  @Nullable
  public OffsetDateTime getAuthCodeValidEndDate() {
    return authCodeValidEndDate;
  }

  public void setAuthCodeValidEndDate(@Nullable OffsetDateTime authCodeValidEndDate) {
    this.authCodeValidEndDate = authCodeValidEndDate;
  }


  public DomainInfo autoRenewPeriod(@Nullable Integer autoRenewPeriod) {
    this.autoRenewPeriod = autoRenewPeriod;
    return this;
  }

  /**
   * Auto renewal period in months
   * @return autoRenewPeriod
   */
  @Nullable
  public Integer getAutoRenewPeriod() {
    return autoRenewPeriod;
  }

  public void setAutoRenewPeriod(@Nullable Integer autoRenewPeriod) {
    this.autoRenewPeriod = autoRenewPeriod;
  }


  public DomainInfo domainContacts(@Nullable Set<DomainContactInfo> domainContacts) {
    this.domainContacts = domainContacts;
    return this;
  }

  public DomainInfo addDomainContactsItem(DomainContactInfo domainContactsItem) {
    if (this.domainContacts == null) {
      this.domainContacts = new LinkedHashSet<>();
    }
    this.domainContacts.add(domainContactsItem);
    return this;
  }

  /**
   * Domain contacts
   * @return domainContacts
   */
  @Nullable
  public Set<DomainContactInfo> getDomainContacts() {
    return domainContacts;
  }

  public void setDomainContacts(@Nullable Set<DomainContactInfo> domainContacts) {
    this.domainContacts = domainContacts;
  }


  public DomainInfo registrant(@Nullable ContactInfo registrant) {
    this.registrant = registrant;
    return this;
  }

  /**
   * Registrant contact
   * @return registrant
   */
  @Nullable
  public ContactInfo getRegistrant() {
    return registrant;
  }

  public void setRegistrant(@Nullable ContactInfo registrant) {
    this.registrant = registrant;
  }


  public DomainInfo authcode(@Nullable String authcode) {
    this.authcode = authcode;
    return this;
  }

  /**
   * Authcode of domain. When a invalid auth code is supplied but it is possible to query the domain we will do that, except when type=AUTHCODE on the request. This means the supplied auth code is only valid when the response contains the same auth code.
   * @return authcode
   */
  @Nullable
  public String getAuthcode() {
    return authcode;
  }

  public void setAuthcode(@Nullable String authcode) {
    this.authcode = authcode;
  }


  public DomainInfo keyData(@Nullable Set<KeyDataInfo> keyData) {
    this.keyData = keyData;
    return this;
  }

  public DomainInfo addKeyDataItem(KeyDataInfo keyDataItem) {
    if (this.keyData == null) {
      this.keyData = new LinkedHashSet<>();
    }
    this.keyData.add(keyDataItem);
    return this;
  }

  /**
   * Key data
   * @return keyData
   */
  @Nullable
  public Set<KeyDataInfo> getKeyData() {
    return keyData;
  }

  public void setKeyData(@Nullable Set<KeyDataInfo> keyData) {
    this.keyData = keyData;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DomainInfo domainInfo = (DomainInfo) o;
    return Objects.equals(this.domainName, domainInfo.domainName) &&
        Objects.equals(this.period, domainInfo.period) &&
        Objects.equals(this.ns, domainInfo.ns) &&
        Objects.equals(this.childHosts, domainInfo.childHosts) &&
        Objects.equals(this.registryDomainId, domainInfo.registryDomainId) &&
        Objects.equals(this.createdDate, domainInfo.createdDate) &&
        Objects.equals(this.expiryDate, domainInfo.expiryDate) &&
        Objects.equals(this.updatedDate, domainInfo.updatedDate) &&
        Objects.equals(this.transferDate, domainInfo.transferDate) &&
        Objects.equals(this.lastOutgoingTransferDate, domainInfo.lastOutgoingTransferDate) &&
        Objects.equals(this.lastIncomingTransferDate, domainInfo.lastIncomingTransferDate) &&
        Objects.equals(this.redemptionPeriodEndDate, domainInfo.redemptionPeriodEndDate) &&
        Objects.equals(this.pendingDeletePeriodEndDate, domainInfo.pendingDeletePeriodEndDate) &&
        Objects.equals(this.autoRenewGracePeriodEndDate, domainInfo.autoRenewGracePeriodEndDate) &&
        Objects.equals(this.renewGracePeriodEndDate, domainInfo.renewGracePeriodEndDate) &&
        Objects.equals(this.addGracePeriodEndDate, domainInfo.addGracePeriodEndDate) &&
        Objects.equals(this.transferGracePeriodEndDate, domainInfo.transferGracePeriodEndDate) &&
        Objects.equals(this.transferProhibitedPeriodEndDate, domainInfo.transferProhibitedPeriodEndDate) &&
        Objects.equals(this.registrar, domainInfo.registrar) &&
        Objects.equals(this.lastRegistrar, domainInfo.lastRegistrar) &&
        Objects.equals(this.status, domainInfo.status) &&
        Objects.equals(this.languageCode, domainInfo.languageCode) &&
        Objects.equals(this.autoRenew, domainInfo.autoRenew) &&
        Objects.equals(this.authCodeValidEndDate, domainInfo.authCodeValidEndDate) &&
        Objects.equals(this.autoRenewPeriod, domainInfo.autoRenewPeriod) &&
        Objects.equals(this.domainContacts, domainInfo.domainContacts) &&
        Objects.equals(this.registrant, domainInfo.registrant) &&
        Objects.equals(this.authcode, domainInfo.authcode) &&
        Objects.equals(this.keyData, domainInfo.keyData);
  }

  @Override
  public int hashCode() {
    return Objects.hash(domainName, period, ns, childHosts, registryDomainId, createdDate, expiryDate, updatedDate, transferDate, lastOutgoingTransferDate, lastIncomingTransferDate, redemptionPeriodEndDate, pendingDeletePeriodEndDate, autoRenewGracePeriodEndDate, renewGracePeriodEndDate, addGracePeriodEndDate, transferGracePeriodEndDate, transferProhibitedPeriodEndDate, registrar, lastRegistrar, status, languageCode, autoRenew, authCodeValidEndDate, autoRenewPeriod, domainContacts, registrant, authcode, keyData);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DomainInfo {\n");
    sb.append("    domainName: ").append(toIndentedString(domainName)).append("\n");
    sb.append("    period: ").append(toIndentedString(period)).append("\n");
    sb.append("    ns: ").append(toIndentedString(ns)).append("\n");
    sb.append("    childHosts: ").append(toIndentedString(childHosts)).append("\n");
    sb.append("    registryDomainId: ").append(toIndentedString(registryDomainId)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    transferDate: ").append(toIndentedString(transferDate)).append("\n");
    sb.append("    lastOutgoingTransferDate: ").append(toIndentedString(lastOutgoingTransferDate)).append("\n");
    sb.append("    lastIncomingTransferDate: ").append(toIndentedString(lastIncomingTransferDate)).append("\n");
    sb.append("    redemptionPeriodEndDate: ").append(toIndentedString(redemptionPeriodEndDate)).append("\n");
    sb.append("    pendingDeletePeriodEndDate: ").append(toIndentedString(pendingDeletePeriodEndDate)).append("\n");
    sb.append("    autoRenewGracePeriodEndDate: ").append(toIndentedString(autoRenewGracePeriodEndDate)).append("\n");
    sb.append("    renewGracePeriodEndDate: ").append(toIndentedString(renewGracePeriodEndDate)).append("\n");
    sb.append("    addGracePeriodEndDate: ").append(toIndentedString(addGracePeriodEndDate)).append("\n");
    sb.append("    transferGracePeriodEndDate: ").append(toIndentedString(transferGracePeriodEndDate)).append("\n");
    sb.append("    transferProhibitedPeriodEndDate: ").append(toIndentedString(transferProhibitedPeriodEndDate)).append("\n");
    sb.append("    registrar: ").append(toIndentedString(registrar)).append("\n");
    sb.append("    lastRegistrar: ").append(toIndentedString(lastRegistrar)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    languageCode: ").append(toIndentedString(languageCode)).append("\n");
    sb.append("    autoRenew: ").append(toIndentedString(autoRenew)).append("\n");
    sb.append("    authCodeValidEndDate: ").append(toIndentedString(authCodeValidEndDate)).append("\n");
    sb.append("    autoRenewPeriod: ").append(toIndentedString(autoRenewPeriod)).append("\n");
    sb.append("    domainContacts: ").append(toIndentedString(domainContacts)).append("\n");
    sb.append("    registrant: ").append(toIndentedString(registrant)).append("\n");
    sb.append("    authcode: ").append(toIndentedString(authcode)).append("\n");
    sb.append("    keyData: ").append(toIndentedString(keyData)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    return o == null ? "null" : o.toString().replace("\n", "\n    ");
  }


  private static HashSet<String> openapiFields;
  private static HashSet<String> openapiRequiredFields;

  static {
    // a set of all properties/fields (JSON key names)
    openapiFields = new HashSet<String>(Arrays.asList("domainName", "period", "ns", "childHosts", "registryDomainId", "createdDate", "expiryDate", "updatedDate", "transferDate", "lastOutgoingTransferDate", "lastIncomingTransferDate", "redemptionPeriodEndDate", "pendingDeletePeriodEndDate", "autoRenewGracePeriodEndDate", "renewGracePeriodEndDate", "addGracePeriodEndDate", "transferGracePeriodEndDate", "transferProhibitedPeriodEndDate", "registrar", "lastRegistrar", "status", "languageCode", "autoRenew", "authCodeValidEndDate", "autoRenewPeriod", "domainContacts", "registrant", "authcode", "keyData"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("domainName"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DomainInfo
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DomainInfo.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DomainInfo is not found in the empty JSON string", DomainInfo.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DomainInfo.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("domainName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("domainName").toString()));
      }
      if (jsonObj.get("ns") != null && !jsonObj.get("ns").isJsonNull()) {
        JsonArray jsonArrayns = jsonObj.getAsJsonArray("ns");
        if (jsonArrayns != null) {
          // ensure the json data is an array
          if (!jsonObj.get("ns").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `ns` to be an array in the JSON string but got `%s`", jsonObj.get("ns").toString()));
          }

          // validate the optional field `ns` (array)
          for (int i = 0; i < jsonArrayns.size(); i++) {
            HostInfo.validateJsonElement(jsonArrayns.get(i));
          };
        }
      }
      if (jsonObj.get("childHosts") != null && !jsonObj.get("childHosts").isJsonNull()) {
        JsonArray jsonArraychildHosts = jsonObj.getAsJsonArray("childHosts");
        if (jsonArraychildHosts != null) {
          // ensure the json data is an array
          if (!jsonObj.get("childHosts").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `childHosts` to be an array in the JSON string but got `%s`", jsonObj.get("childHosts").toString()));
          }

          // validate the optional field `childHosts` (array)
          for (int i = 0; i < jsonArraychildHosts.size(); i++) {
            HostInfo.validateJsonElement(jsonArraychildHosts.get(i));
          };
        }
      }
      if ((jsonObj.get("registryDomainId") != null && !jsonObj.get("registryDomainId").isJsonNull()) && !jsonObj.get("registryDomainId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryDomainId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryDomainId").toString()));
      }
      if ((jsonObj.get("registrar") != null && !jsonObj.get("registrar").isJsonNull()) && !jsonObj.get("registrar").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registrar` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registrar").toString()));
      }
      if ((jsonObj.get("lastRegistrar") != null && !jsonObj.get("lastRegistrar").isJsonNull()) && !jsonObj.get("lastRegistrar").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `lastRegistrar` to be a primitive type in the JSON string but got `%s`", jsonObj.get("lastRegistrar").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull() && !jsonObj.get("status").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `status` to be an array in the JSON string but got `%s`", jsonObj.get("status").toString()));
      }
      if ((jsonObj.get("languageCode") != null && !jsonObj.get("languageCode").isJsonNull()) && !jsonObj.get("languageCode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `languageCode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("languageCode").toString()));
      }
      if (jsonObj.get("domainContacts") != null && !jsonObj.get("domainContacts").isJsonNull()) {
        JsonArray jsonArraydomainContacts = jsonObj.getAsJsonArray("domainContacts");
        if (jsonArraydomainContacts != null) {
          // ensure the json data is an array
          if (!jsonObj.get("domainContacts").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainContacts` to be an array in the JSON string but got `%s`", jsonObj.get("domainContacts").toString()));
          }

          // validate the optional field `domainContacts` (array)
          for (int i = 0; i < jsonArraydomainContacts.size(); i++) {
            DomainContactInfo.validateJsonElement(jsonArraydomainContacts.get(i));
          };
        }
      }
      // validate the optional field `registrant`
      if (jsonObj.get("registrant") != null && !jsonObj.get("registrant").isJsonNull()) {
        ContactInfo.validateJsonElement(jsonObj.get("registrant"));
      }
      if ((jsonObj.get("authcode") != null && !jsonObj.get("authcode").isJsonNull()) && !jsonObj.get("authcode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `authcode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("authcode").toString()));
      }
      if (jsonObj.get("keyData") != null && !jsonObj.get("keyData").isJsonNull()) {
        JsonArray jsonArraykeyData = jsonObj.getAsJsonArray("keyData");
        if (jsonArraykeyData != null) {
          // ensure the json data is an array
          if (!jsonObj.get("keyData").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `keyData` to be an array in the JSON string but got `%s`", jsonObj.get("keyData").toString()));
          }

          // validate the optional field `keyData` (array)
          for (int i = 0; i < jsonArraykeyData.size(); i++) {
            KeyDataInfo.validateJsonElement(jsonArraykeyData.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DomainInfo.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DomainInfo' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DomainInfo> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DomainInfo.class));

       return (TypeAdapter<T>) new TypeAdapter<DomainInfo>() {
           @Override
           public void write(JsonWriter out, DomainInfo value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DomainInfo read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

