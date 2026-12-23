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
import com.realtimeregister.model.ProviderType;
import com.realtimeregister.model.Tld;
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
 * A registry provider <p>The shape a <code>fields</code> selection answers with: Registry with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full Registry and its guarantees back.
 */

public class SparseRegistry {
  static final String SERIALIZED_NAME_NAME = "name";
  @SerializedName(SERIALIZED_NAME_NAME)
  @Nullable
  private String name;

  static final String SERIALIZED_NAME_PROVIDER_TYPE = "providerType";
  @SerializedName(SERIALIZED_NAME_PROVIDER_TYPE)
  @Nullable
  private ProviderType providerType;

  static final String SERIALIZED_NAME_TLDS = "tlds";
  @SerializedName(SERIALIZED_NAME_TLDS)
  @Nullable
  private Set<Tld> tlds;

  public SparseRegistry() {
  }

  public SparseRegistry name(@Nullable String name) {
    this.name = name;
    return this;
  }

  /**
   * The name of the provider
   * @return name
   */
  @Nullable
  public String getName() {
    return name;
  }

  public void setName(@Nullable String name) {
    this.name = name;
  }


  public SparseRegistry providerType(@Nullable ProviderType providerType) {
    this.providerType = providerType;
    return this;
  }

  /**
   * The provider type
   * @return providerType
   */
  @Nullable
  public ProviderType getProviderType() {
    return providerType;
  }

  public void setProviderType(@Nullable ProviderType providerType) {
    this.providerType = providerType;
  }


  public SparseRegistry tlds(@Nullable Set<Tld> tlds) {
    this.tlds = tlds;
    return this;
  }

  public SparseRegistry addTldsItem(Tld tldsItem) {
    if (this.tlds == null) {
      this.tlds = new LinkedHashSet<>();
    }
    this.tlds.add(tldsItem);
    return this;
  }

  /**
   * In case of "REGISTRY" type the list of supported top level domains
   * @return tlds
   */
  @Nullable
  public Set<Tld> getTlds() {
    return tlds;
  }

  public void setTlds(@Nullable Set<Tld> tlds) {
    this.tlds = tlds;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SparseRegistry sparseRegistry = (SparseRegistry) o;
    return Objects.equals(this.name, sparseRegistry.name) &&
        Objects.equals(this.providerType, sparseRegistry.providerType) &&
        Objects.equals(this.tlds, sparseRegistry.tlds);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, providerType, tlds);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseRegistry {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    providerType: ").append(toIndentedString(providerType)).append("\n");
    sb.append("    tlds: ").append(toIndentedString(tlds)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("name", "providerType", "tlds"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseRegistry
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseRegistry.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseRegistry is not found in the empty JSON string", SparseRegistry.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("name") != null && !jsonObj.get("name").isJsonNull()) && !jsonObj.get("name").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `name` to be a primitive type in the JSON string but got `%s`", jsonObj.get("name").toString()));
      }
      // validate the optional field `providerType`
      if (jsonObj.get("providerType") != null && !jsonObj.get("providerType").isJsonNull()) {
        ProviderType.validateJsonElement(jsonObj.get("providerType"));
      }
      if (jsonObj.get("tlds") != null && !jsonObj.get("tlds").isJsonNull()) {
        JsonArray jsonArraytlds = jsonObj.getAsJsonArray("tlds");
        if (jsonArraytlds != null) {
          // ensure the json data is an array
          if (!jsonObj.get("tlds").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `tlds` to be an array in the JSON string but got `%s`", jsonObj.get("tlds").toString()));
          }

          // validate the optional field `tlds` (array)
          for (int i = 0; i < jsonArraytlds.size(); i++) {
            Tld.validateJsonElement(jsonArraytlds.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseRegistry.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseRegistry' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseRegistry> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseRegistry.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseRegistry>() {
           @Override
           public void write(JsonWriter out, SparseRegistry value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseRegistry read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

