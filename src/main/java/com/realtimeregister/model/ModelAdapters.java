package com.realtimeregister.model;

import com.google.gson.GsonBuilder;

/**
 * Internal: hands the models' gson type adapters, which are package-private, to the client's
 * gson in {@code com.realtimeregister}. Not for callers; the one json entry point is
 * {@link Notification#fromJson(String)}.
 *
 * @hidden
 */
public final class ModelAdapters {

  private ModelAdapters() {
  }

  /**
   * Registers every model's type adapter factory.
   *
   * @param builder the client's gson builder
   * @hidden
   */
  public static void register(GsonBuilder builder) {

    builder.registerTypeAdapterFactory(new AbuseDomainNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AbuseDomainNotificationIndicator.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AbuseDomainNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AcmeCredentials.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AcmeSubscription.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AcmeSubscriptionExpiryNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AcmeSubscriptionExpiryReportNotification.CustomTypeAdapterFactory());





    builder.registerTypeAdapterFactory(new AcmeSubscriptionNotification.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new AcmeSubscriptionPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AcmeSubscriptionsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ActivateCustomerProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ActivateUserProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AddContactRegistryPropertiesCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AddContactRegistryPropertiesProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AddWebAuthnCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AddWebAuthnProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AllotMarketingCreditCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AllotMarketingCreditProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AuthKeyResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AuthcodeInvalidDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AutoDeleteDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AutoRenewDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AutoRenewDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AutoUpdateDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AutoUpdateDomainNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new AutoUpdateDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new BalanceEntry.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new BalanceNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new BillableAcknowledgmentNeededDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new BillingNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Brand.CustomTypeAdapterFactory());





    builder.registerTypeAdapterFactory(new BrandLocale.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new BrandTemplate.CustomTypeAdapterFactory());





    builder.registerTypeAdapterFactory(new BrandTemplateMedia.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new BrandTemplatePreview.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new BrandTemplatesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new BrandsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new BulkPushTransferCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new BulkPushTransferProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Certificate.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CertificateApprover.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CertificateDcv.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new CertificateResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CertificatesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ChangeNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ChargeCustomerCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ChargeCustomerCommandBillable.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ChargeCustomerNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ChargeCustomerProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ChargeCustomerProcessNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CheckDomainResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CommandBillable.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CommandZone.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ConstraintViolationDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Contact.CustomTypeAdapterFactory());





    builder.registerTypeAdapterFactory(new ContactInfo.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new ContactRegistryAccount.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ContactRestrictions.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ContactUpdateValidationDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ContactValidation.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ContactValidationCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ContactVerification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ContactVerificationCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ContactsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CountriesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Country.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new CreateACMESubscriptionCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateACMESubscriptionProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateApiKeyCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateApiKeyProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateBrandCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateBrandProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateContactCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateContactProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateCustomerCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateCustomerProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateDepositCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateDepositProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateDnsZoneResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateDomainNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateDomainResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateHmacKeyCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateHmacKeyProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateHostCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateHostProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateNotificationRuleCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateNotificationRuleCommandMethod.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateNotificationRuleProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateNotificationScheduleCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateNotificationScheduleProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateRecoveryKeysCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateRecoveryKeysProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateSiteLockAccountCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateSiteLockAccountProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateSiteLockSiteCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateSiteLockSiteProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateTemplateCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateTemplateProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateUserCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateUserProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateUserRoleCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateUserRoleProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateZoneCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreateZoneProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreditInfo.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreditInfoAccount.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreditPaymentCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CreditPaymentProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new CsrInfoResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Customer.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new DeactivateCustomerProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeactivateMFAProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeactivateTOTPProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeactivateUserProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DecodeCsrCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteACMESubscriptionCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteACMESubscriptionProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteApiKeyProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteBrandProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteContactProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteContactRegistryAccountCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteContactRegistryAccountProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteHostProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteNotificationRuleProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteNotificationScheduleProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteSiteLockAccountProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteSiteLockSiteProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteTemplateProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteUserRoleProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteWebAuthnProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DeleteZoneProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DepositTooSmallDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DnsConfigurationDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DnsRecord.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DnsRecordCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DnsTemplate.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new DnsTemplatesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DnsZone.CustomTypeAdapterFactory());





    builder.registerTypeAdapterFactory(new DnsZoneNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DnsZoneNotificationPayload.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new DnsZoneQueryCount.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DnsZoneStats.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new DnsZonesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Domain.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DomainCommandDsData.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DomainCommandKeyData.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DomainContact.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DomainContactInfo.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DomainExpiryNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DomainExpiryReportNotification.CustomTypeAdapterFactory());





    builder.registerTypeAdapterFactory(new DomainInfo.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new DomainResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DomainSyntax.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DomainZone.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DomainsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DsData.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new DsDataInfo.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ExchangeRate.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new FinancialTransaction.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new FinancialTransactionsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new GenerateAuthKeyCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Host.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new HostAddress.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new HostAddressInfo.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new HostAddressLimits.CustomTypeAdapterFactory());





    builder.registerTypeAdapterFactory(new HostInfo.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new HostRestrictionsResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new HostsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new IcannRdeDepositNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new IcannRdeDepositNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ImportCertificateCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ImportCertificateProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new IncomingTransferDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new IncomingTransferDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new InsufficientCreditDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new InternalOutgoingTransferDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new InternalSRSDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new InternalTransferDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new InternalTransferDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new InvalidBrandNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new InvalidBrandNotificationReportPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new InvalidCSRDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new InvalidMessage.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new KeyData.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new KeyDataInfo.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new KeyRolloverZoneProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new LanguageCode.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new LaunchPhase.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new MetadataProperty.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new NameserverRestrictions.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new NegativeBalanceReachedProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new NoContractDetails.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new NotificationPoll.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new NotificationReport.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new NotificationReportPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new NotificationsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ObjectDoesNotExist.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ObjectExists.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ObjectStatusProhibitsOperation.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new OutgoingTransferDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new OutgoingTransferDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Pagination.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new PremiumDomainChangePriceNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Price.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new PriceChange.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new PriceList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ProcessBillable.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ProcessDetails.CustomTypeAdapterFactory());





    builder.registerTypeAdapterFactory(new ProcessLog.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new ProcessStatusProhibitsResume.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ProcessesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Promo.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Provider.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ProviderBalanceNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ProviderConnectionDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ProviderDowntime.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new ProviderDowntimesList.CustomTypeAdapterFactory());




    builder.registerTypeAdapterFactory(new ProviderNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ProviderNotificationPayload.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new ProviderUnavailable.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ProvidersList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new PushTransferDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new PushTransferDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Quote.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new QuoteBillable.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new QuoteResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RefundBillableNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RefundProcessesNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RegistrantRestrictions.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Registry.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RegistryAccount.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new RegistryAccountsList.CustomTypeAdapterFactory());



    builder.registerTypeAdapterFactory(new ReissueCertificateCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ReissueCertificateProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RenewACMESubscriptionCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RenewACMESubscriptionProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RenewCertificateCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RenewCertificateProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RenewDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RenewDomainNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RenewDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RenewSiteLockSiteProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RequestCertificateCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RequestCertificateProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ResendCertificateRequestCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ResetSiteLockAccountPasswordCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ResetSiteLockAccountPasswordProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ResetUserPasswordProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RestoreDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RestoreDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RevokeCertificateCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RevokeCertificateProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new RevokeCustomerProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ScheduleValidationCallCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SendSubscriberAgreementCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SetCustomerMinimumDepositAmountCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SetCustomerMinimumDepositAmountProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SetCustomerWatermarksCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SetCustomerWatermarksProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SetNegativeBalanceCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SetNegativeBalanceProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SetupTOTPCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SetupTOTPProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SignCustomerContractCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SignCustomerContractProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SiteLockAccount.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new SiteLockAccountsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SiteLockAddOn.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SiteLockSite.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new SiteLockSitePayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SiteLockSiteRenewalNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SiteLockSiteRenewalReportNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SiteLockSitesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SiteLockSsoResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseAcmeSubscription.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseAcmeSubscriptionsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseBrand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseBrandTemplate.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseBrandTemplatesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseBrandsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseCertificate.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseCertificatesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseContact.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseContactsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseCountriesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseCountry.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseCustomer.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseDnsTemplate.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseDnsTemplatesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseDnsZone.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseDnsZoneStats.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseDnsZonesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseDomain.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseDomainsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseFinancialTransaction.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseFinancialTransactionsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseHost.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseHostsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseNotificationsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseProcessInfo.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseProcessesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseProviderDowntime.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseProviderDowntimesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseProvidersList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseRegistry.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseRegistryAccount.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseRegistryAccountsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseSiteLockAccount.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseSiteLockAccountsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseSiteLockSite.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseSiteLockSitesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseSslProduct.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseSslProductsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseValidationCategoriesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SparseValidationCategory.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SplitContactCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SplitContactProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SrsConstraintViolation.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SslCertificateExpiryNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SslCertificateExpiryReportNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SslCertificateNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SslCertificatePayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SslDcvValidationResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SslProduct.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new SslProductsList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SslValidationResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new StringBasedNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SyncContactCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SyncContactProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SyncDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SyncDomainNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SyncDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SyncHostNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new SyncHostProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new Tld.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new TldInfo.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new TldMetadata.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new TransactionBillable.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new TransferDomainNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new TransferDomainResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UnrecognizedPropertyDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UnsupportedTld.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateACMESubscriptionCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateACMESubscriptionProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateBrandCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateBrandProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateBrandTemplateCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateBrandTemplateProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateContactCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateContactNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateContactProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateContactRegistryPropertiesCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateContactRegistryPropertiesProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateCustomerCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateCustomerNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateCustomerProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateDomainCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateDomainCommandZone.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateDomainProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateHostCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateHostProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateNotificationRuleCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateNotificationRuleCommandMethod.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateNotificationRuleProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateNotificationScheduleCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateNotificationScheduleProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdatePriceGroupNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdatePrivacyContactProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateSiteLockSiteCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateSiteLockSiteProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateTemplateCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateTemplateProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateUserCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateUserNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateUserProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateUserRoleCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateUserRoleProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateZoneCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UpdateZoneProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new UserPasswordResetNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ValidateACMESubscriptionCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ValidateACMESubscriptionProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ValidateContactCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ValidateContactNotification.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ValidateContactNotificationPayload.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ValidateContactProcess.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ValidateContactVerificationCommand.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ValidationCategoriesList.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ValidationCategory.CustomTypeAdapterFactory());






    builder.registerTypeAdapterFactory(new ValidationDetails.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new ValidationTerms.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new VerificationRequirement.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new WarningResponse.CustomTypeAdapterFactory());


    builder.registerTypeAdapterFactory(new WebhookSettings.CustomTypeAdapterFactory());

  }
}
