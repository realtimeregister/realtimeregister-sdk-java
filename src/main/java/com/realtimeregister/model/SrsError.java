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
import java.io.IOException;
import java.util.Arrays;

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
 * Base type for all API error responses, discriminated by the 'type' field
 */

public class SrsError {
  static final String SERIALIZED_NAME_TYPE = "type";
  @SerializedName(SERIALIZED_NAME_TYPE)
  protected String type;

  static final String SERIALIZED_NAME_MESSAGE = "message";
  @SerializedName(SERIALIZED_NAME_MESSAGE)
  private String message;

  public SrsError() {
  }

  public SrsError type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The type of error
   * @return type
   */
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }


  public SrsError message(String message) {
    this.message = message;
    return this;
  }

  /**
   * The textual error message
   * @return message
   */
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SrsError srsError = (SrsError) o;
    return Objects.equals(this.type, srsError.type) &&
        Objects.equals(this.message, srsError.message);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, message);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SrsError {\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("type", "message"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("type", "message"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SrsError
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SrsError.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SrsError is not found in the empty JSON string", SrsError.openapiRequiredFields.toString()));
        }
      }

      // a value mapped to this class itself ("Notification" on Notification) has
      // nothing more to check here - dispatching it to this method again recursed until the
      // stack ran out - and an absent or unknown value reads as this class (see
      // JSON.getClassByDiscriminator), so it is not refused here either
      JsonElement discriminator = jsonElement.getAsJsonObject().get("type");
      String discriminatorValue = discriminator == null || !discriminator.isJsonPrimitive() ? "" : discriminator.getAsString();
      switch (discriminatorValue) {
        case "AuthcodeInvalidError":
          if (AuthcodeInvalidDetails.class != (Class<?>) SrsError.class) {
            AuthcodeInvalidDetails.validateJsonElement(jsonElement);
          }
          break;
        case "BillableAcknowledgmentNeededException":
          if (BillableAcknowledgmentNeededDetails.class != (Class<?>) SrsError.class) {
            BillableAcknowledgmentNeededDetails.validateJsonElement(jsonElement);
          }
          break;
        case "ConstraintViolationException":
          if (ConstraintViolationDetails.class != (Class<?>) SrsError.class) {
            ConstraintViolationDetails.validateJsonElement(jsonElement);
          }
          break;
        case "ContactUpdateValidationError":
          if (ContactUpdateValidationDetails.class != (Class<?>) SrsError.class) {
            ContactUpdateValidationDetails.validateJsonElement(jsonElement);
          }
          break;
        case "DepositTooSmallException":
          if (DepositTooSmallDetails.class != (Class<?>) SrsError.class) {
            DepositTooSmallDetails.validateJsonElement(jsonElement);
          }
          break;
        case "DnsConfigurationException":
          if (DnsConfigurationDetails.class != (Class<?>) SrsError.class) {
            DnsConfigurationDetails.validateJsonElement(jsonElement);
          }
          break;
        case "InsufficientCreditException":
          if (InsufficientCreditDetails.class != (Class<?>) SrsError.class) {
            InsufficientCreditDetails.validateJsonElement(jsonElement);
          }
          break;
        case "InternalSRSError":
          if (InternalSRSDetails.class != (Class<?>) SrsError.class) {
            InternalSRSDetails.validateJsonElement(jsonElement);
          }
          break;
        case "InvalidCSRException":
          if (InvalidCSRDetails.class != (Class<?>) SrsError.class) {
            InvalidCSRDetails.validateJsonElement(jsonElement);
          }
          break;
        case "InvalidMessage":
          if (InvalidMessage.class != (Class<?>) SrsError.class) {
            InvalidMessage.validateJsonElement(jsonElement);
          }
          break;
        case "NoContractException":
          if (NoContractDetails.class != (Class<?>) SrsError.class) {
            NoContractDetails.validateJsonElement(jsonElement);
          }
          break;
        case "ObjectDoesNotExist":
          if (ObjectDoesNotExist.class != (Class<?>) SrsError.class) {
            ObjectDoesNotExist.validateJsonElement(jsonElement);
          }
          break;
        case "ObjectExists":
          if (ObjectExists.class != (Class<?>) SrsError.class) {
            ObjectExists.validateJsonElement(jsonElement);
          }
          break;
        case "ObjectStatusProhibitsOperation":
          if (ObjectStatusProhibitsOperation.class != (Class<?>) SrsError.class) {
            ObjectStatusProhibitsOperation.validateJsonElement(jsonElement);
          }
          break;
        case "ProcessError":
          if (ProcessDetails.class != (Class<?>) SrsError.class) {
            ProcessDetails.validateJsonElement(jsonElement);
          }
          break;
        case "ProcessStatusProhibitsResume":
          if (ProcessStatusProhibitsResume.class != (Class<?>) SrsError.class) {
            ProcessStatusProhibitsResume.validateJsonElement(jsonElement);
          }
          break;
        case "ProviderConnectionError":
          if (ProviderConnectionDetails.class != (Class<?>) SrsError.class) {
            ProviderConnectionDetails.validateJsonElement(jsonElement);
          }
          break;
        case "ProviderUnavailable":
          if (ProviderUnavailable.class != (Class<?>) SrsError.class) {
            ProviderUnavailable.validateJsonElement(jsonElement);
          }
          break;
        case "UnrecognizedPropertyException":
          if (UnrecognizedPropertyDetails.class != (Class<?>) SrsError.class) {
            UnrecognizedPropertyDetails.validateJsonElement(jsonElement);
          }
          break;
        case "UnsupportedTld":
          if (UnsupportedTld.class != (Class<?>) SrsError.class) {
            UnsupportedTld.validateJsonElement(jsonElement);
          }
          break;
        case "ValidationError":
          if (ValidationDetails.class != (Class<?>) SrsError.class) {
            ValidationDetails.validateJsonElement(jsonElement);
          }
          break;
        default:
          break;
      }
  }

}

