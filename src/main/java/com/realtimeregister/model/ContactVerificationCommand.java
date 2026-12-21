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
import com.realtimeregister.model.ContactVerificationClaim;
import com.realtimeregister.model.ContactVerificationMethod;
import com.realtimeregister.model.ContactVerificationProof;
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
 * A verification performed for the contact
 */

public class ContactVerificationCommand {
  static final String SERIALIZED_NAME_VERIFICATION_DATE = "verificationDate";
  @SerializedName(SERIALIZED_NAME_VERIFICATION_DATE)
  private OffsetDateTime verificationDate;

  static final String SERIALIZED_NAME_METHOD = "method";
  @SerializedName(SERIALIZED_NAME_METHOD)
  private ContactVerificationMethod method;

  static final String SERIALIZED_NAME_PROOF = "proof";
  @SerializedName(SERIALIZED_NAME_PROOF)
  private ContactVerificationProof proof;

  static final String SERIALIZED_NAME_EXTERNAL_ID = "externalId";
  @SerializedName(SERIALIZED_NAME_EXTERNAL_ID)
  private String externalId;

  static final String SERIALIZED_NAME_CLAIMS = "claims";
  @SerializedName(SERIALIZED_NAME_CLAIMS)
  private Set<ContactVerificationClaim> claims;

  public ContactVerificationCommand() {
  }

  public ContactVerificationCommand verificationDate(OffsetDateTime verificationDate) {
    this.verificationDate = verificationDate;
    return this;
  }

  /**
   * The date the contact has been verified
   * @return verificationDate
   */
  public OffsetDateTime getVerificationDate() {
    return verificationDate;
  }

  public void setVerificationDate(OffsetDateTime verificationDate) {
    this.verificationDate = verificationDate;
  }


  public ContactVerificationCommand method(ContactVerificationMethod method) {
    this.method = method;
    return this;
  }

  /**
   * The verification method
   * @return method
   */
  public ContactVerificationMethod getMethod() {
    return method;
  }

  public void setMethod(ContactVerificationMethod method) {
    this.method = method;
  }


  public ContactVerificationCommand proof(ContactVerificationProof proof) {
    this.proof = proof;
    return this;
  }

  /**
   * The verification proof
   * @return proof
   */
  public ContactVerificationProof getProof() {
    return proof;
  }

  public void setProof(ContactVerificationProof proof) {
    this.proof = proof;
  }


  public ContactVerificationCommand externalId(String externalId) {
    this.externalId = externalId;
    return this;
  }

  /**
   * The ID of the verification you have on file
   * @return externalId
   */
  public String getExternalId() {
    return externalId;
  }

  public void setExternalId(String externalId) {
    this.externalId = externalId;
  }


  public ContactVerificationCommand claims(Set<ContactVerificationClaim> claims) {
    this.claims = claims;
    return this;
  }

  public ContactVerificationCommand addClaimsItem(ContactVerificationClaim claimsItem) {
    if (this.claims == null) {
      this.claims = new LinkedHashSet<>();
    }
    this.claims.add(claimsItem);
    return this;
  }

  /**
   * Set of claims that are made with this verification
   * @return claims
   */
  public Set<ContactVerificationClaim> getClaims() {
    return claims;
  }

  public void setClaims(Set<ContactVerificationClaim> claims) {
    this.claims = claims;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ContactVerificationCommand contactVerificationCommand = (ContactVerificationCommand) o;
    return Objects.equals(this.verificationDate, contactVerificationCommand.verificationDate) &&
        Objects.equals(this.method, contactVerificationCommand.method) &&
        Objects.equals(this.proof, contactVerificationCommand.proof) &&
        Objects.equals(this.externalId, contactVerificationCommand.externalId) &&
        Objects.equals(this.claims, contactVerificationCommand.claims);
  }

  @Override
  public int hashCode() {
    return Objects.hash(verificationDate, method, proof, externalId, claims);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ContactVerificationCommand {\n");
    sb.append("    verificationDate: ").append(toIndentedString(verificationDate)).append("\n");
    sb.append("    method: ").append(toIndentedString(method)).append("\n");
    sb.append("    proof: ").append(toIndentedString(proof)).append("\n");
    sb.append("    externalId: ").append(toIndentedString(externalId)).append("\n");
    sb.append("    claims: ").append(toIndentedString(claims)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("verificationDate", "method", "proof", "externalId", "claims"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("verificationDate", "method", "proof", "externalId", "claims"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ContactVerificationCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ContactVerificationCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ContactVerificationCommand is not found in the empty JSON string", ContactVerificationCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ContactVerificationCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the required field `method`
      ContactVerificationMethod.validateJsonElement(jsonObj.get("method"));
      // validate the required field `proof`
      ContactVerificationProof.validateJsonElement(jsonObj.get("proof"));
      if (!jsonObj.get("externalId").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `externalId` to be a primitive type in the JSON string but got `%s`", jsonObj.get("externalId").toString()));
      }
      // ensure the required json array is present
      if (jsonObj.get("claims") == null) {
        throw new IllegalArgumentException("Expected the field `linkedContent` to be an array in the JSON string but got `null`");
      } else if (!jsonObj.get("claims").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `claims` to be an array in the JSON string but got `%s`", jsonObj.get("claims").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ContactVerificationCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ContactVerificationCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ContactVerificationCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ContactVerificationCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<ContactVerificationCommand>() {
           @Override
           public void write(JsonWriter out, ContactVerificationCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ContactVerificationCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

