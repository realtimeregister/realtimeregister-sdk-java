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
import com.realtimeregister.model.CertificateStatus;
import com.realtimeregister.model.CertificateType;
import com.realtimeregister.model.PublicKeyAlgorithm;
import com.realtimeregister.model.SslProvider;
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
 * An SSL certificate
 */

public class Certificate {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  private Long id;

  static final String SERIALIZED_NAME_PROVIDER = "provider";
  @SerializedName(SERIALIZED_NAME_PROVIDER)
  @Nullable
  private SslProvider provider;

  static final String SERIALIZED_NAME_CONTACT = "contact";
  @SerializedName(SERIALIZED_NAME_CONTACT)
  @Nullable
  private String contact;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  static final String SERIALIZED_NAME_VALIDATION_TYPE = "validationType";
  @SerializedName(SERIALIZED_NAME_VALIDATION_TYPE)
  private SslValidationType validationType;

  static final String SERIALIZED_NAME_CERTIFICATE_TYPE = "certificateType";
  @SerializedName(SERIALIZED_NAME_CERTIFICATE_TYPE)
  private CertificateType certificateType;

  static final String SERIALIZED_NAME_PRODUCT = "product";
  @SerializedName(SERIALIZED_NAME_PRODUCT)
  private String product;

  static final String SERIALIZED_NAME_CSR = "csr";
  @SerializedName(SERIALIZED_NAME_CSR)
  @Nullable
  private String csr;

  static final String SERIALIZED_NAME_DOMAIN_NAME = "domainName";
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAME)
  private String domainName;

  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  @Nullable
  private String organization;

  static final String SERIALIZED_NAME_DEPARTMENT = "department";
  @SerializedName(SERIALIZED_NAME_DEPARTMENT)
  @Nullable
  private String department;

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

  static final String SERIALIZED_NAME_COC = "coc";
  @SerializedName(SERIALIZED_NAME_COC)
  @Nullable
  private String coc;

  static final String SERIALIZED_NAME_PROPERTIES = "properties";
  @SerializedName(SERIALIZED_NAME_PROPERTIES)
  @Nullable
  private Map<String, String> properties;

  static final String SERIALIZED_NAME_PROVIDER_ID = "providerId";
  @SerializedName(SERIALIZED_NAME_PROVIDER_ID)
  @Nullable
  private String providerId;

  static final String SERIALIZED_NAME_PROCESS = "process";
  @SerializedName(SERIALIZED_NAME_PROCESS)
  @Nullable
  private Long process;

  static final String SERIALIZED_NAME_EXPIRY_DATE = "expiryDate";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE)
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_START_DATE = "startDate";
  @SerializedName(SERIALIZED_NAME_START_DATE)
  private OffsetDateTime startDate;

  static final String SERIALIZED_NAME_SUBSCRIPTION_END_DATE = "subscriptionEndDate";
  @SerializedName(SERIALIZED_NAME_SUBSCRIPTION_END_DATE)
  @Nullable
  private OffsetDateTime subscriptionEndDate;

  static final String SERIALIZED_NAME_SAN = "san";
  @SerializedName(SERIALIZED_NAME_SAN)
  @Nullable
  private List<String> san;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  private CertificateStatus status;

  static final String SERIALIZED_NAME_PUBLIC_KEY_ALGORITHM = "publicKeyAlgorithm";
  @SerializedName(SERIALIZED_NAME_PUBLIC_KEY_ALGORITHM)
  @Nullable
  private PublicKeyAlgorithm publicKeyAlgorithm;

  static final String SERIALIZED_NAME_PUBLIC_KEY_SIZE = "publicKeySize";
  @SerializedName(SERIALIZED_NAME_PUBLIC_KEY_SIZE)
  @Nullable
  private Integer publicKeySize;

  static final String SERIALIZED_NAME_CERTIFICATE = "certificate";
  @SerializedName(SERIALIZED_NAME_CERTIFICATE)
  @Nullable
  private String certificate;

  static final String SERIALIZED_NAME_FINGERPRINT = "fingerprint";
  @SerializedName(SERIALIZED_NAME_FINGERPRINT)
  @Nullable
  private String fingerprint;

  public Certificate() {
  }

  public Certificate id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * The certificate ID
   * @return id
   */
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }


  public Certificate provider(@Nullable SslProvider provider) {
    this.provider = provider;
    return this;
  }

  /**
   * The SSL provider that issued the certificate
   * @return provider
   */
  @Nullable
  public SslProvider getProvider() {
    return provider;
  }

  public void setProvider(@Nullable SslProvider provider) {
    this.provider = provider;
  }


  public Certificate contact(@Nullable String contact) {
    this.contact = contact;
    return this;
  }

  /**
   * The handle of the contact for the certificate
   * @return contact
   */
  @Nullable
  public String getContact() {
    return contact;
  }

  public void setContact(@Nullable String contact) {
    this.contact = contact;
  }


  public Certificate customer(@Nullable String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer the certificate belongs to
   * @return customer
   */
  @Nullable
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(@Nullable String customer) {
    this.customer = customer;
  }


  public Certificate validationType(SslValidationType validationType) {
    this.validationType = validationType;
    return this;
  }

  /**
   * The validation type of the certificate
   * @return validationType
   */
  public SslValidationType getValidationType() {
    return validationType;
  }

  public void setValidationType(SslValidationType validationType) {
    this.validationType = validationType;
  }


  public Certificate certificateType(CertificateType certificateType) {
    this.certificateType = certificateType;
    return this;
  }

  /**
   * The type of certificate
   * @return certificateType
   */
  public CertificateType getCertificateType() {
    return certificateType;
  }

  public void setCertificateType(CertificateType certificateType) {
    this.certificateType = certificateType;
  }


  public Certificate product(String product) {
    this.product = product;
    return this;
  }

  /**
   * The product the certificate was requested with
   * @return product
   */
  public String getProduct() {
    return product;
  }

  public void setProduct(String product) {
    this.product = product;
  }


  public Certificate csr(@Nullable String csr) {
    this.csr = csr;
    return this;
  }

  /**
   * The Certificate Signing Request the certificate was issued for
   * @return csr
   */
  @Nullable
  public String getCsr() {
    return csr;
  }

  public void setCsr(@Nullable String csr) {
    this.csr = csr;
  }


  public Certificate domainName(String domainName) {
    this.domainName = domainName;
    return this;
  }

  /**
   * The common name of the certificate
   * @return domainName
   */
  public String getDomainName() {
    return domainName;
  }

  public void setDomainName(String domainName) {
    this.domainName = domainName;
  }


  public Certificate organization(@Nullable String organization) {
    this.organization = organization;
    return this;
  }

  /**
   * The organization
   * @return organization
   */
  @Nullable
  public String getOrganization() {
    return organization;
  }

  public void setOrganization(@Nullable String organization) {
    this.organization = organization;
  }


  public Certificate department(@Nullable String department) {
    this.department = department;
    return this;
  }

  /**
   * The department
   * @return department
   */
  @Nullable
  public String getDepartment() {
    return department;
  }

  public void setDepartment(@Nullable String department) {
    this.department = department;
  }


  public Certificate addressLine(@Nullable List<String> addressLine) {
    this.addressLine = addressLine;
    return this;
  }

  public Certificate addAddressLineItem(String addressLineItem) {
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


  public Certificate city(@Nullable String city) {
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


  public Certificate state(@Nullable String state) {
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


  public Certificate postalCode(@Nullable String postalCode) {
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


  public Certificate country(@Nullable String country) {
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


  public Certificate coc(@Nullable String coc) {
    this.coc = coc;
    return this;
  }

  /**
   * Chamber Of Commerce identifier
   * @return coc
   */
  @Nullable
  public String getCoc() {
    return coc;
  }

  public void setCoc(@Nullable String coc) {
    this.coc = coc;
  }


  public Certificate properties(@Nullable Map<String, String> properties) {
    this.properties = properties;
    return this;
  }

  public Certificate putPropertiesItem(String key, String propertiesItem) {
    if (this.properties == null) {
      this.properties = new HashMap<>();
    }
    this.properties.put(key, propertiesItem);
    return this;
  }

  /**
   * Provider specific certificate properties
   * @return properties
   */
  @Nullable
  public Map<String, String> getProperties() {
    return properties;
  }

  public void setProperties(@Nullable Map<String, String> properties) {
    this.properties = properties;
  }


  public Certificate providerId(@Nullable String providerId) {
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


  public Certificate process(@Nullable Long process) {
    this.process = process;
    return this;
  }

  /**
   * The ID of the process the certificate was requested with, absent for certificates from before 2020
   * @return process
   */
  @Nullable
  public Long getProcess() {
    return process;
  }

  public void setProcess(@Nullable Long process) {
    this.process = process;
  }


  public Certificate expiryDate(OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * The date the certificate expires
   * @return expiryDate
   */
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public Certificate startDate(OffsetDateTime startDate) {
    this.startDate = startDate;
    return this;
  }

  /**
   * The date the certificate becomes valid
   * @return startDate
   */
  public OffsetDateTime getStartDate() {
    return startDate;
  }

  public void setStartDate(OffsetDateTime startDate) {
    this.startDate = startDate;
  }


  public Certificate subscriptionEndDate(@Nullable OffsetDateTime subscriptionEndDate) {
    this.subscriptionEndDate = subscriptionEndDate;
    return this;
  }

  /**
   * The date the subscription for the certificate ends
   * @return subscriptionEndDate
   */
  @Nullable
  public OffsetDateTime getSubscriptionEndDate() {
    return subscriptionEndDate;
  }

  public void setSubscriptionEndDate(@Nullable OffsetDateTime subscriptionEndDate) {
    this.subscriptionEndDate = subscriptionEndDate;
  }


  public Certificate san(@Nullable List<String> san) {
    this.san = san;
    return this;
  }

  public Certificate addSanItem(String sanItem) {
    if (this.san == null) {
      this.san = new ArrayList<>();
    }
    this.san.add(sanItem);
    return this;
  }

  /**
   * The subject alternative names of the certificate
   * @return san
   */
  @Nullable
  public List<String> getSan() {
    return san;
  }

  public void setSan(@Nullable List<String> san) {
    this.san = san;
  }


  public Certificate status(CertificateStatus status) {
    this.status = status;
    return this;
  }

  /**
   * The status of the certificate
   * @return status
   */
  public CertificateStatus getStatus() {
    return status;
  }

  public void setStatus(CertificateStatus status) {
    this.status = status;
  }


  public Certificate publicKeyAlgorithm(@Nullable PublicKeyAlgorithm publicKeyAlgorithm) {
    this.publicKeyAlgorithm = publicKeyAlgorithm;
    return this;
  }

  /**
   * The public key algorithm of the certificate
   * @return publicKeyAlgorithm
   */
  @Nullable
  public PublicKeyAlgorithm getPublicKeyAlgorithm() {
    return publicKeyAlgorithm;
  }

  public void setPublicKeyAlgorithm(@Nullable PublicKeyAlgorithm publicKeyAlgorithm) {
    this.publicKeyAlgorithm = publicKeyAlgorithm;
  }


  public Certificate publicKeySize(@Nullable Integer publicKeySize) {
    this.publicKeySize = publicKeySize;
    return this;
  }

  /**
   * The public key size of the certificate, in bits
   * @return publicKeySize
   */
  @Nullable
  public Integer getPublicKeySize() {
    return publicKeySize;
  }

  public void setPublicKeySize(@Nullable Integer publicKeySize) {
    this.publicKeySize = publicKeySize;
  }


  public Certificate certificate(@Nullable String certificate) {
    this.certificate = certificate;
    return this;
  }

  /**
   * The issued certificate, PEM encoded
   * @return certificate
   */
  @Nullable
  public String getCertificate() {
    return certificate;
  }

  public void setCertificate(@Nullable String certificate) {
    this.certificate = certificate;
  }


  public Certificate fingerprint(@Nullable String fingerprint) {
    this.fingerprint = fingerprint;
    return this;
  }

  /**
   * The fingerprint of the certificate
   * @return fingerprint
   */
  @Nullable
  public String getFingerprint() {
    return fingerprint;
  }

  public void setFingerprint(@Nullable String fingerprint) {
    this.fingerprint = fingerprint;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Certificate certificate = (Certificate) o;
    return Objects.equals(this.id, certificate.id) &&
        Objects.equals(this.provider, certificate.provider) &&
        Objects.equals(this.contact, certificate.contact) &&
        Objects.equals(this.customer, certificate.customer) &&
        Objects.equals(this.validationType, certificate.validationType) &&
        Objects.equals(this.certificateType, certificate.certificateType) &&
        Objects.equals(this.product, certificate.product) &&
        Objects.equals(this.csr, certificate.csr) &&
        Objects.equals(this.domainName, certificate.domainName) &&
        Objects.equals(this.organization, certificate.organization) &&
        Objects.equals(this.department, certificate.department) &&
        Objects.equals(this.addressLine, certificate.addressLine) &&
        Objects.equals(this.city, certificate.city) &&
        Objects.equals(this.state, certificate.state) &&
        Objects.equals(this.postalCode, certificate.postalCode) &&
        Objects.equals(this.country, certificate.country) &&
        Objects.equals(this.coc, certificate.coc) &&
        Objects.equals(this.properties, certificate.properties) &&
        Objects.equals(this.providerId, certificate.providerId) &&
        Objects.equals(this.process, certificate.process) &&
        Objects.equals(this.expiryDate, certificate.expiryDate) &&
        Objects.equals(this.startDate, certificate.startDate) &&
        Objects.equals(this.subscriptionEndDate, certificate.subscriptionEndDate) &&
        Objects.equals(this.san, certificate.san) &&
        Objects.equals(this.status, certificate.status) &&
        Objects.equals(this.publicKeyAlgorithm, certificate.publicKeyAlgorithm) &&
        Objects.equals(this.publicKeySize, certificate.publicKeySize) &&
        Objects.equals(this.certificate, certificate.certificate) &&
        Objects.equals(this.fingerprint, certificate.fingerprint);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, provider, contact, customer, validationType, certificateType, product, csr, domainName, organization, department, addressLine, city, state, postalCode, country, coc, properties, providerId, process, expiryDate, startDate, subscriptionEndDate, san, status, publicKeyAlgorithm, publicKeySize, certificate, fingerprint);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Certificate {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    contact: ").append(toIndentedString(contact)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    validationType: ").append(toIndentedString(validationType)).append("\n");
    sb.append("    certificateType: ").append(toIndentedString(certificateType)).append("\n");
    sb.append("    product: ").append(toIndentedString(product)).append("\n");
    sb.append("    csr: ").append(toIndentedString(csr)).append("\n");
    sb.append("    domainName: ").append(toIndentedString(domainName)).append("\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    department: ").append(toIndentedString(department)).append("\n");
    sb.append("    addressLine: ").append(toIndentedString(addressLine)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    coc: ").append(toIndentedString(coc)).append("\n");
    sb.append("    properties: ").append(toIndentedString(properties)).append("\n");
    sb.append("    providerId: ").append(toIndentedString(providerId)).append("\n");
    sb.append("    process: ").append(toIndentedString(process)).append("\n");
    sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
    sb.append("    startDate: ").append(toIndentedString(startDate)).append("\n");
    sb.append("    subscriptionEndDate: ").append(toIndentedString(subscriptionEndDate)).append("\n");
    sb.append("    san: ").append(toIndentedString(san)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    publicKeyAlgorithm: ").append(toIndentedString(publicKeyAlgorithm)).append("\n");
    sb.append("    publicKeySize: ").append(toIndentedString(publicKeySize)).append("\n");
    sb.append("    certificate: ").append(toIndentedString(certificate)).append("\n");
    sb.append("    fingerprint: ").append(toIndentedString(fingerprint)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "provider", "contact", "customer", "validationType", "certificateType", "product", "csr", "domainName", "organization", "department", "addressLine", "city", "state", "postalCode", "country", "coc", "properties", "providerId", "process", "expiryDate", "startDate", "subscriptionEndDate", "san", "status", "publicKeyAlgorithm", "publicKeySize", "certificate", "fingerprint"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "validationType", "certificateType", "product", "domainName", "expiryDate", "startDate", "status"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Certificate
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Certificate.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in Certificate is not found in the empty JSON string", Certificate.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : Certificate.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `provider`
      if (jsonObj.get("provider") != null && !jsonObj.get("provider").isJsonNull()) {
        SslProvider.validateJsonElement(jsonObj.get("provider"));
      }
      if ((jsonObj.get("contact") != null && !jsonObj.get("contact").isJsonNull()) && !jsonObj.get("contact").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `contact` to be a primitive type in the JSON string but got `%s`", jsonObj.get("contact").toString()));
      }
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      // validate the required field `validationType`
      SslValidationType.validateJsonElement(jsonObj.get("validationType"));
      // validate the required field `certificateType`
      CertificateType.validateJsonElement(jsonObj.get("certificateType"));
      if (!jsonObj.get("product").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `product` to be a primitive type in the JSON string but got `%s`", jsonObj.get("product").toString()));
      }
      if ((jsonObj.get("csr") != null && !jsonObj.get("csr").isJsonNull()) && !jsonObj.get("csr").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `csr` to be a primitive type in the JSON string but got `%s`", jsonObj.get("csr").toString()));
      }
      if (!jsonObj.get("domainName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("domainName").toString()));
      }
      if ((jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) && !jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      if ((jsonObj.get("department") != null && !jsonObj.get("department").isJsonNull()) && !jsonObj.get("department").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `department` to be a primitive type in the JSON string but got `%s`", jsonObj.get("department").toString()));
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
      if ((jsonObj.get("coc") != null && !jsonObj.get("coc").isJsonNull()) && !jsonObj.get("coc").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `coc` to be a primitive type in the JSON string but got `%s`", jsonObj.get("coc").toString()));
      }
      if ((jsonObj.get("providerId") != null && !jsonObj.get("providerId").isJsonNull()) && !jsonObj.get("providerId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `providerId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("providerId").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("san") != null && !jsonObj.get("san").isJsonNull() && !jsonObj.get("san").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `san` to be an array in the JSON string but got `%s`", jsonObj.get("san").toString()));
      }
      // validate the required field `status`
      CertificateStatus.validateJsonElement(jsonObj.get("status"));
      // validate the optional field `publicKeyAlgorithm`
      if (jsonObj.get("publicKeyAlgorithm") != null && !jsonObj.get("publicKeyAlgorithm").isJsonNull()) {
        PublicKeyAlgorithm.validateJsonElement(jsonObj.get("publicKeyAlgorithm"));
      }
      if ((jsonObj.get("certificate") != null && !jsonObj.get("certificate").isJsonNull()) && !jsonObj.get("certificate").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `certificate` to be a primitive type in the JSON string but got `%s`", jsonObj.get("certificate").toString()));
      }
      if ((jsonObj.get("fingerprint") != null && !jsonObj.get("fingerprint").isJsonNull()) && !jsonObj.get("fingerprint").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fingerprint` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fingerprint").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!Certificate.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'Certificate' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<Certificate> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(Certificate.class));

       return (TypeAdapter<T>) new TypeAdapter<Certificate>() {
           @Override
           public void write(JsonWriter out, Certificate value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public Certificate read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

