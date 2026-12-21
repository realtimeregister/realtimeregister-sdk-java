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
 * A contact <p>The shape a <code>fields</code> selection answers with: Contact with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full Contact and its guarantees back.
 */

public class SparseContact {
  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  static final String SERIALIZED_NAME_BRAND = "brand";
  @SerializedName(SERIALIZED_NAME_BRAND)
  @Nullable
  private String brand;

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

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  @Nullable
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

  public SparseContact() {
  }

  public SparseContact customer(@Nullable String customer) {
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


  public SparseContact brand(@Nullable String brand) {
    this.brand = brand;
    return this;
  }

  /**
   * The brand the contact belongs to
   * @return brand
   */
  @Nullable
  public String getBrand() {
    return brand;
  }

  public void setBrand(@Nullable String brand) {
    this.brand = brand;
  }


  public SparseContact handle(@Nullable String handle) {
    this.handle = handle;
    return this;
  }

  /**
   * The contact handle
   * @return handle
   */
  @Nullable
  public String getHandle() {
    return handle;
  }

  public void setHandle(@Nullable String handle) {
    this.handle = handle;
  }


  public SparseContact organization(@Nullable String organization) {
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


  public SparseContact name(@Nullable String name) {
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


  public SparseContact addressLine(@Nullable List<String> addressLine) {
    this.addressLine = addressLine;
    return this;
  }

  public SparseContact addAddressLineItem(String addressLineItem) {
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


  public SparseContact postalCode(@Nullable String postalCode) {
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


  public SparseContact city(@Nullable String city) {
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


  public SparseContact state(@Nullable String state) {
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


  public SparseContact country(@Nullable String country) {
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


  public SparseContact email(@Nullable String email) {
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


  public SparseContact voice(@Nullable String voice) {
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


  public SparseContact fax(@Nullable String fax) {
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


  public SparseContact createdDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the contact was created
   * @return createdDate
   */
  @Nullable
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public SparseContact updatedDate(@Nullable OffsetDateTime updatedDate) {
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


  public SparseContact validations(@Nullable Set<ContactValidation> validations) {
    this.validations = validations;
    return this;
  }

  public SparseContact addValidationsItem(ContactValidation validationsItem) {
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


  public SparseContact verifications(@Nullable Set<ContactVerification> verifications) {
    this.verifications = verifications;
    return this;
  }

  public SparseContact addVerificationsItem(ContactVerification verificationsItem) {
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


  public SparseContact disclosedFields(@Nullable Set<DisclosedField> disclosedFields) {
    this.disclosedFields = disclosedFields;
    return this;
  }

  public SparseContact addDisclosedFieldsItem(DisclosedField disclosedFieldsItem) {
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


  public SparseContact registries(@Nullable Set<String> registries) {
    this.registries = registries;
    return this;
  }

  public SparseContact addRegistriesItem(String registriesItem) {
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


  public SparseContact registryAccounts(@Nullable List<ContactRegistryAccount> registryAccounts) {
    this.registryAccounts = registryAccounts;
    return this;
  }

  public SparseContact addRegistryAccountsItem(ContactRegistryAccount registryAccountsItem) {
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


  public SparseContact properties(@Nullable Map<String, Map<String, String>> properties) {
    this.properties = properties;
    return this;
  }

  public SparseContact putPropertiesItem(String key, Map<String, String> propertiesItem) {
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
    SparseContact sparseContact = (SparseContact) o;
    return Objects.equals(this.customer, sparseContact.customer) &&
        Objects.equals(this.brand, sparseContact.brand) &&
        Objects.equals(this.handle, sparseContact.handle) &&
        Objects.equals(this.organization, sparseContact.organization) &&
        Objects.equals(this.name, sparseContact.name) &&
        Objects.equals(this.addressLine, sparseContact.addressLine) &&
        Objects.equals(this.postalCode, sparseContact.postalCode) &&
        Objects.equals(this.city, sparseContact.city) &&
        Objects.equals(this.state, sparseContact.state) &&
        Objects.equals(this.country, sparseContact.country) &&
        Objects.equals(this.email, sparseContact.email) &&
        Objects.equals(this.voice, sparseContact.voice) &&
        Objects.equals(this.fax, sparseContact.fax) &&
        Objects.equals(this.createdDate, sparseContact.createdDate) &&
        Objects.equals(this.updatedDate, sparseContact.updatedDate) &&
        Objects.equals(this.validations, sparseContact.validations) &&
        Objects.equals(this.verifications, sparseContact.verifications) &&
        Objects.equals(this.disclosedFields, sparseContact.disclosedFields) &&
        Objects.equals(this.registries, sparseContact.registries) &&
        Objects.equals(this.registryAccounts, sparseContact.registryAccounts) &&
        Objects.equals(this.properties, sparseContact.properties);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customer, brand, handle, organization, name, addressLine, postalCode, city, state, country, email, voice, fax, createdDate, updatedDate, validations, verifications, disclosedFields, registries, registryAccounts, properties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseContact {\n");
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
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseContact
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseContact.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseContact is not found in the empty JSON string", SparseContact.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if ((jsonObj.get("brand") != null && !jsonObj.get("brand").isJsonNull()) && !jsonObj.get("brand").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `brand` to be a primitive type in the JSON string but got `%s`", jsonObj.get("brand").toString()));
      }
      if ((jsonObj.get("handle") != null && !jsonObj.get("handle").isJsonNull()) && !jsonObj.get("handle").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `handle` to be a primitive type in the JSON string but got `%s`", jsonObj.get("handle").toString()));
      }
      if ((jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) && !jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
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
       if (!SparseContact.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseContact' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseContact> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseContact.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseContact>() {
           @Override
           public void write(JsonWriter out, SparseContact value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseContact read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

