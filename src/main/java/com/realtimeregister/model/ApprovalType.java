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
 * Indicates for whom you are acting as a designated agent: <ul><li><code>NONE</code> - Not acting as designated agent</li><li><code>OLD</code> - Designated agent for the old registrant</li><li><code>NEW</code> - Designated agent for the new registrant</li><li><code>BOTH</code> - Designated agent for both the old and the new registrant</li></ul>
 */
@JsonAdapter(ApprovalType.Adapter.class)
public enum ApprovalType {
  
  NONE("NONE"),
  
  OLD("OLD"),
  
  NEW("NEW"),
  
  BOTH("BOTH"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  ApprovalType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static ApprovalType fromValue(String value) {
    for (ApprovalType b : ApprovalType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<ApprovalType> {
    @Override
    public void write(final JsonWriter jsonWriter, final ApprovalType enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public ApprovalType read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return ApprovalType.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    ApprovalType.fromValue(value);
  }
}

