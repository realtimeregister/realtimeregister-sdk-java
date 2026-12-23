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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
 * A brand <p>The shape a <code>fields</code> selection answers with: Brand with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full Brand and its guarantees back.
 */

public class SparseBrand {
  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  static final String SERIALIZED_NAME_HANDLE = "handle";
  @SerializedName(SERIALIZED_NAME_HANDLE)
  @Nullable
  private String handle;

  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  @Nullable
  private String organization;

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

  static final String SERIALIZED_NAME_CONTACT_EMAIL = "contactEmail";
  @SerializedName(SERIALIZED_NAME_CONTACT_EMAIL)
  @Nullable
  private String contactEmail;

  static final String SERIALIZED_NAME_REPLY_TO_EMAIL = "replyToEmail";
  @SerializedName(SERIALIZED_NAME_REPLY_TO_EMAIL)
  @Nullable
  private String replyToEmail;

  static final String SERIALIZED_NAME_CONTACT_URL = "contactUrl";
  @SerializedName(SERIALIZED_NAME_CONTACT_URL)
  @Nullable
  private String contactUrl;

  static final String SERIALIZED_NAME_URL = "url";
  @SerializedName(SERIALIZED_NAME_URL)
  @Nullable
  private String url;

  static final String SERIALIZED_NAME_VOICE = "voice";
  @SerializedName(SERIALIZED_NAME_VOICE)
  @Nullable
  private String voice;

  static final String SERIALIZED_NAME_FAX = "fax";
  @SerializedName(SERIALIZED_NAME_FAX)
  @Nullable
  private String fax;

  static final String SERIALIZED_NAME_PRIVACY_CONTACT = "privacyContact";
  @SerializedName(SERIALIZED_NAME_PRIVACY_CONTACT)
  @Nullable
  private String privacyContact;

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  @Nullable
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_LOCALE = "locale";
  @SerializedName(SERIALIZED_NAME_LOCALE)
  @Nullable
  private String locale;

  static final String SERIALIZED_NAME_ABUSE_CONTACT = "abuseContact";
  @SerializedName(SERIALIZED_NAME_ABUSE_CONTACT)
  @Nullable
  private String abuseContact;

  static final String SERIALIZED_NAME_HIDE_OPTIONAL_TERMS = "hideOptionalTerms";
  @SerializedName(SERIALIZED_NAME_HIDE_OPTIONAL_TERMS)
  @Nullable
  private Boolean hideOptionalTerms;

  static final String SERIALIZED_NAME_SPF_INVALID_SINCE = "spfInvalidSince";
  @SerializedName(SERIALIZED_NAME_SPF_INVALID_SINCE)
  @Nullable
  private OffsetDateTime spfInvalidSince;

  static final String SERIALIZED_NAME_DKIM_INVALID_SINCE = "dkimInvalidSince";
  @SerializedName(SERIALIZED_NAME_DKIM_INVALID_SINCE)
  @Nullable
  private OffsetDateTime dkimInvalidSince;

  static final String SERIALIZED_NAME_MISSING_MAIL_RECORD_SINCE = "missingMailRecordSince";
  @SerializedName(SERIALIZED_NAME_MISSING_MAIL_RECORD_SINCE)
  @Nullable
  private OffsetDateTime missingMailRecordSince;

  static final String SERIALIZED_NAME_DKIM_SELECTOR = "dkimSelector";
  @SerializedName(SERIALIZED_NAME_DKIM_SELECTOR)
  @Nullable
  private String dkimSelector;

  public SparseBrand() {
  }

  public SparseBrand customer(@Nullable String customer) {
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


  public SparseBrand handle(@Nullable String handle) {
    this.handle = handle;
    return this;
  }

  /**
   * The brand handle
   * @return handle
   */
  @Nullable
  public String getHandle() {
    return handle;
  }

  public void setHandle(@Nullable String handle) {
    this.handle = handle;
  }


  public SparseBrand organization(@Nullable String organization) {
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


  public SparseBrand addressLine(@Nullable List<String> addressLine) {
    this.addressLine = addressLine;
    return this;
  }

  public SparseBrand addAddressLineItem(String addressLineItem) {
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


  public SparseBrand postalCode(@Nullable String postalCode) {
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


  public SparseBrand city(@Nullable String city) {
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


  public SparseBrand state(@Nullable String state) {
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


  public SparseBrand country(@Nullable String country) {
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


  public SparseBrand email(@Nullable String email) {
    this.email = email;
    return this;
  }

  /**
   * The email address of the brand
   * @return email
   */
  @Nullable
  public String getEmail() {
    return email;
  }

  public void setEmail(@Nullable String email) {
    this.email = email;
  }


  public SparseBrand contactEmail(@Nullable String contactEmail) {
    this.contactEmail = contactEmail;
    return this;
  }

  /**
   * The contact email address shown to end users
   * @return contactEmail
   */
  @Nullable
  public String getContactEmail() {
    return contactEmail;
  }

  public void setContactEmail(@Nullable String contactEmail) {
    this.contactEmail = contactEmail;
  }


  public SparseBrand replyToEmail(@Nullable String replyToEmail) {
    this.replyToEmail = replyToEmail;
    return this;
  }

  /**
   * The reply-to email address used in brand emails
   * @return replyToEmail
   */
  @Nullable
  public String getReplyToEmail() {
    return replyToEmail;
  }

  public void setReplyToEmail(@Nullable String replyToEmail) {
    this.replyToEmail = replyToEmail;
  }


  public SparseBrand contactUrl(@Nullable String contactUrl) {
    this.contactUrl = contactUrl;
    return this;
  }

  /**
   * The contact url shown to end users
   * @return contactUrl
   */
  @Nullable
  public String getContactUrl() {
    return contactUrl;
  }

  public void setContactUrl(@Nullable String contactUrl) {
    this.contactUrl = contactUrl;
  }


  public SparseBrand url(@Nullable String url) {
    this.url = url;
    return this;
  }

  /**
   * The website url of the brand
   * @return url
   */
  @Nullable
  public String getUrl() {
    return url;
  }

  public void setUrl(@Nullable String url) {
    this.url = url;
  }


  public SparseBrand voice(@Nullable String voice) {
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


  public SparseBrand fax(@Nullable String fax) {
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


  public SparseBrand privacyContact(@Nullable String privacyContact) {
    this.privacyContact = privacyContact;
    return this;
  }

  /**
   * The handle of the contact used for privacy protection
   * @return privacyContact
   */
  @Nullable
  public String getPrivacyContact() {
    return privacyContact;
  }

  public void setPrivacyContact(@Nullable String privacyContact) {
    this.privacyContact = privacyContact;
  }


  public SparseBrand createdDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the brand was created
   * @return createdDate
   */
  @Nullable
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public SparseBrand updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * The date the brand was last updated
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public SparseBrand locale(@Nullable String locale) {
    this.locale = locale;
    return this;
  }

  /**
   * The locale used for the brand templates
   * @return locale
   */
  @Nullable
  public String getLocale() {
    return locale;
  }

  public void setLocale(@Nullable String locale) {
    this.locale = locale;
  }


  public SparseBrand abuseContact(@Nullable String abuseContact) {
    this.abuseContact = abuseContact;
    return this;
  }

  /**
   * The handle of the contact used for abuse reports
   * @return abuseContact
   */
  @Nullable
  public String getAbuseContact() {
    return abuseContact;
  }

  public void setAbuseContact(@Nullable String abuseContact) {
    this.abuseContact = abuseContact;
  }


  public SparseBrand hideOptionalTerms(@Nullable Boolean hideOptionalTerms) {
    this.hideOptionalTerms = hideOptionalTerms;
    return this;
  }

  /**
   * Whether or not optional terms are hidden in the brand templates
   * @return hideOptionalTerms
   */
  @Nullable
  public Boolean getHideOptionalTerms() {
    return hideOptionalTerms;
  }

  public void setHideOptionalTerms(@Nullable Boolean hideOptionalTerms) {
    this.hideOptionalTerms = hideOptionalTerms;
  }


  public SparseBrand spfInvalidSince(@Nullable OffsetDateTime spfInvalidSince) {
    this.spfInvalidSince = spfInvalidSince;
    return this;
  }

  /**
   * The date the SPF record of the brand email domain became invalid
   * @return spfInvalidSince
   */
  @Nullable
  public OffsetDateTime getSpfInvalidSince() {
    return spfInvalidSince;
  }

  public void setSpfInvalidSince(@Nullable OffsetDateTime spfInvalidSince) {
    this.spfInvalidSince = spfInvalidSince;
  }


  public SparseBrand dkimInvalidSince(@Nullable OffsetDateTime dkimInvalidSince) {
    this.dkimInvalidSince = dkimInvalidSince;
    return this;
  }

  /**
   * The date the DKIM record of the brand email domain became invalid
   * @return dkimInvalidSince
   */
  @Nullable
  public OffsetDateTime getDkimInvalidSince() {
    return dkimInvalidSince;
  }

  public void setDkimInvalidSince(@Nullable OffsetDateTime dkimInvalidSince) {
    this.dkimInvalidSince = dkimInvalidSince;
  }


  public SparseBrand missingMailRecordSince(@Nullable OffsetDateTime missingMailRecordSince) {
    this.missingMailRecordSince = missingMailRecordSince;
    return this;
  }

  /**
   * The date the brand email domain was first seen without an MX, A or AAAA record
   * @return missingMailRecordSince
   */
  @Nullable
  public OffsetDateTime getMissingMailRecordSince() {
    return missingMailRecordSince;
  }

  public void setMissingMailRecordSince(@Nullable OffsetDateTime missingMailRecordSince) {
    this.missingMailRecordSince = missingMailRecordSince;
  }


  public SparseBrand dkimSelector(@Nullable String dkimSelector) {
    this.dkimSelector = dkimSelector;
    return this;
  }

  /**
   * The DKIM selector of the brand email domain
   * @return dkimSelector
   */
  @Nullable
  public String getDkimSelector() {
    return dkimSelector;
  }

  public void setDkimSelector(@Nullable String dkimSelector) {
    this.dkimSelector = dkimSelector;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseBrand sparseBrand = (SparseBrand) o;
    return Objects.equals(this.customer, sparseBrand.customer) &&
        Objects.equals(this.handle, sparseBrand.handle) &&
        Objects.equals(this.organization, sparseBrand.organization) &&
        Objects.equals(this.addressLine, sparseBrand.addressLine) &&
        Objects.equals(this.postalCode, sparseBrand.postalCode) &&
        Objects.equals(this.city, sparseBrand.city) &&
        Objects.equals(this.state, sparseBrand.state) &&
        Objects.equals(this.country, sparseBrand.country) &&
        Objects.equals(this.email, sparseBrand.email) &&
        Objects.equals(this.contactEmail, sparseBrand.contactEmail) &&
        Objects.equals(this.replyToEmail, sparseBrand.replyToEmail) &&
        Objects.equals(this.contactUrl, sparseBrand.contactUrl) &&
        Objects.equals(this.url, sparseBrand.url) &&
        Objects.equals(this.voice, sparseBrand.voice) &&
        Objects.equals(this.fax, sparseBrand.fax) &&
        Objects.equals(this.privacyContact, sparseBrand.privacyContact) &&
        Objects.equals(this.createdDate, sparseBrand.createdDate) &&
        Objects.equals(this.updatedDate, sparseBrand.updatedDate) &&
        Objects.equals(this.locale, sparseBrand.locale) &&
        Objects.equals(this.abuseContact, sparseBrand.abuseContact) &&
        Objects.equals(this.hideOptionalTerms, sparseBrand.hideOptionalTerms) &&
        Objects.equals(this.spfInvalidSince, sparseBrand.spfInvalidSince) &&
        Objects.equals(this.dkimInvalidSince, sparseBrand.dkimInvalidSince) &&
        Objects.equals(this.missingMailRecordSince, sparseBrand.missingMailRecordSince) &&
        Objects.equals(this.dkimSelector, sparseBrand.dkimSelector);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customer, handle, organization, addressLine, postalCode, city, state, country, email, contactEmail, replyToEmail, contactUrl, url, voice, fax, privacyContact, createdDate, updatedDate, locale, abuseContact, hideOptionalTerms, spfInvalidSince, dkimInvalidSince, missingMailRecordSince, dkimSelector);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseBrand {\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    handle: ").append(toIndentedString(handle)).append("\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    addressLine: ").append(toIndentedString(addressLine)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    contactEmail: ").append(toIndentedString(contactEmail)).append("\n");
    sb.append("    replyToEmail: ").append(toIndentedString(replyToEmail)).append("\n");
    sb.append("    contactUrl: ").append(toIndentedString(contactUrl)).append("\n");
    sb.append("    url: ").append(toIndentedString(url)).append("\n");
    sb.append("    voice: ").append(toIndentedString(voice)).append("\n");
    sb.append("    fax: ").append(toIndentedString(fax)).append("\n");
    sb.append("    privacyContact: ").append(toIndentedString(privacyContact)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    locale: ").append(toIndentedString(locale)).append("\n");
    sb.append("    abuseContact: ").append(toIndentedString(abuseContact)).append("\n");
    sb.append("    hideOptionalTerms: ").append(toIndentedString(hideOptionalTerms)).append("\n");
    sb.append("    spfInvalidSince: ").append(toIndentedString(spfInvalidSince)).append("\n");
    sb.append("    dkimInvalidSince: ").append(toIndentedString(dkimInvalidSince)).append("\n");
    sb.append("    missingMailRecordSince: ").append(toIndentedString(missingMailRecordSince)).append("\n");
    sb.append("    dkimSelector: ").append(toIndentedString(dkimSelector)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("customer", "handle", "organization", "addressLine", "postalCode", "city", "state", "country", "email", "contactEmail", "replyToEmail", "contactUrl", "url", "voice", "fax", "privacyContact", "createdDate", "updatedDate", "locale", "abuseContact", "hideOptionalTerms", "spfInvalidSince", "dkimInvalidSince", "missingMailRecordSince", "dkimSelector"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseBrand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseBrand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseBrand is not found in the empty JSON string", SparseBrand.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if ((jsonObj.get("handle") != null && !jsonObj.get("handle").isJsonNull()) && !jsonObj.get("handle").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `handle` to be a primitive type in the JSON string but got `%s`", jsonObj.get("handle").toString()));
      }
      if ((jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) && !jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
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
      if ((jsonObj.get("contactEmail") != null && !jsonObj.get("contactEmail").isJsonNull()) && !jsonObj.get("contactEmail").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `contactEmail` to be a primitive type in the JSON string but got `%s`", jsonObj.get("contactEmail").toString()));
      }
      if ((jsonObj.get("replyToEmail") != null && !jsonObj.get("replyToEmail").isJsonNull()) && !jsonObj.get("replyToEmail").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `replyToEmail` to be a primitive type in the JSON string but got `%s`", jsonObj.get("replyToEmail").toString()));
      }
      if ((jsonObj.get("contactUrl") != null && !jsonObj.get("contactUrl").isJsonNull()) && !jsonObj.get("contactUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `contactUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("contactUrl").toString()));
      }
      if ((jsonObj.get("url") != null && !jsonObj.get("url").isJsonNull()) && !jsonObj.get("url").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `url` to be a primitive type in the JSON string but got `%s`", jsonObj.get("url").toString()));
      }
      if ((jsonObj.get("voice") != null && !jsonObj.get("voice").isJsonNull()) && !jsonObj.get("voice").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `voice` to be a primitive type in the JSON string but got `%s`", jsonObj.get("voice").toString()));
      }
      if ((jsonObj.get("fax") != null && !jsonObj.get("fax").isJsonNull()) && !jsonObj.get("fax").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fax` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fax").toString()));
      }
      if ((jsonObj.get("privacyContact") != null && !jsonObj.get("privacyContact").isJsonNull()) && !jsonObj.get("privacyContact").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `privacyContact` to be a primitive type in the JSON string but got `%s`", jsonObj.get("privacyContact").toString()));
      }
      if ((jsonObj.get("locale") != null && !jsonObj.get("locale").isJsonNull()) && !jsonObj.get("locale").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `locale` to be a primitive type in the JSON string but got `%s`", jsonObj.get("locale").toString()));
      }
      if ((jsonObj.get("abuseContact") != null && !jsonObj.get("abuseContact").isJsonNull()) && !jsonObj.get("abuseContact").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `abuseContact` to be a primitive type in the JSON string but got `%s`", jsonObj.get("abuseContact").toString()));
      }
      if ((jsonObj.get("dkimSelector") != null && !jsonObj.get("dkimSelector").isJsonNull()) && !jsonObj.get("dkimSelector").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dkimSelector` to be a primitive type in the JSON string but got `%s`", jsonObj.get("dkimSelector").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseBrand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseBrand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseBrand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseBrand.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseBrand>() {
           @Override
           public void write(JsonWriter out, SparseBrand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseBrand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

