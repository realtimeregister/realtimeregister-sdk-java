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
import com.realtimeregister.model.Quote;
import com.realtimeregister.model.SrsError;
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
 * This error is caused by a mechanism designed to prevent unintentional charges to your account, in certain cases we need explicit consent to charges being made. Generally speaking actions you explicitly request and are commonly charged do not need consent, implicit charges need consent. Within the response body a quote for the requested action is included. <p>Renew domain, automatic domain renewal and restore domain never need explicit consent, you have already consented to the charges when the domain was created or transferred. <p>When needed you can further restrict yourself by adding billables that normally do not need consent with a quantity of zero (0), when you do this and a billable of that type would need be charged it will trigger this error. <p>*<b>Requests using this mechanism</b>* <table><tr><th>Request</th><th>Actions without need for consent</th><th>Actions with need for consent</th></tr><tr><td>Register domain</td><td>CREATE (non-premium), RENEW, PRIVACY_PROTECT</td><td>LOCAL_CONTACT, CREATE (premium)</td></tr><tr><td>Update domain</td><td></td><td>UPDATE, REGISTRANT_CHANGE, PRIVACY_PROTECT, LOCAL_CONTACT</td></tr><tr><td>Renew domain</td><td>RENEW (non-premium)</td><td>RENEW (premium)</td></tr><tr><td>Transfer domain</td><td>TRANSFER (non-premium), RENEW, PRIVACY_PROTECT</td><td>TRANSFER (premium), LOCAL_CONTACT, TRANSFER_RESTORE</td></tr></table>
 */

public class BillableAcknowledgmentNeededDetails extends SrsError {
  static final String SERIALIZED_NAME_QUOTE = "quote";
  @SerializedName(SERIALIZED_NAME_QUOTE)
  private Quote quote;

  public BillableAcknowledgmentNeededDetails() {
  }

  public BillableAcknowledgmentNeededDetails quote(Quote quote) {
    this.quote = quote;
    return this;
  }

  /**
   * The quote
   * @return quote
   */
  public Quote getQuote() {
    return quote;
  }

  public void setQuote(Quote quote) {
    this.quote = quote;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    BillableAcknowledgmentNeededDetails billableAcknowledgmentNeededDetails = (BillableAcknowledgmentNeededDetails) o;
    return Objects.equals(this.quote, billableAcknowledgmentNeededDetails.quote) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(quote, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class BillableAcknowledgmentNeededDetails {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    quote: ").append(toIndentedString(quote)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "message", "quote"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("quote", "type", "message"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to BillableAcknowledgmentNeededDetails
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!BillableAcknowledgmentNeededDetails.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in BillableAcknowledgmentNeededDetails is not found in the empty JSON string", BillableAcknowledgmentNeededDetails.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : BillableAcknowledgmentNeededDetails.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!BillableAcknowledgmentNeededDetails.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'BillableAcknowledgmentNeededDetails' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<BillableAcknowledgmentNeededDetails> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(BillableAcknowledgmentNeededDetails.class));

       return (TypeAdapter<T>) new TypeAdapter<BillableAcknowledgmentNeededDetails>() {
           @Override
           public void write(JsonWriter out, BillableAcknowledgmentNeededDetails value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public BillableAcknowledgmentNeededDetails read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

