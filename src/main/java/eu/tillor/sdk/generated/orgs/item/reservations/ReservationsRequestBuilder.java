package eu.tillor.sdk.generated.orgs.item.reservations;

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
import eu.tillor.sdk.generated.models.ReservationWithCustomer;
import eu.tillor.sdk.generated.models.ReservationWithRelationsPage;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.reservations.item.ItemRequestBuilder;
import java.time.OffsetDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/reservations
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReservationsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.reservations.item collection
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
     * Instantiates a new {@link ReservationsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ReservationsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/reservations{?accessMethodId*,allowOnlinePayments*,arrivalReminderSentAt*,auditLogId*,balanceReminderSentAt*,bookingReference*,bookingSnapshot*,canceledAt*,checkIn*,checkOut*,checkedInAt*,checkedOutAt*,checkoutFollowUpSentAt*,commentId*,createdAt*,customFields*,customerId*,displayId*,eventLogId*,extraId*,guestSegmentId*,hasAccessMethods*,hasAuditLogs*,hasComments*,hasEventLogs*,hasExtras*,hasGuestSegments*,hasInvoice*,hasInvoiceItems*,hasNoAccessMethods*,hasNoAuditLogs*,hasNoComments*,hasNoEventLogs*,hasNoExtras*,hasNoGuestSegments*,hasNoInvoice*,hasNoInvoiceItems*,hasNoOccupations*,hasNoPreferredTerrain*,hasNoReservationGroup*,hasNoTasks*,hasOccupations*,hasPreferredTerrain*,hasReservationGroup*,hasTasks*,holdExpiresAt*,include*,invoiceId*,invoiceItemId*,licensePlates*,limit*,mapUpcomingHorizonDays*,mapViewOn*,note*,numberOfAdults*,numberOfAnimals*,numberOfChildren*,numberOfToddlers*,occupationId*,page*,paidUntil*,pendingPaymentMailSentAt*,preferredTerrainId*,reservationGroupId*,sendConfirmationEmails*,sortBy*,sortDir*,source*,status*,taskId*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link ReservationsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ReservationsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/reservations{?accessMethodId*,allowOnlinePayments*,arrivalReminderSentAt*,auditLogId*,balanceReminderSentAt*,bookingReference*,bookingSnapshot*,canceledAt*,checkIn*,checkOut*,checkedInAt*,checkedOutAt*,checkoutFollowUpSentAt*,commentId*,createdAt*,customFields*,customerId*,displayId*,eventLogId*,extraId*,guestSegmentId*,hasAccessMethods*,hasAuditLogs*,hasComments*,hasEventLogs*,hasExtras*,hasGuestSegments*,hasInvoice*,hasInvoiceItems*,hasNoAccessMethods*,hasNoAuditLogs*,hasNoComments*,hasNoEventLogs*,hasNoExtras*,hasNoGuestSegments*,hasNoInvoice*,hasNoInvoiceItems*,hasNoOccupations*,hasNoPreferredTerrain*,hasNoReservationGroup*,hasNoTasks*,hasOccupations*,hasPreferredTerrain*,hasReservationGroup*,hasTasks*,holdExpiresAt*,include*,invoiceId*,invoiceItemId*,licensePlates*,limit*,mapUpcomingHorizonDays*,mapViewOn*,note*,numberOfAdults*,numberOfAnimals*,numberOfChildren*,numberOfToddlers*,occupationId*,page*,paidUntil*,pendingPaymentMailSentAt*,preferredTerrainId*,reservationGroupId*,sendConfirmationEmails*,sortBy*,sortDir*,source*,status*,taskId*,updatedAt*}", rawUrl);
    }
    /**
     * Lists reservations with pagination, filtering, sorting, and includes.
     * @return a {@link ReservationWithRelationsPage}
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
    public ReservationWithRelationsPage get() {
        return get(null);
    }
    /**
     * Lists reservations with pagination, filtering, sorting, and includes.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ReservationWithRelationsPage}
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
    public ReservationWithRelationsPage get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, ReservationWithRelationsPage::createFromDiscriminatorValue);
    }
    /**
     * Creates a new reservation.
     * @param body The request body
     * @return a {@link ReservationWithCustomer}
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
    public ReservationWithCustomer post(@jakarta.annotation.Nonnull final ReservationsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new reservation.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ReservationWithCustomer}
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
    public ReservationWithCustomer post(@jakarta.annotation.Nonnull final ReservationsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, ReservationWithCustomer::createFromDiscriminatorValue);
    }
    /**
     * Lists reservations with pagination, filtering, sorting, and includes.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists reservations with pagination, filtering, sorting, and includes.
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
     * Creates a new reservation.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final ReservationsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new reservation.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final ReservationsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link ReservationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReservationsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ReservationsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists reservations with pagination, filtering, sorting, and includes.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String accessMethodId;
        @jakarta.annotation.Nullable
        public Boolean allowOnlinePayments;
        @jakarta.annotation.Nullable
        public String arrivalReminderSentAt;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String balanceReminderSentAt;
        @jakarta.annotation.Nullable
        public String bookingReference;
        @jakarta.annotation.Nullable
        public String bookingSnapshot;
        @jakarta.annotation.Nullable
        public String canceledAt;
        @jakarta.annotation.Nullable
        public String checkedInAt;
        @jakarta.annotation.Nullable
        public String checkedOutAt;
        @jakarta.annotation.Nullable
        public String checkIn;
        @jakarta.annotation.Nullable
        public String checkOut;
        @jakarta.annotation.Nullable
        public String checkoutFollowUpSentAt;
        @jakarta.annotation.Nullable
        public String commentId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String customFields;
        @jakarta.annotation.Nullable
        public String displayId;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String extraId;
        @jakarta.annotation.Nullable
        public String guestSegmentId;
        @jakarta.annotation.Nullable
        public Boolean hasAccessMethods;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasComments;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasExtras;
        @jakarta.annotation.Nullable
        public Boolean hasGuestSegments;
        @jakarta.annotation.Nullable
        public Boolean hasInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasInvoiceItems;
        @jakarta.annotation.Nullable
        public Boolean hasNoAccessMethods;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoComments;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoExtras;
        @jakarta.annotation.Nullable
        public Boolean hasNoGuestSegments;
        @jakarta.annotation.Nullable
        public Boolean hasNoInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasNoInvoiceItems;
        @jakarta.annotation.Nullable
        public Boolean hasNoOccupations;
        @jakarta.annotation.Nullable
        public Boolean hasNoPreferredTerrain;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservationGroup;
        @jakarta.annotation.Nullable
        public Boolean hasNoTasks;
        @jakarta.annotation.Nullable
        public Boolean hasOccupations;
        @jakarta.annotation.Nullable
        public Boolean hasPreferredTerrain;
        @jakarta.annotation.Nullable
        public Boolean hasReservationGroup;
        @jakarta.annotation.Nullable
        public Boolean hasTasks;
        @jakarta.annotation.Nullable
        public String holdExpiresAt;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String invoiceId;
        @jakarta.annotation.Nullable
        public String invoiceItemId;
        @jakarta.annotation.Nullable
        public String licensePlates;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public Integer mapUpcomingHorizonDays;
        @jakarta.annotation.Nullable
        public OffsetDateTime mapViewOn;
        @jakarta.annotation.Nullable
        public String note;
        @jakarta.annotation.Nullable
        public Double numberOfAdults;
        @jakarta.annotation.Nullable
        public Double numberOfAnimals;
        @jakarta.annotation.Nullable
        public Double numberOfChildren;
        @jakarta.annotation.Nullable
        public Double numberOfToddlers;
        @jakarta.annotation.Nullable
        public String occupationId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paidUntil;
        @jakarta.annotation.Nullable
        public String pendingPaymentMailSentAt;
        @jakarta.annotation.Nullable
        public String preferredTerrainId;
        @jakarta.annotation.Nullable
        public String reservationGroupId;
        @jakarta.annotation.Nullable
        public Boolean sendConfirmationEmails;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String source;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String taskId;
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
            allQueryParams.put("accessMethodId", accessMethodId);
            allQueryParams.put("allowOnlinePayments", allowOnlinePayments);
            allQueryParams.put("arrivalReminderSentAt", arrivalReminderSentAt);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("balanceReminderSentAt", balanceReminderSentAt);
            allQueryParams.put("bookingReference", bookingReference);
            allQueryParams.put("bookingSnapshot", bookingSnapshot);
            allQueryParams.put("canceledAt", canceledAt);
            allQueryParams.put("checkIn", checkIn);
            allQueryParams.put("checkOut", checkOut);
            allQueryParams.put("checkedInAt", checkedInAt);
            allQueryParams.put("checkedOutAt", checkedOutAt);
            allQueryParams.put("checkoutFollowUpSentAt", checkoutFollowUpSentAt);
            allQueryParams.put("commentId", commentId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customFields", customFields);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("displayId", displayId);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("extraId", extraId);
            allQueryParams.put("guestSegmentId", guestSegmentId);
            allQueryParams.put("hasAccessMethods", hasAccessMethods);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasComments", hasComments);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasExtras", hasExtras);
            allQueryParams.put("hasGuestSegments", hasGuestSegments);
            allQueryParams.put("hasInvoice", hasInvoice);
            allQueryParams.put("hasInvoiceItems", hasInvoiceItems);
            allQueryParams.put("hasNoAccessMethods", hasNoAccessMethods);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoComments", hasNoComments);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoExtras", hasNoExtras);
            allQueryParams.put("hasNoGuestSegments", hasNoGuestSegments);
            allQueryParams.put("hasNoInvoice", hasNoInvoice);
            allQueryParams.put("hasNoInvoiceItems", hasNoInvoiceItems);
            allQueryParams.put("hasNoOccupations", hasNoOccupations);
            allQueryParams.put("hasNoPreferredTerrain", hasNoPreferredTerrain);
            allQueryParams.put("hasNoReservationGroup", hasNoReservationGroup);
            allQueryParams.put("hasNoTasks", hasNoTasks);
            allQueryParams.put("hasOccupations", hasOccupations);
            allQueryParams.put("hasPreferredTerrain", hasPreferredTerrain);
            allQueryParams.put("hasReservationGroup", hasReservationGroup);
            allQueryParams.put("hasTasks", hasTasks);
            allQueryParams.put("holdExpiresAt", holdExpiresAt);
            allQueryParams.put("invoiceId", invoiceId);
            allQueryParams.put("invoiceItemId", invoiceItemId);
            allQueryParams.put("licensePlates", licensePlates);
            allQueryParams.put("limit", limit);
            allQueryParams.put("mapUpcomingHorizonDays", mapUpcomingHorizonDays);
            allQueryParams.put("mapViewOn", mapViewOn);
            allQueryParams.put("note", note);
            allQueryParams.put("numberOfAdults", numberOfAdults);
            allQueryParams.put("numberOfAnimals", numberOfAnimals);
            allQueryParams.put("numberOfChildren", numberOfChildren);
            allQueryParams.put("numberOfToddlers", numberOfToddlers);
            allQueryParams.put("occupationId", occupationId);
            allQueryParams.put("page", page);
            allQueryParams.put("paidUntil", paidUntil);
            allQueryParams.put("pendingPaymentMailSentAt", pendingPaymentMailSentAt);
            allQueryParams.put("preferredTerrainId", preferredTerrainId);
            allQueryParams.put("reservationGroupId", reservationGroupId);
            allQueryParams.put("sendConfirmationEmails", sendConfirmationEmails);
            allQueryParams.put("source", source);
            allQueryParams.put("status", status);
            allQueryParams.put("taskId", taskId);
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
