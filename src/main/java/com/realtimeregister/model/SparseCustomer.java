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
import com.realtimeregister.model.CustomerFeature;
import com.realtimeregister.model.Gender;
import com.realtimeregister.model.PrivacyProtectSetting;
import com.realtimeregister.model.WebhookSettings;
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
 * A customer account <p>The shape a <code>fields</code> selection answers with: Customer with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full Customer and its guarantees back.
 */

public class SparseCustomer {
  static final String SERIALIZED_NAME_HANDLE = "handle";
  @SerializedName(SERIALIZED_NAME_HANDLE)
  @Nullable
  private String handle;

  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  @Nullable
  private String organization;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  static final String SERIALIZED_NAME_GENDER = "gender";
  @SerializedName(SERIALIZED_NAME_GENDER)
  @Nullable
  private Gender gender;

  static final String SERIALIZED_NAME_ADDRESS_LINE = "addressLine";
  @SerializedName(SERIALIZED_NAME_ADDRESS_LINE)
  @Nullable
  private List<String> addressLine;

  static final String SERIALIZED_NAME_POSTAL_CODE = "postalCode";
  @SerializedName(SERIALIZED_NAME_POSTAL_CODE)
  @Nullable
  private String postalCode;

  static final String SERIALIZED_NAME_CITY = "city";
  @SerializedName(SERIALIZED_NAME_CITY)
  @Nullable
  private String city;

  static final String SERIALIZED_NAME_STATE = "state";
  @SerializedName(SERIALIZED_NAME_STATE)
  @Nullable
  private String state;

  static final String SERIALIZED_NAME_COUNTRY = "country";
  @SerializedName(SERIALIZED_NAME_COUNTRY)
  @Nullable
  private String country;

  static final String SERIALIZED_NAME_EMAIL = "email";
  @SerializedName(SERIALIZED_NAME_EMAIL)
  @Nullable
  private String email;

  static final String SERIALIZED_NAME_VOICE = "voice";
  @SerializedName(SERIALIZED_NAME_VOICE)
  @Nullable
  private String voice;

  static final String SERIALIZED_NAME_FAX = "fax";
  @SerializedName(SERIALIZED_NAME_FAX)
  @Nullable
  private String fax;

  static final String SERIALIZED_NAME_VAT_NUMBER = "vatNumber";
  @SerializedName(SERIALIZED_NAME_VAT_NUMBER)
  @Nullable
  private String vatNumber;

  static final String SERIALIZED_NAME_COC = "coc";
  @SerializedName(SERIALIZED_NAME_COC)
  @Nullable
  private String coc;

  static final String SERIALIZED_NAME_ACTIVE = "active";
  @SerializedName(SERIALIZED_NAME_ACTIVE)
  @Nullable
  private Boolean active;

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  @Nullable
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_ROLES = "roles";
  @SerializedName(SERIALIZED_NAME_ROLES)
  @Nullable
  private List<String> roles;

  static final String SERIALIZED_NAME_FEATURES = "features";
  @SerializedName(SERIALIZED_NAME_FEATURES)
  @Nullable
  private Set<CustomerFeature> features;

  static final String SERIALIZED_NAME_DEFAULT_PRIVACY_PROTECT_SETTING = "defaultPrivacyProtectSetting";
  @SerializedName(SERIALIZED_NAME_DEFAULT_PRIVACY_PROTECT_SETTING)
  @Nullable
  private PrivacyProtectSetting defaultPrivacyProtectSetting;

  static final String SERIALIZED_NAME_ABUSE_CONTACT = "abuseContact";
  @SerializedName(SERIALIZED_NAME_ABUSE_CONTACT)
  @Nullable
  private String abuseContact;

  static final String SERIALIZED_NAME_DATA_PROTECTION_OFFICER = "dataProtectionOfficer";
  @SerializedName(SERIALIZED_NAME_DATA_PROTECTION_OFFICER)
  @Nullable
  private String dataProtectionOfficer;

  static final String SERIALIZED_NAME_GDPR_REPRESENTATIVE = "gdprRepresentative";
  @SerializedName(SERIALIZED_NAME_GDPR_REPRESENTATIVE)
  @Nullable
  private String gdprRepresentative;

  static final String SERIALIZED_NAME_ALLOW_INTERNAL_TRANSFER = "allowInternalTransfer";
  @SerializedName(SERIALIZED_NAME_ALLOW_INTERNAL_TRANSFER)
  @Nullable
  private Boolean allowInternalTransfer;

  static final String SERIALIZED_NAME_AUTO_ADD_CLIENT_TRANSFER_PROHIBITED = "autoAddClientTransferProhibited";
  @SerializedName(SERIALIZED_NAME_AUTO_ADD_CLIENT_TRANSFER_PROHIBITED)
  @Nullable
  private Boolean autoAddClientTransferProhibited;

  static final String SERIALIZED_NAME_PLESK_ACCOUNT = "pleskAccount";
  @SerializedName(SERIALIZED_NAME_PLESK_ACCOUNT)
  @Nullable
  private String pleskAccount;

  static final String SERIALIZED_NAME_WEBHOOK_SETTINGS = "webhookSettings";
  @SerializedName(SERIALIZED_NAME_WEBHOOK_SETTINGS)
  @Nullable
  private WebhookSettings webhookSettings;

  static final String SERIALIZED_NAME_PERMISSIONS = "permissions";
  @SerializedName(SERIALIZED_NAME_PERMISSIONS)
  @Nullable
  private Set<String> permissions;

  public SparseCustomer() {
  }

  public SparseCustomer handle(@Nullable String handle) {
    this.handle = handle;
    return this;
  }

  /**
   * The customer handle
   * @return handle
   */
  @Nullable
  public String getHandle() {
    return handle;
  }

  public void setHandle(@Nullable String handle) {
    this.handle = handle;
  }


  public SparseCustomer organization(@Nullable String organization) {
    this.organization = organization;
    return this;
  }

  /**
   * The name of the organization
   * @return organization
   */
  @Nullable
  public String getOrganization() {
    return organization;
  }

  public void setOrganization(@Nullable String organization) {
    this.organization = organization;
  }


  public SparseCustomer name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the person
   * @return name
   */
  @Nullable
  public String getName() {
    return name;
  }

  public void setName(@Nullable String name) {
    this.name = name;
  }


  public SparseCustomer gender(@Nullable Gender gender) {
    this.gender = gender;
    return this;
  }

  /**
   * The gender of the person
   * @return gender
   */
  @Nullable
  public Gender getGender() {
    return gender;
  }

  public void setGender(@Nullable Gender gender) {
    this.gender = gender;
  }


  public SparseCustomer addressLine(@Nullable List<String> addressLine) {
    this.addressLine = addressLine;
    return this;
  }

  public SparseCustomer addAddressLineItem(String addressLineItem) {
    if (this.addressLine == null) {
      this.addressLine = new ArrayList<>();
    }
    this.addressLine.add(addressLineItem);
    return this;
  }

  /**
   * The address lines
   * @return addressLine
   */
  @Nullable
  public List<String> getAddressLine() {
    return addressLine;
  }

  public void setAddressLine(@Nullable List<String> addressLine) {
    this.addressLine = addressLine;
  }


  public SparseCustomer postalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * The postal code
   * @return postalCode
   */
  @Nullable
  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
  }


  public SparseCustomer city(@Nullable String city) {
    this.city = city;
    return this;
  }

  /**
   * The city
   * @return city
   */
  @Nullable
  public String getCity() {
    return city;
  }

  public void setCity(@Nullable String city) {
    this.city = city;
  }


  public SparseCustomer state(@Nullable String state) {
    this.state = state;
    return this;
  }

  /**
   * The state or province
   * @return state
   */
  @Nullable
  public String getState() {
    return state;
  }

  public void setState(@Nullable String state) {
    this.state = state;
  }


  public SparseCustomer country(@Nullable String country) {
    this.country = country;
    return this;
  }

  /**
   * The ISO 3166-1 alpha-2 country code
   * @return country
   */
  @Nullable
  public String getCountry() {
    return country;
  }

  public void setCountry(@Nullable String country) {
    this.country = country;
  }


  public SparseCustomer email(@Nullable String email) {
    this.email = email;
    return this;
  }

  /**
   * The email address
   * @return email
   */
  @Nullable
  public String getEmail() {
    return email;
  }

  public void setEmail(@Nullable String email) {
    this.email = email;
  }


  public SparseCustomer voice(@Nullable String voice) {
    this.voice = voice;
    return this;
  }

  /**
   * The telephone number
   * @return voice
   */
  @Nullable
  public String getVoice() {
    return voice;
  }

  public void setVoice(@Nullable String voice) {
    this.voice = voice;
  }


  public SparseCustomer fax(@Nullable String fax) {
    this.fax = fax;
    return this;
  }

  /**
   * The fax number
   * @return fax
   */
  @Nullable
  public String getFax() {
    return fax;
  }

  public void setFax(@Nullable String fax) {
    this.fax = fax;
  }


  public SparseCustomer vatNumber(@Nullable String vatNumber) {
    this.vatNumber = vatNumber;
    return this;
  }

  /**
   * The VAT number
   * @return vatNumber
   */
  @Nullable
  public String getVatNumber() {
    return vatNumber;
  }

  public void setVatNumber(@Nullable String vatNumber) {
    this.vatNumber = vatNumber;
  }


  public SparseCustomer coc(@Nullable String coc) {
    this.coc = coc;
    return this;
  }

  /**
   * The chamber of commerce number
   * @return coc
   */
  @Nullable
  public String getCoc() {
    return coc;
  }

  public void setCoc(@Nullable String coc) {
    this.coc = coc;
  }


  public SparseCustomer active(@Nullable Boolean active) {
    this.active = active;
    return this;
  }

  /**
   * Whether the customer account is active
   * @return active
   */
  @Nullable
  public Boolean getActive() {
    return active;
  }

  public void setActive(@Nullable Boolean active) {
    this.active = active;
  }


  public SparseCustomer createdDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the customer was created
   * @return createdDate
   */
  @Nullable
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public SparseCustomer updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * The date the customer was last updated
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public SparseCustomer roles(@Nullable List<String> roles) {
    this.roles = roles;
    return this;
  }

  public SparseCustomer addRolesItem(String rolesItem) {
    if (this.roles == null) {
      this.roles = new ArrayList<>();
    }
    this.roles.add(rolesItem);
    return this;
  }

  /**
   * The names of the roles of the customer
   * @return roles
   */
  @Nullable
  public List<String> getRoles() {
    return roles;
  }

  public void setRoles(@Nullable List<String> roles) {
    this.roles = roles;
  }


  public SparseCustomer features(@Nullable Set<CustomerFeature> features) {
    this.features = features;
    return this;
  }

  public SparseCustomer addFeaturesItem(CustomerFeature featuresItem) {
    if (this.features == null) {
      this.features = new LinkedHashSet<>();
    }
    this.features.add(featuresItem);
    return this;
  }

  /**
   * The features enabled for the customer
   * @return features
   */
  @Nullable
  public Set<CustomerFeature> getFeatures() {
    return features;
  }

  public void setFeatures(@Nullable Set<CustomerFeature> features) {
    this.features = features;
  }


  public SparseCustomer defaultPrivacyProtectSetting(@Nullable PrivacyProtectSetting defaultPrivacyProtectSetting) {
    this.defaultPrivacyProtectSetting = defaultPrivacyProtectSetting;
    return this;
  }

  /**
   * Whether privacy protect is enabled by default on new domains
   * @return defaultPrivacyProtectSetting
   */
  @Nullable
  public PrivacyProtectSetting getDefaultPrivacyProtectSetting() {
    return defaultPrivacyProtectSetting;
  }

  public void setDefaultPrivacyProtectSetting(@Nullable PrivacyProtectSetting defaultPrivacyProtectSetting) {
    this.defaultPrivacyProtectSetting = defaultPrivacyProtectSetting;
  }


  public SparseCustomer abuseContact(@Nullable String abuseContact) {
    this.abuseContact = abuseContact;
    return this;
  }

  /**
   * The handle of the abuse contact
   * @return abuseContact
   */
  @Nullable
  public String getAbuseContact() {
    return abuseContact;
  }

  public void setAbuseContact(@Nullable String abuseContact) {
    this.abuseContact = abuseContact;
  }


  public SparseCustomer dataProtectionOfficer(@Nullable String dataProtectionOfficer) {
    this.dataProtectionOfficer = dataProtectionOfficer;
    return this;
  }

  /**
   * The handle of the data protection officer
   * @return dataProtectionOfficer
   */
  @Nullable
  public String getDataProtectionOfficer() {
    return dataProtectionOfficer;
  }

  public void setDataProtectionOfficer(@Nullable String dataProtectionOfficer) {
    this.dataProtectionOfficer = dataProtectionOfficer;
  }


  public SparseCustomer gdprRepresentative(@Nullable String gdprRepresentative) {
    this.gdprRepresentative = gdprRepresentative;
    return this;
  }

  /**
   * The handle of the GDPR representative
   * @return gdprRepresentative
   */
  @Nullable
  public String getGdprRepresentative() {
    return gdprRepresentative;
  }

  public void setGdprRepresentative(@Nullable String gdprRepresentative) {
    this.gdprRepresentative = gdprRepresentative;
  }


  public SparseCustomer allowInternalTransfer(@Nullable Boolean allowInternalTransfer) {
    this.allowInternalTransfer = allowInternalTransfer;
    return this;
  }

  /**
   * Whether a domain in this account may be transferred to another registrant within the same account
   * @return allowInternalTransfer
   */
  @Nullable
  public Boolean getAllowInternalTransfer() {
    return allowInternalTransfer;
  }

  public void setAllowInternalTransfer(@Nullable Boolean allowInternalTransfer) {
    this.allowInternalTransfer = allowInternalTransfer;
  }


  public SparseCustomer autoAddClientTransferProhibited(@Nullable Boolean autoAddClientTransferProhibited) {
    this.autoAddClientTransferProhibited = autoAddClientTransferProhibited;
    return this;
  }

  /**
   * Whether the clientTransferProhibited status is added to new registrations and transfers
   * @return autoAddClientTransferProhibited
   */
  @Nullable
  public Boolean getAutoAddClientTransferProhibited() {
    return autoAddClientTransferProhibited;
  }

  public void setAutoAddClientTransferProhibited(@Nullable Boolean autoAddClientTransferProhibited) {
    this.autoAddClientTransferProhibited = autoAddClientTransferProhibited;
  }


  public SparseCustomer pleskAccount(@Nullable String pleskAccount) {
    this.pleskAccount = pleskAccount;
    return this;
  }

  /**
   * The username or email address of the linked Plesk account
   * @return pleskAccount
   */
  @Nullable
  public String getPleskAccount() {
    return pleskAccount;
  }

  public void setPleskAccount(@Nullable String pleskAccount) {
    this.pleskAccount = pleskAccount;
  }


  public SparseCustomer webhookSettings(@Nullable WebhookSettings webhookSettings) {
    this.webhookSettings = webhookSettings;
    return this;
  }

  /**
   * The settings for webhook notifications
   * @return webhookSettings
   */
  @Nullable
  public WebhookSettings getWebhookSettings() {
    return webhookSettings;
  }

  public void setWebhookSettings(@Nullable WebhookSettings webhookSettings) {
    this.webhookSettings = webhookSettings;
  }


  public SparseCustomer permissions(@Nullable Set<String> permissions) {
    this.permissions = permissions;
    return this;
  }

  public SparseCustomer addPermissionsItem(String permissionsItem) {
    if (this.permissions == null) {
      this.permissions = new LinkedHashSet<>();
    }
    this.permissions.add(permissionsItem);
    return this;
  }

  /**
   * The names of the permissions granted by the roles of the customer
   * @return permissions
   */
  @Nullable
  public Set<String> getPermissions() {
    return permissions;
  }

  public void setPermissions(@Nullable Set<String> permissions) {
    this.permissions = permissions;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseCustomer sparseCustomer = (SparseCustomer) o;
    return Objects.equals(this.handle, sparseCustomer.handle) &&
        Objects.equals(this.organization, sparseCustomer.organization) &&
        Objects.equals(this.name, sparseCustomer.name) &&
        Objects.equals(this.gender, sparseCustomer.gender) &&
        Objects.equals(this.addressLine, sparseCustomer.addressLine) &&
        Objects.equals(this.postalCode, sparseCustomer.postalCode) &&
        Objects.equals(this.city, sparseCustomer.city) &&
        Objects.equals(this.state, sparseCustomer.state) &&
        Objects.equals(this.country, sparseCustomer.country) &&
        Objects.equals(this.email, sparseCustomer.email) &&
        Objects.equals(this.voice, sparseCustomer.voice) &&
        Objects.equals(this.fax, sparseCustomer.fax) &&
        Objects.equals(this.vatNumber, sparseCustomer.vatNumber) &&
        Objects.equals(this.coc, sparseCustomer.coc) &&
        Objects.equals(this.active, sparseCustomer.active) &&
        Objects.equals(this.createdDate, sparseCustomer.createdDate) &&
        Objects.equals(this.updatedDate, sparseCustomer.updatedDate) &&
        Objects.equals(this.roles, sparseCustomer.roles) &&
        Objects.equals(this.features, sparseCustomer.features) &&
        Objects.equals(this.defaultPrivacyProtectSetting, sparseCustomer.defaultPrivacyProtectSetting) &&
        Objects.equals(this.abuseContact, sparseCustomer.abuseContact) &&
        Objects.equals(this.dataProtectionOfficer, sparseCustomer.dataProtectionOfficer) &&
        Objects.equals(this.gdprRepresentative, sparseCustomer.gdprRepresentative) &&
        Objects.equals(this.allowInternalTransfer, sparseCustomer.allowInternalTransfer) &&
        Objects.equals(this.autoAddClientTransferProhibited, sparseCustomer.autoAddClientTransferProhibited) &&
        Objects.equals(this.pleskAccount, sparseCustomer.pleskAccount) &&
        Objects.equals(this.webhookSettings, sparseCustomer.webhookSettings) &&
        Objects.equals(this.permissions, sparseCustomer.permissions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(handle, organization, name, gender, addressLine, postalCode, city, state, country, email, voice, fax, vatNumber, coc, active, createdDate, updatedDate, roles, features, defaultPrivacyProtectSetting, abuseContact, dataProtectionOfficer, gdprRepresentative, allowInternalTransfer, autoAddClientTransferProhibited, pleskAccount, webhookSettings, permissions);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseCustomer {\n");
    sb.append("    handle: ").append(toIndentedString(handle)).append("\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
    sb.append("    addressLine: ").append(toIndentedString(addressLine)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    voice: ").append(toIndentedString(voice)).append("\n");
    sb.append("    fax: ").append(toIndentedString(fax)).append("\n");
    sb.append("    vatNumber: ").append(toIndentedString(vatNumber)).append("\n");
    sb.append("    coc: ").append(toIndentedString(coc)).append("\n");
    sb.append("    active: ").append(toIndentedString(active)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    roles: ").append(toIndentedString(roles)).append("\n");
    sb.append("    features: ").append(toIndentedString(features)).append("\n");
    sb.append("    defaultPrivacyProtectSetting: ").append(toIndentedString(defaultPrivacyProtectSetting)).append("\n");
    sb.append("    abuseContact: ").append(toIndentedString(abuseContact)).append("\n");
    sb.append("    dataProtectionOfficer: ").append(toIndentedString(dataProtectionOfficer)).append("\n");
    sb.append("    gdprRepresentative: ").append(toIndentedString(gdprRepresentative)).append("\n");
    sb.append("    allowInternalTransfer: ").append(toIndentedString(allowInternalTransfer)).append("\n");
    sb.append("    autoAddClientTransferProhibited: ").append(toIndentedString(autoAddClientTransferProhibited)).append("\n");
    sb.append("    pleskAccount: ").append(toIndentedString(pleskAccount)).append("\n");
    sb.append("    webhookSettings: ").append(toIndentedString(webhookSettings)).append("\n");
    sb.append("    permissions: ").append(toIndentedString(permissions)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("handle", "organization", "name", "gender", "addressLine", "postalCode", "city", "state", "country", "email", "voice", "fax", "vatNumber", "coc", "active", "createdDate", "updatedDate", "roles", "features", "defaultPrivacyProtectSetting", "abuseContact", "dataProtectionOfficer", "gdprRepresentative", "allowInternalTransfer", "autoAddClientTransferProhibited", "pleskAccount", "webhookSettings", "permissions"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseCustomer
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseCustomer.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseCustomer is not found in the empty JSON string", SparseCustomer.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("handle") != null && !jsonObj.get("handle").isJsonNull()) && !jsonObj.get("handle").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `handle` to be a primitive type in the JSON string but got `%s`", jsonObj.get("handle").toString()));
      }
      if ((jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) && !jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      // validate the optional field `gender`
      if (jsonObj.get("gender") != null && !jsonObj.get("gender").isJsonNull()) {
        Gender.validateJsonElement(jsonObj.get("gender"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("addressLine") != null && !jsonObj.get("addressLine").isJsonNull() && !jsonObj.get("addressLine").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `addressLine` to be an array in the JSON string but got `%s`", jsonObj.get("addressLine").toString()));
      }
      if ((jsonObj.get("postalCode") != null && !jsonObj.get("postalCode").isJsonNull()) && !jsonObj.get("postalCode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `postalCode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("postalCode").toString()));
      }
      if ((jsonObj.get("city") != null && !jsonObj.get("city").isJsonNull()) && !jsonObj.get("city").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `city` to be a primitive type in the JSON string but got `%s`", jsonObj.get("city").toString()));
      }
      if ((jsonObj.get("state") != null && !jsonObj.get("state").isJsonNull()) && !jsonObj.get("state").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `state` to be a primitive type in the JSON string but got `%s`", jsonObj.get("state").toString()));
      }
      if ((jsonObj.get("country") != null && !jsonObj.get("country").isJsonNull()) && !jsonObj.get("country").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `country` to be a primitive type in the JSON string but got `%s`", jsonObj.get("country").toString()));
      }
      if ((jsonObj.get("email") != null && !jsonObj.get("email").isJsonNull()) && !jsonObj.get("email").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `email` to be a primitive type in the JSON string but got `%s`", jsonObj.get("email").toString()));
      }
      if ((jsonObj.get("voice") != null && !jsonObj.get("voice").isJsonNull()) && !jsonObj.get("voice").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `voice` to be a primitive type in the JSON string but got `%s`", jsonObj.get("voice").toString()));
      }
      if ((jsonObj.get("fax") != null && !jsonObj.get("fax").isJsonNull()) && !jsonObj.get("fax").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fax` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fax").toString()));
      }
      if ((jsonObj.get("vatNumber") != null && !jsonObj.get("vatNumber").isJsonNull()) && !jsonObj.get("vatNumber").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `vatNumber` to be a primitive type in the JSON string but got `%s`", jsonObj.get("vatNumber").toString()));
      }
      if ((jsonObj.get("coc") != null && !jsonObj.get("coc").isJsonNull()) && !jsonObj.get("coc").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `coc` to be a primitive type in the JSON string but got `%s`", jsonObj.get("coc").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("roles") != null && !jsonObj.get("roles").isJsonNull() && !jsonObj.get("roles").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `roles` to be an array in the JSON string but got `%s`", jsonObj.get("roles").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("features") != null && !jsonObj.get("features").isJsonNull() && !jsonObj.get("features").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `features` to be an array in the JSON string but got `%s`", jsonObj.get("features").toString()));
      }
      // validate the optional field `defaultPrivacyProtectSetting`
      if (jsonObj.get("defaultPrivacyProtectSetting") != null && !jsonObj.get("defaultPrivacyProtectSetting").isJsonNull()) {
        PrivacyProtectSetting.validateJsonElement(jsonObj.get("defaultPrivacyProtectSetting"));
      }
      if ((jsonObj.get("abuseContact") != null && !jsonObj.get("abuseContact").isJsonNull()) && !jsonObj.get("abuseContact").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `abuseContact` to be a primitive type in the JSON string but got `%s`", jsonObj.get("abuseContact").toString()));
      }
      if ((jsonObj.get("dataProtectionOfficer") != null && !jsonObj.get("dataProtectionOfficer").isJsonNull()) && !jsonObj.get("dataProtectionOfficer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dataProtectionOfficer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("dataProtectionOfficer").toString()));
      }
      if ((jsonObj.get("gdprRepresentative") != null && !jsonObj.get("gdprRepresentative").isJsonNull()) && !jsonObj.get("gdprRepresentative").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `gdprRepresentative` to be a primitive type in the JSON string but got `%s`", jsonObj.get("gdprRepresentative").toString()));
      }
      if ((jsonObj.get("pleskAccount") != null && !jsonObj.get("pleskAccount").isJsonNull()) && !jsonObj.get("pleskAccount").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `pleskAccount` to be a primitive type in the JSON string but got `%s`", jsonObj.get("pleskAccount").toString()));
      }
      // validate the optional field `webhookSettings`
      if (jsonObj.get("webhookSettings") != null && !jsonObj.get("webhookSettings").isJsonNull()) {
        WebhookSettings.validateJsonElement(jsonObj.get("webhookSettings"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("permissions") != null && !jsonObj.get("permissions").isJsonNull() && !jsonObj.get("permissions").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `permissions` to be an array in the JSON string but got `%s`", jsonObj.get("permissions").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseCustomer.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseCustomer' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseCustomer> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseCustomer.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseCustomer>() {
           @Override
           public void write(JsonWriter out, SparseCustomer value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseCustomer read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

