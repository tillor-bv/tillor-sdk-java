package eu.tillor.sdk.generated.orgs.item.customers;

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
import eu.tillor.sdk.generated.models.Customer;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.customers.checkexists.CheckExistsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.export.ExportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.CustomerItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.outstandingconsumption.OutstandingConsumptionRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/customers
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomersRequestBuilder extends BaseRequestBuilder {
    /**
     * The checkExists property
     * @return a {@link CheckExistsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CheckExistsRequestBuilder checkExists() {
        return new CheckExistsRequestBuilder(pathParameters, requestAdapter);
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
     * The outstandingConsumption property
     * @return a {@link OutstandingConsumptionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OutstandingConsumptionRequestBuilder outstandingConsumption() {
        return new OutstandingConsumptionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.customers.item collection
     * @param customerId Unique identifier of the item
     * @return a {@link CustomerItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CustomerItemRequestBuilder byCustomerId(@jakarta.annotation.Nonnull final String customerId) {
        Objects.requireNonNull(customerId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("customer%2Did", customerId);
        return new CustomerItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link CustomersRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CustomersRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers{?accessLogEntryId*,accessMethodId*,accessMethodOperationTargetId*,address*,auditLogId*,birthday*,bookingPromoCodeRedemptionId*,city*,commentId*,consentToCommunications*,consentToMarketing*,contactId*,country*,createdAt*,customFields*,customerType*,displayId*,documentId*,email*,eventLogId*,firstName*,hasAccessLogEntries*,hasAccessMethodOperationTargets*,hasAccessMethods*,hasAuditLogs*,hasBookingPromoCodeRedemptions*,hasComments*,hasContacts*,hasDocuments*,hasEventLogs*,hasIdentityDocumentScanMatchSuggestions*,hasIdentityDocumentScans*,hasInboxThreads*,hasInvoices*,hasLedgerOpeningBalances*,hasMandateAgreements*,hasMandates*,hasMeterConsumptionBatches*,hasNfcTags*,hasNoAccessLogEntries*,hasNoAccessMethodOperationTargets*,hasNoAccessMethods*,hasNoAuditLogs*,hasNoBookingPromoCodeRedemptions*,hasNoComments*,hasNoContacts*,hasNoDocuments*,hasNoEventLogs*,hasNoIdentityDocumentScanMatchSuggestions*,hasNoIdentityDocumentScans*,hasNoInboxThreads*,hasNoInvoices*,hasNoLedgerOpeningBalances*,hasNoMandateAgreements*,hasNoMandates*,hasNoMeterConsumptionBatches*,hasNoNfcTags*,hasNoNotificationDeliveries*,hasNoOccupations*,hasNoPayments*,hasNoPeppolRecipients*,hasNoPortalSessions*,hasNoReservationGroups*,hasNoReservations*,hasNoSignatureRequests*,hasNoTasks*,hasNoVehiclePresences*,hasNoVoipCalls*,hasNotificationDeliveries*,hasOccupations*,hasPayments*,hasPeppolRecipients*,hasPortalSessions*,hasReservationGroups*,hasReservations*,hasSignatureRequests*,hasTasks*,hasVehiclePresences*,hasVoipCalls*,identityDocumentScanId*,identityDocumentScanMatchSuggestionId*,inboxThreadId*,include*,invoiceId*,lastName*,ledgerOpeningBalanceId*,limit*,locale*,mandateAgreementId*,mandateId*,metadata*,meterConsumptionBatchId*,nfcTagId*,notes*,notificationDeliveryId*,occupationId*,page*,paymentId*,peppolRecipientId*,phone*,portalSessionId*,reservationGroupId*,reservationId*,search*,signatureRequestId*,sortBy*,sortDir*,state*,status*,taskId*,updatedAt*,vatNumber*,vehiclePresenceId*,voipCallId*,zipCode*}", pathParameters);
    }
    /**
     * Instantiates a new {@link CustomersRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CustomersRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers{?accessLogEntryId*,accessMethodId*,accessMethodOperationTargetId*,address*,auditLogId*,birthday*,bookingPromoCodeRedemptionId*,city*,commentId*,consentToCommunications*,consentToMarketing*,contactId*,country*,createdAt*,customFields*,customerType*,displayId*,documentId*,email*,eventLogId*,firstName*,hasAccessLogEntries*,hasAccessMethodOperationTargets*,hasAccessMethods*,hasAuditLogs*,hasBookingPromoCodeRedemptions*,hasComments*,hasContacts*,hasDocuments*,hasEventLogs*,hasIdentityDocumentScanMatchSuggestions*,hasIdentityDocumentScans*,hasInboxThreads*,hasInvoices*,hasLedgerOpeningBalances*,hasMandateAgreements*,hasMandates*,hasMeterConsumptionBatches*,hasNfcTags*,hasNoAccessLogEntries*,hasNoAccessMethodOperationTargets*,hasNoAccessMethods*,hasNoAuditLogs*,hasNoBookingPromoCodeRedemptions*,hasNoComments*,hasNoContacts*,hasNoDocuments*,hasNoEventLogs*,hasNoIdentityDocumentScanMatchSuggestions*,hasNoIdentityDocumentScans*,hasNoInboxThreads*,hasNoInvoices*,hasNoLedgerOpeningBalances*,hasNoMandateAgreements*,hasNoMandates*,hasNoMeterConsumptionBatches*,hasNoNfcTags*,hasNoNotificationDeliveries*,hasNoOccupations*,hasNoPayments*,hasNoPeppolRecipients*,hasNoPortalSessions*,hasNoReservationGroups*,hasNoReservations*,hasNoSignatureRequests*,hasNoTasks*,hasNoVehiclePresences*,hasNoVoipCalls*,hasNotificationDeliveries*,hasOccupations*,hasPayments*,hasPeppolRecipients*,hasPortalSessions*,hasReservationGroups*,hasReservations*,hasSignatureRequests*,hasTasks*,hasVehiclePresences*,hasVoipCalls*,identityDocumentScanId*,identityDocumentScanMatchSuggestionId*,inboxThreadId*,include*,invoiceId*,lastName*,ledgerOpeningBalanceId*,limit*,locale*,mandateAgreementId*,mandateId*,metadata*,meterConsumptionBatchId*,nfcTagId*,notes*,notificationDeliveryId*,occupationId*,page*,paymentId*,peppolRecipientId*,phone*,portalSessionId*,reservationGroupId*,reservationId*,search*,signatureRequestId*,sortBy*,sortDir*,state*,status*,taskId*,updatedAt*,vatNumber*,vehiclePresenceId*,voipCallId*,zipCode*}", rawUrl);
    }
    /**
     * Lists customers with pagination, filtering, sorting, and includes. Supports virtual fields (terrains, meters, consumption), filtering by id, status, customerType, displayId, and text search.
     * @return a {@link CustomersGetResponse}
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
    public CustomersGetResponse get() {
        return get(null);
    }
    /**
     * Lists customers with pagination, filtering, sorting, and includes. Supports virtual fields (terrains, meters, consumption), filtering by id, status, customerType, displayId, and text search.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CustomersGetResponse}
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
    public CustomersGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, CustomersGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates a new customer with the provided data. Optional `displayId` keeps a customer number from another system: it must be unused and not above the highest number in use (409 when taken, 400 when too high); without it the next number is assigned. Optional `identityDocumentScanId` links an unassigned (pending) identity document scan to the new customer in the same atomic transaction.
     * @param body The request body
     * @return a {@link Customer}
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
    public Customer post(@jakarta.annotation.Nonnull final CustomersPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new customer with the provided data. Optional `displayId` keeps a customer number from another system: it must be unused and not above the highest number in use (409 when taken, 400 when too high); without it the next number is assigned. Optional `identityDocumentScanId` links an unassigned (pending) identity document scan to the new customer in the same atomic transaction.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Customer}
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
    public Customer post(@jakarta.annotation.Nonnull final CustomersPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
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
        return this.requestAdapter.send(requestInfo, errorMapping, Customer::createFromDiscriminatorValue);
    }
    /**
     * Lists customers with pagination, filtering, sorting, and includes. Supports virtual fields (terrains, meters, consumption), filtering by id, status, customerType, displayId, and text search.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists customers with pagination, filtering, sorting, and includes. Supports virtual fields (terrains, meters, consumption), filtering by id, status, customerType, displayId, and text search.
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
     * Creates a new customer with the provided data. Optional `displayId` keeps a customer number from another system: it must be unused and not above the highest number in use (409 when taken, 400 when too high); without it the next number is assigned. Optional `identityDocumentScanId` links an unassigned (pending) identity document scan to the new customer in the same atomic transaction.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CustomersPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new customer with the provided data. Optional `displayId` keeps a customer number from another system: it must be unused and not above the highest number in use (409 when taken, 400 when too high); without it the next number is assigned. Optional `identityDocumentScanId` links an unassigned (pending) identity document scan to the new customer in the same atomic transaction.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CustomersPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link CustomersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CustomersRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CustomersRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists customers with pagination, filtering, sorting, and includes. Supports virtual fields (terrains, meters, consumption), filtering by id, status, customerType, displayId, and text search.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String accessLogEntryId;
        @jakarta.annotation.Nullable
        public String accessMethodId;
        @jakarta.annotation.Nullable
        public String accessMethodOperationTargetId;
        @jakarta.annotation.Nullable
        public String address;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String birthday;
        @jakarta.annotation.Nullable
        public String bookingPromoCodeRedemptionId;
        @jakarta.annotation.Nullable
        public String city;
        @jakarta.annotation.Nullable
        public String commentId;
        @jakarta.annotation.Nullable
        public Boolean consentToCommunications;
        @jakarta.annotation.Nullable
        public Boolean consentToMarketing;
        @jakarta.annotation.Nullable
        public String contactId;
        @jakarta.annotation.Nullable
        public String country;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customerType;
        @jakarta.annotation.Nullable
        public String customFields;
        @jakarta.annotation.Nullable
        public Double displayId;
        @jakarta.annotation.Nullable
        public String documentId;
        @jakarta.annotation.Nullable
        public String email;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String firstName;
        @jakarta.annotation.Nullable
        public Boolean hasAccessLogEntries;
        @jakarta.annotation.Nullable
        public Boolean hasAccessMethodOperationTargets;
        @jakarta.annotation.Nullable
        public Boolean hasAccessMethods;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasBookingPromoCodeRedemptions;
        @jakarta.annotation.Nullable
        public Boolean hasComments;
        @jakarta.annotation.Nullable
        public Boolean hasContacts;
        @jakarta.annotation.Nullable
        public Boolean hasDocuments;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasIdentityDocumentScanMatchSuggestions;
        @jakarta.annotation.Nullable
        public Boolean hasIdentityDocumentScans;
        @jakarta.annotation.Nullable
        public Boolean hasInboxThreads;
        @jakarta.annotation.Nullable
        public Boolean hasInvoices;
        @jakarta.annotation.Nullable
        public Boolean hasLedgerOpeningBalances;
        @jakarta.annotation.Nullable
        public Boolean hasMandateAgreements;
        @jakarta.annotation.Nullable
        public Boolean hasMandates;
        @jakarta.annotation.Nullable
        public Boolean hasMeterConsumptionBatches;
        @jakarta.annotation.Nullable
        public Boolean hasNfcTags;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessLogEntries;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessMethodOperationTargets;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessMethods;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoBookingPromoCodeRedemptions;
        @jakarta.annotation.Nullable
        public Boolean hasNoComments;
        @jakarta.annotation.Nullable
        public Boolean hasNoContacts;
        @jakarta.annotation.Nullable
        public Boolean hasNoDocuments;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoIdentityDocumentScanMatchSuggestions;
        @jakarta.annotation.Nullable
        public Boolean hasNoIdentityDocumentScans;
        @jakarta.annotation.Nullable
        public Boolean hasNoInboxThreads;
        @jakarta.annotation.Nullable
        public Boolean hasNoInvoices;
        @jakarta.annotation.Nullable
        public Boolean hasNoLedgerOpeningBalances;
        @jakarta.annotation.Nullable
        public Boolean hasNoMandateAgreements;
        @jakarta.annotation.Nullable
        public Boolean hasNoMandates;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeterConsumptionBatches;
        @jakarta.annotation.Nullable
        public Boolean hasNoNfcTags;
        @jakarta.annotation.Nullable
        public Boolean hasNoNotificationDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasNoOccupations;
        @jakarta.annotation.Nullable
        public Boolean hasNoPayments;
        @jakarta.annotation.Nullable
        public Boolean hasNoPeppolRecipients;
        @jakarta.annotation.Nullable
        public Boolean hasNoPortalSessions;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservationGroups;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservations;
        @jakarta.annotation.Nullable
        public Boolean hasNoSignatureRequests;
        @jakarta.annotation.Nullable
        public Boolean hasNoTasks;
        @jakarta.annotation.Nullable
        public Boolean hasNotificationDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasNoVehiclePresences;
        @jakarta.annotation.Nullable
        public Boolean hasNoVoipCalls;
        @jakarta.annotation.Nullable
        public Boolean hasOccupations;
        @jakarta.annotation.Nullable
        public Boolean hasPayments;
        @jakarta.annotation.Nullable
        public Boolean hasPeppolRecipients;
        @jakarta.annotation.Nullable
        public Boolean hasPortalSessions;
        @jakarta.annotation.Nullable
        public Boolean hasReservationGroups;
        @jakarta.annotation.Nullable
        public Boolean hasReservations;
        @jakarta.annotation.Nullable
        public Boolean hasSignatureRequests;
        @jakarta.annotation.Nullable
        public Boolean hasTasks;
        @jakarta.annotation.Nullable
        public Boolean hasVehiclePresences;
        @jakarta.annotation.Nullable
        public Boolean hasVoipCalls;
        @jakarta.annotation.Nullable
        public String identityDocumentScanId;
        @jakarta.annotation.Nullable
        public String identityDocumentScanMatchSuggestionId;
        @jakarta.annotation.Nullable
        public String inboxThreadId;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String invoiceId;
        @jakarta.annotation.Nullable
        public String lastName;
        @jakarta.annotation.Nullable
        public String ledgerOpeningBalanceId;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String locale;
        @jakarta.annotation.Nullable
        public String mandateAgreementId;
        @jakarta.annotation.Nullable
        public String mandateId;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String meterConsumptionBatchId;
        @jakarta.annotation.Nullable
        public String nfcTagId;
        @jakarta.annotation.Nullable
        public String notes;
        @jakarta.annotation.Nullable
        public String notificationDeliveryId;
        @jakarta.annotation.Nullable
        public String occupationId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paymentId;
        @jakarta.annotation.Nullable
        public String peppolRecipientId;
        @jakarta.annotation.Nullable
        public String phone;
        @jakarta.annotation.Nullable
        public String portalSessionId;
        @jakarta.annotation.Nullable
        public String reservationGroupId;
        @jakarta.annotation.Nullable
        public String reservationId;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public String signatureRequestId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String state;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String vatNumber;
        @jakarta.annotation.Nullable
        public String vehiclePresenceId;
        @jakarta.annotation.Nullable
        public String voipCallId;
        @jakarta.annotation.Nullable
        public String zipCode;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("accessLogEntryId", accessLogEntryId);
            allQueryParams.put("accessMethodId", accessMethodId);
            allQueryParams.put("accessMethodOperationTargetId", accessMethodOperationTargetId);
            allQueryParams.put("address", address);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("birthday", birthday);
            allQueryParams.put("bookingPromoCodeRedemptionId", bookingPromoCodeRedemptionId);
            allQueryParams.put("city", city);
            allQueryParams.put("commentId", commentId);
            allQueryParams.put("consentToCommunications", consentToCommunications);
            allQueryParams.put("consentToMarketing", consentToMarketing);
            allQueryParams.put("contactId", contactId);
            allQueryParams.put("country", country);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customFields", customFields);
            allQueryParams.put("customerType", customerType);
            allQueryParams.put("displayId", displayId);
            allQueryParams.put("documentId", documentId);
            allQueryParams.put("email", email);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("firstName", firstName);
            allQueryParams.put("hasAccessLogEntries", hasAccessLogEntries);
            allQueryParams.put("hasAccessMethodOperationTargets", hasAccessMethodOperationTargets);
            allQueryParams.put("hasAccessMethods", hasAccessMethods);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasBookingPromoCodeRedemptions", hasBookingPromoCodeRedemptions);
            allQueryParams.put("hasComments", hasComments);
            allQueryParams.put("hasContacts", hasContacts);
            allQueryParams.put("hasDocuments", hasDocuments);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasIdentityDocumentScanMatchSuggestions", hasIdentityDocumentScanMatchSuggestions);
            allQueryParams.put("hasIdentityDocumentScans", hasIdentityDocumentScans);
            allQueryParams.put("hasInboxThreads", hasInboxThreads);
            allQueryParams.put("hasInvoices", hasInvoices);
            allQueryParams.put("hasLedgerOpeningBalances", hasLedgerOpeningBalances);
            allQueryParams.put("hasMandateAgreements", hasMandateAgreements);
            allQueryParams.put("hasMandates", hasMandates);
            allQueryParams.put("hasMeterConsumptionBatches", hasMeterConsumptionBatches);
            allQueryParams.put("hasNfcTags", hasNfcTags);
            allQueryParams.put("hasNoAccessLogEntries", hasNoAccessLogEntries);
            allQueryParams.put("hasNoAccessMethodOperationTargets", hasNoAccessMethodOperationTargets);
            allQueryParams.put("hasNoAccessMethods", hasNoAccessMethods);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoBookingPromoCodeRedemptions", hasNoBookingPromoCodeRedemptions);
            allQueryParams.put("hasNoComments", hasNoComments);
            allQueryParams.put("hasNoContacts", hasNoContacts);
            allQueryParams.put("hasNoDocuments", hasNoDocuments);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoIdentityDocumentScanMatchSuggestions", hasNoIdentityDocumentScanMatchSuggestions);
            allQueryParams.put("hasNoIdentityDocumentScans", hasNoIdentityDocumentScans);
            allQueryParams.put("hasNoInboxThreads", hasNoInboxThreads);
            allQueryParams.put("hasNoInvoices", hasNoInvoices);
            allQueryParams.put("hasNoLedgerOpeningBalances", hasNoLedgerOpeningBalances);
            allQueryParams.put("hasNoMandateAgreements", hasNoMandateAgreements);
            allQueryParams.put("hasNoMandates", hasNoMandates);
            allQueryParams.put("hasNoMeterConsumptionBatches", hasNoMeterConsumptionBatches);
            allQueryParams.put("hasNoNfcTags", hasNoNfcTags);
            allQueryParams.put("hasNoNotificationDeliveries", hasNoNotificationDeliveries);
            allQueryParams.put("hasNoOccupations", hasNoOccupations);
            allQueryParams.put("hasNoPayments", hasNoPayments);
            allQueryParams.put("hasNoPeppolRecipients", hasNoPeppolRecipients);
            allQueryParams.put("hasNoPortalSessions", hasNoPortalSessions);
            allQueryParams.put("hasNoReservationGroups", hasNoReservationGroups);
            allQueryParams.put("hasNoReservations", hasNoReservations);
            allQueryParams.put("hasNoSignatureRequests", hasNoSignatureRequests);
            allQueryParams.put("hasNoTasks", hasNoTasks);
            allQueryParams.put("hasNoVehiclePresences", hasNoVehiclePresences);
            allQueryParams.put("hasNoVoipCalls", hasNoVoipCalls);
            allQueryParams.put("hasNotificationDeliveries", hasNotificationDeliveries);
            allQueryParams.put("hasOccupations", hasOccupations);
            allQueryParams.put("hasPayments", hasPayments);
            allQueryParams.put("hasPeppolRecipients", hasPeppolRecipients);
            allQueryParams.put("hasPortalSessions", hasPortalSessions);
            allQueryParams.put("hasReservationGroups", hasReservationGroups);
            allQueryParams.put("hasReservations", hasReservations);
            allQueryParams.put("hasSignatureRequests", hasSignatureRequests);
            allQueryParams.put("hasTasks", hasTasks);
            allQueryParams.put("hasVehiclePresences", hasVehiclePresences);
            allQueryParams.put("hasVoipCalls", hasVoipCalls);
            allQueryParams.put("identityDocumentScanId", identityDocumentScanId);
            allQueryParams.put("identityDocumentScanMatchSuggestionId", identityDocumentScanMatchSuggestionId);
            allQueryParams.put("inboxThreadId", inboxThreadId);
            allQueryParams.put("invoiceId", invoiceId);
            allQueryParams.put("lastName", lastName);
            allQueryParams.put("ledgerOpeningBalanceId", ledgerOpeningBalanceId);
            allQueryParams.put("limit", limit);
            allQueryParams.put("locale", locale);
            allQueryParams.put("mandateAgreementId", mandateAgreementId);
            allQueryParams.put("mandateId", mandateId);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("meterConsumptionBatchId", meterConsumptionBatchId);
            allQueryParams.put("nfcTagId", nfcTagId);
            allQueryParams.put("notes", notes);
            allQueryParams.put("notificationDeliveryId", notificationDeliveryId);
            allQueryParams.put("occupationId", occupationId);
            allQueryParams.put("page", page);
            allQueryParams.put("paymentId", paymentId);
            allQueryParams.put("peppolRecipientId", peppolRecipientId);
            allQueryParams.put("phone", phone);
            allQueryParams.put("portalSessionId", portalSessionId);
            allQueryParams.put("reservationGroupId", reservationGroupId);
            allQueryParams.put("reservationId", reservationId);
            allQueryParams.put("search", search);
            allQueryParams.put("signatureRequestId", signatureRequestId);
            allQueryParams.put("state", state);
            allQueryParams.put("status", status);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("vatNumber", vatNumber);
            allQueryParams.put("vehiclePresenceId", vehiclePresenceId);
            allQueryParams.put("voipCallId", voipCallId);
            allQueryParams.put("zipCode", zipCode);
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
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
