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
import com.realtimeregister.model.Notification;
import com.realtimeregister.model.NotificationPayload;
import java.io.IOException;
import java.time.OffsetDateTime;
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
 * A notification about a host
 */

public class HostNotification extends Notification {
  static final String SERIALIZED_NAME_HOST_NAME = "hostName";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_HOST_NAME)
  @Nullable
  private String hostName;

  public HostNotification() {
  }

  @Deprecated
  public HostNotification hostName(@Nullable String hostName) {
    this.hostName = hostName;
    return this;
  }

  /**
   * The host name; use processIdentifier instead
   * @return hostName
   * @deprecated
   */
  @Deprecated
  @Nullable
  public String getHostName() {
    return hostName;
  }

  @Deprecated
  public void setHostName(@Nullable String hostName) {
    this.hostName = hostName;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    HostNotification hostNotification = (HostNotification) o;
    return Objects.equals(this.hostName, hostNotification.hostName) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(hostName, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class HostNotification {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    hostName: ").append(toIndentedString(hostName)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "fireDate", "readDate", "acknowledgeDate", "deliveryDate", "message", "reason", "customer", "process", "payload", "eventType", "statusDetail", "notificationType", "isAsync", "processIdentifier", "processType", "hostName"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "fireDate", "message", "eventType", "notificationType", "isAsync"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to HostNotification
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!HostNotification.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in HostNotification is not found in the empty JSON string", HostNotification.openapiRequiredFields.toString()));
        }
      }

      // a value mapped to this class itself ("Notification" on Notification) has
      // nothing more to check here - dispatching it to this method again recursed until the
      // stack ran out - and an absent or unknown value reads as this class (see
      // JSON.getClassByDiscriminator), so it is not refused here either
      JsonElement discriminator = jsonElement.getAsJsonObject().get("eventType");
      String discriminatorValue = discriminator == null || !discriminator.isJsonPrimitive() ? "" : discriminator.getAsString();
      switch (discriminatorValue) {
        case "ACMESubscriptionExpiryReportEvent":
          if (AcmeSubscriptionExpiryReportNotification.class != (Class<?>) HostNotification.class) {
            AcmeSubscriptionExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AbuseDomainEvent":
          if (AbuseDomainNotification.class != (Class<?>) HostNotification.class) {
            AbuseDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoDeleteDomainEvent":
          if (DomainNotification.class != (Class<?>) HostNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoDeleteDomainFailedEvent":
          if (DomainNotification.class != (Class<?>) HostNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoRenewDomainFailedEvent":
          if (DomainNotification.class != (Class<?>) HostNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoUpdateDomainEvent":
          if (AutoUpdateDomainNotification.class != (Class<?>) HostNotification.class) {
            AutoUpdateDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ChargeCustomerEvent":
          if (ChargeCustomerNotification.class != (Class<?>) HostNotification.class) {
            ChargeCustomerNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) HostNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateDomainEvent":
          if (CreateDomainNotification.class != (Class<?>) HostNotification.class) {
            CreateDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateHostEvent":
          if (HostNotification.class != (Class<?>) HostNotification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) HostNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateZoneEvent":
          if (DnsZoneNotification.class != (Class<?>) HostNotification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DTSDomainStatusChangedEvent":
          if (DomainNotification.class != (Class<?>) HostNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) HostNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteDomainEvent":
          if (DomainNotification.class != (Class<?>) HostNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteHostEvent":
          if (HostNotification.class != (Class<?>) HostNotification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) HostNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DepositEvent":
          if (BillingNotification.class != (Class<?>) HostNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DnsZoneKeyRolloverEvent":
          if (DnsZoneNotification.class != (Class<?>) HostNotification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DomainExpiryReportEvent":
          if (DomainExpiryReportNotification.class != (Class<?>) HostNotification.class) {
            DomainExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "InvalidBrandEvent":
          if (InvalidBrandNotification.class != (Class<?>) HostNotification.class) {
            InvalidBrandNotification.validateJsonElement(jsonElement);
          }
          break;
        case "NegativeBalanceEvent":
          if (BillingNotification.class != (Class<?>) HostNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "NegativeBalanceGrantedEvent":
          if (BillingNotification.class != (Class<?>) HostNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "PremiumDomainChangePriceEvent":
          if (PremiumDomainChangePriceNotification.class != (Class<?>) HostNotification.class) {
            PremiumDomainChangePriceNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ProviderBalanceEvent":
          if (ProviderBalanceNotification.class != (Class<?>) HostNotification.class) {
            ProviderBalanceNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RefundBillableEvent":
          if (RefundBillableNotification.class != (Class<?>) HostNotification.class) {
            RefundBillableNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RegistryNotifyEvent":
          if (ProviderNotification.class != (Class<?>) HostNotification.class) {
            ProviderNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) HostNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewDomainEvent":
          if (RenewDomainNotification.class != (Class<?>) HostNotification.class) {
            RenewDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) HostNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewSiteLockSiteFailedEvent":
          if (SiteLockNotification.class != (Class<?>) HostNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RequestCertificateEvent":
          if (SslCertificateNotification.class != (Class<?>) HostNotification.class) {
            SslCertificateNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RestoreDomainEvent":
          if (DomainNotification.class != (Class<?>) HostNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RevokeCertificateEvent":
          if (SslCertificateNotification.class != (Class<?>) HostNotification.class) {
            SslCertificateNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SSLCertificateExpiryReportEvent":
          if (SslCertificateExpiryReportNotification.class != (Class<?>) HostNotification.class) {
            SslCertificateExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SiteLockSiteRenewalReportEvent":
          if (SiteLockSiteRenewalReportNotification.class != (Class<?>) HostNotification.class) {
            SiteLockSiteRenewalReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SyncDomainEvent":
          if (SyncDomainNotification.class != (Class<?>) HostNotification.class) {
            SyncDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SyncHostEvent":
          if (SyncHostNotification.class != (Class<?>) HostNotification.class) {
            SyncHostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "TransferDomainEvent":
          if (TransferDomainNotification.class != (Class<?>) HostNotification.class) {
            TransferDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) HostNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateContactEvent":
          if (UpdateContactNotification.class != (Class<?>) HostNotification.class) {
            UpdateContactNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateCustomerEvent":
          if (UpdateCustomerNotification.class != (Class<?>) HostNotification.class) {
            UpdateCustomerNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateDomainEvent":
          if (DomainNotification.class != (Class<?>) HostNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateHostEvent":
          if (HostNotification.class != (Class<?>) HostNotification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) HostNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateUserEvent":
          if (UpdateUserNotification.class != (Class<?>) HostNotification.class) {
            UpdateUserNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateZoneEvent":
          if (DnsZoneNotification.class != (Class<?>) HostNotification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UserPasswordResetEvent":
          if (UserPasswordResetNotification.class != (Class<?>) HostNotification.class) {
            UserPasswordResetNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ValidateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) HostNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ValidateContactEvent":
          if (ValidateContactNotification.class != (Class<?>) HostNotification.class) {
            ValidateContactNotification.validateJsonElement(jsonElement);
          }
          break;
        case "WatermarkReachedEvent":
          if (BillingNotification.class != (Class<?>) HostNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        default:
          break;
      }
  }

}

