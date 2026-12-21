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
import com.realtimeregister.model.ProcessBillable;
import com.realtimeregister.model.ProcessStatus;
import com.realtimeregister.model.ResumeType;
import com.realtimeregister.model.SrsError;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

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
 * A process
 */

public class ProcessInfo {
  static final String SERIALIZED_NAME_RESERVATION = "reservation";
  @SerializedName(SERIALIZED_NAME_RESERVATION)
  @Nullable
  private Map<String, Long> reservation;

  static final String SERIALIZED_NAME_TRANSACTION = "transaction";
  @SerializedName(SERIALIZED_NAME_TRANSACTION)
  @Nullable
  private Map<String, Long> transaction;

  static final String SERIALIZED_NAME_REFUND = "refund";
  @SerializedName(SERIALIZED_NAME_REFUND)
  @Nullable
  private Map<String, Long> refund;

  static final String SERIALIZED_NAME_COMMAND = "command";
  @SerializedName(SERIALIZED_NAME_COMMAND)
  private Object command;

  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  private Long id;

  static final String SERIALIZED_NAME_USER = "user";
  @SerializedName(SERIALIZED_NAME_USER)
  private String user;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  private String customer;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  private ProcessStatus status;

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  private OffsetDateTime createdDate;

  static final String SERIALIZED_NAME_UPDATED_DATE = "updatedDate";
  @SerializedName(SERIALIZED_NAME_UPDATED_DATE)
  @Nullable
  private OffsetDateTime updatedDate;

  static final String SERIALIZED_NAME_STARTED_DATE = "startedDate";
  @SerializedName(SERIALIZED_NAME_STARTED_DATE)
  @Nullable
  private OffsetDateTime startedDate;

  static final String SERIALIZED_NAME_TYPE = "type";
  @SerializedName(SERIALIZED_NAME_TYPE)
  private String type;

  static final String SERIALIZED_NAME_IDENTIFIER = "identifier";
  @SerializedName(SERIALIZED_NAME_IDENTIFIER)
  @Nullable
  private String identifier;

  static final String SERIALIZED_NAME_ACTION = "action";
  @SerializedName(SERIALIZED_NAME_ACTION)
  private String action;

  static final String SERIALIZED_NAME_RESUME_TYPES = "resumeTypes";
  @SerializedName(SERIALIZED_NAME_RESUME_TYPES)
  @Nullable
  private Set<ResumeType> resumeTypes;

  static final String SERIALIZED_NAME_BILLABLES = "billables";
  @SerializedName(SERIALIZED_NAME_BILLABLES)
  @Nullable
  private Set<ProcessBillable> billables;

  static final String SERIALIZED_NAME_ERROR = "error";
  @SerializedName(SERIALIZED_NAME_ERROR)
  @Nullable
  private SrsError error;

  static final String SERIALIZED_NAME_STATUS_DETAIL = "statusDetail";
  @SerializedName(SERIALIZED_NAME_STATUS_DETAIL)
  @Nullable
  private String statusDetail;

  static final String SERIALIZED_NAME_COMMAND_TYPE = "commandType";
  @SerializedName(SERIALIZED_NAME_COMMAND_TYPE)
  protected String commandType;

  public ProcessInfo() {
  }

  public ProcessInfo reservation(@Nullable Map<String, Long> reservation) {
    this.reservation = reservation;
    return this;
  }

  public ProcessInfo putReservationItem(String key, Long reservationItem) {
    if (this.reservation == null) {
      this.reservation = new HashMap<>();
    }
    this.reservation.put(key, reservationItem);
    return this;
  }

  /**
   * Account reservation made for this process, map of currency and amount in cents
   * @return reservation
   */
  @Nullable
  public Map<String, Long> getReservation() {
    return reservation;
  }

  public void setReservation(@Nullable Map<String, Long> reservation) {
    this.reservation = reservation;
  }


  public ProcessInfo transaction(@Nullable Map<String, Long> transaction) {
    this.transaction = transaction;
    return this;
  }

  public ProcessInfo putTransactionItem(String key, Long transactionItem) {
    if (this.transaction == null) {
      this.transaction = new HashMap<>();
    }
    this.transaction.put(key, transactionItem);
    return this;
  }

  /**
   * Account transaction made for this process, map of currency and amount in cents
   * @return transaction
   */
  @Nullable
  public Map<String, Long> getTransaction() {
    return transaction;
  }

  public void setTransaction(@Nullable Map<String, Long> transaction) {
    this.transaction = transaction;
  }


  public ProcessInfo refund(@Nullable Map<String, Long> refund) {
    this.refund = refund;
    return this;
  }

  public ProcessInfo putRefundItem(String key, Long refundItem) {
    if (this.refund == null) {
      this.refund = new HashMap<>();
    }
    this.refund.put(key, refundItem);
    return this;
  }

  /**
   * Account refund made for this process, map of currency and amount in cents
   * @return refund
   */
  @Nullable
  public Map<String, Long> getRefund() {
    return refund;
  }

  public void setRefund(@Nullable Map<String, Long> refund) {
    this.refund = refund;
  }


  public ProcessInfo command(Object command) {
    this.command = command;
    return this;
  }

  /**
   * The content of the command used to start the process, its shape depends on the commandType
   * @return command
   */
  public Object getCommand() {
    return command;
  }

  public void setCommand(Object command) {
    this.command = command;
  }


  public ProcessInfo id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * The process ID
   * @return id
   */
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }


  public ProcessInfo user(String user) {
    this.user = user;
    return this;
  }

  /**
   * The user that initiated the process, formatted as <code>{customerHandle}/{loginName}</code>
   * @return user
   */
  public String getUser() {
    return user;
  }

  public void setUser(String user) {
    this.user = user;
  }


  public ProcessInfo customer(String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer the process belongs to
   * @return customer
   */
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(String customer) {
    this.customer = customer;
  }


  public ProcessInfo status(ProcessStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Status of the process
   * @return status
   */
  public ProcessStatus getStatus() {
    return status;
  }

  public void setStatus(ProcessStatus status) {
    this.status = status;
  }


  public ProcessInfo createdDate(OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the process was created
   * @return createdDate
   */
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public ProcessInfo updatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
    return this;
  }

  /**
   * The date the process was last updated
   * @return updatedDate
   */
  @Nullable
  public OffsetDateTime getUpdatedDate() {
    return updatedDate;
  }

  public void setUpdatedDate(@Nullable OffsetDateTime updatedDate) {
    this.updatedDate = updatedDate;
  }


  public ProcessInfo startedDate(@Nullable OffsetDateTime startedDate) {
    this.startedDate = startedDate;
    return this;
  }

  /**
   * The date the process was started
   * @return startedDate
   */
  @Nullable
  public OffsetDateTime getStartedDate() {
    return startedDate;
  }

  public void setStartedDate(@Nullable OffsetDateTime startedDate) {
    this.startedDate = startedDate;
  }


  public ProcessInfo type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The type of entity this process relates to, one of: <code>acme</code>, <code>billing</code>, <code>brand</code>, <code>brandTemplate</code>, <code>certificate</code>, <code>contact</code>, <code>contract</code>, <code>customer</code>, <code>dnstemplate</code>, <code>domain</code>, <code>host</code>, <code>notificationRule</code>, <code>notificationSchedule</code>, <code>process</code>, <code>registry-contact</code>, <code>role</code>, <code>sitelockAccount</code>, <code>sitelockSite</code>, <code>user</code>, <code>userrole</code>, <code>zone</code>
   * @return type
   */
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }


  public ProcessInfo identifier(@Nullable String identifier) {
    this.identifier = identifier;
    return this;
  }

  /**
   * The identifier of entity this process relates to (e.g. the domain name or contact handle)
   * @return identifier
   */
  @Nullable
  public String getIdentifier() {
    return identifier;
  }

  public void setIdentifier(@Nullable String identifier) {
    this.identifier = identifier;
  }


  public ProcessInfo action(String action) {
    this.action = action;
    return this;
  }

  /**
   * The action performed on the entity this process relates to, one of: <code>activate</code>, <code>addwebauthn</code>, <code>autoDelete</code>, <code>autoRenew</code>, <code>autoUpdate</code>, <code>bulkPushTransfer</code>, <code>charge</code>, <code>create</code>, <code>createapikey</code>, <code>createhmackey</code>, <code>createrecoverykeys</code>, <code>credit</code>, <code>deactivate</code>, <code>deactivatemfa</code>, <code>deactivatetotp</code>, <code>delete</code>, <code>deleteapikey</code>, <code>deletewebauthn</code>, <code>deposit</code>, <code>import</code>, <code>incomingInternalTransfer</code>, <code>incomingTransfer</code>, <code>keyRollover</code>, <code>minimumDepositAmount</code>, <code>negativeBalance</code>, <code>negativeBalanceReached</code>, <code>outgoingInternalTransfer</code>, <code>outgoingTransfer</code>, <code>pushTransfer</code>, <code>refund</code>, <code>reissue</code>, <code>renew</code>, <code>request</code>, <code>resetPassword</code>, <code>restore</code>, <code>revoke</code>, <code>setuptotp</code>, <code>sign</code>, <code>split</code>, <code>sync</code>, <code>update</code>, <code>validate</code>, <code>watermarks</code>
   * @return action
   */
  public String getAction() {
    return action;
  }

  public void setAction(String action) {
    this.action = action;
  }


  public ProcessInfo resumeTypes(@Nullable Set<ResumeType> resumeTypes) {
    this.resumeTypes = resumeTypes;
    return this;
  }

  public ProcessInfo addResumeTypesItem(ResumeType resumeTypesItem) {
    if (this.resumeTypes == null) {
      this.resumeTypes = new LinkedHashSet<>();
    }
    this.resumeTypes.add(resumeTypesItem);
    return this;
  }

  /**
   * The possible resume types for the process
   * @return resumeTypes
   */
  @Nullable
  public Set<ResumeType> getResumeTypes() {
    return resumeTypes;
  }

  public void setResumeTypes(@Nullable Set<ResumeType> resumeTypes) {
    this.resumeTypes = resumeTypes;
  }


  public ProcessInfo billables(@Nullable Set<ProcessBillable> billables) {
    this.billables = billables;
    return this;
  }

  public ProcessInfo addBillablesItem(ProcessBillable billablesItem) {
    if (this.billables == null) {
      this.billables = new LinkedHashSet<>();
    }
    this.billables.add(billablesItem);
    return this;
  }

  /**
   * The products billed in this process
   * @return billables
   */
  @Nullable
  public Set<ProcessBillable> getBillables() {
    return billables;
  }

  public void setBillables(@Nullable Set<ProcessBillable> billables) {
    this.billables = billables;
  }


  public ProcessInfo error(@Nullable SrsError error) {
    this.error = error;
    return this;
  }

  /**
   * The content of the error returned by the process
   * @return error
   */
  @Nullable
  public SrsError getError() {
    return error;
  }

  public void setError(@Nullable SrsError error) {
    this.error = error;
  }


  public ProcessInfo statusDetail(@Nullable String statusDetail) {
    this.statusDetail = statusDetail;
    return this;
  }

  /**
   * Status detail of the process, a more detailed explanation why a process is in current status
   * @return statusDetail
   */
  @Nullable
  public String getStatusDetail() {
    return statusDetail;
  }

  public void setStatusDetail(@Nullable String statusDetail) {
    this.statusDetail = statusDetail;
  }


  public ProcessInfo commandType(String commandType) {
    this.commandType = commandType;
    return this;
  }

  /**
   * The type of the command used to start the process, which determines the shape of the command
   * @return commandType
   */
  public String getCommandType() {
    return commandType;
  }

  public void setCommandType(String commandType) {
    this.commandType = commandType;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ProcessInfo processInfo = (ProcessInfo) o;
    return Objects.equals(this.reservation, processInfo.reservation) &&
        Objects.equals(this.transaction, processInfo.transaction) &&
        Objects.equals(this.refund, processInfo.refund) &&
        Objects.equals(this.command, processInfo.command) &&
        Objects.equals(this.id, processInfo.id) &&
        Objects.equals(this.user, processInfo.user) &&
        Objects.equals(this.customer, processInfo.customer) &&
        Objects.equals(this.status, processInfo.status) &&
        Objects.equals(this.createdDate, processInfo.createdDate) &&
        Objects.equals(this.updatedDate, processInfo.updatedDate) &&
        Objects.equals(this.startedDate, processInfo.startedDate) &&
        Objects.equals(this.type, processInfo.type) &&
        Objects.equals(this.identifier, processInfo.identifier) &&
        Objects.equals(this.action, processInfo.action) &&
        Objects.equals(this.resumeTypes, processInfo.resumeTypes) &&
        Objects.equals(this.billables, processInfo.billables) &&
        Objects.equals(this.error, processInfo.error) &&
        Objects.equals(this.statusDetail, processInfo.statusDetail) &&
        Objects.equals(this.commandType, processInfo.commandType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reservation, transaction, refund, command, id, user, customer, status, createdDate, updatedDate, startedDate, type, identifier, action, resumeTypes, billables, error, statusDetail, commandType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ProcessInfo {\n");
    sb.append("    reservation: ").append(toIndentedString(reservation)).append("\n");
    sb.append("    transaction: ").append(toIndentedString(transaction)).append("\n");
    sb.append("    refund: ").append(toIndentedString(refund)).append("\n");
    sb.append("    command: ").append(toIndentedString(command)).append("\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    user: ").append(toIndentedString(user)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
    sb.append("    updatedDate: ").append(toIndentedString(updatedDate)).append("\n");
    sb.append("    startedDate: ").append(toIndentedString(startedDate)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    identifier: ").append(toIndentedString(identifier)).append("\n");
    sb.append("    action: ").append(toIndentedString(action)).append("\n");
    sb.append("    resumeTypes: ").append(toIndentedString(resumeTypes)).append("\n");
    sb.append("    billables: ").append(toIndentedString(billables)).append("\n");
    sb.append("    error: ").append(toIndentedString(error)).append("\n");
    sb.append("    statusDetail: ").append(toIndentedString(statusDetail)).append("\n");
    sb.append("    commandType: ").append(toIndentedString(commandType)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("reservation", "transaction", "refund", "command", "id", "user", "customer", "status", "createdDate", "updatedDate", "startedDate", "type", "identifier", "action", "resumeTypes", "billables", "error", "statusDetail", "commandType"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("command", "id", "user", "customer", "status", "createdDate", "type", "action", "commandType"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to ProcessInfo
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!ProcessInfo.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in ProcessInfo is not found in the empty JSON string", ProcessInfo.openapiRequiredFields.toString()));
        }
      }

      // a value mapped to this class itself ("Notification" on Notification) has
      // nothing more to check here - dispatching it to this method again recursed until the
      // stack ran out - and an absent or unknown value reads as this class (see
      // JSON.getClassByDiscriminator), so it is not refused here either
      JsonElement discriminator = jsonElement.getAsJsonObject().get("commandType");
      String discriminatorValue = discriminator == null || !discriminator.isJsonPrimitive() ? "" : discriminator.getAsString();
      switch (discriminatorValue) {
        case "ActivateCustomerCommand":
          if (ActivateCustomerProcess.class != (Class<?>) ProcessInfo.class) {
            ActivateCustomerProcess.validateJsonElement(jsonElement);
          }
          break;
        case "ActivateUserCommand":
          if (ActivateUserProcess.class != (Class<?>) ProcessInfo.class) {
            ActivateUserProcess.validateJsonElement(jsonElement);
          }
          break;
        case "AddContactRegistryPropertiesCommand":
          if (AddContactRegistryPropertiesProcess.class != (Class<?>) ProcessInfo.class) {
            AddContactRegistryPropertiesProcess.validateJsonElement(jsonElement);
          }
          break;
        case "AddWebAuthnCommand":
          if (AddWebAuthnProcess.class != (Class<?>) ProcessInfo.class) {
            AddWebAuthnProcess.validateJsonElement(jsonElement);
          }
          break;
        case "AllotMarketingCreditCommand":
          if (AllotMarketingCreditProcess.class != (Class<?>) ProcessInfo.class) {
            AllotMarketingCreditProcess.validateJsonElement(jsonElement);
          }
          break;
        case "AutoDeleteDomainCommand":
          if (AutoDeleteDomainProcess.class != (Class<?>) ProcessInfo.class) {
            AutoDeleteDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "AutoRenewDomainCommand":
          if (AutoRenewDomainProcess.class != (Class<?>) ProcessInfo.class) {
            AutoRenewDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "AutoUpdateDomainCommand":
          if (AutoUpdateDomainProcess.class != (Class<?>) ProcessInfo.class) {
            AutoUpdateDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "BulkPushTransferCommand":
          if (BulkPushTransferProcess.class != (Class<?>) ProcessInfo.class) {
            BulkPushTransferProcess.validateJsonElement(jsonElement);
          }
          break;
        case "ChargeCustomerCommand":
          if (ChargeCustomerProcess.class != (Class<?>) ProcessInfo.class) {
            ChargeCustomerProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateACMESubscriptionCommand":
          if (CreateACMESubscriptionProcess.class != (Class<?>) ProcessInfo.class) {
            CreateACMESubscriptionProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateApiKeyCommand":
          if (CreateApiKeyProcess.class != (Class<?>) ProcessInfo.class) {
            CreateApiKeyProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateBrandCommand":
          if (CreateBrandProcess.class != (Class<?>) ProcessInfo.class) {
            CreateBrandProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateContactCommand":
          if (CreateContactProcess.class != (Class<?>) ProcessInfo.class) {
            CreateContactProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateCustomerCommand":
          if (CreateCustomerProcess.class != (Class<?>) ProcessInfo.class) {
            CreateCustomerProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateDepositCommand":
          if (CreateDepositProcess.class != (Class<?>) ProcessInfo.class) {
            CreateDepositProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateDomainCommand":
          if (CreateDomainProcess.class != (Class<?>) ProcessInfo.class) {
            CreateDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateHmacKeyCommand":
          if (CreateHmacKeyProcess.class != (Class<?>) ProcessInfo.class) {
            CreateHmacKeyProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateHostCommand":
          if (CreateHostProcess.class != (Class<?>) ProcessInfo.class) {
            CreateHostProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateNotificationRuleCommand":
          if (CreateNotificationRuleProcess.class != (Class<?>) ProcessInfo.class) {
            CreateNotificationRuleProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateNotificationScheduleCommand":
          if (CreateNotificationScheduleProcess.class != (Class<?>) ProcessInfo.class) {
            CreateNotificationScheduleProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateRecoveryKeysCommand":
          if (CreateRecoveryKeysProcess.class != (Class<?>) ProcessInfo.class) {
            CreateRecoveryKeysProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateSiteLockAccountCommand":
          if (CreateSiteLockAccountProcess.class != (Class<?>) ProcessInfo.class) {
            CreateSiteLockAccountProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateSiteLockSiteCommand":
          if (CreateSiteLockSiteProcess.class != (Class<?>) ProcessInfo.class) {
            CreateSiteLockSiteProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateTemplateCommand":
          if (CreateTemplateProcess.class != (Class<?>) ProcessInfo.class) {
            CreateTemplateProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateUserCommand":
          if (CreateUserProcess.class != (Class<?>) ProcessInfo.class) {
            CreateUserProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateUserRoleCommand":
          if (CreateUserRoleProcess.class != (Class<?>) ProcessInfo.class) {
            CreateUserRoleProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreateZoneCommand":
          if (CreateZoneProcess.class != (Class<?>) ProcessInfo.class) {
            CreateZoneProcess.validateJsonElement(jsonElement);
          }
          break;
        case "CreditPaymentCommand":
          if (CreditPaymentProcess.class != (Class<?>) ProcessInfo.class) {
            CreditPaymentProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeactivateCustomerCommand":
          if (DeactivateCustomerProcess.class != (Class<?>) ProcessInfo.class) {
            DeactivateCustomerProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeactivateMFACommand":
          if (DeactivateMFAProcess.class != (Class<?>) ProcessInfo.class) {
            DeactivateMFAProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeactivateTOTPCommand":
          if (DeactivateTOTPProcess.class != (Class<?>) ProcessInfo.class) {
            DeactivateTOTPProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeactivateUserCommand":
          if (DeactivateUserProcess.class != (Class<?>) ProcessInfo.class) {
            DeactivateUserProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteACMESubscriptionCommand":
          if (DeleteACMESubscriptionProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteACMESubscriptionProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteApiKeyCommand":
          if (DeleteApiKeyProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteApiKeyProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteBrandCommand":
          if (DeleteBrandProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteBrandProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteContactCommand":
          if (DeleteContactProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteContactProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteContactRegistryAccountCommand":
          if (DeleteContactRegistryAccountProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteContactRegistryAccountProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteDomainCommand":
          if (DeleteDomainProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteHostCommand":
          if (DeleteHostProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteHostProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteNotificationRuleCommand":
          if (DeleteNotificationRuleProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteNotificationRuleProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteNotificationScheduleCommand":
          if (DeleteNotificationScheduleProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteNotificationScheduleProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteSiteLockAccountCommand":
          if (DeleteSiteLockAccountProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteSiteLockAccountProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteSiteLockSiteCommand":
          if (DeleteSiteLockSiteProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteSiteLockSiteProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteTemplateCommand":
          if (DeleteTemplateProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteTemplateProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteUserRoleCommand":
          if (DeleteUserRoleProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteUserRoleProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteWebAuthnCommand":
          if (DeleteWebAuthnProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteWebAuthnProcess.validateJsonElement(jsonElement);
          }
          break;
        case "DeleteZoneCommand":
          if (DeleteZoneProcess.class != (Class<?>) ProcessInfo.class) {
            DeleteZoneProcess.validateJsonElement(jsonElement);
          }
          break;
        case "ImportCertificateCommand":
          if (ImportCertificateProcess.class != (Class<?>) ProcessInfo.class) {
            ImportCertificateProcess.validateJsonElement(jsonElement);
          }
          break;
        case "IncomingTransferDomainCommand":
          if (IncomingTransferDomainProcess.class != (Class<?>) ProcessInfo.class) {
            IncomingTransferDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "InternalOutgoingTransferDomainCommand":
          if (InternalOutgoingTransferDomainProcess.class != (Class<?>) ProcessInfo.class) {
            InternalOutgoingTransferDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "InternalTransferDomainCommand":
          if (InternalTransferDomainProcess.class != (Class<?>) ProcessInfo.class) {
            InternalTransferDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "KeyRolloverZoneCommand":
          if (KeyRolloverZoneProcess.class != (Class<?>) ProcessInfo.class) {
            KeyRolloverZoneProcess.validateJsonElement(jsonElement);
          }
          break;
        case "NegativeBalanceReachedCommand":
          if (NegativeBalanceReachedProcess.class != (Class<?>) ProcessInfo.class) {
            NegativeBalanceReachedProcess.validateJsonElement(jsonElement);
          }
          break;
        case "OutgoingTransferDomainCommand":
          if (OutgoingTransferDomainProcess.class != (Class<?>) ProcessInfo.class) {
            OutgoingTransferDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "PushTransferDomainCommand":
          if (PushTransferDomainProcess.class != (Class<?>) ProcessInfo.class) {
            PushTransferDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "ReissueCertificateCommand":
          if (ReissueCertificateProcess.class != (Class<?>) ProcessInfo.class) {
            ReissueCertificateProcess.validateJsonElement(jsonElement);
          }
          break;
        case "RenewACMESubscriptionCommand":
          if (RenewACMESubscriptionProcess.class != (Class<?>) ProcessInfo.class) {
            RenewACMESubscriptionProcess.validateJsonElement(jsonElement);
          }
          break;
        case "RenewCertificateCommand":
          if (RenewCertificateProcess.class != (Class<?>) ProcessInfo.class) {
            RenewCertificateProcess.validateJsonElement(jsonElement);
          }
          break;
        case "RenewDomainCommand":
          if (RenewDomainProcess.class != (Class<?>) ProcessInfo.class) {
            RenewDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "RenewSiteLockSiteCommand":
          if (RenewSiteLockSiteProcess.class != (Class<?>) ProcessInfo.class) {
            RenewSiteLockSiteProcess.validateJsonElement(jsonElement);
          }
          break;
        case "RequestCertificateCommand":
          if (RequestCertificateProcess.class != (Class<?>) ProcessInfo.class) {
            RequestCertificateProcess.validateJsonElement(jsonElement);
          }
          break;
        case "ResetSiteLockAccountPasswordCommand":
          if (ResetSiteLockAccountPasswordProcess.class != (Class<?>) ProcessInfo.class) {
            ResetSiteLockAccountPasswordProcess.validateJsonElement(jsonElement);
          }
          break;
        case "ResetUserPasswordCommand":
          if (ResetUserPasswordProcess.class != (Class<?>) ProcessInfo.class) {
            ResetUserPasswordProcess.validateJsonElement(jsonElement);
          }
          break;
        case "RestoreDomainCommand":
          if (RestoreDomainProcess.class != (Class<?>) ProcessInfo.class) {
            RestoreDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "RevokeCertificateCommand":
          if (RevokeCertificateProcess.class != (Class<?>) ProcessInfo.class) {
            RevokeCertificateProcess.validateJsonElement(jsonElement);
          }
          break;
        case "RevokeCustomerCommand":
          if (RevokeCustomerProcess.class != (Class<?>) ProcessInfo.class) {
            RevokeCustomerProcess.validateJsonElement(jsonElement);
          }
          break;
        case "SetCustomerMinimumDepositAmountCommand":
          if (SetCustomerMinimumDepositAmountProcess.class != (Class<?>) ProcessInfo.class) {
            SetCustomerMinimumDepositAmountProcess.validateJsonElement(jsonElement);
          }
          break;
        case "SetCustomerWatermarksCommand":
          if (SetCustomerWatermarksProcess.class != (Class<?>) ProcessInfo.class) {
            SetCustomerWatermarksProcess.validateJsonElement(jsonElement);
          }
          break;
        case "SetNegativeBalanceCommand":
          if (SetNegativeBalanceProcess.class != (Class<?>) ProcessInfo.class) {
            SetNegativeBalanceProcess.validateJsonElement(jsonElement);
          }
          break;
        case "SetupTOTPCommand":
          if (SetupTOTPProcess.class != (Class<?>) ProcessInfo.class) {
            SetupTOTPProcess.validateJsonElement(jsonElement);
          }
          break;
        case "SignCustomerContractCommand":
          if (SignCustomerContractProcess.class != (Class<?>) ProcessInfo.class) {
            SignCustomerContractProcess.validateJsonElement(jsonElement);
          }
          break;
        case "SplitContactCommand":
          if (SplitContactProcess.class != (Class<?>) ProcessInfo.class) {
            SplitContactProcess.validateJsonElement(jsonElement);
          }
          break;
        case "SyncContactCommand":
          if (SyncContactProcess.class != (Class<?>) ProcessInfo.class) {
            SyncContactProcess.validateJsonElement(jsonElement);
          }
          break;
        case "SyncDomainCommand":
          if (SyncDomainProcess.class != (Class<?>) ProcessInfo.class) {
            SyncDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "SyncHostCommand":
          if (SyncHostProcess.class != (Class<?>) ProcessInfo.class) {
            SyncHostProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateACMESubscriptionCommand":
          if (UpdateACMESubscriptionProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateACMESubscriptionProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateBrandCommand":
          if (UpdateBrandProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateBrandProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateBrandTemplateCommand":
          if (UpdateBrandTemplateProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateBrandTemplateProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateContactCommand":
          if (UpdateContactProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateContactProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateContactRegistryPropertiesCommand":
          if (UpdateContactRegistryPropertiesProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateContactRegistryPropertiesProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateCustomerCommand":
          if (UpdateCustomerProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateCustomerProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateDomainCommand":
          if (UpdateDomainProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateDomainProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateHostCommand":
          if (UpdateHostProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateHostProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateNotificationRuleCommand":
          if (UpdateNotificationRuleProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateNotificationRuleProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateNotificationScheduleCommand":
          if (UpdateNotificationScheduleProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateNotificationScheduleProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdatePrivacyContactCommand":
          if (UpdatePrivacyContactProcess.class != (Class<?>) ProcessInfo.class) {
            UpdatePrivacyContactProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateSiteLockSiteCommand":
          if (UpdateSiteLockSiteProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateSiteLockSiteProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateTemplateCommand":
          if (UpdateTemplateProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateTemplateProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateUserCommand":
          if (UpdateUserProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateUserProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateUserRoleCommand":
          if (UpdateUserRoleProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateUserRoleProcess.validateJsonElement(jsonElement);
          }
          break;
        case "UpdateZoneCommand":
          if (UpdateZoneProcess.class != (Class<?>) ProcessInfo.class) {
            UpdateZoneProcess.validateJsonElement(jsonElement);
          }
          break;
        case "ValidateACMESubscriptionCommand":
          if (ValidateACMESubscriptionProcess.class != (Class<?>) ProcessInfo.class) {
            ValidateACMESubscriptionProcess.validateJsonElement(jsonElement);
          }
          break;
        case "ValidateContactCommand":
          if (ValidateContactProcess.class != (Class<?>) ProcessInfo.class) {
            ValidateContactProcess.validateJsonElement(jsonElement);
          }
          break;
        default:
          break;
      }
  }

}

