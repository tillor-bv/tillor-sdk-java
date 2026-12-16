package eu.tillor.sdk.generated.orgs.item.invoices;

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
import eu.tillor.sdk.generated.models.InvoiceWithItems;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.invoices.dashboardstats.DashboardStatsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.ItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.previewbundlelines.PreviewBundleLinesRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/invoices
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class InvoicesRequestBuilder extends BaseRequestBuilder {
    /**
     * The dashboardStats property
     * @return a {@link DashboardStatsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DashboardStatsRequestBuilder dashboardStats() {
        return new DashboardStatsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The previewBundleLines property
     * @return a {@link PreviewBundleLinesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PreviewBundleLinesRequestBuilder previewBundleLines() {
        return new PreviewBundleLinesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.invoices.item collection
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
     * Instantiates a new {@link InvoicesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public InvoicesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/invoices{?amountOutstanding*,amountPaid*,amountSubtotal*,amountTax*,amountTotal*,auditLogId*,bookedById*,commentId*,createdAt*,currency*,customerId*,customerType*,displayId*,dueDate*,eventLogId*,excludeFromAutomatedReminders*,excludeFromAutomatedRemindersUntil*,hasAuditLogs*,hasBookedBy*,hasComments*,hasEventLogs*,hasItems*,hasMandate*,hasMeterConsumptionBatches*,hasNoAuditLogs*,hasNoBookedBy*,hasNoComments*,hasNoEventLogs*,hasNoItems*,hasNoMandate*,hasNoMeterConsumptionBatches*,hasNoNotificationDeliveries*,hasNoPaymentGroups*,hasNoPayments*,hasNoPrintQueueJobs*,hasNoReservationGroups*,hasNoReservations*,hasNoReversalInvoices*,hasNoReversedFromInvoice*,hasNoTasks*,hasNotificationDeliveries*,hasOutstandingBalance*,hasPaymentGroups*,hasPayments*,hasPrintQueueJobs*,hasReservationGroups*,hasReservations*,hasReversalInvoices*,hasReversedFromInvoice*,hasTasks*,include*,internalNote*,invoiceDate*,itemId*,lastReminderMinDaysAgo*,limit*,mandateCollectionScheduledAt*,mandateId*,meterConsumptionBatchId*,note*,notificationDeliveryId*,originalDisplayId*,page*,paidDate*,paymentGroupId*,paymentId*,paymentStatus*,peppolDocumentId*,peppolProvider*,peppolUblFolder*,peppolUblKey*,printQueueJobId*,productId*,reservationGroupId*,reservationId*,reversalInvoiceId*,reversedFromInvoiceId*,search*,sortBy*,sortDir*,status*,structuredCommunication*,taskId*,type*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link InvoicesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public InvoicesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/invoices{?amountOutstanding*,amountPaid*,amountSubtotal*,amountTax*,amountTotal*,auditLogId*,bookedById*,commentId*,createdAt*,currency*,customerId*,customerType*,displayId*,dueDate*,eventLogId*,excludeFromAutomatedReminders*,excludeFromAutomatedRemindersUntil*,hasAuditLogs*,hasBookedBy*,hasComments*,hasEventLogs*,hasItems*,hasMandate*,hasMeterConsumptionBatches*,hasNoAuditLogs*,hasNoBookedBy*,hasNoComments*,hasNoEventLogs*,hasNoItems*,hasNoMandate*,hasNoMeterConsumptionBatches*,hasNoNotificationDeliveries*,hasNoPaymentGroups*,hasNoPayments*,hasNoPrintQueueJobs*,hasNoReservationGroups*,hasNoReservations*,hasNoReversalInvoices*,hasNoReversedFromInvoice*,hasNoTasks*,hasNotificationDeliveries*,hasOutstandingBalance*,hasPaymentGroups*,hasPayments*,hasPrintQueueJobs*,hasReservationGroups*,hasReservations*,hasReversalInvoices*,hasReversedFromInvoice*,hasTasks*,include*,internalNote*,invoiceDate*,itemId*,lastReminderMinDaysAgo*,limit*,mandateCollectionScheduledAt*,mandateId*,meterConsumptionBatchId*,note*,notificationDeliveryId*,originalDisplayId*,page*,paidDate*,paymentGroupId*,paymentId*,paymentStatus*,peppolDocumentId*,peppolProvider*,peppolUblFolder*,peppolUblKey*,printQueueJobId*,productId*,reservationGroupId*,reservationId*,reversalInvoiceId*,reversedFromInvoiceId*,search*,sortBy*,sortDir*,status*,structuredCommunication*,taskId*,type*,updatedAt*}", rawUrl);
    }
    /**
     * Lists all invoices in the system with pagination support.
     * @return a {@link InvoicesGetResponse}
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
    public InvoicesGetResponse get() {
        return get(null);
    }
    /**
     * Lists all invoices in the system with pagination support.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link InvoicesGetResponse}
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
    public InvoicesGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, InvoicesGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates a new invoice with the provided data.
     * @param body The request body
     * @return a {@link InvoiceWithItems}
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
    public InvoiceWithItems post(@jakarta.annotation.Nonnull final InvoicesPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new invoice with the provided data.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link InvoiceWithItems}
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
    public InvoiceWithItems post(@jakarta.annotation.Nonnull final InvoicesPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, InvoiceWithItems::createFromDiscriminatorValue);
    }
    /**
     * Lists all invoices in the system with pagination support.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists all invoices in the system with pagination support.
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
     * Creates a new invoice with the provided data.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final InvoicesPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new invoice with the provided data.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final InvoicesPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link InvoicesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoicesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new InvoicesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists all invoices in the system with pagination support.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public Double amountOutstanding;
        @jakarta.annotation.Nullable
        public Double amountPaid;
        @jakarta.annotation.Nullable
        public Double amountSubtotal;
        @jakarta.annotation.Nullable
        public Double amountTax;
        @jakarta.annotation.Nullable
        public Double amountTotal;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String bookedById;
        @jakarta.annotation.Nullable
        public String commentId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String currency;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String customerType;
        @jakarta.annotation.Nullable
        public String displayId;
        @jakarta.annotation.Nullable
        public String dueDate;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean excludeFromAutomatedReminders;
        @jakarta.annotation.Nullable
        public String excludeFromAutomatedRemindersUntil;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasBookedBy;
        @jakarta.annotation.Nullable
        public Boolean hasComments;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasItems;
        @jakarta.annotation.Nullable
        public Boolean hasMandate;
        @jakarta.annotation.Nullable
        public Boolean hasMeterConsumptionBatches;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoBookedBy;
        @jakarta.annotation.Nullable
        public Boolean hasNoComments;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoItems;
        @jakarta.annotation.Nullable
        public Boolean hasNoMandate;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeterConsumptionBatches;
        @jakarta.annotation.Nullable
        public Boolean hasNoNotificationDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasNoPaymentGroups;
        @jakarta.annotation.Nullable
        public Boolean hasNoPayments;
        @jakarta.annotation.Nullable
        public Boolean hasNoPrintQueueJobs;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservationGroups;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservations;
        @jakarta.annotation.Nullable
        public Boolean hasNoReversalInvoices;
        @jakarta.annotation.Nullable
        public Boolean hasNoReversedFromInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasNoTasks;
        @jakarta.annotation.Nullable
        public Boolean hasNotificationDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasOutstandingBalance;
        @jakarta.annotation.Nullable
        public Boolean hasPaymentGroups;
        @jakarta.annotation.Nullable
        public Boolean hasPayments;
        @jakarta.annotation.Nullable
        public Boolean hasPrintQueueJobs;
        @jakarta.annotation.Nullable
        public Boolean hasReservationGroups;
        @jakarta.annotation.Nullable
        public Boolean hasReservations;
        @jakarta.annotation.Nullable
        public Boolean hasReversalInvoices;
        @jakarta.annotation.Nullable
        public Boolean hasReversedFromInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasTasks;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String internalNote;
        @jakarta.annotation.Nullable
        public String invoiceDate;
        @jakarta.annotation.Nullable
        public String itemId;
        @jakarta.annotation.Nullable
        public Integer lastReminderMinDaysAgo;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String mandateCollectionScheduledAt;
        @jakarta.annotation.Nullable
        public String mandateId;
        @jakarta.annotation.Nullable
        public String meterConsumptionBatchId;
        @jakarta.annotation.Nullable
        public String note;
        @jakarta.annotation.Nullable
        public String notificationDeliveryId;
        @jakarta.annotation.Nullable
        public String originalDisplayId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paidDate;
        @jakarta.annotation.Nullable
        public String paymentGroupId;
        @jakarta.annotation.Nullable
        public String paymentId;
        @jakarta.annotation.Nullable
        public String paymentStatus;
        @jakarta.annotation.Nullable
        public String peppolDocumentId;
        @jakarta.annotation.Nullable
        public String peppolProvider;
        @jakarta.annotation.Nullable
        public String peppolUblFolder;
        @jakarta.annotation.Nullable
        public String peppolUblKey;
        @jakarta.annotation.Nullable
        public String printQueueJobId;
        @jakarta.annotation.Nullable
        public String productId;
        @jakarta.annotation.Nullable
        public String reservationGroupId;
        @jakarta.annotation.Nullable
        public String reservationId;
        @jakarta.annotation.Nullable
        public String reversalInvoiceId;
        @jakarta.annotation.Nullable
        public String reversedFromInvoiceId;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String structuredCommunication;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public String type;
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
            allQueryParams.put("amountOutstanding", amountOutstanding);
            allQueryParams.put("amountPaid", amountPaid);
            allQueryParams.put("amountSubtotal", amountSubtotal);
            allQueryParams.put("amountTax", amountTax);
            allQueryParams.put("amountTotal", amountTotal);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("bookedById", bookedById);
            allQueryParams.put("commentId", commentId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("currency", currency);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("customerType", customerType);
            allQueryParams.put("displayId", displayId);
            allQueryParams.put("dueDate", dueDate);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("excludeFromAutomatedReminders", excludeFromAutomatedReminders);
            allQueryParams.put("excludeFromAutomatedRemindersUntil", excludeFromAutomatedRemindersUntil);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasBookedBy", hasBookedBy);
            allQueryParams.put("hasComments", hasComments);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasItems", hasItems);
            allQueryParams.put("hasMandate", hasMandate);
            allQueryParams.put("hasMeterConsumptionBatches", hasMeterConsumptionBatches);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoBookedBy", hasNoBookedBy);
            allQueryParams.put("hasNoComments", hasNoComments);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoItems", hasNoItems);
            allQueryParams.put("hasNoMandate", hasNoMandate);
            allQueryParams.put("hasNoMeterConsumptionBatches", hasNoMeterConsumptionBatches);
            allQueryParams.put("hasNoNotificationDeliveries", hasNoNotificationDeliveries);
            allQueryParams.put("hasNoPaymentGroups", hasNoPaymentGroups);
            allQueryParams.put("hasNoPayments", hasNoPayments);
            allQueryParams.put("hasNoPrintQueueJobs", hasNoPrintQueueJobs);
            allQueryParams.put("hasNoReservationGroups", hasNoReservationGroups);
            allQueryParams.put("hasNoReservations", hasNoReservations);
            allQueryParams.put("hasNoReversalInvoices", hasNoReversalInvoices);
            allQueryParams.put("hasNoReversedFromInvoice", hasNoReversedFromInvoice);
            allQueryParams.put("hasNoTasks", hasNoTasks);
            allQueryParams.put("hasNotificationDeliveries", hasNotificationDeliveries);
            allQueryParams.put("hasOutstandingBalance", hasOutstandingBalance);
            allQueryParams.put("hasPaymentGroups", hasPaymentGroups);
            allQueryParams.put("hasPayments", hasPayments);
            allQueryParams.put("hasPrintQueueJobs", hasPrintQueueJobs);
            allQueryParams.put("hasReservationGroups", hasReservationGroups);
            allQueryParams.put("hasReservations", hasReservations);
            allQueryParams.put("hasReversalInvoices", hasReversalInvoices);
            allQueryParams.put("hasReversedFromInvoice", hasReversedFromInvoice);
            allQueryParams.put("hasTasks", hasTasks);
            allQueryParams.put("internalNote", internalNote);
            allQueryParams.put("invoiceDate", invoiceDate);
            allQueryParams.put("itemId", itemId);
            allQueryParams.put("lastReminderMinDaysAgo", lastReminderMinDaysAgo);
            allQueryParams.put("limit", limit);
            allQueryParams.put("mandateCollectionScheduledAt", mandateCollectionScheduledAt);
            allQueryParams.put("mandateId", mandateId);
            allQueryParams.put("meterConsumptionBatchId", meterConsumptionBatchId);
            allQueryParams.put("note", note);
            allQueryParams.put("notificationDeliveryId", notificationDeliveryId);
            allQueryParams.put("originalDisplayId", originalDisplayId);
            allQueryParams.put("page", page);
            allQueryParams.put("paidDate", paidDate);
            allQueryParams.put("paymentGroupId", paymentGroupId);
            allQueryParams.put("paymentId", paymentId);
            allQueryParams.put("paymentStatus", paymentStatus);
            allQueryParams.put("peppolDocumentId", peppolDocumentId);
            allQueryParams.put("peppolProvider", peppolProvider);
            allQueryParams.put("peppolUblFolder", peppolUblFolder);
            allQueryParams.put("peppolUblKey", peppolUblKey);
            allQueryParams.put("printQueueJobId", printQueueJobId);
            allQueryParams.put("productId", productId);
            allQueryParams.put("reservationGroupId", reservationGroupId);
            allQueryParams.put("reservationId", reservationId);
            allQueryParams.put("reversalInvoiceId", reversalInvoiceId);
            allQueryParams.put("reversedFromInvoiceId", reversedFromInvoiceId);
            allQueryParams.put("search", search);
            allQueryParams.put("status", status);
            allQueryParams.put("structuredCommunication", structuredCommunication);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("type", type);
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
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
