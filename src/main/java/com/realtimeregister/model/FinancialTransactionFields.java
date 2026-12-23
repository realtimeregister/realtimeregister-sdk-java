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
import java.io.IOException;
import java.util.Arrays;

/**
 * What a {@code fields} selection of {@code FinancialTransaction} can name, for the selection of an
 * operation answering with one and no other's. This is not a data model: it is never sent or
 * read as json.
 */
public final class FinancialTransactionFields {

  private FinancialTransactionFields() {
  }

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> id =
      new com.realtimeregister.Filter.Selected<>("id");

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> date =
      new com.realtimeregister.Filter.Selected<>("date");

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> amount =
      new com.realtimeregister.Filter.Selected<>("amount");

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> processId =
      new com.realtimeregister.Filter.Selected<>("processId");

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> currency =
      new com.realtimeregister.Filter.Selected<>("currency");

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> customer =
      new com.realtimeregister.Filter.Selected<>("customer");

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> processAction =
      new com.realtimeregister.Filter.Selected<>("processAction");

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> processType =
      new com.realtimeregister.Filter.Selected<>("processType");

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> processIdentifier =
      new com.realtimeregister.Filter.Selected<>("processIdentifier");

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> billables =
      new com.realtimeregister.Filter.Selected<>("billables");

  public static final com.realtimeregister.Filter.Selected<FinancialTransactionFields> chargesPerAccount =
      new com.realtimeregister.Filter.Selected<>("chargesPerAccount");

  /**
   * A name only known as text.
   */
  public static com.realtimeregister.Filter.Selected<FinancialTransactionFields> fromText(String text) {
    return new com.realtimeregister.Filter.Selected<>(text);
  }
}

