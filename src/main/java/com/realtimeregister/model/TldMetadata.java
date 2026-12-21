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
import com.realtimeregister.model.ApprovalType;
import com.realtimeregister.model.ContactRestrictions;
import com.realtimeregister.model.DomainStatus;
import com.realtimeregister.model.DomainSyntax;
import com.realtimeregister.model.GdprCategory;
import com.realtimeregister.model.HostRestrictionsResponse;
import com.realtimeregister.model.LaunchPhase;
import com.realtimeregister.model.MetadataProperty;
import com.realtimeregister.model.NameserverRestrictions;
import com.realtimeregister.model.PremiumSupport;
import com.realtimeregister.model.RegistrantRestrictions;
import com.realtimeregister.model.RenewalOnTransfer;
import com.realtimeregister.model.TldFeature;
import com.realtimeregister.model.VerificationRequirement;
import com.realtimeregister.model.WhoisExposure;
import java.io.IOException;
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
 * The metadata for the TLD
 */

public class TldMetadata {
  static final String SERIALIZED_NAME_ADD_GRACE_PERIOD = "addGracePeriod";
  @SerializedName(SERIALIZED_NAME_ADD_GRACE_PERIOD)
  @Nullable
  private Integer addGracePeriod;

  static final String SERIALIZED_NAME_ADJUSTABLE_AUTH_CODE = "adjustableAuthCode";
  @SerializedName(SERIALIZED_NAME_ADJUSTABLE_AUTH_CODE)
  private Boolean adjustableAuthCode;

  static final String SERIALIZED_NAME_ADMIN_CONTACTS = "adminContacts";
  @SerializedName(SERIALIZED_NAME_ADMIN_CONTACTS)
  @Nullable
  private ContactRestrictions adminContacts;

  static final String SERIALIZED_NAME_ALLOWED_DNSSEC_ALGORITHMS = "allowedDnssecAlgorithms";
  @SerializedName(SERIALIZED_NAME_ALLOWED_DNSSEC_ALGORITHMS)
  @Nullable
  private List<Integer> allowedDnssecAlgorithms;

  static final String SERIALIZED_NAME_ALLOWED_DNSSEC_RECORDS = "allowedDnssecRecords";
  @SerializedName(SERIALIZED_NAME_ALLOWED_DNSSEC_RECORDS)
  @Nullable
  private Integer allowedDnssecRecords;

  static final String SERIALIZED_NAME_AUTO_RENEW_DOMAIN_PERIODS = "autoRenewDomainPeriods";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW_DOMAIN_PERIODS)
  private List<Integer> autoRenewDomainPeriods;

  static final String SERIALIZED_NAME_AUTO_RENEW_GRACE_PERIOD = "autoRenewGracePeriod";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW_GRACE_PERIOD)
  @Nullable
  private Integer autoRenewGracePeriod;

  static final String SERIALIZED_NAME_BILLING_CONTACTS = "billingContacts";
  @SerializedName(SERIALIZED_NAME_BILLING_CONTACTS)
  @Nullable
  private ContactRestrictions billingContacts;

  static final String SERIALIZED_NAME_CONTACT_PROPERTIES = "contactProperties";
  @SerializedName(SERIALIZED_NAME_CONTACT_PROPERTIES)
  @Nullable
  private List<MetadataProperty> contactProperties;

  static final String SERIALIZED_NAME_CREATE_DOMAIN_PERIODS = "createDomainPeriods";
  @SerializedName(SERIALIZED_NAME_CREATE_DOMAIN_PERIODS)
  private List<Integer> createDomainPeriods;

  static final String SERIALIZED_NAME_CREATION_REQUIRES_PRE_VALIDATION = "creationRequiresPreValidation";
  @SerializedName(SERIALIZED_NAME_CREATION_REQUIRES_PRE_VALIDATION)
  private Boolean creationRequiresPreValidation;

  static final String SERIALIZED_NAME_VERIFICATION_REQUIREMENTS = "verificationRequirements";
  @SerializedName(SERIALIZED_NAME_VERIFICATION_REQUIREMENTS)
  @Nullable
  private List<VerificationRequirement> verificationRequirements;

  static final String SERIALIZED_NAME_CUSTOM_AUTHCODE_SUPPORT = "customAuthcodeSupport";
  @SerializedName(SERIALIZED_NAME_CUSTOM_AUTHCODE_SUPPORT)
  private Boolean customAuthcodeSupport;

  static final String SERIALIZED_NAME_DOMAIN_SYNTAX = "domainSyntax";
  @SerializedName(SERIALIZED_NAME_DOMAIN_SYNTAX)
  @Nullable
  private DomainSyntax domainSyntax;

  static final String SERIALIZED_NAME_EXPIRY_DATE_OFFSET = "expiryDateOffset";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE_OFFSET)
  @Nullable
  private Integer expiryDateOffset;

  static final String SERIALIZED_NAME_NAMESERVERS = "nameservers";
  @SerializedName(SERIALIZED_NAME_NAMESERVERS)
  @Nullable
  private NameserverRestrictions nameservers;

  static final String SERIALIZED_NAME_HOSTS = "hosts";
  @SerializedName(SERIALIZED_NAME_HOSTS)
  @Nullable
  private HostRestrictionsResponse hosts;

  static final String SERIALIZED_NAME_PENDING_DELETE_PERIOD = "pendingDeletePeriod";
  @SerializedName(SERIALIZED_NAME_PENDING_DELETE_PERIOD)
  @Nullable
  private Integer pendingDeletePeriod;

  static final String SERIALIZED_NAME_POSSIBLE_CLIENT_DOMAIN_STATUSES = "possibleClientDomainStatuses";
  @SerializedName(SERIALIZED_NAME_POSSIBLE_CLIENT_DOMAIN_STATUSES)
  @Nullable
  private Set<DomainStatus> possibleClientDomainStatuses;

  static final String SERIALIZED_NAME_REDEMPTION_PERIOD = "redemptionPeriod";
  @SerializedName(SERIALIZED_NAME_REDEMPTION_PERIOD)
  @Nullable
  private Integer redemptionPeriod;

  static final String SERIALIZED_NAME_REGISTRANT = "registrant";
  @SerializedName(SERIALIZED_NAME_REGISTRANT)
  @Nullable
  private RegistrantRestrictions registrant;

  static final String SERIALIZED_NAME_RENEW_DOMAIN_PERIODS = "renewDomainPeriods";
  @SerializedName(SERIALIZED_NAME_RENEW_DOMAIN_PERIODS)
  private List<Integer> renewDomainPeriods;

  static final String SERIALIZED_NAME_RENEW_GRACE_PERIOD = "renewGracePeriod";
  @SerializedName(SERIALIZED_NAME_RENEW_GRACE_PERIOD)
  @Nullable
  private Integer renewGracePeriod;

  static final String SERIALIZED_NAME_TECH_CONTACTS = "techContacts";
  @SerializedName(SERIALIZED_NAME_TECH_CONTACTS)
  @Nullable
  private ContactRestrictions techContacts;

  static final String SERIALIZED_NAME_TRANSFER_DOMAIN_PERIODS = "transferDomainPeriods";
  @SerializedName(SERIALIZED_NAME_TRANSFER_DOMAIN_PERIODS)
  @Nullable
  private List<Integer> transferDomainPeriods;

  static final String SERIALIZED_NAME_TRANSFER_F_O_A = "transferFOA";
  @SerializedName(SERIALIZED_NAME_TRANSFER_F_O_A)
  private Boolean transferFOA;

  static final String SERIALIZED_NAME_TRANSFER_GRACE_PERIOD = "transferGracePeriod";
  @SerializedName(SERIALIZED_NAME_TRANSFER_GRACE_PERIOD)
  @Nullable
  private Integer transferGracePeriod;

  static final String SERIALIZED_NAME_TRANSFER_REQUIRES_AUTHCODE = "transferRequiresAuthcode";
  @SerializedName(SERIALIZED_NAME_TRANSFER_REQUIRES_AUTHCODE)
  private Boolean transferRequiresAuthcode;

  static final String SERIALIZED_NAME_TRANSFER_SUPPORTS_AUTHCODE = "transferSupportsAuthcode";
  @SerializedName(SERIALIZED_NAME_TRANSFER_SUPPORTS_AUTHCODE)
  private Boolean transferSupportsAuthcode;

  static final String SERIALIZED_NAME_VALIDATION_CATEGORY = "validationCategory";
  @SerializedName(SERIALIZED_NAME_VALIDATION_CATEGORY)
  @Nullable
  private String validationCategory;

  static final String SERIALIZED_NAME_ZONE_CHECK = "zoneCheck";
  @SerializedName(SERIALIZED_NAME_ZONE_CHECK)
  @Nullable
  private String zoneCheck;

  static final String SERIALIZED_NAME_FEATURES_AVAILABLE = "featuresAvailable";
  @SerializedName(SERIALIZED_NAME_FEATURES_AVAILABLE)
  private Set<TldFeature> featuresAvailable;

  static final String SERIALIZED_NAME_LAUNCH_PHASES = "launchPhases";
  @SerializedName(SERIALIZED_NAME_LAUNCH_PHASES)
  @Nullable
  private List<LaunchPhase> launchPhases;

  static final String SERIALIZED_NAME_REGISTRANT_CHANGE_APPROVAL_REQUIRED = "registrantChangeApprovalRequired";
  @SerializedName(SERIALIZED_NAME_REGISTRANT_CHANGE_APPROVAL_REQUIRED)
  private Boolean registrantChangeApprovalRequired;

  static final String SERIALIZED_NAME_REGISTRANT_CHANGE_TRANSFER_LOCK = "registrantChangeTransferLock";
  @SerializedName(SERIALIZED_NAME_REGISTRANT_CHANGE_TRANSFER_LOCK)
  private Boolean registrantChangeTransferLock;

  static final String SERIALIZED_NAME_JURISDICTION = "jurisdiction";
  @SerializedName(SERIALIZED_NAME_JURISDICTION)
  @Nullable
  private String jurisdiction;

  static final String SERIALIZED_NAME_TERMS_OF_SERVICE = "termsOfService";
  @SerializedName(SERIALIZED_NAME_TERMS_OF_SERVICE)
  @Nullable
  private String termsOfService;

  static final String SERIALIZED_NAME_PRIVACY_POLICY = "privacyPolicy";
  @SerializedName(SERIALIZED_NAME_PRIVACY_POLICY)
  @Nullable
  private String privacyPolicy;

  static final String SERIALIZED_NAME_WHOIS_EXPOSURE = "whoisExposure";
  @SerializedName(SERIALIZED_NAME_WHOIS_EXPOSURE)
  private WhoisExposure whoisExposure;

  static final String SERIALIZED_NAME_GDPR_CATEGORY = "gdprCategory";
  @SerializedName(SERIALIZED_NAME_GDPR_CATEGORY)
  private GdprCategory gdprCategory;

  static final String SERIALIZED_NAME_REGISTRATION_NOTICE = "registrationNotice";
  @SerializedName(SERIALIZED_NAME_REGISTRATION_NOTICE)
  @Nullable
  private String registrationNotice;

  static final String SERIALIZED_NAME_PREMIUM_SUPPORT = "premiumSupport";
  @SerializedName(SERIALIZED_NAME_PREMIUM_SUPPORT)
  private PremiumSupport premiumSupport;

  static final String SERIALIZED_NAME_RESTORE_INCLUDES_RENEW = "restoreIncludesRenew";
  @SerializedName(SERIALIZED_NAME_RESTORE_INCLUDES_RENEW)
  private Boolean restoreIncludesRenew;

  static final String SERIALIZED_NAME_RENEWAL_ON_TRANSFER = "renewalOnTransfer";
  @SerializedName(SERIALIZED_NAME_RENEWAL_ON_TRANSFER)
  private RenewalOnTransfer renewalOnTransfer;

  static final String SERIALIZED_NAME_ALLOW_DESIGNATED_AGENT = "allowDesignatedAgent";
  @SerializedName(SERIALIZED_NAME_ALLOW_DESIGNATED_AGENT)
  @Nullable
  private ApprovalType allowDesignatedAgent;

  static final String SERIALIZED_NAME_SEND_WDRP_NOTIFICATIONS = "sendWdrpNotifications";
  @SerializedName(SERIALIZED_NAME_SEND_WDRP_NOTIFICATIONS)
  @Nullable
  private Boolean sendWdrpNotifications;

  static final String SERIALIZED_NAME_SEND_ERRP_NOTIFICATIONS = "sendErrpNotifications";
  @SerializedName(SERIALIZED_NAME_SEND_ERRP_NOTIFICATIONS)
  @Nullable
  private Boolean sendErrpNotifications;

  static final String SERIALIZED_NAME_TRANSFER_LOCK_DAYS = "transferLockDays";
  @SerializedName(SERIALIZED_NAME_TRANSFER_LOCK_DAYS)
  @Nullable
  private Integer transferLockDays;

  public TldMetadata() {
  }

  public TldMetadata addGracePeriod(@Nullable Integer addGracePeriod) {
    this.addGracePeriod = addGracePeriod;
    return this;
  }

  /**
   * The period in days in which a domain may be deleted and a conditional refund can be claimed
   * @return addGracePeriod
   */
  @Nullable
  public Integer getAddGracePeriod() {
    return addGracePeriod;
  }

  public void setAddGracePeriod(@Nullable Integer addGracePeriod) {
    this.addGracePeriod = addGracePeriod;
  }


  public TldMetadata adjustableAuthCode(Boolean adjustableAuthCode) {
    this.adjustableAuthCode = adjustableAuthCode;
    return this;
  }

  /**
   * Whether or not the auth code can be auto regenerated
   * @return adjustableAuthCode
   */
  public Boolean getAdjustableAuthCode() {
    return adjustableAuthCode;
  }

  public void setAdjustableAuthCode(Boolean adjustableAuthCode) {
    this.adjustableAuthCode = adjustableAuthCode;
  }


  public TldMetadata adminContacts(@Nullable ContactRestrictions adminContacts) {
    this.adminContacts = adminContacts;
    return this;
  }

  /**
   * Restrictions on the admin contact
   * @return adminContacts
   */
  @Nullable
  public ContactRestrictions getAdminContacts() {
    return adminContacts;
  }

  public void setAdminContacts(@Nullable ContactRestrictions adminContacts) {
    this.adminContacts = adminContacts;
  }


  public TldMetadata allowedDnssecAlgorithms(@Nullable List<Integer> allowedDnssecAlgorithms) {
    this.allowedDnssecAlgorithms = allowedDnssecAlgorithms;
    return this;
  }

  public TldMetadata addAllowedDnssecAlgorithmsItem(Integer allowedDnssecAlgorithmsItem) {
    if (this.allowedDnssecAlgorithms == null) {
      this.allowedDnssecAlgorithms = new ArrayList<>();
    }
    this.allowedDnssecAlgorithms.add(allowedDnssecAlgorithmsItem);
    return this;
  }

  /**
   * The supported DNSSEC algorithms
   * @return allowedDnssecAlgorithms
   */
  @Nullable
  public List<Integer> getAllowedDnssecAlgorithms() {
    return allowedDnssecAlgorithms;
  }

  public void setAllowedDnssecAlgorithms(@Nullable List<Integer> allowedDnssecAlgorithms) {
    this.allowedDnssecAlgorithms = allowedDnssecAlgorithms;
  }


  public TldMetadata allowedDnssecRecords(@Nullable Integer allowedDnssecRecords) {
    this.allowedDnssecRecords = allowedDnssecRecords;
    return this;
  }

  /**
   * Maximum number of allowed DNSSEC record types
   * @return allowedDnssecRecords
   */
  @Nullable
  public Integer getAllowedDnssecRecords() {
    return allowedDnssecRecords;
  }

  public void setAllowedDnssecRecords(@Nullable Integer allowedDnssecRecords) {
    this.allowedDnssecRecords = allowedDnssecRecords;
  }


  public TldMetadata autoRenewDomainPeriods(List<Integer> autoRenewDomainPeriods) {
    this.autoRenewDomainPeriods = autoRenewDomainPeriods;
    return this;
  }

  public TldMetadata addAutoRenewDomainPeriodsItem(Integer autoRenewDomainPeriodsItem) {
    if (this.autoRenewDomainPeriods == null) {
      this.autoRenewDomainPeriods = new ArrayList<>();
    }
    this.autoRenewDomainPeriods.add(autoRenewDomainPeriodsItem);
    return this;
  }

  /**
   * List of supported periods for automatic domain renewal, in months
   * @return autoRenewDomainPeriods
   */
  public List<Integer> getAutoRenewDomainPeriods() {
    return autoRenewDomainPeriods;
  }

  public void setAutoRenewDomainPeriods(List<Integer> autoRenewDomainPeriods) {
    this.autoRenewDomainPeriods = autoRenewDomainPeriods;
  }


  public TldMetadata autoRenewGracePeriod(@Nullable Integer autoRenewGracePeriod) {
    this.autoRenewGracePeriod = autoRenewGracePeriod;
    return this;
  }

  /**
   * The period in days in which an auto renewed domain may be deleted and a conditional refund can be claimed
   * @return autoRenewGracePeriod
   */
  @Nullable
  public Integer getAutoRenewGracePeriod() {
    return autoRenewGracePeriod;
  }

  public void setAutoRenewGracePeriod(@Nullable Integer autoRenewGracePeriod) {
    this.autoRenewGracePeriod = autoRenewGracePeriod;
  }


  public TldMetadata billingContacts(@Nullable ContactRestrictions billingContacts) {
    this.billingContacts = billingContacts;
    return this;
  }

  /**
   * Restrictions on the billing contact
   * @return billingContacts
   */
  @Nullable
  public ContactRestrictions getBillingContacts() {
    return billingContacts;
  }

  public void setBillingContacts(@Nullable ContactRestrictions billingContacts) {
    this.billingContacts = billingContacts;
  }


  public TldMetadata contactProperties(@Nullable List<MetadataProperty> contactProperties) {
    this.contactProperties = contactProperties;
    return this;
  }

  public TldMetadata addContactPropertiesItem(MetadataProperty contactPropertiesItem) {
    if (this.contactProperties == null) {
      this.contactProperties = new ArrayList<>();
    }
    this.contactProperties.add(contactPropertiesItem);
    return this;
  }

  /**
   * Registry specific contact properties
   * @return contactProperties
   */
  @Nullable
  public List<MetadataProperty> getContactProperties() {
    return contactProperties;
  }

  public void setContactProperties(@Nullable List<MetadataProperty> contactProperties) {
    this.contactProperties = contactProperties;
  }


  public TldMetadata createDomainPeriods(List<Integer> createDomainPeriods) {
    this.createDomainPeriods = createDomainPeriods;
    return this;
  }

  public TldMetadata addCreateDomainPeriodsItem(Integer createDomainPeriodsItem) {
    if (this.createDomainPeriods == null) {
      this.createDomainPeriods = new ArrayList<>();
    }
    this.createDomainPeriods.add(createDomainPeriodsItem);
    return this;
  }

  /**
   * List of supported periods with domain creation, in months
   * @return createDomainPeriods
   */
  public List<Integer> getCreateDomainPeriods() {
    return createDomainPeriods;
  }

  public void setCreateDomainPeriods(List<Integer> createDomainPeriods) {
    this.createDomainPeriods = createDomainPeriods;
  }


  public TldMetadata creationRequiresPreValidation(Boolean creationRequiresPreValidation) {
    this.creationRequiresPreValidation = creationRequiresPreValidation;
    return this;
  }

  /**
   * Whether or not the domain creation is dependent on the registrant being validated
   * @return creationRequiresPreValidation
   */
  public Boolean getCreationRequiresPreValidation() {
    return creationRequiresPreValidation;
  }

  public void setCreationRequiresPreValidation(Boolean creationRequiresPreValidation) {
    this.creationRequiresPreValidation = creationRequiresPreValidation;
  }


  public TldMetadata verificationRequirements(@Nullable List<VerificationRequirement> verificationRequirements) {
    this.verificationRequirements = verificationRequirements;
    return this;
  }

  public TldMetadata addVerificationRequirementsItem(VerificationRequirement verificationRequirementsItem) {
    if (this.verificationRequirements == null) {
      this.verificationRequirements = new ArrayList<>();
    }
    this.verificationRequirements.add(verificationRequirementsItem);
    return this;
  }

  /**
   * The verification requirements for the registrant
   * @return verificationRequirements
   */
  @Nullable
  public List<VerificationRequirement> getVerificationRequirements() {
    return verificationRequirements;
  }

  public void setVerificationRequirements(@Nullable List<VerificationRequirement> verificationRequirements) {
    this.verificationRequirements = verificationRequirements;
  }


  public TldMetadata customAuthcodeSupport(Boolean customAuthcodeSupport) {
    this.customAuthcodeSupport = customAuthcodeSupport;
    return this;
  }

  /**
   * Whether or not the auth code can be customized
   * @return customAuthcodeSupport
   */
  public Boolean getCustomAuthcodeSupport() {
    return customAuthcodeSupport;
  }

  public void setCustomAuthcodeSupport(Boolean customAuthcodeSupport) {
    this.customAuthcodeSupport = customAuthcodeSupport;
  }


  public TldMetadata domainSyntax(@Nullable DomainSyntax domainSyntax) {
    this.domainSyntax = domainSyntax;
    return this;
  }

  /**
   * Syntax restrictions on the domain name
   * @return domainSyntax
   */
  @Nullable
  public DomainSyntax getDomainSyntax() {
    return domainSyntax;
  }

  public void setDomainSyntax(@Nullable DomainSyntax domainSyntax) {
    this.domainSyntax = domainSyntax;
  }


  public TldMetadata expiryDateOffset(@Nullable Integer expiryDateOffset) {
    this.expiryDateOffset = expiryDateOffset;
    return this;
  }

  /**
   * The offset for the expiry date when the automatic domain renewal is started, in seconds
   * @return expiryDateOffset
   */
  @Nullable
  public Integer getExpiryDateOffset() {
    return expiryDateOffset;
  }

  public void setExpiryDateOffset(@Nullable Integer expiryDateOffset) {
    this.expiryDateOffset = expiryDateOffset;
  }


  public TldMetadata nameservers(@Nullable NameserverRestrictions nameservers) {
    this.nameservers = nameservers;
    return this;
  }

  /**
   * Restrictions on the name servers of the domain
   * @return nameservers
   */
  @Nullable
  public NameserverRestrictions getNameservers() {
    return nameservers;
  }

  public void setNameservers(@Nullable NameserverRestrictions nameservers) {
    this.nameservers = nameservers;
  }


  public TldMetadata hosts(@Nullable HostRestrictionsResponse hosts) {
    this.hosts = hosts;
    return this;
  }

  /**
   * Restrictions on the addresses of a host
   * @return hosts
   */
  @Nullable
  public HostRestrictionsResponse getHosts() {
    return hosts;
  }

  public void setHosts(@Nullable HostRestrictionsResponse hosts) {
    this.hosts = hosts;
  }


  public TldMetadata pendingDeletePeriod(@Nullable Integer pendingDeletePeriod) {
    this.pendingDeletePeriod = pendingDeletePeriod;
    return this;
  }

  /**
   * Domain deletion confirmation awaited by the registry, in days
   * @return pendingDeletePeriod
   */
  @Nullable
  public Integer getPendingDeletePeriod() {
    return pendingDeletePeriod;
  }

  public void setPendingDeletePeriod(@Nullable Integer pendingDeletePeriod) {
    this.pendingDeletePeriod = pendingDeletePeriod;
  }


  public TldMetadata possibleClientDomainStatuses(@Nullable Set<DomainStatus> possibleClientDomainStatuses) {
    this.possibleClientDomainStatuses = possibleClientDomainStatuses;
    return this;
  }

  public TldMetadata addPossibleClientDomainStatusesItem(DomainStatus possibleClientDomainStatusesItem) {
    if (this.possibleClientDomainStatuses == null) {
      this.possibleClientDomainStatuses = new LinkedHashSet<>();
    }
    this.possibleClientDomainStatuses.add(possibleClientDomainStatusesItem);
    return this;
  }

  /**
   * Supported client domain statuses
   * @return possibleClientDomainStatuses
   */
  @Nullable
  public Set<DomainStatus> getPossibleClientDomainStatuses() {
    return possibleClientDomainStatuses;
  }

  public void setPossibleClientDomainStatuses(@Nullable Set<DomainStatus> possibleClientDomainStatuses) {
    this.possibleClientDomainStatuses = possibleClientDomainStatuses;
  }


  public TldMetadata redemptionPeriod(@Nullable Integer redemptionPeriod) {
    this.redemptionPeriod = redemptionPeriod;
    return this;
  }

  /**
   * The period in days in which a deleted domain can be restored
   * @return redemptionPeriod
   */
  @Nullable
  public Integer getRedemptionPeriod() {
    return redemptionPeriod;
  }

  public void setRedemptionPeriod(@Nullable Integer redemptionPeriod) {
    this.redemptionPeriod = redemptionPeriod;
  }


  public TldMetadata registrant(@Nullable RegistrantRestrictions registrant) {
    this.registrant = registrant;
    return this;
  }

  /**
   * Restrictions on the registrant contact
   * @return registrant
   */
  @Nullable
  public RegistrantRestrictions getRegistrant() {
    return registrant;
  }

  public void setRegistrant(@Nullable RegistrantRestrictions registrant) {
    this.registrant = registrant;
  }


  public TldMetadata renewDomainPeriods(List<Integer> renewDomainPeriods) {
    this.renewDomainPeriods = renewDomainPeriods;
    return this;
  }

  public TldMetadata addRenewDomainPeriodsItem(Integer renewDomainPeriodsItem) {
    if (this.renewDomainPeriods == null) {
      this.renewDomainPeriods = new ArrayList<>();
    }
    this.renewDomainPeriods.add(renewDomainPeriodsItem);
    return this;
  }

  /**
   * List of supported periods with domain renewal, in months
   * @return renewDomainPeriods
   */
  public List<Integer> getRenewDomainPeriods() {
    return renewDomainPeriods;
  }

  public void setRenewDomainPeriods(List<Integer> renewDomainPeriods) {
    this.renewDomainPeriods = renewDomainPeriods;
  }


  public TldMetadata renewGracePeriod(@Nullable Integer renewGracePeriod) {
    this.renewGracePeriod = renewGracePeriod;
    return this;
  }

  /**
   * The period in days in which a renewed domain may be deleted and a conditional refund can be claimed
   * @return renewGracePeriod
   */
  @Nullable
  public Integer getRenewGracePeriod() {
    return renewGracePeriod;
  }

  public void setRenewGracePeriod(@Nullable Integer renewGracePeriod) {
    this.renewGracePeriod = renewGracePeriod;
  }


  public TldMetadata techContacts(@Nullable ContactRestrictions techContacts) {
    this.techContacts = techContacts;
    return this;
  }

  /**
   * Restrictions on the tech contact
   * @return techContacts
   */
  @Nullable
  public ContactRestrictions getTechContacts() {
    return techContacts;
  }

  public void setTechContacts(@Nullable ContactRestrictions techContacts) {
    this.techContacts = techContacts;
  }


  public TldMetadata transferDomainPeriods(@Nullable List<Integer> transferDomainPeriods) {
    this.transferDomainPeriods = transferDomainPeriods;
    return this;
  }

  public TldMetadata addTransferDomainPeriodsItem(Integer transferDomainPeriodsItem) {
    if (this.transferDomainPeriods == null) {
      this.transferDomainPeriods = new ArrayList<>();
    }
    this.transferDomainPeriods.add(transferDomainPeriodsItem);
    return this;
  }

  /**
   * List of supported periods with domain transfer, in months
   * @return transferDomainPeriods
   */
  @Nullable
  public List<Integer> getTransferDomainPeriods() {
    return transferDomainPeriods;
  }

  public void setTransferDomainPeriods(@Nullable List<Integer> transferDomainPeriods) {
    this.transferDomainPeriods = transferDomainPeriods;
  }


  public TldMetadata transferFOA(Boolean transferFOA) {
    this.transferFOA = transferFOA;
    return this;
  }

  /**
   * Whether or not the transfer process requires accepting of FOA
   * @return transferFOA
   */
  public Boolean getTransferFOA() {
    return transferFOA;
  }

  public void setTransferFOA(Boolean transferFOA) {
    this.transferFOA = transferFOA;
  }


  public TldMetadata transferGracePeriod(@Nullable Integer transferGracePeriod) {
    this.transferGracePeriod = transferGracePeriod;
    return this;
  }

  /**
   * The period in days in which a transferred domain may be deleted and a conditional refund can be claimed
   * @return transferGracePeriod
   */
  @Nullable
  public Integer getTransferGracePeriod() {
    return transferGracePeriod;
  }

  public void setTransferGracePeriod(@Nullable Integer transferGracePeriod) {
    this.transferGracePeriod = transferGracePeriod;
  }


  public TldMetadata transferRequiresAuthcode(Boolean transferRequiresAuthcode) {
    this.transferRequiresAuthcode = transferRequiresAuthcode;
    return this;
  }

  /**
   * Whether or not the transfer process requires an auth code
   * @return transferRequiresAuthcode
   */
  public Boolean getTransferRequiresAuthcode() {
    return transferRequiresAuthcode;
  }

  public void setTransferRequiresAuthcode(Boolean transferRequiresAuthcode) {
    this.transferRequiresAuthcode = transferRequiresAuthcode;
  }


  public TldMetadata transferSupportsAuthcode(Boolean transferSupportsAuthcode) {
    this.transferSupportsAuthcode = transferSupportsAuthcode;
    return this;
  }

  /**
   * Whether or not the transfer process supports an auth code
   * @return transferSupportsAuthcode
   */
  public Boolean getTransferSupportsAuthcode() {
    return transferSupportsAuthcode;
  }

  public void setTransferSupportsAuthcode(Boolean transferSupportsAuthcode) {
    this.transferSupportsAuthcode = transferSupportsAuthcode;
  }


  public TldMetadata validationCategory(@Nullable String validationCategory) {
    this.validationCategory = validationCategory;
    return this;
  }

  /**
   * If validation is required, the name of the required validation category
   * @return validationCategory
   */
  @Nullable
  public String getValidationCategory() {
    return validationCategory;
  }

  public void setValidationCategory(@Nullable String validationCategory) {
    this.validationCategory = validationCategory;
  }


  public TldMetadata zoneCheck(@Nullable String zoneCheck) {
    this.zoneCheck = zoneCheck;
    return this;
  }

  /**
   * Set if a zone check is performed by the registry, contains the url to the check form at the registry
   * @return zoneCheck
   */
  @Nullable
  public String getZoneCheck() {
    return zoneCheck;
  }

  public void setZoneCheck(@Nullable String zoneCheck) {
    this.zoneCheck = zoneCheck;
  }


  public TldMetadata featuresAvailable(Set<TldFeature> featuresAvailable) {
    this.featuresAvailable = featuresAvailable;
    return this;
  }

  public TldMetadata addFeaturesAvailableItem(TldFeature featuresAvailableItem) {
    if (this.featuresAvailable == null) {
      this.featuresAvailable = new LinkedHashSet<>();
    }
    this.featuresAvailable.add(featuresAvailableItem);
    return this;
  }

  /**
   * The features available for the TLD
   * @return featuresAvailable
   */
  public Set<TldFeature> getFeaturesAvailable() {
    return featuresAvailable;
  }

  public void setFeaturesAvailable(Set<TldFeature> featuresAvailable) {
    this.featuresAvailable = featuresAvailable;
  }


  public TldMetadata launchPhases(@Nullable List<LaunchPhase> launchPhases) {
    this.launchPhases = launchPhases;
    return this;
  }

  public TldMetadata addLaunchPhasesItem(LaunchPhase launchPhasesItem) {
    if (this.launchPhases == null) {
      this.launchPhases = new ArrayList<>();
    }
    this.launchPhases.add(launchPhasesItem);
    return this;
  }

  /**
   * The launch phases available for the TLD
   * @return launchPhases
   */
  @Nullable
  public List<LaunchPhase> getLaunchPhases() {
    return launchPhases;
  }

  public void setLaunchPhases(@Nullable List<LaunchPhase> launchPhases) {
    this.launchPhases = launchPhases;
  }


  public TldMetadata registrantChangeApprovalRequired(Boolean registrantChangeApprovalRequired) {
    this.registrantChangeApprovalRequired = registrantChangeApprovalRequired;
    return this;
  }

  /**
   * Material changes to registrant data require IRTP-C approval
   * @return registrantChangeApprovalRequired
   */
  public Boolean getRegistrantChangeApprovalRequired() {
    return registrantChangeApprovalRequired;
  }

  public void setRegistrantChangeApprovalRequired(Boolean registrantChangeApprovalRequired) {
    this.registrantChangeApprovalRequired = registrantChangeApprovalRequired;
  }


  public TldMetadata registrantChangeTransferLock(Boolean registrantChangeTransferLock) {
    this.registrantChangeTransferLock = registrantChangeTransferLock;
    return this;
  }

  /**
   * The domain will be locked for transfer after registrant change
   * @return registrantChangeTransferLock
   */
  public Boolean getRegistrantChangeTransferLock() {
    return registrantChangeTransferLock;
  }

  public void setRegistrantChangeTransferLock(Boolean registrantChangeTransferLock) {
    this.registrantChangeTransferLock = registrantChangeTransferLock;
  }


  public TldMetadata jurisdiction(@Nullable String jurisdiction) {
    this.jurisdiction = jurisdiction;
    return this;
  }

  /**
   * Applicable jurisdiction for registrations
   * @return jurisdiction
   */
  @Nullable
  public String getJurisdiction() {
    return jurisdiction;
  }

  public void setJurisdiction(@Nullable String jurisdiction) {
    this.jurisdiction = jurisdiction;
  }


  public TldMetadata termsOfService(@Nullable String termsOfService) {
    this.termsOfService = termsOfService;
    return this;
  }

  /**
   * Link to registry terms of service applicable to registrations
   * @return termsOfService
   */
  @Nullable
  public String getTermsOfService() {
    return termsOfService;
  }

  public void setTermsOfService(@Nullable String termsOfService) {
    this.termsOfService = termsOfService;
  }


  public TldMetadata privacyPolicy(@Nullable String privacyPolicy) {
    this.privacyPolicy = privacyPolicy;
    return this;
  }

  /**
   * Link to registry privacy policy applicable to registrations
   * @return privacyPolicy
   */
  @Nullable
  public String getPrivacyPolicy() {
    return privacyPolicy;
  }

  public void setPrivacyPolicy(@Nullable String privacyPolicy) {
    this.privacyPolicy = privacyPolicy;
  }


  public TldMetadata whoisExposure(WhoisExposure whoisExposure) {
    this.whoisExposure = whoisExposure;
    return this;
  }

  /**
   * Indication of the data publicly exposed over whois, port 43 and web
   * @return whoisExposure
   */
  public WhoisExposure getWhoisExposure() {
    return whoisExposure;
  }

  public void setWhoisExposure(WhoisExposure whoisExposure) {
    this.whoisExposure = whoisExposure;
  }


  public TldMetadata gdprCategory(GdprCategory gdprCategory) {
    this.gdprCategory = gdprCategory;
    return this;
  }

  /**
   * Categorization specific to GDPR compliance
   * @return gdprCategory
   */
  public GdprCategory getGdprCategory() {
    return gdprCategory;
  }

  public void setGdprCategory(GdprCategory gdprCategory) {
    this.gdprCategory = gdprCategory;
  }


  public TldMetadata registrationNotice(@Nullable String registrationNotice) {
    this.registrationNotice = registrationNotice;
    return this;
  }

  /**
   * Notice that must be shown to the registrant during registration
   * @return registrationNotice
   */
  @Nullable
  public String getRegistrationNotice() {
    return registrationNotice;
  }

  public void setRegistrationNotice(@Nullable String registrationNotice) {
    this.registrationNotice = registrationNotice;
  }


  public TldMetadata premiumSupport(PremiumSupport premiumSupport) {
    this.premiumSupport = premiumSupport;
    return this;
  }

  /**
   * Type of premium support the TLD offers
   * @return premiumSupport
   */
  public PremiumSupport getPremiumSupport() {
    return premiumSupport;
  }

  public void setPremiumSupport(PremiumSupport premiumSupport) {
    this.premiumSupport = premiumSupport;
  }


  public TldMetadata restoreIncludesRenew(Boolean restoreIncludesRenew) {
    this.restoreIncludesRenew = restoreIncludesRenew;
    return this;
  }

  /**
   * Indicates if the restore fee of a domain includes the renewal fee, or this is charged separately when necessary
   * @return restoreIncludesRenew
   */
  public Boolean getRestoreIncludesRenew() {
    return restoreIncludesRenew;
  }

  public void setRestoreIncludesRenew(Boolean restoreIncludesRenew) {
    this.restoreIncludesRenew = restoreIncludesRenew;
  }


  public TldMetadata renewalOnTransfer(RenewalOnTransfer renewalOnTransfer) {
    this.renewalOnTransfer = renewalOnTransfer;
    return this;
  }

  /**
   * Indicates if a renewal is charged when a transfer is initiated
   * @return renewalOnTransfer
   */
  public RenewalOnTransfer getRenewalOnTransfer() {
    return renewalOnTransfer;
  }

  public void setRenewalOnTransfer(RenewalOnTransfer renewalOnTransfer) {
    this.renewalOnTransfer = renewalOnTransfer;
  }


  public TldMetadata allowDesignatedAgent(@Nullable ApprovalType allowDesignatedAgent) {
    this.allowDesignatedAgent = allowDesignatedAgent;
    return this;
  }

  /**
   * When registrant change requires approval, indicates the allowed designated agent type. When the type is "BOTH", you can also use only "OLD" or "NEW"
   * @return allowDesignatedAgent
   */
  @Nullable
  public ApprovalType getAllowDesignatedAgent() {
    return allowDesignatedAgent;
  }

  public void setAllowDesignatedAgent(@Nullable ApprovalType allowDesignatedAgent) {
    this.allowDesignatedAgent = allowDesignatedAgent;
  }


  public TldMetadata sendWdrpNotifications(@Nullable Boolean sendWdrpNotifications) {
    this.sendWdrpNotifications = sendWdrpNotifications;
    return this;
  }

  /**
   * Indicates whether RTR sends WDRP notification emails for this TLD
   * @return sendWdrpNotifications
   */
  @Nullable
  public Boolean getSendWdrpNotifications() {
    return sendWdrpNotifications;
  }

  public void setSendWdrpNotifications(@Nullable Boolean sendWdrpNotifications) {
    this.sendWdrpNotifications = sendWdrpNotifications;
  }


  public TldMetadata sendErrpNotifications(@Nullable Boolean sendErrpNotifications) {
    this.sendErrpNotifications = sendErrpNotifications;
    return this;
  }

  /**
   * Indicates whether RTR sends ERRP notification emails for this TLD
   * @return sendErrpNotifications
   */
  @Nullable
  public Boolean getSendErrpNotifications() {
    return sendErrpNotifications;
  }

  public void setSendErrpNotifications(@Nullable Boolean sendErrpNotifications) {
    this.sendErrpNotifications = sendErrpNotifications;
  }


  public TldMetadata transferLockDays(@Nullable Integer transferLockDays) {
    this.transferLockDays = transferLockDays;
    return this;
  }

  /**
   * How long a domain is locked after a transfer, in days
   * @return transferLockDays
   */
  @Nullable
  public Integer getTransferLockDays() {
    return transferLockDays;
  }

  public void setTransferLockDays(@Nullable Integer transferLockDays) {
    this.transferLockDays = transferLockDays;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    TldMetadata tldMetadata = (TldMetadata) o;
    return Objects.equals(this.addGracePeriod, tldMetadata.addGracePeriod) &&
        Objects.equals(this.adjustableAuthCode, tldMetadata.adjustableAuthCode) &&
        Objects.equals(this.adminContacts, tldMetadata.adminContacts) &&
        Objects.equals(this.allowedDnssecAlgorithms, tldMetadata.allowedDnssecAlgorithms) &&
        Objects.equals(this.allowedDnssecRecords, tldMetadata.allowedDnssecRecords) &&
        Objects.equals(this.autoRenewDomainPeriods, tldMetadata.autoRenewDomainPeriods) &&
        Objects.equals(this.autoRenewGracePeriod, tldMetadata.autoRenewGracePeriod) &&
        Objects.equals(this.billingContacts, tldMetadata.billingContacts) &&
        Objects.equals(this.contactProperties, tldMetadata.contactProperties) &&
        Objects.equals(this.createDomainPeriods, tldMetadata.createDomainPeriods) &&
        Objects.equals(this.creationRequiresPreValidation, tldMetadata.creationRequiresPreValidation) &&
        Objects.equals(this.verificationRequirements, tldMetadata.verificationRequirements) &&
        Objects.equals(this.customAuthcodeSupport, tldMetadata.customAuthcodeSupport) &&
        Objects.equals(this.domainSyntax, tldMetadata.domainSyntax) &&
        Objects.equals(this.expiryDateOffset, tldMetadata.expiryDateOffset) &&
        Objects.equals(this.nameservers, tldMetadata.nameservers) &&
        Objects.equals(this.hosts, tldMetadata.hosts) &&
        Objects.equals(this.pendingDeletePeriod, tldMetadata.pendingDeletePeriod) &&
        Objects.equals(this.possibleClientDomainStatuses, tldMetadata.possibleClientDomainStatuses) &&
        Objects.equals(this.redemptionPeriod, tldMetadata.redemptionPeriod) &&
        Objects.equals(this.registrant, tldMetadata.registrant) &&
        Objects.equals(this.renewDomainPeriods, tldMetadata.renewDomainPeriods) &&
        Objects.equals(this.renewGracePeriod, tldMetadata.renewGracePeriod) &&
        Objects.equals(this.techContacts, tldMetadata.techContacts) &&
        Objects.equals(this.transferDomainPeriods, tldMetadata.transferDomainPeriods) &&
        Objects.equals(this.transferFOA, tldMetadata.transferFOA) &&
        Objects.equals(this.transferGracePeriod, tldMetadata.transferGracePeriod) &&
        Objects.equals(this.transferRequiresAuthcode, tldMetadata.transferRequiresAuthcode) &&
        Objects.equals(this.transferSupportsAuthcode, tldMetadata.transferSupportsAuthcode) &&
        Objects.equals(this.validationCategory, tldMetadata.validationCategory) &&
        Objects.equals(this.zoneCheck, tldMetadata.zoneCheck) &&
        Objects.equals(this.featuresAvailable, tldMetadata.featuresAvailable) &&
        Objects.equals(this.launchPhases, tldMetadata.launchPhases) &&
        Objects.equals(this.registrantChangeApprovalRequired, tldMetadata.registrantChangeApprovalRequired) &&
        Objects.equals(this.registrantChangeTransferLock, tldMetadata.registrantChangeTransferLock) &&
        Objects.equals(this.jurisdiction, tldMetadata.jurisdiction) &&
        Objects.equals(this.termsOfService, tldMetadata.termsOfService) &&
        Objects.equals(this.privacyPolicy, tldMetadata.privacyPolicy) &&
        Objects.equals(this.whoisExposure, tldMetadata.whoisExposure) &&
        Objects.equals(this.gdprCategory, tldMetadata.gdprCategory) &&
        Objects.equals(this.registrationNotice, tldMetadata.registrationNotice) &&
        Objects.equals(this.premiumSupport, tldMetadata.premiumSupport) &&
        Objects.equals(this.restoreIncludesRenew, tldMetadata.restoreIncludesRenew) &&
        Objects.equals(this.renewalOnTransfer, tldMetadata.renewalOnTransfer) &&
        Objects.equals(this.allowDesignatedAgent, tldMetadata.allowDesignatedAgent) &&
        Objects.equals(this.sendWdrpNotifications, tldMetadata.sendWdrpNotifications) &&
        Objects.equals(this.sendErrpNotifications, tldMetadata.sendErrpNotifications) &&
        Objects.equals(this.transferLockDays, tldMetadata.transferLockDays);
  }

  @Override
  public int hashCode() {
    return Objects.hash(addGracePeriod, adjustableAuthCode, adminContacts, allowedDnssecAlgorithms, allowedDnssecRecords, autoRenewDomainPeriods, autoRenewGracePeriod, billingContacts, contactProperties, createDomainPeriods, creationRequiresPreValidation, verificationRequirements, customAuthcodeSupport, domainSyntax, expiryDateOffset, nameservers, hosts, pendingDeletePeriod, possibleClientDomainStatuses, redemptionPeriod, registrant, renewDomainPeriods, renewGracePeriod, techContacts, transferDomainPeriods, transferFOA, transferGracePeriod, transferRequiresAuthcode, transferSupportsAuthcode, validationCategory, zoneCheck, featuresAvailable, launchPhases, registrantChangeApprovalRequired, registrantChangeTransferLock, jurisdiction, termsOfService, privacyPolicy, whoisExposure, gdprCategory, registrationNotice, premiumSupport, restoreIncludesRenew, renewalOnTransfer, allowDesignatedAgent, sendWdrpNotifications, sendErrpNotifications, transferLockDays);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class TldMetadata {\n");
    sb.append("    addGracePeriod: ").append(toIndentedString(addGracePeriod)).append("\n");
    sb.append("    adjustableAuthCode: ").append(toIndentedString(adjustableAuthCode)).append("\n");
    sb.append("    adminContacts: ").append(toIndentedString(adminContacts)).append("\n");
    sb.append("    allowedDnssecAlgorithms: ").append(toIndentedString(allowedDnssecAlgorithms)).append("\n");
    sb.append("    allowedDnssecRecords: ").append(toIndentedString(allowedDnssecRecords)).append("\n");
    sb.append("    autoRenewDomainPeriods: ").append(toIndentedString(autoRenewDomainPeriods)).append("\n");
    sb.append("    autoRenewGracePeriod: ").append(toIndentedString(autoRenewGracePeriod)).append("\n");
    sb.append("    billingContacts: ").append(toIndentedString(billingContacts)).append("\n");
    sb.append("    contactProperties: ").append(toIndentedString(contactProperties)).append("\n");
    sb.append("    createDomainPeriods: ").append(toIndentedString(createDomainPeriods)).append("\n");
    sb.append("    creationRequiresPreValidation: ").append(toIndentedString(creationRequiresPreValidation)).append("\n");
    sb.append("    verificationRequirements: ").append(toIndentedString(verificationRequirements)).append("\n");
    sb.append("    customAuthcodeSupport: ").append(toIndentedString(customAuthcodeSupport)).append("\n");
    sb.append("    domainSyntax: ").append(toIndentedString(domainSyntax)).append("\n");
    sb.append("    expiryDateOffset: ").append(toIndentedString(expiryDateOffset)).append("\n");
    sb.append("    nameservers: ").append(toIndentedString(nameservers)).append("\n");
    sb.append("    hosts: ").append(toIndentedString(hosts)).append("\n");
    sb.append("    pendingDeletePeriod: ").append(toIndentedString(pendingDeletePeriod)).append("\n");
    sb.append("    possibleClientDomainStatuses: ").append(toIndentedString(possibleClientDomainStatuses)).append("\n");
    sb.append("    redemptionPeriod: ").append(toIndentedString(redemptionPeriod)).append("\n");
    sb.append("    registrant: ").append(toIndentedString(registrant)).append("\n");
    sb.append("    renewDomainPeriods: ").append(toIndentedString(renewDomainPeriods)).append("\n");
    sb.append("    renewGracePeriod: ").append(toIndentedString(renewGracePeriod)).append("\n");
    sb.append("    techContacts: ").append(toIndentedString(techContacts)).append("\n");
    sb.append("    transferDomainPeriods: ").append(toIndentedString(transferDomainPeriods)).append("\n");
    sb.append("    transferFOA: ").append(toIndentedString(transferFOA)).append("\n");
    sb.append("    transferGracePeriod: ").append(toIndentedString(transferGracePeriod)).append("\n");
    sb.append("    transferRequiresAuthcode: ").append(toIndentedString(transferRequiresAuthcode)).append("\n");
    sb.append("    transferSupportsAuthcode: ").append(toIndentedString(transferSupportsAuthcode)).append("\n");
    sb.append("    validationCategory: ").append(toIndentedString(validationCategory)).append("\n");
    sb.append("    zoneCheck: ").append(toIndentedString(zoneCheck)).append("\n");
    sb.append("    featuresAvailable: ").append(toIndentedString(featuresAvailable)).append("\n");
    sb.append("    launchPhases: ").append(toIndentedString(launchPhases)).append("\n");
    sb.append("    registrantChangeApprovalRequired: ").append(toIndentedString(registrantChangeApprovalRequired)).append("\n");
    sb.append("    registrantChangeTransferLock: ").append(toIndentedString(registrantChangeTransferLock)).append("\n");
    sb.append("    jurisdiction: ").append(toIndentedString(jurisdiction)).append("\n");
    sb.append("    termsOfService: ").append(toIndentedString(termsOfService)).append("\n");
    sb.append("    privacyPolicy: ").append(toIndentedString(privacyPolicy)).append("\n");
    sb.append("    whoisExposure: ").append(toIndentedString(whoisExposure)).append("\n");
    sb.append("    gdprCategory: ").append(toIndentedString(gdprCategory)).append("\n");
    sb.append("    registrationNotice: ").append(toIndentedString(registrationNotice)).append("\n");
    sb.append("    premiumSupport: ").append(toIndentedString(premiumSupport)).append("\n");
    sb.append("    restoreIncludesRenew: ").append(toIndentedString(restoreIncludesRenew)).append("\n");
    sb.append("    renewalOnTransfer: ").append(toIndentedString(renewalOnTransfer)).append("\n");
    sb.append("    allowDesignatedAgent: ").append(toIndentedString(allowDesignatedAgent)).append("\n");
    sb.append("    sendWdrpNotifications: ").append(toIndentedString(sendWdrpNotifications)).append("\n");
    sb.append("    sendErrpNotifications: ").append(toIndentedString(sendErrpNotifications)).append("\n");
    sb.append("    transferLockDays: ").append(toIndentedString(transferLockDays)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("addGracePeriod", "adjustableAuthCode", "adminContacts", "allowedDnssecAlgorithms", "allowedDnssecRecords", "autoRenewDomainPeriods", "autoRenewGracePeriod", "billingContacts", "contactProperties", "createDomainPeriods", "creationRequiresPreValidation", "verificationRequirements", "customAuthcodeSupport", "domainSyntax", "expiryDateOffset", "nameservers", "hosts", "pendingDeletePeriod", "possibleClientDomainStatuses", "redemptionPeriod", "registrant", "renewDomainPeriods", "renewGracePeriod", "techContacts", "transferDomainPeriods", "transferFOA", "transferGracePeriod", "transferRequiresAuthcode", "transferSupportsAuthcode", "validationCategory", "zoneCheck", "featuresAvailable", "launchPhases", "registrantChangeApprovalRequired", "registrantChangeTransferLock", "jurisdiction", "termsOfService", "privacyPolicy", "whoisExposure", "gdprCategory", "registrationNotice", "premiumSupport", "restoreIncludesRenew", "renewalOnTransfer", "allowDesignatedAgent", "sendWdrpNotifications", "sendErrpNotifications", "transferLockDays"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("adjustableAuthCode", "autoRenewDomainPeriods", "createDomainPeriods", "creationRequiresPreValidation", "customAuthcodeSupport", "renewDomainPeriods", "transferFOA", "transferRequiresAuthcode", "transferSupportsAuthcode", "featuresAvailable", "registrantChangeApprovalRequired", "registrantChangeTransferLock", "whoisExposure", "gdprCategory", "premiumSupport", "restoreIncludesRenew", "renewalOnTransfer"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to TldMetadata
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!TldMetadata.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in TldMetadata is not found in the empty JSON string", TldMetadata.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : TldMetadata.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `adminContacts`
      if (jsonObj.get("adminContacts") != null && !jsonObj.get("adminContacts").isJsonNull()) {
        ContactRestrictions.validateJsonElement(jsonObj.get("adminContacts"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("allowedDnssecAlgorithms") != null && !jsonObj.get("allowedDnssecAlgorithms").isJsonNull() && !jsonObj.get("allowedDnssecAlgorithms").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `allowedDnssecAlgorithms` to be an array in the JSON string but got `%s`", jsonObj.get("allowedDnssecAlgorithms").toString()));
      }
      // ensure the required json array is present
      if (jsonObj.get("autoRenewDomainPeriods") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("autoRenewDomainPeriods").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `autoRenewDomainPeriods` to be an array in the JSON string but got `%s`", jsonObj.get("autoRenewDomainPeriods").toString()));
      }
      // validate the optional field `billingContacts`
      if (jsonObj.get("billingContacts") != null && !jsonObj.get("billingContacts").isJsonNull()) {
        ContactRestrictions.validateJsonElement(jsonObj.get("billingContacts"));
      }
      if (jsonObj.get("contactProperties") != null && !jsonObj.get("contactProperties").isJsonNull()) {
        JsonArray jsonArraycontactProperties = jsonObj.getAsJsonArray("contactProperties");
        if (jsonArraycontactProperties != null) {
          // ensure the json data is an array
          if (!jsonObj.get("contactProperties").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `contactProperties` to be an array in the JSON string but got `%s`", jsonObj.get("contactProperties").toString()));
          }

          // validate the optional field `contactProperties` (array)
          for (int i = 0; i < jsonArraycontactProperties.size(); i++) {
            MetadataProperty.validateJsonElement(jsonArraycontactProperties.get(i));
          };
        }
      }
      // ensure the required json array is present
      if (jsonObj.get("createDomainPeriods") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("createDomainPeriods").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `createDomainPeriods` to be an array in the JSON string but got `%s`", jsonObj.get("createDomainPeriods").toString()));
      }
      if (jsonObj.get("verificationRequirements") != null && !jsonObj.get("verificationRequirements").isJsonNull()) {
        JsonArray jsonArrayverificationRequirements = jsonObj.getAsJsonArray("verificationRequirements");
        if (jsonArrayverificationRequirements != null) {
          // ensure the json data is an array
          if (!jsonObj.get("verificationRequirements").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `verificationRequirements` to be an array in the JSON string but got `%s`", jsonObj.get("verificationRequirements").toString()));
          }

          // validate the optional field `verificationRequirements` (array)
          for (int i = 0; i < jsonArrayverificationRequirements.size(); i++) {
            VerificationRequirement.validateJsonElement(jsonArrayverificationRequirements.get(i));
          };
        }
      }
      // validate the optional field `domainSyntax`
      if (jsonObj.get("domainSyntax") != null && !jsonObj.get("domainSyntax").isJsonNull()) {
        DomainSyntax.validateJsonElement(jsonObj.get("domainSyntax"));
      }
      // validate the optional field `nameservers`
      if (jsonObj.get("nameservers") != null && !jsonObj.get("nameservers").isJsonNull()) {
        NameserverRestrictions.validateJsonElement(jsonObj.get("nameservers"));
      }
      // validate the optional field `hosts`
      if (jsonObj.get("hosts") != null && !jsonObj.get("hosts").isJsonNull()) {
        HostRestrictionsResponse.validateJsonElement(jsonObj.get("hosts"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("possibleClientDomainStatuses") != null && !jsonObj.get("possibleClientDomainStatuses").isJsonNull() && !jsonObj.get("possibleClientDomainStatuses").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `possibleClientDomainStatuses` to be an array in the JSON string but got `%s`", jsonObj.get("possibleClientDomainStatuses").toString()));
      }
      // validate the optional field `registrant`
      if (jsonObj.get("registrant") != null && !jsonObj.get("registrant").isJsonNull()) {
        RegistrantRestrictions.validateJsonElement(jsonObj.get("registrant"));
      }
      // ensure the required json array is present
      if (jsonObj.get("renewDomainPeriods") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("renewDomainPeriods").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `renewDomainPeriods` to be an array in the JSON string but got `%s`", jsonObj.get("renewDomainPeriods").toString()));
      }
      // validate the optional field `techContacts`
      if (jsonObj.get("techContacts") != null && !jsonObj.get("techContacts").isJsonNull()) {
        ContactRestrictions.validateJsonElement(jsonObj.get("techContacts"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("transferDomainPeriods") != null && !jsonObj.get("transferDomainPeriods").isJsonNull() && !jsonObj.get("transferDomainPeriods").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `transferDomainPeriods` to be an array in the JSON string but got `%s`", jsonObj.get("transferDomainPeriods").toString()));
      }
      if ((jsonObj.get("validationCategory") != null && !jsonObj.get("validationCategory").isJsonNull()) && !jsonObj.get("validationCategory").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `validationCategory` to be a primitive type in the JSON string but got `%s`", jsonObj.get("validationCategory").toString()));
      }
      if ((jsonObj.get("zoneCheck") != null && !jsonObj.get("zoneCheck").isJsonNull()) && !jsonObj.get("zoneCheck").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `zoneCheck` to be a primitive type in the JSON string but got `%s`", jsonObj.get("zoneCheck").toString()));
      }
      // ensure the required json array is present
      if (jsonObj.get("featuresAvailable") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("featuresAvailable").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `featuresAvailable` to be an array in the JSON string but got `%s`", jsonObj.get("featuresAvailable").toString()));
      }
      if (jsonObj.get("launchPhases") != null && !jsonObj.get("launchPhases").isJsonNull()) {
        JsonArray jsonArraylaunchPhases = jsonObj.getAsJsonArray("launchPhases");
        if (jsonArraylaunchPhases != null) {
          // ensure the json data is an array
          if (!jsonObj.get("launchPhases").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `launchPhases` to be an array in the JSON string but got `%s`", jsonObj.get("launchPhases").toString()));
          }

          // validate the optional field `launchPhases` (array)
          for (int i = 0; i < jsonArraylaunchPhases.size(); i++) {
            LaunchPhase.validateJsonElement(jsonArraylaunchPhases.get(i));
          };
        }
      }
      if ((jsonObj.get("jurisdiction") != null && !jsonObj.get("jurisdiction").isJsonNull()) && !jsonObj.get("jurisdiction").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `jurisdiction` to be a primitive type in the JSON string but got `%s`", jsonObj.get("jurisdiction").toString()));
      }
      if ((jsonObj.get("termsOfService") != null && !jsonObj.get("termsOfService").isJsonNull()) && !jsonObj.get("termsOfService").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `termsOfService` to be a primitive type in the JSON string but got `%s`", jsonObj.get("termsOfService").toString()));
      }
      if ((jsonObj.get("privacyPolicy") != null && !jsonObj.get("privacyPolicy").isJsonNull()) && !jsonObj.get("privacyPolicy").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `privacyPolicy` to be a primitive type in the JSON string but got `%s`", jsonObj.get("privacyPolicy").toString()));
      }
      // validate the required field `whoisExposure`
      WhoisExposure.validateJsonElement(jsonObj.get("whoisExposure"));
      // validate the required field `gdprCategory`
      GdprCategory.validateJsonElement(jsonObj.get("gdprCategory"));
      if ((jsonObj.get("registrationNotice") != null && !jsonObj.get("registrationNotice").isJsonNull()) && !jsonObj.get("registrationNotice").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registrationNotice` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registrationNotice").toString()));
      }
      // validate the required field `premiumSupport`
      PremiumSupport.validateJsonElement(jsonObj.get("premiumSupport"));
      // validate the required field `renewalOnTransfer`
      RenewalOnTransfer.validateJsonElement(jsonObj.get("renewalOnTransfer"));
      // validate the optional field `allowDesignatedAgent`
      if (jsonObj.get("allowDesignatedAgent") != null && !jsonObj.get("allowDesignatedAgent").isJsonNull()) {
        ApprovalType.validateJsonElement(jsonObj.get("allowDesignatedAgent"));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!TldMetadata.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'TldMetadata' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<TldMetadata> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(TldMetadata.class));

       return (TypeAdapter<T>) new TypeAdapter<TldMetadata>() {
           @Override
           public void write(JsonWriter out, TldMetadata value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public TldMetadata read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

