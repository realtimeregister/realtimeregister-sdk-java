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
 * A requirement the verification of the registrant has to meet
 */

public class VerificationRequirement {
  static final String SERIALIZED_NAME_CLAIMS = "claims";
  @SerializedName(SERIALIZED_NAME_CLAIMS)
  @Nullable
  private Set<ContactVerificationClaim> claims;

  static final String SERIALIZED_NAME_METHODS = "methods";
  @SerializedName(SERIALIZED_NAME_METHODS)
  @Nullable
  private Set<ContactVerificationMethod> methods;

  static final String SERIALIZED_NAME_PROOFS = "proofs";
  @SerializedName(SERIALIZED_NAME_PROOFS)
  @Nullable
  private Set<ContactVerificationProof> proofs;

  static final String SERIALIZED_NAME_MAX_AGE = "maxAge";
  @SerializedName(SERIALIZED_NAME_MAX_AGE)
  @Nullable
  private String maxAge;

  public VerificationRequirement() {
  }

  public VerificationRequirement claims(@Nullable Set<ContactVerificationClaim> claims) {
    this.claims = claims;
    return this;
  }

  public VerificationRequirement addClaimsItem(ContactVerificationClaim claimsItem) {
    if (this.claims == null) {
      this.claims = new LinkedHashSet<>();
    }
    this.claims.add(claimsItem);
    return this;
  }

  /**
   * The claims of which any must be present in the verification
   * @return claims
   */
  @Nullable
  public Set<ContactVerificationClaim> getClaims() {
    return claims;
  }

  public void setClaims(@Nullable Set<ContactVerificationClaim> claims) {
    this.claims = claims;
  }


  public VerificationRequirement methods(@Nullable Set<ContactVerificationMethod> methods) {
    this.methods = methods;
    return this;
  }

  public VerificationRequirement addMethodsItem(ContactVerificationMethod methodsItem) {
    if (this.methods == null) {
      this.methods = new LinkedHashSet<>();
    }
    this.methods.add(methodsItem);
    return this;
  }

  /**
   * The allowed verification methods, any method is allowed if absent
   * @return methods
   */
  @Nullable
  public Set<ContactVerificationMethod> getMethods() {
    return methods;
  }

  public void setMethods(@Nullable Set<ContactVerificationMethod> methods) {
    this.methods = methods;
  }


  public VerificationRequirement proofs(@Nullable Set<ContactVerificationProof> proofs) {
    this.proofs = proofs;
    return this;
  }

  public VerificationRequirement addProofsItem(ContactVerificationProof proofsItem) {
    if (this.proofs == null) {
      this.proofs = new LinkedHashSet<>();
    }
    this.proofs.add(proofsItem);
    return this;
  }

  /**
   * The allowed proofs, any proof is allowed if absent
   * @return proofs
   */
  @Nullable
  public Set<ContactVerificationProof> getProofs() {
    return proofs;
  }

  public void setProofs(@Nullable Set<ContactVerificationProof> proofs) {
    this.proofs = proofs;
  }


  public VerificationRequirement maxAge(@Nullable String maxAge) {
    this.maxAge = maxAge;
    return this;
  }

  /**
   * The maximum age of the verification, as an ISO-8601 period
   * @return maxAge
   */
  @Nullable
  public String getMaxAge() {
    return maxAge;
  }

  public void setMaxAge(@Nullable String maxAge) {
    this.maxAge = maxAge;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    VerificationRequirement verificationRequirement = (VerificationRequirement) o;
    return Objects.equals(this.claims, verificationRequirement.claims) &&
        Objects.equals(this.methods, verificationRequirement.methods) &&
        Objects.equals(this.proofs, verificationRequirement.proofs) &&
        Objects.equals(this.maxAge, verificationRequirement.maxAge);
  }

  @Override
  public int hashCode() {
    return Objects.hash(claims, methods, proofs, maxAge);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class VerificationRequirement {\n");
    sb.append("    claims: ").append(toIndentedString(claims)).append("\n");
    sb.append("    methods: ").append(toIndentedString(methods)).append("\n");
    sb.append("    proofs: ").append(toIndentedString(proofs)).append("\n");
    sb.append("    maxAge: ").append(toIndentedString(maxAge)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("claims", "methods", "proofs", "maxAge"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to VerificationRequirement
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!VerificationRequirement.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in VerificationRequirement is not found in the empty JSON string", VerificationRequirement.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // ensure the optional json data is an array if present
      if (jsonObj.get("claims") != null && !jsonObj.get("claims").isJsonNull() && !jsonObj.get("claims").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `claims` to be an array in the JSON string but got `%s`", jsonObj.get("claims").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("methods") != null && !jsonObj.get("methods").isJsonNull() && !jsonObj.get("methods").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `methods` to be an array in the JSON string but got `%s`", jsonObj.get("methods").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("proofs") != null && !jsonObj.get("proofs").isJsonNull() && !jsonObj.get("proofs").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `proofs` to be an array in the JSON string but got `%s`", jsonObj.get("proofs").toString()));
      }
      if ((jsonObj.get("maxAge") != null && !jsonObj.get("maxAge").isJsonNull()) && !jsonObj.get("maxAge").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `maxAge` to be a primitive type in the JSON string but got `%s`", jsonObj.get("maxAge").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!VerificationRequirement.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'VerificationRequirement' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<VerificationRequirement> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(VerificationRequirement.class));

       return (TypeAdapter<T>) new TypeAdapter<VerificationRequirement>() {
           @Override
           public void write(JsonWriter out, VerificationRequirement value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public VerificationRequirement read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

