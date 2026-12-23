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
import com.realtimeregister.model.SslDcvValidationResponse;
import com.realtimeregister.model.ValidationStatus;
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
 * SslValidationResponse
 */

public class SslValidationResponse {
  static final String SERIALIZED_NAME_ORGANIZATION = "organization";
  @SerializedName(SERIALIZED_NAME_ORGANIZATION)
  @Nullable
  private ValidationStatus organization;

  static final String SERIALIZED_NAME_DOCS = "docs";
  @SerializedName(SERIALIZED_NAME_DOCS)
  @Nullable
  private ValidationStatus docs;

  static final String SERIALIZED_NAME_VOICE = "voice";
  @SerializedName(SERIALIZED_NAME_VOICE)
  @Nullable
  private ValidationStatus voice;

  static final String SERIALIZED_NAME_WHOIS = "whois";
  @SerializedName(SERIALIZED_NAME_WHOIS)
  @Nullable
  private ValidationStatus whois;

  static final String SERIALIZED_NAME_AGREEMENT = "agreement";
  @SerializedName(SERIALIZED_NAME_AGREEMENT)
  @Nullable
  private ValidationStatus agreement;

  static final String SERIALIZED_NAME_DCV = "dcv";
  @SerializedName(SERIALIZED_NAME_DCV)
  @Nullable
  private List<SslDcvValidationResponse> dcv;

  public SslValidationResponse() {
  }

  public SslValidationResponse organization(@Nullable ValidationStatus organization) {
    this.organization = organization;
    return this;
  }

  /**
   * Get organization
   * @return organization
   */
  @Nullable
  public ValidationStatus getOrganization() {
    return organization;
  }

  public void setOrganization(@Nullable ValidationStatus organization) {
    this.organization = organization;
  }


  public SslValidationResponse docs(@Nullable ValidationStatus docs) {
    this.docs = docs;
    return this;
  }

  /**
   * Get docs
   * @return docs
   */
  @Nullable
  public ValidationStatus getDocs() {
    return docs;
  }

  public void setDocs(@Nullable ValidationStatus docs) {
    this.docs = docs;
  }


  public SslValidationResponse voice(@Nullable ValidationStatus voice) {
    this.voice = voice;
    return this;
  }

  /**
   * Get voice
   * @return voice
   */
  @Nullable
  public ValidationStatus getVoice() {
    return voice;
  }

  public void setVoice(@Nullable ValidationStatus voice) {
    this.voice = voice;
  }


  public SslValidationResponse whois(@Nullable ValidationStatus whois) {
    this.whois = whois;
    return this;
  }

  /**
   * Get whois
   * @return whois
   */
  @Nullable
  public ValidationStatus getWhois() {
    return whois;
  }

  public void setWhois(@Nullable ValidationStatus whois) {
    this.whois = whois;
  }


  public SslValidationResponse agreement(@Nullable ValidationStatus agreement) {
    this.agreement = agreement;
    return this;
  }

  /**
   * Get agreement
   * @return agreement
   */
  @Nullable
  public ValidationStatus getAgreement() {
    return agreement;
  }

  public void setAgreement(@Nullable ValidationStatus agreement) {
    this.agreement = agreement;
  }


  public SslValidationResponse dcv(@Nullable List<SslDcvValidationResponse> dcv) {
    this.dcv = dcv;
    return this;
  }

  public SslValidationResponse addDcvItem(SslDcvValidationResponse dcvItem) {
    if (this.dcv == null) {
      this.dcv = new ArrayList<>();
    }
    this.dcv.add(dcvItem);
    return this;
  }

  /**
   * Get dcv
   * @return dcv
   */
  @Nullable
  public List<SslDcvValidationResponse> getDcv() {
    return dcv;
  }

  public void setDcv(@Nullable List<SslDcvValidationResponse> dcv) {
    this.dcv = dcv;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SslValidationResponse sslValidationResponse = (SslValidationResponse) o;
    return Objects.equals(this.organization, sslValidationResponse.organization) &&
        Objects.equals(this.docs, sslValidationResponse.docs) &&
        Objects.equals(this.voice, sslValidationResponse.voice) &&
        Objects.equals(this.whois, sslValidationResponse.whois) &&
        Objects.equals(this.agreement, sslValidationResponse.agreement) &&
        Objects.equals(this.dcv, sslValidationResponse.dcv);
  }

  @Override
  public int hashCode() {
    return Objects.hash(organization, docs, voice, whois, agreement, dcv);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SslValidationResponse {\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
    sb.append("    docs: ").append(toIndentedString(docs)).append("\n");
    sb.append("    voice: ").append(toIndentedString(voice)).append("\n");
    sb.append("    whois: ").append(toIndentedString(whois)).append("\n");
    sb.append("    agreement: ").append(toIndentedString(agreement)).append("\n");
    sb.append("    dcv: ").append(toIndentedString(dcv)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("organization", "docs", "voice", "whois", "agreement", "dcv"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SslValidationResponse
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SslValidationResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SslValidationResponse is not found in the empty JSON string", SslValidationResponse.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `organization`
      if (jsonObj.get("organization") != null && !jsonObj.get("organization").isJsonNull()) {
        ValidationStatus.validateJsonElement(jsonObj.get("organization"));
      }
      // validate the optional field `docs`
      if (jsonObj.get("docs") != null && !jsonObj.get("docs").isJsonNull()) {
        ValidationStatus.validateJsonElement(jsonObj.get("docs"));
      }
      // validate the optional field `voice`
      if (jsonObj.get("voice") != null && !jsonObj.get("voice").isJsonNull()) {
        ValidationStatus.validateJsonElement(jsonObj.get("voice"));
      }
      // validate the optional field `whois`
      if (jsonObj.get("whois") != null && !jsonObj.get("whois").isJsonNull()) {
        ValidationStatus.validateJsonElement(jsonObj.get("whois"));
      }
      // validate the optional field `agreement`
      if (jsonObj.get("agreement") != null && !jsonObj.get("agreement").isJsonNull()) {
        ValidationStatus.validateJsonElement(jsonObj.get("agreement"));
      }
      if (jsonObj.get("dcv") != null && !jsonObj.get("dcv").isJsonNull()) {
        JsonArray jsonArraydcv = jsonObj.getAsJsonArray("dcv");
        if (jsonArraydcv != null) {
          // ensure the json data is an array
          if (!jsonObj.get("dcv").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dcv` to be an array in the JSON string but got `%s`", jsonObj.get("dcv").toString()));
          }

          // validate the optional field `dcv` (array)
          for (int i = 0; i < jsonArraydcv.size(); i++) {
            SslDcvValidationResponse.validateJsonElement(jsonArraydcv.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SslValidationResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SslValidationResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SslValidationResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SslValidationResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<SslValidationResponse>() {
           @Override
           public void write(JsonWriter out, SslValidationResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SslValidationResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

