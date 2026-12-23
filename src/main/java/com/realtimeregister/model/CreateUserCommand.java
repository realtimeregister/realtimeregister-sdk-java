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
 * The command of a user create process.
 */

public class CreateUserCommand {
  static final String SERIALIZED_NAME_FULL_NAME = "fullName";
  @SerializedName(SERIALIZED_NAME_FULL_NAME)
  private String fullName;

  static final String SERIALIZED_NAME_EMAIL = "email";
  @SerializedName(SERIALIZED_NAME_EMAIL)
  private String email;

  static final String SERIALIZED_NAME_LANGUAGE = "language";
  @SerializedName(SERIALIZED_NAME_LANGUAGE)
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

  public CreateUserCommand() {
  }

  public CreateUserCommand fullName(String fullName) {
    this.fullName = fullName;
    return this;
  }

  /**
   * Get fullName
   * @return fullName
   */
  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }


  public CreateUserCommand email(String email) {
    this.email = email;
    return this;
  }

  /**
   * Get email
   * @return email
   */
  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }


  public CreateUserCommand language(Language language) {
    this.language = language;
    return this;
  }

  /**
   * Get language
   * @return language
   */
  public Language getLanguage() {
    return language;
  }

  public void setLanguage(Language language) {
    this.language = language;
  }


  public CreateUserCommand api(@Nullable Boolean api) {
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


  public CreateUserCommand web(@Nullable Boolean web) {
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


  public CreateUserCommand isproxy(@Nullable Boolean isproxy) {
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


  public CreateUserCommand roles(@Nullable Set<String> roles) {
    this.roles = roles;
    return this;
  }

  public CreateUserCommand addRolesItem(String rolesItem) {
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


  public CreateUserCommand whitelist(@Nullable Set<String> whitelist) {
    this.whitelist = whitelist;
    return this;
  }

  public CreateUserCommand addWhitelistItem(String whitelistItem) {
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


  public CreateUserCommand mfaForced(@Nullable Boolean mfaForced) {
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
    CreateUserCommand createUserCommand = (CreateUserCommand) o;
    return Objects.equals(this.fullName, createUserCommand.fullName) &&
        Objects.equals(this.email, createUserCommand.email) &&
        Objects.equals(this.language, createUserCommand.language) &&
        Objects.equals(this.api, createUserCommand.api) &&
        Objects.equals(this.web, createUserCommand.web) &&
        Objects.equals(this.isproxy, createUserCommand.isproxy) &&
        Objects.equals(this.roles, createUserCommand.roles) &&
        Objects.equals(this.whitelist, createUserCommand.whitelist) &&
        Objects.equals(this.mfaForced, createUserCommand.mfaForced);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fullName, email, language, api, web, isproxy, roles, whitelist, mfaForced);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateUserCommand {\n");
    sb.append("    fullName: ").append(toIndentedString(fullName)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("fullName", "email", "language", "api", "web", "isproxy", "roles", "whitelist", "mfaForced"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("fullName", "email", "language"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to CreateUserCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!CreateUserCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in CreateUserCommand is not found in the empty JSON string", CreateUserCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : CreateUserCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("fullName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `fullName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("fullName").toString()));
      }
      if (!jsonObj.get("email").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `email` to be a primitive type in the JSON string but got `%s`", jsonObj.get("email").toString()));
      }
      // validate the required field `language`
      Language.validateJsonElement(jsonObj.get("language"));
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
       if (!CreateUserCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'CreateUserCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<CreateUserCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(CreateUserCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<CreateUserCommand>() {
           @Override
           public void write(JsonWriter out, CreateUserCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public CreateUserCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

