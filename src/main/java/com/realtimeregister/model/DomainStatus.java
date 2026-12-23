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
 * The domain status: <ul><li><code>OK</code> - Ok</li><li><code>INACTIVE</code> - Inactive</li><li><code>PENDING_TRANSFER</code> - Pending transfer</li><li><code>PENDING_RENEW</code> - Pending renew</li><li><code>PENDING_UPDATE</code> - Pending update</li><li><code>DELETE_REQUESTED</code> - Delete requested</li><li><code>PENDING_DELETE</code> - Pending delete</li><li><code>ADD_PERIOD</code> - Add period</li><li><code>RENEW_PERIOD</code> - Renew period</li><li><code>AUTO_RENEW_PERIOD</code> - Auto renew period</li><li><code>TRANSFER_PERIOD</code> - Transfer period</li><li><code>REDEMPTION_PERIOD</code> - Redemption period</li><li><code>PENDING_RESTORE</code> - Pending restore</li><li><code>CLIENT_HOLD</code> - Client hold</li><li><code>CLIENT_DELETE_PROHIBITED</code> - Client delete prohibited</li><li><code>CLIENT_UPDATE_PROHIBITED</code> - Client update prohibited</li><li><code>CLIENT_RENEW_PROHIBITED</code> - Client renew prohibited</li><li><code>CLIENT_TRANSFER_PROHIBITED</code> - Client transfer prohibited</li><li><code>REGISTRAR_HOLD</code> - Registrar hold</li><li><code>REGISTRAR_DELETE_PROHIBITED</code> - Registrar delete prohibited</li><li><code>REGISTRAR_UPDATE_PROHIBITED</code> - Registrar update prohibited</li><li><code>REGISTRAR_RENEW_PROHIBITED</code> - Registrar renew prohibited</li><li><code>REGISTRAR_TRANSFER_PROHIBITED</code> - Registrar transfer prohibited</li><li><code>SERVER_HOLD</code> - Server hold</li><li><code>SERVER_DELETE_PROHIBITED</code> - Server delete prohibited</li><li><code>SERVER_UPDATE_PROHIBITED</code> - Server update prohibited</li><li><code>SERVER_RENEW_PROHIBITED</code> - Server renew prohibited</li><li><code>SERVER_TRANSFER_PROHIBITED</code> - Server transfer prohibited</li><li><code>PENDING_VALIDATION</code> - Domain pending registrant validation</li><li><code>PRIVACY_PROTECT_PROHIBITED</code> - Privacy protect prohibited</li><li><code>EXPIRED</code> - Domain has expired</li><li><code>IRTPC_TRANSFER_PROHIBITED</code> - Transfer prohibited due to IRTP-C</li></ul>
 */
@JsonAdapter(DomainStatus.Adapter.class)
public enum DomainStatus {
  
  OK("OK"),
  
  INACTIVE("INACTIVE"),
  
  PENDING_TRANSFER("PENDING_TRANSFER"),
  
  CLIENT_TRANSFER_PROHIBITED("CLIENT_TRANSFER_PROHIBITED"),
  
  SERVER_TRANSFER_PROHIBITED("SERVER_TRANSFER_PROHIBITED"),
  
  REGISTRAR_TRANSFER_PROHIBITED("REGISTRAR_TRANSFER_PROHIBITED"),
  
  PENDING_RENEW("PENDING_RENEW"),
  
  CLIENT_RENEW_PROHIBITED("CLIENT_RENEW_PROHIBITED"),
  
  SERVER_RENEW_PROHIBITED("SERVER_RENEW_PROHIBITED"),
  
  REGISTRAR_RENEW_PROHIBITED("REGISTRAR_RENEW_PROHIBITED"),
  
  PENDING_UPDATE("PENDING_UPDATE"),
  
  CLIENT_UPDATE_PROHIBITED("CLIENT_UPDATE_PROHIBITED"),
  
  SERVER_UPDATE_PROHIBITED("SERVER_UPDATE_PROHIBITED"),
  
  REGISTRAR_UPDATE_PROHIBITED("REGISTRAR_UPDATE_PROHIBITED"),
  
  CLIENT_HOLD("CLIENT_HOLD"),
  
  SERVER_HOLD("SERVER_HOLD"),
  
  REGISTRAR_HOLD("REGISTRAR_HOLD"),
  
  DELETE_REQUESTED("DELETE_REQUESTED"),
  
  ADD_PERIOD("ADD_PERIOD"),
  
  AUTO_RENEW_PERIOD("AUTO_RENEW_PERIOD"),
  
  RENEW_PERIOD("RENEW_PERIOD"),
  
  TRANSFER_PERIOD("TRANSFER_PERIOD"),
  
  REDEMPTION_PERIOD("REDEMPTION_PERIOD"),
  
  PENDING_RESTORE("PENDING_RESTORE"),
  
  PENDING_DELETE("PENDING_DELETE"),
  
  CLIENT_DELETE_PROHIBITED("CLIENT_DELETE_PROHIBITED"),
  
  SERVER_DELETE_PROHIBITED("SERVER_DELETE_PROHIBITED"),
  
  REGISTRAR_DELETE_PROHIBITED("REGISTRAR_DELETE_PROHIBITED"),
  
  PENDING_VALIDATION("PENDING_VALIDATION"),
  
  PRIVACY_PROTECT_PROHIBITED("PRIVACY_PROTECT_PROHIBITED"),
  
  EXPIRED("EXPIRED"),
  
  IRTPC_TRANSFER_PROHIBITED("IRTPC_TRANSFER_PROHIBITED"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  DomainStatus(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static DomainStatus fromValue(String value) {
    for (DomainStatus b : DomainStatus.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<DomainStatus> {
    @Override
    public void write(final JsonWriter jsonWriter, final DomainStatus enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public DomainStatus read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return DomainStatus.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    DomainStatus.fromValue(value);
  }
}

