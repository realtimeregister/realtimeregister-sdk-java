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
import com.realtimeregister.model.ChargeCustomerCommandBillable;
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
 * The command of a billing charge process.
 */

public class ChargeCustomerCommand {
  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  private String customer;

  static final String SERIALIZED_NAME_REASON = "reason";
  @SerializedName(SERIALIZED_NAME_REASON)
  private String reason;

  static final String SERIALIZED_NAME_PROCESS_ID = "processId";
  @SerializedName(SERIALIZED_NAME_PROCESS_ID)
  @Nullable
  private Long processId;

  static final String SERIALIZED_NAME_BILLABLES = "billables";
  @SerializedName(SERIALIZED_NAME_BILLABLES)
  private Set<ChargeCustomerCommandBillable> billables;

  public ChargeCustomerCommand() {
  }

  public ChargeCustomerCommand customer(String customer) {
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


  public ChargeCustomerCommand reason(String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * Get reason
   * @return reason
   */
  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }


  public ChargeCustomerCommand processId(@Nullable Long processId) {
    this.processId = processId;
    return this;
  }

  /**
   * Get processId
   * @return processId
   */
  @Nullable
  public Long getProcessId() {
    return processId;
  }

  public void setProcessId(@Nullable Long processId) {
    this.processId = processId;
  }


  public ChargeCustomerCommand billables(Set<ChargeCustomerCommandBillable> billables) {
    this.billables = billables;
    return this;
  }

  public ChargeCustomerCommand addBillablesItem(ChargeCustomerCommandBillable billablesItem) {
    if (this.billables == null) {
      this.billables = new LinkedHashSet<>();
    }
    this.billables.add(billablesItem);
    return this;
  }

  /**
   * Get billables
   * @return billables
   */
  public Set<ChargeCustomerCommandBillable> getBillables() {
    return billables;
  }

  public void setBillables(Set<ChargeCustomerCommandBillable> billables) {
    this.billables = billables;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ChargeCustomerCommand chargeCustomerCommand = (ChargeCustomerCommand) o;
    return Objects.equals(this.customer, chargeCustomerCommand.customer) &&
        Objects.equals(this.reason, chargeCustomerCommand.reason) &&
        Objects.equals(this.processId, chargeCustomerCommand.processId) &&
        Objects.equals(this.billables, chargeCustomerCommand.billables);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customer, reason, processId, billables);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ChargeCustomerCommand {\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    processId: ").append(toIndentedString(processId)).append("\n");
    sb.append("    billables: ").append(toIndentedString(billables)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("customer", "reason", "processId", "billables"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("customer", "reason", "billables"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ChargeCustomerCommand
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ChargeCustomerCommand.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ChargeCustomerCommand is not found in the empty JSON string", ChargeCustomerCommand.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : ChargeCustomerCommand.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if (!jsonObj.get("reason").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `reason` to be a primitive type in the JSON string but got `%s`", jsonObj.get("reason").toString()));
      }
      if (jsonObj.get("billables") != null) {
        if (!jsonObj.get("billables").isJsonArray()) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `billables` to be an array in the JSON string but got `%s`", jsonObj.get("billables").toString()));
        }
        JsonArray jsonArraybillables = jsonObj.getAsJsonArray("billables");
        // validate the required field `billables` (array)
        for (int i = 0; i < jsonArraybillables.size(); i++) {
          ChargeCustomerCommandBillable.validateJsonElement(jsonArraybillables.get(i));
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!ChargeCustomerCommand.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'ChargeCustomerCommand' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<ChargeCustomerCommand> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(ChargeCustomerCommand.class));

       return (TypeAdapter<T>) new TypeAdapter<ChargeCustomerCommand>() {
           @Override
           public void write(JsonWriter out, ChargeCustomerCommand value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public ChargeCustomerCommand read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

