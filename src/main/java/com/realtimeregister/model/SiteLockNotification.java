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
 * A notification about a SiteLock site
 */

public class SiteLockNotification extends Notification {
  static final String SERIALIZED_NAME_SITE = "site";
  @SerializedName(SERIALIZED_NAME_SITE)
  @Nullable
  private String site;

  static final String SERIALIZED_NAME_SUBJECT_STATUS = "subjectStatus";
  @SerializedName(SERIALIZED_NAME_SUBJECT_STATUS)
  @Nullable
  private String subjectStatus;

  static final String SERIALIZED_NAME_RENEWAL_DATE = "renewalDate";
  @SerializedName(SERIALIZED_NAME_RENEWAL_DATE)
  @Nullable
  private OffsetDateTime renewalDate;

  public SiteLockNotification() {
  }

  public SiteLockNotification site(@Nullable String site) {
    this.site = site;
    return this;
  }

  /**
   * The domain name of the site
   * @return site
   */
  @Nullable
  public String getSite() {
    return site;
  }

  public void setSite(@Nullable String site) {
    this.site = site;
  }


  public SiteLockNotification subjectStatus(@Nullable String subjectStatus) {
    this.subjectStatus = subjectStatus;
    return this;
  }

  /**
   * The status of the site at the time of the event, one of: <code>OK</code>, <code>WARNING</code>, <code>FAILED</code>
   * @return subjectStatus
   */
  @Nullable
  public String getSubjectStatus() {
    return subjectStatus;
  }

  public void setSubjectStatus(@Nullable String subjectStatus) {
    this.subjectStatus = subjectStatus;
  }


  public SiteLockNotification renewalDate(@Nullable OffsetDateTime renewalDate) {
    this.renewalDate = renewalDate;
    return this;
  }

  /**
   * The renewal date of the site
   * @return renewalDate
   */
  @Nullable
  public OffsetDateTime getRenewalDate() {
    return renewalDate;
  }

  public void setRenewalDate(@Nullable OffsetDateTime renewalDate) {
    this.renewalDate = renewalDate;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SiteLockNotification siteLockNotification = (SiteLockNotification) o;
    return Objects.equals(this.site, siteLockNotification.site) &&
        Objects.equals(this.subjectStatus, siteLockNotification.subjectStatus) &&
        Objects.equals(this.renewalDate, siteLockNotification.renewalDate) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(site, subjectStatus, renewalDate, super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SiteLockNotification {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    site: ").append(toIndentedString(site)).append("\n");
    sb.append("    subjectStatus: ").append(toIndentedString(subjectStatus)).append("\n");
    sb.append("    renewalDate: ").append(toIndentedString(renewalDate)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "fireDate", "readDate", "acknowledgeDate", "deliveryDate", "message", "reason", "customer", "process", "payload", "eventType", "statusDetail", "notificationType", "isAsync", "processIdentifier", "processType", "site", "subjectStatus", "renewalDate"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "fireDate", "message", "eventType", "notificationType", "isAsync"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SiteLockNotification
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SiteLockNotification.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SiteLockNotification is not found in the empty JSON string", SiteLockNotification.openapiRequiredFields.toString()));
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
          if (AcmeSubscriptionExpiryReportNotification.class != (Class<?>) SiteLockNotification.class) {
            AcmeSubscriptionExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AbuseDomainEvent":
          if (AbuseDomainNotification.class != (Class<?>) SiteLockNotification.class) {
            AbuseDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoDeleteDomainEvent":
          if (DomainNotification.class != (Class<?>) SiteLockNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoDeleteDomainFailedEvent":
          if (DomainNotification.class != (Class<?>) SiteLockNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoRenewDomainFailedEvent":
          if (DomainNotification.class != (Class<?>) SiteLockNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoUpdateDomainEvent":
          if (AutoUpdateDomainNotification.class != (Class<?>) SiteLockNotification.class) {
            AutoUpdateDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ChargeCustomerEvent":
          if (ChargeCustomerNotification.class != (Class<?>) SiteLockNotification.class) {
            ChargeCustomerNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) SiteLockNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateDomainEvent":
          if (CreateDomainNotification.class != (Class<?>) SiteLockNotification.class) {
            CreateDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateHostEvent":
          if (HostNotification.class != (Class<?>) SiteLockNotification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) SiteLockNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateZoneEvent":
          if (DnsZoneNotification.class != (Class<?>) SiteLockNotification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DTSDomainStatusChangedEvent":
          if (DomainNotification.class != (Class<?>) SiteLockNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) SiteLockNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteDomainEvent":
          if (DomainNotification.class != (Class<?>) SiteLockNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteHostEvent":
          if (HostNotification.class != (Class<?>) SiteLockNotification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) SiteLockNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DepositEvent":
          if (BillingNotification.class != (Class<?>) SiteLockNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DnsZoneKeyRolloverEvent":
          if (DnsZoneNotification.class != (Class<?>) SiteLockNotification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DomainExpiryReportEvent":
          if (DomainExpiryReportNotification.class != (Class<?>) SiteLockNotification.class) {
            DomainExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "InvalidBrandEvent":
          if (InvalidBrandNotification.class != (Class<?>) SiteLockNotification.class) {
            InvalidBrandNotification.validateJsonElement(jsonElement);
          }
          break;
        case "NegativeBalanceEvent":
          if (BillingNotification.class != (Class<?>) SiteLockNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "NegativeBalanceGrantedEvent":
          if (BillingNotification.class != (Class<?>) SiteLockNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "PremiumDomainChangePriceEvent":
          if (PremiumDomainChangePriceNotification.class != (Class<?>) SiteLockNotification.class) {
            PremiumDomainChangePriceNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ProviderBalanceEvent":
          if (ProviderBalanceNotification.class != (Class<?>) SiteLockNotification.class) {
            ProviderBalanceNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RefundBillableEvent":
          if (RefundBillableNotification.class != (Class<?>) SiteLockNotification.class) {
            RefundBillableNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RegistryNotifyEvent":
          if (ProviderNotification.class != (Class<?>) SiteLockNotification.class) {
            ProviderNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) SiteLockNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewDomainEvent":
          if (RenewDomainNotification.class != (Class<?>) SiteLockNotification.class) {
            RenewDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) SiteLockNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewSiteLockSiteFailedEvent":
          if (SiteLockNotification.class != (Class<?>) SiteLockNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RequestCertificateEvent":
          if (SslCertificateNotification.class != (Class<?>) SiteLockNotification.class) {
            SslCertificateNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RestoreDomainEvent":
          if (DomainNotification.class != (Class<?>) SiteLockNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RevokeCertificateEvent":
          if (SslCertificateNotification.class != (Class<?>) SiteLockNotification.class) {
            SslCertificateNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SSLCertificateExpiryReportEvent":
          if (SslCertificateExpiryReportNotification.class != (Class<?>) SiteLockNotification.class) {
            SslCertificateExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SiteLockSiteRenewalReportEvent":
          if (SiteLockSiteRenewalReportNotification.class != (Class<?>) SiteLockNotification.class) {
            SiteLockSiteRenewalReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SyncDomainEvent":
          if (SyncDomainNotification.class != (Class<?>) SiteLockNotification.class) {
            SyncDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SyncHostEvent":
          if (SyncHostNotification.class != (Class<?>) SiteLockNotification.class) {
            SyncHostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "TransferDomainEvent":
          if (TransferDomainNotification.class != (Class<?>) SiteLockNotification.class) {
            TransferDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) SiteLockNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateContactEvent":
          if (UpdateContactNotification.class != (Class<?>) SiteLockNotification.class) {
            UpdateContactNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateCustomerEvent":
          if (UpdateCustomerNotification.class != (Class<?>) SiteLockNotification.class) {
            UpdateCustomerNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateDomainEvent":
          if (DomainNotification.class != (Class<?>) SiteLockNotification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateHostEvent":
          if (HostNotification.class != (Class<?>) SiteLockNotification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) SiteLockNotification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateUserEvent":
          if (UpdateUserNotification.class != (Class<?>) SiteLockNotification.class) {
            UpdateUserNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateZoneEvent":
          if (DnsZoneNotification.class != (Class<?>) SiteLockNotification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UserPasswordResetEvent":
          if (UserPasswordResetNotification.class != (Class<?>) SiteLockNotification.class) {
            UserPasswordResetNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ValidateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) SiteLockNotification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ValidateContactEvent":
          if (ValidateContactNotification.class != (Class<?>) SiteLockNotification.class) {
            ValidateContactNotification.validateJsonElement(jsonElement);
          }
          break;
        case "WatermarkReachedEvent":
          if (BillingNotification.class != (Class<?>) SiteLockNotification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        default:
          break;
      }
  }

}

