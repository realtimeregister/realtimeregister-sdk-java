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

/**
 * How {@code listFinancialTransactions} can be ordered: one value per field and direction it documents, for
 * that listing's {@code order} and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class FinancialTransactionOrder {

  private FinancialTransactionOrder() {
  }

  /**
   * By id, ascending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> id =
      new com.realtimeregister.Filter.Order<>("id");

  /**
   * By id, descending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> idDesc =
      new com.realtimeregister.Filter.Order<>("-id");

  /**
   * By date, ascending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> date =
      new com.realtimeregister.Filter.Order<>("date");

  /**
   * By date, descending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> dateDesc =
      new com.realtimeregister.Filter.Order<>("-date");

  /**
   * By amount, ascending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> amount =
      new com.realtimeregister.Filter.Order<>("amount");

  /**
   * By amount, descending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> amountDesc =
      new com.realtimeregister.Filter.Order<>("-amount");

  /**
   * By processId, ascending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> processId =
      new com.realtimeregister.Filter.Order<>("processId");

  /**
   * By processId, descending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> processIdDesc =
      new com.realtimeregister.Filter.Order<>("-processId");

  /**
   * By processType, ascending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> processType =
      new com.realtimeregister.Filter.Order<>("processType");

  /**
   * By processType, descending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> processTypeDesc =
      new com.realtimeregister.Filter.Order<>("-processType");

  /**
   * By processAction, ascending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> processAction =
      new com.realtimeregister.Filter.Order<>("processAction");

  /**
   * By processAction, descending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> processActionDesc =
      new com.realtimeregister.Filter.Order<>("-processAction");

  /**
   * By processIdentifier, ascending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> processIdentifier =
      new com.realtimeregister.Filter.Order<>("processIdentifier");

  /**
   * By processIdentifier, descending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> processIdentifierDesc =
      new com.realtimeregister.Filter.Order<>("-processIdentifier");

  /**
   * By currency, ascending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> currency =
      new com.realtimeregister.Filter.Order<>("currency");

  /**
   * By currency, descending.
   */
  public static final com.realtimeregister.Filter.Order<FinancialTransactionFilter> currencyDesc =
      new com.realtimeregister.Filter.Order<>("-currency");

  /**
   * A value only known as text: the field name, {@code -} before it for descending.
   */
  public static com.realtimeregister.Filter.Order<FinancialTransactionFilter> fromText(String text) {
    return new com.realtimeregister.Filter.Order<>(text);
  }
}

