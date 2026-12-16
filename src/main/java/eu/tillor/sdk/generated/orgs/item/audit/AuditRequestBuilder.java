package eu.tillor.sdk.generated.orgs.item.audit;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.EventLogWithRelationsPage;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.audit.entries.EntriesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.audit.export.ExportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.audit.integrity.IntegrityRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.audit.item.AuditItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/audit
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AuditRequestBuilder extends BaseRequestBuilder {
    /**
     * The entries property
     * @return a {@link EntriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EntriesRequestBuilder entries() {
        return new EntriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The export property
     * @return a {@link ExportRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExportRequestBuilder export() {
        return new ExportRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The integrity property
     * @return a {@link IntegrityRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IntegrityRequestBuilder integrity() {
        return new IntegrityRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.audit.item collection
     * @param id Unique identifier of the item
     * @return a {@link AuditItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AuditItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new AuditItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link AuditRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AuditRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/audit{?accessControllerId*,accessMethodId*,accessPointId*,actorApiKeyId*,actorAutomationId*,actorAutomationName*,actorAutomationRunId*,actorImpersonatedById*,actorKind*,actorOauthClientId*,apiKeyId*,attachmentId*,auditLogId*,automationId*,bookingClosureId*,bookingExtraId*,bookingPromoCodeId*,bookingRateId*,commentId*,contactId*,controllerGroupId*,controllerId*,controllerPaymentPointId*,controllerTariffPlanId*,createdAt*,customEnumId*,customFieldDefinitionId*,customerCommunicationSettingsId*,customerId*,customerInvoicingSettingsId*,customerLedgerOpeningBalanceId*,documentId*,hasAccessController*,hasAccessMethod*,hasAccessPoint*,hasAttachments*,hasAutomation*,hasBookingClosure*,hasBookingExtra*,hasBookingPromoCode*,hasBookingRate*,hasComment*,hasContact*,hasController*,hasControllerGroup*,hasControllerPaymentPoint*,hasControllerTariffPlan*,hasCustomEnum*,hasCustomFieldDefinition*,hasCustomer*,hasCustomerCommunicationSettings*,hasCustomerInvoicingSettings*,hasCustomerLedgerOpeningBalance*,hasDocument*,hasIdentityDocumentScan*,hasInboxTag*,hasInvoice*,hasMandate*,hasMeter*,hasMeterCabinet*,hasMeterReading*,hasNfcTag*,hasNfcTagDisplayName*,hasNoAccessController*,hasNoAccessMethod*,hasNoAccessPoint*,hasNoAttachments*,hasNoAutomation*,hasNoBookingClosure*,hasNoBookingExtra*,hasNoBookingPromoCode*,hasNoBookingRate*,hasNoComment*,hasNoContact*,hasNoController*,hasNoControllerGroup*,hasNoControllerPaymentPoint*,hasNoControllerTariffPlan*,hasNoCustomEnum*,hasNoCustomFieldDefinition*,hasNoCustomer*,hasNoCustomerCommunicationSettings*,hasNoCustomerInvoicingSettings*,hasNoCustomerLedgerOpeningBalance*,hasNoDocument*,hasNoIdentityDocumentScan*,hasNoInboxTag*,hasNoInvoice*,hasNoMandate*,hasNoMeter*,hasNoMeterCabinet*,hasNoMeterReading*,hasNoNfcTag*,hasNoNfcTagDisplayName*,hasNoOccupation*,hasNoPayment*,hasNoPaymentGroup*,hasNoPaymentReport*,hasNoProduct*,hasNoReservation*,hasNoSignatureRequest*,hasNoStaffGroup*,hasNoTask*,hasNoTaskLabel*,hasNoTaskView*,hasNoTerrain*,hasNoTerrainType*,hasNoThermostat*,hasNoTillieInstruction*,hasNoTillieKnowledgeSource*,hasNoTillieMcpServer*,hasNoTriggeredBy*,hasNoUser*,hasNoWebhook*,hasOccupation*,hasPayment*,hasPaymentGroup*,hasPaymentReport*,hasProduct*,hasReservation*,hasSignatureRequest*,hasStaffGroup*,hasTask*,hasTaskLabel*,hasTaskView*,hasTerrain*,hasTerrainType*,hasThermostat*,hasTillieInstruction*,hasTillieKnowledgeSource*,hasTillieMcpServer*,hasTriggeredBy*,hasUser*,hasWebhook*,identityDocumentScanId*,inboxTagId*,include*,integrationInstallationId*,invoiceId*,limit*,mandateId*,metadata*,meterCabinetId*,meterId*,meterReadingId*,nativeDeviceId*,nfcTagDisplayNameId*,nfcTagId*,oauthClientId*,oauthConsentId*,occupationId*,organizationId*,organizationInvitationId*,organizationMembershipId*,organizationSettingsId*,originId*,originKind*,page*,paymentGroupId*,paymentId*,paymentReportId*,productId*,reservationId*,signatureRequestId*,sortBy*,sortDir*,staffGroupId*,taskId*,taskLabelId*,taskViewId*,terrainId*,terrainTypeId*,thermostatId*,tillieInstructionId*,tillieKnowledgeSourceId*,tillieMcpServerId*,translationData*,translationKey*,triggeredById*,type*,updatedAt*,userId*,webhookId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link AuditRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AuditRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/audit{?accessControllerId*,accessMethodId*,accessPointId*,actorApiKeyId*,actorAutomationId*,actorAutomationName*,actorAutomationRunId*,actorImpersonatedById*,actorKind*,actorOauthClientId*,apiKeyId*,attachmentId*,auditLogId*,automationId*,bookingClosureId*,bookingExtraId*,bookingPromoCodeId*,bookingRateId*,commentId*,contactId*,controllerGroupId*,controllerId*,controllerPaymentPointId*,controllerTariffPlanId*,createdAt*,customEnumId*,customFieldDefinitionId*,customerCommunicationSettingsId*,customerId*,customerInvoicingSettingsId*,customerLedgerOpeningBalanceId*,documentId*,hasAccessController*,hasAccessMethod*,hasAccessPoint*,hasAttachments*,hasAutomation*,hasBookingClosure*,hasBookingExtra*,hasBookingPromoCode*,hasBookingRate*,hasComment*,hasContact*,hasController*,hasControllerGroup*,hasControllerPaymentPoint*,hasControllerTariffPlan*,hasCustomEnum*,hasCustomFieldDefinition*,hasCustomer*,hasCustomerCommunicationSettings*,hasCustomerInvoicingSettings*,hasCustomerLedgerOpeningBalance*,hasDocument*,hasIdentityDocumentScan*,hasInboxTag*,hasInvoice*,hasMandate*,hasMeter*,hasMeterCabinet*,hasMeterReading*,hasNfcTag*,hasNfcTagDisplayName*,hasNoAccessController*,hasNoAccessMethod*,hasNoAccessPoint*,hasNoAttachments*,hasNoAutomation*,hasNoBookingClosure*,hasNoBookingExtra*,hasNoBookingPromoCode*,hasNoBookingRate*,hasNoComment*,hasNoContact*,hasNoController*,hasNoControllerGroup*,hasNoControllerPaymentPoint*,hasNoControllerTariffPlan*,hasNoCustomEnum*,hasNoCustomFieldDefinition*,hasNoCustomer*,hasNoCustomerCommunicationSettings*,hasNoCustomerInvoicingSettings*,hasNoCustomerLedgerOpeningBalance*,hasNoDocument*,hasNoIdentityDocumentScan*,hasNoInboxTag*,hasNoInvoice*,hasNoMandate*,hasNoMeter*,hasNoMeterCabinet*,hasNoMeterReading*,hasNoNfcTag*,hasNoNfcTagDisplayName*,hasNoOccupation*,hasNoPayment*,hasNoPaymentGroup*,hasNoPaymentReport*,hasNoProduct*,hasNoReservation*,hasNoSignatureRequest*,hasNoStaffGroup*,hasNoTask*,hasNoTaskLabel*,hasNoTaskView*,hasNoTerrain*,hasNoTerrainType*,hasNoThermostat*,hasNoTillieInstruction*,hasNoTillieKnowledgeSource*,hasNoTillieMcpServer*,hasNoTriggeredBy*,hasNoUser*,hasNoWebhook*,hasOccupation*,hasPayment*,hasPaymentGroup*,hasPaymentReport*,hasProduct*,hasReservation*,hasSignatureRequest*,hasStaffGroup*,hasTask*,hasTaskLabel*,hasTaskView*,hasTerrain*,hasTerrainType*,hasThermostat*,hasTillieInstruction*,hasTillieKnowledgeSource*,hasTillieMcpServer*,hasTriggeredBy*,hasUser*,hasWebhook*,identityDocumentScanId*,inboxTagId*,include*,integrationInstallationId*,invoiceId*,limit*,mandateId*,metadata*,meterCabinetId*,meterId*,meterReadingId*,nativeDeviceId*,nfcTagDisplayNameId*,nfcTagId*,oauthClientId*,oauthConsentId*,occupationId*,organizationId*,organizationInvitationId*,organizationMembershipId*,organizationSettingsId*,originId*,originKind*,page*,paymentGroupId*,paymentId*,paymentReportId*,productId*,reservationId*,signatureRequestId*,sortBy*,sortDir*,staffGroupId*,taskId*,taskLabelId*,taskViewId*,terrainId*,terrainTypeId*,thermostatId*,tillieInstructionId*,tillieKnowledgeSourceId*,tillieMcpServerId*,translationData*,translationKey*,triggeredById*,type*,updatedAt*,userId*,webhookId*}", rawUrl);
    }
    /**
     * Lists audit logs with filtering, sorting, and pagination. A list filtered on an entity (customerId, invoiceId, taskId, ) needs read access to that entity&apos;s area; any other list, including one filtered only on userId, organizationMembershipId or oauthClientId, needs `audit-logs:read`.
     * @return a {@link EventLogWithRelationsPage}
     * @throws TillorError When receiving a 400 status code
     * @throws TillorError When receiving a 401 status code
     * @throws TillorError When receiving a 403 status code
     * @throws TillorError When receiving a 404 status code
     * @throws ConflictError When receiving a 409 status code
     * @throws TillorError When receiving a 410 status code
     * @throws TillorError When receiving a 416 status code
     * @throws UnprocessableContentError When receiving a 422 status code
     * @throws TooManyRequestsError When receiving a 429 status code
     * @throws TillorError When receiving a 500 status code
     * @throws TillorError When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsPage get() {
        return get(null);
    }
    /**
     * Lists audit logs with filtering, sorting, and pagination. A list filtered on an entity (customerId, invoiceId, taskId, ) needs read access to that entity&apos;s area; any other list, including one filtered only on userId, organizationMembershipId or oauthClientId, needs `audit-logs:read`.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link EventLogWithRelationsPage}
     * @throws TillorError When receiving a 400 status code
     * @throws TillorError When receiving a 401 status code
     * @throws TillorError When receiving a 403 status code
     * @throws TillorError When receiving a 404 status code
     * @throws ConflictError When receiving a 409 status code
     * @throws TillorError When receiving a 410 status code
     * @throws TillorError When receiving a 416 status code
     * @throws UnprocessableContentError When receiving a 422 status code
     * @throws TooManyRequestsError When receiving a 429 status code
     * @throws TillorError When receiving a 500 status code
     * @throws TillorError When receiving a 503 status code
     */
    @jakarta.annotation.Nullable
    public EventLogWithRelationsPage get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", TillorError::createFromDiscriminatorValue);
        errorMapping.put("401", TillorError::createFromDiscriminatorValue);
        errorMapping.put("403", TillorError::createFromDiscriminatorValue);
        errorMapping.put("404", TillorError::createFromDiscriminatorValue);
        errorMapping.put("409", ConflictError::createFromDiscriminatorValue);
        errorMapping.put("410", TillorError::createFromDiscriminatorValue);
        errorMapping.put("416", TillorError::createFromDiscriminatorValue);
        errorMapping.put("422", UnprocessableContentError::createFromDiscriminatorValue);
        errorMapping.put("429", TooManyRequestsError::createFromDiscriminatorValue);
        errorMapping.put("500", TillorError::createFromDiscriminatorValue);
        errorMapping.put("503", TillorError::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, EventLogWithRelationsPage::createFromDiscriminatorValue);
    }
    /**
     * Lists audit logs with filtering, sorting, and pagination. A list filtered on an entity (customerId, invoiceId, taskId, ) needs read access to that entity&apos;s area; any other list, including one filtered only on userId, organizationMembershipId or oauthClientId, needs `audit-logs:read`.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists audit logs with filtering, sorting, and pagination. A list filtered on an entity (customerId, invoiceId, taskId, ) needs read access to that entity&apos;s area; any other list, including one filtered only on userId, organizationMembershipId or oauthClientId, needs `audit-logs:read`.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new, x -> x.queryParameters);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link AuditRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AuditRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AuditRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists audit logs with filtering, sorting, and pagination. A list filtered on an entity (customerId, invoiceId, taskId, ) needs read access to that entity&apos;s area; any other list, including one filtered only on userId, organizationMembershipId or oauthClientId, needs `audit-logs:read`.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String accessControllerId;
        @jakarta.annotation.Nullable
        public String accessMethodId;
        @jakarta.annotation.Nullable
        public String accessPointId;
        @jakarta.annotation.Nullable
        public String actorApiKeyId;
        @jakarta.annotation.Nullable
        public String actorAutomationId;
        @jakarta.annotation.Nullable
        public String actorAutomationName;
        @jakarta.annotation.Nullable
        public String actorAutomationRunId;
        @jakarta.annotation.Nullable
        public String actorImpersonatedById;
        @jakarta.annotation.Nullable
        public String actorKind;
        @jakarta.annotation.Nullable
        public String actorOauthClientId;
        @jakarta.annotation.Nullable
        public String apiKeyId;
        @jakarta.annotation.Nullable
        public String attachmentId;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String automationId;
        @jakarta.annotation.Nullable
        public String bookingClosureId;
        @jakarta.annotation.Nullable
        public String bookingExtraId;
        @jakarta.annotation.Nullable
        public String bookingPromoCodeId;
        @jakarta.annotation.Nullable
        public String bookingRateId;
        @jakarta.annotation.Nullable
        public String commentId;
        @jakarta.annotation.Nullable
        public String contactId;
        @jakarta.annotation.Nullable
        public String controllerGroupId;
        @jakarta.annotation.Nullable
        public String controllerId;
        @jakarta.annotation.Nullable
        public String controllerPaymentPointId;
        @jakarta.annotation.Nullable
        public String controllerTariffPlanId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customEnumId;
        @jakarta.annotation.Nullable
        public String customerCommunicationSettingsId;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String customerInvoicingSettingsId;
        @jakarta.annotation.Nullable
        public String customerLedgerOpeningBalanceId;
        @jakarta.annotation.Nullable
        public String customFieldDefinitionId;
        @jakarta.annotation.Nullable
        public String documentId;
        @jakarta.annotation.Nullable
        public Boolean hasAccessController;
        @jakarta.annotation.Nullable
        public Boolean hasAccessMethod;
        @jakarta.annotation.Nullable
        public Boolean hasAccessPoint;
        @jakarta.annotation.Nullable
        public Boolean hasAttachments;
        @jakarta.annotation.Nullable
        public Boolean hasAutomation;
        @jakarta.annotation.Nullable
        public Boolean hasBookingClosure;
        @jakarta.annotation.Nullable
        public Boolean hasBookingExtra;
        @jakarta.annotation.Nullable
        public Boolean hasBookingPromoCode;
        @jakarta.annotation.Nullable
        public Boolean hasBookingRate;
        @jakarta.annotation.Nullable
        public Boolean hasComment;
        @jakarta.annotation.Nullable
        public Boolean hasContact;
        @jakarta.annotation.Nullable
        public Boolean hasController;
        @jakarta.annotation.Nullable
        public Boolean hasControllerGroup;
        @jakarta.annotation.Nullable
        public Boolean hasControllerPaymentPoint;
        @jakarta.annotation.Nullable
        public Boolean hasControllerTariffPlan;
        @jakarta.annotation.Nullable
        public Boolean hasCustomEnum;
        @jakarta.annotation.Nullable
        public Boolean hasCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasCustomerCommunicationSettings;
        @jakarta.annotation.Nullable
        public Boolean hasCustomerInvoicingSettings;
        @jakarta.annotation.Nullable
        public Boolean hasCustomerLedgerOpeningBalance;
        @jakarta.annotation.Nullable
        public Boolean hasCustomFieldDefinition;
        @jakarta.annotation.Nullable
        public Boolean hasDocument;
        @jakarta.annotation.Nullable
        public Boolean hasIdentityDocumentScan;
        @jakarta.annotation.Nullable
        public Boolean hasInboxTag;
        @jakarta.annotation.Nullable
        public Boolean hasInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasMandate;
        @jakarta.annotation.Nullable
        public Boolean hasMeter;
        @jakarta.annotation.Nullable
        public Boolean hasMeterCabinet;
        @jakarta.annotation.Nullable
        public Boolean hasMeterReading;
        @jakarta.annotation.Nullable
        public Boolean hasNfcTag;
        @jakarta.annotation.Nullable
        public Boolean hasNfcTagDisplayName;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessController;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessMethod;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessPoint;
        @jakarta.annotation.Nullable
        public Boolean hasNoAttachments;
        @jakarta.annotation.Nullable
        public Boolean hasNoAutomation;
        @jakarta.annotation.Nullable
        public Boolean hasNoBookingClosure;
        @jakarta.annotation.Nullable
        public Boolean hasNoBookingExtra;
        @jakarta.annotation.Nullable
        public Boolean hasNoBookingPromoCode;
        @jakarta.annotation.Nullable
        public Boolean hasNoBookingRate;
        @jakarta.annotation.Nullable
        public Boolean hasNoComment;
        @jakarta.annotation.Nullable
        public Boolean hasNoContact;
        @jakarta.annotation.Nullable
        public Boolean hasNoController;
        @jakarta.annotation.Nullable
        public Boolean hasNoControllerGroup;
        @jakarta.annotation.Nullable
        public Boolean hasNoControllerPaymentPoint;
        @jakarta.annotation.Nullable
        public Boolean hasNoControllerTariffPlan;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomEnum;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomerCommunicationSettings;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomerInvoicingSettings;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomerLedgerOpeningBalance;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomFieldDefinition;
        @jakarta.annotation.Nullable
        public Boolean hasNoDocument;
        @jakarta.annotation.Nullable
        public Boolean hasNoIdentityDocumentScan;
        @jakarta.annotation.Nullable
        public Boolean hasNoInboxTag;
        @jakarta.annotation.Nullable
        public Boolean hasNoInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasNoMandate;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeter;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeterCabinet;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeterReading;
        @jakarta.annotation.Nullable
        public Boolean hasNoNfcTag;
        @jakarta.annotation.Nullable
        public Boolean hasNoNfcTagDisplayName;
        @jakarta.annotation.Nullable
        public Boolean hasNoOccupation;
        @jakarta.annotation.Nullable
        public Boolean hasNoPayment;
        @jakarta.annotation.Nullable
        public Boolean hasNoPaymentGroup;
        @jakarta.annotation.Nullable
        public Boolean hasNoPaymentReport;
        @jakarta.annotation.Nullable
        public Boolean hasNoProduct;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservation;
        @jakarta.annotation.Nullable
        public Boolean hasNoSignatureRequest;
        @jakarta.annotation.Nullable
        public Boolean hasNoStaffGroup;
        @jakarta.annotation.Nullable
        public Boolean hasNoTask;
        @jakarta.annotation.Nullable
        public Boolean hasNoTaskLabel;
        @jakarta.annotation.Nullable
        public Boolean hasNoTaskView;
        @jakarta.annotation.Nullable
        public Boolean hasNoTerrain;
        @jakarta.annotation.Nullable
        public Boolean hasNoTerrainType;
        @jakarta.annotation.Nullable
        public Boolean hasNoThermostat;
        @jakarta.annotation.Nullable
        public Boolean hasNoTillieInstruction;
        @jakarta.annotation.Nullable
        public Boolean hasNoTillieKnowledgeSource;
        @jakarta.annotation.Nullable
        public Boolean hasNoTillieMcpServer;
        @jakarta.annotation.Nullable
        public Boolean hasNoTriggeredBy;
        @jakarta.annotation.Nullable
        public Boolean hasNoUser;
        @jakarta.annotation.Nullable
        public Boolean hasNoWebhook;
        @jakarta.annotation.Nullable
        public Boolean hasOccupation;
        @jakarta.annotation.Nullable
        public Boolean hasPayment;
        @jakarta.annotation.Nullable
        public Boolean hasPaymentGroup;
        @jakarta.annotation.Nullable
        public Boolean hasPaymentReport;
        @jakarta.annotation.Nullable
        public Boolean hasProduct;
        @jakarta.annotation.Nullable
        public Boolean hasReservation;
        @jakarta.annotation.Nullable
        public Boolean hasSignatureRequest;
        @jakarta.annotation.Nullable
        public Boolean hasStaffGroup;
        @jakarta.annotation.Nullable
        public Boolean hasTask;
        @jakarta.annotation.Nullable
        public Boolean hasTaskLabel;
        @jakarta.annotation.Nullable
        public Boolean hasTaskView;
        @jakarta.annotation.Nullable
        public Boolean hasTerrain;
        @jakarta.annotation.Nullable
        public Boolean hasTerrainType;
        @jakarta.annotation.Nullable
        public Boolean hasThermostat;
        @jakarta.annotation.Nullable
        public Boolean hasTillieInstruction;
        @jakarta.annotation.Nullable
        public Boolean hasTillieKnowledgeSource;
        @jakarta.annotation.Nullable
        public Boolean hasTillieMcpServer;
        @jakarta.annotation.Nullable
        public Boolean hasTriggeredBy;
        @jakarta.annotation.Nullable
        public Boolean hasUser;
        @jakarta.annotation.Nullable
        public Boolean hasWebhook;
        @jakarta.annotation.Nullable
        public String identityDocumentScanId;
        @jakarta.annotation.Nullable
        public String inboxTagId;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String integrationInstallationId;
        @jakarta.annotation.Nullable
        public String invoiceId;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String mandateId;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String meterCabinetId;
        @jakarta.annotation.Nullable
        public String meterId;
        @jakarta.annotation.Nullable
        public String meterReadingId;
        @jakarta.annotation.Nullable
        public String nativeDeviceId;
        @jakarta.annotation.Nullable
        public String nfcTagDisplayNameId;
        @jakarta.annotation.Nullable
        public String nfcTagId;
        @jakarta.annotation.Nullable
        public String oauthClientId;
        @jakarta.annotation.Nullable
        public String oauthConsentId;
        @jakarta.annotation.Nullable
        public String occupationId;
        @jakarta.annotation.Nullable
        public String organizationId;
        @jakarta.annotation.Nullable
        public String organizationInvitationId;
        @jakarta.annotation.Nullable
        public String organizationMembershipId;
        @jakarta.annotation.Nullable
        public String organizationSettingsId;
        @jakarta.annotation.Nullable
        public String originId;
        @jakarta.annotation.Nullable
        public String originKind;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paymentGroupId;
        @jakarta.annotation.Nullable
        public String paymentId;
        @jakarta.annotation.Nullable
        public String paymentReportId;
        @jakarta.annotation.Nullable
        public String productId;
        @jakarta.annotation.Nullable
        public String reservationId;
        @jakarta.annotation.Nullable
        public String signatureRequestId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String staffGroupId;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public String taskLabelId;
        @jakarta.annotation.Nullable
        public String taskViewId;
        @jakarta.annotation.Nullable
        public String terrainId;
        @jakarta.annotation.Nullable
        public String terrainTypeId;
        @jakarta.annotation.Nullable
        public String thermostatId;
        @jakarta.annotation.Nullable
        public String tillieInstructionId;
        @jakarta.annotation.Nullable
        public String tillieKnowledgeSourceId;
        @jakarta.annotation.Nullable
        public String tillieMcpServerId;
        @jakarta.annotation.Nullable
        public String translationData;
        @jakarta.annotation.Nullable
        public String translationKey;
        @jakarta.annotation.Nullable
        public String triggeredById;
        @jakarta.annotation.Nullable
        public String type;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String userId;
        @jakarta.annotation.Nullable
        public String webhookId;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("accessControllerId", accessControllerId);
            allQueryParams.put("accessMethodId", accessMethodId);
            allQueryParams.put("accessPointId", accessPointId);
            allQueryParams.put("actorApiKeyId", actorApiKeyId);
            allQueryParams.put("actorAutomationId", actorAutomationId);
            allQueryParams.put("actorAutomationName", actorAutomationName);
            allQueryParams.put("actorAutomationRunId", actorAutomationRunId);
            allQueryParams.put("actorImpersonatedById", actorImpersonatedById);
            allQueryParams.put("actorKind", actorKind);
            allQueryParams.put("actorOauthClientId", actorOauthClientId);
            allQueryParams.put("apiKeyId", apiKeyId);
            allQueryParams.put("attachmentId", attachmentId);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("automationId", automationId);
            allQueryParams.put("bookingClosureId", bookingClosureId);
            allQueryParams.put("bookingExtraId", bookingExtraId);
            allQueryParams.put("bookingPromoCodeId", bookingPromoCodeId);
            allQueryParams.put("bookingRateId", bookingRateId);
            allQueryParams.put("commentId", commentId);
            allQueryParams.put("contactId", contactId);
            allQueryParams.put("controllerGroupId", controllerGroupId);
            allQueryParams.put("controllerId", controllerId);
            allQueryParams.put("controllerPaymentPointId", controllerPaymentPointId);
            allQueryParams.put("controllerTariffPlanId", controllerTariffPlanId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customEnumId", customEnumId);
            allQueryParams.put("customFieldDefinitionId", customFieldDefinitionId);
            allQueryParams.put("customerCommunicationSettingsId", customerCommunicationSettingsId);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("customerInvoicingSettingsId", customerInvoicingSettingsId);
            allQueryParams.put("customerLedgerOpeningBalanceId", customerLedgerOpeningBalanceId);
            allQueryParams.put("documentId", documentId);
            allQueryParams.put("hasAccessController", hasAccessController);
            allQueryParams.put("hasAccessMethod", hasAccessMethod);
            allQueryParams.put("hasAccessPoint", hasAccessPoint);
            allQueryParams.put("hasAttachments", hasAttachments);
            allQueryParams.put("hasAutomation", hasAutomation);
            allQueryParams.put("hasBookingClosure", hasBookingClosure);
            allQueryParams.put("hasBookingExtra", hasBookingExtra);
            allQueryParams.put("hasBookingPromoCode", hasBookingPromoCode);
            allQueryParams.put("hasBookingRate", hasBookingRate);
            allQueryParams.put("hasComment", hasComment);
            allQueryParams.put("hasContact", hasContact);
            allQueryParams.put("hasController", hasController);
            allQueryParams.put("hasControllerGroup", hasControllerGroup);
            allQueryParams.put("hasControllerPaymentPoint", hasControllerPaymentPoint);
            allQueryParams.put("hasControllerTariffPlan", hasControllerTariffPlan);
            allQueryParams.put("hasCustomEnum", hasCustomEnum);
            allQueryParams.put("hasCustomFieldDefinition", hasCustomFieldDefinition);
            allQueryParams.put("hasCustomer", hasCustomer);
            allQueryParams.put("hasCustomerCommunicationSettings", hasCustomerCommunicationSettings);
            allQueryParams.put("hasCustomerInvoicingSettings", hasCustomerInvoicingSettings);
            allQueryParams.put("hasCustomerLedgerOpeningBalance", hasCustomerLedgerOpeningBalance);
            allQueryParams.put("hasDocument", hasDocument);
            allQueryParams.put("hasIdentityDocumentScan", hasIdentityDocumentScan);
            allQueryParams.put("hasInboxTag", hasInboxTag);
            allQueryParams.put("hasInvoice", hasInvoice);
            allQueryParams.put("hasMandate", hasMandate);
            allQueryParams.put("hasMeter", hasMeter);
            allQueryParams.put("hasMeterCabinet", hasMeterCabinet);
            allQueryParams.put("hasMeterReading", hasMeterReading);
            allQueryParams.put("hasNfcTag", hasNfcTag);
            allQueryParams.put("hasNfcTagDisplayName", hasNfcTagDisplayName);
            allQueryParams.put("hasNoAccessController", hasNoAccessController);
            allQueryParams.put("hasNoAccessMethod", hasNoAccessMethod);
            allQueryParams.put("hasNoAccessPoint", hasNoAccessPoint);
            allQueryParams.put("hasNoAttachments", hasNoAttachments);
            allQueryParams.put("hasNoAutomation", hasNoAutomation);
            allQueryParams.put("hasNoBookingClosure", hasNoBookingClosure);
            allQueryParams.put("hasNoBookingExtra", hasNoBookingExtra);
            allQueryParams.put("hasNoBookingPromoCode", hasNoBookingPromoCode);
            allQueryParams.put("hasNoBookingRate", hasNoBookingRate);
            allQueryParams.put("hasNoComment", hasNoComment);
            allQueryParams.put("hasNoContact", hasNoContact);
            allQueryParams.put("hasNoController", hasNoController);
            allQueryParams.put("hasNoControllerGroup", hasNoControllerGroup);
            allQueryParams.put("hasNoControllerPaymentPoint", hasNoControllerPaymentPoint);
            allQueryParams.put("hasNoControllerTariffPlan", hasNoControllerTariffPlan);
            allQueryParams.put("hasNoCustomEnum", hasNoCustomEnum);
            allQueryParams.put("hasNoCustomFieldDefinition", hasNoCustomFieldDefinition);
            allQueryParams.put("hasNoCustomer", hasNoCustomer);
            allQueryParams.put("hasNoCustomerCommunicationSettings", hasNoCustomerCommunicationSettings);
            allQueryParams.put("hasNoCustomerInvoicingSettings", hasNoCustomerInvoicingSettings);
            allQueryParams.put("hasNoCustomerLedgerOpeningBalance", hasNoCustomerLedgerOpeningBalance);
            allQueryParams.put("hasNoDocument", hasNoDocument);
            allQueryParams.put("hasNoIdentityDocumentScan", hasNoIdentityDocumentScan);
            allQueryParams.put("hasNoInboxTag", hasNoInboxTag);
            allQueryParams.put("hasNoInvoice", hasNoInvoice);
            allQueryParams.put("hasNoMandate", hasNoMandate);
            allQueryParams.put("hasNoMeter", hasNoMeter);
            allQueryParams.put("hasNoMeterCabinet", hasNoMeterCabinet);
            allQueryParams.put("hasNoMeterReading", hasNoMeterReading);
            allQueryParams.put("hasNoNfcTag", hasNoNfcTag);
            allQueryParams.put("hasNoNfcTagDisplayName", hasNoNfcTagDisplayName);
            allQueryParams.put("hasNoOccupation", hasNoOccupation);
            allQueryParams.put("hasNoPayment", hasNoPayment);
            allQueryParams.put("hasNoPaymentGroup", hasNoPaymentGroup);
            allQueryParams.put("hasNoPaymentReport", hasNoPaymentReport);
            allQueryParams.put("hasNoProduct", hasNoProduct);
            allQueryParams.put("hasNoReservation", hasNoReservation);
            allQueryParams.put("hasNoSignatureRequest", hasNoSignatureRequest);
            allQueryParams.put("hasNoStaffGroup", hasNoStaffGroup);
            allQueryParams.put("hasNoTask", hasNoTask);
            allQueryParams.put("hasNoTaskLabel", hasNoTaskLabel);
            allQueryParams.put("hasNoTaskView", hasNoTaskView);
            allQueryParams.put("hasNoTerrain", hasNoTerrain);
            allQueryParams.put("hasNoTerrainType", hasNoTerrainType);
            allQueryParams.put("hasNoThermostat", hasNoThermostat);
            allQueryParams.put("hasNoTillieInstruction", hasNoTillieInstruction);
            allQueryParams.put("hasNoTillieKnowledgeSource", hasNoTillieKnowledgeSource);
            allQueryParams.put("hasNoTillieMcpServer", hasNoTillieMcpServer);
            allQueryParams.put("hasNoTriggeredBy", hasNoTriggeredBy);
            allQueryParams.put("hasNoUser", hasNoUser);
            allQueryParams.put("hasNoWebhook", hasNoWebhook);
            allQueryParams.put("hasOccupation", hasOccupation);
            allQueryParams.put("hasPayment", hasPayment);
            allQueryParams.put("hasPaymentGroup", hasPaymentGroup);
            allQueryParams.put("hasPaymentReport", hasPaymentReport);
            allQueryParams.put("hasProduct", hasProduct);
            allQueryParams.put("hasReservation", hasReservation);
            allQueryParams.put("hasSignatureRequest", hasSignatureRequest);
            allQueryParams.put("hasStaffGroup", hasStaffGroup);
            allQueryParams.put("hasTask", hasTask);
            allQueryParams.put("hasTaskLabel", hasTaskLabel);
            allQueryParams.put("hasTaskView", hasTaskView);
            allQueryParams.put("hasTerrain", hasTerrain);
            allQueryParams.put("hasTerrainType", hasTerrainType);
            allQueryParams.put("hasThermostat", hasThermostat);
            allQueryParams.put("hasTillieInstruction", hasTillieInstruction);
            allQueryParams.put("hasTillieKnowledgeSource", hasTillieKnowledgeSource);
            allQueryParams.put("hasTillieMcpServer", hasTillieMcpServer);
            allQueryParams.put("hasTriggeredBy", hasTriggeredBy);
            allQueryParams.put("hasUser", hasUser);
            allQueryParams.put("hasWebhook", hasWebhook);
            allQueryParams.put("identityDocumentScanId", identityDocumentScanId);
            allQueryParams.put("inboxTagId", inboxTagId);
            allQueryParams.put("integrationInstallationId", integrationInstallationId);
            allQueryParams.put("invoiceId", invoiceId);
            allQueryParams.put("limit", limit);
            allQueryParams.put("mandateId", mandateId);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("meterCabinetId", meterCabinetId);
            allQueryParams.put("meterId", meterId);
            allQueryParams.put("meterReadingId", meterReadingId);
            allQueryParams.put("nativeDeviceId", nativeDeviceId);
            allQueryParams.put("nfcTagDisplayNameId", nfcTagDisplayNameId);
            allQueryParams.put("nfcTagId", nfcTagId);
            allQueryParams.put("oauthClientId", oauthClientId);
            allQueryParams.put("oauthConsentId", oauthConsentId);
            allQueryParams.put("occupationId", occupationId);
            allQueryParams.put("organizationId", organizationId);
            allQueryParams.put("organizationInvitationId", organizationInvitationId);
            allQueryParams.put("organizationMembershipId", organizationMembershipId);
            allQueryParams.put("organizationSettingsId", organizationSettingsId);
            allQueryParams.put("originId", originId);
            allQueryParams.put("originKind", originKind);
            allQueryParams.put("page", page);
            allQueryParams.put("paymentGroupId", paymentGroupId);
            allQueryParams.put("paymentId", paymentId);
            allQueryParams.put("paymentReportId", paymentReportId);
            allQueryParams.put("productId", productId);
            allQueryParams.put("reservationId", reservationId);
            allQueryParams.put("signatureRequestId", signatureRequestId);
            allQueryParams.put("staffGroupId", staffGroupId);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("taskLabelId", taskLabelId);
            allQueryParams.put("taskViewId", taskViewId);
            allQueryParams.put("terrainId", terrainId);
            allQueryParams.put("terrainTypeId", terrainTypeId);
            allQueryParams.put("thermostatId", thermostatId);
            allQueryParams.put("tillieInstructionId", tillieInstructionId);
            allQueryParams.put("tillieKnowledgeSourceId", tillieKnowledgeSourceId);
            allQueryParams.put("tillieMcpServerId", tillieMcpServerId);
            allQueryParams.put("translationData", translationData);
            allQueryParams.put("translationKey", translationKey);
            allQueryParams.put("triggeredById", triggeredById);
            allQueryParams.put("type", type);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("userId", userId);
            allQueryParams.put("webhookId", webhookId);
            allQueryParams.put("include", include);
            return allQueryParams;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
        /**
         * Request query parameters
         */
        @jakarta.annotation.Nullable
        public GetQueryParameters queryParameters = new GetQueryParameters();
    }
}
