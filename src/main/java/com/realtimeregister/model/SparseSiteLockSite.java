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
import com.realtimeregister.model.SiteLockAddOn;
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
 * A SiteLock site <p>The shape a <code>fields</code> selection answers with: SiteLockSite with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full SiteLockSite and its guarantees back.
 */

public class SparseSiteLockSite {
  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  @Nullable
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_ACCOUNT = "account";
  @SerializedName(SERIALIZED_NAME_ACCOUNT)
  @Nullable
  private String account;

  static final String SERIALIZED_NAME_DOMAIN_NAME = "domainName";
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAME)
  @Nullable
  private String domainName;

  static final String SERIALIZED_NAME_PLAN = "plan";
  @SerializedName(SERIALIZED_NAME_PLAN)
  @Nullable
  private String plan;

  static final String SERIALIZED_NAME_RENEWAL_DATE = "renewalDate";
  @SerializedName(SERIALIZED_NAME_RENEWAL_DATE)
  @Nullable
  private OffsetDateTime renewalDate;

  static final String SERIALIZED_NAME_ADD_ONS = "addOns";
  @SerializedName(SERIALIZED_NAME_ADD_ONS)
  @Nullable
  private Set<SiteLockAddOn> addOns;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  public SparseSiteLockSite() {
  }

  public SparseSiteLockSite createdDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the site was created
   * @return createdDate
   */
  @Nullable
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public SparseSiteLockSite updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * The date the site was last updated
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public SparseSiteLockSite account(@Nullable String account) {
    this.account = account;
    return this;
  }

  /**
   * The username of the account the site belongs to
   * @return account
   */
  @Nullable
  public String getAccount() {
    return account;
  }

  public void setAccount(@Nullable String account) {
    this.account = account;
  }


  public SparseSiteLockSite domainName(@Nullable String domainName) {
    this.domainName = domainName;
    return this;
  }

  /**
   * The domain name of the site
   * @return domainName
   */
  @Nullable
  public String getDomainName() {
    return domainName;
  }

  public void setDomainName(@Nullable String domainName) {
    this.domainName = domainName;
  }


  public SparseSiteLockSite plan(@Nullable String plan) {
    this.plan = plan;
    return this;
  }

  /**
   * The SiteLock plan of the site
   * @return plan
   */
  @Nullable
  public String getPlan() {
    return plan;
  }

  public void setPlan(@Nullable String plan) {
    this.plan = plan;
  }


  public SparseSiteLockSite renewalDate(@Nullable OffsetDateTime renewalDate) {
    this.renewalDate = renewalDate;
    return this;
  }

  /**
   * The date the site is renewed
   * @return renewalDate
   */
  @Nullable
  public OffsetDateTime getRenewalDate() {
    return renewalDate;
  }

  public void setRenewalDate(@Nullable OffsetDateTime renewalDate) {
    this.renewalDate = renewalDate;
  }


  public SparseSiteLockSite addOns(@Nullable Set<SiteLockAddOn> addOns) {
    this.addOns = addOns;
    return this;
  }

  public SparseSiteLockSite addAddOnsItem(SiteLockAddOn addOnsItem) {
    if (this.addOns == null) {
      this.addOns = new LinkedHashSet<>();
    }
    this.addOns.add(addOnsItem);
    return this;
  }

  /**
   * The add-ons of the site
   * @return addOns
   */
  @Nullable
  public Set<SiteLockAddOn> getAddOns() {
    return addOns;
  }

  public void setAddOns(@Nullable Set<SiteLockAddOn> addOns) {
    this.addOns = addOns;
  }


  public SparseSiteLockSite customer(@Nullable String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer handle the account belongs to
   * @return customer
   */
  @Nullable
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(@Nullable String customer) {
    this.customer = customer;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseSiteLockSite sparseSiteLockSite = (SparseSiteLockSite) o;
    return Objects.equals(this.createdDate, sparseSiteLockSite.createdDate) &&
        Objects.equals(this.updatedDate, sparseSiteLockSite.updatedDate) &&
        Objects.equals(this.account, sparseSiteLockSite.account) &&
        Objects.equals(this.domainName, sparseSiteLockSite.domainName) &&
        Objects.equals(this.plan, sparseSiteLockSite.plan) &&
        Objects.equals(this.renewalDate, sparseSiteLockSite.renewalDate) &&
        Objects.equals(this.addOns, sparseSiteLockSite.addOns) &&
        Objects.equals(this.customer, sparseSiteLockSite.customer);
  }

  @Override
  public int hashCode() {
    return Objects.hash(createdDate, updatedDate, account, domainName, plan, renewalDate, addOns, customer);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseSiteLockSite {\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    account: ").append(toIndentedString(account)).append("\n");
    sb.append("    domainName: ").append(toIndentedString(domainName)).append("\n");
    sb.append("    plan: ").append(toIndentedString(plan)).append("\n");
    sb.append("    renewalDate: ").append(toIndentedString(renewalDate)).append("\n");
    sb.append("    addOns: ").append(toIndentedString(addOns)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("createdDate", "updatedDate", "account", "domainName", "plan", "renewalDate", "addOns", "customer"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseSiteLockSite
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseSiteLockSite.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseSiteLockSite is not found in the empty JSON string", SparseSiteLockSite.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("account") != null && !jsonObj.get("account").isJsonNull()) && !jsonObj.get("account").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `account` to be a primitive type in the JSON string but got `%s`", jsonObj.get("account").toString()));
      }
      if ((jsonObj.get("domainName") != null && !jsonObj.get("domainName").isJsonNull()) && !jsonObj.get("domainName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domainName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("domainName").toString()));
      }
      if ((jsonObj.get("plan") != null && !jsonObj.get("plan").isJsonNull()) && !jsonObj.get("plan").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `plan` to be a primitive type in the JSON string but got `%s`", jsonObj.get("plan").toString()));
      }
      if (jsonObj.get("addOns") != null && !jsonObj.get("addOns").isJsonNull()) {
        JsonArray jsonArrayaddOns = jsonObj.getAsJsonArray("addOns");
        if (jsonArrayaddOns != null) {
          // ensure the json data is an array
          if (!jsonObj.get("addOns").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `addOns` to be an array in the JSON string but got `%s`", jsonObj.get("addOns").toString()));
          }

          // validate the optional field `addOns` (array)
          for (int i = 0; i < jsonArrayaddOns.size(); i++) {
            SiteLockAddOn.validateJsonElement(jsonArrayaddOns.get(i));
          };
        }
      }
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseSiteLockSite.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseSiteLockSite' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseSiteLockSite> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseSiteLockSite.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseSiteLockSite>() {
           @Override
           public void write(JsonWriter out, SparseSiteLockSite value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseSiteLockSite read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

