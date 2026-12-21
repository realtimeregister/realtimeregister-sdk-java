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
import com.realtimeregister.model.TransactionBillable;
import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
 * A financial transaction
 */

public class FinancialTransaction {
  static final String SERIALIZED_NAME_ID = "id";
  @SerializedName(SERIALIZED_NAME_ID)
  private Long id;

  static final String SERIALIZED_NAME_DATE = "date";
  @SerializedName(SERIALIZED_NAME_DATE)
  private OffsetDateTime date;

  static final String SERIALIZED_NAME_AMOUNT = "amount";
  @SerializedName(SERIALIZED_NAME_AMOUNT)
  private Long amount;

  static final String SERIALIZED_NAME_PROCESS_ID = "processId";
  @SerializedName(SERIALIZED_NAME_PROCESS_ID)
  private Long processId;

  static final String SERIALIZED_NAME_CURRENCY = "currency";
  @SerializedName(SERIALIZED_NAME_CURRENCY)
  private String currency;

  static final String SERIALIZED_NAME_CUSTOMER = "customer";
  @SerializedName(SERIALIZED_NAME_CUSTOMER)
  private String customer;

  static final String SERIALIZED_NAME_PROCESS_ACTION = "processAction";
  @SerializedName(SERIALIZED_NAME_PROCESS_ACTION)
  @Nullable
  private String processAction;

  static final String SERIALIZED_NAME_PROCESS_TYPE = "processType";
  @SerializedName(SERIALIZED_NAME_PROCESS_TYPE)
  @Nullable
  private String processType;

  static final String SERIALIZED_NAME_PROCESS_IDENTIFIER = "processIdentifier";
  @SerializedName(SERIALIZED_NAME_PROCESS_IDENTIFIER)
  @Nullable
  private String processIdentifier;

  static final String SERIALIZED_NAME_BILLABLES = "billables";
  @SerializedName(SERIALIZED_NAME_BILLABLES)
  @Nullable
  private List<TransactionBillable> billables;

  static final String SERIALIZED_NAME_CHARGES_PER_ACCOUNT = "chargesPerAccount";
  @SerializedName(SERIALIZED_NAME_CHARGES_PER_ACCOUNT)
  @Nullable
  private Map<String, Long> chargesPerAccount;

  public FinancialTransaction() {
  }

  public FinancialTransaction id(Long id) {
    this.id = id;
    return this;
  }

  /**
   * The transaction ID
   * @return id
   */
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }


  public FinancialTransaction date(OffsetDateTime date) {
    this.date = date;
    return this;
  }

  /**
   * The date the transaction was executed
   * @return date
   */
  public OffsetDateTime getDate() {
    return date;
  }

  public void setDate(OffsetDateTime date) {
    this.date = date;
  }


  public FinancialTransaction amount(Long amount) {
    this.amount = amount;
    return this;
  }

  /**
   * The value of the transaction, in cents
   * @return amount
   */
  public Long getAmount() {
    return amount;
  }

  public void setAmount(Long amount) {
    this.amount = amount;
  }


  public FinancialTransaction processId(Long processId) {
    this.processId = processId;
    return this;
  }

  /**
   * The process ID
   * @return processId
   */
  public Long getProcessId() {
    return processId;
  }

  public void setProcessId(Long processId) {
    this.processId = processId;
  }


  public FinancialTransaction currency(String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * The currency of the transaction
   * @return currency
   */
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
  }


  public FinancialTransaction customer(String customer) {
    this.customer = customer;
    return this;
  }

  /**
   * The customer the transaction belongs to
   * @return customer
   */
  public String getCustomer() {
    return customer;
  }

  public void setCustomer(String customer) {
    this.customer = customer;
  }


  public FinancialTransaction processAction(@Nullable String processAction) {
    this.processAction = processAction;
    return this;
  }

  /**
   * The action performed on the entity this process relates to (e.g. "create", "update", ...), left out when the process is not known, as for top-ups
   * @return processAction
   */
  @Nullable
  public String getProcessAction() {
    return processAction;
  }

  public void setProcessAction(@Nullable String processAction) {
    this.processAction = processAction;
  }


  public FinancialTransaction processType(@Nullable String processType) {
    this.processType = processType;
    return this;
  }

  /**
   * The type of entity this process relates to (e.g. "domain", "contact", ...), left out when the process is not known, as for top-ups
   * @return processType
   */
  @Nullable
  public String getProcessType() {
    return processType;
  }

  public void setProcessType(@Nullable String processType) {
    this.processType = processType;
  }


  public FinancialTransaction processIdentifier(@Nullable String processIdentifier) {
    this.processIdentifier = processIdentifier;
    return this;
  }

  /**
   * The identifier of entity this process relates to (e.g. the domain name or contact handle), left out when the process is not known, as for top-ups
   * @return processIdentifier
   */
  @Nullable
  public String getProcessIdentifier() {
    return processIdentifier;
  }

  public void setProcessIdentifier(@Nullable String processIdentifier) {
    this.processIdentifier = processIdentifier;
  }


  public FinancialTransaction billables(@Nullable List<TransactionBillable> billables) {
    this.billables = billables;
    return this;
  }

  public FinancialTransaction addBillablesItem(TransactionBillable billablesItem) {
    if (this.billables == null) {
      this.billables = new ArrayList<>();
    }
    this.billables.add(billablesItem);
    return this;
  }

  /**
   * The products billed in this transaction
   * @return billables
   */
  @Nullable
  public List<TransactionBillable> getBillables() {
    return billables;
  }

  public void setBillables(@Nullable List<TransactionBillable> billables) {
    this.billables = billables;
  }


  public FinancialTransaction chargesPerAccount(@Nullable Map<String, Long> chargesPerAccount) {
    this.chargesPerAccount = chargesPerAccount;
    return this;
  }

  public FinancialTransaction putChargesPerAccountItem(String key, Long chargesPerAccountItem) {
    if (this.chargesPerAccount == null) {
      this.chargesPerAccount = new HashMap<>();
    }
    this.chargesPerAccount.put(key, chargesPerAccountItem);
    return this;
  }

  /**
   * Account charges made for this transaction, map of currency and amount in cents
   * @return chargesPerAccount
   */
  @Nullable
  public Map<String, Long> getChargesPerAccount() {
    return chargesPerAccount;
  }

  public void setChargesPerAccount(@Nullable Map<String, Long> chargesPerAccount) {
    this.chargesPerAccount = chargesPerAccount;
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    FinancialTransaction financialTransaction = (FinancialTransaction) o;
    return Objects.equals(this.id, financialTransaction.id) &&
        Objects.equals(this.date, financialTransaction.date) &&
        Objects.equals(this.amount, financialTransaction.amount) &&
        Objects.equals(this.processId, financialTransaction.processId) &&
        Objects.equals(this.currency, financialTransaction.currency) &&
        Objects.equals(this.customer, financialTransaction.customer) &&
        Objects.equals(this.processAction, financialTransaction.processAction) &&
        Objects.equals(this.processType, financialTransaction.processType) &&
        Objects.equals(this.processIdentifier, financialTransaction.processIdentifier) &&
        Objects.equals(this.billables, financialTransaction.billables) &&
        Objects.equals(this.chargesPerAccount, financialTransaction.chargesPerAccount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, date, amount, processId, currency, customer, processAction, processType, processIdentifier, billables, chargesPerAccount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class FinancialTransaction {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    date: ").append(toIndentedString(date)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    processId: ").append(toIndentedString(processId)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("    customer: ").append(toIndentedString(customer)).append("\n");
    sb.append("    processAction: ").append(toIndentedString(processAction)).append("\n");
    sb.append("    processType: ").append(toIndentedString(processType)).append("\n");
    sb.append("    processIdentifier: ").append(toIndentedString(processIdentifier)).append("\n");
    sb.append("    billables: ").append(toIndentedString(billables)).append("\n");
    sb.append("    chargesPerAccount: ").append(toIndentedString(chargesPerAccount)).append("\n");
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
    openapiFields = new HashSet<String>(Arrays.asList("id", "date", "amount", "processId", "currency", "customer", "processAction", "processType", "processIdentifier", "billables", "chargesPerAccount"));

    // a set of required properties/fields (JSON key names)
    openapiRequiredFields = new HashSet<String>(Arrays.asList("id", "date", "amount", "processId", "currency", "customer"));
  }

  /**
   * Validates the JSON Element and throws an exception if issues found
   *
   * @param jsonElement JSON Element
   * @throws IOException if the JSON Element is invalid with respect to FinancialTransaction
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!FinancialTransaction.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in FinancialTransaction is not found in the empty JSON string", FinancialTransaction.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : FinancialTransaction.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
        JsonObject jsonObj = jsonElement.getAsJsonObject();
      if (!jsonObj.get("currency").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `currency` to be a primitive type in the JSON string but got `%s`", jsonObj.get("currency").toString()));
      }
      if (!jsonObj.get("customer").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `customer` to be a primitive type in the JSON string but got `%s`", jsonObj.get("customer").toString()));
      }
      if ((jsonObj.get("processAction") != null && !jsonObj.get("processAction").isJsonNull()) && !jsonObj.get("processAction").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `processAction` to be a primitive type in the JSON string but got `%s`", jsonObj.get("processAction").toString()));
      }
      if ((jsonObj.get("processType") != null && !jsonObj.get("processType").isJsonNull()) && !jsonObj.get("processType").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `processType` to be a primitive type in the JSON string but got `%s`", jsonObj.get("processType").toString()));
      }
      if ((jsonObj.get("processIdentifier") != null && !jsonObj.get("processIdentifier").isJsonNull()) && !jsonObj.get("processIdentifier").isJsonPrimitive()) {
        throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "Expected the field `processIdentifier` to be a primitive type in the JSON string but got `%s`", jsonObj.get("processIdentifier").toString()));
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
            TransactionBillable.validateJsonElement(jsonArraybillables.get(i));
          };
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!FinancialTransaction.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'FinancialTransaction' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<FinancialTransaction> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(FinancialTransaction.class));

       return (TypeAdapter<T>) new TypeAdapter<FinancialTransaction>() {
           @Override
           public void write(JsonWriter out, FinancialTransaction value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public FinancialTransaction read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

