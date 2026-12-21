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
 * A notification about a domain
 */

public class DomainNotification extends Notification {
  static final String SERIALIZED_NAME_DOMAIN_NAME = "domainName";
  @Deprecated
  @SerializedName(SERIALIZED_NAME_DOMAIN_NAME)
  private String domainName;

  static final String SERIALIZED_NAME_SUBJECT_STATUS = "subjectStatus";
  @SerializedName(SERIALIZED_NAME_SUBJECT_STATUS)
  private String subjectStatus;

  public DomainNotification() {
  }

  @Deprecated
  public DomainNotification domainName(String domainName) {
    this.domainName = domainName;
    return this;
  }

  /**
   * The domain name; use processIdentifier instead
   * @return domainName
   * @deprecated
   */
  @Deprecated
  public String getDomainName() {
    return domainName;
  }

  @Deprecated
  public void setDomainName(String domainName) {
    this.domainName = domainName;
  }


  public DomainNotification subjectStatus(String subjectStatus) {
    this.subjectStatus = subjectStatus;
    return this;
  }

  /**
   * The status of the domain at the time of the event, one of: <code>OK</code>, <code>PENDING</code>, <code>COMPLETED</code>, <code>FAILED</code>, <code>CANCELLED</code>, <code>FOA_REQUIRED</code>, <code>PREMIUM-CHANGE</code>
   * @return subjectStatus
   */
  public String getSubjectStatus() {
    return subjectStatus;
  }

  public void setSubjectStatus(String subjectStatus) {
    this.subjectStatus = subjectStatus;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    DomainNotification domainNotification = (DomainNotification) o;
    return Objects.equals(this.domainName, domainNotification.domainName) &&
        Objects.equals(this.subjectStatus, domainNotification.subjectStatus) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(domainName, subjectStatus, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DomainNotification {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    domainName: ").append(toIndentedString(domainName)).append("\n");
    sb.append("    subjectStatus: ").append(toIndentedString(subjectStatus)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "fireDate", "readDate", "acknowledgeDate", "deliveryDate", "message", "reason", "customer", "process", "payload", "eventType", "statusDetail", "notificationType", "isAsync", "processIdentifier", "processType", "domainName", "subjectStatus"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("domainName", "subjectStatus", "id", "fireDate", "message", "eventType", "notificationType", "isAsync"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to DomainNotification
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!DomainNotification.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in DomainNotification is not found in the empty JSON string", DomainNotification.openapiRequiredFields.toString()));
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
          if (AcmeSubscriptionExpiryReportNotification.class != (Class<?>) DomainNotification.class) {
            AcmeSubscriptionExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AbuseDomainEvent":
          if (AbuseDomainNotification.class != (Class<?>) DomainNotification.class) {
            AbuseDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoDeleteDomainEvent":
          if (DomainNotification.class != (Class<?>) DomainNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoDeleteDomainFailedEvent":
          if (DomainNotification.class != (Class<?>) DomainNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoRenewDomainFailedEvent":
          if (DomainNotification.class != (Class<?>) DomainNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoUpdateDomainEvent":
          if (AutoUpdateDomainNotification.class != (Class<?>) DomainNotification.class) {
            AutoUpdateDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ChargeCustomerEvent":
          if (ChargeCustomerNotification.class != (Class<?>) DomainNotification.class) {
            ChargeCustomerNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) DomainNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateDomainEvent":
          if (CreateDomainNotification.class != (Class<?>) DomainNotification.class) {
            CreateDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateHostEvent":
          if (HostNotification.class != (Class<?>) DomainNotification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) DomainNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateZoneEvent":
          if (DnsZoneNotification.class != (Class<?>) DomainNotification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DTSDomainStatusChangedEvent":
          if (DomainNotification.class != (Class<?>) DomainNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) DomainNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteDomainEvent":
          if (DomainNotification.class != (Class<?>) DomainNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteHostEvent":
          if (HostNotification.class != (Class<?>) DomainNotification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) DomainNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DepositEvent":
          if (BillingNotification.class != (Class<?>) DomainNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DnsZoneKeyRolloverEvent":
          if (DnsZoneNotification.class != (Class<?>) DomainNotification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DomainExpiryReportEvent":
          if (DomainExpiryReportNotification.class != (Class<?>) DomainNotification.class) {
            DomainExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "InvalidBrandEvent":
          if (InvalidBrandNotification.class != (Class<?>) DomainNotification.class) {
            InvalidBrandNotification.validateJsonElement(jsonElement);
          }
          break;
        case "NegativeBalanceEvent":
          if (BillingNotification.class != (Class<?>) DomainNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "NegativeBalanceGrantedEvent":
          if (BillingNotification.class != (Class<?>) DomainNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "PremiumDomainChangePriceEvent":
          if (PremiumDomainChangePriceNotification.class != (Class<?>) DomainNotification.class) {
            PremiumDomainChangePriceNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ProviderBalanceEvent":
          if (ProviderBalanceNotification.class != (Class<?>) DomainNotification.class) {
            ProviderBalanceNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RefundBillableEvent":
          if (RefundBillableNotification.class != (Class<?>) DomainNotification.class) {
            RefundBillableNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RegistryNotifyEvent":
          if (ProviderNotification.class != (Class<?>) DomainNotification.class) {
            ProviderNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) DomainNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewDomainEvent":
          if (RenewDomainNotification.class != (Class<?>) DomainNotification.class) {
            RenewDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) DomainNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewSiteLockSiteFailedEvent":
          if (SiteLockNotification.class != (Class<?>) DomainNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RequestCertificateEvent":
          if (SslCertificateNotification.class != (Class<?>) DomainNotification.class) {
            SslCertificateNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RestoreDomainEvent":
          if (DomainNotification.class != (Class<?>) DomainNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RevokeCertificateEvent":
          if (SslCertificateNotification.class != (Class<?>) DomainNotification.class) {
            SslCertificateNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SSLCertificateExpiryReportEvent":
          if (SslCertificateExpiryReportNotification.class != (Class<?>) DomainNotification.class) {
            SslCertificateExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SiteLockSiteRenewalReportEvent":
          if (SiteLockSiteRenewalReportNotification.class != (Class<?>) DomainNotification.class) {
            SiteLockSiteRenewalReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SyncDomainEvent":
          if (SyncDomainNotification.class != (Class<?>) DomainNotification.class) {
            SyncDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SyncHostEvent":
          if (SyncHostNotification.class != (Class<?>) DomainNotification.class) {
            SyncHostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "TransferDomainEvent":
          if (TransferDomainNotification.class != (Class<?>) DomainNotification.class) {
            TransferDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) DomainNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateContactEvent":
          if (UpdateContactNotification.class != (Class<?>) DomainNotification.class) {
            UpdateContactNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateCustomerEvent":
          if (UpdateCustomerNotification.class != (Class<?>) DomainNotification.class) {
            UpdateCustomerNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateDomainEvent":
          if (DomainNotification.class != (Class<?>) DomainNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateHostEvent":
          if (HostNotification.class != (Class<?>) DomainNotification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) DomainNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateUserEvent":
          if (UpdateUserNotification.class != (Class<?>) DomainNotification.class) {
            UpdateUserNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateZoneEvent":
          if (DnsZoneNotification.class != (Class<?>) DomainNotification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UserPasswordResetEvent":
          if (UserPasswordResetNotification.class != (Class<?>) DomainNotification.class) {
            UserPasswordResetNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ValidateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) DomainNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ValidateContactEvent":
          if (ValidateContactNotification.class != (Class<?>) DomainNotification.class) {
            ValidateContactNotification.validateJsonElement(jsonElement);
          }
          break;
        case "WatermarkReachedEvent":
          if (BillingNotification.class != (Class<?>) DomainNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        default:
          break;
      }
  }

}

