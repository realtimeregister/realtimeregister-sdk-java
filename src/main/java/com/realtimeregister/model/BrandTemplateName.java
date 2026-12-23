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
 * Identifies a brand notification template.
 */
@JsonAdapter(BrandTemplateName.Adapter.class)
public enum BrandTemplateName {
  
  ERRP_WEEK("ERRP_WEEK"),
  
  ERRP_MONTH("ERRP_MONTH"),
  
  ERRP_CUSTOM("ERRP_CUSTOM"),
  
  ERRP_EXPIRED("ERRP_EXPIRED"),
  
  EXPIRED_PAGE("EXPIRED_PAGE"),
  
  EMAIL_HEADER("EMAIL_HEADER"),
  
  EMAIL_FOOTER("EMAIL_FOOTER"),
  
  INCOMING_FOA("INCOMING_FOA"),
  
  INCOMING_TOKEN("INCOMING_TOKEN"),
  
  OUTGOING_FOA("OUTGOING_FOA"),
  
  INTERNAL_FOA("INTERNAL_FOA"),
  
  WEB_HEADER("WEB_HEADER"),
  
  WEB_FOOTER("WEB_FOOTER"),
  
  INCOMING_FOA_FORM("INCOMING_FOA_FORM"),
  
  INCOMING_TOKEN_FORM("INCOMING_TOKEN_FORM"),
  
  OUTGOING_FOA_FORM("OUTGOING_FOA_FORM"),
  
  UPDATE_DOMAIN_TOKEN_FORM("UPDATE_DOMAIN_TOKEN_FORM"),
  
  INTERNAL_FOA_FORM("INTERNAL_FOA_FORM"),
  
  INTERNAL_TOKEN_FORM("INTERNAL_TOKEN_FORM"),
  
  CONFIRM_BRAND("CONFIRM_BRAND"),
  
  CONFIRM_BRAND_FORM("CONFIRM_BRAND_FORM"),
  
  VALIDATE_CONTACT("VALIDATE_CONTACT"),
  
  VALIDATE_CONTACT_FORM("VALIDATE_CONTACT_FORM"),
  
  WDRP("WDRP"),
  
  THANK_YOU_PAGE("THANK_YOU_PAGE"),
  
  ERROR_PAGE("ERROR_PAGE"),
  
  PENDING_VALIDATION("PENDING_VALIDATION"),
  
  TMCH_CLAIM_ACK("TMCH_CLAIM_ACK"),
  
  TMCH_CLAIM_ACK_FORM("TMCH_CLAIM_ACK_FORM"),
  
  TMCH_CLAIM_ACK_AND_VALIDATION("TMCH_CLAIM_ACK_AND_VALIDATION"),
  
  TMCH_CLAIM_ACK_AND_VALIDATION_FORM("TMCH_CLAIM_ACK_AND_VALIDATION_FORM"),
  
  CLEAR_DOMAIN_REGISTRANT("CLEAR_DOMAIN_REGISTRANT"),
  
  CLEAR_DOMAIN_REGISTRANT_FORM("CLEAR_DOMAIN_REGISTRANT_FORM"),
  
  CLEAR_DOMAIN_REGISTRANT_CONFIRMATION("CLEAR_DOMAIN_REGISTRANT_CONFIRMATION"),
  
  UPDATE_DOMAIN("UPDATE_DOMAIN"),
  
  UPDATE_DOMAIN_OLD_REGISTRANT("UPDATE_DOMAIN_OLD_REGISTRANT"),
  
  UPDATE_DOMAIN_OLD_REGISTRANT_FORM("UPDATE_DOMAIN_OLD_REGISTRANT_FORM"),
  
  UPDATE_DOMAIN_NEW_REGISTRANT("UPDATE_DOMAIN_NEW_REGISTRANT"),
  
  UPDATE_DOMAIN_NEW_REGISTRANT_FORM("UPDATE_DOMAIN_NEW_REGISTRANT_FORM"),
  
  OLD_REGISTRANT_CHANGE_NOTIFICATION("OLD_REGISTRANT_CHANGE_NOTIFICATION"),
  
  NEW_REGISTRANT_CHANGE_NOTIFICATION("NEW_REGISTRANT_CHANGE_NOTIFICATION"),
  
  UPDATE_CONTACT_OLD_REGISTRANT("UPDATE_CONTACT_OLD_REGISTRANT"),
  
  UPDATE_CONTACT_OLD_REGISTRANT_FORM("UPDATE_CONTACT_OLD_REGISTRANT_FORM"),
  
  UPDATE_CONTACT_NEW_REGISTRANT("UPDATE_CONTACT_NEW_REGISTRANT"),
  
  UPDATE_CONTACT_NEW_REGISTRANT_FORM("UPDATE_CONTACT_NEW_REGISTRANT_FORM"),
  
  INTERNAL_TRANSFER_NEW_REGISTRANT("INTERNAL_TRANSFER_NEW_REGISTRANT"),
  
  INTERNAL_TRANSFER_NEW_REGISTRANT_FORM("INTERNAL_TRANSFER_NEW_REGISTRANT_FORM"),
  
  INCOMING_TRANSFER_NEW_REGISTRANT("INCOMING_TRANSFER_NEW_REGISTRANT"),
  
  INCOMING_TRANSFER_NEW_REGISTRANT_FORM("INCOMING_TRANSFER_NEW_REGISTRANT_FORM"),
  
  OUTGOING_TRANSFER_PRIVACY_PROTECT("OUTGOING_TRANSFER_PRIVACY_PROTECT"),
  
  /**
   * A value the api sent that this client does not know: a newer api than the client. It
   * keeps the answer readable; it cannot be sent back, and a request carrying it is refused
   * before it goes out.
   */
  UNRECOGNIZED("UNRECOGNIZED");

  private String value;

  BrandTemplateName(String value) {
    this.value = value;
  }

  public String getValue() {
    return value;
  }

  @Override
  public String toString() {
    return String.valueOf(value);
  }

  public static BrandTemplateName fromValue(String value) {
    for (BrandTemplateName b : BrandTemplateName.values()) {
      if (b.value.equals(value)) {
        return b;
      }
    }
    return UNRECOGNIZED;
  }

  static class Adapter extends TypeAdapter<BrandTemplateName> {
    @Override
    public void write(final JsonWriter jsonWriter, final BrandTemplateName enumeration) throws IOException {
      jsonWriter.value(enumeration.getValue());
    }

    @Override
    public BrandTemplateName read(final JsonReader jsonReader) throws IOException {
      String value = jsonReader.nextString();
      return BrandTemplateName.fromValue(value);
    }
  }

  static void validateJsonElement(JsonElement jsonElement) throws IOException {
    String value = jsonElement.getAsString();
    BrandTemplateName.fromValue(value);
  }
}

