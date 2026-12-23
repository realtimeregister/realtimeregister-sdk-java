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
import java.io.IOException;
import java.time.OffsetDateTime;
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
 * An ACME subscription in an expiry report
 */

public class AcmeSubscriptionPayload {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @Nullable
  private Long id;

  static final String SERIALIZED_NAME_EXPIRY_DATE = "expiryDate";
  @SerializedName(SERIALIZED_NAME_EXPIRY_DATE)
  @Nullable
  private OffsetDateTime expiryDate;

  static final String SERIALIZED_NAME_PRODUCT = "product";
  @SerializedName(SERIALIZED_NAME_PRODUCT)
  @Nullable
  private String product;

  static final String SERIALIZED_NAME_DOMAINS = "domains";
  @SerializedName(SERIALIZED_NAME_DOMAINS)
  @Nullable
  private List<String> domains;

  public AcmeSubscriptionPayload() {
  }

  public AcmeSubscriptionPayload id(@Nullable Long id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the subscription
   * @return id
   */
  @Nullable
  public Long getId() {
    return id;
  }

  public void setId(@Nullable Long id) {
    this.id = id;
  }


  public AcmeSubscriptionPayload expiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
    return this;
  }

  /**
   * The end of the validity period of the subscription
   * @return expiryDate
   */
  @Nullable
  public OffsetDateTime getExpiryDate() {
    return expiryDate;
  }

  public void setExpiryDate(@Nullable OffsetDateTime expiryDate) {
    this.expiryDate = expiryDate;
  }


  public AcmeSubscriptionPayload product(@Nullable String product) {
    this.product = product;
    return this;
  }

  /**
   * The product of the subscription
   * @return product
   */
  @Nullable
  public String getProduct() {
    return product;
  }

  public void setProduct(@Nullable String product) {
    this.product = product;
  }


  public AcmeSubscriptionPayload domains(@Nullable List<String> domains) {
    this.domains = domains;
    return this;
  }

  public AcmeSubscriptionPayload addDomainsItem(String domainsItem) {
    if (this.domains == null) {
      this.domains = new ArrayList<>();
    }
    this.domains.add(domainsItem);
    return this;
  }

  /**
   * The domain names the subscription covers
   * @return domains
   */
  @Nullable
  public List<String> getDomains() {
    return domains;
  }

  public void setDomains(@Nullable List<String> domains) {
    this.domains = domains;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AcmeSubscriptionPayload acmeSubscriptionPayload = (AcmeSubscriptionPayload) o;
    return Objects.equals(this.id, acmeSubscriptionPayload.id) &&
        Objects.equals(this.expiryDate, acmeSubscriptionPayload.expiryDate) &&
        Objects.equals(this.product, acmeSubscriptionPayload.product) &&
        Objects.equals(this.domains, acmeSubscriptionPayload.domains);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, expiryDate, product, domains);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AcmeSubscriptionPayload {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    expiryDate: ").append(toIndentedString(expiryDate)).append("\n");
    sb.append("    product: ").append(toIndentedString(product)).append("\n");
    sb.append("    domains: ").append(toIndentedString(domains)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "expiryDate", "product", "domains"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to AcmeSubscriptionPayload
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!AcmeSubscriptionPayload.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in AcmeSubscriptionPayload is not found in the empty JSON string", AcmeSubscriptionPayload.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("product") != null && !jsonObj.get("product").isJsonNull()) && !jsonObj.get("product").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `product` to be a primitive type in the JSON string but got `%s`", jsonObj.get("product").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("domains") != null && !jsonObj.get("domains").isJsonNull() && !jsonObj.get("domains").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `domains` to be an array in the JSON string but got `%s`", jsonObj.get("domains").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!AcmeSubscriptionPayload.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'AcmeSubscriptionPayload' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<AcmeSubscriptionPayload> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(AcmeSubscriptionPayload.class));

       return (TypeAdapter<T>) new TypeAdapter<AcmeSubscriptionPayload>() {
           @Override
           public void write(JsonWriter out, AcmeSubscriptionPayload value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public AcmeSubscriptionPayload read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

