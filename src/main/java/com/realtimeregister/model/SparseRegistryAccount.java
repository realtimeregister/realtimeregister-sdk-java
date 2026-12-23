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
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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
 * A registry account <p>The shape a <code>fields</code> selection answers with: RegistryAccount with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full RegistryAccount and its guarantees back.
 */

public class SparseRegistryAccount {
  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  static final String SERIALIZED_NAME_LOGIN_NAME = "loginName";
  @SerializedName(SERIALIZED_NAME_LOGIN_NAME)
  @Nullable
  private String loginName;

  static final String SERIALIZED_NAME_SEND_WDRP_NOTIFICATIONS = "sendWdrpNotifications";
  @SerializedName(SERIALIZED_NAME_SEND_WDRP_NOTIFICATIONS)
  @Nullable
  private Boolean sendWdrpNotifications;

  static final String SERIALIZED_NAME_SEND_ERRP_NOTIFICATIONS = "sendErrpNotifications";
  @SerializedName(SERIALIZED_NAME_SEND_ERRP_NOTIFICATIONS)
  @Nullable
  private Boolean sendErrpNotifications;

  static final String SERIALIZED_NAME_SHOW_RDAP_RESELLER = "showRdapReseller";
  @SerializedName(SERIALIZED_NAME_SHOW_RDAP_RESELLER)
  @Nullable
  private Boolean showRdapReseller;

  static final String SERIALIZED_NAME_TLDS = "tlds";
  @SerializedName(SERIALIZED_NAME_TLDS)
  @Nullable
  private List<String> tlds;

  static final String SERIALIZED_NAME_IANA_ID = "ianaId";
  @SerializedName(SERIALIZED_NAME_IANA_ID)
  @Nullable
  private Integer ianaId;

  static final String SERIALIZED_NAME_REGISTRAR_IDENTIFIER = "registrarIdentifier";
  @SerializedName(SERIALIZED_NAME_REGISTRAR_IDENTIFIER)
  @Nullable
  private String registrarIdentifier;

  static final String SERIALIZED_NAME_REGISTRAR_SIGNATURE = "registrarSignature";
  @SerializedName(SERIALIZED_NAME_REGISTRAR_SIGNATURE)
  @Nullable
  private String registrarSignature;

  static final String SERIALIZED_NAME_RENAMED_HOST_DOMAIN = "renamedHostDomain";
  @SerializedName(SERIALIZED_NAME_RENAMED_HOST_DOMAIN)
  @Nullable
  private String renamedHostDomain;

  static final String SERIALIZED_NAME_VALIDATION_CATEGORY = "validationCategory";
  @SerializedName(SERIALIZED_NAME_VALIDATION_CATEGORY)
  @Nullable
  private String validationCategory;

  static final String SERIALIZED_NAME_REGISTRANT_CHANGE_APPROVAL_REQUIRED = "registrantChangeApprovalRequired";
  @SerializedName(SERIALIZED_NAME_REGISTRANT_CHANGE_APPROVAL_REQUIRED)
  @Nullable
  private Boolean registrantChangeApprovalRequired;

  static final String SERIALIZED_NAME_REGISTRANT_CHANGE_TRANSFER_LOCK = "registrantChangeTransferLock";
  @SerializedName(SERIALIZED_NAME_REGISTRANT_CHANGE_TRANSFER_LOCK)
  @Nullable
  private Boolean registrantChangeTransferLock;

  static final String SERIALIZED_NAME_ALLOW_DESIGNATED_AGENT = "allowDesignatedAgent";
  @SerializedName(SERIALIZED_NAME_ALLOW_DESIGNATED_AGENT)
  @Nullable
  private ApprovalType allowDesignatedAgent;

  static final String SERIALIZED_NAME_OWNER = "owner";
  @SerializedName(SERIALIZED_NAME_OWNER)
  @Nullable
  private String owner;

  static final String SERIALIZED_NAME_REGISTRY = "registry";
  @SerializedName(SERIALIZED_NAME_REGISTRY)
  @Nullable
  private String registry;

  public SparseRegistryAccount() {
  }

  public SparseRegistryAccount name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * The company name on the accreditation
   * @return name
   */
  @Nullable
  public String getName() {
    return name;
  }

  public void setName(@Nullable String name) {
    this.name = name;
  }


  public SparseRegistryAccount loginName(@Nullable String loginName) {
    this.loginName = loginName;
    return this;
  }

  /**
   * The login name to the registry
   * @return loginName
   */
  @Nullable
  public String getLoginName() {
    return loginName;
  }

  public void setLoginName(@Nullable String loginName) {
    this.loginName = loginName;
  }


  public SparseRegistryAccount sendWdrpNotifications(@Nullable Boolean sendWdrpNotifications) {
    this.sendWdrpNotifications = sendWdrpNotifications;
    return this;
  }

  /**
   * Whether or not WDRP or equivalent notifications are enabled
   * @return sendWdrpNotifications
   */
  @Nullable
  public Boolean getSendWdrpNotifications() {
    return sendWdrpNotifications;
  }

  public void setSendWdrpNotifications(@Nullable Boolean sendWdrpNotifications) {
    this.sendWdrpNotifications = sendWdrpNotifications;
  }


  public SparseRegistryAccount sendErrpNotifications(@Nullable Boolean sendErrpNotifications) {
    this.sendErrpNotifications = sendErrpNotifications;
    return this;
  }

  /**
   * Whether or not ERRP or equivalent notifications are enabled
   * @return sendErrpNotifications
   */
  @Nullable
  public Boolean getSendErrpNotifications() {
    return sendErrpNotifications;
  }

  public void setSendErrpNotifications(@Nullable Boolean sendErrpNotifications) {
    this.sendErrpNotifications = sendErrpNotifications;
  }


  public SparseRegistryAccount showRdapReseller(@Nullable Boolean showRdapReseller) {
    this.showRdapReseller = showRdapReseller;
    return this;
  }

  /**
   * Whether or not the reseller is shown in RDAP responses
   * @return showRdapReseller
   */
  @Nullable
  public Boolean getShowRdapReseller() {
    return showRdapReseller;
  }

  public void setShowRdapReseller(@Nullable Boolean showRdapReseller) {
    this.showRdapReseller = showRdapReseller;
  }


  public SparseRegistryAccount tlds(@Nullable List<String> tlds) {
    this.tlds = tlds;
    return this;
  }

  public SparseRegistryAccount addTldsItem(String tldsItem) {
    if (this.tlds == null) {
      this.tlds = new ArrayList<>();
    }
    this.tlds.add(tldsItem);
    return this;
  }

  /**
   * The TLDs activated on this account
   * @return tlds
   */
  @Nullable
  public List<String> getTlds() {
    return tlds;
  }

  public void setTlds(@Nullable List<String> tlds) {
    this.tlds = tlds;
  }


  public SparseRegistryAccount ianaId(@Nullable Integer ianaId) {
    this.ianaId = ianaId;
    return this;
  }

  /**
   * IANA ID of the registrar, only for gTLD registries
   * @return ianaId
   */
  @Nullable
  public Integer getIanaId() {
    return ianaId;
  }

  public void setIanaId(@Nullable Integer ianaId) {
    this.ianaId = ianaId;
  }


  public SparseRegistryAccount registrarIdentifier(@Nullable String registrarIdentifier) {
    this.registrarIdentifier = registrarIdentifier;
    return this;
  }

  /**
   * Identifier of the registrar at the registry, when different from the loginName
   * @return registrarIdentifier
   */
  @Nullable
  public String getRegistrarIdentifier() {
    return registrarIdentifier;
  }

  public void setRegistrarIdentifier(@Nullable String registrarIdentifier) {
    this.registrarIdentifier = registrarIdentifier;
  }


  public SparseRegistryAccount registrarSignature(@Nullable String registrarSignature) {
    this.registrarSignature = registrarSignature;
    return this;
  }

  /**
   * Signatory of the registrar on restore reports
   * @return registrarSignature
   */
  @Nullable
  public String getRegistrarSignature() {
    return registrarSignature;
  }

  public void setRegistrarSignature(@Nullable String registrarSignature) {
    this.registrarSignature = registrarSignature;
  }


  public SparseRegistryAccount renamedHostDomain(@Nullable String renamedHostDomain) {
    this.renamedHostDomain = renamedHostDomain;
    return this;
  }

  /**
   * Domain to be used for host renaming during auto delete
   * @return renamedHostDomain
   */
  @Nullable
  public String getRenamedHostDomain() {
    return renamedHostDomain;
  }

  public void setRenamedHostDomain(@Nullable String renamedHostDomain) {
    this.renamedHostDomain = renamedHostDomain;
  }


  public SparseRegistryAccount validationCategory(@Nullable String validationCategory) {
    this.validationCategory = validationCategory;
    return this;
  }

  /**
   * The required validation category
   * @return validationCategory
   */
  @Nullable
  public String getValidationCategory() {
    return validationCategory;
  }

  public void setValidationCategory(@Nullable String validationCategory) {
    this.validationCategory = validationCategory;
  }


  public SparseRegistryAccount registrantChangeApprovalRequired(@Nullable Boolean registrantChangeApprovalRequired) {
    this.registrantChangeApprovalRequired = registrantChangeApprovalRequired;
    return this;
  }

  /**
   * Whether or not the IRTP-C change of registrant process is active
   * @return registrantChangeApprovalRequired
   */
  @Nullable
  public Boolean getRegistrantChangeApprovalRequired() {
    return registrantChangeApprovalRequired;
  }

  public void setRegistrantChangeApprovalRequired(@Nullable Boolean registrantChangeApprovalRequired) {
    this.registrantChangeApprovalRequired = registrantChangeApprovalRequired;
  }


  public SparseRegistryAccount registrantChangeTransferLock(@Nullable Boolean registrantChangeTransferLock) {
    this.registrantChangeTransferLock = registrantChangeTransferLock;
    return this;
  }

  /**
   * Whether or not the IRTP-C 60 day transfer lock after change of registrant is applied
   * @return registrantChangeTransferLock
   */
  @Nullable
  public Boolean getRegistrantChangeTransferLock() {
    return registrantChangeTransferLock;
  }

  public void setRegistrantChangeTransferLock(@Nullable Boolean registrantChangeTransferLock) {
    this.registrantChangeTransferLock = registrantChangeTransferLock;
  }


  public SparseRegistryAccount allowDesignatedAgent(@Nullable ApprovalType allowDesignatedAgent) {
    this.allowDesignatedAgent = allowDesignatedAgent;
    return this;
  }

  /**
   * The allowed usage of designated agent
   * @return allowDesignatedAgent
   */
  @Nullable
  public ApprovalType getAllowDesignatedAgent() {
    return allowDesignatedAgent;
  }

  public void setAllowDesignatedAgent(@Nullable ApprovalType allowDesignatedAgent) {
    this.allowDesignatedAgent = allowDesignatedAgent;
  }


  public SparseRegistryAccount owner(@Nullable String owner) {
    this.owner = owner;
    return this;
  }

  /**
   * The customer handle
   * @return owner
   */
  @Nullable
  public String getOwner() {
    return owner;
  }

  public void setOwner(@Nullable String owner) {
    this.owner = owner;
  }


  public SparseRegistryAccount registry(@Nullable String registry) {
    this.registry = registry;
    return this;
  }

  /**
   * The registry
   * @return registry
   */
  @Nullable
  public String getRegistry() {
    return registry;
  }

  public void setRegistry(@Nullable String registry) {
    this.registry = registry;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseRegistryAccount sparseRegistryAccount = (SparseRegistryAccount) o;
    return Objects.equals(this.name, sparseRegistryAccount.name) &&
        Objects.equals(this.loginName, sparseRegistryAccount.loginName) &&
        Objects.equals(this.sendWdrpNotifications, sparseRegistryAccount.sendWdrpNotifications) &&
        Objects.equals(this.sendErrpNotifications, sparseRegistryAccount.sendErrpNotifications) &&
        Objects.equals(this.showRdapReseller, sparseRegistryAccount.showRdapReseller) &&
        Objects.equals(this.tlds, sparseRegistryAccount.tlds) &&
        Objects.equals(this.ianaId, sparseRegistryAccount.ianaId) &&
        Objects.equals(this.registrarIdentifier, sparseRegistryAccount.registrarIdentifier) &&
        Objects.equals(this.registrarSignature, sparseRegistryAccount.registrarSignature) &&
        Objects.equals(this.renamedHostDomain, sparseRegistryAccount.renamedHostDomain) &&
        Objects.equals(this.validationCategory, sparseRegistryAccount.validationCategory) &&
        Objects.equals(this.registrantChangeApprovalRequired, sparseRegistryAccount.registrantChangeApprovalRequired) &&
        Objects.equals(this.registrantChangeTransferLock, sparseRegistryAccount.registrantChangeTransferLock) &&
        Objects.equals(this.allowDesignatedAgent, sparseRegistryAccount.allowDesignatedAgent) &&
        Objects.equals(this.owner, sparseRegistryAccount.owner) &&
        Objects.equals(this.registry, sparseRegistryAccount.registry);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, loginName, sendWdrpNotifications, sendErrpNotifications, showRdapReseller, tlds, ianaId, registrarIdentifier, registrarSignature, renamedHostDomain, validationCategory, registrantChangeApprovalRequired, registrantChangeTransferLock, allowDesignatedAgent, owner, registry);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseRegistryAccount {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    loginName: ").append(toIndentedString(loginName)).append("\n");
    sb.append("    sendWdrpNotifications: ").append(toIndentedString(sendWdrpNotifications)).append("\n");
    sb.append("    sendErrpNotifications: ").append(toIndentedString(sendErrpNotifications)).append("\n");
    sb.append("    showRdapReseller: ").append(toIndentedString(showRdapReseller)).append("\n");
    sb.append("    tlds: ").append(toIndentedString(tlds)).append("\n");
    sb.append("    ianaId: ").append(toIndentedString(ianaId)).append("\n");
    sb.append("    registrarIdentifier: ").append(toIndentedString(registrarIdentifier)).append("\n");
    sb.append("    registrarSignature: ").append(toIndentedString(registrarSignature)).append("\n");
    sb.append("    renamedHostDomain: ").append(toIndentedString(renamedHostDomain)).append("\n");
    sb.append("    validationCategory: ").append(toIndentedString(validationCategory)).append("\n");
    sb.append("    registrantChangeApprovalRequired: ").append(toIndentedString(registrantChangeApprovalRequired)).append("\n");
    sb.append("    registrantChangeTransferLock: ").append(toIndentedString(registrantChangeTransferLock)).append("\n");
    sb.append("    allowDesignatedAgent: ").append(toIndentedString(allowDesignatedAgent)).append("\n");
    sb.append("    owner: ").append(toIndentedString(owner)).append("\n");
    sb.append("    registry: ").append(toIndentedString(registry)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("name", "loginName", "sendWdrpNotifications", "sendErrpNotifications", "showRdapReseller", "tlds", "ianaId", "registrarIdentifier", "registrarSignature", "renamedHostDomain", "validationCategory", "registrantChangeApprovalRequired", "registrantChangeTransferLock", "allowDesignatedAgent", "owner", "registry"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseRegistryAccount
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseRegistryAccount.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseRegistryAccount is not found in the empty JSON string", SparseRegistryAccount.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      if ((jsonObj.get("loginName") != null && !jsonObj.get("loginName").isJsonNull()) && !jsonObj.get("loginName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `loginName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("loginName").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("tlds") != null && !jsonObj.get("tlds").isJsonNull() && !jsonObj.get("tlds").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `tlds` to be an array in the JSON string but got `%s`", jsonObj.get("tlds").toString()));
      }
      if ((jsonObj.get("registrarIdentifier") != null && !jsonObj.get("registrarIdentifier").isJsonNull()) && !jsonObj.get("registrarIdentifier").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registrarIdentifier` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registrarIdentifier").toString()));
      }
      if ((jsonObj.get("registrarSignature") != null && !jsonObj.get("registrarSignature").isJsonNull()) && !jsonObj.get("registrarSignature").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registrarSignature` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registrarSignature").toString()));
      }
      if ((jsonObj.get("renamedHostDomain") != null && !jsonObj.get("renamedHostDomain").isJsonNull()) && !jsonObj.get("renamedHostDomain").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `renamedHostDomain` to be a primitive type in the JSON string but got `%s`", jsonObj.get("renamedHostDomain").toString()));
      }
      if ((jsonObj.get("validationCategory") != null && !jsonObj.get("validationCategory").isJsonNull()) && !jsonObj.get("validationCategory").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `validationCategory` to be a primitive type in the JSON string but got `%s`", jsonObj.get("validationCategory").toString()));
      }
      // validate the optional field `allowDesignatedAgent`
      if (jsonObj.get("allowDesignatedAgent") != null && !jsonObj.get("allowDesignatedAgent").isJsonNull()) {
        ApprovalType.validateJsonElement(jsonObj.get("allowDesignatedAgent"));
      }
      if ((jsonObj.get("owner") != null && !jsonObj.get("owner").isJsonNull()) && !jsonObj.get("owner").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `owner` to be a primitive type in the JSON string but got `%s`", jsonObj.get("owner").toString()));
      }
      if ((jsonObj.get("registry") != null && !jsonObj.get("registry").isJsonNull()) && !jsonObj.get("registry").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `registry` to be a primitive type in the JSON string but got `%s`", jsonObj.get("registry").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseRegistryAccount.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseRegistryAccount' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseRegistryAccount> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseRegistryAccount.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseRegistryAccount>() {
           @Override
           public void write(JsonWriter out, SparseRegistryAccount value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseRegistryAccount read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

