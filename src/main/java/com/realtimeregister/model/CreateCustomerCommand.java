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
import com.realtimeregister.model.Language;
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
 * The command of a customer create process.
 */

public class CreateCustomerCommand {
  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  private String organization;

  static final String SERIALIZED_NAME_ORGANIZATION_LATIN = "organizationLatin";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION_LATIN)
  @Nullable
  private String organizationLatin;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  private String name;

  static final String SERIALIZED_NAME_GENDER = "gender";
  @SerializedName(SERIALIZED_NAME_GENDER)
  @Nullable
  private Gender gender;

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

  static final String SERIALIZED_NAME_VOICE = "voice";
  @SerializedName(SERIALIZED_NAME_VOICE)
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

  static final String SERIALIZED_NAME_LANGUAGE = "language";
  @SerializedName(SERIALIZED_NAME_LANGUAGE)
  private Language language;

  static final String SERIALIZED_NAME_FEATURES = "features";
  @SerializedName(SERIALIZED_NAME_FEATURES)
  @Nullable
  private Set<CustomerFeature> features;

  static final String SERIALIZED_NAME_ROLE = "role";
  @SerializedName(SERIALIZED_NAME_ROLE)
  @Nullable
  private String role;

  public CreateCustomerCommand() {
  }

  public CreateCustomerCommand organization(String organization) {
    this.organization = organization;
    return this;
  }

  /**
   * Get organization
   * @return organization
   */
  public String getOrganization() {
    return organization;
  }

  public void setOrganization(String organization) {
    this.organization = organization;
  }


  public CreateCustomerCommand organizationLatin(@Nullable String organizationLatin) {
    this.organizationLatin = organizationLatin;
    return this;
  }

  /**
   * Get organizationLatin
   * @return organizationLatin
   */
  @Nullable
  public String getOrganizationLatin() {
    return organizationLatin;
  }

  public void setOrganizationLatin(@Nullable String organizationLatin) {
    this.organizationLatin = organizationLatin;
  }


  public CreateCustomerCommand name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Get name
   * @return name
   */
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  public CreateCustomerCommand gender(@Nullable Gender gender) {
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


  public CreateCustomerCommand addressLine(List<String> addressLine) {
    this.addressLine = addressLine;
    return this;
  }

  public CreateCustomerCommand addAddressLineItem(String addressLineItem) {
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
  public List<String> getAddressLine() {
    return addressLine;
  }

  public void setAddressLine(List<String> addressLine) {
    this.addressLine = addressLine;
  }


  public CreateCustomerCommand postalCode(String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * Get postalCode
   * @return postalCode
   */
  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(String postalCode) {
    this.postalCode = postalCode;
  }


  public CreateCustomerCommand city(String city) {
    this.city = city;
    return this;
  }

  /**
   * Get city
   * @return city
   */
  public String getCity() {
    return city;
  }

  public void setCity(String city) {
    this.city = city;
  }


  public CreateCustomerCommand state(@Nullable String state) {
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


  public CreateCustomerCommand country(String country) {
    this.country = country;
    return this;
  }

  /**
   * Get country
   * @return country
   */
  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }


  public CreateCustomerCommand email(String email) {
    this.email = email;
    return this;
  }

  /**
   * Get email
   * @return email
   */
  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }


  public CreateCustomerCommand voice(String voice) {
    this.voice = voice;
    return this;
  }

  /**
   * Get voice
   * @return voice
   */
  public String getVoice() {
    return voice;
  }

  public void setVoice(String voice) {
    this.voice = voice;
  }


  public CreateCustomerCommand fax(@Nullable String fax) {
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


  public CreateCustomerCommand vatNumber(@Nullable String vatNumber) {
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


  public CreateCustomerCommand coc(@Nullable String coc) {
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


  public CreateCustomerCommand language(Language language) {
    this.language = language;
    return this;
  }

  /**
   * Get language
   * @return language
   */
  public Language getLanguage() {
    return language;
  }

  public void setLanguage(Language language) {
    this.language = language;
  }


  public CreateCustomerCommand features(@Nullable Set<CustomerFeature> features) {
    this.features = features;
    return this;
  }

  public CreateCustomerCommand addFeaturesItem(CustomerFeature featuresItem) {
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


  public CreateCustomerCommand role(@Nullable String role) {
    this.role = role;
    return this;
  }

  /**
   * Get role
   * @return role
   */
  @Nullable
  public String getRole() {
    return role;
  }

  public void setRole(@Nullable String role) {
    this.role = role;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateCustomerCommand createCustomerCommand = (CreateCustomerCommand) o;
    return Objects.equals(this.organization, createCustomerCommand.organization) &&
        Objects.equals(this.organizationLatin, createCustomerCommand.organizationLatin) &&
        Objects.equals(this.name, createCustomerCommand.name) &&
        Objects.equals(this.gender, createCustomerCommand.gender) &&
        Objects.equals(this.addressLine, createCustomerCommand.addressLine) &&
        Objects.equals(this.postalCode, createCustomerCommand.postalCode) &&
        Objects.equals(this.city, createCustomerCommand.city) &&
        Objects.equals(this.state, createCustomerCommand.state) &&
        Objects.equals(this.country, createCustomerCommand.country) &&
        Objects.equals(this.email, createCustomerCommand.email) &&
        Objects.equals(this.voice, createCustomerCommand.voice) &&
        Objects.equals(this.fax, createCustomerCommand.fax) &&
        Objects.equals(this.vatNumber, createCustomerCommand.vatNumber) &&
        Objects.equals(this.coc, createCustomerCommand.coc) &&
        Objects.equals(this.language, createCustomerCommand.language) &&
        Objects.equals(this.features, createCustomerCommand.features) &&
        Objects.equals(this.role, createCustomerCommand.role);
  }

  @Override
  public int hashCode() {
    return Objects.hash(organization, organizationLatin, name, gender, addressLine, postalCode, city, state, country, email, voice, fax, vatNumber, coc, language, features, role);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateCustomerCommand {\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    organizationLatin: ").append(toIndentedString(organizationLatin)).append("\n");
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
    sb.append("    language: ").append(toIndentedString(language)).append("\n");
    sb.append("    features: ").append(toIndentedString(features)).append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("organization", "organizationLatin", "name", "gender", "addressLine", "postalCode", "city", "state", "country", "email", "voice", "fax", "vatNumber", "coc", "language", "features", "role"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("organization", "name", "addressLine", "postalCode", "city", "country", "email", "voice", "language"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateCustomerCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateCustomerCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CreateCustomerCommand is not found in the empty JSON string", CreateCustomerCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreateCustomerCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      if ((jsonObj.get("organizationLatin") != null && !jsonObj.get("organizationLatin").isJsonNull()) && !jsonObj.get("organizationLatin").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organizationLatin` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organizationLatin").toString()));
      }
      if (!jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      // validate the optional field `gender`
      if (jsonObj.get("gender") != null && !jsonObj.get("gender").isJsonNull()) {
        Gender.validateJsonElement(jsonObj.get("gender"));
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
      if (!jsonObj.get("voice").isJsonPrimitive()) {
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
      // validate the required field `language`
      Language.validateJsonElement(jsonObj.get("language"));
      // ensure the optional json data is an array if present
      if (jsonObj.get("features") != null && !jsonObj.get("features").isJsonNull() && !jsonObj.get("features").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `features` to be an array in the JSON string but got `%s`", jsonObj.get("features").toString()));
      }
      if ((jsonObj.get("role") != null && !jsonObj.get("role").isJsonNull()) && !jsonObj.get("role").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `role` to be a primitive type in the JSON string but got `%s`", jsonObj.get("role").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CreateCustomerCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateCustomerCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateCustomerCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateCustomerCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateCustomerCommand>() {
           @Override
           public void write(JsonWriter out, CreateCustomerCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreateCustomerCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

