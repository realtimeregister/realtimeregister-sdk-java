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
import com.realtimeregister.model.AcmeSubscriptionStatus;
import com.realtimeregister.model.CertificateApprover;
import com.realtimeregister.model.SslProvider;
import java.io.IOException;
import java.time.OffsetDateTime;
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
 * An ACME subscription
 */

public class AcmeSubscription {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  private Long id;

  static final String SERIALIZED_NAME_PROVIDER = "provider";
  @SerializedName(SERIALIZED_NAME_PROVIDER)
  @Nullable
  private SslProvider provider;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  static final String SERIALIZED_NAME_PRODUCT = "product";
  @SerializedName(SERIALIZED_NAME_PRODUCT)
  private String product;

  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  @Nullable
  private String organization;

  static final String SERIALIZED_NAME_ADDRESS = "address";
  @SerializedName(SERIALIZED_NAME_ADDRESS)
  @Nullable
  private String address;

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

  static final String SERIALIZED_NAME_APPROVER = "approver";
  @SerializedName(SERIALIZED_NAME_APPROVER)
  @Nullable
  private CertificateApprover approver;

  static final String SERIALIZED_NAME_EXPIRY_DATE = "expiryDate";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE)
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_PERIOD = "period";
  @SerializedName(SERIALIZED_NAME_PERIOD)
  private Integer period;

  static final String SERIALIZED_NAME_DIRECTORY_URL = "directoryUrl";
  @SerializedName(SERIALIZED_NAME_DIRECTORY_URL)
  private String directoryUrl;

  static final String SERIALIZED_NAME_AUTO_RENEW = "autoRenew";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW)
  private Boolean autoRenew;

  static final String SERIALIZED_NAME_ORG_VALID_UNTIL = "orgValidUntil";
  @SerializedName(SERIALIZED_NAME_ORG_VALID_UNTIL)
  @Nullable
  private OffsetDateTime orgValidUntil;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  private AcmeSubscriptionStatus status;

  static final String SERIALIZED_NAME_DOMAIN_NAMES = "domainNames";
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAMES)
  @Nullable
  private Set<String> domainNames;

  public AcmeSubscription() {
  }

  public AcmeSubscription id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the subscription
   * @return id
   */
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }


  public AcmeSubscription provider(@Nullable SslProvider provider) {
    this.provider = provider;
    return this;
  }

  /**
   * The SSL provider of the subscription
   * @return provider
   */
  @Nullable
  public SslProvider getProvider() {
    return provider;
  }

  public void setProvider(@Nullable SslProvider provider) {
    this.provider = provider;
  }


  public AcmeSubscription customer(@Nullable String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer the subscription belongs to
   * @return customer
   */
  @Nullable
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(@Nullable String customer) {
    this.customer = customer;
  }


  public AcmeSubscription product(String product) {
    this.product = product;
    return this;
  }

  /**
   * The product the subscription was created with
   * @return product
   */
  public String getProduct() {
    return product;
  }

  public void setProduct(String product) {
    this.product = product;
  }


  public AcmeSubscription organization(@Nullable String organization) {
    this.organization = organization;
    return this;
  }

  /**
   * The organization or individual name
   * @return organization
   */
  @Nullable
  public String getOrganization() {
    return organization;
  }

  public void setOrganization(@Nullable String organization) {
    this.organization = organization;
  }


  public AcmeSubscription address(@Nullable String address) {
    this.address = address;
    return this;
  }

  /**
   * The street address
   * @return address
   */
  @Nullable
  public String getAddress() {
    return address;
  }

  public void setAddress(@Nullable String address) {
    this.address = address;
  }


  public AcmeSubscription city(@Nullable String city) {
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


  public AcmeSubscription state(@Nullable String state) {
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


  public AcmeSubscription postalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * The postal or ZIP code
   * @return postalCode
   */
  @Nullable
  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
  }


  public AcmeSubscription country(@Nullable String country) {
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


  public AcmeSubscription approver(@Nullable CertificateApprover approver) {
    this.approver = approver;
    return this;
  }

  /**
   * The approver of the ACME subscription, see requiredFields/optionalFields in the SSL product metadata for usage
   * @return approver
   */
  @Nullable
  public CertificateApprover getApprover() {
    return approver;
  }

  public void setApprover(@Nullable CertificateApprover approver) {
    this.approver = approver;
  }


  public AcmeSubscription expiryDate(OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * The date the subscription expires
   * @return expiryDate
   */
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public AcmeSubscription createdDate(OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the subscription was created
   * @return createdDate
   */
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public AcmeSubscription updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * The date the subscription was last updated
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public AcmeSubscription period(Integer period) {
    this.period = period;
    return this;
  }

  /**
   * The validity period of the subscription in months
   * @return period
   */
  public Integer getPeriod() {
    return period;
  }

  public void setPeriod(Integer period) {
    this.period = period;
  }


  public AcmeSubscription directoryUrl(String directoryUrl) {
    this.directoryUrl = directoryUrl;
    return this;
  }

  /**
   * The ACME directory endpoint
   * @return directoryUrl
   */
  public String getDirectoryUrl() {
    return directoryUrl;
  }

  public void setDirectoryUrl(String directoryUrl) {
    this.directoryUrl = directoryUrl;
  }


  public AcmeSubscription autoRenew(Boolean autoRenew) {
    this.autoRenew = autoRenew;
    return this;
  }

  /**
   * Whether the subscription is renewed automatically
   * @return autoRenew
   */
  public Boolean getAutoRenew() {
    return autoRenew;
  }

  public void setAutoRenew(Boolean autoRenew) {
    this.autoRenew = autoRenew;
  }


  public AcmeSubscription orgValidUntil(@Nullable OffsetDateTime orgValidUntil) {
    this.orgValidUntil = orgValidUntil;
    return this;
  }

  /**
   * The date the organization validation expires, for OV and EV subscriptions
   * @return orgValidUntil
   */
  @Nullable
  public OffsetDateTime getOrgValidUntil() {
    return orgValidUntil;
  }

  public void setOrgValidUntil(@Nullable OffsetDateTime orgValidUntil) {
    this.orgValidUntil = orgValidUntil;
  }


  public AcmeSubscription status(AcmeSubscriptionStatus status) {
    this.status = status;
    return this;
  }

  /**
   * The status of the subscription
   * @return status
   */
  public AcmeSubscriptionStatus getStatus() {
    return status;
  }

  public void setStatus(AcmeSubscriptionStatus status) {
    this.status = status;
  }


  public AcmeSubscription domainNames(@Nullable Set<String> domainNames) {
    this.domainNames = domainNames;
    return this;
  }

  public AcmeSubscription addDomainNamesItem(String domainNamesItem) {
    if (this.domainNames == null) {
      this.domainNames = new LinkedHashSet<>();
    }
    this.domainNames.add(domainNamesItem);
    return this;
  }

  /**
   * The domain names included in the subscription
   * @return domainNames
   */
  @Nullable
  public Set<String> getDomainNames() {
    return domainNames;
  }

  public void setDomainNames(@Nullable Set<String> domainNames) {
    this.domainNames = domainNames;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AcmeSubscription acmeSubscription = (AcmeSubscription) o;
    return Objects.equals(this.id, acmeSubscription.id) &&
        Objects.equals(this.provider, acmeSubscription.provider) &&
        Objects.equals(this.customer, acmeSubscription.customer) &&
        Objects.equals(this.product, acmeSubscription.product) &&
        Objects.equals(this.organization, acmeSubscription.organization) &&
        Objects.equals(this.address, acmeSubscription.address) &&
        Objects.equals(this.city, acmeSubscription.city) &&
        Objects.equals(this.state, acmeSubscription.state) &&
        Objects.equals(this.postalCode, acmeSubscription.postalCode) &&
        Objects.equals(this.country, acmeSubscription.country) &&
        Objects.equals(this.approver, acmeSubscription.approver) &&
        Objects.equals(this.expiryDate, acmeSubscription.expiryDate) &&
        Objects.equals(this.createdDate, acmeSubscription.createdDate) &&
        Objects.equals(this.updatedDate, acmeSubscription.updatedDate) &&
        Objects.equals(this.period, acmeSubscription.period) &&
        Objects.equals(this.directoryUrl, acmeSubscription.directoryUrl) &&
        Objects.equals(this.autoRenew, acmeSubscription.autoRenew) &&
        Objects.equals(this.orgValidUntil, acmeSubscription.orgValidUntil) &&
        Objects.equals(this.status, acmeSubscription.status) &&
        Objects.equals(this.domainNames, acmeSubscription.domainNames);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, provider, customer, product, organization, address, city, state, postalCode, country, approver, expiryDate, createdDate, updatedDate, period, directoryUrl, autoRenew, orgValidUntil, status, domainNames);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AcmeSubscription {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    provider: ").append(toIndentedString(provider)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    product: ").append(toIndentedString(product)).append("\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    address: ").append(toIndentedString(address)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    approver: ").append(toIndentedString(approver)).append("\n");
    sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    period: ").append(toIndentedString(period)).append("\n");
    sb.append("    directoryUrl: ").append(toIndentedString(directoryUrl)).append("\n");
    sb.append("    autoRenew: ").append(toIndentedString(autoRenew)).append("\n");
    sb.append("    orgValidUntil: ").append(toIndentedString(orgValidUntil)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    domainNames: ").append(toIndentedString(domainNames)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "provider", "customer", "product", "organization", "address", "city", "state", "postalCode", "country", "approver", "expiryDate", "createdDate", "updatedDate", "period", "directoryUrl", "autoRenew", "orgValidUntil", "status", "domainNames"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "product", "expiryDate", "createdDate", "period", "directoryUrl", "autoRenew", "status"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to AcmeSubscription
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!AcmeSubscription.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in AcmeSubscription is not found in the empty JSON string", AcmeSubscription.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : AcmeSubscription.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `provider`
      if (jsonObj.get("provider") != null && !jsonObj.get("provider").isJsonNull()) {
        SslProvider.validateJsonElement(jsonObj.get("provider"));
      }
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if (!jsonObj.get("product").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `product` to be a primitive type in the JSON string but got `%s`", jsonObj.get("product").toString()));
      }
      if ((jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) && !jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      if ((jsonObj.get("address") != null && !jsonObj.get("address").isJsonNull()) && !jsonObj.get("address").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `address` to be a primitive type in the JSON string but got `%s`", jsonObj.get("address").toString()));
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
      // validate the optional field `approver`
      if (jsonObj.get("approver") != null && !jsonObj.get("approver").isJsonNull()) {
        CertificateApprover.validateJsonElement(jsonObj.get("approver"));
      }
      if (!jsonObj.get("directoryUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `directoryUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("directoryUrl").toString()));
      }
      // validate the required field `status`
      AcmeSubscriptionStatus.validateJsonElement(jsonObj.get("status"));
      // ensure the optional json data is an array if present
      if (jsonObj.get("domainNames") != null && !jsonObj.get("domainNames").isJsonNull() && !jsonObj.get("domainNames").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainNames` to be an array in the JSON string but got `%s`", jsonObj.get("domainNames").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!AcmeSubscription.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'AcmeSubscription' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<AcmeSubscription> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(AcmeSubscription.class));

       return (TypeAdapter<T>) new TypeAdapter<AcmeSubscription>() {
           @Override
           public void write(JsonWriter out, AcmeSubscription value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public AcmeSubscription read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

