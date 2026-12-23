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
import com.realtimeregister.model.ApprovalType;
import com.realtimeregister.model.CommandBillable;
import com.realtimeregister.model.DomainContact;
import com.realtimeregister.model.DomainStatus;
import com.realtimeregister.model.DsData;
import com.realtimeregister.model.KeyData;
import com.realtimeregister.model.UpdateDomainCommandZone;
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
 * Command to update a domain.
 */

public class UpdateDomainCommand {
  static final String SERIALIZED_NAME_BILLABLES = "billables";
  @SerializedName(SERIALIZED_NAME_BILLABLES)
  @Nullable
  private Set<CommandBillable> billables;

  static final String SERIALIZED_NAME_REGISTRANT = "registrant";
  @SerializedName(SERIALIZED_NAME_REGISTRANT)
  @Nullable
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
  private List<KeyData> keyData;

  static final String SERIALIZED_NAME_DS_DATA = "dsData";
  @SerializedName(SERIALIZED_NAME_DS_DATA)
  @Nullable
  private List<DsData> dsData;

  static final String SERIALIZED_NAME_ZONE = "zone";
  @SerializedName(SERIALIZED_NAME_ZONE)
  @Nullable
  private UpdateDomainCommandZone zone;

  static final String SERIALIZED_NAME_AUTHCODE = "authcode";
  @SerializedName(SERIALIZED_NAME_AUTHCODE)
  @Nullable
  private String authcode;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @Nullable
  private Set<DomainStatus> status;

  static final String SERIALIZED_NAME_AUTO_RENEW = "autoRenew";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW)
  @Nullable
  private Boolean autoRenew;

  static final String SERIALIZED_NAME_PRIVACY_PROTECT = "privacyProtect";
  @SerializedName(SERIALIZED_NAME_PRIVACY_PROTECT)
  @Nullable
  private Boolean privacyProtect;

  static final String SERIALIZED_NAME_AUTO_RENEW_PERIOD = "autoRenewPeriod";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW_PERIOD)
  @Nullable
  private Integer autoRenewPeriod;

  static final String SERIALIZED_NAME_DESIGNATED_AGENT = "designatedAgent";
  @SerializedName(SERIALIZED_NAME_DESIGNATED_AGENT)
  @Nullable
  private ApprovalType designatedAgent;

  public UpdateDomainCommand() {
  }

  public UpdateDomainCommand billables(@Nullable Set<CommandBillable> billables) {
    this.billables = billables;
    return this;
  }

  public UpdateDomainCommand addBillablesItem(CommandBillable billablesItem) {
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


  public UpdateDomainCommand registrant(@Nullable String registrant) {
    this.registrant = registrant;
    return this;
  }

  /**
   * New registrant handle for the domain
   * @return registrant
   */
  @Nullable
  public String getRegistrant() {
    return registrant;
  }

  public void setRegistrant(@Nullable String registrant) {
    this.registrant = registrant;
  }


  public UpdateDomainCommand contacts(@Nullable Set<DomainContact> contacts) {
    this.contacts = contacts;
    return this;
  }

  public UpdateDomainCommand addContactsItem(DomainContact contactsItem) {
    if (this.contacts == null) {
      this.contacts = new LinkedHashSet<>();
    }
    this.contacts.add(contactsItem);
    return this;
  }

  /**
   * Domain contacts and their role
   * @return contacts
   */
  @Nullable
  public Set<DomainContact> getContacts() {
    return contacts;
  }

  public void setContacts(@Nullable Set<DomainContact> contacts) {
    this.contacts = contacts;
  }


  public UpdateDomainCommand ns(@Nullable Set<String> ns) {
    this.ns = ns;
    return this;
  }

  public UpdateDomainCommand addNsItem(String nsItem) {
    if (this.ns == null) {
      this.ns = new LinkedHashSet<>();
    }
    this.ns.add(nsItem);
    return this;
  }

  /**
   * List of name servers to use for the domain name, to remove all name servers specify as empty list ([]). If a managed zone exists and the name servers are changed the managed zone is deleted after 7 days. If you want to change the vanity name servers of a zone, make sure the "zone" field is specified.
   * @return ns
   */
  @Nullable
  public Set<String> getNs() {
    return ns;
  }

  public void setNs(@Nullable Set<String> ns) {
    this.ns = ns;
  }


  public UpdateDomainCommand keyData(@Nullable List<KeyData> keyData) {
    this.keyData = keyData;
    return this;
  }

  public UpdateDomainCommand addKeyDataItem(KeyData keyDataItem) {
    if (this.keyData == null) {
      this.keyData = new ArrayList<>();
    }
    this.keyData.add(keyDataItem);
    return this;
  }

  /**
   * DNSSEC Key data for domain, to remove all key data records specify as empty list ([])
   * @return keyData
   */
  @Nullable
  public List<KeyData> getKeyData() {
    return keyData;
  }

  public void setKeyData(@Nullable List<KeyData> keyData) {
    this.keyData = keyData;
  }


  public UpdateDomainCommand dsData(@Nullable List<DsData> dsData) {
    this.dsData = dsData;
    return this;
  }

  public UpdateDomainCommand addDsDataItem(DsData dsDataItem) {
    if (this.dsData == null) {
      this.dsData = new ArrayList<>();
    }
    this.dsData.add(dsDataItem);
    return this;
  }

  /**
   * DNSSEC DS data for domain, the system does not accept new DS data records, this field can only be used to remove DS data records. If a matching key data record is added the corresponding DS data record is automatically removed. To remove all DS data records specify as empty list ([])
   * @return dsData
   */
  @Nullable
  public List<DsData> getDsData() {
    return dsData;
  }

  public void setDsData(@Nullable List<DsData> dsData) {
    this.dsData = dsData;
  }


  public UpdateDomainCommand zone(@Nullable UpdateDomainCommandZone zone) {
    this.zone = zone;
    return this;
  }

  /**
   * DNS template to use for the domain name, to remove an existing zone without creating a new one omit this field and specify the "ns" field as an empty list ([])
   * @return zone
   */
  @Nullable
  public UpdateDomainCommandZone getZone() {
    return zone;
  }

  public void setZone(@Nullable UpdateDomainCommandZone zone) {
    this.zone = zone;
  }


  public UpdateDomainCommand authcode(@Nullable String authcode) {
    this.authcode = authcode;
    return this;
  }

  /**
   * The new auth code for the domain name, if specified as empty string ("") a new random auth code will be generated
   * @return authcode
   */
  @Nullable
  public String getAuthcode() {
    return authcode;
  }

  public void setAuthcode(@Nullable String authcode) {
    this.authcode = authcode;
  }


  public UpdateDomainCommand status(@Nullable Set<DomainStatus> status) {
    this.status = status;
    return this;
  }

  public UpdateDomainCommand addStatusItem(DomainStatus statusItem) {
    if (this.status == null) {
      this.status = new LinkedHashSet<>();
    }
    this.status.add(statusItem);
    return this;
  }

  /**
   * New domain statuses, you can only add and remove CLIENT_* statuses, IRTPC_TRANSFER_PROHIBITED can only be removed, other statuses must remain unchanged. <p><i>Gateway</i> users with the <code>SET_REGISTRAR_STATUS</code> permission can add and remove REGISTRAR_* statuses on gateway accounts. Towards the registry these are mapped to CLIENT_* statuses.
   * @return status
   */
  @Nullable
  public Set<DomainStatus> getStatus() {
    return status;
  }

  public void setStatus(@Nullable Set<DomainStatus> status) {
    this.status = status;
  }


  public UpdateDomainCommand autoRenew(@Nullable Boolean autoRenew) {
    this.autoRenew = autoRenew;
    return this;
  }

  /**
   * The auto renew setting for the domain name
   * @return autoRenew
   */
  @Nullable
  public Boolean getAutoRenew() {
    return autoRenew;
  }

  public void setAutoRenew(@Nullable Boolean autoRenew) {
    this.autoRenew = autoRenew;
  }


  public UpdateDomainCommand privacyProtect(@Nullable Boolean privacyProtect) {
    this.privacyProtect = privacyProtect;
    return this;
  }

  /**
   * Privacy protect setting
   * @return privacyProtect
   */
  @Nullable
  public Boolean getPrivacyProtect() {
    return privacyProtect;
  }

  public void setPrivacyProtect(@Nullable Boolean privacyProtect) {
    this.privacyProtect = privacyProtect;
  }


  public UpdateDomainCommand autoRenewPeriod(@Nullable Integer autoRenewPeriod) {
    this.autoRenewPeriod = autoRenewPeriod;
    return this;
  }

  /**
   * Auto renewal period in months. Registry specific values are available in metadata.
   * minimum: 1
   * @return autoRenewPeriod
   */
  @Nullable
  public Integer getAutoRenewPeriod() {
    return autoRenewPeriod;
  }

  public void setAutoRenewPeriod(@Nullable Integer autoRenewPeriod) {
    this.autoRenewPeriod = autoRenewPeriod;
  }


  public UpdateDomainCommand designatedAgent(@Nullable ApprovalType designatedAgent) {
    this.designatedAgent = designatedAgent;
    return this;
  }

  /**
   * Indicates for whom you are acting as a designated agent. If a registry does not allow you to be designated agent or interaction with the registrant is still required this parameter is silently ignored. To use this field with any other value then "NONE" the requesting user must have the <code>DESIGNATED_AGENT</code> permission.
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
    UpdateDomainCommand updateDomainCommand = (UpdateDomainCommand) o;
    return Objects.equals(this.billables, updateDomainCommand.billables) &&
        Objects.equals(this.registrant, updateDomainCommand.registrant) &&
        Objects.equals(this.contacts, updateDomainCommand.contacts) &&
        Objects.equals(this.ns, updateDomainCommand.ns) &&
        Objects.equals(this.keyData, updateDomainCommand.keyData) &&
        Objects.equals(this.dsData, updateDomainCommand.dsData) &&
        Objects.equals(this.zone, updateDomainCommand.zone) &&
        Objects.equals(this.authcode, updateDomainCommand.authcode) &&
        Objects.equals(this.status, updateDomainCommand.status) &&
        Objects.equals(this.autoRenew, updateDomainCommand.autoRenew) &&
        Objects.equals(this.privacyProtect, updateDomainCommand.privacyProtect) &&
        Objects.equals(this.autoRenewPeriod, updateDomainCommand.autoRenewPeriod) &&
        Objects.equals(this.designatedAgent, updateDomainCommand.designatedAgent);
  }

  @Override
  public int hashCode() {
    return Objects.hash(billables, registrant, contacts, ns, keyData, dsData, zone, authcode, status, autoRenew, privacyProtect, autoRenewPeriod, designatedAgent);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateDomainCommand {\n");
    sb.append("    billables: ").append(toIndentedString(billables)).append("\n");
    sb.append("    registrant: ").append(toIndentedString(registrant)).append("\n");
    sb.append("    contacts: ").append(toIndentedString(contacts)).append("\n");
    sb.append("    ns: ").append(toIndentedString(ns)).append("\n");
    sb.append("    keyData: ").append(toIndentedString(keyData)).append("\n");
    sb.append("    dsData: ").append(toIndentedString(dsData)).append("\n");
    sb.append("    zone: ").append(toIndentedString(zone)).append("\n");
    sb.append("    authcode: ").append(toIndentedString(authcode)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    autoRenew: ").append(toIndentedString(autoRenew)).append("\n");
    sb.append("    privacyProtect: ").append(toIndentedString(privacyProtect)).append("\n");
    sb.append("    autoRenewPeriod: ").append(toIndentedString(autoRenewPeriod)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("billables", "registrant", "contacts", "ns", "keyData", "dsData", "zone", "authcode", "status", "autoRenew", "privacyProtect", "autoRenewPeriod", "designatedAgent"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to UpdateDomainCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!UpdateDomainCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in UpdateDomainCommand is not found in the empty JSON string", UpdateDomainCommand.openapiRequiredFields.toString()));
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
      if ((jsonObj.get("registrant") != null && !jsonObj.get("registrant").isJsonNull()) && !jsonObj.get("registrant").isJsonPrimitive()) {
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
            KeyData.validateJsonElement(jsonArraykeyData.get(i));
          };
        }
      }
      if (jsonObj.get("dsData") != null && !jsonObj.get("dsData").isJsonNull()) {
        JsonArray jsonArraydsData = jsonObj.getAsJsonArray("dsData");
        if (jsonArraydsData != null) {
          // ensure the json data is an array
          if (!jsonObj.get("dsData").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dsData` to be an array in the JSON string but got `%s`", jsonObj.get("dsData").toString()));
          }

          // validate the optional field `dsData` (array)
          for (int i = 0; i < jsonArraydsData.size(); i++) {
            DsData.validateJsonElement(jsonArraydsData.get(i));
          };
        }
      }
      // validate the optional field `zone`
      if (jsonObj.get("zone") != null && !jsonObj.get("zone").isJsonNull()) {
        UpdateDomainCommandZone.validateJsonElement(jsonObj.get("zone"));
      }
      if ((jsonObj.get("authcode") != null && !jsonObj.get("authcode").isJsonNull()) && !jsonObj.get("authcode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `authcode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("authcode").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull() && !jsonObj.get("status").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `status` to be an array in the JSON string but got `%s`", jsonObj.get("status").toString()));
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
       if (!UpdateDomainCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'UpdateDomainCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<UpdateDomainCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(UpdateDomainCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<UpdateDomainCommand>() {
           @Override
           public void write(JsonWriter out, UpdateDomainCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public UpdateDomainCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

