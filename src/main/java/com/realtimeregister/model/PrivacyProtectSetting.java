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
 * PrivacyProtectSetting
 */
@JsonAdapter(PrivacyProtectSetting.Adapter.class)
public enum PrivacyProtectSetting {
  
  DISABLED("DISABLED"),
  
  WHEN_FREE("WHEN_FREE"),
  
  ENABLED("ENABLED"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  PrivacyProtectSetting(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static PrivacyProtectSetting fromValue(String value) {
    for (PrivacyProtectSetting b : PrivacyProtectSetting.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<PrivacyProtectSetting> {
    @Override
    public void write(final JsonWriter jsonWriter, final PrivacyProtectSetting enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public PrivacyProtectSetting read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return PrivacyProtectSetting.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    PrivacyProtectSetting.fromValue(value);
  }
}

