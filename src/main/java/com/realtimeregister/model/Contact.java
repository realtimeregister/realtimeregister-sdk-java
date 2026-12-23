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
import com.realtimeregister.model.ContactRegistryAccount;
import com.realtimeregister.model.ContactValidation;
import com.realtimeregister.model.ContactVerification;
import com.realtimeregister.model.DisclosedField;
import java.io.IOException;
import java.time.OffsetDateTime;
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
 * A contact
 */

public class Contact {
  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  private String customer;

  static final String SERIALIZED_NAME_BRAND = "brand";
  @SerializedName(SERIALIZED_NAME_BRAND)
  private String brand;

  static final String SERIALIZED_NAME_HANDLE = "handle";
  @SerializedName(SERIALIZED_NAME_HANDLE)
  private String handle;

  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  @Nullable
  private String organization;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  private String name;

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

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_VALIDATIONS = "validations";
  @SerializedName(SERIALIZED_NAME_VALIDATIONS)
  @Nullable
  private Set<ContactValidation> validations;

  static final String SERIALIZED_NAME_VERIFICATIONS = "verifications";
  @SerializedName(SERIALIZED_NAME_VERIFICATIONS)
  @Nullable
  private Set<ContactVerification> verifications;

  static final String SERIALIZED_NAME_DISCLOSED_FIELDS = "disclosedFields";
  @SerializedName(SERIALIZED_NAME_DISCLOSED_FIELDS)
  @Nullable
  private Set<DisclosedField> disclosedFields;

  static final String SERIALIZED_NAME_REGISTRIES = "registries";
  @SerializedName(SERIALIZED_NAME_REGISTRIES)
  @Nullable
  private Set<String> registries;

  static final String SERIALIZED_NAME_REGISTRY_ACCOUNTS = "registryAccounts";
  @SerializedName(SERIALIZED_NAME_REGISTRY_ACCOUNTS)
  @Nullable
  private List<ContactRegistryAccount> registryAccounts;

  static final String SERIALIZED_NAME_PROPERTIES = "properties";
  @SerializedName(SERIALIZED_NAME_PROPERTIES)
  @Nullable
  private Map<String, Map<String, String>> properties;

  public Contact() {
  }

  public Contact customer(String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer handle
   * @return customer
   */
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(String customer) {
    this.customer = customer;
  }


  public Contact brand(String brand) {
    this.brand = brand;
    return this;
  }

  /**
   * The brand the contact belongs to
   * @return brand
   */
  public String getBrand() {
    return brand;
  }

  public void setBrand(String brand) {
    this.brand = brand;
  }


  public Contact handle(String handle) {
    this.handle = handle;
    return this;
  }

  /**
   * The contact handle
   * @return handle
   */
  public String getHandle() {
    return handle;
  }

  public void setHandle(String handle) {
    this.handle = handle;
  }


  public Contact organization(@Nullable String organization) {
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


  public Contact name(String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the person
   * @return name
   */
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  public Contact addressLine(List<String> addressLine) {
    this.addressLine = addressLine;
    return this;
  }

  public Contact addAddressLineItem(String addressLineItem) {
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


  public Contact postalCode(String postalCode) {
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


  public Contact city(String city) {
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


  public Contact state(@Nullable String state) {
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


  public Contact country(String country) {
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


  public Contact email(String email) {
    this.email = email;
    return this;
  }

  /**
   * The email address
   * @return email
   */
  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }


  public Contact voice(String voice) {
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


  public Contact fax(@Nullable String fax) {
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


  public Contact createdDate(OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the contact was created
   * @return createdDate
   */
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public Contact updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * The date the contact was last updated
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public Contact validations(@Nullable Set<ContactValidation> validations) {
    this.validations = validations;
    return this;
  }

  public Contact addValidationsItem(ContactValidation validationsItem) {
    if (this.validations == null) {
      this.validations = new LinkedHashSet<>();
    }
    this.validations.add(validationsItem);
    return this;
  }

  /**
   * Categories the contact has validated
   * @return validations
   */
  @Nullable
  public Set<ContactValidation> getValidations() {
    return validations;
  }

  public void setValidations(@Nullable Set<ContactValidation> validations) {
    this.validations = validations;
  }


  public Contact verifications(@Nullable Set<ContactVerification> verifications) {
    this.verifications = verifications;
    return this;
  }

  public Contact addVerificationsItem(ContactVerification verificationsItem) {
    if (this.verifications == null) {
      this.verifications = new LinkedHashSet<>();
    }
    this.verifications.add(verificationsItem);
    return this;
  }

  /**
   * Verifications performed for this contact
   * @return verifications
   */
  @Nullable
  public Set<ContactVerification> getVerifications() {
    return verifications;
  }

  public void setVerifications(@Nullable Set<ContactVerification> verifications) {
    this.verifications = verifications;
  }


  public Contact disclosedFields(@Nullable Set<DisclosedField> disclosedFields) {
    this.disclosedFields = disclosedFields;
    return this;
  }

  public Contact addDisclosedFieldsItem(DisclosedField disclosedFieldsItem) {
    if (this.disclosedFields == null) {
      this.disclosedFields = new LinkedHashSet<>();
    }
    this.disclosedFields.add(disclosedFieldsItem);
    return this;
  }

  /**
   * The fields disclosed in public registry directories, left out when none are
   * @return disclosedFields
   */
  @Nullable
  public Set<DisclosedField> getDisclosedFields() {
    return disclosedFields;
  }

  public void setDisclosedFields(@Nullable Set<DisclosedField> disclosedFields) {
    this.disclosedFields = disclosedFields;
  }


  public Contact registries(@Nullable Set<String> registries) {
    this.registries = registries;
    return this;
  }

  public Contact addRegistriesItem(String registriesItem) {
    if (this.registries == null) {
      this.registries = new LinkedHashSet<>();
    }
    this.registries.add(registriesItem);
    return this;
  }

  /**
   * The names of the registries this contact is linked to
   * @return registries
   */
  @Nullable
  public Set<String> getRegistries() {
    return registries;
  }

  public void setRegistries(@Nullable Set<String> registries) {
    this.registries = registries;
  }


  public Contact registryAccounts(@Nullable List<ContactRegistryAccount> registryAccounts) {
    this.registryAccounts = registryAccounts;
    return this;
  }

  public Contact addRegistryAccountsItem(ContactRegistryAccount registryAccountsItem) {
    if (this.registryAccounts == null) {
      this.registryAccounts = new ArrayList<>();
    }
    this.registryAccounts.add(registryAccountsItem);
    return this;
  }

  /**
   * <i>Gateway</i>: The associated contact objects at registries
   * @return registryAccounts
   */
  @Nullable
  public List<ContactRegistryAccount> getRegistryAccounts() {
    return registryAccounts;
  }

  public void setRegistryAccounts(@Nullable List<ContactRegistryAccount> registryAccounts) {
    this.registryAccounts = registryAccounts;
  }


  public Contact properties(@Nullable Map<String, Map<String, String>> properties) {
    this.properties = properties;
    return this;
  }

  public Contact putPropertiesItem(String key, Map<String, String> propertiesItem) {
    if (this.properties == null) {
      this.properties = new HashMap<>();
    }
    this.properties.put(key, propertiesItem);
    return this;
  }

  /**
   * Contact registry properties, nested map of registry and the contact properties for that registry, left out when there are none
   * @return properties
   */
  @Nullable
  public Map<String, Map<String, String>> getProperties() {
    return properties;
  }

  public void setProperties(@Nullable Map<String, Map<String, String>> properties) {
    this.properties = properties;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Contact contact = (Contact) o;
    return Objects.equals(this.customer, contact.customer) &&
        Objects.equals(this.brand, contact.brand) &&
        Objects.equals(this.handle, contact.handle) &&
        Objects.equals(this.organization, contact.organization) &&
        Objects.equals(this.name, contact.name) &&
        Objects.equals(this.addressLine, contact.addressLine) &&
        Objects.equals(this.postalCode, contact.postalCode) &&
        Objects.equals(this.city, contact.city) &&
        Objects.equals(this.state, contact.state) &&
        Objects.equals(this.country, contact.country) &&
        Objects.equals(this.email, contact.email) &&
        Objects.equals(this.voice, contact.voice) &&
        Objects.equals(this.fax, contact.fax) &&
        Objects.equals(this.createdDate, contact.createdDate) &&
        Objects.equals(this.updatedDate, contact.updatedDate) &&
        Objects.equals(this.validations, contact.validations) &&
        Objects.equals(this.verifications, contact.verifications) &&
        Objects.equals(this.disclosedFields, contact.disclosedFields) &&
        Objects.equals(this.registries, contact.registries) &&
        Objects.equals(this.registryAccounts, contact.registryAccounts) &&
        Objects.equals(this.properties, contact.properties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customer, brand, handle, organization, name, addressLine, postalCode, city, state, country, email, voice, fax, createdDate, updatedDate, validations, verifications, disclosedFields, registries, registryAccounts, properties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Contact {\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    brand: ").append(toIndentedString(brand)).append("\n");
    sb.append("    handle: ").append(toIndentedString(handle)).append("\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    addressLine: ").append(toIndentedString(addressLine)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    voice: ").append(toIndentedString(voice)).append("\n");
    sb.append("    fax: ").append(toIndentedString(fax)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    validations: ").append(toIndentedString(validations)).append("\n");
    sb.append("    verifications: ").append(toIndentedString(verifications)).append("\n");
    sb.append("    disclosedFields: ").append(toIndentedString(disclosedFields)).append("\n");
    sb.append("    registries: ").append(toIndentedString(registries)).append("\n");
    sb.append("    registryAccounts: ").append(toIndentedString(registryAccounts)).append("\n");
    sb.append("    properties: ").append(toIndentedString(properties)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("customer", "brand", "handle", "organization", "name", "addressLine", "postalCode", "city", "state", "country", "email", "voice", "fax", "createdDate", "updatedDate", "validations", "verifications", "disclosedFields", "registries", "registryAccounts", "properties"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("customer", "brand", "handle", "name", "addressLine", "postalCode", "city", "country", "email", "voice", "createdDate"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Contact
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Contact.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in Contact is not found in the empty JSON string", Contact.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : Contact.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if (!jsonObj.get("brand").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `brand` to be a primitive type in the JSON string but got `%s`", jsonObj.get("brand").toString()));
      }
      if (!jsonObj.get("handle").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `handle` to be a primitive type in the JSON string but got `%s`", jsonObj.get("handle").toString()));
      }
      if ((jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) && !jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      if (!jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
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
      if (jsonObj.get("validations") != null && !jsonObj.get("validations").isJsonNull()) {
        JsonArray jsonArrayvalidations = jsonObj.getAsJsonArray("validations");
        if (jsonArrayvalidations != null) {
          // ensure the json data is an array
          if (!jsonObj.get("validations").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `validations` to be an array in the JSON string but got `%s`", jsonObj.get("validations").toString()));
          }

          // validate the optional field `validations` (array)
          for (int i = 0; i < jsonArrayvalidations.size(); i++) {
            ContactValidation.validateJsonElement(jsonArrayvalidations.get(i));
          };
        }
      }
      if (jsonObj.get("verifications") != null && !jsonObj.get("verifications").isJsonNull()) {
        JsonArray jsonArrayverifications = jsonObj.getAsJsonArray("verifications");
        if (jsonArrayverifications != null) {
          // ensure the json data is an array
          if (!jsonObj.get("verifications").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `verifications` to be an array in the JSON string but got `%s`", jsonObj.get("verifications").toString()));
          }

          // validate the optional field `verifications` (array)
          for (int i = 0; i < jsonArrayverifications.size(); i++) {
            ContactVerification.validateJsonElement(jsonArrayverifications.get(i));
          };
        }
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("disclosedFields") != null && !jsonObj.get("disclosedFields").isJsonNull() && !jsonObj.get("disclosedFields").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `disclosedFields` to be an array in the JSON string but got `%s`", jsonObj.get("disclosedFields").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("registries") != null && !jsonObj.get("registries").isJsonNull() && !jsonObj.get("registries").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registries` to be an array in the JSON string but got `%s`", jsonObj.get("registries").toString()));
      }
      if (jsonObj.get("registryAccounts") != null && !jsonObj.get("registryAccounts").isJsonNull()) {
        JsonArray jsonArrayregistryAccounts = jsonObj.getAsJsonArray("registryAccounts");
        if (jsonArrayregistryAccounts != null) {
          // ensure the json data is an array
          if (!jsonObj.get("registryAccounts").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryAccounts` to be an array in the JSON string but got `%s`", jsonObj.get("registryAccounts").toString()));
          }

          // validate the optional field `registryAccounts` (array)
          for (int i = 0; i < jsonArrayregistryAccounts.size(); i++) {
            ContactRegistryAccount.validateJsonElement(jsonArrayregistryAccounts.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!Contact.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'Contact' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<Contact> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(Contact.class));

       return (TypeAdapter<T>) new TypeAdapter<Contact>() {
           @Override
           public void write(JsonWriter out, Contact value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public Contact read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

