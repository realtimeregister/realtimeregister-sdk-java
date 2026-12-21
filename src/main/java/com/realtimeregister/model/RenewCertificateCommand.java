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
 * Command to renew a certificate.
 */

public class RenewCertificateCommand {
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

  static final String SERIALIZED_NAME_UNIQUE_VALUE = "uniqueValue";
  @SerializedName(SERIALIZED_NAME_UNIQUE_VALUE)
  @Nullable
  private String uniqueValue;

  static final String SERIALIZED_NAME_AUTH_KEY = "authKey";
  @SerializedName(SERIALIZED_NAME_AUTH_KEY)
  @Nullable
  private Boolean authKey;

  static final String SERIALIZED_NAME_PERIOD = "period";
  @SerializedName(SERIALIZED_NAME_PERIOD)
  private Integer period;

  static final String SERIALIZED_NAME_PRODUCT = "product";
  @SerializedName(SERIALIZED_NAME_PRODUCT)
  @Nullable
  private String product;

  public RenewCertificateCommand() {
  }

  public RenewCertificateCommand billables(@Nullable Set<CommandBillable> billables) {
    this.billables = billables;
    return this;
  }

  public RenewCertificateCommand addBillablesItem(CommandBillable billablesItem) {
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


  public RenewCertificateCommand csr(String csr) {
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


  public RenewCertificateCommand domainName(@Nullable String domainName) {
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


  public RenewCertificateCommand dcv(@Nullable Set<CertificateDcv> dcv) {
    this.dcv = dcv;
    return this;
  }

  public RenewCertificateCommand addDcvItem(CertificateDcv dcvItem) {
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


  public RenewCertificateCommand san(@Nullable List<String> san) {
    this.san = san;
    return this;
  }

  public RenewCertificateCommand addSanItem(String sanItem) {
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


  public RenewCertificateCommand organization(@Nullable String organization) {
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


  public RenewCertificateCommand state(@Nullable String state) {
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


  public RenewCertificateCommand address(@Nullable String address) {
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


  public RenewCertificateCommand postalCode(@Nullable String postalCode) {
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


  public RenewCertificateCommand city(@Nullable String city) {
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


  public RenewCertificateCommand coc(@Nullable String coc) {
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


  public RenewCertificateCommand approver(@Nullable CertificateApprover approver) {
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


  public RenewCertificateCommand language(@Nullable CertificateRequestLanguage language) {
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


  public RenewCertificateCommand uniqueValue(@Nullable String uniqueValue) {
    this.uniqueValue = uniqueValue;
    return this;
  }

  /**
   * An alphanumeric value of max 20 characters used for DCV validation, a random string is generated when not given
   * @return uniqueValue
   */
  @Nullable
  public String getUniqueValue() {
    return uniqueValue;
  }

  public void setUniqueValue(@Nullable String uniqueValue) {
    this.uniqueValue = uniqueValue;
  }


  public RenewCertificateCommand authKey(@Nullable Boolean authKey) {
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


  public RenewCertificateCommand period(Integer period) {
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


  public RenewCertificateCommand product(@Nullable String product) {
    this.product = product;
    return this;
  }

  /**
   * The product to renew to, defaults to the current product when omitted.
   * @return product
   */
  @Nullable
  public String getProduct() {
    return product;
  }

  public void setProduct(@Nullable String product) {
    this.product = product;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    RenewCertificateCommand renewCertificateCommand = (RenewCertificateCommand) o;
    return Objects.equals(this.billables, renewCertificateCommand.billables) &&
        Objects.equals(this.csr, renewCertificateCommand.csr) &&
        Objects.equals(this.domainName, renewCertificateCommand.domainName) &&
        Objects.equals(this.dcv, renewCertificateCommand.dcv) &&
        Objects.equals(this.san, renewCertificateCommand.san) &&
        Objects.equals(this.organization, renewCertificateCommand.organization) &&
        Objects.equals(this.state, renewCertificateCommand.state) &&
        Objects.equals(this.address, renewCertificateCommand.address) &&
        Objects.equals(this.postalCode, renewCertificateCommand.postalCode) &&
        Objects.equals(this.city, renewCertificateCommand.city) &&
        Objects.equals(this.coc, renewCertificateCommand.coc) &&
        Objects.equals(this.approver, renewCertificateCommand.approver) &&
        Objects.equals(this.language, renewCertificateCommand.language) &&
        Objects.equals(this.uniqueValue, renewCertificateCommand.uniqueValue) &&
        Objects.equals(this.authKey, renewCertificateCommand.authKey) &&
        Objects.equals(this.period, renewCertificateCommand.period) &&
        Objects.equals(this.product, renewCertificateCommand.product);
  }

  @Override
  public int hashCode() {
    return Objects.hash(billables, csr, domainName, dcv, san, organization, state, address, postalCode, city, coc, approver, language, uniqueValue, authKey, period, product);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class RenewCertificateCommand {\n");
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
    sb.append("    uniqueValue: ").append(toIndentedString(uniqueValue)).append("\n");
    sb.append("    authKey: ").append(toIndentedString(authKey)).append("\n");
    sb.append("    period: ").append(toIndentedString(period)).append("\n");
    sb.append("    product: ").append(toIndentedString(product)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("billables", "csr", "domainName", "dcv", "san", "organization", "state", "address", "postalCode", "city", "coc", "approver", "language", "uniqueValue", "authKey", "period", "product"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("csr", "period"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to RenewCertificateCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!RenewCertificateCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in RenewCertificateCommand is not found in the empty JSON string", RenewCertificateCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : RenewCertificateCommand.openapiRequiredFields) {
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
      if ((jsonObj.get("uniqueValue") != null && !jsonObj.get("uniqueValue").isJsonNull()) && !jsonObj.get("uniqueValue").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `uniqueValue` to be a primitive type in the JSON string but got `%s`", jsonObj.get("uniqueValue").toString()));
      }
      if ((jsonObj.get("product") != null && !jsonObj.get("product").isJsonNull()) && !jsonObj.get("product").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `product` to be a primitive type in the JSON string but got `%s`", jsonObj.get("product").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!RenewCertificateCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'RenewCertificateCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<RenewCertificateCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(RenewCertificateCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<RenewCertificateCommand>() {
           @Override
           public void write(JsonWriter out, RenewCertificateCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public RenewCertificateCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

