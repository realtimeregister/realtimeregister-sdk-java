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
import com.realtimeregister.model.CertificateDcv;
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
 * Command to resend the domain control validation of a certificate request process.
 */

public class ResendCertificateRequestCommand {
  static final String SERIALIZED_NAME_DCV = "dcv";
  @SerializedName(SERIALIZED_NAME_DCV)
  private Set<CertificateDcv> dcv;

  public ResendCertificateRequestCommand() {
  }

  public ResendCertificateRequestCommand dcv(Set<CertificateDcv> dcv) {
    this.dcv = dcv;
    return this;
  }

  public ResendCertificateRequestCommand addDcvItem(CertificateDcv dcvItem) {
    if (this.dcv == null) {
      this.dcv = new LinkedHashSet<>();
    }
    this.dcv.add(dcvItem);
    return this;
  }

  /**
   * The domain control validation to use, one entry per common name to resend the validation for
   * @return dcv
   */
  public Set<CertificateDcv> getDcv() {
    return dcv;
  }

  public void setDcv(Set<CertificateDcv> dcv) {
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
    ResendCertificateRequestCommand resendCertificateRequestCommand = (ResendCertificateRequestCommand) o;
    return Objects.equals(this.dcv, resendCertificateRequestCommand.dcv);
  }

  @Override
  public int hashCode() {
    return Objects.hash(dcv);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ResendCertificateRequestCommand {\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("dcv"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("dcv"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ResendCertificateRequestCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ResendCertificateRequestCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ResendCertificateRequestCommand is not found in the empty JSON string", ResendCertificateRequestCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ResendCertificateRequestCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (jsonObj.get("dcv") != null) {
        if (!jsonObj.get("dcv").isJsonArray()) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `dcv` to be an array in the JSON string but got `%s`", jsonObj.get("dcv").toString()));
        }
        JsonArray jsonArraydcv = jsonObj.getAsJsonArray("dcv");
        // validate the required field `dcv` (array)
        for (int i = 0; i < jsonArraydcv.size(); i++) {
          CertificateDcv.validateJsonElement(jsonArraydcv.get(i));
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ResendCertificateRequestCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ResendCertificateRequestCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ResendCertificateRequestCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ResendCertificateRequestCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<ResendCertificateRequestCommand>() {
           @Override
           public void write(JsonWriter out, ResendCertificateRequestCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ResendCertificateRequestCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

