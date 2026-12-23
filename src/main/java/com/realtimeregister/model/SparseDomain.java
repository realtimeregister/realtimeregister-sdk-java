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
import com.realtimeregister.model.DomainContact;
import com.realtimeregister.model.DomainStatus;
import com.realtimeregister.model.DomainZone;
import com.realtimeregister.model.DsData;
import com.realtimeregister.model.KeyData;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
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
 * A domain and its registration details. <p>The shape a <code>fields</code> selection answers with: Domain with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full Domain and its guarantees back.
 */

public class SparseDomain {
  static final String SERIALIZED_NAME_DOMAIN_NAME = "domainName";
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAME)
  @Nullable
  private String domainName;

  static final String SERIALIZED_NAME_CONTACTS = "contacts";
  @SerializedName(SERIALIZED_NAME_CONTACTS)
  @Nullable
  private Set<DomainContact> contacts;

  static final String SERIALIZED_NAME_KEY_DATA = "keyData";
  @SerializedName(SERIALIZED_NAME_KEY_DATA)
  @Nullable
  private Set<KeyData> keyData;

  static final String SERIALIZED_NAME_DS_DATA = "dsData";
  @SerializedName(SERIALIZED_NAME_DS_DATA)
  @Nullable
  private Set<DsData> dsData;

  static final String SERIALIZED_NAME_ROID = "roid";
  @SerializedName(SERIALIZED_NAME_ROID)
  @Nullable
  private String roid;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @Nullable
  private Set<DomainStatus> status;

  static final String SERIALIZED_NAME_AUTHCODE = "authcode";
  @SerializedName(SERIALIZED_NAME_AUTHCODE)
  @Nullable
  private String authcode;

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  @Nullable
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_LAST_WDRP_NOTIFICATION_DATE = "lastWdrpNotificationDate";
  @SerializedName(SERIALIZED_NAME_LAST_WDRP_NOTIFICATION_DATE)
  @Nullable
  private OffsetDateTime lastWdrpNotificationDate;

  static final String SERIALIZED_NAME_LAST_ERRP_NOTIFICATION_DATE = "lastErrpNotificationDate";
  @SerializedName(SERIALIZED_NAME_LAST_ERRP_NOTIFICATION_DATE)
  @Nullable
  private OffsetDateTime lastErrpNotificationDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_EXPIRY_DATE = "expiryDate";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE)
  @Nullable
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_LANGUAGE_CODE = "languageCode";
  @SerializedName(SERIALIZED_NAME_LANGUAGE_CODE)
  @Nullable
  private String languageCode;

  static final String SERIALIZED_NAME_AUTO_RENEW = "autoRenew";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW)
  @Nullable
  private Boolean autoRenew;

  static final String SERIALIZED_NAME_PRIVACY_CONTACT_ID = "privacyContactId";
  @SerializedName(SERIALIZED_NAME_PRIVACY_CONTACT_ID)
  @Nullable
  private String privacyContactId;

  static final String SERIALIZED_NAME_AUTO_RENEW_PERIOD = "autoRenewPeriod";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW_PERIOD)
  @Nullable
  private Integer autoRenewPeriod;

  static final String SERIALIZED_NAME_PREMIUM_CATEGORY = "premiumCategory";
  @SerializedName(SERIALIZED_NAME_PREMIUM_CATEGORY)
  @Nullable
  private String premiumCategory;

  static final String SERIALIZED_NAME_ZONE = "zone";
  @SerializedName(SERIALIZED_NAME_ZONE)
  @Nullable
  private DomainZone zone;

  static final String SERIALIZED_NAME_REGISTRANT = "registrant";
  @SerializedName(SERIALIZED_NAME_REGISTRANT)
  @Nullable
  private String registrant;

  static final String SERIALIZED_NAME_NS = "ns";
  @SerializedName(SERIALIZED_NAME_NS)
  @Nullable
  private List<String> ns;

  static final String SERIALIZED_NAME_CHILD_HOSTS = "childHosts";
  @SerializedName(SERIALIZED_NAME_CHILD_HOSTS)
  @Nullable
  private Set<String> childHosts;

  static final String SERIALIZED_NAME_REGISTRY_ACCOUNT = "registryAccount";
  @SerializedName(SERIALIZED_NAME_REGISTRY_ACCOUNT)
  @Nullable
  private String registryAccount;

  static final String SERIALIZED_NAME_REGISTRY = "registry";
  @SerializedName(SERIALIZED_NAME_REGISTRY)
  @Nullable
  private String registry;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  static final String SERIALIZED_NAME_PRIVACY_PROTECT = "privacyProtect";
  @SerializedName(SERIALIZED_NAME_PRIVACY_PROTECT)
  @Nullable
  private Boolean privacyProtect;

  static final String SERIALIZED_NAME_PREMIUM = "premium";
  @SerializedName(SERIALIZED_NAME_PREMIUM)
  @Nullable
  private Boolean premium;

  static final String SERIALIZED_NAME_GATEWAY = "gateway";
  @SerializedName(SERIALIZED_NAME_GATEWAY)
  @Nullable
  private Boolean gateway;

  public SparseDomain() {
  }

  public SparseDomain domainName(@Nullable String domainName) {
    this.domainName = domainName;
    return this;
  }

  /**
   * The domain name
   * @return domainName
   */
  @Nullable
  public String getDomainName() {
    return domainName;
  }

  public void setDomainName(@Nullable String domainName) {
    this.domainName = domainName;
  }


  public SparseDomain contacts(@Nullable Set<DomainContact> contacts) {
    this.contacts = contacts;
    return this;
  }

  public SparseDomain addContactsItem(DomainContact contactsItem) {
    if (this.contacts == null) {
      this.contacts = new LinkedHashSet<>();
    }
    this.contacts.add(contactsItem);
    return this;
  }

  /**
   * Domain contacts and their role
   * @return contacts
   */
  @Nullable
  public Set<DomainContact> getContacts() {
    return contacts;
  }

  public void setContacts(@Nullable Set<DomainContact> contacts) {
    this.contacts = contacts;
  }


  public SparseDomain keyData(@Nullable Set<KeyData> keyData) {
    this.keyData = keyData;
    return this;
  }

  public SparseDomain addKeyDataItem(KeyData keyDataItem) {
    if (this.keyData == null) {
      this.keyData = new LinkedHashSet<>();
    }
    this.keyData.add(keyDataItem);
    return this;
  }

  /**
   * DNSSEC Key data for domain
   * @return keyData
   */
  @Nullable
  public Set<KeyData> getKeyData() {
    return keyData;
  }

  public void setKeyData(@Nullable Set<KeyData> keyData) {
    this.keyData = keyData;
  }


  public SparseDomain dsData(@Nullable Set<DsData> dsData) {
    this.dsData = dsData;
    return this;
  }

  public SparseDomain addDsDataItem(DsData dsDataItem) {
    if (this.dsData == null) {
      this.dsData = new LinkedHashSet<>();
    }
    this.dsData.add(dsDataItem);
    return this;
  }

  /**
   * DNSSEC DS data for domain
   * @return dsData
   */
  @Nullable
  public Set<DsData> getDsData() {
    return dsData;
  }

  public void setDsData(@Nullable Set<DsData> dsData) {
    this.dsData = dsData;
  }


  public SparseDomain roid(@Nullable String roid) {
    this.roid = roid;
    return this;
  }

  /**
   * <i>Gateway</i>: The registry Repository Object Identifier
   * @return roid
   */
  @Nullable
  public String getRoid() {
    return roid;
  }

  public void setRoid(@Nullable String roid) {
    this.roid = roid;
  }


  public SparseDomain status(@Nullable Set<DomainStatus> status) {
    this.status = status;
    return this;
  }

  public SparseDomain addStatusItem(DomainStatus statusItem) {
    if (this.status == null) {
      this.status = new LinkedHashSet<>();
    }
    this.status.add(statusItem);
    return this;
  }

  /**
   * The domain status
   * @return status
   */
  @Nullable
  public Set<DomainStatus> getStatus() {
    return status;
  }

  public void setStatus(@Nullable Set<DomainStatus> status) {
    this.status = status;
  }


  public SparseDomain authcode(@Nullable String authcode) {
    this.authcode = authcode;
    return this;
  }

  /**
   * The auth code of the domain name
   * @return authcode
   */
  @Nullable
  public String getAuthcode() {
    return authcode;
  }

  public void setAuthcode(@Nullable String authcode) {
    this.authcode = authcode;
  }


  public SparseDomain createdDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the domain was created
   * @return createdDate
   */
  @Nullable
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public SparseDomain lastWdrpNotificationDate(@Nullable OffsetDateTime lastWdrpNotificationDate) {
    this.lastWdrpNotificationDate = lastWdrpNotificationDate;
    return this;
  }

  /**
   * <i>Gateway</i>: The last WDRP notification date
   * @return lastWdrpNotificationDate
   */
  @Nullable
  public OffsetDateTime getLastWdrpNotificationDate() {
    return lastWdrpNotificationDate;
  }

  public void setLastWdrpNotificationDate(@Nullable OffsetDateTime lastWdrpNotificationDate) {
    this.lastWdrpNotificationDate = lastWdrpNotificationDate;
  }


  public SparseDomain lastErrpNotificationDate(@Nullable OffsetDateTime lastErrpNotificationDate) {
    this.lastErrpNotificationDate = lastErrpNotificationDate;
    return this;
  }

  /**
   * <i>Gateway</i>: The last ERRP notification date
   * @return lastErrpNotificationDate
   */
  @Nullable
  public OffsetDateTime getLastErrpNotificationDate() {
    return lastErrpNotificationDate;
  }

  public void setLastErrpNotificationDate(@Nullable OffsetDateTime lastErrpNotificationDate) {
    this.lastErrpNotificationDate = lastErrpNotificationDate;
  }


  public SparseDomain updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * The date the domain was last updated
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public SparseDomain expiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * The expiry date of the domain name, absent when the registry did not provide one
   * @return expiryDate
   */
  @Nullable
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public SparseDomain languageCode(@Nullable String languageCode) {
    this.languageCode = languageCode;
    return this;
  }

  /**
   * For IDN domains, the TLD specific language code of the domain name
   * @return languageCode
   */
  @Nullable
  public String getLanguageCode() {
    return languageCode;
  }

  public void setLanguageCode(@Nullable String languageCode) {
    this.languageCode = languageCode;
  }


  public SparseDomain autoRenew(@Nullable Boolean autoRenew) {
    this.autoRenew = autoRenew;
    return this;
  }

  /**
   * If set to False, the domain will not be auto renewed upon expiration
   * @return autoRenew
   */
  @Nullable
  public Boolean getAutoRenew() {
    return autoRenew;
  }

  public void setAutoRenew(@Nullable Boolean autoRenew) {
    this.autoRenew = autoRenew;
  }


  public SparseDomain privacyContactId(@Nullable String privacyContactId) {
    this.privacyContactId = privacyContactId;
    return this;
  }

  /**
   * <i>Gateway</i>: The ID of the privacy contact at the registry for this domain when applicable
   * @return privacyContactId
   */
  @Nullable
  public String getPrivacyContactId() {
    return privacyContactId;
  }

  public void setPrivacyContactId(@Nullable String privacyContactId) {
    this.privacyContactId = privacyContactId;
  }


  public SparseDomain autoRenewPeriod(@Nullable Integer autoRenewPeriod) {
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


  public SparseDomain premiumCategory(@Nullable String premiumCategory) {
    this.premiumCategory = premiumCategory;
    return this;
  }

  /**
   * <i>Gateway</i>: The premium category the domain is assigned to at the registry
   * @return premiumCategory
   */
  @Nullable
  public String getPremiumCategory() {
    return premiumCategory;
  }

  public void setPremiumCategory(@Nullable String premiumCategory) {
    this.premiumCategory = premiumCategory;
  }


  public SparseDomain zone(@Nullable DomainZone zone) {
    this.zone = zone;
    return this;
  }

  /**
   * Get zone
   * @return zone
   */
  @Nullable
  public DomainZone getZone() {
    return zone;
  }

  public void setZone(@Nullable DomainZone zone) {
    this.zone = zone;
  }


  public SparseDomain registrant(@Nullable String registrant) {
    this.registrant = registrant;
    return this;
  }

  /**
   * The handle of the registrant contact
   * @return registrant
   */
  @Nullable
  public String getRegistrant() {
    return registrant;
  }

  public void setRegistrant(@Nullable String registrant) {
    this.registrant = registrant;
  }


  public SparseDomain ns(@Nullable List<String> ns) {
    this.ns = ns;
    return this;
  }

  public SparseDomain addNsItem(String nsItem) {
    if (this.ns == null) {
      this.ns = new ArrayList<>();
    }
    this.ns.add(nsItem);
    return this;
  }

  /**
   * List of name servers used by the domain name
   * @return ns
   */
  @Nullable
  public List<String> getNs() {
    return ns;
  }

  public void setNs(@Nullable List<String> ns) {
    this.ns = ns;
  }


  public SparseDomain childHosts(@Nullable Set<String> childHosts) {
    this.childHosts = childHosts;
    return this;
  }

  public SparseDomain addChildHostsItem(String childHostsItem) {
    if (this.childHosts == null) {
      this.childHosts = new LinkedHashSet<>();
    }
    this.childHosts.add(childHostsItem);
    return this;
  }

  /**
   * List of child hosts created under the domain name
   * @return childHosts
   */
  @Nullable
  public Set<String> getChildHosts() {
    return childHosts;
  }

  public void setChildHosts(@Nullable Set<String> childHosts) {
    this.childHosts = childHosts;
  }


  public SparseDomain registryAccount(@Nullable String registryAccount) {
    this.registryAccount = registryAccount;
    return this;
  }

  /**
   * <i>Gateway</i>: The registry account the domain name is in
   * @return registryAccount
   */
  @Nullable
  public String getRegistryAccount() {
    return registryAccount;
  }

  public void setRegistryAccount(@Nullable String registryAccount) {
    this.registryAccount = registryAccount;
  }


  public SparseDomain registry(@Nullable String registry) {
    this.registry = registry;
    return this;
  }

  /**
   * The registry of the domain name
   * @return registry
   */
  @Nullable
  public String getRegistry() {
    return registry;
  }

  public void setRegistry(@Nullable String registry) {
    this.registry = registry;
  }


  public SparseDomain customer(@Nullable String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer handle
   * @return customer
   */
  @Nullable
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(@Nullable String customer) {
    this.customer = customer;
  }


  public SparseDomain privacyProtect(@Nullable Boolean privacyProtect) {
    this.privacyProtect = privacyProtect;
    return this;
  }

  /**
   * Privacy protect enabled
   * @return privacyProtect
   */
  @Nullable
  public Boolean getPrivacyProtect() {
    return privacyProtect;
  }

  public void setPrivacyProtect(@Nullable Boolean privacyProtect) {
    this.privacyProtect = privacyProtect;
  }


  public SparseDomain premium(@Nullable Boolean premium) {
    this.premium = premium;
    return this;
  }

  /**
   * If set to True, the domain is a premium domain where extra fees apply
   * @return premium
   */
  @Nullable
  public Boolean getPremium() {
    return premium;
  }

  public void setPremium(@Nullable Boolean premium) {
    this.premium = premium;
  }


  public SparseDomain gateway(@Nullable Boolean gateway) {
    this.gateway = gateway;
    return this;
  }

  /**
   * If set to True, the domain registered trough the gateway service
   * @return gateway
   */
  @Nullable
  public Boolean getGateway() {
    return gateway;
  }

  public void setGateway(@Nullable Boolean gateway) {
    this.gateway = gateway;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseDomain sparseDomain = (SparseDomain) o;
    return Objects.equals(this.domainName, sparseDomain.domainName) &&
        Objects.equals(this.contacts, sparseDomain.contacts) &&
        Objects.equals(this.keyData, sparseDomain.keyData) &&
        Objects.equals(this.dsData, sparseDomain.dsData) &&
        Objects.equals(this.roid, sparseDomain.roid) &&
        Objects.equals(this.status, sparseDomain.status) &&
        Objects.equals(this.authcode, sparseDomain.authcode) &&
        Objects.equals(this.createdDate, sparseDomain.createdDate) &&
        Objects.equals(this.lastWdrpNotificationDate, sparseDomain.lastWdrpNotificationDate) &&
        Objects.equals(this.lastErrpNotificationDate, sparseDomain.lastErrpNotificationDate) &&
        Objects.equals(this.updatedDate, sparseDomain.updatedDate) &&
        Objects.equals(this.expiryDate, sparseDomain.expiryDate) &&
        Objects.equals(this.languageCode, sparseDomain.languageCode) &&
        Objects.equals(this.autoRenew, sparseDomain.autoRenew) &&
        Objects.equals(this.privacyContactId, sparseDomain.privacyContactId) &&
        Objects.equals(this.autoRenewPeriod, sparseDomain.autoRenewPeriod) &&
        Objects.equals(this.premiumCategory, sparseDomain.premiumCategory) &&
        Objects.equals(this.zone, sparseDomain.zone) &&
        Objects.equals(this.registrant, sparseDomain.registrant) &&
        Objects.equals(this.ns, sparseDomain.ns) &&
        Objects.equals(this.childHosts, sparseDomain.childHosts) &&
        Objects.equals(this.registryAccount, sparseDomain.registryAccount) &&
        Objects.equals(this.registry, sparseDomain.registry) &&
        Objects.equals(this.customer, sparseDomain.customer) &&
        Objects.equals(this.privacyProtect, sparseDomain.privacyProtect) &&
        Objects.equals(this.premium, sparseDomain.premium) &&
        Objects.equals(this.gateway, sparseDomain.gateway);
  }

  @Override
  public int hashCode() {
    return Objects.hash(domainName, contacts, keyData, dsData, roid, status, authcode, createdDate, lastWdrpNotificationDate, lastErrpNotificationDate, updatedDate, expiryDate, languageCode, autoRenew, privacyContactId, autoRenewPeriod, premiumCategory, zone, registrant, ns, childHosts, registryAccount, registry, customer, privacyProtect, premium, gateway);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseDomain {\n");
    sb.append("    domainName: ").append(toIndentedString(domainName)).append("\n");
    sb.append("    contacts: ").append(toIndentedString(contacts)).append("\n");
    sb.append("    keyData: ").append(toIndentedString(keyData)).append("\n");
    sb.append("    dsData: ").append(toIndentedString(dsData)).append("\n");
    sb.append("    roid: ").append(toIndentedString(roid)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    authcode: ").append(toIndentedString(authcode)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    lastWdrpNotificationDate: ").append(toIndentedString(lastWdrpNotificationDate)).append("\n");
    sb.append("    lastErrpNotificationDate: ").append(toIndentedString(lastErrpNotificationDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
    sb.append("    languageCode: ").append(toIndentedString(languageCode)).append("\n");
    sb.append("    autoRenew: ").append(toIndentedString(autoRenew)).append("\n");
    sb.append("    privacyContactId: ").append(toIndentedString(privacyContactId)).append("\n");
    sb.append("    autoRenewPeriod: ").append(toIndentedString(autoRenewPeriod)).append("\n");
    sb.append("    premiumCategory: ").append(toIndentedString(premiumCategory)).append("\n");
    sb.append("    zone: ").append(toIndentedString(zone)).append("\n");
    sb.append("    registrant: ").append(toIndentedString(registrant)).append("\n");
    sb.append("    ns: ").append(toIndentedString(ns)).append("\n");
    sb.append("    childHosts: ").append(toIndentedString(childHosts)).append("\n");
    sb.append("    registryAccount: ").append(toIndentedString(registryAccount)).append("\n");
    sb.append("    registry: ").append(toIndentedString(registry)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    privacyProtect: ").append(toIndentedString(privacyProtect)).append("\n");
    sb.append("    premium: ").append(toIndentedString(premium)).append("\n");
    sb.append("    gateway: ").append(toIndentedString(gateway)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("domainName", "contacts", "keyData", "dsData", "roid", "status", "authcode", "createdDate", "lastWdrpNotificationDate", "lastErrpNotificationDate", "updatedDate", "expiryDate", "languageCode", "autoRenew", "privacyContactId", "autoRenewPeriod", "premiumCategory", "zone", "registrant", "ns", "childHosts", "registryAccount", "registry", "customer", "privacyProtect", "premium", "gateway"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseDomain
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseDomain.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseDomain is not found in the empty JSON string", SparseDomain.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("domainName") != null && !jsonObj.get("domainName").isJsonNull()) && !jsonObj.get("domainName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("domainName").toString()));
      }
      if (jsonObj.get("contacts") != null && !jsonObj.get("contacts").isJsonNull()) {
        JsonArray jsonArraycontacts = jsonObj.getAsJsonArray("contacts");
        if (jsonArraycontacts != null) {
          // ensure the json data is an array
          if (!jsonObj.get("contacts").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `contacts` to be an array in the JSON string but got `%s`", jsonObj.get("contacts").toString()));
          }

          // validate the optional field `contacts` (array)
          for (int i = 0; i < jsonArraycontacts.size(); i++) {
            DomainContact.validateJsonElement(jsonArraycontacts.get(i));
          };
        }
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
            KeyData.validateJsonElement(jsonArraykeyData.get(i));
          };
        }
      }
      if (jsonObj.get("dsData") != null && !jsonObj.get("dsData").isJsonNull()) {
        JsonArray jsonArraydsData = jsonObj.getAsJsonArray("dsData");
        if (jsonArraydsData != null) {
          // ensure the json data is an array
          if (!jsonObj.get("dsData").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dsData` to be an array in the JSON string but got `%s`", jsonObj.get("dsData").toString()));
          }

          // validate the optional field `dsData` (array)
          for (int i = 0; i < jsonArraydsData.size(); i++) {
            DsData.validateJsonElement(jsonArraydsData.get(i));
          };
        }
      }
      if ((jsonObj.get("roid") != null && !jsonObj.get("roid").isJsonNull()) && !jsonObj.get("roid").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `roid` to be a primitive type in the JSON string but got `%s`", jsonObj.get("roid").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull() && !jsonObj.get("status").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `status` to be an array in the JSON string but got `%s`", jsonObj.get("status").toString()));
      }
      if ((jsonObj.get("authcode") != null && !jsonObj.get("authcode").isJsonNull()) && !jsonObj.get("authcode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `authcode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("authcode").toString()));
      }
      if ((jsonObj.get("languageCode") != null && !jsonObj.get("languageCode").isJsonNull()) && !jsonObj.get("languageCode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `languageCode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("languageCode").toString()));
      }
      if ((jsonObj.get("privacyContactId") != null && !jsonObj.get("privacyContactId").isJsonNull()) && !jsonObj.get("privacyContactId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `privacyContactId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("privacyContactId").toString()));
      }
      if ((jsonObj.get("premiumCategory") != null && !jsonObj.get("premiumCategory").isJsonNull()) && !jsonObj.get("premiumCategory").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `premiumCategory` to be a primitive type in the JSON string but got `%s`", jsonObj.get("premiumCategory").toString()));
      }
      // validate the optional field `zone`
      if (jsonObj.get("zone") != null && !jsonObj.get("zone").isJsonNull()) {
        DomainZone.validateJsonElement(jsonObj.get("zone"));
      }
      if ((jsonObj.get("registrant") != null && !jsonObj.get("registrant").isJsonNull()) && !jsonObj.get("registrant").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registrant` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registrant").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("ns") != null && !jsonObj.get("ns").isJsonNull() && !jsonObj.get("ns").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `ns` to be an array in the JSON string but got `%s`", jsonObj.get("ns").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("childHosts") != null && !jsonObj.get("childHosts").isJsonNull() && !jsonObj.get("childHosts").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `childHosts` to be an array in the JSON string but got `%s`", jsonObj.get("childHosts").toString()));
      }
      if ((jsonObj.get("registryAccount") != null && !jsonObj.get("registryAccount").isJsonNull()) && !jsonObj.get("registryAccount").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryAccount` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryAccount").toString()));
      }
      if ((jsonObj.get("registry") != null && !jsonObj.get("registry").isJsonNull()) && !jsonObj.get("registry").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registry` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registry").toString()));
      }
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseDomain.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseDomain' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseDomain> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseDomain.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseDomain>() {
           @Override
           public void write(JsonWriter out, SparseDomain value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseDomain read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

