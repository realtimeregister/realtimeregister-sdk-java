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
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;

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
 * The command of a domain sync process.
 */

public class SyncDomainCommand {
  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  static final String SERIALIZED_NAME_REGISTRY_NAME = "registryName";
  @SerializedName(SERIALIZED_NAME_REGISTRY_NAME)
  @Nullable
  private String registryName;

  static final String SERIALIZED_NAME_REGISTRY_ACCOUNT_LOGIN_NAME = "registryAccountLoginName";
  @SerializedName(SERIALIZED_NAME_REGISTRY_ACCOUNT_LOGIN_NAME)
  @Nullable
  private String registryAccountLoginName;

  static final String SERIALIZED_NAME_EXPIRY_DATE = "expiryDate";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE)
  @Nullable
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_REGISTRY_ACCOUNT_CONTACT_ID = "registryAccountContactId";
  @SerializedName(SERIALIZED_NAME_REGISTRY_ACCOUNT_CONTACT_ID)
  @Nullable
  private String registryAccountContactId;

  static final String SERIALIZED_NAME_ALLOW_DELETE_UNREGISTERED_DOMAINS = "allowDeleteUnregisteredDomains";
  @SerializedName(SERIALIZED_NAME_ALLOW_DELETE_UNREGISTERED_DOMAINS)
  @Nullable
  private Boolean allowDeleteUnregisteredDomains;

  static final String SERIALIZED_NAME_REGISTRANT = "registrant";
  @SerializedName(SERIALIZED_NAME_REGISTRANT)
  @Nullable
  private String registrant;

  static final String SERIALIZED_NAME_PRIVACY_PROTECT = "privacyProtect";
  @SerializedName(SERIALIZED_NAME_PRIVACY_PROTECT)
  @Nullable
  private Boolean privacyProtect;

  static final String SERIALIZED_NAME_BRAND = "brand";
  @SerializedName(SERIALIZED_NAME_BRAND)
  @Nullable
  private String brand;

  static final String SERIALIZED_NAME_REDEMPTION_PERIOD_END_DATE = "redemptionPeriodEndDate";
  @SerializedName(SERIALIZED_NAME_REDEMPTION_PERIOD_END_DATE)
  @Nullable
  private OffsetDateTime redemptionPeriodEndDate;

  static final String SERIALIZED_NAME_PENDING_DELETE_PERIOD_END_DATE = "pendingDeletePeriodEndDate";
  @SerializedName(SERIALIZED_NAME_PENDING_DELETE_PERIOD_END_DATE)
  @Nullable
  private OffsetDateTime pendingDeletePeriodEndDate;

  static final String SERIALIZED_NAME_AUTO_RENEW = "autoRenew";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW)
  @Nullable
  private Boolean autoRenew;

  public SyncDomainCommand() {
  }

  public SyncDomainCommand customer(@Nullable String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * Get customer
   * @return customer
   */
  @Nullable
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(@Nullable String customer) {
    this.customer = customer;
  }


  public SyncDomainCommand registryName(@Nullable String registryName) {
    this.registryName = registryName;
    return this;
  }

  /**
   * Get registryName
   * @return registryName
   */
  @Nullable
  public String getRegistryName() {
    return registryName;
  }

  public void setRegistryName(@Nullable String registryName) {
    this.registryName = registryName;
  }


  public SyncDomainCommand registryAccountLoginName(@Nullable String registryAccountLoginName) {
    this.registryAccountLoginName = registryAccountLoginName;
    return this;
  }

  /**
   * Get registryAccountLoginName
   * @return registryAccountLoginName
   */
  @Nullable
  public String getRegistryAccountLoginName() {
    return registryAccountLoginName;
  }

  public void setRegistryAccountLoginName(@Nullable String registryAccountLoginName) {
    this.registryAccountLoginName = registryAccountLoginName;
  }


  public SyncDomainCommand expiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * Get expiryDate
   * @return expiryDate
   */
  @Nullable
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public SyncDomainCommand registryAccountContactId(@Nullable String registryAccountContactId) {
    this.registryAccountContactId = registryAccountContactId;
    return this;
  }

  /**
   * Get registryAccountContactId
   * @return registryAccountContactId
   */
  @Nullable
  public String getRegistryAccountContactId() {
    return registryAccountContactId;
  }

  public void setRegistryAccountContactId(@Nullable String registryAccountContactId) {
    this.registryAccountContactId = registryAccountContactId;
  }


  public SyncDomainCommand allowDeleteUnregisteredDomains(@Nullable Boolean allowDeleteUnregisteredDomains) {
    this.allowDeleteUnregisteredDomains = allowDeleteUnregisteredDomains;
    return this;
  }

  /**
   * Get allowDeleteUnregisteredDomains
   * @return allowDeleteUnregisteredDomains
   */
  @Nullable
  public Boolean getAllowDeleteUnregisteredDomains() {
    return allowDeleteUnregisteredDomains;
  }

  public void setAllowDeleteUnregisteredDomains(@Nullable Boolean allowDeleteUnregisteredDomains) {
    this.allowDeleteUnregisteredDomains = allowDeleteUnregisteredDomains;
  }


  public SyncDomainCommand registrant(@Nullable String registrant) {
    this.registrant = registrant;
    return this;
  }

  /**
   * Get registrant
   * @return registrant
   */
  @Nullable
  public String getRegistrant() {
    return registrant;
  }

  public void setRegistrant(@Nullable String registrant) {
    this.registrant = registrant;
  }


  public SyncDomainCommand privacyProtect(@Nullable Boolean privacyProtect) {
    this.privacyProtect = privacyProtect;
    return this;
  }

  /**
   * Get privacyProtect
   * @return privacyProtect
   */
  @Nullable
  public Boolean getPrivacyProtect() {
    return privacyProtect;
  }

  public void setPrivacyProtect(@Nullable Boolean privacyProtect) {
    this.privacyProtect = privacyProtect;
  }


  public SyncDomainCommand brand(@Nullable String brand) {
    this.brand = brand;
    return this;
  }

  /**
   * Get brand
   * @return brand
   */
  @Nullable
  public String getBrand() {
    return brand;
  }

  public void setBrand(@Nullable String brand) {
    this.brand = brand;
  }


  public SyncDomainCommand redemptionPeriodEndDate(@Nullable OffsetDateTime redemptionPeriodEndDate) {
    this.redemptionPeriodEndDate = redemptionPeriodEndDate;
    return this;
  }

  /**
   * Get redemptionPeriodEndDate
   * @return redemptionPeriodEndDate
   */
  @Nullable
  public OffsetDateTime getRedemptionPeriodEndDate() {
    return redemptionPeriodEndDate;
  }

  public void setRedemptionPeriodEndDate(@Nullable OffsetDateTime redemptionPeriodEndDate) {
    this.redemptionPeriodEndDate = redemptionPeriodEndDate;
  }


  public SyncDomainCommand pendingDeletePeriodEndDate(@Nullable OffsetDateTime pendingDeletePeriodEndDate) {
    this.pendingDeletePeriodEndDate = pendingDeletePeriodEndDate;
    return this;
  }

  /**
   * Get pendingDeletePeriodEndDate
   * @return pendingDeletePeriodEndDate
   */
  @Nullable
  public OffsetDateTime getPendingDeletePeriodEndDate() {
    return pendingDeletePeriodEndDate;
  }

  public void setPendingDeletePeriodEndDate(@Nullable OffsetDateTime pendingDeletePeriodEndDate) {
    this.pendingDeletePeriodEndDate = pendingDeletePeriodEndDate;
  }


  public SyncDomainCommand autoRenew(@Nullable Boolean autoRenew) {
    this.autoRenew = autoRenew;
    return this;
  }

  /**
   * Get autoRenew
   * @return autoRenew
   */
  @Nullable
  public Boolean getAutoRenew() {
    return autoRenew;
  }

  public void setAutoRenew(@Nullable Boolean autoRenew) {
    this.autoRenew = autoRenew;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SyncDomainCommand syncDomainCommand = (SyncDomainCommand) o;
    return Objects.equals(this.customer, syncDomainCommand.customer) &&
        Objects.equals(this.registryName, syncDomainCommand.registryName) &&
        Objects.equals(this.registryAccountLoginName, syncDomainCommand.registryAccountLoginName) &&
        Objects.equals(this.expiryDate, syncDomainCommand.expiryDate) &&
        Objects.equals(this.registryAccountContactId, syncDomainCommand.registryAccountContactId) &&
        Objects.equals(this.allowDeleteUnregisteredDomains, syncDomainCommand.allowDeleteUnregisteredDomains) &&
        Objects.equals(this.registrant, syncDomainCommand.registrant) &&
        Objects.equals(this.privacyProtect, syncDomainCommand.privacyProtect) &&
        Objects.equals(this.brand, syncDomainCommand.brand) &&
        Objects.equals(this.redemptionPeriodEndDate, syncDomainCommand.redemptionPeriodEndDate) &&
        Objects.equals(this.pendingDeletePeriodEndDate, syncDomainCommand.pendingDeletePeriodEndDate) &&
        Objects.equals(this.autoRenew, syncDomainCommand.autoRenew);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customer, registryName, registryAccountLoginName, expiryDate, registryAccountContactId, allowDeleteUnregisteredDomains, registrant, privacyProtect, brand, redemptionPeriodEndDate, pendingDeletePeriodEndDate, autoRenew);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SyncDomainCommand {\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    registryName: ").append(toIndentedString(registryName)).append("\n");
    sb.append("    registryAccountLoginName: ").append(toIndentedString(registryAccountLoginName)).append("\n");
    sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
    sb.append("    registryAccountContactId: ").append(toIndentedString(registryAccountContactId)).append("\n");
    sb.append("    allowDeleteUnregisteredDomains: ").append(toIndentedString(allowDeleteUnregisteredDomains)).append("\n");
    sb.append("    registrant: ").append(toIndentedString(registrant)).append("\n");
    sb.append("    privacyProtect: ").append(toIndentedString(privacyProtect)).append("\n");
    sb.append("    brand: ").append(toIndentedString(brand)).append("\n");
    sb.append("    redemptionPeriodEndDate: ").append(toIndentedString(redemptionPeriodEndDate)).append("\n");
    sb.append("    pendingDeletePeriodEndDate: ").append(toIndentedString(pendingDeletePeriodEndDate)).append("\n");
    sb.append("    autoRenew: ").append(toIndentedString(autoRenew)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("customer", "registryName", "registryAccountLoginName", "expiryDate", "registryAccountContactId", "allowDeleteUnregisteredDomains", "registrant", "privacyProtect", "brand", "redemptionPeriodEndDate", "pendingDeletePeriodEndDate", "autoRenew"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SyncDomainCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SyncDomainCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SyncDomainCommand is not found in the empty JSON string", SyncDomainCommand.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if ((jsonObj.get("registryName") != null && !jsonObj.get("registryName").isJsonNull()) && !jsonObj.get("registryName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryName").toString()));
      }
      if ((jsonObj.get("registryAccountLoginName") != null && !jsonObj.get("registryAccountLoginName").isJsonNull()) && !jsonObj.get("registryAccountLoginName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryAccountLoginName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryAccountLoginName").toString()));
      }
      if ((jsonObj.get("registryAccountContactId") != null && !jsonObj.get("registryAccountContactId").isJsonNull()) && !jsonObj.get("registryAccountContactId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registryAccountContactId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registryAccountContactId").toString()));
      }
      if ((jsonObj.get("registrant") != null && !jsonObj.get("registrant").isJsonNull()) && !jsonObj.get("registrant").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registrant` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registrant").toString()));
      }
      if ((jsonObj.get("brand") != null && !jsonObj.get("brand").isJsonNull()) && !jsonObj.get("brand").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `brand` to be a primitive type in the JSON string but got `%s`", jsonObj.get("brand").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SyncDomainCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SyncDomainCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SyncDomainCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SyncDomainCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<SyncDomainCommand>() {
           @Override
           public void write(JsonWriter out, SyncDomainCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SyncDomainCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

