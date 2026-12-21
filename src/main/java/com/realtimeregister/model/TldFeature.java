/*
 * Realtime Register API client, for version 2.18.0 of the api.
 * Generated from the api's description: a change belongs there, not here.
 */


package com.realtimeregister.model;

import java.util.Objects;
import org.jspecify.annotations.Nullable;
import com.google.gson.annotations.SerializedName;

import java.io.IOException;
import com.google.gson.TypeAdapter;
import com.google.gson.JsonElement;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

/**
 * A feature supported for the TLD: <ul><li><code>CREATE</code> - Create is supported for the TLD</li><li><code>RENEW</code> - Explicit renew is supported by the registry. For registries that do not support explicit renewal we allow domains to be renewed up to one month in advance of expiry.</li><li><code>TRANSFER</code> - Transfer is supported for the TLD</li><li><code>RESTORE</code> - Restore is supported for the TLD</li><li><code>UPDATE</code> - Update is supported for the TLD</li><li><code>PRIVACY_PROTECT</code> - Privacy protect is supported for the TLD</li><li><code>PUSH_TRANSFER</code> - Push transfer is supported for the TLD</li><li><code>LOCAL_CONTACT</code> - A local contact is available for the TLD</li><li><code>REGISTRY_LOCK</code> - Registry lock is supported for the TLD</li><li><code>DELETE</code> - Delete is supported for the TLD</li></ul>
 */
@JsonAdapter(TldFeature.Adapter.class)
public enum TldFeature {
  
  CREATE("CREATE"),
  
  RENEW("RENEW"),
  
  TRANSFER("TRANSFER"),
  
  RESTORE("RESTORE"),
  
  UPDATE("UPDATE"),
  
  PRIVACY_PROTECT("PRIVACY_PROTECT"),
  
  PUSH_TRANSFER("PUSH_TRANSFER"),
  
  LOCAL_CONTACT("LOCAL_CONTACT"),
  
  REGISTRY_LOCK("REGISTRY_LOCK"),
  
  DELETE("DELETE"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  TldFeature(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static TldFeature fromValue(String value) {
    for (TldFeature b : TldFeature.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<TldFeature> {
    @Override
    public void write(final JsonWriter jsonWriter, final TldFeature enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public TldFeature read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return TldFeature.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    TldFeature.fromValue(value);
  }
}

