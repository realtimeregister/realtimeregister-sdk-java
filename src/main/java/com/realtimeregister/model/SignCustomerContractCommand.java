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
import java.io.IOException;
import java.util.Arrays;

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
 * The command of a contract sign process.
 */

public class SignCustomerContractCommand {
  static final String SERIALIZED_NAME_SIGNEE_NAME = "signeeName";
  @SerializedName(SERIALIZED_NAME_SIGNEE_NAME)
  @Nullable
  private String signeeName;

  static final String SERIALIZED_NAME_SIGNEE_IP = "signeeIp";
  @SerializedName(SERIALIZED_NAME_SIGNEE_IP)
  @Nullable
  private String signeeIp;

  public SignCustomerContractCommand() {
  }

  public SignCustomerContractCommand signeeName(@Nullable String signeeName) {
    this.signeeName = signeeName;
    return this;
  }

  /**
   * Get signeeName
   * @return signeeName
   */
  @Nullable
  public String getSigneeName() {
    return signeeName;
  }

  public void setSigneeName(@Nullable String signeeName) {
    this.signeeName = signeeName;
  }


  public SignCustomerContractCommand signeeIp(@Nullable String signeeIp) {
    this.signeeIp = signeeIp;
    return this;
  }

  /**
   * Get signeeIp
   * @return signeeIp
   */
  @Nullable
  public String getSigneeIp() {
    return signeeIp;
  }

  public void setSigneeIp(@Nullable String signeeIp) {
    this.signeeIp = signeeIp;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SignCustomerContractCommand signCustomerContractCommand = (SignCustomerContractCommand) o;
    return Objects.equals(this.signeeName, signCustomerContractCommand.signeeName) &&
        Objects.equals(this.signeeIp, signCustomerContractCommand.signeeIp);
  }

  @Override
  public int hashCode() {
    return Objects.hash(signeeName, signeeIp);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SignCustomerContractCommand {\n");
    sb.append("    signeeName: ").append(toIndentedString(signeeName)).append("\n");
    sb.append("    signeeIp: ").append(toIndentedString(signeeIp)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("signeeName", "signeeIp"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SignCustomerContractCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SignCustomerContractCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SignCustomerContractCommand is not found in the empty JSON string", SignCustomerContractCommand.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("signeeName") != null && !jsonObj.get("signeeName").isJsonNull()) && !jsonObj.get("signeeName").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `signeeName` to be a primitive type in the JSON string but got `%s`", jsonObj.get("signeeName").toString()));
      }
      if ((jsonObj.get("signeeIp") != null && !jsonObj.get("signeeIp").isJsonNull()) && !jsonObj.get("signeeIp").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `signeeIp` to be a primitive type in the JSON string but got `%s`", jsonObj.get("signeeIp").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SignCustomerContractCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SignCustomerContractCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SignCustomerContractCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SignCustomerContractCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<SignCustomerContractCommand>() {
           @Override
           public void write(JsonWriter out, SignCustomerContractCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SignCustomerContractCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

