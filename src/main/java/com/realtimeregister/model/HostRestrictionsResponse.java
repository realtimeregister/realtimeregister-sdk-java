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
import com.realtimeregister.model.HostAddressLimits;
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
 * HostRestrictionsResponse
 */

public class HostRestrictionsResponse {
  static final String SERIALIZED_NAME_ADDRESSES_TOTAL = "addressesTotal";
  @SerializedName(SERIALIZED_NAME_ADDRESSES_TOTAL)
  @Nullable
  private HostAddressLimits addressesTotal;

  static final String SERIALIZED_NAME_ADDRESSES_I_PV6 = "addressesIPv6";
  @SerializedName(SERIALIZED_NAME_ADDRESSES_I_PV6)
  @Nullable
  private HostAddressLimits addressesIPv6;

  static final String SERIALIZED_NAME_ADDRESSES_I_PV4 = "addressesIPv4";
  @SerializedName(SERIALIZED_NAME_ADDRESSES_I_PV4)
  @Nullable
  private HostAddressLimits addressesIPv4;

  public HostRestrictionsResponse() {
  }

  public HostRestrictionsResponse addressesTotal(@Nullable HostAddressLimits addressesTotal) {
    this.addressesTotal = addressesTotal;
    return this;
  }

  /**
   * Get addressesTotal
   * @return addressesTotal
   */
  @Nullable
  public HostAddressLimits getAddressesTotal() {
    return addressesTotal;
  }

  public void setAddressesTotal(@Nullable HostAddressLimits addressesTotal) {
    this.addressesTotal = addressesTotal;
  }


  public HostRestrictionsResponse addressesIPv6(@Nullable HostAddressLimits addressesIPv6) {
    this.addressesIPv6 = addressesIPv6;
    return this;
  }

  /**
   * Get addressesIPv6
   * @return addressesIPv6
   */
  @Nullable
  public HostAddressLimits getAddressesIPv6() {
    return addressesIPv6;
  }

  public void setAddressesIPv6(@Nullable HostAddressLimits addressesIPv6) {
    this.addressesIPv6 = addressesIPv6;
  }


  public HostRestrictionsResponse addressesIPv4(@Nullable HostAddressLimits addressesIPv4) {
    this.addressesIPv4 = addressesIPv4;
    return this;
  }

  /**
   * Get addressesIPv4
   * @return addressesIPv4
   */
  @Nullable
  public HostAddressLimits getAddressesIPv4() {
    return addressesIPv4;
  }

  public void setAddressesIPv4(@Nullable HostAddressLimits addressesIPv4) {
    this.addressesIPv4 = addressesIPv4;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    HostRestrictionsResponse hostRestrictionsResponse = (HostRestrictionsResponse) o;
    return Objects.equals(this.addressesTotal, hostRestrictionsResponse.addressesTotal) &&
        Objects.equals(this.addressesIPv6, hostRestrictionsResponse.addressesIPv6) &&
        Objects.equals(this.addressesIPv4, hostRestrictionsResponse.addressesIPv4);
  }

  @Override
  public int hashCode() {
    return Objects.hash(addressesTotal, addressesIPv6, addressesIPv4);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HostRestrictionsResponse {\n");
    sb.append("    addressesTotal: ").append(toIndentedString(addressesTotal)).append("\n");
    sb.append("    addressesIPv6: ").append(toIndentedString(addressesIPv6)).append("\n");
    sb.append("    addressesIPv4: ").append(toIndentedString(addressesIPv4)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("addressesTotal", "addressesIPv6", "addressesIPv4"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to HostRestrictionsResponse
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!HostRestrictionsResponse.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in HostRestrictionsResponse is not found in the empty JSON string", HostRestrictionsResponse.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      // validate the optional field `addressesTotal`
      if (jsonObj.get("addressesTotal") != null && !jsonObj.get("addressesTotal").isJsonNull()) {
        HostAddressLimits.validateJsonElement(jsonObj.get("addressesTotal"));
      }
      // validate the optional field `addressesIPv6`
      if (jsonObj.get("addressesIPv6") != null && !jsonObj.get("addressesIPv6").isJsonNull()) {
        HostAddressLimits.validateJsonElement(jsonObj.get("addressesIPv6"));
      }
      // validate the optional field `addressesIPv4`
      if (jsonObj.get("addressesIPv4") != null && !jsonObj.get("addressesIPv4").isJsonNull()) {
        HostAddressLimits.validateJsonElement(jsonObj.get("addressesIPv4"));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!HostRestrictionsResponse.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'HostRestrictionsResponse' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<HostRestrictionsResponse> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(HostRestrictionsResponse.class));

       return (TypeAdapter<T>) new TypeAdapter<HostRestrictionsResponse>() {
           @Override
           public void write(JsonWriter out, HostRestrictionsResponse value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public HostRestrictionsResponse read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

