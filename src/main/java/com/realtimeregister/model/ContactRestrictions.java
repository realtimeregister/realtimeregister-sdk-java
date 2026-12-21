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
import com.realtimeregister.model.ContactScope;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashSet;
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
 * Restrictions on a domain contact
 */

public class ContactRestrictions {
  static final String SERIALIZED_NAME_MIN = "min";
  @SerializedName(SERIALIZED_NAME_MIN)
  private Integer min;

  static final String SERIALIZED_NAME_MAX = "max";
  @SerializedName(SERIALIZED_NAME_MAX)
  private Integer max;

  static final String SERIALIZED_NAME_REQUIRED = "required";
  @SerializedName(SERIALIZED_NAME_REQUIRED)
  private Boolean required;

  static final String SERIALIZED_NAME_ORGANIZATION_REQUIRED = "organizationRequired";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION_REQUIRED)
  private Boolean organizationRequired;

  static final String SERIALIZED_NAME_ORGANIZATION_ALLOWED = "organizationAllowed";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION_ALLOWED)
  private Boolean organizationAllowed;

  static final String SERIALIZED_NAME_ALLOWED_COUNTRIES = "allowedCountries";
  @SerializedName(SERIALIZED_NAME_ALLOWED_COUNTRIES)
  @Nullable
  private Set<String> allowedCountries;

  static final String SERIALIZED_NAME_SCOPE = "scope";
  @SerializedName(SERIALIZED_NAME_SCOPE)
  private ContactScope scope;

  public ContactRestrictions() {
  }

  public ContactRestrictions min(Integer min) {
    this.min = min;
    return this;
  }

  /**
   * Minimum amount of contacts to be supplied
   * @return min
   */
  public Integer getMin() {
    return min;
  }

  public void setMin(Integer min) {
    this.min = min;
  }


  public ContactRestrictions max(Integer max) {
    this.max = max;
    return this;
  }

  /**
   * Maximum amount of contacts to be supplied
   * @return max
   */
  public Integer getMax() {
    return max;
  }

  public void setMax(Integer max) {
    this.max = max;
  }


  public ContactRestrictions required(Boolean required) {
    this.required = required;
    return this;
  }

  /**
   * Whether the contact is required
   * @return required
   */
  public Boolean getRequired() {
    return required;
  }

  public void setRequired(Boolean required) {
    this.required = required;
  }


  public ContactRestrictions organizationRequired(Boolean organizationRequired) {
    this.organizationRequired = organizationRequired;
    return this;
  }

  /**
   * Is the contact required to be an organization
   * @return organizationRequired
   */
  public Boolean getOrganizationRequired() {
    return organizationRequired;
  }

  public void setOrganizationRequired(Boolean organizationRequired) {
    this.organizationRequired = organizationRequired;
  }


  public ContactRestrictions organizationAllowed(Boolean organizationAllowed) {
    this.organizationAllowed = organizationAllowed;
    return this;
  }

  /**
   * Is the contact allowed to be an organization
   * @return organizationAllowed
   */
  public Boolean getOrganizationAllowed() {
    return organizationAllowed;
  }

  public void setOrganizationAllowed(Boolean organizationAllowed) {
    this.organizationAllowed = organizationAllowed;
  }


  public ContactRestrictions allowedCountries(@Nullable Set<String> allowedCountries) {
    this.allowedCountries = allowedCountries;
    return this;
  }

  public ContactRestrictions addAllowedCountriesItem(String allowedCountriesItem) {
    if (this.allowedCountries == null) {
      this.allowedCountries = new LinkedHashSet<>();
    }
    this.allowedCountries.add(allowedCountriesItem);
    return this;
  }

  /**
   * The countries allowed for the contact
   * @return allowedCountries
   */
  @Nullable
  public Set<String> getAllowedCountries() {
    return allowedCountries;
  }

  public void setAllowedCountries(@Nullable Set<String> allowedCountries) {
    this.allowedCountries = allowedCountries;
  }


  public ContactRestrictions scope(ContactScope scope) {
    this.scope = scope;
    return this;
  }

  /**
   * The scope for the usage of this contact
   * @return scope
   */
  public ContactScope getScope() {
    return scope;
  }

  public void setScope(ContactScope scope) {
    this.scope = scope;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ContactRestrictions contactRestrictions = (ContactRestrictions) o;
    return Objects.equals(this.min, contactRestrictions.min) &&
        Objects.equals(this.max, contactRestrictions.max) &&
        Objects.equals(this.required, contactRestrictions.required) &&
        Objects.equals(this.organizationRequired, contactRestrictions.organizationRequired) &&
        Objects.equals(this.organizationAllowed, contactRestrictions.organizationAllowed) &&
        Objects.equals(this.allowedCountries, contactRestrictions.allowedCountries) &&
        Objects.equals(this.scope, contactRestrictions.scope);
  }

  @Override
  public int hashCode() {
    return Objects.hash(min, max, required, organizationRequired, organizationAllowed, allowedCountries, scope);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ContactRestrictions {\n");
    sb.append("    min: ").append(toIndentedString(min)).append("\n");
    sb.append("    max: ").append(toIndentedString(max)).append("\n");
    sb.append("    required: ").append(toIndentedString(required)).append("\n");
    sb.append("    organizationRequired: ").append(toIndentedString(organizationRequired)).append("\n");
    sb.append("    organizationAllowed: ").append(toIndentedString(organizationAllowed)).append("\n");
    sb.append("    allowedCountries: ").append(toIndentedString(allowedCountries)).append("\n");
    sb.append("    scope: ").append(toIndentedString(scope)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("min", "max", "required", "organizationRequired", "organizationAllowed", "allowedCountries", "scope"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("min", "max", "required", "organizationRequired", "organizationAllowed", "scope"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ContactRestrictions
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ContactRestrictions.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ContactRestrictions is not found in the empty JSON string", ContactRestrictions.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ContactRestrictions.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the optional json data is an array if present
      if (jsonObj.get("allowedCountries") != null && !jsonObj.get("allowedCountries").isJsonNull() && !jsonObj.get("allowedCountries").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `allowedCountries` to be an array in the JSON string but got `%s`", jsonObj.get("allowedCountries").toString()));
      }
      // validate the required field `scope`
      ContactScope.validateJsonElement(jsonObj.get("scope"));
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ContactRestrictions.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ContactRestrictions' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ContactRestrictions> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ContactRestrictions.class));

       return (TypeAdapter<T>) new TypeAdapter<ContactRestrictions>() {
           @Override
           public void write(JsonWriter out, ContactRestrictions value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ContactRestrictions read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

