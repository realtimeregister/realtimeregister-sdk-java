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
import com.realtimeregister.model.Price;
import com.realtimeregister.model.PriceChange;
import com.realtimeregister.model.Promo;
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
 * A topical list of prices for all products applicable for the customer
 */

public class PriceList {
  static final String SERIALIZED_NAME_PRICES = "prices";
  @SerializedName(SERIALIZED_NAME_PRICES)
  private List<Price> prices;

  static final String SERIALIZED_NAME_PRICE_CHANGES = "priceChanges";
  @SerializedName(SERIALIZED_NAME_PRICE_CHANGES)
  @Nullable
  private List<PriceChange> priceChanges;

  static final String SERIALIZED_NAME_PROMOS = "promos";
  @SerializedName(SERIALIZED_NAME_PROMOS)
  @Nullable
  private List<Promo> promos;

  public PriceList() {
  }

  public PriceList prices(List<Price> prices) {
    this.prices = prices;
    return this;
  }

  public PriceList addPricesItem(Price pricesItem) {
    if (this.prices == null) {
      this.prices = new ArrayList<>();
    }
    this.prices.add(pricesItem);
    return this;
  }

  /**
   * A list of prices
   * @return prices
   */
  public List<Price> getPrices() {
    return prices;
  }

  public void setPrices(List<Price> prices) {
    this.prices = prices;
  }


  public PriceList priceChanges(@Nullable List<PriceChange> priceChanges) {
    this.priceChanges = priceChanges;
    return this;
  }

  public PriceList addPriceChangesItem(PriceChange priceChangesItem) {
    if (this.priceChanges == null) {
      this.priceChanges = new ArrayList<>();
    }
    this.priceChanges.add(priceChangesItem);
    return this;
  }

  /**
   * A list of price changes
   * @return priceChanges
   */
  @Nullable
  public List<PriceChange> getPriceChanges() {
    return priceChanges;
  }

  public void setPriceChanges(@Nullable List<PriceChange> priceChanges) {
    this.priceChanges = priceChanges;
  }


  public PriceList promos(@Nullable List<Promo> promos) {
    this.promos = promos;
    return this;
  }

  public PriceList addPromosItem(Promo promosItem) {
    if (this.promos == null) {
      this.promos = new ArrayList<>();
    }
    this.promos.add(promosItem);
    return this;
  }

  /**
   * A list of promos
   * @return promos
   */
  @Nullable
  public List<Promo> getPromos() {
    return promos;
  }

  public void setPromos(@Nullable List<Promo> promos) {
    this.promos = promos;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PriceList priceList = (PriceList) o;
    return Objects.equals(this.prices, priceList.prices) &&
        Objects.equals(this.priceChanges, priceList.priceChanges) &&
        Objects.equals(this.promos, priceList.promos);
  }

  @Override
  public int hashCode() {
    return Objects.hash(prices, priceChanges, promos);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PriceList {\n");
    sb.append("    prices: ").append(toIndentedString(prices)).append("\n");
    sb.append("    priceChanges: ").append(toIndentedString(priceChanges)).append("\n");
    sb.append("    promos: ").append(toIndentedString(promos)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("prices", "priceChanges", "promos"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("prices"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to PriceList
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!PriceList.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in PriceList is not found in the empty JSON string", PriceList.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : PriceList.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (jsonObj.get("prices") != null) {
        if (!jsonObj.get("prices").isJsonArray()) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `prices` to be an array in the JSON string but got `%s`", jsonObj.get("prices").toString()));
        }
        JsonArray jsonArrayprices = jsonObj.getAsJsonArray("prices");
        // validate the required field `prices` (array)
        for (int i = 0; i < jsonArrayprices.size(); i++) {
          Price.validateJsonElement(jsonArrayprices.get(i));
        }
      }
      if (jsonObj.get("priceChanges") != null && !jsonObj.get("priceChanges").isJsonNull()) {
        JsonArray jsonArraypriceChanges = jsonObj.getAsJsonArray("priceChanges");
        if (jsonArraypriceChanges != null) {
          // ensure the json data is an array
          if (!jsonObj.get("priceChanges").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `priceChanges` to be an array in the JSON string but got `%s`", jsonObj.get("priceChanges").toString()));
          }

          // validate the optional field `priceChanges` (array)
          for (int i = 0; i < jsonArraypriceChanges.size(); i++) {
            PriceChange.validateJsonElement(jsonArraypriceChanges.get(i));
          };
        }
      }
      if (jsonObj.get("promos") != null && !jsonObj.get("promos").isJsonNull()) {
        JsonArray jsonArraypromos = jsonObj.getAsJsonArray("promos");
        if (jsonArraypromos != null) {
          // ensure the json data is an array
          if (!jsonObj.get("promos").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `promos` to be an array in the JSON string but got `%s`", jsonObj.get("promos").toString()));
          }

          // validate the optional field `promos` (array)
          for (int i = 0; i < jsonArraypromos.size(); i++) {
            Promo.validateJsonElement(jsonArraypromos.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!PriceList.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'PriceList' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<PriceList> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(PriceList.class));

       return (TypeAdapter<T>) new TypeAdapter<PriceList>() {
           @Override
           public void write(JsonWriter out, PriceList value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public PriceList read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

