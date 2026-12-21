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
 * Type of a DNS resource record.
 */
@JsonAdapter(DnsRecordType.Adapter.class)
public enum DnsRecordType {
  
  A("A"),
  
  MX("MX"),
  
  CNAME("CNAME"),
  
  AAAA("AAAA"),
  
  URL("URL"),
  
  MBOXFW("MBOXFW"),
  
  HINFO("HINFO"),
  
  NAPTR("NAPTR"),
  
  NS("NS"),
  
  SPF("SPF"),
  
  SRV("SRV"),
  
  TXT("TXT"),
  
  SOA("SOA"),
  
  CAA("CAA"),
  
  TLSA("TLSA"),
  
  ALIAS("ALIAS"),
  
  DNSKEY("DNSKEY"),
  
  CERT("CERT"),
  
  DS("DS"),
  
  LOC("LOC"),
  
  SSHFP("SSHFP"),
  
  URI("URI"),
  
  HTTPS("HTTPS"),
  
  OPENPGPKEY("OPENPGPKEY"),
  
  SVCB("SVCB"),
  
  SMIMEA("SMIMEA"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  DnsRecordType(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static DnsRecordType fromValue(String value) {
    for (DnsRecordType b : DnsRecordType.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<DnsRecordType> {
    @Override
    public void write(final JsonWriter jsonWriter, final DnsRecordType enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public DnsRecordType read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return DnsRecordType.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    DnsRecordType.fromValue(value);
  }
}

