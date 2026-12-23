/*
 * Realtime Register API client, for version 2.18.1 of the api.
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
 * BillableAction
 */
@JsonAdapter(BillableAction.Adapter.class)
public enum BillableAction {
  
  CREATE("CREATE"),
  
  TRANSFER("TRANSFER"),
  
  RENEW("RENEW"),
  
  RESTORE("RESTORE"),
  
  TRANSFER_RESTORE("TRANSFER_RESTORE"),
  
  UPDATE("UPDATE"),
  
  REGISTRANT_CHANGE("REGISTRANT_CHANGE"),
  
  PRIVACY_PROTECT("PRIVACY_PROTECT"),
  
  LOCAL_CONTACT("LOCAL_CONTACT"),
  
  NEGATIVE_MARKUP("NEGATIVE_MARKUP"),
  
  REQUEST("REQUEST"),
  
  EXTRA_WILDCARD("EXTRA_WILDCARD"),
  
  EXTRA_DOMAIN("EXTRA_DOMAIN"),
  
  REGISTRY_LOCK("REGISTRY_LOCK"),
  
  EXTRA_USER("EXTRA_USER"),
  
  EXTRA_BRAND("EXTRA_BRAND"),
  
  EXTRA_RECORDS("EXTRA_RECORDS"),
  
  ROUNDING_REMAINDER("ROUNDING_REMAINDER"),
  
  DOMAIN("DOMAIN"),
  
  WILDCARD("WILDCARD"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  BillableAction(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static BillableAction fromValue(String value) {
    for (BillableAction b : BillableAction.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<BillableAction> {
    @Override
    public void write(final JsonWriter jsonWriter, final BillableAction enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public BillableAction read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return BillableAction.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    BillableAction.fromValue(value);
  }
}

