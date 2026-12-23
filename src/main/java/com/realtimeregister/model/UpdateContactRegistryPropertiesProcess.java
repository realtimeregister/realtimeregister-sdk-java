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
import com.realtimeregister.model.ProcessInfo;
import com.realtimeregister.model.ProcessStatus;
import com.realtimeregister.model.ResumeType;
import com.realtimeregister.model.SrsError;
import com.realtimeregister.model.UpdateContactRegistryPropertiesCommand;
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
 * A process started with a UpdateContactRegistryPropertiesCommand
 */

public class UpdateContactRegistryPropertiesProcess extends ProcessInfo {
  static final String SERIALIZED_NAME_COMMAND = "command";
  // no field of its own - the parent's holds the value (see the getter below)

  public UpdateContactRegistryPropertiesProcess() {
  }

  public UpdateContactRegistryPropertiesProcess command(UpdateContactRegistryPropertiesCommand command) {
    super.setCommand(command);
    return this;
  }

  /**
   * Get command
   * @return command
   */
  // this class narrows the parent's property. A field of its own would be a second
  // field of the same json name, which gson refuses for the whole class; the parent's field
  // holds the value instead, read as this type (JSON.createGson registers the reader)
  @Override
  public UpdateContactRegistryPropertiesCommand getCommand() {
    return (UpdateContactRegistryPropertiesCommand) super.getCommand();
  }

  public void setCommand(UpdateContactRegistryPropertiesCommand command) {
    super.setCommand(command);
  }



  @Override
  public boolean equals(@Nullable Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    UpdateContactRegistryPropertiesProcess updateContactRegistryPropertiesProcess = (UpdateContactRegistryPropertiesProcess) o;
    return Objects.equals(this.getCommand(), updateContactRegistryPropertiesProcess.getCommand()) &&
        super.equals(o);
  }

  @Override
  public int hashCode() {
    return Objects.hash(getCommand(), super.hashCode());
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class UpdateContactRegistryPropertiesProcess {\n");
    sb.append("    ").append(toIndentedString(super.toString())).append("\n");
    sb.append("    command: ").append(toIndentedString(getCommand())).append("\n");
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
   * @throws IOException if the JSON Element is invalid with respect to UpdateContactRegistryPropertiesProcess
   */
  static void validateJsonElement(JsonElement jsonElement) throws IOException {
      if (jsonElement == null) {
        if (!UpdateContactRegistryPropertiesProcess.openapiRequiredFields.isEmpty()) { // has required fields but JSON element is null
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field(s) %s in UpdateContactRegistryPropertiesProcess is not found in the empty JSON string", UpdateContactRegistryPropertiesProcess.openapiRequiredFields.toString()));
        }
      }

      // check to make sure all required properties/fields are present in the JSON string
      for (String requiredField : UpdateContactRegistryPropertiesProcess.openapiRequiredFields) {
        if (jsonElement.getAsJsonObject().get(requiredField) == null) {
          throw new IllegalArgumentException(String.format(java.util.Locale.ROOT, "The required field `%s` is not found in the JSON string: %s", requiredField, jsonElement.toString()));
        }
      }
  }

  static class CustomTypeAdapterFactory implements TypeAdapterFactory {
    @SuppressWarnings("unchecked")
    @Override
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
       if (!UpdateContactRegistryPropertiesProcess.class.isAssignableFrom(type.getRawType())) {
         return null; // this class only serializes 'UpdateContactRegistryPropertiesProcess' and its subtypes
       }
       final TypeAdapter<JsonElement> elementAdapter = gson.getAdapter(JsonElement.class);
       final TypeAdapter<UpdateContactRegistryPropertiesProcess> thisAdapter
                        = gson.getDelegateAdapter(this, TypeToken.get(UpdateContactRegistryPropertiesProcess.class));

       return (TypeAdapter<T>) new TypeAdapter<UpdateContactRegistryPropertiesProcess>() {
           @Override
           public void write(JsonWriter out, UpdateContactRegistryPropertiesProcess value) throws IOException {
             JsonObject obj = thisAdapter.toJsonTree(value).getAsJsonObject();
             elementAdapter.write(out, obj);
           }

           @Override
           public UpdateContactRegistryPropertiesProcess read(JsonReader in) throws IOException {
             JsonElement jsonElement = elementAdapter.read(in);
             validateJsonElement(jsonElement);
             return thisAdapter.fromJsonTree(jsonElement);
           }

       }.nullSafe();
    }
  }
}

