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
import com.realtimeregister.model.DomainCommandDsData;
import com.realtimeregister.model.DomainCommandKeyData;
import com.realtimeregister.model.DomainContact;
import com.realtimeregister.model.DomainStatus;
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
 * The command of a domain autoUpdate process.
 */

public class AutoUpdateDomainCommand {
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
  private List<DomainCommandKeyData> keyData;

  static final String SERIALIZED_NAME_DS_DATA = "dsData";
  @SerializedName(SERIALIZED_NAME_DS_DATA)
  @Nullable
  private Set<DomainCommandDsData> dsData;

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

  static final String SERIALIZED_NAME_AUTO_RENEW_PERIOD = "autoRenewPeriod";
  @SerializedName(SERIALIZED_NAME_AUTO_RENEW_PERIOD)
  @Nullable
  private Integer autoRenewPeriod;

  public AutoUpdateDomainCommand() {
  }

  public AutoUpdateDomainCommand registrant(@Nullable String registrant) {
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


  public AutoUpdateDomainCommand contacts(@Nullable Set<DomainContact> contacts) {
    this.contacts = contacts;
    return this;
  }

  public AutoUpdateDomainCommand addContactsItem(DomainContact contactsItem) {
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


  public AutoUpdateDomainCommand ns(@Nullable Set<String> ns) {
    this.ns = ns;
    return this;
  }

  public AutoUpdateDomainCommand addNsItem(String nsItem) {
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


  public AutoUpdateDomainCommand keyData(@Nullable List<DomainCommandKeyData> keyData) {
    this.keyData = keyData;
    return this;
  }

  public AutoUpdateDomainCommand addKeyDataItem(DomainCommandKeyData keyDataItem) {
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


  public AutoUpdateDomainCommand dsData(@Nullable Set<DomainCommandDsData> dsData) {
    this.dsData = dsData;
    return this;
  }

  public AutoUpdateDomainCommand addDsDataItem(DomainCommandDsData dsDataItem) {
    if (this.dsData == null) {
      this.dsData = new LinkedHashSet<>();
    }
    this.dsData.add(dsDataItem);
    return this;
  }

  /**
   * Get dsData
   * @return dsData
   */
  @Nullable
  public Set<DomainCommandDsData> getDsData() {
    return dsData;
  }

  public void setDsData(@Nullable Set<DomainCommandDsData> dsData) {
    this.dsData = dsData;
  }


  public AutoUpdateDomainCommand authcode(@Nullable String authcode) {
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


  public AutoUpdateDomainCommand status(@Nullable Set<DomainStatus> status) {
    this.status = status;
    return this;
  }

  public AutoUpdateDomainCommand addStatusItem(DomainStatus statusItem) {
    if (this.status == null) {
      this.status = new LinkedHashSet<>();
    }
    this.status.add(statusItem);
    return this;
  }

  /**
   * Get status
   * @return status
   */
  @Nullable
  public Set<DomainStatus> getStatus() {
    return status;
  }

  public void setStatus(@Nullable Set<DomainStatus> status) {
    this.status = status;
  }


  public AutoUpdateDomainCommand autoRenew(@Nullable Boolean autoRenew) {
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


  public AutoUpdateDomainCommand autoRenewPeriod(@Nullable Integer autoRenewPeriod) {
    this.autoRenewPeriod = autoRenewPeriod;
    return this;
  }

  /**
   * Auto renewal period in months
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



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AutoUpdateDomainCommand autoUpdateDomainCommand = (AutoUpdateDomainCommand) o;
    return Objects.equals(this.registrant, autoUpdateDomainCommand.registrant) &&
        Objects.equals(this.contacts, autoUpdateDomainCommand.contacts) &&
        Objects.equals(this.ns, autoUpdateDomainCommand.ns) &&
        Objects.equals(this.keyData, autoUpdateDomainCommand.keyData) &&
        Objects.equals(this.dsData, autoUpdateDomainCommand.dsData) &&
        Objects.equals(this.authcode, autoUpdateDomainCommand.authcode) &&
        Objects.equals(this.status, autoUpdateDomainCommand.status) &&
        Objects.equals(this.autoRenew, autoUpdateDomainCommand.autoRenew) &&
        Objects.equals(this.autoRenewPeriod, autoUpdateDomainCommand.autoRenewPeriod);
  }

  @Override
  public int hashCode() {
    return Objects.hash(registrant, contacts, ns, keyData, dsData, authcode, status, autoRenew, autoRenewPeriod);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AutoUpdateDomainCommand {\n");
    sb.append("    registrant: ").append(toIndentedString(registrant)).append("\n");
    sb.append("    contacts: ").append(toIndentedString(contacts)).append("\n");
    sb.append("    ns: ").append(toIndentedString(ns)).append("\n");
    sb.append("    keyData: ").append(toIndentedString(keyData)).append("\n");
    sb.append("    dsData: ").append(toIndentedString(dsData)).append("\n");
    sb.append("    authcode: ").append(toIndentedString(authcode)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    autoRenew: ").append(toIndentedString(autoRenew)).append("\n");
    sb.append("    autoRenewPeriod: ").append(toIndentedString(autoRenewPeriod)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("registrant", "contacts", "ns", "keyData", "dsData", "authcode", "status", "autoRenew", "autoRenewPeriod"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to AutoUpdateDomainCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!AutoUpdateDomainCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in AutoUpdateDomainCommand is not found in the empty JSON string", AutoUpdateDomainCommand.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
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
            DomainCommandKeyData.validateJsonElement(jsonArraykeyData.get(i));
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
            DomainCommandDsData.validateJsonElement(jsonArraydsData.get(i));
          };
        }
      }
      if ((jsonObj.get("authcode") != null && !jsonObj.get("authcode").isJsonNull()) && !jsonObj.get("authcode").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `authcode` to be a primitive type in the JSON string but got `%s`", jsonObj.get("authcode").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull() && !jsonObj.get("status").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `status` to be an array in the JSON string but got `%s`", jsonObj.get("status").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!AutoUpdateDomainCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'AutoUpdateDomainCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<AutoUpdateDomainCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(AutoUpdateDomainCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<AutoUpdateDomainCommand>() {
           @Override
           public void write(JsonWriter out, AutoUpdateDomainCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public AutoUpdateDomainCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

