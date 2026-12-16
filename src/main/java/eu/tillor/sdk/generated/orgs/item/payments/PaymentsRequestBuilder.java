package eu.tillor.sdk.generated.orgs.item.payments;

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
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.payments.external.ExternalRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.ingestexternal.IngestExternalRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.item.ItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.manual.ManualRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.methodstatuses.MethodStatusesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.unassigned.UnassignedRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/payments
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PaymentsRequestBuilder extends BaseRequestBuilder {
    /**
     * The external property
     * @return a {@link ExternalRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExternalRequestBuilder external() {
        return new ExternalRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The ingestExternal property
     * @return a {@link IngestExternalRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IngestExternalRequestBuilder ingestExternal() {
        return new IngestExternalRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The manual property
     * @return a {@link ManualRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ManualRequestBuilder manual() {
        return new ManualRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The methodStatuses property
     * @return a {@link MethodStatusesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MethodStatusesRequestBuilder methodStatuses() {
        return new MethodStatusesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The unassigned property
     * @return a {@link UnassignedRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnassignedRequestBuilder unassigned() {
        return new UnassignedRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.payments.item collection
     * @param id Unique identifier of the item
     * @return a {@link ItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("%2Did", id);
        return new ItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link PaymentsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PaymentsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payments{?accountingSoftwareMetadata*,accountingSoftwareProvider*,amount*,amountRefunded*,amountRemaining*,auditLogId*,cardFingerprint*,channel*,channelInfo*,commentId*,createdAt*,createdById*,currency*,customerId*,delayUntil*,description*,errorMessage*,errorMessageTranslationKey*,eventLogId*,expiresAt*,hasAuditLogs*,hasComments*,hasCreatedBy*,hasCustomer*,hasEventLogs*,hasInvoice*,hasMandate*,hasNoAuditLogs*,hasNoComments*,hasNoCreatedBy*,hasNoCustomer*,hasNoEventLogs*,hasNoInvoice*,hasNoMandate*,hasNoNotificationDeliveries*,hasNoPaymentGroup*,hasNoPaymentReport*,hasNoStatusChanges*,hasNotificationDeliveries*,hasPaymentGroup*,hasPaymentReport*,hasStatusChanges*,include*,invoiceId*,limit*,mandateId*,maskedNumber*,method*,notificationDeliveryId*,page*,paidAt*,paymentGroupId*,paymentReportId*,provider*,reference*,search*,sortBy*,sortDir*,status*,statusChangeId*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link PaymentsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PaymentsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payments{?accountingSoftwareMetadata*,accountingSoftwareProvider*,amount*,amountRefunded*,amountRemaining*,auditLogId*,cardFingerprint*,channel*,channelInfo*,commentId*,createdAt*,createdById*,currency*,customerId*,delayUntil*,description*,errorMessage*,errorMessageTranslationKey*,eventLogId*,expiresAt*,hasAuditLogs*,hasComments*,hasCreatedBy*,hasCustomer*,hasEventLogs*,hasInvoice*,hasMandate*,hasNoAuditLogs*,hasNoComments*,hasNoCreatedBy*,hasNoCustomer*,hasNoEventLogs*,hasNoInvoice*,hasNoMandate*,hasNoNotificationDeliveries*,hasNoPaymentGroup*,hasNoPaymentReport*,hasNoStatusChanges*,hasNotificationDeliveries*,hasPaymentGroup*,hasPaymentReport*,hasStatusChanges*,include*,invoiceId*,limit*,mandateId*,maskedNumber*,method*,notificationDeliveryId*,page*,paidAt*,paymentGroupId*,paymentReportId*,provider*,reference*,search*,sortBy*,sortDir*,status*,statusChangeId*,updatedAt*}", rawUrl);
    }
    /**
     * Lists payments with filtering, sorting, pagination, optional includes, and relation-exists filters (`has{Relation}` style). Search matches Tillor payment IDs, references, descriptions, customers, and invoices. Use `cardFingerprint` for an exact match on Mollie `channelInfo.details.cardFingerprint`, `maskedNumber` for an exact match on `channelInfo.details.maskedNumber` or `cardMaskedNumber`, or pass the same values via `search`. Json path filters such as `channelInfo.details.maskedNumber` are also supported.
     * @return a {@link PaymentsGetResponse}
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
    public PaymentsGetResponse get() {
        return get(null);
    }
    /**
     * Lists payments with filtering, sorting, pagination, optional includes, and relation-exists filters (`has{Relation}` style). Search matches Tillor payment IDs, references, descriptions, customers, and invoices. Use `cardFingerprint` for an exact match on Mollie `channelInfo.details.cardFingerprint`, `maskedNumber` for an exact match on `channelInfo.details.maskedNumber` or `cardMaskedNumber`, or pass the same values via `search`. Json path filters such as `channelInfo.details.maskedNumber` are also supported.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link PaymentsGetResponse}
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
    public PaymentsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, PaymentsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists payments with filtering, sorting, pagination, optional includes, and relation-exists filters (`has{Relation}` style). Search matches Tillor payment IDs, references, descriptions, customers, and invoices. Use `cardFingerprint` for an exact match on Mollie `channelInfo.details.cardFingerprint`, `maskedNumber` for an exact match on `channelInfo.details.maskedNumber` or `cardMaskedNumber`, or pass the same values via `search`. Json path filters such as `channelInfo.details.maskedNumber` are also supported.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists payments with filtering, sorting, pagination, optional includes, and relation-exists filters (`has{Relation}` style). Search matches Tillor payment IDs, references, descriptions, customers, and invoices. Use `cardFingerprint` for an exact match on Mollie `channelInfo.details.cardFingerprint`, `maskedNumber` for an exact match on `channelInfo.details.maskedNumber` or `cardMaskedNumber`, or pass the same values via `search`. Json path filters such as `channelInfo.details.maskedNumber` are also supported.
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
     * @return a {@link PaymentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new PaymentsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists payments with filtering, sorting, pagination, optional includes, and relation-exists filters (`has{Relation}` style). Search matches Tillor payment IDs, references, descriptions, customers, and invoices. Use `cardFingerprint` for an exact match on Mollie `channelInfo.details.cardFingerprint`, `maskedNumber` for an exact match on `channelInfo.details.maskedNumber` or `cardMaskedNumber`, or pass the same values via `search`. Json path filters such as `channelInfo.details.maskedNumber` are also supported.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String accountingSoftwareMetadata;
        @jakarta.annotation.Nullable
        public String accountingSoftwareProvider;
        @jakarta.annotation.Nullable
        public Double amount;
        @jakarta.annotation.Nullable
        public Double amountRefunded;
        @jakarta.annotation.Nullable
        public Double amountRemaining;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String cardFingerprint;
        @jakarta.annotation.Nullable
        public String channel;
        @jakarta.annotation.Nullable
        public String channelInfo;
        @jakarta.annotation.Nullable
        public String commentId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String createdById;
        @jakarta.annotation.Nullable
        public String currency;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String delayUntil;
        @jakarta.annotation.Nullable
        public String description;
        @jakarta.annotation.Nullable
        public String errorMessage;
        @jakarta.annotation.Nullable
        public String errorMessageTranslationKey;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String expiresAt;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasComments;
        @jakarta.annotation.Nullable
        public Boolean hasCreatedBy;
        @jakarta.annotation.Nullable
        public Boolean hasCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasMandate;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoComments;
        @jakarta.annotation.Nullable
        public Boolean hasNoCreatedBy;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasNoMandate;
        @jakarta.annotation.Nullable
        public Boolean hasNoNotificationDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasNoPaymentGroup;
        @jakarta.annotation.Nullable
        public Boolean hasNoPaymentReport;
        @jakarta.annotation.Nullable
        public Boolean hasNoStatusChanges;
        @jakarta.annotation.Nullable
        public Boolean hasNotificationDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasPaymentGroup;
        @jakarta.annotation.Nullable
        public Boolean hasPaymentReport;
        @jakarta.annotation.Nullable
        public Boolean hasStatusChanges;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String invoiceId;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String mandateId;
        @jakarta.annotation.Nullable
        public String maskedNumber;
        @jakarta.annotation.Nullable
        public String method;
        @jakarta.annotation.Nullable
        public String notificationDeliveryId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paidAt;
        @jakarta.annotation.Nullable
        public String paymentGroupId;
        @jakarta.annotation.Nullable
        public String paymentReportId;
        @jakarta.annotation.Nullable
        public String provider;
        @jakarta.annotation.Nullable
        public String reference;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String statusChangeId;
        @jakarta.annotation.Nullable
        public String updatedAt;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("accountingSoftwareMetadata", accountingSoftwareMetadata);
            allQueryParams.put("accountingSoftwareProvider", accountingSoftwareProvider);
            allQueryParams.put("amount", amount);
            allQueryParams.put("amountRefunded", amountRefunded);
            allQueryParams.put("amountRemaining", amountRemaining);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("cardFingerprint", cardFingerprint);
            allQueryParams.put("channel", channel);
            allQueryParams.put("channelInfo", channelInfo);
            allQueryParams.put("commentId", commentId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("createdById", createdById);
            allQueryParams.put("currency", currency);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("delayUntil", delayUntil);
            allQueryParams.put("description", description);
            allQueryParams.put("errorMessage", errorMessage);
            allQueryParams.put("errorMessageTranslationKey", errorMessageTranslationKey);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("expiresAt", expiresAt);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasComments", hasComments);
            allQueryParams.put("hasCreatedBy", hasCreatedBy);
            allQueryParams.put("hasCustomer", hasCustomer);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasInvoice", hasInvoice);
            allQueryParams.put("hasMandate", hasMandate);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoComments", hasNoComments);
            allQueryParams.put("hasNoCreatedBy", hasNoCreatedBy);
            allQueryParams.put("hasNoCustomer", hasNoCustomer);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoInvoice", hasNoInvoice);
            allQueryParams.put("hasNoMandate", hasNoMandate);
            allQueryParams.put("hasNoNotificationDeliveries", hasNoNotificationDeliveries);
            allQueryParams.put("hasNoPaymentGroup", hasNoPaymentGroup);
            allQueryParams.put("hasNoPaymentReport", hasNoPaymentReport);
            allQueryParams.put("hasNoStatusChanges", hasNoStatusChanges);
            allQueryParams.put("hasNotificationDeliveries", hasNotificationDeliveries);
            allQueryParams.put("hasPaymentGroup", hasPaymentGroup);
            allQueryParams.put("hasPaymentReport", hasPaymentReport);
            allQueryParams.put("hasStatusChanges", hasStatusChanges);
            allQueryParams.put("invoiceId", invoiceId);
            allQueryParams.put("limit", limit);
            allQueryParams.put("mandateId", mandateId);
            allQueryParams.put("maskedNumber", maskedNumber);
            allQueryParams.put("method", method);
            allQueryParams.put("notificationDeliveryId", notificationDeliveryId);
            allQueryParams.put("page", page);
            allQueryParams.put("paidAt", paidAt);
            allQueryParams.put("paymentGroupId", paymentGroupId);
            allQueryParams.put("paymentReportId", paymentReportId);
            allQueryParams.put("provider", provider);
            allQueryParams.put("reference", reference);
            allQueryParams.put("search", search);
            allQueryParams.put("status", status);
            allQueryParams.put("statusChangeId", statusChangeId);
            allQueryParams.put("updatedAt", updatedAt);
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
