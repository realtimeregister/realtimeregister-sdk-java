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
import com.realtimeregister.model.CertificateApprover;
import com.realtimeregister.model.CertificateDcv;
import com.realtimeregister.model.CertificateRequestLanguage;
import com.realtimeregister.model.CommandBillable;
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
 * Command to request a certificate.
 */

public class RequestCertificateCommand {
  static final String SERIALIZED_NAME_BILLABLES = "billables";
  @SerializedName(SERIALIZED_NAME_BILLABLES)
  @Nullable
  private Set<CommandBillable> billables;

  static final String SERIALIZED_NAME_CSR = "csr";
  @SerializedName(SERIALIZED_NAME_CSR)
  private String csr;

  static final String SERIALIZED_NAME_DOMAIN_NAME = "domainName";
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAME)
  @Nullable
  private String domainName;

  static final String SERIALIZED_NAME_DCV = "dcv";
  @SerializedName(SERIALIZED_NAME_DCV)
  @Nullable
  private Set<CertificateDcv> dcv;

  static final String SERIALIZED_NAME_SAN = "san";
  @SerializedName(SERIALIZED_NAME_SAN)
  @Nullable
  private List<String> san;

  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  @Nullable
  private String organization;

  static final String SERIALIZED_NAME_STATE = "state";
  @SerializedName(SERIALIZED_NAME_STATE)
  @Nullable
  private String state;

  static final String SERIALIZED_NAME_ADDRESS = "address";
  @SerializedName(SERIALIZED_NAME_ADDRESS)
  @Nullable
  private String address;

  static final String SERIALIZED_NAME_POSTAL_CODE = "postalCode";
  @SerializedName(SERIALIZED_NAME_POSTAL_CODE)
  @Nullable
  private String postalCode;

  static final String SERIALIZED_NAME_CITY = "city";
  @SerializedName(SERIALIZED_NAME_CITY)
  @Nullable
  private String city;

  static final String SERIALIZED_NAME_COC = "coc";
  @SerializedName(SERIALIZED_NAME_COC)
  @Nullable
  private String coc;

  static final String SERIALIZED_NAME_APPROVER = "approver";
  @SerializedName(SERIALIZED_NAME_APPROVER)
  @Nullable
  private CertificateApprover approver;

  static final String SERIALIZED_NAME_LANGUAGE = "language";
  @SerializedName(SERIALIZED_NAME_LANGUAGE)
  @Nullable
  private CertificateRequestLanguage language;

  static final String SERIALIZED_NAME_AUTH_KEY = "authKey";
  @SerializedName(SERIALIZED_NAME_AUTH_KEY)
  @Nullable
  private Boolean authKey;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  static final String SERIALIZED_NAME_PRODUCT = "product";
  @SerializedName(SERIALIZED_NAME_PRODUCT)
  private String product;

  static final String SERIALIZED_NAME_SA_EMAIL = "saEmail";
  @SerializedName(SERIALIZED_NAME_SA_EMAIL)
  @Nullable
  private String saEmail;

  static final String SERIALIZED_NAME_PERIOD = "period";
  @SerializedName(SERIALIZED_NAME_PERIOD)
  private Integer period;

  static final String SERIALIZED_NAME_COUNTRY = "country";
  @SerializedName(SERIALIZED_NAME_COUNTRY)
  @Nullable
  private String country;

  static final String SERIALIZED_NAME_UNIQUE_VALUE = "uniqueValue";
  @SerializedName(SERIALIZED_NAME_UNIQUE_VALUE)
  @Nullable
  private String uniqueValue;

  public RequestCertificateCommand() {
  }

  public RequestCertificateCommand billables(@Nullable Set<CommandBillable> billables) {
    this.billables = billables;
    return this;
  }

  public RequestCertificateCommand addBillablesItem(CommandBillable billablesItem) {
    if (this.billables == null) {
      this.billables = new LinkedHashSet<>();
    }
    this.billables.add(billablesItem);
    return this;
  }

  /**
   * Acknowledgment of billables for this request
   * @return billables
   */
  @Nullable
  public Set<CommandBillable> getBillables() {
    return billables;
  }

  public void setBillables(@Nullable Set<CommandBillable> billables) {
    this.billables = billables;
  }


  public RequestCertificateCommand csr(String csr) {
    this.csr = csr;
    return this;
  }

  /**
   * A valid Certificate Signing Request
   * @return csr
   */
  public String getCsr() {
    return csr;
  }

  public void setCsr(String csr) {
    this.csr = csr;
  }


  public RequestCertificateCommand domainName(@Nullable String domainName) {
    this.domainName = domainName;
    return this;
  }

  /**
   * Overrides the common name in the CSR, see requiredFields/optionalFields in the SSL product metadata for supported usage
   * @return domainName
   */
  @Nullable
  public String getDomainName() {
    return domainName;
  }

  public void setDomainName(@Nullable String domainName) {
    this.domainName = domainName;
  }


  public RequestCertificateCommand dcv(@Nullable Set<CertificateDcv> dcv) {
    this.dcv = dcv;
    return this;
  }

  public RequestCertificateCommand addDcvItem(CertificateDcv dcvItem) {
    if (this.dcv == null) {
      this.dcv = new LinkedHashSet<>();
    }
    this.dcv.add(dcvItem);
    return this;
  }

  /**
   * List of DCVs for this certificate
   * @return dcv
   */
  @Nullable
  public Set<CertificateDcv> getDcv() {
    return dcv;
  }

  public void setDcv(@Nullable Set<CertificateDcv> dcv) {
    this.dcv = dcv;
  }


  public RequestCertificateCommand san(@Nullable List<String> san) {
    this.san = san;
    return this;
  }

  public RequestCertificateCommand addSanItem(String sanItem) {
    if (this.san == null) {
      this.san = new ArrayList<>();
    }
    this.san.add(sanItem);
    return this;
  }

  /**
   * List of SAN domains, overrides the alternative names in the CSR, only applicable for multi domain certificates
   * @return san
   */
  @Nullable
  public List<String> getSan() {
    return san;
  }

  public void setSan(@Nullable List<String> san) {
    this.san = san;
  }


  public RequestCertificateCommand organization(@Nullable String organization) {
    this.organization = organization;
    return this;
  }

  /**
   * The organization, overrides the Organization field in the CSR
   * @return organization
   */
  @Nullable
  public String getOrganization() {
    return organization;
  }

  public void setOrganization(@Nullable String organization) {
    this.organization = organization;
  }


  public RequestCertificateCommand state(@Nullable String state) {
    this.state = state;
    return this;
  }

  /**
   * The state, taken from the CSR when not explicitly passed
   * @return state
   */
  @Nullable
  public String getState() {
    return state;
  }

  public void setState(@Nullable String state) {
    this.state = state;
  }


  public RequestCertificateCommand address(@Nullable String address) {
    this.address = address;
    return this;
  }

  /**
   * The address, see requiredFields/optionalFields in the SSL product metadata for supported usage
   * @return address
   */
  @Nullable
  public String getAddress() {
    return address;
  }

  public void setAddress(@Nullable String address) {
    this.address = address;
  }


  public RequestCertificateCommand postalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * The postal code, see requiredFields/optionalFields in the SSL product metadata for supported usage
   * @return postalCode
   */
  @Nullable
  public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(@Nullable String postalCode) {
    this.postalCode = postalCode;
  }


  public RequestCertificateCommand city(@Nullable String city) {
    this.city = city;
    return this;
  }

  /**
   * The city, overrides the City field in the CSR
   * @return city
   */
  @Nullable
  public String getCity() {
    return city;
  }

  public void setCity(@Nullable String city) {
    this.city = city;
  }


  public RequestCertificateCommand coc(@Nullable String coc) {
    this.coc = coc;
    return this;
  }

  /**
   * Chamber Of Commerce identifier, see requiredFields/optionalFields in the SSL product metadata for supported usage
   * @return coc
   */
  @Nullable
  public String getCoc() {
    return coc;
  }

  public void setCoc(@Nullable String coc) {
    this.coc = coc;
  }


  public RequestCertificateCommand approver(@Nullable CertificateApprover approver) {
    this.approver = approver;
    return this;
  }

  /**
   * Approver of the certificate, see requiredFields/optionalFields in the SSL product metadata for usage.
   * @return approver
   */
  @Nullable
  public CertificateApprover getApprover() {
    return approver;
  }

  public void setApprover(@Nullable CertificateApprover approver) {
    this.approver = approver;
  }


  public RequestCertificateCommand language(@Nullable CertificateRequestLanguage language) {
    this.language = language;
    return this;
  }

  /**
   * Preferred language for validations, if not supplied a default is selected based on the country. Supported languages may differ per provider.
   * @return language
   */
  @Nullable
  public CertificateRequestLanguage getLanguage() {
    return language;
  }

  public void setLanguage(@Nullable CertificateRequestLanguage language) {
    this.language = language;
  }


  public RequestCertificateCommand authKey(@Nullable Boolean authKey) {
    this.authKey = authKey;
    return this;
  }

  /**
   * Use auth key validation for direct issuance, see requiredFields/optionalFields in the SSL product metadata for supported usage
   * @return authKey
   */
  @Nullable
  public Boolean getAuthKey() {
    return authKey;
  }

  public void setAuthKey(@Nullable Boolean authKey) {
    this.authKey = authKey;
  }


  public RequestCertificateCommand customer(@Nullable String customer) {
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


  public RequestCertificateCommand product(String product) {
    this.product = product;
    return this;
  }

  /**
   * The product defines the type of certificate to create
   * @return product
   */
  public String getProduct() {
    return product;
  }

  public void setProduct(String product) {
    this.product = product;
  }


  public RequestCertificateCommand saEmail(@Nullable String saEmail) {
    this.saEmail = saEmail;
    return this;
  }

  /**
   * Recipient for the Subscriber Agreement, see requiredFields/optionalFields in the SSL product metadata for supported usage
   * @return saEmail
   */
  @Nullable
  public String getSaEmail() {
    return saEmail;
  }

  public void setSaEmail(@Nullable String saEmail) {
    this.saEmail = saEmail;
  }


  public RequestCertificateCommand period(Integer period) {
    this.period = period;
    return this;
  }

  /**
   * The validity period of the certificate in months. Multi year certificates are delivered as a subscription service.
   * @return period
   */
  public Integer getPeriod() {
    return period;
  }

  public void setPeriod(Integer period) {
    this.period = period;
  }


  public RequestCertificateCommand country(@Nullable String country) {
    this.country = country;
    return this;
  }

  /**
   * The country, taken from the CSR when not explicitly passed
   * @return country
   */
  @Nullable
  public String getCountry() {
    return country;
  }

  public void setCountry(@Nullable String country) {
    this.country = country;
  }


  public RequestCertificateCommand uniqueValue(@Nullable String uniqueValue) {
    this.uniqueValue = uniqueValue;
    return this;
  }

  /**
   * A unique value used for the file based domain control validation, when not supplied it is generated
   * @return uniqueValue
   */
  @Nullable
  public String getUniqueValue() {
    return uniqueValue;
  }

  public void setUniqueValue(@Nullable String uniqueValue) {
    this.uniqueValue = uniqueValue;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RequestCertificateCommand requestCertificateCommand = (RequestCertificateCommand) o;
    return Objects.equals(this.billables, requestCertificateCommand.billables) &&
        Objects.equals(this.csr, requestCertificateCommand.csr) &&
        Objects.equals(this.domainName, requestCertificateCommand.domainName) &&
        Objects.equals(this.dcv, requestCertificateCommand.dcv) &&
        Objects.equals(this.san, requestCertificateCommand.san) &&
        Objects.equals(this.organization, requestCertificateCommand.organization) &&
        Objects.equals(this.state, requestCertificateCommand.state) &&
        Objects.equals(this.address, requestCertificateCommand.address) &&
        Objects.equals(this.postalCode, requestCertificateCommand.postalCode) &&
        Objects.equals(this.city, requestCertificateCommand.city) &&
        Objects.equals(this.coc, requestCertificateCommand.coc) &&
        Objects.equals(this.approver, requestCertificateCommand.approver) &&
        Objects.equals(this.language, requestCertificateCommand.language) &&
        Objects.equals(this.authKey, requestCertificateCommand.authKey) &&
        Objects.equals(this.customer, requestCertificateCommand.customer) &&
        Objects.equals(this.product, requestCertificateCommand.product) &&
        Objects.equals(this.saEmail, requestCertificateCommand.saEmail) &&
        Objects.equals(this.period, requestCertificateCommand.period) &&
        Objects.equals(this.country, requestCertificateCommand.country) &&
        Objects.equals(this.uniqueValue, requestCertificateCommand.uniqueValue);
  }

  @Override
  public int hashCode() {
    return Objects.hash(billables, csr, domainName, dcv, san, organization, state, address, postalCode, city, coc, approver, language, authKey, customer, product, saEmail, period, country, uniqueValue);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RequestCertificateCommand {\n");
    sb.append("    billables: ").append(toIndentedString(billables)).append("\n");
    sb.append("    csr: ").append(toIndentedString(csr)).append("\n");
    sb.append("    domainName: ").append(toIndentedString(domainName)).append("\n");
    sb.append("    dcv: ").append(toIndentedString(dcv)).append("\n");
    sb.append("    san: ").append(toIndentedString(san)).append("\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    address: ").append(toIndentedString(address)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    city: ").append(toIndentedString(city)).append("\n");
    sb.append("    coc: ").append(toIndentedString(coc)).append("\n");
    sb.append("    approver: ").append(toIndentedString(approver)).append("\n");
    sb.append("    language: ").append(toIndentedString(language)).append("\n");
    sb.append("    authKey: ").append(toIndentedString(authKey)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    product: ").append(toIndentedString(product)).append("\n");
    sb.append("    saEmail: ").append(toIndentedString(saEmail)).append("\n");
    sb.append("    period: ").append(toIndentedString(period)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    uniqueValue: ").append(toIndentedString(uniqueValue)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("billables", "csr", "domainName", "dcv", "san", "organization", "state", "address", "postalCode", "city", "coc", "approver", "language", "authKey", "customer", "product", "saEmail", "period", "country", "uniqueValue"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("csr", "product", "period"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to RequestCertificateCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!RequestCertificateCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in RequestCertificateCommand is not found in the empty JSON string", RequestCertificateCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : RequestCertificateCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (jsonObj.get("billables") != null && !jsonObj.get("billables").isJsonNull()) {
        JsonArray jsonArraybillables = jsonObj.getAsJsonArray("billables");
        if (jsonArraybillables != null) {
          // ensure the json data is an array
          if (!jsonObj.get("billables").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `billables` to be an array in the JSON string but got `%s`", jsonObj.get("billables").toString()));
          }

          // validate the optional field `billables` (array)
          for (int i = 0; i < jsonArraybillables.size(); i++) {
            CommandBillable.validateJsonElement(jsonArraybillables.get(i));
          };
        }
      }
      if (!jsonObj.get("csr").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `csr` to be a primitive type in the JSON string but got `%s`", jsonObj.get("csr").toString()));
      }
      if ((jsonObj.get("domainName") != null && !jsonObj.get("domainName").isJsonNull()) && !jsonObj.get("domainName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("domainName").toString()));
      }
      if (jsonObj.get("dcv") != null && !jsonObj.get("dcv").isJsonNull()) {
        JsonArray jsonArraydcv = jsonObj.getAsJsonArray("dcv");
        if (jsonArraydcv != null) {
          // ensure the json data is an array
          if (!jsonObj.get("dcv").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dcv` to be an array in the JSON string but got `%s`", jsonObj.get("dcv").toString()));
          }

          // validate the optional field `dcv` (array)
          for (int i = 0; i < jsonArraydcv.size(); i++) {
            CertificateDcv.validateJsonElement(jsonArraydcv.get(i));
          };
        }
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("san") != null && !jsonObj.get("san").isJsonNull() && !jsonObj.get("san").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `san` to be an array in the JSON string but got `%s`", jsonObj.get("san").toString()));
      }
      if ((jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) && !jsonObj.get("organization").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `organization` to be a primitive type in the JSON string but got `%s`", jsonObj.get("organization").toString()));
      }
      if ((jsonObj.get("state") != null && !jsonObj.get("state").isJsonNull()) && !jsonObj.get("state").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `state` to be a primitive type in the JSON string but got `%s`", jsonObj.get("state").toString()));
      }
      if ((jsonObj.get("address") != null && !jsonObj.get("address").isJsonNull()) && !jsonObj.get("address").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `address` to be a primitive type in the JSON string but got `%s`", jsonObj.get("address").toString()));
      }
      if ((jsonObj.get("postalCode") != null && !jsonObj.get("postalCode").isJsonNull()) && !jsonObj.get("postalCode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `postalCode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("postalCode").toString()));
      }
      if ((jsonObj.get("city") != null && !jsonObj.get("city").isJsonNull()) && !jsonObj.get("city").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `city` to be a primitive type in the JSON string but got `%s`", jsonObj.get("city").toString()));
      }
      if ((jsonObj.get("coc") != null && !jsonObj.get("coc").isJsonNull()) && !jsonObj.get("coc").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `coc` to be a primitive type in the JSON string but got `%s`", jsonObj.get("coc").toString()));
      }
      // validate the optional field `approver`
      if (jsonObj.get("approver") != null && !jsonObj.get("approver").isJsonNull()) {
        CertificateApprover.validateJsonElement(jsonObj.get("approver"));
      }
      // validate the optional field `language`
      if (jsonObj.get("language") != null && !jsonObj.get("language").isJsonNull()) {
        CertificateRequestLanguage.validateJsonElement(jsonObj.get("language"));
      }
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if (!jsonObj.get("product").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `product` to be a primitive type in the JSON string but got `%s`", jsonObj.get("product").toString()));
      }
      if ((jsonObj.get("saEmail") != null && !jsonObj.get("saEmail").isJsonNull()) && !jsonObj.get("saEmail").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `saEmail` to be a primitive type in the JSON string but got `%s`", jsonObj.get("saEmail").toString()));
      }
      if ((jsonObj.get("country") != null && !jsonObj.get("country").isJsonNull()) && !jsonObj.get("country").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `country` to be a primitive type in the JSON string but got `%s`", jsonObj.get("country").toString()));
      }
      if ((jsonObj.get("uniqueValue") != null && !jsonObj.get("uniqueValue").isJsonNull()) && !jsonObj.get("uniqueValue").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `uniqueValue` to be a primitive type in the JSON string but got `%s`", jsonObj.get("uniqueValue").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!RequestCertificateCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'RequestCertificateCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<RequestCertificateCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(RequestCertificateCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<RequestCertificateCommand>() {
           @Override
           public void write(JsonWriter out, RequestCertificateCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public RequestCertificateCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

