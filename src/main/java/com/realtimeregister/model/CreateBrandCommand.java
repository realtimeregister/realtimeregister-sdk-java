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
 * Command to create a brand.
 */

public class CreateBrandCommand {
  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  private String organization;

  static final String SERIALIZED_NAME_ADDRESS_LINE = "addressLine";
  @SerializedName(SERIALIZED_NAME_ADDRESS_LINE)
  private List<String> addressLine;

  static final String SERIALIZED_NAME_POSTAL_CODE = "postalCode";
  @SerializedName(SERIALIZED_NAME_POSTAL_CODE)
  private String postalCode;

  static final String SERIALIZED_NAME_CITY = "city";
  @SerializedName(SERIALIZED_NAME_CITY)
  private String city;

  static final String SERIALIZED_NAME_STATE = "state";
  @SerializedName(SERIALIZED_NAME_STATE)
  @Nullable
  private String state;

  static final String SERIALIZED_NAME_COUNTRY = "country";
  @SerializedName(SERIALIZED_NAME_COUNTRY)
  private String country;

  static final String SERIALIZED_NAME_EMAIL = "email";
  @SerializedName(SERIALIZED_NAME_EMAIL)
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
  private String voice;

  static final String SERIALIZED_NAME_FAX = "fax";
  @SerializedName(SERIALIZED_NAME_FAX)
  @Nullable
  private String fax;

  static final String SERIALIZED_NAME_PRIVACY_CONTACT = "privacyContact";
  @SerializedName(SERIALIZED_NAME_PRIVACY_CONTACT)
  @Nullable
  private String privacyContact;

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

  public CreateBrandCommand() {
  }

  public CreateBrandCommand organization(String organization) {
    this.organization = organization;
    return this;
  }

  /**
   * The name of the organization
   * @return organization
   */
  public String getOrganization() {
    return organization;
  }

  public void setOrganization(String organization) {
    this.organization = organization;
  }


  public CreateBrandCommand addressLine(List<String> addressLine) {
    this.addressLine = addressLine;
    return this;
  }

  public CreateBrandCommand addAddressLineItem(String addressLineItem) {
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
  public List<String> getAddressLine() {
    return addressLine;
  }

  public void setAddressLine(List<String> addressLine) {
    this.addressLine = addressLine;
  }


  public CreateBrandCommand postalCode(String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * The postal code
   * @return postalCode
   */
  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(String postalCode) {
    this.postalCode = postalCode;
  }


  public CreateBrandCommand city(String city) {
    this.city = city;
    return this;
  }

  /**
   * The city
   * @return city
   */
  public String getCity() {
    return city;
  }

  public void setCity(String city) {
    this.city = city;
  }


  public CreateBrandCommand state(@Nullable String state) {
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


  public CreateBrandCommand country(String country) {
    this.country = country;
    return this;
  }

  /**
   * The ISO 3166-1 alpha-2 country code
   * @return country
   */
  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }


  public CreateBrandCommand email(String email) {
    this.email = email;
    return this;
  }

  /**
   * The email address of the brand
   * @return email
   */
  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }


  public CreateBrandCommand contactEmail(@Nullable String contactEmail) {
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


  public CreateBrandCommand replyToEmail(@Nullable String replyToEmail) {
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


  public CreateBrandCommand contactUrl(@Nullable String contactUrl) {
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


  public CreateBrandCommand url(@Nullable String url) {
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


  public CreateBrandCommand voice(String voice) {
    this.voice = voice;
    return this;
  }

  /**
   * The telephone number
   * @return voice
   */
  public String getVoice() {
    return voice;
  }

  public void setVoice(String voice) {
    this.voice = voice;
  }


  public CreateBrandCommand fax(@Nullable String fax) {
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


  public CreateBrandCommand privacyContact(@Nullable String privacyContact) {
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


  public CreateBrandCommand locale(@Nullable String locale) {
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


  public CreateBrandCommand abuseContact(@Nullable String abuseContact) {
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


  public CreateBrandCommand hideOptionalTerms(@Nullable Boolean hideOptionalTerms) {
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



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateBrandCommand createBrandCommand = (CreateBrandCommand) o;
    return Objects.equals(this.organization, createBrandCommand.organization) &&
        Objects.equals(this.addressLine, createBrandCommand.addressLine) &&
        Objects.equals(this.postalCode, createBrandCommand.postalCode) &&
        Objects.equals(this.city, createBrandCommand.city) &&
        Objects.equals(this.state, createBrandCommand.state) &&
        Objects.equals(this.country, createBrandCommand.country) &&
        Objects.equals(this.email, createBrandCommand.email) &&
        Objects.equals(this.contactEmail, createBrandCommand.contactEmail) &&
        Objects.equals(this.replyToEmail, createBrandCommand.replyToEmail) &&
        Objects.equals(this.contactUrl, createBrandCommand.contactUrl) &&
        Objects.equals(this.url, createBrandCommand.url) &&
        Objects.equals(this.voice, createBrandCommand.voice) &&
        Objects.equals(this.fax, createBrandCommand.fax) &&
        Objects.equals(this.privacyContact, createBrandCommand.privacyContact) &&
        Objects.equals(this.locale, createBrandCommand.locale) &&
        Objects.equals(this.abuseContact, createBrandCommand.abuseContact) &&
        Objects.equals(this.hideOptionalTerms, createBrandCommand.hideOptionalTerms);
  }

  @Override
  public int hashCode() {
    return Objects.hash(organization, addressLine, postalCode, city, state, country, email, contactEmail, replyToEmail, contactUrl, url, voice, fax, privacyContact, locale, abuseContact, hideOptionalTerms);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateBrandCommand {\n");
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
    sb.append("    locale: ").append(toIndentedString(locale)).append("\n");
    sb.append("    abuseContact: ").append(toIndentedString(abuseContact)).append("\n");
    sb.append("    hideOptionalTerms: ").append(toIndentedString(hideOptionalTerms)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("organization", "addressLine", "postalCode", "city", "state", "country", "email", "contactEmail", "replyToEmail", "contactUrl", "url", "voice", "fax", "privacyContact", "locale", "abuseContact", "hideOptionalTerms"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("organization", "addressLine", "postalCode", "city", "country", "email", "voice"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateBrandCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateBrandCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CreateBrandCommand is not found in the empty JSON string", CreateBrandCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreateBrandCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      // ensure the required json array is present
      if (jsonObj.get("addressLine") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("addressLine").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `addressLine` to be an array in the JSON string but got `%s`", jsonObj.get("addressLine").toString()));
      }
      if (!jsonObj.get("postalCode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `postalCode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("postalCode").toString()));
      }
      if (!jsonObj.get("city").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `city` to be a primitive type in the JSON string but got `%s`", jsonObj.get("city").toString()));
      }
      if ((jsonObj.get("state") != null && !jsonObj.get("state").isJsonNull()) && !jsonObj.get("state").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `state` to be a primitive type in the JSON string but got `%s`", jsonObj.get("state").toString()));
      }
      if (!jsonObj.get("country").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `country` to be a primitive type in the JSON string but got `%s`", jsonObj.get("country").toString()));
      }
      if (!jsonObj.get("email").isJsonPrimitive()) {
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
      if (!jsonObj.get("voice").isJsonPrimitive()) {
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
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreateBrandCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateBrandCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateBrandCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateBrandCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateBrandCommand>() {
           @Override
           public void write(JsonWriter out, CreateBrandCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreateBrandCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

