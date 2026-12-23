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
import com.realtimeregister.model.CertificateType;
import com.realtimeregister.model.SslValidationType;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
 * An SSL certificate in an expiry report
 */

public class SslCertificatePayload {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @Nullable
  private Long id;

  static final String SERIALIZED_NAME_VALIDATION_TYPE = "validationType";
  @SerializedName(SERIALIZED_NAME_VALIDATION_TYPE)
  @Nullable
  private SslValidationType validationType;

  static final String SERIALIZED_NAME_CERTIFICATE_TYPE = "certificateType";
  @SerializedName(SERIALIZED_NAME_CERTIFICATE_TYPE)
  @Nullable
  private CertificateType certificateType;

  static final String SERIALIZED_NAME_PRODUCT = "product";
  @SerializedName(SERIALIZED_NAME_PRODUCT)
  @Nullable
  private String product;

  static final String SERIALIZED_NAME_DOMAIN_NAME = "domainName";
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAME)
  @Nullable
  private String domainName;

  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  @Nullable
  private String organization;

  static final String SERIALIZED_NAME_ADDRESS_LINE = "addressLine";
  @SerializedName(SERIALIZED_NAME_ADDRESS_LINE)
  @Nullable
  private List<String> addressLine;

  static final String SERIALIZED_NAME_CITY = "city";
  @SerializedName(SERIALIZED_NAME_CITY)
  @Nullable
  private String city;

  static final String SERIALIZED_NAME_STATE = "state";
  @SerializedName(SERIALIZED_NAME_STATE)
  @Nullable
  private String state;

  static final String SERIALIZED_NAME_POSTAL_CODE = "postalCode";
  @SerializedName(SERIALIZED_NAME_POSTAL_CODE)
  @Nullable
  private String postalCode;

  static final String SERIALIZED_NAME_COUNTRY = "country";
  @SerializedName(SERIALIZED_NAME_COUNTRY)
  @Nullable
  private String country;

  static final String SERIALIZED_NAME_PROPERTIES = "properties";
  @SerializedName(SERIALIZED_NAME_PROPERTIES)
  @Nullable
  private Map<String, String> properties;

  static final String SERIALIZED_NAME_PROVIDER_ID = "providerId";
  @SerializedName(SERIALIZED_NAME_PROVIDER_ID)
  @Nullable
  private String providerId;

  static final String SERIALIZED_NAME_EXPIRY_DATE = "expiryDate";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE)
  @Nullable
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_START_DATE = "startDate";
  @SerializedName(SERIALIZED_NAME_START_DATE)
  @Nullable
  private OffsetDateTime startDate;

  static final String SERIALIZED_NAME_SUBSCRIPTION_END_DATE = "subscriptionEndDate";
  @SerializedName(SERIALIZED_NAME_SUBSCRIPTION_END_DATE)
  @Nullable
  private OffsetDateTime subscriptionEndDate;

  public SslCertificatePayload() {
  }

  public SslCertificatePayload id(@Nullable Long id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the certificate
   * @return id
   */
  @Nullable
  public Long getId() {
    return id;
  }

  public void setId(@Nullable Long id) {
    this.id = id;
  }


  public SslCertificatePayload validationType(@Nullable SslValidationType validationType) {
    this.validationType = validationType;
    return this;
  }

  /**
   * The validation type of the certificate
   * @return validationType
   */
  @Nullable
  public SslValidationType getValidationType() {
    return validationType;
  }

  public void setValidationType(@Nullable SslValidationType validationType) {
    this.validationType = validationType;
  }


  public SslCertificatePayload certificateType(@Nullable CertificateType certificateType) {
    this.certificateType = certificateType;
    return this;
  }

  /**
   * The type of the certificate
   * @return certificateType
   */
  @Nullable
  public CertificateType getCertificateType() {
    return certificateType;
  }

  public void setCertificateType(@Nullable CertificateType certificateType) {
    this.certificateType = certificateType;
  }


  public SslCertificatePayload product(@Nullable String product) {
    this.product = product;
    return this;
  }

  /**
   * The product of the certificate
   * @return product
   */
  @Nullable
  public String getProduct() {
    return product;
  }

  public void setProduct(@Nullable String product) {
    this.product = product;
  }


  public SslCertificatePayload domainName(@Nullable String domainName) {
    this.domainName = domainName;
    return this;
  }

  /**
   * The domain name of the certificate
   * @return domainName
   */
  @Nullable
  public String getDomainName() {
    return domainName;
  }

  public void setDomainName(@Nullable String domainName) {
    this.domainName = domainName;
  }


  public SslCertificatePayload organization(@Nullable String organization) {
    this.organization = organization;
    return this;
  }

  /**
   * The organization of the certificate
   * @return organization
   */
  @Nullable
  public String getOrganization() {
    return organization;
  }

  public void setOrganization(@Nullable String organization) {
    this.organization = organization;
  }


  public SslCertificatePayload addressLine(@Nullable List<String> addressLine) {
    this.addressLine = addressLine;
    return this;
  }

  public SslCertificatePayload addAddressLineItem(String addressLineItem) {
    if (this.addressLine == null) {
      this.addressLine = new ArrayList<>();
    }
    this.addressLine.add(addressLineItem);
    return this;
  }

  /**
   * The address lines of the organization
   * @return addressLine
   */
  @Nullable
  public List<String> getAddressLine() {
    return addressLine;
  }

  public void setAddressLine(@Nullable List<String> addressLine) {
    this.addressLine = addressLine;
  }


  public SslCertificatePayload city(@Nullable String city) {
    this.city = city;
    return this;
  }

  /**
   * The city of the organization
   * @return city
   */
  @Nullable
  public String getCity() {
    return city;
  }

  public void setCity(@Nullable String city) {
    this.city = city;
  }


  public SslCertificatePayload state(@Nullable String state) {
    this.state = state;
    return this;
  }

  /**
   * The state of the organization
   * @return state
   */
  @Nullable
  public String getState() {
    return state;
  }

  public void setState(@Nullable String state) {
    this.state = state;
  }


  public SslCertificatePayload postalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * The postal code of the organization
   * @return postalCode
   */
  @Nullable
  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
  }


  public SslCertificatePayload country(@Nullable String country) {
    this.country = country;
    return this;
  }

  /**
   * The ISO 3166-1 alpha-2 country code of the organization
   * @return country
   */
  @Nullable
  public String getCountry() {
    return country;
  }

  public void setCountry(@Nullable String country) {
    this.country = country;
  }


  public SslCertificatePayload properties(@Nullable Map<String, String> properties) {
    this.properties = properties;
    return this;
  }

  public SslCertificatePayload putPropertiesItem(String key, String propertiesItem) {
    if (this.properties == null) {
      this.properties = new HashMap<>();
    }
    this.properties.put(key, propertiesItem);
    return this;
  }

  /**
   * The additional properties of the certificate
   * @return properties
   */
  @Nullable
  public Map<String, String> getProperties() {
    return properties;
  }

  public void setProperties(@Nullable Map<String, String> properties) {
    this.properties = properties;
  }


  public SslCertificatePayload providerId(@Nullable String providerId) {
    this.providerId = providerId;
    return this;
  }

  /**
   * The ID of the certificate at the provider
   * @return providerId
   */
  @Nullable
  public String getProviderId() {
    return providerId;
  }

  public void setProviderId(@Nullable String providerId) {
    this.providerId = providerId;
  }


  public SslCertificatePayload expiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * The end of the validity period of the certificate
   * @return expiryDate
   */
  @Nullable
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public SslCertificatePayload startDate(@Nullable OffsetDateTime startDate) {
    this.startDate = startDate;
    return this;
  }

  /**
   * The start of the validity period of the certificate
   * @return startDate
   */
  @Nullable
  public OffsetDateTime getStartDate() {
    return startDate;
  }

  public void setStartDate(@Nullable OffsetDateTime startDate) {
    this.startDate = startDate;
  }


  public SslCertificatePayload subscriptionEndDate(@Nullable OffsetDateTime subscriptionEndDate) {
    this.subscriptionEndDate = subscriptionEndDate;
    return this;
  }

  /**
   * The end of the subscription of the certificate
   * @return subscriptionEndDate
   */
  @Nullable
  public OffsetDateTime getSubscriptionEndDate() {
    return subscriptionEndDate;
  }

  public void setSubscriptionEndDate(@Nullable OffsetDateTime subscriptionEndDate) {
    this.subscriptionEndDate = subscriptionEndDate;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SslCertificatePayload sslCertificatePayload = (SslCertificatePayload) o;
    return Objects.equals(this.id, sslCertificatePayload.id) &&
        Objects.equals(this.validationType, sslCertificatePayload.validationType) &&
        Objects.equals(this.certificateType, sslCertificatePayload.certificateType) &&
        Objects.equals(this.product, sslCertificatePayload.product) &&
        Objects.equals(this.domainName, sslCertificatePayload.domainName) &&
        Objects.equals(this.organization, sslCertificatePayload.organization) &&
        Objects.equals(this.addressLine, sslCertificatePayload.addressLine) &&
        Objects.equals(this.city, sslCertificatePayload.city) &&
        Objects.equals(this.state, sslCertificatePayload.state) &&
        Objects.equals(this.postalCode, sslCertificatePayload.postalCode) &&
        Objects.equals(this.country, sslCertificatePayload.country) &&
        Objects.equals(this.properties, sslCertificatePayload.properties) &&
        Objects.equals(this.providerId, sslCertificatePayload.providerId) &&
        Objects.equals(this.expiryDate, sslCertificatePayload.expiryDate) &&
        Objects.equals(this.startDate, sslCertificatePayload.startDate) &&
        Objects.equals(this.subscriptionEndDate, sslCertificatePayload.subscriptionEndDate);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, validationType, certificateType, product, domainName, organization, addressLine, city, state, postalCode, country, properties, providerId, expiryDate, startDate, subscriptionEndDate);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SslCertificatePayload {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    validationType: ").append(toIndentedString(validationType)).append("\n");
    sb.append("    certificateType: ").append(toIndentedString(certificateType)).append("\n");
    sb.append("    product: ").append(toIndentedString(product)).append("\n");
    sb.append("    domainName: ").append(toIndentedString(domainName)).append("\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    addressLine: ").append(toIndentedString(addressLine)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    properties: ").append(toIndentedString(properties)).append("\n");
    sb.append("    providerId: ").append(toIndentedString(providerId)).append("\n");
    sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
    sb.append("    startDate: ").append(toIndentedString(startDate)).append("\n");
    sb.append("    subscriptionEndDate: ").append(toIndentedString(subscriptionEndDate)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "validationType", "certificateType", "product", "domainName", "organization", "addressLine", "city", "state", "postalCode", "country", "properties", "providerId", "expiryDate", "startDate", "subscriptionEndDate"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SslCertificatePayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SslCertificatePayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SslCertificatePayload is not found in the empty JSON string", SslCertificatePayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `validationType`
      if (jsonObj.get("validationType") != null && !jsonObj.get("validationType").isJsonNull()) {
        SslValidationType.validateJsonElement(jsonObj.get("validationType"));
      }
      // validate the optional field `certificateType`
      if (jsonObj.get("certificateType") != null && !jsonObj.get("certificateType").isJsonNull()) {
        CertificateType.validateJsonElement(jsonObj.get("certificateType"));
      }
      if ((jsonObj.get("product") != null && !jsonObj.get("product").isJsonNull()) && !jsonObj.get("product").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `product` to be a primitive type in the JSON string but got `%s`", jsonObj.get("product").toString()));
      }
      if ((jsonObj.get("domainName") != null && !jsonObj.get("domainName").isJsonNull()) && !jsonObj.get("domainName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("domainName").toString()));
      }
      if ((jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) && !jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("addressLine") != null && !jsonObj.get("addressLine").isJsonNull() && !jsonObj.get("addressLine").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `addressLine` to be an array in the JSON string but got `%s`", jsonObj.get("addressLine").toString()));
      }
      if ((jsonObj.get("city") != null && !jsonObj.get("city").isJsonNull()) && !jsonObj.get("city").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `city` to be a primitive type in the JSON string but got `%s`", jsonObj.get("city").toString()));
      }
      if ((jsonObj.get("state") != null && !jsonObj.get("state").isJsonNull()) && !jsonObj.get("state").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `state` to be a primitive type in the JSON string but got `%s`", jsonObj.get("state").toString()));
      }
      if ((jsonObj.get("postalCode") != null && !jsonObj.get("postalCode").isJsonNull()) && !jsonObj.get("postalCode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `postalCode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("postalCode").toString()));
      }
      if ((jsonObj.get("country") != null && !jsonObj.get("country").isJsonNull()) && !jsonObj.get("country").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `country` to be a primitive type in the JSON string but got `%s`", jsonObj.get("country").toString()));
      }
      if ((jsonObj.get("providerId") != null && !jsonObj.get("providerId").isJsonNull()) && !jsonObj.get("providerId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `providerId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("providerId").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SslCertificatePayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SslCertificatePayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SslCertificatePayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SslCertificatePayload.class));

       return (TypeAdapter<T>) new TypeAdapter<SslCertificatePayload>() {
           @Override
           public void write(JsonWriter out, SslCertificatePayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SslCertificatePayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

