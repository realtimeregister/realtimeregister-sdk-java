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
import com.realtimeregister.model.ContactValidationCommand;
import com.realtimeregister.model.ContactVerificationCommand;
import com.realtimeregister.model.DisclosedField;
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
 * Command to update a contact.
 */

public class UpdateContactCommand {
  static final String SERIALIZED_NAME_BRAND = "brand";
  @SerializedName(SERIALIZED_NAME_BRAND)
  @Nullable
  private String brand;

  static final String SERIALIZED_NAME_CITY = "city";
  @SerializedName(SERIALIZED_NAME_CITY)
  @Nullable
  private String city;

  static final String SERIALIZED_NAME_COUNTRY = "country";
  @SerializedName(SERIALIZED_NAME_COUNTRY)
  @Nullable
  private String country;

  static final String SERIALIZED_NAME_EMAIL = "email";
  @SerializedName(SERIALIZED_NAME_EMAIL)
  @Nullable
  private String email;

  static final String SERIALIZED_NAME_FAX = "fax";
  @SerializedName(SERIALIZED_NAME_FAX)
  @Nullable
  private String fax;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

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

  static final String SERIALIZED_NAME_STATE = "state";
  @SerializedName(SERIALIZED_NAME_STATE)
  @Nullable
  private String state;

  static final String SERIALIZED_NAME_VOICE = "voice";
  @SerializedName(SERIALIZED_NAME_VOICE)
  @Nullable
  private String voice;

  static final String SERIALIZED_NAME_VALIDATIONS = "validations";
  @SerializedName(SERIALIZED_NAME_VALIDATIONS)
  @Nullable
  private Set<ContactValidationCommand> validations;

  static final String SERIALIZED_NAME_DESIGNATED_AGENT = "designatedAgent";
  @SerializedName(SERIALIZED_NAME_DESIGNATED_AGENT)
  @Nullable
  private ApprovalType designatedAgent;

  static final String SERIALIZED_NAME_DISCLOSED_FIELDS = "disclosedFields";
  @SerializedName(SERIALIZED_NAME_DISCLOSED_FIELDS)
  @Nullable
  private Set<DisclosedField> disclosedFields;

  static final String SERIALIZED_NAME_VERIFICATIONS = "verifications";
  @SerializedName(SERIALIZED_NAME_VERIFICATIONS)
  @Nullable
  private List<ContactVerificationCommand> verifications;

  public UpdateContactCommand() {
  }

  public UpdateContactCommand brand(@Nullable String brand) {
    this.brand = brand;
    return this;
  }

  /**
   * The brand to link the contact to
   * @return brand
   */
  @Nullable
  public String getBrand() {
    return brand;
  }

  public void setBrand(@Nullable String brand) {
    this.brand = brand;
  }


  public UpdateContactCommand city(@Nullable String city) {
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


  public UpdateContactCommand country(@Nullable String country) {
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


  public UpdateContactCommand email(@Nullable String email) {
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


  public UpdateContactCommand fax(@Nullable String fax) {
    this.fax = fax;
    return this;
  }

  /**
   * The fax telephone number, E164a format, eg: +31.384530759
   * @return fax
   */
  @Nullable
  public String getFax() {
    return fax;
  }

  public void setFax(@Nullable String fax) {
    this.fax = fax;
  }


  public UpdateContactCommand name(@Nullable String name) {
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


  public UpdateContactCommand organization(@Nullable String organization) {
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


  public UpdateContactCommand addressLine(@Nullable List<String> addressLine) {
    this.addressLine = addressLine;
    return this;
  }

  public UpdateContactCommand addAddressLineItem(String addressLineItem) {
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


  public UpdateContactCommand postalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * Postal code
   * @return postalCode
   */
  @Nullable
  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
  }


  public UpdateContactCommand state(@Nullable String state) {
    this.state = state;
    return this;
  }

  /**
   * The state
   * @return state
   */
  @Nullable
  public String getState() {
    return state;
  }

  public void setState(@Nullable String state) {
    this.state = state;
  }


  public UpdateContactCommand voice(@Nullable String voice) {
    this.voice = voice;
    return this;
  }

  /**
   * The voice telephone number, E164a format, eg: +31.384530759
   * @return voice
   */
  @Nullable
  public String getVoice() {
    return voice;
  }

  public void setVoice(@Nullable String voice) {
    this.voice = voice;
  }


  public UpdateContactCommand validations(@Nullable Set<ContactValidationCommand> validations) {
    this.validations = validations;
    return this;
  }

  public UpdateContactCommand addValidationsItem(ContactValidationCommand validationsItem) {
    if (this.validations == null) {
      this.validations = new LinkedHashSet<>();
    }
    this.validations.add(validationsItem);
    return this;
  }

  /**
   * List of categories that have been validated. Only available on accounts with the applicable agreement, and requires the CONTACT_VALIDATION permission.
   * @return validations
   */
  @Nullable
  public Set<ContactValidationCommand> getValidations() {
    return validations;
  }

  public void setValidations(@Nullable Set<ContactValidationCommand> validations) {
    this.validations = validations;
  }


  public UpdateContactCommand designatedAgent(@Nullable ApprovalType designatedAgent) {
    this.designatedAgent = designatedAgent;
    return this;
  }

  /**
   * Indicates for whom you are acting as a designated agent
   * @return designatedAgent
   */
  @Nullable
  public ApprovalType getDesignatedAgent() {
    return designatedAgent;
  }

  public void setDesignatedAgent(@Nullable ApprovalType designatedAgent) {
    this.designatedAgent = designatedAgent;
  }


  public UpdateContactCommand disclosedFields(@Nullable Set<DisclosedField> disclosedFields) {
    this.disclosedFields = disclosedFields;
    return this;
  }

  public UpdateContactCommand addDisclosedFieldsItem(DisclosedField disclosedFieldsItem) {
    if (this.disclosedFields == null) {
      this.disclosedFields = new LinkedHashSet<>();
    }
    this.disclosedFields.add(disclosedFieldsItem);
    return this;
  }

  /**
   * List of fields you wish to disclose (in RDAP) where this contact is used. Country and state are always publicly available.
   * @return disclosedFields
   */
  @Nullable
  public Set<DisclosedField> getDisclosedFields() {
    return disclosedFields;
  }

  public void setDisclosedFields(@Nullable Set<DisclosedField> disclosedFields) {
    this.disclosedFields = disclosedFields;
  }


  public UpdateContactCommand verifications(@Nullable List<ContactVerificationCommand> verifications) {
    this.verifications = verifications;
    return this;
  }

  public UpdateContactCommand addVerificationsItem(ContactVerificationCommand verificationsItem) {
    if (this.verifications == null) {
      this.verifications = new ArrayList<>();
    }
    this.verifications.add(verificationsItem);
    return this;
  }

  /**
   * Verifications performed for this contact. Requires the CONTACT_VERIFICATION permission.
   * @return verifications
   */
  @Nullable
  public List<ContactVerificationCommand> getVerifications() {
    return verifications;
  }

  public void setVerifications(@Nullable List<ContactVerificationCommand> verifications) {
    this.verifications = verifications;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UpdateContactCommand updateContactCommand = (UpdateContactCommand) o;
    return Objects.equals(this.brand, updateContactCommand.brand) &&
        Objects.equals(this.city, updateContactCommand.city) &&
        Objects.equals(this.country, updateContactCommand.country) &&
        Objects.equals(this.email, updateContactCommand.email) &&
        Objects.equals(this.fax, updateContactCommand.fax) &&
        Objects.equals(this.name, updateContactCommand.name) &&
        Objects.equals(this.organization, updateContactCommand.organization) &&
        Objects.equals(this.addressLine, updateContactCommand.addressLine) &&
        Objects.equals(this.postalCode, updateContactCommand.postalCode) &&
        Objects.equals(this.state, updateContactCommand.state) &&
        Objects.equals(this.voice, updateContactCommand.voice) &&
        Objects.equals(this.validations, updateContactCommand.validations) &&
        Objects.equals(this.designatedAgent, updateContactCommand.designatedAgent) &&
        Objects.equals(this.disclosedFields, updateContactCommand.disclosedFields) &&
        Objects.equals(this.verifications, updateContactCommand.verifications);
  }

  @Override
  public int hashCode() {
    return Objects.hash(brand, city, country, email, fax, name, organization, addressLine, postalCode, state, voice, validations, designatedAgent, disclosedFields, verifications);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateContactCommand {\n");
    sb.append("    brand: ").append(toIndentedString(brand)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    fax: ").append(toIndentedString(fax)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    addressLine: ").append(toIndentedString(addressLine)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    voice: ").append(toIndentedString(voice)).append("\n");
    sb.append("    validations: ").append(toIndentedString(validations)).append("\n");
    sb.append("    designatedAgent: ").append(toIndentedString(designatedAgent)).append("\n");
    sb.append("    disclosedFields: ").append(toIndentedString(disclosedFields)).append("\n");
    sb.append("    verifications: ").append(toIndentedString(verifications)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("brand", "city", "country", "email", "fax", "name", "organization", "addressLine", "postalCode", "state", "voice", "validations", "designatedAgent", "disclosedFields", "verifications"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to UpdateContactCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!UpdateContactCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in UpdateContactCommand is not found in the empty JSON string", UpdateContactCommand.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("brand") != null && !jsonObj.get("brand").isJsonNull()) && !jsonObj.get("brand").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `brand` to be a primitive type in the JSON string but got `%s`", jsonObj.get("brand").toString()));
      }
      if ((jsonObj.get("city") != null && !jsonObj.get("city").isJsonNull()) && !jsonObj.get("city").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `city` to be a primitive type in the JSON string but got `%s`", jsonObj.get("city").toString()));
      }
      if ((jsonObj.get("country") != null && !jsonObj.get("country").isJsonNull()) && !jsonObj.get("country").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `country` to be a primitive type in the JSON string but got `%s`", jsonObj.get("country").toString()));
      }
      if ((jsonObj.get("email") != null && !jsonObj.get("email").isJsonNull()) && !jsonObj.get("email").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `email` to be a primitive type in the JSON string but got `%s`", jsonObj.get("email").toString()));
      }
      if ((jsonObj.get("fax") != null && !jsonObj.get("fax").isJsonNull()) && !jsonObj.get("fax").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fax` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fax").toString()));
      }
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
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
      if ((jsonObj.get("state") != null && !jsonObj.get("state").isJsonNull()) && !jsonObj.get("state").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `state` to be a primitive type in the JSON string but got `%s`", jsonObj.get("state").toString()));
      }
      if ((jsonObj.get("voice") != null && !jsonObj.get("voice").isJsonNull()) && !jsonObj.get("voice").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `voice` to be a primitive type in the JSON string but got `%s`", jsonObj.get("voice").toString()));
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
            ContactValidationCommand.validateJsonElement(jsonArrayvalidations.get(i));
          };
        }
      }
      // validate the optional field `designatedAgent`
      if (jsonObj.get("designatedAgent") != null && !jsonObj.get("designatedAgent").isJsonNull()) {
        ApprovalType.validateJsonElement(jsonObj.get("designatedAgent"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("disclosedFields") != null && !jsonObj.get("disclosedFields").isJsonNull() && !jsonObj.get("disclosedFields").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `disclosedFields` to be an array in the JSON string but got `%s`", jsonObj.get("disclosedFields").toString()));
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
            ContactVerificationCommand.validateJsonElement(jsonArrayverifications.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!UpdateContactCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'UpdateContactCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<UpdateContactCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(UpdateContactCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<UpdateContactCommand>() {
           @Override
           public void write(JsonWriter out, UpdateContactCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public UpdateContactCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

