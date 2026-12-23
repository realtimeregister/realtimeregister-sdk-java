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
import com.realtimeregister.model.Language;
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
 * The command of a user update process.
 */

public class UpdateUserCommand {
  static final String SERIALIZED_NAME_FULL_NAME = "fullName";
  @SerializedName(SERIALIZED_NAME_FULL_NAME)
  @Nullable
  private String fullName;

  static final String SERIALIZED_NAME_EMAIL = "email";
  @SerializedName(SERIALIZED_NAME_EMAIL)
  @Nullable
  private String email;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  private String customer;

  static final String SERIALIZED_NAME_LANGUAGE = "language";
  @SerializedName(SERIALIZED_NAME_LANGUAGE)
  @Nullable
  private Language language;

  static final String SERIALIZED_NAME_API = "api";
  @SerializedName(SERIALIZED_NAME_API)
  @Nullable
  private Boolean api;

  static final String SERIALIZED_NAME_WEB = "web";
  @SerializedName(SERIALIZED_NAME_WEB)
  @Nullable
  private Boolean web;

  static final String SERIALIZED_NAME_ISPROXY = "isproxy";
  @SerializedName(SERIALIZED_NAME_ISPROXY)
  @Nullable
  private Boolean isproxy;

  static final String SERIALIZED_NAME_ROLES = "roles";
  @SerializedName(SERIALIZED_NAME_ROLES)
  @Nullable
  private Set<String> roles;

  static final String SERIALIZED_NAME_WHITELIST = "whitelist";
  @SerializedName(SERIALIZED_NAME_WHITELIST)
  @Nullable
  private Set<String> whitelist;

  static final String SERIALIZED_NAME_MFA_FORCED = "mfaForced";
  @SerializedName(SERIALIZED_NAME_MFA_FORCED)
  @Nullable
  private Boolean mfaForced;

  public UpdateUserCommand() {
  }

  public UpdateUserCommand fullName(@Nullable String fullName) {
    this.fullName = fullName;
    return this;
  }

  /**
   * Get fullName
   * @return fullName
   */
  @Nullable
  public String getFullName() {
    return fullName;
  }

  public void setFullName(@Nullable String fullName) {
    this.fullName = fullName;
  }


  public UpdateUserCommand email(@Nullable String email) {
    this.email = email;
    return this;
  }

  /**
   * Get email
   * @return email
   */
  @Nullable
  public String getEmail() {
    return email;
  }

  public void setEmail(@Nullable String email) {
    this.email = email;
  }


  public UpdateUserCommand customer(String customer) {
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


  public UpdateUserCommand language(@Nullable Language language) {
    this.language = language;
    return this;
  }

  /**
   * Get language
   * @return language
   */
  @Nullable
  public Language getLanguage() {
    return language;
  }

  public void setLanguage(@Nullable Language language) {
    this.language = language;
  }


  public UpdateUserCommand api(@Nullable Boolean api) {
    this.api = api;
    return this;
  }

  /**
   * Get api
   * @return api
   */
  @Nullable
  public Boolean getApi() {
    return api;
  }

  public void setApi(@Nullable Boolean api) {
    this.api = api;
  }


  public UpdateUserCommand web(@Nullable Boolean web) {
    this.web = web;
    return this;
  }

  /**
   * Get web
   * @return web
   */
  @Nullable
  public Boolean getWeb() {
    return web;
  }

  public void setWeb(@Nullable Boolean web) {
    this.web = web;
  }


  public UpdateUserCommand isproxy(@Nullable Boolean isproxy) {
    this.isproxy = isproxy;
    return this;
  }

  /**
   * Get isproxy
   * @return isproxy
   */
  @Nullable
  public Boolean getIsproxy() {
    return isproxy;
  }

  public void setIsproxy(@Nullable Boolean isproxy) {
    this.isproxy = isproxy;
  }


  public UpdateUserCommand roles(@Nullable Set<String> roles) {
    this.roles = roles;
    return this;
  }

  public UpdateUserCommand addRolesItem(String rolesItem) {
    if (this.roles == null) {
      this.roles = new LinkedHashSet<>();
    }
    this.roles.add(rolesItem);
    return this;
  }

  /**
   * Get roles
   * @return roles
   */
  @Nullable
  public Set<String> getRoles() {
    return roles;
  }

  public void setRoles(@Nullable Set<String> roles) {
    this.roles = roles;
  }


  public UpdateUserCommand whitelist(@Nullable Set<String> whitelist) {
    this.whitelist = whitelist;
    return this;
  }

  public UpdateUserCommand addWhitelistItem(String whitelistItem) {
    if (this.whitelist == null) {
      this.whitelist = new LinkedHashSet<>();
    }
    this.whitelist.add(whitelistItem);
    return this;
  }

  /**
   * Get whitelist
   * @return whitelist
   */
  @Nullable
  public Set<String> getWhitelist() {
    return whitelist;
  }

  public void setWhitelist(@Nullable Set<String> whitelist) {
    this.whitelist = whitelist;
  }


  public UpdateUserCommand mfaForced(@Nullable Boolean mfaForced) {
    this.mfaForced = mfaForced;
    return this;
  }

  /**
   * Get mfaForced
   * @return mfaForced
   */
  @Nullable
  public Boolean getMfaForced() {
    return mfaForced;
  }

  public void setMfaForced(@Nullable Boolean mfaForced) {
    this.mfaForced = mfaForced;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UpdateUserCommand updateUserCommand = (UpdateUserCommand) o;
    return Objects.equals(this.fullName, updateUserCommand.fullName) &&
        Objects.equals(this.email, updateUserCommand.email) &&
        Objects.equals(this.customer, updateUserCommand.customer) &&
        Objects.equals(this.language, updateUserCommand.language) &&
        Objects.equals(this.api, updateUserCommand.api) &&
        Objects.equals(this.web, updateUserCommand.web) &&
        Objects.equals(this.isproxy, updateUserCommand.isproxy) &&
        Objects.equals(this.roles, updateUserCommand.roles) &&
        Objects.equals(this.whitelist, updateUserCommand.whitelist) &&
        Objects.equals(this.mfaForced, updateUserCommand.mfaForced);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fullName, email, customer, language, api, web, isproxy, roles, whitelist, mfaForced);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateUserCommand {\n");
    sb.append("    fullName: ").append(toIndentedString(fullName)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    language: ").append(toIndentedString(language)).append("\n");
    sb.append("    api: ").append(toIndentedString(api)).append("\n");
    sb.append("    web: ").append(toIndentedString(web)).append("\n");
    sb.append("    isproxy: ").append(toIndentedString(isproxy)).append("\n");
    sb.append("    roles: ").append(toIndentedString(roles)).append("\n");
    sb.append("    whitelist: ").append(toIndentedString(whitelist)).append("\n");
    sb.append("    mfaForced: ").append(toIndentedString(mfaForced)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("fullName", "email", "customer", "language", "api", "web", "isproxy", "roles", "whitelist", "mfaForced"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("customer"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to UpdateUserCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!UpdateUserCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in UpdateUserCommand is not found in the empty JSON string", UpdateUserCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : UpdateUserCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("fullName") != null && !jsonObj.get("fullName").isJsonNull()) && !jsonObj.get("fullName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fullName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fullName").toString()));
      }
      if ((jsonObj.get("email") != null && !jsonObj.get("email").isJsonNull()) && !jsonObj.get("email").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `email` to be a primitive type in the JSON string but got `%s`", jsonObj.get("email").toString()));
      }
      if (!jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      // validate the optional field `language`
      if (jsonObj.get("language") != null && !jsonObj.get("language").isJsonNull()) {
        Language.validateJsonElement(jsonObj.get("language"));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("roles") != null && !jsonObj.get("roles").isJsonNull() && !jsonObj.get("roles").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `roles` to be an array in the JSON string but got `%s`", jsonObj.get("roles").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("whitelist") != null && !jsonObj.get("whitelist").isJsonNull() && !jsonObj.get("whitelist").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `whitelist` to be an array in the JSON string but got `%s`", jsonObj.get("whitelist").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!UpdateUserCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'UpdateUserCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<UpdateUserCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(UpdateUserCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<UpdateUserCommand>() {
           @Override
           public void write(JsonWriter out, UpdateUserCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public UpdateUserCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

