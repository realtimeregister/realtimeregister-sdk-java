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
 * An ACME subscription <p>The shape a <code>fields</code> selection answers with: AcmeSubscription with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full AcmeSubscription and its guarantees back.
 */

public class SparseAcmeSubscription {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @Nullable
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
  @Nullable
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
  @Nullable
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  @Nullable
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_PERIOD = "period";
  @SerializedName(SERIALIZED_NAME_PERIOD)
  @Nullable
  private Integer period;

  static final String SERIALIZED_NAME_DIRECTORY_URL = "directoryUrl";
  @SerializedName(SERIALIZED_NAME_DIRECTORY_URL)
  @Nullable
  private String directoryUrl;

  static final String SERIALIZED_NAME_AUTO_RENEW = "autoRenew";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW)
  @Nullable
  private Boolean autoRenew;

  static final String SERIALIZED_NAME_ORG_VALID_UNTIL = "orgValidUntil";
  @SerializedName(SERIALIZED_NAME_ORG_VALID_UNTIL)
  @Nullable
  private OffsetDateTime orgValidUntil;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @Nullable
  private AcmeSubscriptionStatus status;

  static final String SERIALIZED_NAME_DOMAIN_NAMES = "domainNames";
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAMES)
  @Nullable
  private Set<String> domainNames;

  public SparseAcmeSubscription() {
  }

  public SparseAcmeSubscription id(@Nullable Long id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the subscription
   * @return id
   */
  @Nullable
  public Long getId() {
    return id;
  }

  public void setId(@Nullable Long id) {
    this.id = id;
  }


  public SparseAcmeSubscription provider(@Nullable SslProvider provider) {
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


  public SparseAcmeSubscription customer(@Nullable String customer) {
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


  public SparseAcmeSubscription product(@Nullable String product) {
    this.product = product;
    return this;
  }

  /**
   * The product the subscription was created with
   * @return product
   */
  @Nullable
  public String getProduct() {
    return product;
  }

  public void setProduct(@Nullable String product) {
    this.product = product;
  }


  public SparseAcmeSubscription organization(@Nullable String organization) {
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


  public SparseAcmeSubscription address(@Nullable String address) {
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


  public SparseAcmeSubscription city(@Nullable String city) {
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


  public SparseAcmeSubscription state(@Nullable String state) {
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


  public SparseAcmeSubscription postalCode(@Nullable String postalCode) {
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


  public SparseAcmeSubscription country(@Nullable String country) {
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


  public SparseAcmeSubscription approver(@Nullable CertificateApprover approver) {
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


  public SparseAcmeSubscription expiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * The date the subscription expires
   * @return expiryDate
   */
  @Nullable
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public SparseAcmeSubscription createdDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the subscription was created
   * @return createdDate
   */
  @Nullable
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public SparseAcmeSubscription updatedDate(@Nullable OffsetDateTime updatedDate) {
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


  public SparseAcmeSubscription period(@Nullable Integer period) {
    this.period = period;
    return this;
  }

  /**
   * The validity period of the subscription in months
   * @return period
   */
  @Nullable
  public Integer getPeriod() {
    return period;
  }

  public void setPeriod(@Nullable Integer period) {
    this.period = period;
  }


  public SparseAcmeSubscription directoryUrl(@Nullable String directoryUrl) {
    this.directoryUrl = directoryUrl;
    return this;
  }

  /**
   * The ACME directory endpoint
   * @return directoryUrl
   */
  @Nullable
  public String getDirectoryUrl() {
    return directoryUrl;
  }

  public void setDirectoryUrl(@Nullable String directoryUrl) {
    this.directoryUrl = directoryUrl;
  }


  public SparseAcmeSubscription autoRenew(@Nullable Boolean autoRenew) {
    this.autoRenew = autoRenew;
    return this;
  }

  /**
   * Whether the subscription is renewed automatically
   * @return autoRenew
   */
  @Nullable
  public Boolean getAutoRenew() {
    return autoRenew;
  }

  public void setAutoRenew(@Nullable Boolean autoRenew) {
    this.autoRenew = autoRenew;
  }


  public SparseAcmeSubscription orgValidUntil(@Nullable OffsetDateTime orgValidUntil) {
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


  public SparseAcmeSubscription status(@Nullable AcmeSubscriptionStatus status) {
    this.status = status;
    return this;
  }

  /**
   * The status of the subscription
   * @return status
   */
  @Nullable
  public AcmeSubscriptionStatus getStatus() {
    return status;
  }

  public void setStatus(@Nullable AcmeSubscriptionStatus status) {
    this.status = status;
  }


  public SparseAcmeSubscription domainNames(@Nullable Set<String> domainNames) {
    this.domainNames = domainNames;
    return this;
  }

  public SparseAcmeSubscription addDomainNamesItem(String domainNamesItem) {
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
    SparseAcmeSubscription sparseAcmeSubscription = (SparseAcmeSubscription) o;
    return Objects.equals(this.id, sparseAcmeSubscription.id) &&
        Objects.equals(this.provider, sparseAcmeSubscription.provider) &&
        Objects.equals(this.customer, sparseAcmeSubscription.customer) &&
        Objects.equals(this.product, sparseAcmeSubscription.product) &&
        Objects.equals(this.organization, sparseAcmeSubscription.organization) &&
        Objects.equals(this.address, sparseAcmeSubscription.address) &&
        Objects.equals(this.city, sparseAcmeSubscription.city) &&
        Objects.equals(this.state, sparseAcmeSubscription.state) &&
        Objects.equals(this.postalCode, sparseAcmeSubscription.postalCode) &&
        Objects.equals(this.country, sparseAcmeSubscription.country) &&
        Objects.equals(this.approver, sparseAcmeSubscription.approver) &&
        Objects.equals(this.expiryDate, sparseAcmeSubscription.expiryDate) &&
        Objects.equals(this.createdDate, sparseAcmeSubscription.createdDate) &&
        Objects.equals(this.updatedDate, sparseAcmeSubscription.updatedDate) &&
        Objects.equals(this.period, sparseAcmeSubscription.period) &&
        Objects.equals(this.directoryUrl, sparseAcmeSubscription.directoryUrl) &&
        Objects.equals(this.autoRenew, sparseAcmeSubscription.autoRenew) &&
        Objects.equals(this.orgValidUntil, sparseAcmeSubscription.orgValidUntil) &&
        Objects.equals(this.status, sparseAcmeSubscription.status) &&
        Objects.equals(this.domainNames, sparseAcmeSubscription.domainNames);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, provider, customer, product, organization, address, city, state, postalCode, country, approver, expiryDate, createdDate, updatedDate, period, directoryUrl, autoRenew, orgValidUntil, status, domainNames);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseAcmeSubscription {\n");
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
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseAcmeSubscription
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseAcmeSubscription.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseAcmeSubscription is not found in the empty JSON string", SparseAcmeSubscription.openapiRequiredFields.toString()));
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
      if ((jsonObj.get("product") != null && !jsonObj.get("product").isJsonNull()) && !jsonObj.get("product").isJsonPrimitive()) {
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
      if ((jsonObj.get("directoryUrl") != null && !jsonObj.get("directoryUrl").isJsonNull()) && !jsonObj.get("directoryUrl").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `directoryUrl` to be a primitive type in the JSON string but got `%s`", jsonObj.get("directoryUrl").toString()));
      }
      // validate the optional field `status`
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull()) {
        AcmeSubscriptionStatus.validateJsonElement(jsonObj.get("status"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("domainNames") != null && !jsonObj.get("domainNames").isJsonNull() && !jsonObj.get("domainNames").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainNames` to be an array in the JSON string but got `%s`", jsonObj.get("domainNames").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseAcmeSubscription.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseAcmeSubscription' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseAcmeSubscription> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseAcmeSubscription.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseAcmeSubscription>() {
           @Override
           public void write(JsonWriter out, SparseAcmeSubscription value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseAcmeSubscription read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

