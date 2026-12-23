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
 * A process <p>The shape a <code>fields</code> selection answers with: ProcessInfo with every property optional. Only the guarantee differs - the properties, their types and their documentation are the same. Ask without <code>fields</code> to get a full ProcessInfo and its guarantees back.
 */

public class SparseProcessInfo {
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
  @Nullable
  private Object command;

  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  @Nullable
  private Long id;

  static final String SERIALIZED_NAME_USER = "user";
  @SerializedName(SERIALIZED_NAME_USER)
  @Nullable
  private String user;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  @Nullable
  private String customer;

  static final String SERIALIZED_NAME_STATUS = "status";
  @SerializedName(SERIALIZED_NAME_STATUS)
  @Nullable
  private ProcessStatus status;

  static final String SERIALIZED_NAME_CREATED_DATE = "createdDate";
  @SerializedName(SERIALIZED_NAME_CREATED_DATE)
  @Nullable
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
  @Nullable
  private String type;

  static final String SERIALIZED_NAME_IDENTIFIER = "identifier";
  @SerializedName(SERIALIZED_NAME_IDENTIFIER)
  @Nullable
  private String identifier;

  static final String SERIALIZED_NAME_ACTION = "action";
  @SerializedName(SERIALIZED_NAME_ACTION)
  @Nullable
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
  @Nullable
  private String commandType;

  public SparseProcessInfo() {
  }

  public SparseProcessInfo reservation(@Nullable Map<String, Long> reservation) {
    this.reservation = reservation;
    return this;
  }

  public SparseProcessInfo putReservationItem(String key, Long reservationItem) {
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


  public SparseProcessInfo transaction(@Nullable Map<String, Long> transaction) {
    this.transaction = transaction;
    return this;
  }

  public SparseProcessInfo putTransactionItem(String key, Long transactionItem) {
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


  public SparseProcessInfo refund(@Nullable Map<String, Long> refund) {
    this.refund = refund;
    return this;
  }

  public SparseProcessInfo putRefundItem(String key, Long refundItem) {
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


  public SparseProcessInfo command(@Nullable Object command) {
    this.command = command;
    return this;
  }

  /**
   * The content of the command used to start the process, its shape depends on the commandType
   * @return command
   */
  @Nullable
  public Object getCommand() {
    return command;
  }

  public void setCommand(@Nullable Object command) {
    this.command = command;
  }


  public SparseProcessInfo id(@Nullable Long id) {
    this.id = id;
    return this;
  }

  /**
   * The process ID
   * @return id
   */
  @Nullable
  public Long getId() {
    return id;
  }

  public void setId(@Nullable Long id) {
    this.id = id;
  }


  public SparseProcessInfo user(@Nullable String user) {
    this.user = user;
    return this;
  }

  /**
   * The user that initiated the process, formatted as <code>{customerHandle}/{loginName}</code>
   * @return user
   */
  @Nullable
  public String getUser() {
    return user;
  }

  public void setUser(@Nullable String user) {
    this.user = user;
  }


  public SparseProcessInfo customer(@Nullable String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer the process belongs to
   * @return customer
   */
  @Nullable
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(@Nullable String customer) {
    this.customer = customer;
  }


  public SparseProcessInfo status(@Nullable ProcessStatus status) {
    this.status = status;
    return this;
  }

  /**
   * Status of the process
   * @return status
   */
  @Nullable
  public ProcessStatus getStatus() {
    return status;
  }

  public void setStatus(@Nullable ProcessStatus status) {
    this.status = status;
  }


  public SparseProcessInfo createdDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
    return this;
  }

  /**
   * The date the process was created
   * @return createdDate
   */
  @Nullable
  public OffsetDateTime getCreatedDate() {
    return createdDate;
  }

  public void setCreatedDate(@Nullable OffsetDateTime createdDate) {
    this.createdDate = createdDate;
  }


  public SparseProcessInfo updatedDate(@Nullable OffsetDateTime updatedDate) {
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


  public SparseProcessInfo startedDate(@Nullable OffsetDateTime startedDate) {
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


  public SparseProcessInfo type(@Nullable String type) {
    this.type = type;
    return this;
  }

  /**
   * The type of entity this process relates to, one of: <code>acme</code>, <code>billing</code>, <code>brand</code>, <code>brandTemplate</code>, <code>certificate</code>, <code>contact</code>, <code>contract</code>, <code>customer</code>, <code>dnstemplate</code>, <code>domain</code>, <code>host</code>, <code>notificationRule</code>, <code>notificationSchedule</code>, <code>process</code>, <code>registry-contact</code>, <code>role</code>, <code>sitelockAccount</code>, <code>sitelockSite</code>, <code>user</code>, <code>userrole</code>, <code>zone</code>
   * @return type
   */
  @Nullable
  public String getType() {
    return type;
  }

  public void setType(@Nullable String type) {
    this.type = type;
  }


  public SparseProcessInfo identifier(@Nullable String identifier) {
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


  public SparseProcessInfo action(@Nullable String action) {
    this.action = action;
    return this;
  }

  /**
   * The action performed on the entity this process relates to, one of: <code>activate</code>, <code>addwebauthn</code>, <code>autoDelete</code>, <code>autoRenew</code>, <code>autoUpdate</code>, <code>bulkPushTransfer</code>, <code>charge</code>, <code>create</code>, <code>createapikey</code>, <code>createhmackey</code>, <code>createrecoverykeys</code>, <code>credit</code>, <code>deactivate</code>, <code>deactivatemfa</code>, <code>deactivatetotp</code>, <code>delete</code>, <code>deleteapikey</code>, <code>deletewebauthn</code>, <code>deposit</code>, <code>import</code>, <code>incomingInternalTransfer</code>, <code>incomingTransfer</code>, <code>keyRollover</code>, <code>minimumDepositAmount</code>, <code>negativeBalance</code>, <code>negativeBalanceReached</code>, <code>outgoingInternalTransfer</code>, <code>outgoingTransfer</code>, <code>pushTransfer</code>, <code>refund</code>, <code>reissue</code>, <code>renew</code>, <code>request</code>, <code>resetPassword</code>, <code>restore</code>, <code>revoke</code>, <code>setuptotp</code>, <code>sign</code>, <code>split</code>, <code>sync</code>, <code>update</code>, <code>validate</code>, <code>watermarks</code>
   * @return action
   */
  @Nullable
  public String getAction() {
    return action;
  }

  public void setAction(@Nullable String action) {
    this.action = action;
  }


  public SparseProcessInfo resumeTypes(@Nullable Set<ResumeType> resumeTypes) {
    this.resumeTypes = resumeTypes;
    return this;
  }

  public SparseProcessInfo addResumeTypesItem(ResumeType resumeTypesItem) {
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


  public SparseProcessInfo billables(@Nullable Set<ProcessBillable> billables) {
    this.billables = billables;
    return this;
  }

  public SparseProcessInfo addBillablesItem(ProcessBillable billablesItem) {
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


  public SparseProcessInfo error(@Nullable SrsError error) {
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


  public SparseProcessInfo statusDetail(@Nullable String statusDetail) {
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


  public SparseProcessInfo commandType(@Nullable String commandType) {
    this.commandType = commandType;
    return this;
  }

  /**
   * The type of the command used to start the process, which determines the shape of the command
   * @return commandType
   */
  @Nullable
  public String getCommandType() {
    return commandType;
  }

  public void setCommandType(@Nullable String commandType) {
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
    SparseProcessInfo sparseProcessInfo = (SparseProcessInfo) o;
    return Objects.equals(this.reservation, sparseProcessInfo.reservation) &&
        Objects.equals(this.transaction, sparseProcessInfo.transaction) &&
        Objects.equals(this.refund, sparseProcessInfo.refund) &&
        Objects.equals(this.command, sparseProcessInfo.command) &&
        Objects.equals(this.id, sparseProcessInfo.id) &&
        Objects.equals(this.user, sparseProcessInfo.user) &&
        Objects.equals(this.customer, sparseProcessInfo.customer) &&
        Objects.equals(this.status, sparseProcessInfo.status) &&
        Objects.equals(this.createdDate, sparseProcessInfo.createdDate) &&
        Objects.equals(this.updatedDate, sparseProcessInfo.updatedDate) &&
        Objects.equals(this.startedDate, sparseProcessInfo.startedDate) &&
        Objects.equals(this.type, sparseProcessInfo.type) &&
        Objects.equals(this.identifier, sparseProcessInfo.identifier) &&
        Objects.equals(this.action, sparseProcessInfo.action) &&
        Objects.equals(this.resumeTypes, sparseProcessInfo.resumeTypes) &&
        Objects.equals(this.billables, sparseProcessInfo.billables) &&
        Objects.equals(this.error, sparseProcessInfo.error) &&
        Objects.equals(this.statusDetail, sparseProcessInfo.statusDetail) &&
        Objects.equals(this.commandType, sparseProcessInfo.commandType);
  }

  @Override
  public int hashCode() {
    return Objects.hash(reservation, transaction, refund, command, id, user, customer, status, createdDate, updatedDate, startedDate, type, identifier, action, resumeTypes, billables, error, statusDetail, commandType);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SparseProcessInfo {\n");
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
    openapiRequiredFields = new HashSet<String>(0);
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to SparseProcessInfo
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!SparseProcessInfo.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in SparseProcessInfo is not found in the empty JSON string", SparseProcessInfo.openapiRequiredFields.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if ((jsonObj.get("user") != null && !jsonObj.get("user").isJsonNull()) && !jsonObj.get("user").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `user` to be a primitive type in the JSON string but got `%s`", jsonObj.get("user").toString()));
      }
      if ((jsonObj.get("customer") != null && !jsonObj.get("customer").isJsonNull()) && !jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      // validate the optional field `status`
      if (jsonObj.get("status") != null && !jsonObj.get("status").isJsonNull()) {
        ProcessStatus.validateJsonElement(jsonObj.get("status"));
      }
      if ((jsonObj.get("type") != null && !jsonObj.get("type").isJsonNull()) && !jsonObj.get("type").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `type` to be a primitive type in the JSON string but got `%s`", jsonObj.get("type").toString()));
      }
      if ((jsonObj.get("identifier") != null && !jsonObj.get("identifier").isJsonNull()) && !jsonObj.get("identifier").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `identifier` to be a primitive type in the JSON string but got `%s`", jsonObj.get("identifier").toString()));
      }
      if ((jsonObj.get("action") != null && !jsonObj.get("action").isJsonNull()) && !jsonObj.get("action").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `action` to be a primitive type in the JSON string but got `%s`", jsonObj.get("action").toString()));
      }
      // ensure the optional json data is an array if present
      if (jsonObj.get("resumeTypes") != null && !jsonObj.get("resumeTypes").isJsonNull() && !jsonObj.get("resumeTypes").isJsonArray()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `resumeTypes` to be an array in the JSON string but got `%s`", jsonObj.get("resumeTypes").toString()));
      }
      if (jsonObj.get("billables") != null && !jsonObj.get("billables").isJsonNull()) {
        JsonArray jsonArraybillables = jsonObj.getAsJsonArray("billables");
        if (jsonArraybillables != null) {
          // ensure the json data is an array
          if (!jsonObj.get("billables").isJsonArray()) {
            throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `billables` to be an array in the JSON string but got `%s`", jsonObj.get("billables").toString()));
          }

          // validate the optional field `billables` (array)
          for (int i = 0; i < jsonArraybillables.size(); i++) {
            ProcessBillable.validateJsonElement(jsonArraybillables.get(i));
          };
        }
      }
      // validate the optional field `error`
      if (jsonObj.get("error") != null && !jsonObj.get("error").isJsonNull()) {
        SrsError.validateJsonElement(jsonObj.get("error"));
      }
      if ((jsonObj.get("statusDetail") != null && !jsonObj.get("statusDetail").isJsonNull()) && !jsonObj.get("statusDetail").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `statusDetail` to be a primitive type in the JSON string but got `%s`", jsonObj.get("statusDetail").toString()));
      }
      if ((jsonObj.get("commandType") != null && !jsonObj.get("commandType").isJsonNull()) && !jsonObj.get("commandType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `commandType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("commandType").toString()));
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!SparseProcessInfo.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'SparseProcessInfo' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<SparseProcessInfo> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(SparseProcessInfo.class));

       return (TypeAdapter<T>) new TypeAdapter<SparseProcessInfo>() {
           @Override
           public void write(JsonWriter out, SparseProcessInfo value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public SparseProcessInfo read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

