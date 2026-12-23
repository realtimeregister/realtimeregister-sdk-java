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
import com.realtimeregister.model.IdnType;
import com.realtimeregister.model.LanguageCode;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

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
 * Syntax restrictions on the domain name
 */

public class DomainSyntax {
  static final String SERIALIZED_NAME_MIN_LENGTH = "minLength";
  @SerializedName(SERIALIZED_NAME_MIN_LENGTH)
  private Integer minLength;

  static final String SERIALIZED_NAME_MAX_LENGTH = "maxLength";
  @SerializedName(SERIALIZED_NAME_MAX_LENGTH)
  private Integer maxLength;

  static final String SERIALIZED_NAME_IDN_TYPE = "idnType";
  @SerializedName(SERIALIZED_NAME_IDN_TYPE)
  @Nullable
  private IdnType idnType;

  static final String SERIALIZED_NAME_ALLOWED_CHARACTERS = "allowedCharacters";
  @SerializedName(SERIALIZED_NAME_ALLOWED_CHARACTERS)
  @Nullable
  private String allowedCharacters;

  static final String SERIALIZED_NAME_LANGUAGE_CODES = "languageCodes";
  @SerializedName(SERIALIZED_NAME_LANGUAGE_CODES)
  @Nullable
  private Map<String, LanguageCode> languageCodes;

  static final String SERIALIZED_NAME_IDN_SUPPORT = "idnSupport";
  @SerializedName(SERIALIZED_NAME_IDN_SUPPORT)
  private Boolean idnSupport;

  public DomainSyntax() {
  }

  public DomainSyntax minLength(Integer minLength) {
    this.minLength = minLength;
    return this;
  }

  /**
   * The minimum length of the domain name
   * @return minLength
   */
  public Integer getMinLength() {
    return minLength;
  }

  public void setMinLength(Integer minLength) {
    this.minLength = minLength;
  }


  public DomainSyntax maxLength(Integer maxLength) {
    this.maxLength = maxLength;
    return this;
  }

  /**
   * The maximum length of the domain name
   * @return maxLength
   */
  public Integer getMaxLength() {
    return maxLength;
  }

  public void setMaxLength(Integer maxLength) {
    this.maxLength = maxLength;
  }


  public DomainSyntax idnType(@Nullable IdnType idnType) {
    this.idnType = idnType;
    return this;
  }

  /**
   * The IDN standard the TLD applies
   * @return idnType
   */
  @Nullable
  public IdnType getIdnType() {
    return idnType;
  }

  public void setIdnType(@Nullable IdnType idnType) {
    this.idnType = idnType;
  }


  public DomainSyntax allowedCharacters(@Nullable String allowedCharacters) {
    this.allowedCharacters = allowedCharacters;
    return this;
  }

  /**
   * The characters allowed in the domain name
   * @return allowedCharacters
   */
  @Nullable
  public String getAllowedCharacters() {
    return allowedCharacters;
  }

  public void setAllowedCharacters(@Nullable String allowedCharacters) {
    this.allowedCharacters = allowedCharacters;
  }


  public DomainSyntax languageCodes(@Nullable Map<String, LanguageCode> languageCodes) {
    this.languageCodes = languageCodes;
    return this;
  }

  public DomainSyntax putLanguageCodesItem(String key, LanguageCode languageCodesItem) {
    if (this.languageCodes == null) {
      this.languageCodes = new HashMap<>();
    }
    this.languageCodes.put(key, languageCodesItem);
    return this;
  }

  /**
   * The language codes supported by the TLD, keyed by language code
   * @return languageCodes
   */
  @Nullable
  public Map<String, LanguageCode> getLanguageCodes() {
    return languageCodes;
  }

  public void setLanguageCodes(@Nullable Map<String, LanguageCode> languageCodes) {
    this.languageCodes = languageCodes;
  }


  public DomainSyntax idnSupport(Boolean idnSupport) {
    this.idnSupport = idnSupport;
    return this;
  }

  /**
   * Whether the TLD supports internationalized domain names
   * @return idnSupport
   */
  public Boolean getIdnSupport() {
    return idnSupport;
  }

  public void setIdnSupport(Boolean idnSupport) {
    this.idnSupport = idnSupport;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DomainSyntax domainSyntax = (DomainSyntax) o;
    return Objects.equals(this.minLength, domainSyntax.minLength) &&
        Objects.equals(this.maxLength, domainSyntax.maxLength) &&
        Objects.equals(this.idnType, domainSyntax.idnType) &&
        Objects.equals(this.allowedCharacters, domainSyntax.allowedCharacters) &&
        Objects.equals(this.languageCodes, domainSyntax.languageCodes) &&
        Objects.equals(this.idnSupport, domainSyntax.idnSupport);
  }

  @Override
  public int hashCode() {
    return Objects.hash(minLength, maxLength, idnType, allowedCharacters, languageCodes, idnSupport);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DomainSyntax {\n");
    sb.append("    minLength: ").append(toIndentedString(minLength)).append("\n");
    sb.append("    maxLength: ").append(toIndentedString(maxLength)).append("\n");
    sb.append("    idnType: ").append(toIndentedString(idnType)).append("\n");
    sb.append("    allowedCharacters: ").append(toIndentedString(allowedCharacters)).append("\n");
    sb.append("    languageCodes: ").append(toIndentedString(languageCodes)).append("\n");
    sb.append("    idnSupport: ").append(toIndentedString(idnSupport)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("minLength", "maxLength", "idnType", "allowedCharacters", "languageCodes", "idnSupport"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("minLength", "maxLength", "idnSupport"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DomainSyntax
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DomainSyntax.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DomainSyntax is not found in the empty JSON string", DomainSyntax.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : DomainSyntax.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `idnType`
      if (jsonObj.get("idnType") != null && !jsonObj.get("idnType").isJsonNull()) {
        IdnType.validateJsonElement(jsonObj.get("idnType"));
      }
      if ((jsonObj.get("allowedCharacters") != null && !jsonObj.get("allowedCharacters").isJsonNull()) && !jsonObj.get("allowedCharacters").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `allowedCharacters` to be a primitive type in the JSON string but got `%s`", jsonObj.get("allowedCharacters").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!DomainSyntax.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'DomainSyntax' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<DomainSyntax> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(DomainSyntax.class));

       return (TypeAdapter<T>) new TypeAdapter<DomainSyntax>() {
           @Override
           public void write(JsonWriter out, DomainSyntax value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public DomainSyntax read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

