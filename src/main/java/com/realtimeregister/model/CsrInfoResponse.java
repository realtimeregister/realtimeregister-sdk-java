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
import com.realtimeregister.model.PublicKeyAlgorithm;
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
 * The decoded contents of a Certificate Signing Request.
 */

public class CsrInfoResponse {
  static final String SERIALIZED_NAME_SUBJECT = "subject";
  @SerializedName(SERIALIZED_NAME_SUBJECT)
  @Nullable
  private String subject;

  static final String SERIALIZED_NAME_COUNTRY = "country";
  @SerializedName(SERIALIZED_NAME_COUNTRY)
  @Nullable
  private String country;

  static final String SERIALIZED_NAME_STATE = "state";
  @SerializedName(SERIALIZED_NAME_STATE)
  @Nullable
  private String state;

  static final String SERIALIZED_NAME_LOCALITY = "locality";
  @SerializedName(SERIALIZED_NAME_LOCALITY)
  @Nullable
  private String locality;

  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  @Nullable
  private String organization;

  static final String SERIALIZED_NAME_ORGANIZATIONAL_UNIT = "organizationalUnit";
  @SerializedName(SERIALIZED_NAME_ORGANIZATIONAL_UNIT)
  @Nullable
  private String organizationalUnit;

  static final String SERIALIZED_NAME_COMMON_NAME = "commonName";
  @SerializedName(SERIALIZED_NAME_COMMON_NAME)
  @Nullable
  private String commonName;

  static final String SERIALIZED_NAME_PUBLIC_KEY_SIZE = "publicKeySize";
  @SerializedName(SERIALIZED_NAME_PUBLIC_KEY_SIZE)
  @Nullable
  private Integer publicKeySize;

  static final String SERIALIZED_NAME_PUBLIC_KEY_ALGORITHM = "publicKeyAlgorithm";
  @SerializedName(SERIALIZED_NAME_PUBLIC_KEY_ALGORITHM)
  @Nullable
  private PublicKeyAlgorithm publicKeyAlgorithm;

  static final String SERIALIZED_NAME_STREET = "street";
  @SerializedName(SERIALIZED_NAME_STREET)
  @Nullable
  private List<String> street;

  static final String SERIALIZED_NAME_POSTAL_CODE = "postalCode";
  @SerializedName(SERIALIZED_NAME_POSTAL_CODE)
  @Nullable
  private String postalCode;

  static final String SERIALIZED_NAME_EMAIL_ADDRESS = "emailAddress";
  @SerializedName(SERIALIZED_NAME_EMAIL_ADDRESS)
  @Nullable
  private String emailAddress;

  static final String SERIALIZED_NAME_ALT_NAMES = "altNames";
  @SerializedName(SERIALIZED_NAME_ALT_NAMES)
  @Nullable
  private List<String> altNames;

  static final String SERIALIZED_NAME_MD5 = "md5";
  @SerializedName(SERIALIZED_NAME_MD5)
  @Nullable
  private String md5;

  static final String SERIALIZED_NAME_SHA256 = "sha256";
  @SerializedName(SERIALIZED_NAME_SHA256)
  @Nullable
  private String sha256;

  public CsrInfoResponse() {
  }

  public CsrInfoResponse subject(@Nullable String subject) {
    this.subject = subject;
    return this;
  }

  /**
   * Get subject
   * @return subject
   */
  @Nullable
  public String getSubject() {
    return subject;
  }

  public void setSubject(@Nullable String subject) {
    this.subject = subject;
  }


  public CsrInfoResponse country(@Nullable String country) {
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


  public CsrInfoResponse state(@Nullable String state) {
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


  public CsrInfoResponse locality(@Nullable String locality) {
    this.locality = locality;
    return this;
  }

  /**
   * Get locality
   * @return locality
   */
  @Nullable
  public String getLocality() {
    return locality;
  }

  public void setLocality(@Nullable String locality) {
    this.locality = locality;
  }


  public CsrInfoResponse organization(@Nullable String organization) {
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


  public CsrInfoResponse organizationalUnit(@Nullable String organizationalUnit) {
    this.organizationalUnit = organizationalUnit;
    return this;
  }

  /**
   * Get organizationalUnit
   * @return organizationalUnit
   */
  @Nullable
  public String getOrganizationalUnit() {
    return organizationalUnit;
  }

  public void setOrganizationalUnit(@Nullable String organizationalUnit) {
    this.organizationalUnit = organizationalUnit;
  }


  public CsrInfoResponse commonName(@Nullable String commonName) {
    this.commonName = commonName;
    return this;
  }

  /**
   * Get commonName
   * @return commonName
   */
  @Nullable
  public String getCommonName() {
    return commonName;
  }

  public void setCommonName(@Nullable String commonName) {
    this.commonName = commonName;
  }


  public CsrInfoResponse publicKeySize(@Nullable Integer publicKeySize) {
    this.publicKeySize = publicKeySize;
    return this;
  }

  /**
   * The public key size, in bits
   * @return publicKeySize
   */
  @Nullable
  public Integer getPublicKeySize() {
    return publicKeySize;
  }

  public void setPublicKeySize(@Nullable Integer publicKeySize) {
    this.publicKeySize = publicKeySize;
  }


  public CsrInfoResponse publicKeyAlgorithm(@Nullable PublicKeyAlgorithm publicKeyAlgorithm) {
    this.publicKeyAlgorithm = publicKeyAlgorithm;
    return this;
  }

  /**
   * Get publicKeyAlgorithm
   * @return publicKeyAlgorithm
   */
  @Nullable
  public PublicKeyAlgorithm getPublicKeyAlgorithm() {
    return publicKeyAlgorithm;
  }

  public void setPublicKeyAlgorithm(@Nullable PublicKeyAlgorithm publicKeyAlgorithm) {
    this.publicKeyAlgorithm = publicKeyAlgorithm;
  }


  public CsrInfoResponse street(@Nullable List<String> street) {
    this.street = street;
    return this;
  }

  public CsrInfoResponse addStreetItem(String streetItem) {
    if (this.street == null) {
      this.street = new ArrayList<>();
    }
    this.street.add(streetItem);
    return this;
  }

  /**
   * Get street
   * @return street
   */
  @Nullable
  public List<String> getStreet() {
    return street;
  }

  public void setStreet(@Nullable List<String> street) {
    this.street = street;
  }


  public CsrInfoResponse postalCode(@Nullable String postalCode) {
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


  public CsrInfoResponse emailAddress(@Nullable String emailAddress) {
    this.emailAddress = emailAddress;
    return this;
  }

  /**
   * Get emailAddress
   * @return emailAddress
   */
  @Nullable
  public String getEmailAddress() {
    return emailAddress;
  }

  public void setEmailAddress(@Nullable String emailAddress) {
    this.emailAddress = emailAddress;
  }


  public CsrInfoResponse altNames(@Nullable List<String> altNames) {
    this.altNames = altNames;
    return this;
  }

  public CsrInfoResponse addAltNamesItem(String altNamesItem) {
    if (this.altNames == null) {
      this.altNames = new ArrayList<>();
    }
    this.altNames.add(altNamesItem);
    return this;
  }

  /**
   * Get altNames
   * @return altNames
   */
  @Nullable
  public List<String> getAltNames() {
    return altNames;
  }

  public void setAltNames(@Nullable List<String> altNames) {
    this.altNames = altNames;
  }


  public CsrInfoResponse md5(@Nullable String md5) {
    this.md5 = md5;
    return this;
  }

  /**
   * Get md5
   * @return md5
   */
  @Nullable
  public String getMd5() {
    return md5;
  }

  public void setMd5(@Nullable String md5) {
    this.md5 = md5;
  }


  public CsrInfoResponse sha256(@Nullable String sha256) {
    this.sha256 = sha256;
    return this;
  }

  /**
   * Get sha256
   * @return sha256
   */
  @Nullable
  public String getSha256() {
    return sha256;
  }

  public void setSha256(@Nullable String sha256) {
    this.sha256 = sha256;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CsrInfoResponse csrInfoResponse = (CsrInfoResponse) o;
    return Objects.equals(this.subject, csrInfoResponse.subject) &&
        Objects.equals(this.country, csrInfoResponse.country) &&
        Objects.equals(this.state, csrInfoResponse.state) &&
        Objects.equals(this.locality, csrInfoResponse.locality) &&
        Objects.equals(this.organization, csrInfoResponse.organization) &&
        Objects.equals(this.organizationalUnit, csrInfoResponse.organizationalUnit) &&
        Objects.equals(this.commonName, csrInfoResponse.commonName) &&
        Objects.equals(this.publicKeySize, csrInfoResponse.publicKeySize) &&
        Objects.equals(this.publicKeyAlgorithm, csrInfoResponse.publicKeyAlgorithm) &&
        Objects.equals(this.street, csrInfoResponse.street) &&
        Objects.equals(this.postalCode, csrInfoResponse.postalCode) &&
        Objects.equals(this.emailAddress, csrInfoResponse.emailAddress) &&
        Objects.equals(this.altNames, csrInfoResponse.altNames) &&
        Objects.equals(this.md5, csrInfoResponse.md5) &&
        Objects.equals(this.sha256, csrInfoResponse.sha256);
  }

  @Override
  public int hashCode() {
    return Objects.hash(subject, country, state, locality, organization, organizationalUnit, commonName, publicKeySize, publicKeyAlgorithm, street, postalCode, emailAddress, altNames, md5, sha256);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CsrInfoResponse {\n");
    sb.append("    subject: ").append(toIndentedString(subject)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    locality: ").append(toIndentedString(locality)).append("\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    organizationalUnit: ").append(toIndentedString(organizationalUnit)).append("\n");
    sb.append("    commonName: ").append(toIndentedString(commonName)).append("\n");
    sb.append("    publicKeySize: ").append(toIndentedString(publicKeySize)).append("\n");
    sb.append("    publicKeyAlgorithm: ").append(toIndentedString(publicKeyAlgorithm)).append("\n");
    sb.append("    street: ").append(toIndentedString(street)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    emailAddress: ").append(toIndentedString(emailAddress)).append("\n");
    sb.append("    altNames: ").append(toIndentedString(altNames)).append("\n");
    sb.append("    md5: ").append(toIndentedString(md5)).append("\n");
    sb.append("    sha256: ").append(toIndentedString(sha256)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("subject", "country", "state", "locality", "organization", "organizationalUnit", "commonName", "publicKeySize", "publicKeyAlgorithm", "street", "postalCode", "emailAddress", "altNames", "md5", "sha256"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CsrInfoResponse
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CsrInfoResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CsrInfoResponse is not found in the empty JSON string", CsrInfoResponse.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("subject") != null && !jsonObj.get("subject").isJsonNull()) && !jsonObj.get("subject").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `subject` to be a primitive type in the JSON string but got `%s`", jsonObj.get("subject").toString()));
      }
      if ((jsonObj.get("country") != null && !jsonObj.get("country").isJsonNull()) && !jsonObj.get("country").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `country` to be a primitive type in the JSON string but got `%s`", jsonObj.get("country").toString()));
      }
      if ((jsonObj.get("state") != null && !jsonObj.get("state").isJsonNull()) && !jsonObj.get("state").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `state` to be a primitive type in the JSON string but got `%s`", jsonObj.get("state").toString()));
      }
      if ((jsonObj.get("locality") != null && !jsonObj.get("locality").isJsonNull()) && !jsonObj.get("locality").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `locality` to be a primitive type in the JSON string but got `%s`", jsonObj.get("locality").toString()));
      }
      if ((jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) && !jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      if ((jsonObj.get("organizationalUnit") != null && !jsonObj.get("organizationalUnit").isJsonNull()) && !jsonObj.get("organizationalUnit").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organizationalUnit` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organizationalUnit").toString()));
      }
      if ((jsonObj.get("commonName") != null && !jsonObj.get("commonName").isJsonNull()) && !jsonObj.get("commonName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `commonName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("commonName").toString()));
      }
      // validate the optional field `publicKeyAlgorithm`
      if (jsonObj.get("publicKeyAlgorithm") != null && !jsonObj.get("publicKeyAlgorithm").isJsonNull()) {
        PublicKeyAlgorithm.validateJsonElement(jsonObj.get("publicKeyAlgorithm"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("street") != null && !jsonObj.get("street").isJsonNull() && !jsonObj.get("street").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `street` to be an array in the JSON string but got `%s`", jsonObj.get("street").toString()));
      }
      if ((jsonObj.get("postalCode") != null && !jsonObj.get("postalCode").isJsonNull()) && !jsonObj.get("postalCode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `postalCode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("postalCode").toString()));
      }
      if ((jsonObj.get("emailAddress") != null && !jsonObj.get("emailAddress").isJsonNull()) && !jsonObj.get("emailAddress").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `emailAddress` to be a primitive type in the JSON string but got `%s`", jsonObj.get("emailAddress").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("altNames") != null && !jsonObj.get("altNames").isJsonNull() && !jsonObj.get("altNames").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `altNames` to be an array in the JSON string but got `%s`", jsonObj.get("altNames").toString()));
      }
      if ((jsonObj.get("md5") != null && !jsonObj.get("md5").isJsonNull()) && !jsonObj.get("md5").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `md5` to be a primitive type in the JSON string but got `%s`", jsonObj.get("md5").toString()));
      }
      if ((jsonObj.get("sha256") != null && !jsonObj.get("sha256").isJsonNull()) && !jsonObj.get("sha256").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `sha256` to be a primitive type in the JSON string but got `%s`", jsonObj.get("sha256").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!CsrInfoResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CsrInfoResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CsrInfoResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CsrInfoResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<CsrInfoResponse>() {
           @Override
           public void write(JsonWriter out, CsrInfoResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CsrInfoResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

