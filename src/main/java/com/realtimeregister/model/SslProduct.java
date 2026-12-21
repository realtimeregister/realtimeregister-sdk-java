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
import com.realtimeregister.model.CertificateType;
import com.realtimeregister.model.SslProductFeature;
import com.realtimeregister.model.SslProductField;
import com.realtimeregister.model.SslValidationType;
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
 * An SSL product
 */

public class SslProduct {
  static final String SERIALIZED_NAME_PRODUCT = "product";
  @SerializedName(SERIALIZED_NAME_PRODUCT)
  private String product;

  static final String SERIALIZED_NAME_BRAND = "brand";
  @SerializedName(SERIALIZED_NAME_BRAND)
  private String brand;

  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  private String name;

  static final String SERIALIZED_NAME_VALIDATION_TYPE = "validationType";
  @SerializedName(SERIALIZED_NAME_VALIDATION_TYPE)
  private SslValidationType validationType;

  static final String SERIALIZED_NAME_CERTIFICATE_TYPE = "certificateType";
  @SerializedName(SERIALIZED_NAME_CERTIFICATE_TYPE)
  private CertificateType certificateType;

  static final String SERIALIZED_NAME_WARRANTY = "warranty";
  @SerializedName(SERIALIZED_NAME_WARRANTY)
  private Long warranty;

  static final String SERIALIZED_NAME_ISSUE_TIME = "issueTime";
  @SerializedName(SERIALIZED_NAME_ISSUE_TIME)
  private String issueTime;

  static final String SERIALIZED_NAME_INCLUDED_DOMAINS = "includedDomains";
  @SerializedName(SERIALIZED_NAME_INCLUDED_DOMAINS)
  @Nullable
  private Long includedDomains;

  static final String SERIALIZED_NAME_MAX_DOMAINS = "maxDomains";
  @SerializedName(SERIALIZED_NAME_MAX_DOMAINS)
  @Nullable
  private Long maxDomains;

  static final String SERIALIZED_NAME_RENEWAL_WINDOW = "renewalWindow";
  @SerializedName(SERIALIZED_NAME_RENEWAL_WINDOW)
  private Integer renewalWindow;

  static final String SERIALIZED_NAME_FEATURES = "features";
  @SerializedName(SERIALIZED_NAME_FEATURES)
  @Nullable
  private Set<SslProductFeature> features;

  static final String SERIALIZED_NAME_REQUIRED_FIELDS = "requiredFields";
  @SerializedName(SERIALIZED_NAME_REQUIRED_FIELDS)
  @Nullable
  private Set<SslProductField> requiredFields;

  static final String SERIALIZED_NAME_OPTIONAL_FIELDS = "optionalFields";
  @SerializedName(SERIALIZED_NAME_OPTIONAL_FIELDS)
  @Nullable
  private Set<SslProductField> optionalFields;

  static final String SERIALIZED_NAME_PERIODS = "periods";
  @SerializedName(SERIALIZED_NAME_PERIODS)
  private Set<Integer> periods;

  static final String SERIALIZED_NAME_RENEW_FROM = "renewFrom";
  @SerializedName(SERIALIZED_NAME_RENEW_FROM)
  @Nullable
  private Set<String> renewFrom;

  public SslProduct() {
  }

  public SslProduct product(String product) {
    this.product = product;
    return this;
  }

  /**
   * SSL product identifier
   * @return product
   */
  public String getProduct() {
    return product;
  }

  public void setProduct(String product) {
    this.product = product;
  }


  public SslProduct brand(String brand) {
    this.brand = brand;
    return this;
  }

  /**
   * SSL supplier brand
   * @return brand
   */
  public String getBrand() {
    return brand;
  }

  public void setBrand(String brand) {
    this.brand = brand;
  }


  public SslProduct name(String name) {
    this.name = name;
    return this;
  }

  /**
   * Product name
   * @return name
   */
  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }


  public SslProduct validationType(SslValidationType validationType) {
    this.validationType = validationType;
    return this;
  }

  /**
   * The type of validation
   * @return validationType
   */
  public SslValidationType getValidationType() {
    return validationType;
  }

  public void setValidationType(SslValidationType validationType) {
    this.validationType = validationType;
  }


  public SslProduct certificateType(CertificateType certificateType) {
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


  public SslProduct warranty(Long warranty) {
    this.warranty = warranty;
    return this;
  }

  /**
   * The maximum amount of insurance in US dollars that will be paid to end users when a certificate is issued in error
   * @return warranty
   */
  public Long getWarranty() {
    return warranty;
  }

  public void setWarranty(Long warranty) {
    this.warranty = warranty;
  }


  public SslProduct issueTime(String issueTime) {
    this.issueTime = issueTime;
    return this;
  }

  /**
   * An indication of the time required for issuing a certificate during business hours
   * @return issueTime
   */
  public String getIssueTime() {
    return issueTime;
  }

  public void setIssueTime(String issueTime) {
    this.issueTime = issueTime;
  }


  public SslProduct includedDomains(@Nullable Long includedDomains) {
    this.includedDomains = includedDomains;
    return this;
  }

  /**
   * Number of included domains (multi domain only)
   * @return includedDomains
   */
  @Nullable
  public Long getIncludedDomains() {
    return includedDomains;
  }

  public void setIncludedDomains(@Nullable Long includedDomains) {
    this.includedDomains = includedDomains;
  }


  public SslProduct maxDomains(@Nullable Long maxDomains) {
    this.maxDomains = maxDomains;
    return this;
  }

  /**
   * Maximum number of domains (multi domain only)
   * @return maxDomains
   */
  @Nullable
  public Long getMaxDomains() {
    return maxDomains;
  }

  public void setMaxDomains(@Nullable Long maxDomains) {
    this.maxDomains = maxDomains;
  }


  public SslProduct renewalWindow(Integer renewalWindow) {
    this.renewalWindow = renewalWindow;
    return this;
  }

  /**
   * The amount of days before the certificate can be renewed
   * @return renewalWindow
   */
  public Integer getRenewalWindow() {
    return renewalWindow;
  }

  public void setRenewalWindow(Integer renewalWindow) {
    this.renewalWindow = renewalWindow;
  }


  public SslProduct features(@Nullable Set<SslProductFeature> features) {
    this.features = features;
    return this;
  }

  public SslProduct addFeaturesItem(SslProductFeature featuresItem) {
    if (this.features == null) {
      this.features = new LinkedHashSet<>();
    }
    this.features.add(featuresItem);
    return this;
  }

  /**
   * Features available
   * @return features
   */
  @Nullable
  public Set<SslProductFeature> getFeatures() {
    return features;
  }

  public void setFeatures(@Nullable Set<SslProductFeature> features) {
    this.features = features;
  }


  public SslProduct requiredFields(@Nullable Set<SslProductField> requiredFields) {
    this.requiredFields = requiredFields;
    return this;
  }

  public SslProduct addRequiredFieldsItem(SslProductField requiredFieldsItem) {
    if (this.requiredFields == null) {
      this.requiredFields = new LinkedHashSet<>();
    }
    this.requiredFields.add(requiredFieldsItem);
    return this;
  }

  /**
   * Certificate request fields that are required for this product
   * @return requiredFields
   */
  @Nullable
  public Set<SslProductField> getRequiredFields() {
    return requiredFields;
  }

  public void setRequiredFields(@Nullable Set<SslProductField> requiredFields) {
    this.requiredFields = requiredFields;
  }


  public SslProduct optionalFields(@Nullable Set<SslProductField> optionalFields) {
    this.optionalFields = optionalFields;
    return this;
  }

  public SslProduct addOptionalFieldsItem(SslProductField optionalFieldsItem) {
    if (this.optionalFields == null) {
      this.optionalFields = new LinkedHashSet<>();
    }
    this.optionalFields.add(optionalFieldsItem);
    return this;
  }

  /**
   * Certificate request fields that can optionally be specified for this product
   * @return optionalFields
   */
  @Nullable
  public Set<SslProductField> getOptionalFields() {
    return optionalFields;
  }

  public void setOptionalFields(@Nullable Set<SslProductField> optionalFields) {
    this.optionalFields = optionalFields;
  }


  public SslProduct periods(Set<Integer> periods) {
    this.periods = periods;
    return this;
  }

  public SslProduct addPeriodsItem(Integer periodsItem) {
    if (this.periods == null) {
      this.periods = new LinkedHashSet<>();
    }
    this.periods.add(periodsItem);
    return this;
  }

  /**
   * Periods available, in months
   * @return periods
   */
  public Set<Integer> getPeriods() {
    return periods;
  }

  public void setPeriods(Set<Integer> periods) {
    this.periods = periods;
  }


  public SslProduct renewFrom(@Nullable Set<String> renewFrom) {
    this.renewFrom = renewFrom;
    return this;
  }

  public SslProduct addRenewFromItem(String renewFromItem) {
    if (this.renewFrom == null) {
      this.renewFrom = new LinkedHashSet<>();
    }
    this.renewFrom.add(renewFromItem);
    return this;
  }

  /**
   * List of product identifiers that can renew to this product
   * @return renewFrom
   */
  @Nullable
  public Set<String> getRenewFrom() {
    return renewFrom;
  }

  public void setRenewFrom(@Nullable Set<String> renewFrom) {
    this.renewFrom = renewFrom;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SslProduct sslProduct = (SslProduct) o;
    return Objects.equals(this.product, sslProduct.product) &&
        Objects.equals(this.brand, sslProduct.brand) &&
        Objects.equals(this.name, sslProduct.name) &&
        Objects.equals(this.validationType, sslProduct.validationType) &&
        Objects.equals(this.certificateType, sslProduct.certificateType) &&
        Objects.equals(this.warranty, sslProduct.warranty) &&
        Objects.equals(this.issueTime, sslProduct.issueTime) &&
        Objects.equals(this.includedDomains, sslProduct.includedDomains) &&
        Objects.equals(this.maxDomains, sslProduct.maxDomains) &&
        Objects.equals(this.renewalWindow, sslProduct.renewalWindow) &&
        Objects.equals(this.features, sslProduct.features) &&
        Objects.equals(this.requiredFields, sslProduct.requiredFields) &&
        Objects.equals(this.optionalFields, sslProduct.optionalFields) &&
        Objects.equals(this.periods, sslProduct.periods) &&
        Objects.equals(this.renewFrom, sslProduct.renewFrom);
  }

  @Override
  public int hashCode() {
    return Objects.hash(product, brand, name, validationType, certificateType, warranty, issueTime, includedDomains, maxDomains, renewalWindow, features, requiredFields, optionalFields, periods, renewFrom);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SslProduct {\n");
    sb.append("    product: ").append(toIndentedString(product)).append("\n");
    sb.append("    brand: ").append(toIndentedString(brand)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    validationType: ").append(toIndentedString(validationType)).append("\n");
    sb.append("    certificateType: ").append(toIndentedString(certificateType)).append("\n");
    sb.append("    warranty: ").append(toIndentedString(warranty)).append("\n");
    sb.append("    issueTime: ").append(toIndentedString(issueTime)).append("\n");
    sb.append("    includedDomains: ").append(toIndentedString(includedDomains)).append("\n");
    sb.append("    maxDomains: ").append(toIndentedString(maxDomains)).append("\n");
    sb.append("    renewalWindow: ").append(toIndentedString(renewalWindow)).append("\n");
    sb.append("    features: ").append(toIndentedString(features)).append("\n");
    sb.append("    requiredFields: ").append(toIndentedString(requiredFields)).append("\n");
    sb.append("    optionalFields: ").append(toIndentedString(optionalFields)).append("\n");
    sb.append("    periods: ").append(toIndentedString(periods)).append("\n");
    sb.append("    renewFrom: ").append(toIndentedString(renewFrom)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("product", "brand", "name", "validationType", "certificateType", "warranty", "issueTime", "includedDomains", "maxDomains", "renewalWindow", "features", "requiredFields", "optionalFields", "periods", "renewFrom"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("product", "brand", "name", "validationType", "certificateType", "warranty", "issueTime", "renewalWindow", "periods"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SslProduct
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SslProduct.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SslProduct is not found in the empty JSON string", SslProduct.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : SslProduct.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("product").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `product` to be a primitive type in the JSON string but got `%s`", jsonObj.get("product").toString()));
      }
      if (!jsonObj.get("brand").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `brand` to be a primitive type in the JSON string but got `%s`", jsonObj.get("brand").toString()));
      }
      if (!jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      // validate the required field `validationType`
      SslValidationType.validateJsonElement(jsonObj.get("validationType"));
      // validate the required field `certificateType`
      CertificateType.validateJsonElement(jsonObj.get("certificateType"));
      if (!jsonObj.get("issueTime").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `issueTime` to be a primitive type in the JSON string but got `%s`", jsonObj.get("issueTime").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("features") != null && !jsonObj.get("features").isJsonNull() && !jsonObj.get("features").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `features` to be an array in the JSON string but got `%s`", jsonObj.get("features").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("requiredFields") != null && !jsonObj.get("requiredFields").isJsonNull() && !jsonObj.get("requiredFields").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `requiredFields` to be an array in the JSON string but got `%s`", jsonObj.get("requiredFields").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("optionalFields") != null && !jsonObj.get("optionalFields").isJsonNull() && !jsonObj.get("optionalFields").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `optionalFields` to be an array in the JSON string but got `%s`", jsonObj.get("optionalFields").toString()));
      }
      // ensure the required json array is present
      if (jsonObj.get("periods") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("periods").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `periods` to be an array in the JSON string but got `%s`", jsonObj.get("periods").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("renewFrom") != null && !jsonObj.get("renewFrom").isJsonNull() && !jsonObj.get("renewFrom").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `renewFrom` to be an array in the JSON string but got `%s`", jsonObj.get("renewFrom").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SslProduct.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SslProduct' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SslProduct> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SslProduct.class));

       return (TypeAdapter<T>) new TypeAdapter<SslProduct>() {
           @Override
           public void write(JsonWriter out, SslProduct value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SslProduct read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

