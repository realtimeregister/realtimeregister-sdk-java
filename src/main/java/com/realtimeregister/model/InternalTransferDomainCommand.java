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
import com.realtimeregister.model.ApprovalType;
import com.realtimeregister.model.CommandBillable;
import com.realtimeregister.model.CommandZone;
import com.realtimeregister.model.DomainCommandKeyData;
import com.realtimeregister.model.DomainContact;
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
 * The command of a domain incomingInternalTransfer process.
 */

public class InternalTransferDomainCommand {
  static final String SERIALIZED_NAME_BILLABLES = "billables";
  @SerializedName(SERIALIZED_NAME_BILLABLES)
  @Nullable
  private Set<CommandBillable> billables;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  private String customer;

  static final String SERIALIZED_NAME_REGISTRANT = "registrant";
  @SerializedName(SERIALIZED_NAME_REGISTRANT)
  private String registrant;

  static final String SERIALIZED_NAME_CONTACTS = "contacts";
  @SerializedName(SERIALIZED_NAME_CONTACTS)
  @Nullable
  private Set<DomainContact> contacts;

  static final String SERIALIZED_NAME_NS = "ns";
  @SerializedName(SERIALIZED_NAME_NS)
  @Nullable
  private Set<String> ns;

  static final String SERIALIZED_NAME_KEY_DATA = "keyData";
  @SerializedName(SERIALIZED_NAME_KEY_DATA)
  @Nullable
  private List<DomainCommandKeyData> keyData;

  static final String SERIALIZED_NAME_ZONE = "zone";
  @SerializedName(SERIALIZED_NAME_ZONE)
  @Nullable
  private CommandZone zone;

  static final String SERIALIZED_NAME_AUTHCODE = "authcode";
  @SerializedName(SERIALIZED_NAME_AUTHCODE)
  @Nullable
  private String authcode;

  static final String SERIALIZED_NAME_PERIOD = "period";
  @SerializedName(SERIALIZED_NAME_PERIOD)
  @Nullable
  private Integer period;

  static final String SERIALIZED_NAME_AUTO_RENEW = "autoRenew";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW)
  @Nullable
  private Boolean autoRenew;

  static final String SERIALIZED_NAME_PRIVACY_PROTECT = "privacyProtect";
  @SerializedName(SERIALIZED_NAME_PRIVACY_PROTECT)
  @Nullable
  private Boolean privacyProtect;

  static final String SERIALIZED_NAME_DESIGNATED_AGENT = "designatedAgent";
  @SerializedName(SERIALIZED_NAME_DESIGNATED_AGENT)
  @Nullable
  private ApprovalType designatedAgent;

  public InternalTransferDomainCommand() {
  }

  public InternalTransferDomainCommand billables(@Nullable Set<CommandBillable> billables) {
    this.billables = billables;
    return this;
  }

  public InternalTransferDomainCommand addBillablesItem(CommandBillable billablesItem) {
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


  public InternalTransferDomainCommand customer(String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * Get customer
   * @return customer
   */
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(String customer) {
    this.customer = customer;
  }


  public InternalTransferDomainCommand registrant(String registrant) {
    this.registrant = registrant;
    return this;
  }

  /**
   * The handle of the contact to use as registrant
   * @return registrant
   */
  public String getRegistrant() {
    return registrant;
  }

  public void setRegistrant(String registrant) {
    this.registrant = registrant;
  }


  public InternalTransferDomainCommand contacts(@Nullable Set<DomainContact> contacts) {
    this.contacts = contacts;
    return this;
  }

  public InternalTransferDomainCommand addContactsItem(DomainContact contactsItem) {
    if (this.contacts == null) {
      this.contacts = new LinkedHashSet<>();
    }
    this.contacts.add(contactsItem);
    return this;
  }

  /**
   * Get contacts
   * @return contacts
   */
  @Nullable
  public Set<DomainContact> getContacts() {
    return contacts;
  }

  public void setContacts(@Nullable Set<DomainContact> contacts) {
    this.contacts = contacts;
  }


  public InternalTransferDomainCommand ns(@Nullable Set<String> ns) {
    this.ns = ns;
    return this;
  }

  public InternalTransferDomainCommand addNsItem(String nsItem) {
    if (this.ns == null) {
      this.ns = new LinkedHashSet<>();
    }
    this.ns.add(nsItem);
    return this;
  }

  /**
   * List of name servers to use for the domain name
   * @return ns
   */
  @Nullable
  public Set<String> getNs() {
    return ns;
  }

  public void setNs(@Nullable Set<String> ns) {
    this.ns = ns;
  }


  public InternalTransferDomainCommand keyData(@Nullable List<DomainCommandKeyData> keyData) {
    this.keyData = keyData;
    return this;
  }

  public InternalTransferDomainCommand addKeyDataItem(DomainCommandKeyData keyDataItem) {
    if (this.keyData == null) {
      this.keyData = new ArrayList<>();
    }
    this.keyData.add(keyDataItem);
    return this;
  }

  /**
   * Get keyData
   * @return keyData
   */
  @Nullable
  public List<DomainCommandKeyData> getKeyData() {
    return keyData;
  }

  public void setKeyData(@Nullable List<DomainCommandKeyData> keyData) {
    this.keyData = keyData;
  }


  public InternalTransferDomainCommand zone(@Nullable CommandZone zone) {
    this.zone = zone;
    return this;
  }

  /**
   * Get zone
   * @return zone
   */
  @Nullable
  public CommandZone getZone() {
    return zone;
  }

  public void setZone(@Nullable CommandZone zone) {
    this.zone = zone;
  }


  public InternalTransferDomainCommand authcode(@Nullable String authcode) {
    this.authcode = authcode;
    return this;
  }

  /**
   * Get authcode
   * @return authcode
   */
  @Nullable
  public String getAuthcode() {
    return authcode;
  }

  public void setAuthcode(@Nullable String authcode) {
    this.authcode = authcode;
  }


  public InternalTransferDomainCommand period(@Nullable Integer period) {
    this.period = period;
    return this;
  }

  /**
   * The registration period in months, validation is TLD specific
   * minimum: 1
   * @return period
   */
  @Nullable
  public Integer getPeriod() {
    return period;
  }

  public void setPeriod(@Nullable Integer period) {
    this.period = period;
  }


  public InternalTransferDomainCommand autoRenew(@Nullable Boolean autoRenew) {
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


  public InternalTransferDomainCommand privacyProtect(@Nullable Boolean privacyProtect) {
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


  public InternalTransferDomainCommand designatedAgent(@Nullable ApprovalType designatedAgent) {
    this.designatedAgent = designatedAgent;
    return this;
  }

  /**
   * Get designatedAgent
   * @return designatedAgent
   */
  @Nullable
  public ApprovalType getDesignatedAgent() {
    return designatedAgent;
  }

  public void setDesignatedAgent(@Nullable ApprovalType designatedAgent) {
    this.designatedAgent = designatedAgent;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    InternalTransferDomainCommand internalTransferDomainCommand = (InternalTransferDomainCommand) o;
    return Objects.equals(this.billables, internalTransferDomainCommand.billables) &&
        Objects.equals(this.customer, internalTransferDomainCommand.customer) &&
        Objects.equals(this.registrant, internalTransferDomainCommand.registrant) &&
        Objects.equals(this.contacts, internalTransferDomainCommand.contacts) &&
        Objects.equals(this.ns, internalTransferDomainCommand.ns) &&
        Objects.equals(this.keyData, internalTransferDomainCommand.keyData) &&
        Objects.equals(this.zone, internalTransferDomainCommand.zone) &&
        Objects.equals(this.authcode, internalTransferDomainCommand.authcode) &&
        Objects.equals(this.period, internalTransferDomainCommand.period) &&
        Objects.equals(this.autoRenew, internalTransferDomainCommand.autoRenew) &&
        Objects.equals(this.privacyProtect, internalTransferDomainCommand.privacyProtect) &&
        Objects.equals(this.designatedAgent, internalTransferDomainCommand.designatedAgent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(billables, customer, registrant, contacts, ns, keyData, zone, authcode, period, autoRenew, privacyProtect, designatedAgent);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class InternalTransferDomainCommand {\n");
    sb.append("    billables: ").append(toIndentedString(billables)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    registrant: ").append(toIndentedString(registrant)).append("\n");
    sb.append("    contacts: ").append(toIndentedString(contacts)).append("\n");
    sb.append("    ns: ").append(toIndentedString(ns)).append("\n");
    sb.append("    keyData: ").append(toIndentedString(keyData)).append("\n");
    sb.append("    zone: ").append(toIndentedString(zone)).append("\n");
    sb.append("    authcode: ").append(toIndentedString(authcode)).append("\n");
    sb.append("    period: ").append(toIndentedString(period)).append("\n");
    sb.append("    autoRenew: ").append(toIndentedString(autoRenew)).append("\n");
    sb.append("    privacyProtect: ").append(toIndentedString(privacyProtect)).append("\n");
    sb.append("    designatedAgent: ").append(toIndentedString(designatedAgent)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("billables", "customer", "registrant", "contacts", "ns", "keyData", "zone", "authcode", "period", "autoRenew", "privacyProtect", "designatedAgent"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("customer", "registrant"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to InternalTransferDomainCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!InternalTransferDomainCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in InternalTransferDomainCommand is not found in the empty JSON string", InternalTransferDomainCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : InternalTransferDomainCommand.openapiRequiredFields) {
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
      if (!jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if (!jsonObj.get("registrant").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registrant` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registrant").toString()));
      }
      if (jsonObj.get("contacts") != null && !jsonObj.get("contacts").isJsonNull()) {
        JsonArray jsonArraycontacts = jsonObj.getAsJsonArray("contacts");
        if (jsonArraycontacts != null) {
          // ensure the json data is an array
          if (!jsonObj.get("contacts").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `contacts` to be an array in the JSON string but got `%s`", jsonObj.get("contacts").toString()));
          }

          // validate the optional field `contacts` (array)
          for (int i = 0; i < jsonArraycontacts.size(); i++) {
            DomainContact.validateJsonElement(jsonArraycontacts.get(i));
          };
        }
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("ns") != null && !jsonObj.get("ns").isJsonNull() && !jsonObj.get("ns").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `ns` to be an array in the JSON string but got `%s`", jsonObj.get("ns").toString()));
      }
      if (jsonObj.get("keyData") != null && !jsonObj.get("keyData").isJsonNull()) {
        JsonArray jsonArraykeyData = jsonObj.getAsJsonArray("keyData");
        if (jsonArraykeyData != null) {
          // ensure the json data is an array
          if (!jsonObj.get("keyData").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `keyData` to be an array in the JSON string but got `%s`", jsonObj.get("keyData").toString()));
          }

          // validate the optional field `keyData` (array)
          for (int i = 0; i < jsonArraykeyData.size(); i++) {
            DomainCommandKeyData.validateJsonElement(jsonArraykeyData.get(i));
          };
        }
      }
      // validate the optional field `zone`
      if (jsonObj.get("zone") != null && !jsonObj.get("zone").isJsonNull()) {
        CommandZone.validateJsonElement(jsonObj.get("zone"));
      }
      if ((jsonObj.get("authcode") != null && !jsonObj.get("authcode").isJsonNull()) && !jsonObj.get("authcode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `authcode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("authcode").toString()));
      }
      // validate the optional field `designatedAgent`
      if (jsonObj.get("designatedAgent") != null && !jsonObj.get("designatedAgent").isJsonNull()) {
        ApprovalType.validateJsonElement(jsonObj.get("designatedAgent"));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!InternalTransferDomainCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'InternalTransferDomainCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<InternalTransferDomainCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(InternalTransferDomainCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<InternalTransferDomainCommand>() {
           @Override
           public void write(JsonWriter out, InternalTransferDomainCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public InternalTransferDomainCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

