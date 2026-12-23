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

import com.realtimeregister.JSON;

/**
 * A notification. <p>Listed below are the generic notification fields. The eventType tells which type of notification it is, and so which fields it adds and which payload it carries.
 */

public class Notification {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  private Long id;

  static final String SERIALIZED_NAME_FIRE_DATE = "fireDate";
  @SerializedName(SERIALIZED_NAME_FIRE_DATE)
  private OffsetDateTime fireDate;

  static final String SERIALIZED_NAME_READ_DATE = "readDate";
  @SerializedName(SERIALIZED_NAME_READ_DATE)
  @Nullable
  private OffsetDateTime readDate;

  static final String SERIALIZED_NAME_ACKNOWLEDGE_DATE = "acknowledgeDate";
  @SerializedName(SERIALIZED_NAME_ACKNOWLEDGE_DATE)
  @Nullable
  private OffsetDateTime acknowledgeDate;

  static final String SERIALIZED_NAME_DELIVERY_DATE = "deliveryDate";
  @SerializedName(SERIALIZED_NAME_DELIVERY_DATE)
  @Nullable
  private OffsetDateTime deliveryDate;

  static final String SERIALIZED_NAME_MESSAGE = "message";
  @SerializedName(SERIALIZED_NAME_MESSAGE)
  private String message;

  static final String SERIALIZED_NAME_REASON = "reason";
  @SerializedName(SERIALIZED_NAME_REASON)
  @Nullable
  private String reason;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  static final String SERIALIZED_NAME_PROCESS = "process";
  @SerializedName(SERIALIZED_NAME_PROCESS)
  @Nullable
  private Long process;

  static final String SERIALIZED_NAME_PAYLOAD = "payload";
  @SerializedName(SERIALIZED_NAME_PAYLOAD)
  @Nullable
  private NotificationPayload payload;

  static final String SERIALIZED_NAME_EVENT_TYPE = "eventType";
  @SerializedName(SERIALIZED_NAME_EVENT_TYPE)
  protected String eventType;

  static final String SERIALIZED_NAME_STATUS_DETAIL = "statusDetail";
  @SerializedName(SERIALIZED_NAME_STATUS_DETAIL)
  @Nullable
  private String statusDetail;

  static final String SERIALIZED_NAME_NOTIFICATION_TYPE = "notificationType";
  @SerializedName(SERIALIZED_NAME_NOTIFICATION_TYPE)
  private String notificationType;

  static final String SERIALIZED_NAME_IS_ASYNC = "isAsync";
  @SerializedName(SERIALIZED_NAME_IS_ASYNC)
  private Boolean isAsync;

  static final String SERIALIZED_NAME_PROCESS_IDENTIFIER = "processIdentifier";
  @SerializedName(SERIALIZED_NAME_PROCESS_IDENTIFIER)
  @Nullable
  private String processIdentifier;

  static final String SERIALIZED_NAME_PROCESS_TYPE = "processType";
  @SerializedName(SERIALIZED_NAME_PROCESS_TYPE)
  @Nullable
  private String processType;

  public Notification() {
  }

  public Notification id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * The ID of the notification
   * @return id
   */
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }


  public Notification fireDate(OffsetDateTime fireDate) {
    this.fireDate = fireDate;
    return this;
  }

  /**
   * The date the notification was fired
   * @return fireDate
   */
  public OffsetDateTime getFireDate() {
    return fireDate;
  }

  public void setFireDate(OffsetDateTime fireDate) {
    this.fireDate = fireDate;
  }


  public Notification readDate(@Nullable OffsetDateTime readDate) {
    this.readDate = readDate;
    return this;
  }

  /**
   * The date the notification was read
   * @return readDate
   */
  @Nullable
  public OffsetDateTime getReadDate() {
    return readDate;
  }

  public void setReadDate(@Nullable OffsetDateTime readDate) {
    this.readDate = readDate;
  }


  public Notification acknowledgeDate(@Nullable OffsetDateTime acknowledgeDate) {
    this.acknowledgeDate = acknowledgeDate;
    return this;
  }

  /**
   * The date the notification was acknowledged
   * @return acknowledgeDate
   */
  @Nullable
  public OffsetDateTime getAcknowledgeDate() {
    return acknowledgeDate;
  }

  public void setAcknowledgeDate(@Nullable OffsetDateTime acknowledgeDate) {
    this.acknowledgeDate = acknowledgeDate;
  }


  public Notification deliveryDate(@Nullable OffsetDateTime deliveryDate) {
    this.deliveryDate = deliveryDate;
    return this;
  }

  /**
   * The date the notification was delivered (via webhook)
   * @return deliveryDate
   */
  @Nullable
  public OffsetDateTime getDeliveryDate() {
    return deliveryDate;
  }

  public void setDeliveryDate(@Nullable OffsetDateTime deliveryDate) {
    this.deliveryDate = deliveryDate;
  }


  public Notification message(String message) {
    this.message = message;
    return this;
  }

  /**
   * The message of the notification
   * @return message
   */
  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }


  public Notification reason(@Nullable String reason) {
    this.reason = reason;
    return this;
  }

  /**
   * The reason of the notification
   * @return reason
   */
  @Nullable
  public String getReason() {
    return reason;
  }

  public void setReason(@Nullable String reason) {
    this.reason = reason;
  }


  public Notification customer(@Nullable String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer the notification belongs to
   * @return customer
   */
  @Nullable
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(@Nullable String customer) {
    this.customer = customer;
  }


  public Notification process(@Nullable Long process) {
    this.process = process;
    return this;
  }

  /**
   * The ID of the process the notification was triggered from
   * @return process
   */
  @Nullable
  public Long getProcess() {
    return process;
  }

  public void setProcess(@Nullable Long process) {
    this.process = process;
  }


  public Notification payload(@Nullable NotificationPayload payload) {
    this.payload = payload;
    return this;
  }

  /**
   * The payload of the notification. Its type depends on the eventType; the schema of an event type narrows it down to that type.
   * @return payload
   */
  @Nullable
  public NotificationPayload getPayload() {
    return payload;
  }

  public void setPayload(@Nullable NotificationPayload payload) {
    this.payload = payload;
  }


  public Notification eventType(String eventType) {
    this.eventType = eventType;
    return this;
  }

  /**
   * The event type of the notification, which determines its notification type and payload
   * @return eventType
   */
  public String getEventType() {
    return eventType;
  }

  public void setEventType(String eventType) {
    this.eventType = eventType;
  }


  public Notification statusDetail(@Nullable String statusDetail) {
    this.statusDetail = statusDetail;
    return this;
  }

  /**
   * Status detail of the subject at the time of the event
   * @return statusDetail
   */
  @Nullable
  public String getStatusDetail() {
    return statusDetail;
  }

  public void setStatusDetail(@Nullable String statusDetail) {
    this.statusDetail = statusDetail;
  }


  public Notification notificationType(String notificationType) {
    this.notificationType = notificationType;
    return this;
  }

  /**
   * The notification type
   * @return notificationType
   */
  public String getNotificationType() {
    return notificationType;
  }

  public void setNotificationType(String notificationType) {
    this.notificationType = notificationType;
  }


  public Notification isAsync(Boolean isAsync) {
    this.isAsync = isAsync;
    return this;
  }

  /**
   * Flag indicating if the notification relates to an asynchronous event. An asynchronous event is any event which was not immediately completed or an event triggered by the system.
   * @return isAsync
   */
  public Boolean getIsAsync() {
    return isAsync;
  }

  public void setIsAsync(Boolean isAsync) {
    this.isAsync = isAsync;
  }


  public Notification processIdentifier(@Nullable String processIdentifier) {
    this.processIdentifier = processIdentifier;
    return this;
  }

  /**
   * The process identifier (i.e. domain name, host name, contact handle)
   * @return processIdentifier
   */
  @Nullable
  public String getProcessIdentifier() {
    return processIdentifier;
  }

  public void setProcessIdentifier(@Nullable String processIdentifier) {
    this.processIdentifier = processIdentifier;
  }


  public Notification processType(@Nullable String processType) {
    this.processType = processType;
    return this;
  }

  /**
   * The process type (i.e. domain, host, contact)
   * @return processType
   */
  @Nullable
  public String getProcessType() {
    return processType;
  }

  public void setProcessType(@Nullable String processType) {
    this.processType = processType;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Notification notification = (Notification) o;
    return Objects.equals(this.id, notification.id) &&
        Objects.equals(this.fireDate, notification.fireDate) &&
        Objects.equals(this.readDate, notification.readDate) &&
        Objects.equals(this.acknowledgeDate, notification.acknowledgeDate) &&
        Objects.equals(this.deliveryDate, notification.deliveryDate) &&
        Objects.equals(this.message, notification.message) &&
        Objects.equals(this.reason, notification.reason) &&
        Objects.equals(this.customer, notification.customer) &&
        Objects.equals(this.process, notification.process) &&
        Objects.equals(this.payload, notification.payload) &&
        Objects.equals(this.eventType, notification.eventType) &&
        Objects.equals(this.statusDetail, notification.statusDetail) &&
        Objects.equals(this.notificationType, notification.notificationType) &&
        Objects.equals(this.isAsync, notification.isAsync) &&
        Objects.equals(this.processIdentifier, notification.processIdentifier) &&
        Objects.equals(this.processType, notification.processType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, fireDate, readDate, acknowledgeDate, deliveryDate, message, reason, customer, process, payload, eventType, statusDetail, notificationType, isAsync, processIdentifier, processType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Notification {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    fireDate: ").append(toIndentedString(fireDate)).append("\n");
    sb.append("    readDate: ").append(toIndentedString(readDate)).append("\n");
    sb.append("    acknowledgeDate: ").append(toIndentedString(acknowledgeDate)).append("\n");
    sb.append("    deliveryDate: ").append(toIndentedString(deliveryDate)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    reason: ").append(toIndentedString(reason)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    process: ").append(toIndentedString(process)).append("\n");
    sb.append("    payload: ").append(toIndentedString(payload)).append("\n");
    sb.append("    eventType: ").append(toIndentedString(eventType)).append("\n");
    sb.append("    statusDetail: ").append(toIndentedString(statusDetail)).append("\n");
    sb.append("    notificationType: ").append(toIndentedString(notificationType)).append("\n");
    sb.append("    isAsync: ").append(toIndentedString(isAsync)).append("\n");
    sb.append("    processIdentifier: ").append(toIndentedString(processIdentifier)).append("\n");
    sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "fireDate", "readDate", "acknowledgeDate", "deliveryDate", "message", "reason", "customer", "process", "payload", "eventType", "statusDetail", "notificationType", "isAsync", "processIdentifier", "processType"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "fireDate", "message", "eventType", "notificationType", "isAsync"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to Notification
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!Notification.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in Notification is not found in the empty JSON string", Notification.openapiRequiredFields.toString()));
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
          if (AcmeSubscriptionExpiryReportNotification.class != (Class<?>) Notification.class) {
            AcmeSubscriptionExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AbuseDomainEvent":
          if (AbuseDomainNotification.class != (Class<?>) Notification.class) {
            AbuseDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoDeleteDomainEvent":
          if (DomainNotification.class != (Class<?>) Notification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoDeleteDomainFailedEvent":
          if (DomainNotification.class != (Class<?>) Notification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoRenewDomainFailedEvent":
          if (DomainNotification.class != (Class<?>) Notification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "AutoUpdateDomainEvent":
          if (AutoUpdateDomainNotification.class != (Class<?>) Notification.class) {
            AutoUpdateDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ChargeCustomerEvent":
          if (ChargeCustomerNotification.class != (Class<?>) Notification.class) {
            ChargeCustomerNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) Notification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateDomainEvent":
          if (CreateDomainNotification.class != (Class<?>) Notification.class) {
            CreateDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateHostEvent":
          if (HostNotification.class != (Class<?>) Notification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) Notification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "CreateZoneEvent":
          if (DnsZoneNotification.class != (Class<?>) Notification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DTSDomainStatusChangedEvent":
          if (DomainNotification.class != (Class<?>) Notification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) Notification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteDomainEvent":
          if (DomainNotification.class != (Class<?>) Notification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteHostEvent":
          if (HostNotification.class != (Class<?>) Notification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) Notification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DepositEvent":
          if (BillingNotification.class != (Class<?>) Notification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DnsZoneKeyRolloverEvent":
          if (DnsZoneNotification.class != (Class<?>) Notification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "DomainExpiryReportEvent":
          if (DomainExpiryReportNotification.class != (Class<?>) Notification.class) {
            DomainExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "InvalidBrandEvent":
          if (InvalidBrandNotification.class != (Class<?>) Notification.class) {
            InvalidBrandNotification.validateJsonElement(jsonElement);
          }
          break;
        case "NegativeBalanceEvent":
          if (BillingNotification.class != (Class<?>) Notification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "NegativeBalanceGrantedEvent":
          if (BillingNotification.class != (Class<?>) Notification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "PremiumDomainChangePriceEvent":
          if (PremiumDomainChangePriceNotification.class != (Class<?>) Notification.class) {
            PremiumDomainChangePriceNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ProviderBalanceEvent":
          if (ProviderBalanceNotification.class != (Class<?>) Notification.class) {
            ProviderBalanceNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RefundBillableEvent":
          if (RefundBillableNotification.class != (Class<?>) Notification.class) {
            RefundBillableNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RegistryNotifyEvent":
          if (ProviderNotification.class != (Class<?>) Notification.class) {
            ProviderNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) Notification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewDomainEvent":
          if (RenewDomainNotification.class != (Class<?>) Notification.class) {
            RenewDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) Notification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RenewSiteLockSiteFailedEvent":
          if (SiteLockNotification.class != (Class<?>) Notification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RequestCertificateEvent":
          if (SslCertificateNotification.class != (Class<?>) Notification.class) {
            SslCertificateNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RestoreDomainEvent":
          if (DomainNotification.class != (Class<?>) Notification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "RevokeCertificateEvent":
          if (SslCertificateNotification.class != (Class<?>) Notification.class) {
            SslCertificateNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SSLCertificateExpiryReportEvent":
          if (SslCertificateExpiryReportNotification.class != (Class<?>) Notification.class) {
            SslCertificateExpiryReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SiteLockSiteRenewalReportEvent":
          if (SiteLockSiteRenewalReportNotification.class != (Class<?>) Notification.class) {
            SiteLockSiteRenewalReportNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SyncDomainEvent":
          if (SyncDomainNotification.class != (Class<?>) Notification.class) {
            SyncDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "SyncHostEvent":
          if (SyncHostNotification.class != (Class<?>) Notification.class) {
            SyncHostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "TransferDomainEvent":
          if (TransferDomainNotification.class != (Class<?>) Notification.class) {
            TransferDomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) Notification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateContactEvent":
          if (UpdateContactNotification.class != (Class<?>) Notification.class) {
            UpdateContactNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateCustomerEvent":
          if (UpdateCustomerNotification.class != (Class<?>) Notification.class) {
            UpdateCustomerNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateDomainEvent":
          if (DomainNotification.class != (Class<?>) Notification.class) {
            DomainNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateHostEvent":
          if (HostNotification.class != (Class<?>) Notification.class) {
            HostNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateSiteLockSiteEvent":
          if (SiteLockNotification.class != (Class<?>) Notification.class) {
            SiteLockNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateUserEvent":
          if (UpdateUserNotification.class != (Class<?>) Notification.class) {
            UpdateUserNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateZoneEvent":
          if (DnsZoneNotification.class != (Class<?>) Notification.class) {
            DnsZoneNotification.validateJsonElement(jsonElement);
          }
          break;
        case "UserPasswordResetEvent":
          if (UserPasswordResetNotification.class != (Class<?>) Notification.class) {
            UserPasswordResetNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ValidateACMESubscriptionEvent":
          if (AcmeSubscriptionNotification.class != (Class<?>) Notification.class) {
            AcmeSubscriptionNotification.validateJsonElement(jsonElement);
          }
          break;
        case "ValidateContactEvent":
          if (ValidateContactNotification.class != (Class<?>) Notification.class) {
            ValidateContactNotification.validateJsonElement(jsonElement);
          }
          break;
        case "WatermarkReachedEvent":
          if (BillingNotification.class != (Class<?>) Notification.class) {
            BillingNotification.validateJsonElement(jsonElement);
          }
          break;
        case "IcannRdeDepositNotification":
          if (IcannRdeDepositNotification.class != (Class<?>) Notification.class) {
            IcannRdeDepositNotification.validateJsonElement(jsonElement);
          }
          break;
        case "NotificationReport":
          if (NotificationReport.class != (Class<?>) Notification.class) {
            NotificationReport.validateJsonElement(jsonElement);
          }
          break;
        case "UpdatePriceGroupNotification":
          if (UpdatePriceGroupNotification.class != (Class<?>) Notification.class) {
            UpdatePriceGroupNotification.validateJsonElement(jsonElement);
          }
          break;
        default:
          break;
      }
  }


  /**
   * Reads the body of a notification the api delivered to a webhook, as the type its
   * {@code eventType} maps to - a {@code TransferDomainNotification}, say - or as
   * {@code Notification} itself for a type this client does not know yet. The one json entry
   * point of this client: everything else it reads and writes itself.
   *
   * <p>A body is refused when it is not a json object, has no {@code eventType}, lacks a
   * property every notification has, or lacks one its own type requires. Properties and
   * event types this client does not know are accepted.
   *
   * @param body the request body, as text
   * @return the notification, never null
   * @throws com.google.gson.JsonParseException when the body is not a notification's json
   */
  public static Notification fromJson(String body) {
    JsonElement tree = body == null ? JsonNull.INSTANCE : com.google.gson.JsonParser.parseString(body);
    if (!tree.isJsonObject()) {
      throw new JsonParseException("not a notification's json: the body is not a json object");
    }
    JsonObject object = tree.getAsJsonObject();
    JsonElement eventType = object.get(SERIALIZED_NAME_EVENT_TYPE);
    if (eventType == null || !eventType.isJsonPrimitive() || !eventType.getAsJsonPrimitive().isString()) {
      throw new JsonParseException("not a notification's json: the body has no eventType");
    }
    // the type an eventType maps to checks its own required properties as it is read; one
    // this client does not know reads as Notification, which does not, so check them here
    for (String required : openapiRequiredFields) {
      if (object.get(required) == null) {
        throw new JsonParseException("not a notification's json: the body has no " + required);
      }
    }
    try {
      return JSON.getGson().fromJson(object, Notification.class);
    } catch (JsonParseException refused) {
      throw refused;
    } catch (RuntimeException unreadable) {
      // a known event without a property its type requires, a date that is no date
      throw new JsonParseException("not a notification's json: " + unreadable.getMessage(), unreadable);
    }
  }
}

