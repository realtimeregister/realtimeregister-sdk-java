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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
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
 * The command of a customer update process.
 */

public class UpdateCustomerCommand {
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

  static final String SERIALIZED_NAME_ROLES = "roles";
  @SerializedName(SERIALIZED_NAME_ROLES)
  @Nullable
  private Set<String> roles;

  static final String SERIALIZED_NAME_COC = "coc";
  @SerializedName(SERIALIZED_NAME_COC)
  @Nullable
  private String coc;

  static final String SERIALIZED_NAME_FEATURES = "features";
  @SerializedName(SERIALIZED_NAME_FEATURES)
  @Nullable
  private Set<CustomerFeature> features;

  static final String SERIALIZED_NAME_PROPERTIES = "properties";
  @SerializedName(SERIALIZED_NAME_PROPERTIES)
  @Nullable
  private Map<String, String> properties;

  static final String SERIALIZED_NAME_SEND_ERRP_NOTIFICATIONS = "sendErrpNotifications";
  @SerializedName(SERIALIZED_NAME_SEND_ERRP_NOTIFICATIONS)
  @Nullable
  private Boolean sendErrpNotifications;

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

  static final String SERIALIZED_NAME_CONCURRENCY_LIMIT = "concurrencyLimit";
  @SerializedName(SERIALIZED_NAME_CONCURRENCY_LIMIT)
  @Nullable
  private Integer concurrencyLimit;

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

  public UpdateCustomerCommand() {
  }

  public UpdateCustomerCommand organization(@Nullable String organization) {
    this.organization = organization;
    return this;
  }

  /**
   * Get organization
   * @return organization
   */
  @Nullable
  public String getOrganization() {
    return organization;
  }

  public void setOrganization(@Nullable String organization) {
    this.organization = organization;
  }


  public UpdateCustomerCommand name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  @Nullable
  public String getName() {
    return name;
  }

  public void setName(@Nullable String name) {
    this.name = name;
  }


  public UpdateCustomerCommand gender(@Nullable Gender gender) {
    this.gender = gender;
    return this;
  }

  /**
   * Get gender
   * @return gender
   */
  @Nullable
  public Gender getGender() {
    return gender;
  }

  public void setGender(@Nullable Gender gender) {
    this.gender = gender;
  }


  public UpdateCustomerCommand addressLine(@Nullable List<String> addressLine) {
    this.addressLine = addressLine;
    return this;
  }

  public UpdateCustomerCommand addAddressLineItem(String addressLineItem) {
    if (this.addressLine == null) {
      this.addressLine = new ArrayList<>();
    }
    this.addressLine.add(addressLineItem);
    return this;
  }

  /**
   * Get addressLine
   * @return addressLine
   */
  @Nullable
  public List<String> getAddressLine() {
    return addressLine;
  }

  public void setAddressLine(@Nullable List<String> addressLine) {
    this.addressLine = addressLine;
  }


  public UpdateCustomerCommand postalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * Get postalCode
   * @return postalCode
   */
  @Nullable
  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
  }


  public UpdateCustomerCommand city(@Nullable String city) {
    this.city = city;
    return this;
  }

  /**
   * Get city
   * @return city
   */
  @Nullable
  public String getCity() {
    return city;
  }

  public void setCity(@Nullable String city) {
    this.city = city;
  }


  public UpdateCustomerCommand state(@Nullable String state) {
    this.state = state;
    return this;
  }

  /**
   * Get state
   * @return state
   */
  @Nullable
  public String getState() {
    return state;
  }

  public void setState(@Nullable String state) {
    this.state = state;
  }


  public UpdateCustomerCommand country(@Nullable String country) {
    this.country = country;
    return this;
  }

  /**
   * Get country
   * @return country
   */
  @Nullable
  public String getCountry() {
    return country;
  }

  public void setCountry(@Nullable String country) {
    this.country = country;
  }


  public UpdateCustomerCommand email(@Nullable String email) {
    this.email = email;
    return this;
  }

  /**
   * Get email
   * @return email
   */
  @Nullable
  public String getEmail() {
    return email;
  }

  public void setEmail(@Nullable String email) {
    this.email = email;
  }


  public UpdateCustomerCommand voice(@Nullable String voice) {
    this.voice = voice;
    return this;
  }

  /**
   * Get voice
   * @return voice
   */
  @Nullable
  public String getVoice() {
    return voice;
  }

  public void setVoice(@Nullable String voice) {
    this.voice = voice;
  }


  public UpdateCustomerCommand fax(@Nullable String fax) {
    this.fax = fax;
    return this;
  }

  /**
   * Get fax
   * @return fax
   */
  @Nullable
  public String getFax() {
    return fax;
  }

  public void setFax(@Nullable String fax) {
    this.fax = fax;
  }


  public UpdateCustomerCommand vatNumber(@Nullable String vatNumber) {
    this.vatNumber = vatNumber;
    return this;
  }

  /**
   * Get vatNumber
   * @return vatNumber
   */
  @Nullable
  public String getVatNumber() {
    return vatNumber;
  }

  public void setVatNumber(@Nullable String vatNumber) {
    this.vatNumber = vatNumber;
  }


  public UpdateCustomerCommand roles(@Nullable Set<String> roles) {
    this.roles = roles;
    return this;
  }

  public UpdateCustomerCommand addRolesItem(String rolesItem) {
    if (this.roles == null) {
      this.roles = new LinkedHashSet<>();
    }
    this.roles.add(rolesItem);
    return this;
  }

  /**
   * Get roles
   * @return roles
   */
  @Nullable
  public Set<String> getRoles() {
    return roles;
  }

  public void setRoles(@Nullable Set<String> roles) {
    this.roles = roles;
  }


  public UpdateCustomerCommand coc(@Nullable String coc) {
    this.coc = coc;
    return this;
  }

  /**
   * Get coc
   * @return coc
   */
  @Nullable
  public String getCoc() {
    return coc;
  }

  public void setCoc(@Nullable String coc) {
    this.coc = coc;
  }


  public UpdateCustomerCommand features(@Nullable Set<CustomerFeature> features) {
    this.features = features;
    return this;
  }

  public UpdateCustomerCommand addFeaturesItem(CustomerFeature featuresItem) {
    if (this.features == null) {
      this.features = new LinkedHashSet<>();
    }
    this.features.add(featuresItem);
    return this;
  }

  /**
   * Get features
   * @return features
   */
  @Nullable
  public Set<CustomerFeature> getFeatures() {
    return features;
  }

  public void setFeatures(@Nullable Set<CustomerFeature> features) {
    this.features = features;
  }


  public UpdateCustomerCommand properties(@Nullable Map<String, String> properties) {
    this.properties = properties;
    return this;
  }

  public UpdateCustomerCommand putPropertiesItem(String key, String propertiesItem) {
    if (this.properties == null) {
      this.properties = new HashMap<>();
    }
    this.properties.put(key, propertiesItem);
    return this;
  }

  /**
   * Get properties
   * @return properties
   */
  @Nullable
  public Map<String, String> getProperties() {
    return properties;
  }

  public void setProperties(@Nullable Map<String, String> properties) {
    this.properties = properties;
  }


  public UpdateCustomerCommand sendErrpNotifications(@Nullable Boolean sendErrpNotifications) {
    this.sendErrpNotifications = sendErrpNotifications;
    return this;
  }

  /**
   * Get sendErrpNotifications
   * @return sendErrpNotifications
   */
  @Nullable
  public Boolean getSendErrpNotifications() {
    return sendErrpNotifications;
  }

  public void setSendErrpNotifications(@Nullable Boolean sendErrpNotifications) {
    this.sendErrpNotifications = sendErrpNotifications;
  }


  public UpdateCustomerCommand defaultPrivacyProtectSetting(@Nullable PrivacyProtectSetting defaultPrivacyProtectSetting) {
    this.defaultPrivacyProtectSetting = defaultPrivacyProtectSetting;
    return this;
  }

  /**
   * Get defaultPrivacyProtectSetting
   * @return defaultPrivacyProtectSetting
   */
  @Nullable
  public PrivacyProtectSetting getDefaultPrivacyProtectSetting() {
    return defaultPrivacyProtectSetting;
  }

  public void setDefaultPrivacyProtectSetting(@Nullable PrivacyProtectSetting defaultPrivacyProtectSetting) {
    this.defaultPrivacyProtectSetting = defaultPrivacyProtectSetting;
  }


  public UpdateCustomerCommand abuseContact(@Nullable String abuseContact) {
    this.abuseContact = abuseContact;
    return this;
  }

  /**
   * Get abuseContact
   * @return abuseContact
   */
  @Nullable
  public String getAbuseContact() {
    return abuseContact;
  }

  public void setAbuseContact(@Nullable String abuseContact) {
    this.abuseContact = abuseContact;
  }


  public UpdateCustomerCommand dataProtectionOfficer(@Nullable String dataProtectionOfficer) {
    this.dataProtectionOfficer = dataProtectionOfficer;
    return this;
  }

  /**
   * Get dataProtectionOfficer
   * @return dataProtectionOfficer
   */
  @Nullable
  public String getDataProtectionOfficer() {
    return dataProtectionOfficer;
  }

  public void setDataProtectionOfficer(@Nullable String dataProtectionOfficer) {
    this.dataProtectionOfficer = dataProtectionOfficer;
  }


  public UpdateCustomerCommand gdprRepresentative(@Nullable String gdprRepresentative) {
    this.gdprRepresentative = gdprRepresentative;
    return this;
  }

  /**
   * Get gdprRepresentative
   * @return gdprRepresentative
   */
  @Nullable
  public String getGdprRepresentative() {
    return gdprRepresentative;
  }

  public void setGdprRepresentative(@Nullable String gdprRepresentative) {
    this.gdprRepresentative = gdprRepresentative;
  }


  public UpdateCustomerCommand concurrencyLimit(@Nullable Integer concurrencyLimit) {
    this.concurrencyLimit = concurrencyLimit;
    return this;
  }

  /**
   * Get concurrencyLimit
   * minimum: 1
   * @return concurrencyLimit
   */
  @Nullable
  public Integer getConcurrencyLimit() {
    return concurrencyLimit;
  }

  public void setConcurrencyLimit(@Nullable Integer concurrencyLimit) {
    this.concurrencyLimit = concurrencyLimit;
  }


  public UpdateCustomerCommand allowInternalTransfer(@Nullable Boolean allowInternalTransfer) {
    this.allowInternalTransfer = allowInternalTransfer;
    return this;
  }

  /**
   * Get allowInternalTransfer
   * @return allowInternalTransfer
   */
  @Nullable
  public Boolean getAllowInternalTransfer() {
    return allowInternalTransfer;
  }

  public void setAllowInternalTransfer(@Nullable Boolean allowInternalTransfer) {
    this.allowInternalTransfer = allowInternalTransfer;
  }


  public UpdateCustomerCommand autoAddClientTransferProhibited(@Nullable Boolean autoAddClientTransferProhibited) {
    this.autoAddClientTransferProhibited = autoAddClientTransferProhibited;
    return this;
  }

  /**
   * Get autoAddClientTransferProhibited
   * @return autoAddClientTransferProhibited
   */
  @Nullable
  public Boolean getAutoAddClientTransferProhibited() {
    return autoAddClientTransferProhibited;
  }

  public void setAutoAddClientTransferProhibited(@Nullable Boolean autoAddClientTransferProhibited) {
    this.autoAddClientTransferProhibited = autoAddClientTransferProhibited;
  }


  public UpdateCustomerCommand pleskAccount(@Nullable String pleskAccount) {
    this.pleskAccount = pleskAccount;
    return this;
  }

  /**
   * Get pleskAccount
   * @return pleskAccount
   */
  @Nullable
  public String getPleskAccount() {
    return pleskAccount;
  }

  public void setPleskAccount(@Nullable String pleskAccount) {
    this.pleskAccount = pleskAccount;
  }


  public UpdateCustomerCommand webhookSettings(@Nullable WebhookSettings webhookSettings) {
    this.webhookSettings = webhookSettings;
    return this;
  }

  /**
   * Get webhookSettings
   * @return webhookSettings
   */
  @Nullable
  public WebhookSettings getWebhookSettings() {
    return webhookSettings;
  }

  public void setWebhookSettings(@Nullable WebhookSettings webhookSettings) {
    this.webhookSettings = webhookSettings;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UpdateCustomerCommand updateCustomerCommand = (UpdateCustomerCommand) o;
    return Objects.equals(this.organization, updateCustomerCommand.organization) &&
        Objects.equals(this.name, updateCustomerCommand.name) &&
        Objects.equals(this.gender, updateCustomerCommand.gender) &&
        Objects.equals(this.addressLine, updateCustomerCommand.addressLine) &&
        Objects.equals(this.postalCode, updateCustomerCommand.postalCode) &&
        Objects.equals(this.city, updateCustomerCommand.city) &&
        Objects.equals(this.state, updateCustomerCommand.state) &&
        Objects.equals(this.country, updateCustomerCommand.country) &&
        Objects.equals(this.email, updateCustomerCommand.email) &&
        Objects.equals(this.voice, updateCustomerCommand.voice) &&
        Objects.equals(this.fax, updateCustomerCommand.fax) &&
        Objects.equals(this.vatNumber, updateCustomerCommand.vatNumber) &&
        Objects.equals(this.roles, updateCustomerCommand.roles) &&
        Objects.equals(this.coc, updateCustomerCommand.coc) &&
        Objects.equals(this.features, updateCustomerCommand.features) &&
        Objects.equals(this.properties, updateCustomerCommand.properties) &&
        Objects.equals(this.sendErrpNotifications, updateCustomerCommand.sendErrpNotifications) &&
        Objects.equals(this.defaultPrivacyProtectSetting, updateCustomerCommand.defaultPrivacyProtectSetting) &&
        Objects.equals(this.abuseContact, updateCustomerCommand.abuseContact) &&
        Objects.equals(this.dataProtectionOfficer, updateCustomerCommand.dataProtectionOfficer) &&
        Objects.equals(this.gdprRepresentative, updateCustomerCommand.gdprRepresentative) &&
        Objects.equals(this.concurrencyLimit, updateCustomerCommand.concurrencyLimit) &&
        Objects.equals(this.allowInternalTransfer, updateCustomerCommand.allowInternalTransfer) &&
        Objects.equals(this.autoAddClientTransferProhibited, updateCustomerCommand.autoAddClientTransferProhibited) &&
        Objects.equals(this.pleskAccount, updateCustomerCommand.pleskAccount) &&
        Objects.equals(this.webhookSettings, updateCustomerCommand.webhookSettings);
  }

  @Override
  public int hashCode() {
    return Objects.hash(organization, name, gender, addressLine, postalCode, city, state, country, email, voice, fax, vatNumber, roles, coc, features, properties, sendErrpNotifications, defaultPrivacyProtectSetting, abuseContact, dataProtectionOfficer, gdprRepresentative, concurrencyLimit, allowInternalTransfer, autoAddClientTransferProhibited, pleskAccount, webhookSettings);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateCustomerCommand {\n");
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
    sb.append("    roles: ").append(toIndentedString(roles)).append("\n");
    sb.append("    coc: ").append(toIndentedString(coc)).append("\n");
    sb.append("    features: ").append(toIndentedString(features)).append("\n");
    sb.append("    properties: ").append(toIndentedString(properties)).append("\n");
    sb.append("    sendErrpNotifications: ").append(toIndentedString(sendErrpNotifications)).append("\n");
    sb.append("    defaultPrivacyProtectSetting: ").append(toIndentedString(defaultPrivacyProtectSetting)).append("\n");
    sb.append("    abuseContact: ").append(toIndentedString(abuseContact)).append("\n");
    sb.append("    dataProtectionOfficer: ").append(toIndentedString(dataProtectionOfficer)).append("\n");
    sb.append("    gdprRepresentative: ").append(toIndentedString(gdprRepresentative)).append("\n");
    sb.append("    concurrencyLimit: ").append(toIndentedString(concurrencyLimit)).append("\n");
    sb.append("    allowInternalTransfer: ").append(toIndentedString(allowInternalTransfer)).append("\n");
    sb.append("    autoAddClientTransferProhibited: ").append(toIndentedString(autoAddClientTransferProhibited)).append("\n");
    sb.append("    pleskAccount: ").append(toIndentedString(pleskAccount)).append("\n");
    sb.append("    webhookSettings: ").append(toIndentedString(webhookSettings)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("organization", "name", "gender", "addressLine", "postalCode", "city", "state", "country", "email", "voice", "fax", "vatNumber", "roles", "coc", "features", "properties", "sendErrpNotifications", "defaultPrivacyProtectSetting", "abuseContact", "dataProtectionOfficer", "gdprRepresentative", "concurrencyLimit", "allowInternalTransfer", "autoAddClientTransferProhibited", "pleskAccount", "webhookSettings"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to UpdateCustomerCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!UpdateCustomerCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in UpdateCustomerCommand is not found in the empty JSON string", UpdateCustomerCommand.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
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
      // ensure the optional json data is an array if present
      if (jsonObj.get("roles") != null && !jsonObj.get("roles").isJsonNull() && !jsonObj.get("roles").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `roles` to be an array in the JSON string but got `%s`", jsonObj.get("roles").toString()));
      }
      if ((jsonObj.get("coc") != null && !jsonObj.get("coc").isJsonNull()) && !jsonObj.get("coc").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `coc` to be a primitive type in the JSON string but got `%s`", jsonObj.get("coc").toString()));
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
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!UpdateCustomerCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'UpdateCustomerCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<UpdateCustomerCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(UpdateCustomerCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<UpdateCustomerCommand>() {
           @Override
           public void write(JsonWriter out, UpdateCustomerCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public UpdateCustomerCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

