/*
 * Realtime Register API client, for version 2.18.1 of the api.
 * Generated from the api's description: a change belongs there, not here.
 */


package com.realtimeregister;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import io.gsonfire.GsonFireBuilder;
import io.gsonfire.PostProcessor;
import io.gsonfire.TypeSelector;
import okio.ByteString;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;
import java.util.HashMap;

/**
 * Internal: the gson the client reads and writes json with. Not for callers; public only
 * because the models, in another package, read through it. The one json entry point is
 * {@link com.realtimeregister.model.Notification#fromJson(String)}.
 *
 * @hidden
 */
public final class JSON {
    private static final Gson gson;
    /** Writes a request's body: {@link #gson}, except that an enum's UNRECOGNIZED is refused. */
    private static final Gson requests;

    private JSON() {
    }

    @SuppressWarnings("unchecked")
    private static GsonBuilder createGson() {
        GsonFireBuilder fireBuilder = new GsonFireBuilder()
                .registerTypeSelector(com.realtimeregister.model.AbuseDomainNotification.class, new TypeSelector<com.realtimeregister.model.AbuseDomainNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AbuseDomainNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AbuseDomainNotification", com.realtimeregister.model.AbuseDomainNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.AbuseDomainNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification.class, new TypeSelector<com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AcmeSubscriptionExpiryReportNotification", com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.AcmeSubscriptionNotification.class, new TypeSelector<com.realtimeregister.model.AcmeSubscriptionNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AcmeSubscriptionNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AcmeSubscriptionNotification", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.AcmeSubscriptionNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ActivateCustomerProcess.class, new TypeSelector<com.realtimeregister.model.ActivateCustomerProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ActivateCustomerProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ActivateCustomerProcess", com.realtimeregister.model.ActivateCustomerProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.ActivateCustomerProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ActivateUserProcess.class, new TypeSelector<com.realtimeregister.model.ActivateUserProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ActivateUserProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ActivateUserProcess", com.realtimeregister.model.ActivateUserProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.ActivateUserProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.AddContactRegistryPropertiesProcess.class, new TypeSelector<com.realtimeregister.model.AddContactRegistryPropertiesProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AddContactRegistryPropertiesProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AddContactRegistryPropertiesProcess", com.realtimeregister.model.AddContactRegistryPropertiesProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.AddContactRegistryPropertiesProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.AddWebAuthnProcess.class, new TypeSelector<com.realtimeregister.model.AddWebAuthnProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AddWebAuthnProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AddWebAuthnProcess", com.realtimeregister.model.AddWebAuthnProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.AddWebAuthnProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.AllotMarketingCreditProcess.class, new TypeSelector<com.realtimeregister.model.AllotMarketingCreditProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AllotMarketingCreditProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AllotMarketingCreditProcess", com.realtimeregister.model.AllotMarketingCreditProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.AllotMarketingCreditProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.AuthcodeInvalidDetails.class, new TypeSelector<com.realtimeregister.model.AuthcodeInvalidDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AuthcodeInvalidDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AuthcodeInvalidDetails", com.realtimeregister.model.AuthcodeInvalidDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.AuthcodeInvalidDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.AutoDeleteDomainProcess.class, new TypeSelector<com.realtimeregister.model.AutoDeleteDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AutoDeleteDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AutoDeleteDomainProcess", com.realtimeregister.model.AutoDeleteDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.AutoDeleteDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.AutoRenewDomainProcess.class, new TypeSelector<com.realtimeregister.model.AutoRenewDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AutoRenewDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AutoRenewDomainProcess", com.realtimeregister.model.AutoRenewDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.AutoRenewDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.AutoUpdateDomainNotification.class, new TypeSelector<com.realtimeregister.model.AutoUpdateDomainNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AutoUpdateDomainNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AutoUpdateDomainNotification", com.realtimeregister.model.AutoUpdateDomainNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.AutoUpdateDomainNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.AutoUpdateDomainProcess.class, new TypeSelector<com.realtimeregister.model.AutoUpdateDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.AutoUpdateDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AutoUpdateDomainProcess", com.realtimeregister.model.AutoUpdateDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.AutoUpdateDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.BillableAcknowledgmentNeededDetails.class, new TypeSelector<com.realtimeregister.model.BillableAcknowledgmentNeededDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.BillableAcknowledgmentNeededDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("BillableAcknowledgmentNeededDetails", com.realtimeregister.model.BillableAcknowledgmentNeededDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.BillableAcknowledgmentNeededDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.BillingNotification.class, new TypeSelector<com.realtimeregister.model.BillingNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.BillingNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("BillingNotification", com.realtimeregister.model.BillingNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.BillingNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.BulkPushTransferProcess.class, new TypeSelector<com.realtimeregister.model.BulkPushTransferProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.BulkPushTransferProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("BulkPushTransferProcess", com.realtimeregister.model.BulkPushTransferProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.BulkPushTransferProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ChargeCustomerNotification.class, new TypeSelector<com.realtimeregister.model.ChargeCustomerNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ChargeCustomerNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ChargeCustomerNotification", com.realtimeregister.model.ChargeCustomerNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.ChargeCustomerNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ChargeCustomerProcess.class, new TypeSelector<com.realtimeregister.model.ChargeCustomerProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ChargeCustomerProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ChargeCustomerProcess", com.realtimeregister.model.ChargeCustomerProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.ChargeCustomerProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ConstraintViolationDetails.class, new TypeSelector<com.realtimeregister.model.ConstraintViolationDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ConstraintViolationDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ConstraintViolationDetails", com.realtimeregister.model.ConstraintViolationDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.ConstraintViolationDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ContactUpdateValidationDetails.class, new TypeSelector<com.realtimeregister.model.ContactUpdateValidationDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ContactUpdateValidationDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ContactUpdateValidationDetails", com.realtimeregister.model.ContactUpdateValidationDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.ContactUpdateValidationDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateACMESubscriptionProcess.class, new TypeSelector<com.realtimeregister.model.CreateACMESubscriptionProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateACMESubscriptionProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateACMESubscriptionProcess", com.realtimeregister.model.CreateACMESubscriptionProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateACMESubscriptionProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateApiKeyProcess.class, new TypeSelector<com.realtimeregister.model.CreateApiKeyProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateApiKeyProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateApiKeyProcess", com.realtimeregister.model.CreateApiKeyProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateApiKeyProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateBrandProcess.class, new TypeSelector<com.realtimeregister.model.CreateBrandProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateBrandProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateBrandProcess", com.realtimeregister.model.CreateBrandProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateBrandProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateContactProcess.class, new TypeSelector<com.realtimeregister.model.CreateContactProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateContactProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateContactProcess", com.realtimeregister.model.CreateContactProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateContactProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateCustomerProcess.class, new TypeSelector<com.realtimeregister.model.CreateCustomerProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateCustomerProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateCustomerProcess", com.realtimeregister.model.CreateCustomerProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateCustomerProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateDepositProcess.class, new TypeSelector<com.realtimeregister.model.CreateDepositProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateDepositProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateDepositProcess", com.realtimeregister.model.CreateDepositProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateDepositProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateDomainNotification.class, new TypeSelector<com.realtimeregister.model.CreateDomainNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateDomainNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateDomainNotification", com.realtimeregister.model.CreateDomainNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.CreateDomainNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateDomainProcess.class, new TypeSelector<com.realtimeregister.model.CreateDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateDomainProcess", com.realtimeregister.model.CreateDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateHmacKeyProcess.class, new TypeSelector<com.realtimeregister.model.CreateHmacKeyProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateHmacKeyProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateHmacKeyProcess", com.realtimeregister.model.CreateHmacKeyProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateHmacKeyProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateHostProcess.class, new TypeSelector<com.realtimeregister.model.CreateHostProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateHostProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateHostProcess", com.realtimeregister.model.CreateHostProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateHostProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateNotificationRuleProcess.class, new TypeSelector<com.realtimeregister.model.CreateNotificationRuleProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateNotificationRuleProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateNotificationRuleProcess", com.realtimeregister.model.CreateNotificationRuleProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateNotificationRuleProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateNotificationScheduleProcess.class, new TypeSelector<com.realtimeregister.model.CreateNotificationScheduleProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateNotificationScheduleProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateNotificationScheduleProcess", com.realtimeregister.model.CreateNotificationScheduleProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateNotificationScheduleProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateRecoveryKeysProcess.class, new TypeSelector<com.realtimeregister.model.CreateRecoveryKeysProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateRecoveryKeysProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateRecoveryKeysProcess", com.realtimeregister.model.CreateRecoveryKeysProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateRecoveryKeysProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateSiteLockAccountProcess.class, new TypeSelector<com.realtimeregister.model.CreateSiteLockAccountProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateSiteLockAccountProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateSiteLockAccountProcess", com.realtimeregister.model.CreateSiteLockAccountProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateSiteLockAccountProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateSiteLockSiteProcess.class, new TypeSelector<com.realtimeregister.model.CreateSiteLockSiteProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateSiteLockSiteProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateSiteLockSiteProcess", com.realtimeregister.model.CreateSiteLockSiteProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateSiteLockSiteProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateTemplateProcess.class, new TypeSelector<com.realtimeregister.model.CreateTemplateProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateTemplateProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateTemplateProcess", com.realtimeregister.model.CreateTemplateProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateTemplateProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateUserProcess.class, new TypeSelector<com.realtimeregister.model.CreateUserProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateUserProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateUserProcess", com.realtimeregister.model.CreateUserProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateUserProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateUserRoleProcess.class, new TypeSelector<com.realtimeregister.model.CreateUserRoleProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateUserRoleProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateUserRoleProcess", com.realtimeregister.model.CreateUserRoleProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateUserRoleProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreateZoneProcess.class, new TypeSelector<com.realtimeregister.model.CreateZoneProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreateZoneProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreateZoneProcess", com.realtimeregister.model.CreateZoneProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreateZoneProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.CreditPaymentProcess.class, new TypeSelector<com.realtimeregister.model.CreditPaymentProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.CreditPaymentProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("CreditPaymentProcess", com.realtimeregister.model.CreditPaymentProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.CreditPaymentProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeactivateCustomerProcess.class, new TypeSelector<com.realtimeregister.model.DeactivateCustomerProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeactivateCustomerProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeactivateCustomerProcess", com.realtimeregister.model.DeactivateCustomerProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeactivateCustomerProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeactivateMFAProcess.class, new TypeSelector<com.realtimeregister.model.DeactivateMFAProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeactivateMFAProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeactivateMFAProcess", com.realtimeregister.model.DeactivateMFAProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeactivateMFAProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeactivateTOTPProcess.class, new TypeSelector<com.realtimeregister.model.DeactivateTOTPProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeactivateTOTPProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeactivateTOTPProcess", com.realtimeregister.model.DeactivateTOTPProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeactivateTOTPProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeactivateUserProcess.class, new TypeSelector<com.realtimeregister.model.DeactivateUserProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeactivateUserProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeactivateUserProcess", com.realtimeregister.model.DeactivateUserProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeactivateUserProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteACMESubscriptionProcess.class, new TypeSelector<com.realtimeregister.model.DeleteACMESubscriptionProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteACMESubscriptionProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteACMESubscriptionProcess", com.realtimeregister.model.DeleteACMESubscriptionProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteACMESubscriptionProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteApiKeyProcess.class, new TypeSelector<com.realtimeregister.model.DeleteApiKeyProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteApiKeyProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteApiKeyProcess", com.realtimeregister.model.DeleteApiKeyProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteApiKeyProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteBrandProcess.class, new TypeSelector<com.realtimeregister.model.DeleteBrandProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteBrandProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteBrandProcess", com.realtimeregister.model.DeleteBrandProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteBrandProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteContactProcess.class, new TypeSelector<com.realtimeregister.model.DeleteContactProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteContactProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteContactProcess", com.realtimeregister.model.DeleteContactProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteContactProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteContactRegistryAccountProcess.class, new TypeSelector<com.realtimeregister.model.DeleteContactRegistryAccountProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteContactRegistryAccountProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteContactRegistryAccountProcess", com.realtimeregister.model.DeleteContactRegistryAccountProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteContactRegistryAccountProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteDomainProcess.class, new TypeSelector<com.realtimeregister.model.DeleteDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteDomainProcess", com.realtimeregister.model.DeleteDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteHostProcess.class, new TypeSelector<com.realtimeregister.model.DeleteHostProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteHostProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteHostProcess", com.realtimeregister.model.DeleteHostProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteHostProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteNotificationRuleProcess.class, new TypeSelector<com.realtimeregister.model.DeleteNotificationRuleProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteNotificationRuleProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteNotificationRuleProcess", com.realtimeregister.model.DeleteNotificationRuleProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteNotificationRuleProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteNotificationScheduleProcess.class, new TypeSelector<com.realtimeregister.model.DeleteNotificationScheduleProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteNotificationScheduleProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteNotificationScheduleProcess", com.realtimeregister.model.DeleteNotificationScheduleProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteNotificationScheduleProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteSiteLockAccountProcess.class, new TypeSelector<com.realtimeregister.model.DeleteSiteLockAccountProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteSiteLockAccountProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteSiteLockAccountProcess", com.realtimeregister.model.DeleteSiteLockAccountProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteSiteLockAccountProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteSiteLockSiteProcess.class, new TypeSelector<com.realtimeregister.model.DeleteSiteLockSiteProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteSiteLockSiteProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteSiteLockSiteProcess", com.realtimeregister.model.DeleteSiteLockSiteProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteSiteLockSiteProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteTemplateProcess.class, new TypeSelector<com.realtimeregister.model.DeleteTemplateProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteTemplateProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteTemplateProcess", com.realtimeregister.model.DeleteTemplateProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteTemplateProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteUserRoleProcess.class, new TypeSelector<com.realtimeregister.model.DeleteUserRoleProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteUserRoleProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteUserRoleProcess", com.realtimeregister.model.DeleteUserRoleProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteUserRoleProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteWebAuthnProcess.class, new TypeSelector<com.realtimeregister.model.DeleteWebAuthnProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteWebAuthnProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteWebAuthnProcess", com.realtimeregister.model.DeleteWebAuthnProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteWebAuthnProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DeleteZoneProcess.class, new TypeSelector<com.realtimeregister.model.DeleteZoneProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DeleteZoneProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DeleteZoneProcess", com.realtimeregister.model.DeleteZoneProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.DeleteZoneProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DepositTooSmallDetails.class, new TypeSelector<com.realtimeregister.model.DepositTooSmallDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DepositTooSmallDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DepositTooSmallDetails", com.realtimeregister.model.DepositTooSmallDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.DepositTooSmallDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DnsConfigurationDetails.class, new TypeSelector<com.realtimeregister.model.DnsConfigurationDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DnsConfigurationDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DnsConfigurationDetails", com.realtimeregister.model.DnsConfigurationDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.DnsConfigurationDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DnsZoneNotification.class, new TypeSelector<com.realtimeregister.model.DnsZoneNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DnsZoneNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DnsZoneNotification", com.realtimeregister.model.DnsZoneNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.DnsZoneNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DomainExpiryReportNotification.class, new TypeSelector<com.realtimeregister.model.DomainExpiryReportNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DomainExpiryReportNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("DomainExpiryReportNotification", com.realtimeregister.model.DomainExpiryReportNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.DomainExpiryReportNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.DomainNotification.class, new TypeSelector<com.realtimeregister.model.DomainNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.DomainNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ACMESubscriptionExpiryReportEvent", com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification.class);
                        classByDiscriminatorValue.put("AbuseDomainEvent", com.realtimeregister.model.AbuseDomainNotification.class);
                        classByDiscriminatorValue.put("AutoDeleteDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoDeleteDomainFailedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoRenewDomainFailedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoUpdateDomainEvent", com.realtimeregister.model.AutoUpdateDomainNotification.class);
                        classByDiscriminatorValue.put("ChargeCustomerEvent", com.realtimeregister.model.ChargeCustomerNotification.class);
                        classByDiscriminatorValue.put("CreateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("CreateDomainEvent", com.realtimeregister.model.CreateDomainNotification.class);
                        classByDiscriminatorValue.put("CreateHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("CreateSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("CreateZoneEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("DTSDomainStatusChangedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("DeleteACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("DeleteDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("DeleteHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("DeleteSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("DepositEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("DnsZoneKeyRolloverEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("DomainExpiryReportEvent", com.realtimeregister.model.DomainExpiryReportNotification.class);
                        classByDiscriminatorValue.put("InvalidBrandEvent", com.realtimeregister.model.InvalidBrandNotification.class);
                        classByDiscriminatorValue.put("NegativeBalanceEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("NegativeBalanceGrantedEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("PremiumDomainChangePriceEvent", com.realtimeregister.model.PremiumDomainChangePriceNotification.class);
                        classByDiscriminatorValue.put("ProviderBalanceEvent", com.realtimeregister.model.ProviderBalanceNotification.class);
                        classByDiscriminatorValue.put("RefundBillableEvent", com.realtimeregister.model.RefundBillableNotification.class);
                        classByDiscriminatorValue.put("RegistryNotifyEvent", com.realtimeregister.model.ProviderNotification.class);
                        classByDiscriminatorValue.put("RenewACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("RenewDomainEvent", com.realtimeregister.model.RenewDomainNotification.class);
                        classByDiscriminatorValue.put("RenewSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("RenewSiteLockSiteFailedEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("RequestCertificateEvent", com.realtimeregister.model.SslCertificateNotification.class);
                        classByDiscriminatorValue.put("RestoreDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("RevokeCertificateEvent", com.realtimeregister.model.SslCertificateNotification.class);
                        classByDiscriminatorValue.put("SSLCertificateExpiryReportEvent", com.realtimeregister.model.SslCertificateExpiryReportNotification.class);
                        classByDiscriminatorValue.put("SiteLockSiteRenewalReportEvent", com.realtimeregister.model.SiteLockSiteRenewalReportNotification.class);
                        classByDiscriminatorValue.put("SyncDomainEvent", com.realtimeregister.model.SyncDomainNotification.class);
                        classByDiscriminatorValue.put("SyncHostEvent", com.realtimeregister.model.SyncHostNotification.class);
                        classByDiscriminatorValue.put("TransferDomainEvent", com.realtimeregister.model.TransferDomainNotification.class);
                        classByDiscriminatorValue.put("UpdateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("UpdateContactEvent", com.realtimeregister.model.UpdateContactNotification.class);
                        classByDiscriminatorValue.put("UpdateCustomerEvent", com.realtimeregister.model.UpdateCustomerNotification.class);
                        classByDiscriminatorValue.put("UpdateDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("UpdateHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("UpdateSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("UpdateUserEvent", com.realtimeregister.model.UpdateUserNotification.class);
                        classByDiscriminatorValue.put("UpdateZoneEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("UserPasswordResetEvent", com.realtimeregister.model.UserPasswordResetNotification.class);
                        classByDiscriminatorValue.put("ValidateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("ValidateContactEvent", com.realtimeregister.model.ValidateContactNotification.class);
                        classByDiscriminatorValue.put("WatermarkReachedEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("DomainNotification", com.realtimeregister.model.DomainNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.DomainNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.HostNotification.class, new TypeSelector<com.realtimeregister.model.HostNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.HostNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ACMESubscriptionExpiryReportEvent", com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification.class);
                        classByDiscriminatorValue.put("AbuseDomainEvent", com.realtimeregister.model.AbuseDomainNotification.class);
                        classByDiscriminatorValue.put("AutoDeleteDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoDeleteDomainFailedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoRenewDomainFailedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoUpdateDomainEvent", com.realtimeregister.model.AutoUpdateDomainNotification.class);
                        classByDiscriminatorValue.put("ChargeCustomerEvent", com.realtimeregister.model.ChargeCustomerNotification.class);
                        classByDiscriminatorValue.put("CreateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("CreateDomainEvent", com.realtimeregister.model.CreateDomainNotification.class);
                        classByDiscriminatorValue.put("CreateHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("CreateSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("CreateZoneEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("DTSDomainStatusChangedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("DeleteACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("DeleteDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("DeleteHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("DeleteSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("DepositEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("DnsZoneKeyRolloverEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("DomainExpiryReportEvent", com.realtimeregister.model.DomainExpiryReportNotification.class);
                        classByDiscriminatorValue.put("InvalidBrandEvent", com.realtimeregister.model.InvalidBrandNotification.class);
                        classByDiscriminatorValue.put("NegativeBalanceEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("NegativeBalanceGrantedEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("PremiumDomainChangePriceEvent", com.realtimeregister.model.PremiumDomainChangePriceNotification.class);
                        classByDiscriminatorValue.put("ProviderBalanceEvent", com.realtimeregister.model.ProviderBalanceNotification.class);
                        classByDiscriminatorValue.put("RefundBillableEvent", com.realtimeregister.model.RefundBillableNotification.class);
                        classByDiscriminatorValue.put("RegistryNotifyEvent", com.realtimeregister.model.ProviderNotification.class);
                        classByDiscriminatorValue.put("RenewACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("RenewDomainEvent", com.realtimeregister.model.RenewDomainNotification.class);
                        classByDiscriminatorValue.put("RenewSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("RenewSiteLockSiteFailedEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("RequestCertificateEvent", com.realtimeregister.model.SslCertificateNotification.class);
                        classByDiscriminatorValue.put("RestoreDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("RevokeCertificateEvent", com.realtimeregister.model.SslCertificateNotification.class);
                        classByDiscriminatorValue.put("SSLCertificateExpiryReportEvent", com.realtimeregister.model.SslCertificateExpiryReportNotification.class);
                        classByDiscriminatorValue.put("SiteLockSiteRenewalReportEvent", com.realtimeregister.model.SiteLockSiteRenewalReportNotification.class);
                        classByDiscriminatorValue.put("SyncDomainEvent", com.realtimeregister.model.SyncDomainNotification.class);
                        classByDiscriminatorValue.put("SyncHostEvent", com.realtimeregister.model.SyncHostNotification.class);
                        classByDiscriminatorValue.put("TransferDomainEvent", com.realtimeregister.model.TransferDomainNotification.class);
                        classByDiscriminatorValue.put("UpdateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("UpdateContactEvent", com.realtimeregister.model.UpdateContactNotification.class);
                        classByDiscriminatorValue.put("UpdateCustomerEvent", com.realtimeregister.model.UpdateCustomerNotification.class);
                        classByDiscriminatorValue.put("UpdateDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("UpdateHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("UpdateSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("UpdateUserEvent", com.realtimeregister.model.UpdateUserNotification.class);
                        classByDiscriminatorValue.put("UpdateZoneEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("UserPasswordResetEvent", com.realtimeregister.model.UserPasswordResetNotification.class);
                        classByDiscriminatorValue.put("ValidateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("ValidateContactEvent", com.realtimeregister.model.ValidateContactNotification.class);
                        classByDiscriminatorValue.put("WatermarkReachedEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("HostNotification", com.realtimeregister.model.HostNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.HostNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.IcannRdeDepositNotification.class, new TypeSelector<com.realtimeregister.model.IcannRdeDepositNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.IcannRdeDepositNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("IcannRdeDepositNotification", com.realtimeregister.model.IcannRdeDepositNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.IcannRdeDepositNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ImportCertificateProcess.class, new TypeSelector<com.realtimeregister.model.ImportCertificateProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ImportCertificateProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ImportCertificateProcess", com.realtimeregister.model.ImportCertificateProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.ImportCertificateProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.IncomingTransferDomainProcess.class, new TypeSelector<com.realtimeregister.model.IncomingTransferDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.IncomingTransferDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("IncomingTransferDomainProcess", com.realtimeregister.model.IncomingTransferDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.IncomingTransferDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.InsufficientCreditDetails.class, new TypeSelector<com.realtimeregister.model.InsufficientCreditDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.InsufficientCreditDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("InsufficientCreditDetails", com.realtimeregister.model.InsufficientCreditDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.InsufficientCreditDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.InternalOutgoingTransferDomainProcess.class, new TypeSelector<com.realtimeregister.model.InternalOutgoingTransferDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.InternalOutgoingTransferDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("InternalOutgoingTransferDomainProcess", com.realtimeregister.model.InternalOutgoingTransferDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.InternalOutgoingTransferDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.InternalSRSDetails.class, new TypeSelector<com.realtimeregister.model.InternalSRSDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.InternalSRSDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("InternalSRSDetails", com.realtimeregister.model.InternalSRSDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.InternalSRSDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.InternalTransferDomainProcess.class, new TypeSelector<com.realtimeregister.model.InternalTransferDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.InternalTransferDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("InternalTransferDomainProcess", com.realtimeregister.model.InternalTransferDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.InternalTransferDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.InvalidBrandNotification.class, new TypeSelector<com.realtimeregister.model.InvalidBrandNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.InvalidBrandNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("InvalidBrandNotification", com.realtimeregister.model.InvalidBrandNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.InvalidBrandNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.InvalidCSRDetails.class, new TypeSelector<com.realtimeregister.model.InvalidCSRDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.InvalidCSRDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("InvalidCSRDetails", com.realtimeregister.model.InvalidCSRDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.InvalidCSRDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.InvalidMessage.class, new TypeSelector<com.realtimeregister.model.InvalidMessage>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.InvalidMessage> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("InvalidMessage", com.realtimeregister.model.InvalidMessage.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.InvalidMessage.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.KeyRolloverZoneProcess.class, new TypeSelector<com.realtimeregister.model.KeyRolloverZoneProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.KeyRolloverZoneProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("KeyRolloverZoneProcess", com.realtimeregister.model.KeyRolloverZoneProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.KeyRolloverZoneProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.NegativeBalanceReachedProcess.class, new TypeSelector<com.realtimeregister.model.NegativeBalanceReachedProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.NegativeBalanceReachedProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("NegativeBalanceReachedProcess", com.realtimeregister.model.NegativeBalanceReachedProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.NegativeBalanceReachedProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.NoContractDetails.class, new TypeSelector<com.realtimeregister.model.NoContractDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.NoContractDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("NoContractDetails", com.realtimeregister.model.NoContractDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.NoContractDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.Notification.class, new TypeSelector<com.realtimeregister.model.Notification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.Notification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ACMESubscriptionExpiryReportEvent", com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification.class);
                        classByDiscriminatorValue.put("AbuseDomainEvent", com.realtimeregister.model.AbuseDomainNotification.class);
                        classByDiscriminatorValue.put("AutoDeleteDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoDeleteDomainFailedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoRenewDomainFailedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoUpdateDomainEvent", com.realtimeregister.model.AutoUpdateDomainNotification.class);
                        classByDiscriminatorValue.put("ChargeCustomerEvent", com.realtimeregister.model.ChargeCustomerNotification.class);
                        classByDiscriminatorValue.put("CreateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("CreateDomainEvent", com.realtimeregister.model.CreateDomainNotification.class);
                        classByDiscriminatorValue.put("CreateHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("CreateSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("CreateZoneEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("DTSDomainStatusChangedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("DeleteACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("DeleteDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("DeleteHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("DeleteSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("DepositEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("DnsZoneKeyRolloverEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("DomainExpiryReportEvent", com.realtimeregister.model.DomainExpiryReportNotification.class);
                        classByDiscriminatorValue.put("InvalidBrandEvent", com.realtimeregister.model.InvalidBrandNotification.class);
                        classByDiscriminatorValue.put("NegativeBalanceEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("NegativeBalanceGrantedEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("PremiumDomainChangePriceEvent", com.realtimeregister.model.PremiumDomainChangePriceNotification.class);
                        classByDiscriminatorValue.put("ProviderBalanceEvent", com.realtimeregister.model.ProviderBalanceNotification.class);
                        classByDiscriminatorValue.put("RefundBillableEvent", com.realtimeregister.model.RefundBillableNotification.class);
                        classByDiscriminatorValue.put("RegistryNotifyEvent", com.realtimeregister.model.ProviderNotification.class);
                        classByDiscriminatorValue.put("RenewACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("RenewDomainEvent", com.realtimeregister.model.RenewDomainNotification.class);
                        classByDiscriminatorValue.put("RenewSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("RenewSiteLockSiteFailedEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("RequestCertificateEvent", com.realtimeregister.model.SslCertificateNotification.class);
                        classByDiscriminatorValue.put("RestoreDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("RevokeCertificateEvent", com.realtimeregister.model.SslCertificateNotification.class);
                        classByDiscriminatorValue.put("SSLCertificateExpiryReportEvent", com.realtimeregister.model.SslCertificateExpiryReportNotification.class);
                        classByDiscriminatorValue.put("SiteLockSiteRenewalReportEvent", com.realtimeregister.model.SiteLockSiteRenewalReportNotification.class);
                        classByDiscriminatorValue.put("SyncDomainEvent", com.realtimeregister.model.SyncDomainNotification.class);
                        classByDiscriminatorValue.put("SyncHostEvent", com.realtimeregister.model.SyncHostNotification.class);
                        classByDiscriminatorValue.put("TransferDomainEvent", com.realtimeregister.model.TransferDomainNotification.class);
                        classByDiscriminatorValue.put("UpdateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("UpdateContactEvent", com.realtimeregister.model.UpdateContactNotification.class);
                        classByDiscriminatorValue.put("UpdateCustomerEvent", com.realtimeregister.model.UpdateCustomerNotification.class);
                        classByDiscriminatorValue.put("UpdateDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("UpdateHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("UpdateSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("UpdateUserEvent", com.realtimeregister.model.UpdateUserNotification.class);
                        classByDiscriminatorValue.put("UpdateZoneEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("UserPasswordResetEvent", com.realtimeregister.model.UserPasswordResetNotification.class);
                        classByDiscriminatorValue.put("ValidateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("ValidateContactEvent", com.realtimeregister.model.ValidateContactNotification.class);
                        classByDiscriminatorValue.put("WatermarkReachedEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("IcannRdeDepositNotification", com.realtimeregister.model.IcannRdeDepositNotification.class);
                        classByDiscriminatorValue.put("NotificationReport", com.realtimeregister.model.NotificationReport.class);
                        classByDiscriminatorValue.put("UpdatePriceGroupNotification", com.realtimeregister.model.UpdatePriceGroupNotification.class);
                        classByDiscriminatorValue.put("Notification", com.realtimeregister.model.Notification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.Notification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.NotificationReport.class, new TypeSelector<com.realtimeregister.model.NotificationReport>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.NotificationReport> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("NotificationReport", com.realtimeregister.model.NotificationReport.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.NotificationReport.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ObjectDoesNotExist.class, new TypeSelector<com.realtimeregister.model.ObjectDoesNotExist>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ObjectDoesNotExist> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ObjectDoesNotExist", com.realtimeregister.model.ObjectDoesNotExist.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.ObjectDoesNotExist.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ObjectExists.class, new TypeSelector<com.realtimeregister.model.ObjectExists>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ObjectExists> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ObjectExists", com.realtimeregister.model.ObjectExists.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.ObjectExists.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ObjectStatusProhibitsOperation.class, new TypeSelector<com.realtimeregister.model.ObjectStatusProhibitsOperation>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ObjectStatusProhibitsOperation> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ObjectStatusProhibitsOperation", com.realtimeregister.model.ObjectStatusProhibitsOperation.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.ObjectStatusProhibitsOperation.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.OutgoingTransferDomainProcess.class, new TypeSelector<com.realtimeregister.model.OutgoingTransferDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.OutgoingTransferDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("OutgoingTransferDomainProcess", com.realtimeregister.model.OutgoingTransferDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.OutgoingTransferDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.PremiumDomainChangePriceNotification.class, new TypeSelector<com.realtimeregister.model.PremiumDomainChangePriceNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.PremiumDomainChangePriceNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("PremiumDomainChangePriceNotification", com.realtimeregister.model.PremiumDomainChangePriceNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.PremiumDomainChangePriceNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ProcessDetails.class, new TypeSelector<com.realtimeregister.model.ProcessDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ProcessDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ProcessDetails", com.realtimeregister.model.ProcessDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.ProcessDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ProcessInfo.class, new TypeSelector<com.realtimeregister.model.ProcessInfo>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ProcessInfo> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ActivateCustomerCommand", com.realtimeregister.model.ActivateCustomerProcess.class);
                        classByDiscriminatorValue.put("ActivateUserCommand", com.realtimeregister.model.ActivateUserProcess.class);
                        classByDiscriminatorValue.put("AddContactRegistryPropertiesCommand", com.realtimeregister.model.AddContactRegistryPropertiesProcess.class);
                        classByDiscriminatorValue.put("AddWebAuthnCommand", com.realtimeregister.model.AddWebAuthnProcess.class);
                        classByDiscriminatorValue.put("AllotMarketingCreditCommand", com.realtimeregister.model.AllotMarketingCreditProcess.class);
                        classByDiscriminatorValue.put("AutoDeleteDomainCommand", com.realtimeregister.model.AutoDeleteDomainProcess.class);
                        classByDiscriminatorValue.put("AutoRenewDomainCommand", com.realtimeregister.model.AutoRenewDomainProcess.class);
                        classByDiscriminatorValue.put("AutoUpdateDomainCommand", com.realtimeregister.model.AutoUpdateDomainProcess.class);
                        classByDiscriminatorValue.put("BulkPushTransferCommand", com.realtimeregister.model.BulkPushTransferProcess.class);
                        classByDiscriminatorValue.put("ChargeCustomerCommand", com.realtimeregister.model.ChargeCustomerProcess.class);
                        classByDiscriminatorValue.put("CreateACMESubscriptionCommand", com.realtimeregister.model.CreateACMESubscriptionProcess.class);
                        classByDiscriminatorValue.put("CreateApiKeyCommand", com.realtimeregister.model.CreateApiKeyProcess.class);
                        classByDiscriminatorValue.put("CreateBrandCommand", com.realtimeregister.model.CreateBrandProcess.class);
                        classByDiscriminatorValue.put("CreateContactCommand", com.realtimeregister.model.CreateContactProcess.class);
                        classByDiscriminatorValue.put("CreateCustomerCommand", com.realtimeregister.model.CreateCustomerProcess.class);
                        classByDiscriminatorValue.put("CreateDepositCommand", com.realtimeregister.model.CreateDepositProcess.class);
                        classByDiscriminatorValue.put("CreateDomainCommand", com.realtimeregister.model.CreateDomainProcess.class);
                        classByDiscriminatorValue.put("CreateHmacKeyCommand", com.realtimeregister.model.CreateHmacKeyProcess.class);
                        classByDiscriminatorValue.put("CreateHostCommand", com.realtimeregister.model.CreateHostProcess.class);
                        classByDiscriminatorValue.put("CreateNotificationRuleCommand", com.realtimeregister.model.CreateNotificationRuleProcess.class);
                        classByDiscriminatorValue.put("CreateNotificationScheduleCommand", com.realtimeregister.model.CreateNotificationScheduleProcess.class);
                        classByDiscriminatorValue.put("CreateRecoveryKeysCommand", com.realtimeregister.model.CreateRecoveryKeysProcess.class);
                        classByDiscriminatorValue.put("CreateSiteLockAccountCommand", com.realtimeregister.model.CreateSiteLockAccountProcess.class);
                        classByDiscriminatorValue.put("CreateSiteLockSiteCommand", com.realtimeregister.model.CreateSiteLockSiteProcess.class);
                        classByDiscriminatorValue.put("CreateTemplateCommand", com.realtimeregister.model.CreateTemplateProcess.class);
                        classByDiscriminatorValue.put("CreateUserCommand", com.realtimeregister.model.CreateUserProcess.class);
                        classByDiscriminatorValue.put("CreateUserRoleCommand", com.realtimeregister.model.CreateUserRoleProcess.class);
                        classByDiscriminatorValue.put("CreateZoneCommand", com.realtimeregister.model.CreateZoneProcess.class);
                        classByDiscriminatorValue.put("CreditPaymentCommand", com.realtimeregister.model.CreditPaymentProcess.class);
                        classByDiscriminatorValue.put("DeactivateCustomerCommand", com.realtimeregister.model.DeactivateCustomerProcess.class);
                        classByDiscriminatorValue.put("DeactivateMFACommand", com.realtimeregister.model.DeactivateMFAProcess.class);
                        classByDiscriminatorValue.put("DeactivateTOTPCommand", com.realtimeregister.model.DeactivateTOTPProcess.class);
                        classByDiscriminatorValue.put("DeactivateUserCommand", com.realtimeregister.model.DeactivateUserProcess.class);
                        classByDiscriminatorValue.put("DeleteACMESubscriptionCommand", com.realtimeregister.model.DeleteACMESubscriptionProcess.class);
                        classByDiscriminatorValue.put("DeleteApiKeyCommand", com.realtimeregister.model.DeleteApiKeyProcess.class);
                        classByDiscriminatorValue.put("DeleteBrandCommand", com.realtimeregister.model.DeleteBrandProcess.class);
                        classByDiscriminatorValue.put("DeleteContactCommand", com.realtimeregister.model.DeleteContactProcess.class);
                        classByDiscriminatorValue.put("DeleteContactRegistryAccountCommand", com.realtimeregister.model.DeleteContactRegistryAccountProcess.class);
                        classByDiscriminatorValue.put("DeleteDomainCommand", com.realtimeregister.model.DeleteDomainProcess.class);
                        classByDiscriminatorValue.put("DeleteHostCommand", com.realtimeregister.model.DeleteHostProcess.class);
                        classByDiscriminatorValue.put("DeleteNotificationRuleCommand", com.realtimeregister.model.DeleteNotificationRuleProcess.class);
                        classByDiscriminatorValue.put("DeleteNotificationScheduleCommand", com.realtimeregister.model.DeleteNotificationScheduleProcess.class);
                        classByDiscriminatorValue.put("DeleteSiteLockAccountCommand", com.realtimeregister.model.DeleteSiteLockAccountProcess.class);
                        classByDiscriminatorValue.put("DeleteSiteLockSiteCommand", com.realtimeregister.model.DeleteSiteLockSiteProcess.class);
                        classByDiscriminatorValue.put("DeleteTemplateCommand", com.realtimeregister.model.DeleteTemplateProcess.class);
                        classByDiscriminatorValue.put("DeleteUserRoleCommand", com.realtimeregister.model.DeleteUserRoleProcess.class);
                        classByDiscriminatorValue.put("DeleteWebAuthnCommand", com.realtimeregister.model.DeleteWebAuthnProcess.class);
                        classByDiscriminatorValue.put("DeleteZoneCommand", com.realtimeregister.model.DeleteZoneProcess.class);
                        classByDiscriminatorValue.put("ImportCertificateCommand", com.realtimeregister.model.ImportCertificateProcess.class);
                        classByDiscriminatorValue.put("IncomingTransferDomainCommand", com.realtimeregister.model.IncomingTransferDomainProcess.class);
                        classByDiscriminatorValue.put("InternalOutgoingTransferDomainCommand", com.realtimeregister.model.InternalOutgoingTransferDomainProcess.class);
                        classByDiscriminatorValue.put("InternalTransferDomainCommand", com.realtimeregister.model.InternalTransferDomainProcess.class);
                        classByDiscriminatorValue.put("KeyRolloverZoneCommand", com.realtimeregister.model.KeyRolloverZoneProcess.class);
                        classByDiscriminatorValue.put("NegativeBalanceReachedCommand", com.realtimeregister.model.NegativeBalanceReachedProcess.class);
                        classByDiscriminatorValue.put("OutgoingTransferDomainCommand", com.realtimeregister.model.OutgoingTransferDomainProcess.class);
                        classByDiscriminatorValue.put("PushTransferDomainCommand", com.realtimeregister.model.PushTransferDomainProcess.class);
                        classByDiscriminatorValue.put("ReissueCertificateCommand", com.realtimeregister.model.ReissueCertificateProcess.class);
                        classByDiscriminatorValue.put("RenewACMESubscriptionCommand", com.realtimeregister.model.RenewACMESubscriptionProcess.class);
                        classByDiscriminatorValue.put("RenewCertificateCommand", com.realtimeregister.model.RenewCertificateProcess.class);
                        classByDiscriminatorValue.put("RenewDomainCommand", com.realtimeregister.model.RenewDomainProcess.class);
                        classByDiscriminatorValue.put("RenewSiteLockSiteCommand", com.realtimeregister.model.RenewSiteLockSiteProcess.class);
                        classByDiscriminatorValue.put("RequestCertificateCommand", com.realtimeregister.model.RequestCertificateProcess.class);
                        classByDiscriminatorValue.put("ResetSiteLockAccountPasswordCommand", com.realtimeregister.model.ResetSiteLockAccountPasswordProcess.class);
                        classByDiscriminatorValue.put("ResetUserPasswordCommand", com.realtimeregister.model.ResetUserPasswordProcess.class);
                        classByDiscriminatorValue.put("RestoreDomainCommand", com.realtimeregister.model.RestoreDomainProcess.class);
                        classByDiscriminatorValue.put("RevokeCertificateCommand", com.realtimeregister.model.RevokeCertificateProcess.class);
                        classByDiscriminatorValue.put("RevokeCustomerCommand", com.realtimeregister.model.RevokeCustomerProcess.class);
                        classByDiscriminatorValue.put("SetCustomerMinimumDepositAmountCommand", com.realtimeregister.model.SetCustomerMinimumDepositAmountProcess.class);
                        classByDiscriminatorValue.put("SetCustomerWatermarksCommand", com.realtimeregister.model.SetCustomerWatermarksProcess.class);
                        classByDiscriminatorValue.put("SetNegativeBalanceCommand", com.realtimeregister.model.SetNegativeBalanceProcess.class);
                        classByDiscriminatorValue.put("SetupTOTPCommand", com.realtimeregister.model.SetupTOTPProcess.class);
                        classByDiscriminatorValue.put("SignCustomerContractCommand", com.realtimeregister.model.SignCustomerContractProcess.class);
                        classByDiscriminatorValue.put("SplitContactCommand", com.realtimeregister.model.SplitContactProcess.class);
                        classByDiscriminatorValue.put("SyncContactCommand", com.realtimeregister.model.SyncContactProcess.class);
                        classByDiscriminatorValue.put("SyncDomainCommand", com.realtimeregister.model.SyncDomainProcess.class);
                        classByDiscriminatorValue.put("SyncHostCommand", com.realtimeregister.model.SyncHostProcess.class);
                        classByDiscriminatorValue.put("UpdateACMESubscriptionCommand", com.realtimeregister.model.UpdateACMESubscriptionProcess.class);
                        classByDiscriminatorValue.put("UpdateBrandCommand", com.realtimeregister.model.UpdateBrandProcess.class);
                        classByDiscriminatorValue.put("UpdateBrandTemplateCommand", com.realtimeregister.model.UpdateBrandTemplateProcess.class);
                        classByDiscriminatorValue.put("UpdateContactCommand", com.realtimeregister.model.UpdateContactProcess.class);
                        classByDiscriminatorValue.put("UpdateContactRegistryPropertiesCommand", com.realtimeregister.model.UpdateContactRegistryPropertiesProcess.class);
                        classByDiscriminatorValue.put("UpdateCustomerCommand", com.realtimeregister.model.UpdateCustomerProcess.class);
                        classByDiscriminatorValue.put("UpdateDomainCommand", com.realtimeregister.model.UpdateDomainProcess.class);
                        classByDiscriminatorValue.put("UpdateHostCommand", com.realtimeregister.model.UpdateHostProcess.class);
                        classByDiscriminatorValue.put("UpdateNotificationRuleCommand", com.realtimeregister.model.UpdateNotificationRuleProcess.class);
                        classByDiscriminatorValue.put("UpdateNotificationScheduleCommand", com.realtimeregister.model.UpdateNotificationScheduleProcess.class);
                        classByDiscriminatorValue.put("UpdatePrivacyContactCommand", com.realtimeregister.model.UpdatePrivacyContactProcess.class);
                        classByDiscriminatorValue.put("UpdateSiteLockSiteCommand", com.realtimeregister.model.UpdateSiteLockSiteProcess.class);
                        classByDiscriminatorValue.put("UpdateTemplateCommand", com.realtimeregister.model.UpdateTemplateProcess.class);
                        classByDiscriminatorValue.put("UpdateUserCommand", com.realtimeregister.model.UpdateUserProcess.class);
                        classByDiscriminatorValue.put("UpdateUserRoleCommand", com.realtimeregister.model.UpdateUserRoleProcess.class);
                        classByDiscriminatorValue.put("UpdateZoneCommand", com.realtimeregister.model.UpdateZoneProcess.class);
                        classByDiscriminatorValue.put("ValidateACMESubscriptionCommand", com.realtimeregister.model.ValidateACMESubscriptionProcess.class);
                        classByDiscriminatorValue.put("ValidateContactCommand", com.realtimeregister.model.ValidateContactProcess.class);
                        classByDiscriminatorValue.put("ProcessInfo", com.realtimeregister.model.ProcessInfo.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.ProcessInfo.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ProcessStatusProhibitsResume.class, new TypeSelector<com.realtimeregister.model.ProcessStatusProhibitsResume>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ProcessStatusProhibitsResume> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ProcessStatusProhibitsResume", com.realtimeregister.model.ProcessStatusProhibitsResume.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.ProcessStatusProhibitsResume.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ProviderBalanceNotification.class, new TypeSelector<com.realtimeregister.model.ProviderBalanceNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ProviderBalanceNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ProviderBalanceNotification", com.realtimeregister.model.ProviderBalanceNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.ProviderBalanceNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ProviderConnectionDetails.class, new TypeSelector<com.realtimeregister.model.ProviderConnectionDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ProviderConnectionDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ProviderConnectionDetails", com.realtimeregister.model.ProviderConnectionDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.ProviderConnectionDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ProviderNotification.class, new TypeSelector<com.realtimeregister.model.ProviderNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ProviderNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ProviderNotification", com.realtimeregister.model.ProviderNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.ProviderNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ProviderUnavailable.class, new TypeSelector<com.realtimeregister.model.ProviderUnavailable>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ProviderUnavailable> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ProviderUnavailable", com.realtimeregister.model.ProviderUnavailable.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.ProviderUnavailable.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.PushTransferDomainProcess.class, new TypeSelector<com.realtimeregister.model.PushTransferDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.PushTransferDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("PushTransferDomainProcess", com.realtimeregister.model.PushTransferDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.PushTransferDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.RefundBillableNotification.class, new TypeSelector<com.realtimeregister.model.RefundBillableNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.RefundBillableNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("RefundBillableNotification", com.realtimeregister.model.RefundBillableNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.RefundBillableNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ReissueCertificateProcess.class, new TypeSelector<com.realtimeregister.model.ReissueCertificateProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ReissueCertificateProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ReissueCertificateProcess", com.realtimeregister.model.ReissueCertificateProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.ReissueCertificateProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.RenewACMESubscriptionProcess.class, new TypeSelector<com.realtimeregister.model.RenewACMESubscriptionProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.RenewACMESubscriptionProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("RenewACMESubscriptionProcess", com.realtimeregister.model.RenewACMESubscriptionProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.RenewACMESubscriptionProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.RenewCertificateProcess.class, new TypeSelector<com.realtimeregister.model.RenewCertificateProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.RenewCertificateProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("RenewCertificateProcess", com.realtimeregister.model.RenewCertificateProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.RenewCertificateProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.RenewDomainNotification.class, new TypeSelector<com.realtimeregister.model.RenewDomainNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.RenewDomainNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("RenewDomainNotification", com.realtimeregister.model.RenewDomainNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.RenewDomainNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.RenewDomainProcess.class, new TypeSelector<com.realtimeregister.model.RenewDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.RenewDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("RenewDomainProcess", com.realtimeregister.model.RenewDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.RenewDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.RenewSiteLockSiteProcess.class, new TypeSelector<com.realtimeregister.model.RenewSiteLockSiteProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.RenewSiteLockSiteProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("RenewSiteLockSiteProcess", com.realtimeregister.model.RenewSiteLockSiteProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.RenewSiteLockSiteProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.RequestCertificateProcess.class, new TypeSelector<com.realtimeregister.model.RequestCertificateProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.RequestCertificateProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("RequestCertificateProcess", com.realtimeregister.model.RequestCertificateProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.RequestCertificateProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ResetSiteLockAccountPasswordProcess.class, new TypeSelector<com.realtimeregister.model.ResetSiteLockAccountPasswordProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ResetSiteLockAccountPasswordProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ResetSiteLockAccountPasswordProcess", com.realtimeregister.model.ResetSiteLockAccountPasswordProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.ResetSiteLockAccountPasswordProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ResetUserPasswordProcess.class, new TypeSelector<com.realtimeregister.model.ResetUserPasswordProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ResetUserPasswordProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ResetUserPasswordProcess", com.realtimeregister.model.ResetUserPasswordProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.ResetUserPasswordProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.RestoreDomainProcess.class, new TypeSelector<com.realtimeregister.model.RestoreDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.RestoreDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("RestoreDomainProcess", com.realtimeregister.model.RestoreDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.RestoreDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.RevokeCertificateProcess.class, new TypeSelector<com.realtimeregister.model.RevokeCertificateProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.RevokeCertificateProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("RevokeCertificateProcess", com.realtimeregister.model.RevokeCertificateProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.RevokeCertificateProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.RevokeCustomerProcess.class, new TypeSelector<com.realtimeregister.model.RevokeCustomerProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.RevokeCustomerProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("RevokeCustomerProcess", com.realtimeregister.model.RevokeCustomerProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.RevokeCustomerProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SetCustomerMinimumDepositAmountProcess.class, new TypeSelector<com.realtimeregister.model.SetCustomerMinimumDepositAmountProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SetCustomerMinimumDepositAmountProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SetCustomerMinimumDepositAmountProcess", com.realtimeregister.model.SetCustomerMinimumDepositAmountProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.SetCustomerMinimumDepositAmountProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SetCustomerWatermarksProcess.class, new TypeSelector<com.realtimeregister.model.SetCustomerWatermarksProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SetCustomerWatermarksProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SetCustomerWatermarksProcess", com.realtimeregister.model.SetCustomerWatermarksProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.SetCustomerWatermarksProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SetNegativeBalanceProcess.class, new TypeSelector<com.realtimeregister.model.SetNegativeBalanceProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SetNegativeBalanceProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SetNegativeBalanceProcess", com.realtimeregister.model.SetNegativeBalanceProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.SetNegativeBalanceProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SetupTOTPProcess.class, new TypeSelector<com.realtimeregister.model.SetupTOTPProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SetupTOTPProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SetupTOTPProcess", com.realtimeregister.model.SetupTOTPProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.SetupTOTPProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SignCustomerContractProcess.class, new TypeSelector<com.realtimeregister.model.SignCustomerContractProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SignCustomerContractProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SignCustomerContractProcess", com.realtimeregister.model.SignCustomerContractProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.SignCustomerContractProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SiteLockNotification.class, new TypeSelector<com.realtimeregister.model.SiteLockNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SiteLockNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ACMESubscriptionExpiryReportEvent", com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification.class);
                        classByDiscriminatorValue.put("AbuseDomainEvent", com.realtimeregister.model.AbuseDomainNotification.class);
                        classByDiscriminatorValue.put("AutoDeleteDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoDeleteDomainFailedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoRenewDomainFailedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("AutoUpdateDomainEvent", com.realtimeregister.model.AutoUpdateDomainNotification.class);
                        classByDiscriminatorValue.put("ChargeCustomerEvent", com.realtimeregister.model.ChargeCustomerNotification.class);
                        classByDiscriminatorValue.put("CreateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("CreateDomainEvent", com.realtimeregister.model.CreateDomainNotification.class);
                        classByDiscriminatorValue.put("CreateHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("CreateSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("CreateZoneEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("DTSDomainStatusChangedEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("DeleteACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("DeleteDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("DeleteHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("DeleteSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("DepositEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("DnsZoneKeyRolloverEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("DomainExpiryReportEvent", com.realtimeregister.model.DomainExpiryReportNotification.class);
                        classByDiscriminatorValue.put("InvalidBrandEvent", com.realtimeregister.model.InvalidBrandNotification.class);
                        classByDiscriminatorValue.put("NegativeBalanceEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("NegativeBalanceGrantedEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("PremiumDomainChangePriceEvent", com.realtimeregister.model.PremiumDomainChangePriceNotification.class);
                        classByDiscriminatorValue.put("ProviderBalanceEvent", com.realtimeregister.model.ProviderBalanceNotification.class);
                        classByDiscriminatorValue.put("RefundBillableEvent", com.realtimeregister.model.RefundBillableNotification.class);
                        classByDiscriminatorValue.put("RegistryNotifyEvent", com.realtimeregister.model.ProviderNotification.class);
                        classByDiscriminatorValue.put("RenewACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("RenewDomainEvent", com.realtimeregister.model.RenewDomainNotification.class);
                        classByDiscriminatorValue.put("RenewSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("RenewSiteLockSiteFailedEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("RequestCertificateEvent", com.realtimeregister.model.SslCertificateNotification.class);
                        classByDiscriminatorValue.put("RestoreDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("RevokeCertificateEvent", com.realtimeregister.model.SslCertificateNotification.class);
                        classByDiscriminatorValue.put("SSLCertificateExpiryReportEvent", com.realtimeregister.model.SslCertificateExpiryReportNotification.class);
                        classByDiscriminatorValue.put("SiteLockSiteRenewalReportEvent", com.realtimeregister.model.SiteLockSiteRenewalReportNotification.class);
                        classByDiscriminatorValue.put("SyncDomainEvent", com.realtimeregister.model.SyncDomainNotification.class);
                        classByDiscriminatorValue.put("SyncHostEvent", com.realtimeregister.model.SyncHostNotification.class);
                        classByDiscriminatorValue.put("TransferDomainEvent", com.realtimeregister.model.TransferDomainNotification.class);
                        classByDiscriminatorValue.put("UpdateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("UpdateContactEvent", com.realtimeregister.model.UpdateContactNotification.class);
                        classByDiscriminatorValue.put("UpdateCustomerEvent", com.realtimeregister.model.UpdateCustomerNotification.class);
                        classByDiscriminatorValue.put("UpdateDomainEvent", com.realtimeregister.model.DomainNotification.class);
                        classByDiscriminatorValue.put("UpdateHostEvent", com.realtimeregister.model.HostNotification.class);
                        classByDiscriminatorValue.put("UpdateSiteLockSiteEvent", com.realtimeregister.model.SiteLockNotification.class);
                        classByDiscriminatorValue.put("UpdateUserEvent", com.realtimeregister.model.UpdateUserNotification.class);
                        classByDiscriminatorValue.put("UpdateZoneEvent", com.realtimeregister.model.DnsZoneNotification.class);
                        classByDiscriminatorValue.put("UserPasswordResetEvent", com.realtimeregister.model.UserPasswordResetNotification.class);
                        classByDiscriminatorValue.put("ValidateACMESubscriptionEvent", com.realtimeregister.model.AcmeSubscriptionNotification.class);
                        classByDiscriminatorValue.put("ValidateContactEvent", com.realtimeregister.model.ValidateContactNotification.class);
                        classByDiscriminatorValue.put("WatermarkReachedEvent", com.realtimeregister.model.BillingNotification.class);
                        classByDiscriminatorValue.put("SiteLockNotification", com.realtimeregister.model.SiteLockNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.SiteLockNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SiteLockSiteRenewalReportNotification.class, new TypeSelector<com.realtimeregister.model.SiteLockSiteRenewalReportNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SiteLockSiteRenewalReportNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SiteLockSiteRenewalReportNotification", com.realtimeregister.model.SiteLockSiteRenewalReportNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.SiteLockSiteRenewalReportNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SplitContactProcess.class, new TypeSelector<com.realtimeregister.model.SplitContactProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SplitContactProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SplitContactProcess", com.realtimeregister.model.SplitContactProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.SplitContactProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SrsError.class, new TypeSelector<com.realtimeregister.model.SrsError>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SrsError> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("AuthcodeInvalidError", com.realtimeregister.model.AuthcodeInvalidDetails.class);
                        classByDiscriminatorValue.put("BillableAcknowledgmentNeededException", com.realtimeregister.model.BillableAcknowledgmentNeededDetails.class);
                        classByDiscriminatorValue.put("ConstraintViolationException", com.realtimeregister.model.ConstraintViolationDetails.class);
                        classByDiscriminatorValue.put("ContactUpdateValidationError", com.realtimeregister.model.ContactUpdateValidationDetails.class);
                        classByDiscriminatorValue.put("DepositTooSmallException", com.realtimeregister.model.DepositTooSmallDetails.class);
                        classByDiscriminatorValue.put("DnsConfigurationException", com.realtimeregister.model.DnsConfigurationDetails.class);
                        classByDiscriminatorValue.put("InsufficientCreditException", com.realtimeregister.model.InsufficientCreditDetails.class);
                        classByDiscriminatorValue.put("InternalSRSError", com.realtimeregister.model.InternalSRSDetails.class);
                        classByDiscriminatorValue.put("InvalidCSRException", com.realtimeregister.model.InvalidCSRDetails.class);
                        classByDiscriminatorValue.put("InvalidMessage", com.realtimeregister.model.InvalidMessage.class);
                        classByDiscriminatorValue.put("NoContractException", com.realtimeregister.model.NoContractDetails.class);
                        classByDiscriminatorValue.put("ObjectDoesNotExist", com.realtimeregister.model.ObjectDoesNotExist.class);
                        classByDiscriminatorValue.put("ObjectExists", com.realtimeregister.model.ObjectExists.class);
                        classByDiscriminatorValue.put("ObjectStatusProhibitsOperation", com.realtimeregister.model.ObjectStatusProhibitsOperation.class);
                        classByDiscriminatorValue.put("ProcessError", com.realtimeregister.model.ProcessDetails.class);
                        classByDiscriminatorValue.put("ProcessStatusProhibitsResume", com.realtimeregister.model.ProcessStatusProhibitsResume.class);
                        classByDiscriminatorValue.put("ProviderConnectionError", com.realtimeregister.model.ProviderConnectionDetails.class);
                        classByDiscriminatorValue.put("ProviderUnavailable", com.realtimeregister.model.ProviderUnavailable.class);
                        classByDiscriminatorValue.put("UnrecognizedPropertyException", com.realtimeregister.model.UnrecognizedPropertyDetails.class);
                        classByDiscriminatorValue.put("UnsupportedTld", com.realtimeregister.model.UnsupportedTld.class);
                        classByDiscriminatorValue.put("ValidationError", com.realtimeregister.model.ValidationDetails.class);
                        classByDiscriminatorValue.put("SrsError", com.realtimeregister.model.SrsError.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.SrsError.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SslCertificateExpiryReportNotification.class, new TypeSelector<com.realtimeregister.model.SslCertificateExpiryReportNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SslCertificateExpiryReportNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SslCertificateExpiryReportNotification", com.realtimeregister.model.SslCertificateExpiryReportNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.SslCertificateExpiryReportNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SslCertificateNotification.class, new TypeSelector<com.realtimeregister.model.SslCertificateNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SslCertificateNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SslCertificateNotification", com.realtimeregister.model.SslCertificateNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.SslCertificateNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SyncContactProcess.class, new TypeSelector<com.realtimeregister.model.SyncContactProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SyncContactProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SyncContactProcess", com.realtimeregister.model.SyncContactProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.SyncContactProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SyncDomainNotification.class, new TypeSelector<com.realtimeregister.model.SyncDomainNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SyncDomainNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SyncDomainNotification", com.realtimeregister.model.SyncDomainNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.SyncDomainNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SyncDomainProcess.class, new TypeSelector<com.realtimeregister.model.SyncDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SyncDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SyncDomainProcess", com.realtimeregister.model.SyncDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.SyncDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SyncHostNotification.class, new TypeSelector<com.realtimeregister.model.SyncHostNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SyncHostNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SyncHostNotification", com.realtimeregister.model.SyncHostNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.SyncHostNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.SyncHostProcess.class, new TypeSelector<com.realtimeregister.model.SyncHostProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.SyncHostProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("SyncHostProcess", com.realtimeregister.model.SyncHostProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.SyncHostProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.TransferDomainNotification.class, new TypeSelector<com.realtimeregister.model.TransferDomainNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.TransferDomainNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("TransferDomainNotification", com.realtimeregister.model.TransferDomainNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.TransferDomainNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UnrecognizedPropertyDetails.class, new TypeSelector<com.realtimeregister.model.UnrecognizedPropertyDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UnrecognizedPropertyDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UnrecognizedPropertyDetails", com.realtimeregister.model.UnrecognizedPropertyDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.UnrecognizedPropertyDetails.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UnsupportedTld.class, new TypeSelector<com.realtimeregister.model.UnsupportedTld>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UnsupportedTld> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UnsupportedTld", com.realtimeregister.model.UnsupportedTld.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.UnsupportedTld.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateACMESubscriptionProcess.class, new TypeSelector<com.realtimeregister.model.UpdateACMESubscriptionProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateACMESubscriptionProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateACMESubscriptionProcess", com.realtimeregister.model.UpdateACMESubscriptionProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateACMESubscriptionProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateBrandProcess.class, new TypeSelector<com.realtimeregister.model.UpdateBrandProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateBrandProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateBrandProcess", com.realtimeregister.model.UpdateBrandProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateBrandProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateBrandTemplateProcess.class, new TypeSelector<com.realtimeregister.model.UpdateBrandTemplateProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateBrandTemplateProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateBrandTemplateProcess", com.realtimeregister.model.UpdateBrandTemplateProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateBrandTemplateProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateContactNotification.class, new TypeSelector<com.realtimeregister.model.UpdateContactNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateContactNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateContactNotification", com.realtimeregister.model.UpdateContactNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.UpdateContactNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateContactProcess.class, new TypeSelector<com.realtimeregister.model.UpdateContactProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateContactProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateContactProcess", com.realtimeregister.model.UpdateContactProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateContactProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateContactRegistryPropertiesProcess.class, new TypeSelector<com.realtimeregister.model.UpdateContactRegistryPropertiesProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateContactRegistryPropertiesProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateContactRegistryPropertiesProcess", com.realtimeregister.model.UpdateContactRegistryPropertiesProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateContactRegistryPropertiesProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateCustomerNotification.class, new TypeSelector<com.realtimeregister.model.UpdateCustomerNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateCustomerNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateCustomerNotification", com.realtimeregister.model.UpdateCustomerNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.UpdateCustomerNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateCustomerProcess.class, new TypeSelector<com.realtimeregister.model.UpdateCustomerProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateCustomerProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateCustomerProcess", com.realtimeregister.model.UpdateCustomerProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateCustomerProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateDomainProcess.class, new TypeSelector<com.realtimeregister.model.UpdateDomainProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateDomainProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateDomainProcess", com.realtimeregister.model.UpdateDomainProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateDomainProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateHostProcess.class, new TypeSelector<com.realtimeregister.model.UpdateHostProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateHostProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateHostProcess", com.realtimeregister.model.UpdateHostProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateHostProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateNotificationRuleProcess.class, new TypeSelector<com.realtimeregister.model.UpdateNotificationRuleProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateNotificationRuleProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateNotificationRuleProcess", com.realtimeregister.model.UpdateNotificationRuleProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateNotificationRuleProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateNotificationScheduleProcess.class, new TypeSelector<com.realtimeregister.model.UpdateNotificationScheduleProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateNotificationScheduleProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateNotificationScheduleProcess", com.realtimeregister.model.UpdateNotificationScheduleProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateNotificationScheduleProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdatePriceGroupNotification.class, new TypeSelector<com.realtimeregister.model.UpdatePriceGroupNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdatePriceGroupNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdatePriceGroupNotification", com.realtimeregister.model.UpdatePriceGroupNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.UpdatePriceGroupNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdatePrivacyContactProcess.class, new TypeSelector<com.realtimeregister.model.UpdatePrivacyContactProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdatePrivacyContactProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdatePrivacyContactProcess", com.realtimeregister.model.UpdatePrivacyContactProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdatePrivacyContactProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateSiteLockSiteProcess.class, new TypeSelector<com.realtimeregister.model.UpdateSiteLockSiteProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateSiteLockSiteProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateSiteLockSiteProcess", com.realtimeregister.model.UpdateSiteLockSiteProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateSiteLockSiteProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateTemplateProcess.class, new TypeSelector<com.realtimeregister.model.UpdateTemplateProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateTemplateProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateTemplateProcess", com.realtimeregister.model.UpdateTemplateProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateTemplateProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateUserNotification.class, new TypeSelector<com.realtimeregister.model.UpdateUserNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateUserNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateUserNotification", com.realtimeregister.model.UpdateUserNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.UpdateUserNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateUserProcess.class, new TypeSelector<com.realtimeregister.model.UpdateUserProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateUserProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateUserProcess", com.realtimeregister.model.UpdateUserProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateUserProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateUserRoleProcess.class, new TypeSelector<com.realtimeregister.model.UpdateUserRoleProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateUserRoleProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateUserRoleProcess", com.realtimeregister.model.UpdateUserRoleProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateUserRoleProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UpdateZoneProcess.class, new TypeSelector<com.realtimeregister.model.UpdateZoneProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UpdateZoneProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UpdateZoneProcess", com.realtimeregister.model.UpdateZoneProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.UpdateZoneProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.UserPasswordResetNotification.class, new TypeSelector<com.realtimeregister.model.UserPasswordResetNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.UserPasswordResetNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("UserPasswordResetNotification", com.realtimeregister.model.UserPasswordResetNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.UserPasswordResetNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ValidateACMESubscriptionProcess.class, new TypeSelector<com.realtimeregister.model.ValidateACMESubscriptionProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ValidateACMESubscriptionProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ValidateACMESubscriptionProcess", com.realtimeregister.model.ValidateACMESubscriptionProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.ValidateACMESubscriptionProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ValidateContactNotification.class, new TypeSelector<com.realtimeregister.model.ValidateContactNotification>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ValidateContactNotification> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ValidateContactNotification", com.realtimeregister.model.ValidateContactNotification.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "eventType"), com.realtimeregister.model.ValidateContactNotification.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ValidateContactProcess.class, new TypeSelector<com.realtimeregister.model.ValidateContactProcess>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ValidateContactProcess> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ValidateContactProcess", com.realtimeregister.model.ValidateContactProcess.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "commandType"), com.realtimeregister.model.ValidateContactProcess.class);
                    }
          })
                .registerTypeSelector(com.realtimeregister.model.ValidationDetails.class, new TypeSelector<com.realtimeregister.model.ValidationDetails>() {
                    @Override
                    public Class<? extends com.realtimeregister.model.ValidationDetails> getClassForElement(JsonElement readElement) {
                        Map<String, Class> classByDiscriminatorValue = new HashMap<String, Class>();
                        classByDiscriminatorValue.put("ValidationDetails", com.realtimeregister.model.ValidationDetails.class);
                        return getClassByDiscriminator(classByDiscriminatorValue,
                                getDiscriminatorValue(readElement, "type"), com.realtimeregister.model.ValidationDetails.class);
                    }
          })
                // AbuseDomainNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.AbuseDomainNotification.class, new PostProcessor<com.realtimeregister.model.AbuseDomainNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.AbuseDomainNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.AbuseDomainNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.AbuseDomainNotification src, Gson gson) {
                    }
          })
                // AcmeSubscriptionExpiryReportNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification.class, new PostProcessor<com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.AcmeSubscriptionExpiryNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.AcmeSubscriptionExpiryReportNotification src, Gson gson) {
                    }
          })
                // ActivateCustomerProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ActivateCustomerProcess.class, new PostProcessor<com.realtimeregister.model.ActivateCustomerProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ActivateCustomerProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ActivateCustomerProcess src, Gson gson) {
                    }
          })
                // ActivateUserProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ActivateUserProcess.class, new PostProcessor<com.realtimeregister.model.ActivateUserProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ActivateUserProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ActivateUserProcess src, Gson gson) {
                    }
          })
                // AddContactRegistryPropertiesProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.AddContactRegistryPropertiesProcess.class, new PostProcessor<com.realtimeregister.model.AddContactRegistryPropertiesProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.AddContactRegistryPropertiesProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.AddContactRegistryPropertiesCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.AddContactRegistryPropertiesProcess src, Gson gson) {
                    }
          })
                // AddWebAuthnProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.AddWebAuthnProcess.class, new PostProcessor<com.realtimeregister.model.AddWebAuthnProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.AddWebAuthnProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.AddWebAuthnCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.AddWebAuthnProcess src, Gson gson) {
                    }
          })
                // AllotMarketingCreditProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.AllotMarketingCreditProcess.class, new PostProcessor<com.realtimeregister.model.AllotMarketingCreditProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.AllotMarketingCreditProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.AllotMarketingCreditCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.AllotMarketingCreditProcess src, Gson gson) {
                    }
          })
                // AutoDeleteDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.AutoDeleteDomainProcess.class, new PostProcessor<com.realtimeregister.model.AutoDeleteDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.AutoDeleteDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.AutoDeleteDomainProcess src, Gson gson) {
                    }
          })
                // AutoRenewDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.AutoRenewDomainProcess.class, new PostProcessor<com.realtimeregister.model.AutoRenewDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.AutoRenewDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.AutoRenewDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.AutoRenewDomainProcess src, Gson gson) {
                    }
          })
                // AutoUpdateDomainNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.AutoUpdateDomainNotification.class, new PostProcessor<com.realtimeregister.model.AutoUpdateDomainNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.AutoUpdateDomainNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ChangeNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.AutoUpdateDomainNotification src, Gson gson) {
                    }
          })
                // AutoUpdateDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.AutoUpdateDomainProcess.class, new PostProcessor<com.realtimeregister.model.AutoUpdateDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.AutoUpdateDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.AutoUpdateDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.AutoUpdateDomainProcess src, Gson gson) {
                    }
          })
                // BillingNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.BillingNotification.class, new PostProcessor<com.realtimeregister.model.BillingNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.BillingNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.StringBasedNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.BillingNotification src, Gson gson) {
                    }
          })
                // BulkPushTransferProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.BulkPushTransferProcess.class, new PostProcessor<com.realtimeregister.model.BulkPushTransferProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.BulkPushTransferProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.BulkPushTransferCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.BulkPushTransferProcess src, Gson gson) {
                    }
          })
                // ChargeCustomerNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ChargeCustomerNotification.class, new PostProcessor<com.realtimeregister.model.ChargeCustomerNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ChargeCustomerNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ChargeCustomerProcessNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ChargeCustomerNotification src, Gson gson) {
                    }
          })
                // ChargeCustomerProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ChargeCustomerProcess.class, new PostProcessor<com.realtimeregister.model.ChargeCustomerProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ChargeCustomerProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ChargeCustomerCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ChargeCustomerProcess src, Gson gson) {
                    }
          })
                // CreateACMESubscriptionProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateACMESubscriptionProcess.class, new PostProcessor<com.realtimeregister.model.CreateACMESubscriptionProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateACMESubscriptionProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateACMESubscriptionCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateACMESubscriptionProcess src, Gson gson) {
                    }
          })
                // CreateApiKeyProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateApiKeyProcess.class, new PostProcessor<com.realtimeregister.model.CreateApiKeyProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateApiKeyProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateApiKeyCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateApiKeyProcess src, Gson gson) {
                    }
          })
                // CreateBrandProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateBrandProcess.class, new PostProcessor<com.realtimeregister.model.CreateBrandProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateBrandProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateBrandCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateBrandProcess src, Gson gson) {
                    }
          })
                // CreateContactProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateContactProcess.class, new PostProcessor<com.realtimeregister.model.CreateContactProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateContactProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateContactCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateContactProcess src, Gson gson) {
                    }
          })
                // CreateCustomerProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateCustomerProcess.class, new PostProcessor<com.realtimeregister.model.CreateCustomerProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateCustomerProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateCustomerCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateCustomerProcess src, Gson gson) {
                    }
          })
                // CreateDepositProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateDepositProcess.class, new PostProcessor<com.realtimeregister.model.CreateDepositProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateDepositProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateDepositCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateDepositProcess src, Gson gson) {
                    }
          })
                // CreateDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateDomainProcess.class, new PostProcessor<com.realtimeregister.model.CreateDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateDomainProcess src, Gson gson) {
                    }
          })
                // CreateHmacKeyProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateHmacKeyProcess.class, new PostProcessor<com.realtimeregister.model.CreateHmacKeyProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateHmacKeyProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateHmacKeyCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateHmacKeyProcess src, Gson gson) {
                    }
          })
                // CreateHostProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateHostProcess.class, new PostProcessor<com.realtimeregister.model.CreateHostProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateHostProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateHostCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateHostProcess src, Gson gson) {
                    }
          })
                // CreateNotificationRuleProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateNotificationRuleProcess.class, new PostProcessor<com.realtimeregister.model.CreateNotificationRuleProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateNotificationRuleProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateNotificationRuleCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateNotificationRuleProcess src, Gson gson) {
                    }
          })
                // CreateNotificationScheduleProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateNotificationScheduleProcess.class, new PostProcessor<com.realtimeregister.model.CreateNotificationScheduleProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateNotificationScheduleProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateNotificationScheduleCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateNotificationScheduleProcess src, Gson gson) {
                    }
          })
                // CreateRecoveryKeysProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateRecoveryKeysProcess.class, new PostProcessor<com.realtimeregister.model.CreateRecoveryKeysProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateRecoveryKeysProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateRecoveryKeysCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateRecoveryKeysProcess src, Gson gson) {
                    }
          })
                // CreateSiteLockAccountProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateSiteLockAccountProcess.class, new PostProcessor<com.realtimeregister.model.CreateSiteLockAccountProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateSiteLockAccountProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateSiteLockAccountCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateSiteLockAccountProcess src, Gson gson) {
                    }
          })
                // CreateSiteLockSiteProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateSiteLockSiteProcess.class, new PostProcessor<com.realtimeregister.model.CreateSiteLockSiteProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateSiteLockSiteProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateSiteLockSiteCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateSiteLockSiteProcess src, Gson gson) {
                    }
          })
                // CreateTemplateProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateTemplateProcess.class, new PostProcessor<com.realtimeregister.model.CreateTemplateProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateTemplateProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateTemplateCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateTemplateProcess src, Gson gson) {
                    }
          })
                // CreateUserProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateUserProcess.class, new PostProcessor<com.realtimeregister.model.CreateUserProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateUserProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateUserCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateUserProcess src, Gson gson) {
                    }
          })
                // CreateUserRoleProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateUserRoleProcess.class, new PostProcessor<com.realtimeregister.model.CreateUserRoleProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateUserRoleProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateUserRoleCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateUserRoleProcess src, Gson gson) {
                    }
          })
                // CreateZoneProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreateZoneProcess.class, new PostProcessor<com.realtimeregister.model.CreateZoneProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreateZoneProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreateZoneCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreateZoneProcess src, Gson gson) {
                    }
          })
                // CreditPaymentProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.CreditPaymentProcess.class, new PostProcessor<com.realtimeregister.model.CreditPaymentProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.CreditPaymentProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.CreditPaymentCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.CreditPaymentProcess src, Gson gson) {
                    }
          })
                // DeactivateCustomerProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeactivateCustomerProcess.class, new PostProcessor<com.realtimeregister.model.DeactivateCustomerProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeactivateCustomerProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeactivateCustomerProcess src, Gson gson) {
                    }
          })
                // DeactivateMFAProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeactivateMFAProcess.class, new PostProcessor<com.realtimeregister.model.DeactivateMFAProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeactivateMFAProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeactivateMFAProcess src, Gson gson) {
                    }
          })
                // DeactivateTOTPProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeactivateTOTPProcess.class, new PostProcessor<com.realtimeregister.model.DeactivateTOTPProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeactivateTOTPProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeactivateTOTPProcess src, Gson gson) {
                    }
          })
                // DeactivateUserProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeactivateUserProcess.class, new PostProcessor<com.realtimeregister.model.DeactivateUserProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeactivateUserProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeactivateUserProcess src, Gson gson) {
                    }
          })
                // DeleteACMESubscriptionProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteACMESubscriptionProcess.class, new PostProcessor<com.realtimeregister.model.DeleteACMESubscriptionProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteACMESubscriptionProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.DeleteACMESubscriptionCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteACMESubscriptionProcess src, Gson gson) {
                    }
          })
                // DeleteApiKeyProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteApiKeyProcess.class, new PostProcessor<com.realtimeregister.model.DeleteApiKeyProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteApiKeyProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteApiKeyProcess src, Gson gson) {
                    }
          })
                // DeleteBrandProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteBrandProcess.class, new PostProcessor<com.realtimeregister.model.DeleteBrandProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteBrandProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteBrandProcess src, Gson gson) {
                    }
          })
                // DeleteContactProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteContactProcess.class, new PostProcessor<com.realtimeregister.model.DeleteContactProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteContactProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteContactProcess src, Gson gson) {
                    }
          })
                // DeleteContactRegistryAccountProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteContactRegistryAccountProcess.class, new PostProcessor<com.realtimeregister.model.DeleteContactRegistryAccountProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteContactRegistryAccountProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.DeleteContactRegistryAccountCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteContactRegistryAccountProcess src, Gson gson) {
                    }
          })
                // DeleteDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteDomainProcess.class, new PostProcessor<com.realtimeregister.model.DeleteDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteDomainProcess src, Gson gson) {
                    }
          })
                // DeleteHostProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteHostProcess.class, new PostProcessor<com.realtimeregister.model.DeleteHostProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteHostProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteHostProcess src, Gson gson) {
                    }
          })
                // DeleteNotificationRuleProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteNotificationRuleProcess.class, new PostProcessor<com.realtimeregister.model.DeleteNotificationRuleProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteNotificationRuleProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteNotificationRuleProcess src, Gson gson) {
                    }
          })
                // DeleteNotificationScheduleProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteNotificationScheduleProcess.class, new PostProcessor<com.realtimeregister.model.DeleteNotificationScheduleProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteNotificationScheduleProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteNotificationScheduleProcess src, Gson gson) {
                    }
          })
                // DeleteSiteLockAccountProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteSiteLockAccountProcess.class, new PostProcessor<com.realtimeregister.model.DeleteSiteLockAccountProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteSiteLockAccountProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteSiteLockAccountProcess src, Gson gson) {
                    }
          })
                // DeleteSiteLockSiteProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteSiteLockSiteProcess.class, new PostProcessor<com.realtimeregister.model.DeleteSiteLockSiteProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteSiteLockSiteProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteSiteLockSiteProcess src, Gson gson) {
                    }
          })
                // DeleteTemplateProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteTemplateProcess.class, new PostProcessor<com.realtimeregister.model.DeleteTemplateProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteTemplateProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteTemplateProcess src, Gson gson) {
                    }
          })
                // DeleteUserRoleProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteUserRoleProcess.class, new PostProcessor<com.realtimeregister.model.DeleteUserRoleProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteUserRoleProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteUserRoleProcess src, Gson gson) {
                    }
          })
                // DeleteWebAuthnProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteWebAuthnProcess.class, new PostProcessor<com.realtimeregister.model.DeleteWebAuthnProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteWebAuthnProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteWebAuthnProcess src, Gson gson) {
                    }
          })
                // DeleteZoneProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DeleteZoneProcess.class, new PostProcessor<com.realtimeregister.model.DeleteZoneProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DeleteZoneProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DeleteZoneProcess src, Gson gson) {
                    }
          })
                // DnsZoneNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DnsZoneNotification.class, new PostProcessor<com.realtimeregister.model.DnsZoneNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DnsZoneNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.DnsZoneNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DnsZoneNotification src, Gson gson) {
                    }
          })
                // DomainExpiryReportNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.DomainExpiryReportNotification.class, new PostProcessor<com.realtimeregister.model.DomainExpiryReportNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.DomainExpiryReportNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.DomainExpiryNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.DomainExpiryReportNotification src, Gson gson) {
                    }
          })
                // IcannRdeDepositNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.IcannRdeDepositNotification.class, new PostProcessor<com.realtimeregister.model.IcannRdeDepositNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.IcannRdeDepositNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.IcannRdeDepositNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.IcannRdeDepositNotification src, Gson gson) {
                    }
          })
                // ImportCertificateProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ImportCertificateProcess.class, new PostProcessor<com.realtimeregister.model.ImportCertificateProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ImportCertificateProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ImportCertificateCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ImportCertificateProcess src, Gson gson) {
                    }
          })
                // IncomingTransferDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.IncomingTransferDomainProcess.class, new PostProcessor<com.realtimeregister.model.IncomingTransferDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.IncomingTransferDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.IncomingTransferDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.IncomingTransferDomainProcess src, Gson gson) {
                    }
          })
                // InternalOutgoingTransferDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.InternalOutgoingTransferDomainProcess.class, new PostProcessor<com.realtimeregister.model.InternalOutgoingTransferDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.InternalOutgoingTransferDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.InternalOutgoingTransferDomainProcess src, Gson gson) {
                    }
          })
                // InternalTransferDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.InternalTransferDomainProcess.class, new PostProcessor<com.realtimeregister.model.InternalTransferDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.InternalTransferDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.InternalTransferDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.InternalTransferDomainProcess src, Gson gson) {
                    }
          })
                // InvalidBrandNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.InvalidBrandNotification.class, new PostProcessor<com.realtimeregister.model.InvalidBrandNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.InvalidBrandNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.InvalidBrandNotificationReportPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.InvalidBrandNotification src, Gson gson) {
                    }
          })
                // KeyRolloverZoneProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.KeyRolloverZoneProcess.class, new PostProcessor<com.realtimeregister.model.KeyRolloverZoneProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.KeyRolloverZoneProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.KeyRolloverZoneProcess src, Gson gson) {
                    }
          })
                // NegativeBalanceReachedProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.NegativeBalanceReachedProcess.class, new PostProcessor<com.realtimeregister.model.NegativeBalanceReachedProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.NegativeBalanceReachedProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.NegativeBalanceReachedProcess src, Gson gson) {
                    }
          })
                // NotificationReport narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.NotificationReport.class, new PostProcessor<com.realtimeregister.model.NotificationReport>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.NotificationReport result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.NotificationReportPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.NotificationReport src, Gson gson) {
                    }
          })
                // OutgoingTransferDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.OutgoingTransferDomainProcess.class, new PostProcessor<com.realtimeregister.model.OutgoingTransferDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.OutgoingTransferDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.OutgoingTransferDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.OutgoingTransferDomainProcess src, Gson gson) {
                    }
          })
                // ProviderBalanceNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ProviderBalanceNotification.class, new PostProcessor<com.realtimeregister.model.ProviderBalanceNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ProviderBalanceNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.BalanceNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ProviderBalanceNotification src, Gson gson) {
                    }
          })
                // ProviderNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ProviderNotification.class, new PostProcessor<com.realtimeregister.model.ProviderNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ProviderNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ProviderNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ProviderNotification src, Gson gson) {
                    }
          })
                // PushTransferDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.PushTransferDomainProcess.class, new PostProcessor<com.realtimeregister.model.PushTransferDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.PushTransferDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.PushTransferDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.PushTransferDomainProcess src, Gson gson) {
                    }
          })
                // RefundBillableNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.RefundBillableNotification.class, new PostProcessor<com.realtimeregister.model.RefundBillableNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.RefundBillableNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.RefundProcessesNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.RefundBillableNotification src, Gson gson) {
                    }
          })
                // ReissueCertificateProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ReissueCertificateProcess.class, new PostProcessor<com.realtimeregister.model.ReissueCertificateProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ReissueCertificateProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ReissueCertificateCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ReissueCertificateProcess src, Gson gson) {
                    }
          })
                // RenewACMESubscriptionProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.RenewACMESubscriptionProcess.class, new PostProcessor<com.realtimeregister.model.RenewACMESubscriptionProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.RenewACMESubscriptionProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.RenewACMESubscriptionCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.RenewACMESubscriptionProcess src, Gson gson) {
                    }
          })
                // RenewCertificateProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.RenewCertificateProcess.class, new PostProcessor<com.realtimeregister.model.RenewCertificateProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.RenewCertificateProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.RenewCertificateCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.RenewCertificateProcess src, Gson gson) {
                    }
          })
                // RenewDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.RenewDomainProcess.class, new PostProcessor<com.realtimeregister.model.RenewDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.RenewDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.RenewDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.RenewDomainProcess src, Gson gson) {
                    }
          })
                // RenewSiteLockSiteProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.RenewSiteLockSiteProcess.class, new PostProcessor<com.realtimeregister.model.RenewSiteLockSiteProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.RenewSiteLockSiteProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.RenewSiteLockSiteProcess src, Gson gson) {
                    }
          })
                // RequestCertificateProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.RequestCertificateProcess.class, new PostProcessor<com.realtimeregister.model.RequestCertificateProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.RequestCertificateProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.RequestCertificateCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.RequestCertificateProcess src, Gson gson) {
                    }
          })
                // ResetSiteLockAccountPasswordProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ResetSiteLockAccountPasswordProcess.class, new PostProcessor<com.realtimeregister.model.ResetSiteLockAccountPasswordProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ResetSiteLockAccountPasswordProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ResetSiteLockAccountPasswordCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ResetSiteLockAccountPasswordProcess src, Gson gson) {
                    }
          })
                // ResetUserPasswordProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ResetUserPasswordProcess.class, new PostProcessor<com.realtimeregister.model.ResetUserPasswordProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ResetUserPasswordProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ResetUserPasswordProcess src, Gson gson) {
                    }
          })
                // RestoreDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.RestoreDomainProcess.class, new PostProcessor<com.realtimeregister.model.RestoreDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.RestoreDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.RestoreDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.RestoreDomainProcess src, Gson gson) {
                    }
          })
                // RevokeCertificateProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.RevokeCertificateProcess.class, new PostProcessor<com.realtimeregister.model.RevokeCertificateProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.RevokeCertificateProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.RevokeCertificateCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.RevokeCertificateProcess src, Gson gson) {
                    }
          })
                // RevokeCustomerProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.RevokeCustomerProcess.class, new PostProcessor<com.realtimeregister.model.RevokeCustomerProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.RevokeCustomerProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.RevokeCustomerProcess src, Gson gson) {
                    }
          })
                // SetCustomerMinimumDepositAmountProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SetCustomerMinimumDepositAmountProcess.class, new PostProcessor<com.realtimeregister.model.SetCustomerMinimumDepositAmountProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SetCustomerMinimumDepositAmountProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.SetCustomerMinimumDepositAmountCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SetCustomerMinimumDepositAmountProcess src, Gson gson) {
                    }
          })
                // SetCustomerWatermarksProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SetCustomerWatermarksProcess.class, new PostProcessor<com.realtimeregister.model.SetCustomerWatermarksProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SetCustomerWatermarksProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.SetCustomerWatermarksCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SetCustomerWatermarksProcess src, Gson gson) {
                    }
          })
                // SetNegativeBalanceProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SetNegativeBalanceProcess.class, new PostProcessor<com.realtimeregister.model.SetNegativeBalanceProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SetNegativeBalanceProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.SetNegativeBalanceCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SetNegativeBalanceProcess src, Gson gson) {
                    }
          })
                // SetupTOTPProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SetupTOTPProcess.class, new PostProcessor<com.realtimeregister.model.SetupTOTPProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SetupTOTPProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.SetupTOTPCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SetupTOTPProcess src, Gson gson) {
                    }
          })
                // SignCustomerContractProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SignCustomerContractProcess.class, new PostProcessor<com.realtimeregister.model.SignCustomerContractProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SignCustomerContractProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.SignCustomerContractCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SignCustomerContractProcess src, Gson gson) {
                    }
          })
                // SiteLockSiteRenewalReportNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SiteLockSiteRenewalReportNotification.class, new PostProcessor<com.realtimeregister.model.SiteLockSiteRenewalReportNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SiteLockSiteRenewalReportNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.SiteLockSiteRenewalNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SiteLockSiteRenewalReportNotification src, Gson gson) {
                    }
          })
                // SplitContactProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SplitContactProcess.class, new PostProcessor<com.realtimeregister.model.SplitContactProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SplitContactProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.SplitContactCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SplitContactProcess src, Gson gson) {
                    }
          })
                // SslCertificateExpiryReportNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SslCertificateExpiryReportNotification.class, new PostProcessor<com.realtimeregister.model.SslCertificateExpiryReportNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SslCertificateExpiryReportNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.SslCertificateExpiryNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SslCertificateExpiryReportNotification src, Gson gson) {
                    }
          })
                // SyncContactProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SyncContactProcess.class, new PostProcessor<com.realtimeregister.model.SyncContactProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SyncContactProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.SyncContactCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SyncContactProcess src, Gson gson) {
                    }
          })
                // SyncDomainNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SyncDomainNotification.class, new PostProcessor<com.realtimeregister.model.SyncDomainNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SyncDomainNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ChangeNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SyncDomainNotification src, Gson gson) {
                    }
          })
                // SyncDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SyncDomainProcess.class, new PostProcessor<com.realtimeregister.model.SyncDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SyncDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.SyncDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SyncDomainProcess src, Gson gson) {
                    }
          })
                // SyncHostNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SyncHostNotification.class, new PostProcessor<com.realtimeregister.model.SyncHostNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SyncHostNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ChangeNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SyncHostNotification src, Gson gson) {
                    }
          })
                // SyncHostProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.SyncHostProcess.class, new PostProcessor<com.realtimeregister.model.SyncHostProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.SyncHostProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.SyncHostProcess src, Gson gson) {
                    }
          })
                // TransferDomainNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.TransferDomainNotification.class, new PostProcessor<com.realtimeregister.model.TransferDomainNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.TransferDomainNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ChangeNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.TransferDomainNotification src, Gson gson) {
                    }
          })
                // UpdateACMESubscriptionProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateACMESubscriptionProcess.class, new PostProcessor<com.realtimeregister.model.UpdateACMESubscriptionProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateACMESubscriptionProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateACMESubscriptionCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateACMESubscriptionProcess src, Gson gson) {
                    }
          })
                // UpdateBrandProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateBrandProcess.class, new PostProcessor<com.realtimeregister.model.UpdateBrandProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateBrandProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateBrandCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateBrandProcess src, Gson gson) {
                    }
          })
                // UpdateBrandTemplateProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateBrandTemplateProcess.class, new PostProcessor<com.realtimeregister.model.UpdateBrandTemplateProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateBrandTemplateProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateBrandTemplateCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateBrandTemplateProcess src, Gson gson) {
                    }
          })
                // UpdateContactNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateContactNotification.class, new PostProcessor<com.realtimeregister.model.UpdateContactNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateContactNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ChangeNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateContactNotification src, Gson gson) {
                    }
          })
                // UpdateContactProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateContactProcess.class, new PostProcessor<com.realtimeregister.model.UpdateContactProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateContactProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateContactCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateContactProcess src, Gson gson) {
                    }
          })
                // UpdateContactRegistryPropertiesProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateContactRegistryPropertiesProcess.class, new PostProcessor<com.realtimeregister.model.UpdateContactRegistryPropertiesProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateContactRegistryPropertiesProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateContactRegistryPropertiesCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateContactRegistryPropertiesProcess src, Gson gson) {
                    }
          })
                // UpdateCustomerNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateCustomerNotification.class, new PostProcessor<com.realtimeregister.model.UpdateCustomerNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateCustomerNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ChangeNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateCustomerNotification src, Gson gson) {
                    }
          })
                // UpdateCustomerProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateCustomerProcess.class, new PostProcessor<com.realtimeregister.model.UpdateCustomerProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateCustomerProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateCustomerCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateCustomerProcess src, Gson gson) {
                    }
          })
                // UpdateDomainProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateDomainProcess.class, new PostProcessor<com.realtimeregister.model.UpdateDomainProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateDomainProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateDomainCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateDomainProcess src, Gson gson) {
                    }
          })
                // UpdateHostProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateHostProcess.class, new PostProcessor<com.realtimeregister.model.UpdateHostProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateHostProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateHostCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateHostProcess src, Gson gson) {
                    }
          })
                // UpdateNotificationRuleProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateNotificationRuleProcess.class, new PostProcessor<com.realtimeregister.model.UpdateNotificationRuleProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateNotificationRuleProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateNotificationRuleCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateNotificationRuleProcess src, Gson gson) {
                    }
          })
                // UpdateNotificationScheduleProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateNotificationScheduleProcess.class, new PostProcessor<com.realtimeregister.model.UpdateNotificationScheduleProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateNotificationScheduleProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateNotificationScheduleCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateNotificationScheduleProcess src, Gson gson) {
                    }
          })
                // UpdatePrivacyContactProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdatePrivacyContactProcess.class, new PostProcessor<com.realtimeregister.model.UpdatePrivacyContactProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdatePrivacyContactProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, Object.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdatePrivacyContactProcess src, Gson gson) {
                    }
          })
                // UpdateSiteLockSiteProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateSiteLockSiteProcess.class, new PostProcessor<com.realtimeregister.model.UpdateSiteLockSiteProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateSiteLockSiteProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateSiteLockSiteCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateSiteLockSiteProcess src, Gson gson) {
                    }
          })
                // UpdateTemplateProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateTemplateProcess.class, new PostProcessor<com.realtimeregister.model.UpdateTemplateProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateTemplateProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateTemplateCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateTemplateProcess src, Gson gson) {
                    }
          })
                // UpdateUserNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateUserNotification.class, new PostProcessor<com.realtimeregister.model.UpdateUserNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateUserNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ChangeNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateUserNotification src, Gson gson) {
                    }
          })
                // UpdateUserProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateUserProcess.class, new PostProcessor<com.realtimeregister.model.UpdateUserProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateUserProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateUserCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateUserProcess src, Gson gson) {
                    }
          })
                // UpdateUserRoleProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateUserRoleProcess.class, new PostProcessor<com.realtimeregister.model.UpdateUserRoleProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateUserRoleProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateUserRoleCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateUserRoleProcess src, Gson gson) {
                    }
          })
                // UpdateZoneProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UpdateZoneProcess.class, new PostProcessor<com.realtimeregister.model.UpdateZoneProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UpdateZoneProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.UpdateZoneCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UpdateZoneProcess src, Gson gson) {
                    }
          })
                // UserPasswordResetNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.UserPasswordResetNotification.class, new PostProcessor<com.realtimeregister.model.UserPasswordResetNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.UserPasswordResetNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ChangeNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.UserPasswordResetNotification src, Gson gson) {
                    }
          })
                // ValidateACMESubscriptionProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ValidateACMESubscriptionProcess.class, new PostProcessor<com.realtimeregister.model.ValidateACMESubscriptionProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ValidateACMESubscriptionProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ValidateACMESubscriptionCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ValidateACMESubscriptionProcess src, Gson gson) {
                    }
          })
                // ValidateContactNotification narrows the parent's `payload`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ValidateContactNotification.class, new PostProcessor<com.realtimeregister.model.ValidateContactNotification>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ValidateContactNotification result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("payload");
                        result.setPayload(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ValidateContactNotificationPayload.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ValidateContactNotification src, Gson gson) {
                    }
          })
                // ValidateContactProcess narrows the parent's `command`, which the parent's field
                // holds; reflection read it as the parent's type, so read it
                // again as this one. Registered on the class, it covers its subclasses too.
                .registerPostProcessor(com.realtimeregister.model.ValidateContactProcess.class, new PostProcessor<com.realtimeregister.model.ValidateContactProcess>() {
                    @Override
                    public void postDeserialize(com.realtimeregister.model.ValidateContactProcess result, JsonElement src, Gson gson) {
                        JsonElement value = src.getAsJsonObject().get("command");
                        result.setCommand(value == null ? null : gson.fromJson(value, com.realtimeregister.model.ValidateContactCommand.class));
                    }

                    @Override
                    public void postSerialize(JsonElement result, com.realtimeregister.model.ValidateContactProcess src, Gson gson) {
                    }
          })
        ;
        GsonBuilder builder = fireBuilder.createGsonBuilder();
        return builder;
    }

    // null when the field is absent - a `fields` selection need not name it
    private static String getDiscriminatorValue(JsonElement readElement, String discriminatorField) {
        JsonElement element = readElement.getAsJsonObject().get(discriminatorField);
        return element == null || !element.isJsonPrimitive() ? null : element.getAsString();
    }

    /**
     * Returns the Java class that implements the OpenAPI schema for the specified discriminator value.
     *
     * {@code declared} itself when the value is absent, unknown to this client, or
     * maps to a class that is not a {@code declared}. The api adds types (a new notification
     * type), and a client that refused to read one could never get past it in a queue; the
     * declared class reads the fields it knows and ignores the rest. A value mapped to the
     * declared class itself (Notification maps "Notification" to itself) lands here too.
     *
     * @param classByDiscriminatorValue The map of discriminator values to Java classes.
     * @param discriminatorValue The value of the OpenAPI discriminator in the input data.
     * @param declared The class the value is read as.
     * @return The Java class that implements the OpenAPI schema
     */
    private static Class getClassByDiscriminator(Map classByDiscriminatorValue, String discriminatorValue, Class declared) {
        Class clazz = discriminatorValue == null ? null
                : (Class) classByDiscriminatorValue.get(discriminatorValue);
        return clazz != null && declared.isAssignableFrom(clazz) ? clazz : declared;
    }

    static {
        GsonBuilder gsonBuilder = createGson();
        gsonBuilder.registerTypeAdapter(OffsetDateTime.class, new OffsetDateTimeTypeAdapter());
        gsonBuilder.registerTypeAdapter(byte[].class, new ByteArrayAdapter());
        // a number in an untyped value (Process.command, Notification.payload) is a
        // Long when it is integral and a Double otherwise - gson's default reads every one as
        // a Double, which turns a certificate id into 5.002134211E9 
        gsonBuilder.setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE);
        com.realtimeregister.model.ModelAdapters.register(gsonBuilder);
        gson = gsonBuilder.create();
        requests = gsonBuilder.registerTypeAdapterFactory(new RefuseUnrecognized()).create();
    }

    /**
     * Every enum reads a value it does not know as its UNRECOGNIZED, which keeps an answer
     * readable and serializes for a cache. Sent back - a read-modify-write of a model holding
     * one - it would put a value into the request the api never sent, so the gson that writes
     * a request refuses the member itself.
     */
    private static final class RefuseUnrecognized implements com.google.gson.TypeAdapterFactory {
        @Override
        public <T> TypeAdapter<T> create(Gson gson, com.google.gson.reflect.TypeToken<T> type) {
            if (!type.getRawType().isEnum()) {
                return null;
            }
            final TypeAdapter<T> delegate = gson.getDelegateAdapter(this, type);
            return new TypeAdapter<T>() {
                @Override
                public void write(JsonWriter out, T value) throws IOException {
                    Extras.refuseUnrecognized(value);
                    delegate.write(out, value);
                }

                @Override
                public T read(JsonReader in) throws IOException {
                    return delegate.read(in);
                }
            };
        }
    }

    /**
     * The client's gson.
     *
     * @return the gson
     * @hidden
     */
    public static Gson getGson() {
        return gson;
    }

    /**
     * Serialize the given Java object into JSON string.
     *
     * @param obj Object
     * @return String representation of the JSON
     */
    static String serialize(Object obj) {
        return requests.toJson(obj);
    }

    /** {@link #serialize}, as a json tree. */
    static JsonElement serializeToTree(Object obj) {
        return requests.toJsonTree(obj);
    }

    /**
     * Deserialize the given JSON string to Java object.
     *
     * @param <T>        Type
     * @param body       The JSON string
     * @param returnType The type to deserialize into
     * @return The deserialized Java object
     */
    @SuppressWarnings("unchecked")
    static <T> T deserialize(String body, Type returnType) {
        try {
            return gson.fromJson(body, returnType);
        } catch (JsonParseException e) {
            // a String answer that is not json is the body itself
            if (returnType.equals(String.class)) {
                return (T) body;
            }
            throw e;
        }
    }

    /**
     * Deserialize the given JSON InputStream to a Java object.
     *
     * @param <T>         Type
     * @param inputStream The JSON InputStream
     * @param returnType  The type to deserialize into
     * @return The deserialized Java object
     */
    static <T> T deserialize(InputStream inputStream, Type returnType) throws IOException {
        try (InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
            return gson.fromJson(reader, returnType);
        }
    }

    /**
     * Gson TypeAdapter for Byte Array type
     */
    static class ByteArrayAdapter extends TypeAdapter<byte[]> {

        // format: byte - the caller deals in bytes, the wire in base64: written encoded,
        // read decoded (strictly: a value that is not base64 fails the read)
        @Override
        public void write(JsonWriter out, byte[] value) throws IOException {
            if (value == null) {
                out.nullValue();
            } else {
                out.value(ByteString.of(value).base64());
            }
        }

        @Override
        public byte[] read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String bytesAsBase64 = in.nextString();
                    try {
                        return Extras.decodeBase64(bytesAsBase64.getBytes(java.nio.charset.StandardCharsets.US_ASCII));
                    } catch (IllegalArgumentException notBase64) {
                        throw new JsonParseException("a format: byte value is not base64 (" + notBase64.getMessage() + ")", notBase64);
                    }
            }
        }
    }

    /**
     * Gson TypeAdapter for JSR310 OffsetDateTime type
     */
    static class OffsetDateTimeTypeAdapter extends TypeAdapter<OffsetDateTime> {

        private final DateTimeFormatter formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;

        @Override
        public void write(JsonWriter out, OffsetDateTime date) throws IOException {
            if (date == null) {
                out.nullValue();
            } else {
                out.value(formatter.format(date));
            }
        }

        @Override
        public OffsetDateTime read(JsonReader in) throws IOException {
            switch (in.peek()) {
                case NULL:
                    in.nextNull();
                    return null;
                default:
                    String date = in.nextString();
                    if (date.endsWith("+0000")) {
                        date = date.substring(0, date.length()-5) + "Z";
                    }
                    return OffsetDateTime.parse(date, formatter);
            }
        }
    }
}
