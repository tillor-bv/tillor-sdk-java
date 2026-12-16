package eu.tillor.sdk.generated.orgs.item.comments;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import eu.tillor.sdk.generated.models.CommentWithRelationsForCreateComment;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.comments.item.CommentsItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.comments.pdf.PdfRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.comments.tree.TreeRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/comments
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommentsRequestBuilder extends BaseRequestBuilder {
    /**
     * The pdf property
     * @return a {@link PdfRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PdfRequestBuilder pdf() {
        return new PdfRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tree property
     * @return a {@link TreeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TreeRequestBuilder tree() {
        return new TreeRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.comments.item collection
     * @param id Unique identifier of the item
     * @return a {@link CommentsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CommentsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new CommentsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link CommentsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CommentsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/comments{?attachmentId*,auditLogId*,content*,createdAt*,createdById*,customerId*,emailReplyTokenId*,eventLogId*,hasAttachments*,hasAuditLogs*,hasCreatedBy*,hasCustomer*,hasEmailReplyTokens*,hasEventLogs*,hasInvoice*,hasMentionedUsers*,hasMeter*,hasNoAttachments*,hasNoAuditLogs*,hasNoCreatedBy*,hasNoCustomer*,hasNoEmailReplyTokens*,hasNoEventLogs*,hasNoInvoice*,hasNoMentionedUsers*,hasNoMeter*,hasNoParent*,hasNoPayment*,hasNoPaymentReport*,hasNoReplies*,hasNoReservation*,hasNoResolvedBy*,hasNoTask*,hasNoTasks*,hasNoTerrain*,hasParent*,hasPayment*,hasPaymentReport*,hasReplies*,hasReservation*,hasResolvedBy*,hasTask*,hasTasks*,hasTerrain*,inboundEmailId*,include*,invoiceId*,limit*,mentionedUserId*,meterId*,page*,parentId*,paymentId*,paymentReportId*,pinned*,replyId*,reservationId*,resolvedAt*,resolvedById*,sanitizedContent*,search*,sortBy*,sortDir*,style*,taskId*,terrainId*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link CommentsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CommentsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/comments{?attachmentId*,auditLogId*,content*,createdAt*,createdById*,customerId*,emailReplyTokenId*,eventLogId*,hasAttachments*,hasAuditLogs*,hasCreatedBy*,hasCustomer*,hasEmailReplyTokens*,hasEventLogs*,hasInvoice*,hasMentionedUsers*,hasMeter*,hasNoAttachments*,hasNoAuditLogs*,hasNoCreatedBy*,hasNoCustomer*,hasNoEmailReplyTokens*,hasNoEventLogs*,hasNoInvoice*,hasNoMentionedUsers*,hasNoMeter*,hasNoParent*,hasNoPayment*,hasNoPaymentReport*,hasNoReplies*,hasNoReservation*,hasNoResolvedBy*,hasNoTask*,hasNoTasks*,hasNoTerrain*,hasParent*,hasPayment*,hasPaymentReport*,hasReplies*,hasReservation*,hasResolvedBy*,hasTask*,hasTasks*,hasTerrain*,inboundEmailId*,include*,invoiceId*,limit*,mentionedUserId*,meterId*,page*,parentId*,paymentId*,paymentReportId*,pinned*,replyId*,reservationId*,resolvedAt*,resolvedById*,sanitizedContent*,search*,sortBy*,sortDir*,style*,taskId*,terrainId*,updatedAt*}", rawUrl);
    }
    /**
     * Lists comments with filtering, sorting, and pagination.
     * @return a {@link CommentsGetResponse}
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
    public CommentsGetResponse get() {
        return get(null);
    }
    /**
     * Lists comments with filtering, sorting, and pagination.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CommentsGetResponse}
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
    public CommentsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, CommentsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates a new comment with the provided data.
     * @param body The request body
     * @return a {@link CommentWithRelationsForCreateComment}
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
    public CommentWithRelationsForCreateComment post(@jakarta.annotation.Nonnull final CommentsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new comment with the provided data.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CommentWithRelationsForCreateComment}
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
    public CommentWithRelationsForCreateComment post(@jakarta.annotation.Nonnull final CommentsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, CommentWithRelationsForCreateComment::createFromDiscriminatorValue);
    }
    /**
     * Lists comments with filtering, sorting, and pagination.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists comments with filtering, sorting, and pagination.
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
     * Creates a new comment with the provided data.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CommentsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new comment with the provided data.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CommentsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link CommentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CommentsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CommentsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists comments with filtering, sorting, and pagination.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String attachmentId;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String content;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String createdById;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String emailReplyTokenId;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean hasAttachments;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasCreatedBy;
        @jakarta.annotation.Nullable
        public Boolean hasCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasEmailReplyTokens;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasMentionedUsers;
        @jakarta.annotation.Nullable
        public Boolean hasMeter;
        @jakarta.annotation.Nullable
        public Boolean hasNoAttachments;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoCreatedBy;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoEmailReplyTokens;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasNoMentionedUsers;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeter;
        @jakarta.annotation.Nullable
        public Boolean hasNoParent;
        @jakarta.annotation.Nullable
        public Boolean hasNoPayment;
        @jakarta.annotation.Nullable
        public Boolean hasNoPaymentReport;
        @jakarta.annotation.Nullable
        public Boolean hasNoReplies;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservation;
        @jakarta.annotation.Nullable
        public Boolean hasNoResolvedBy;
        @jakarta.annotation.Nullable
        public Boolean hasNoTask;
        @jakarta.annotation.Nullable
        public Boolean hasNoTasks;
        @jakarta.annotation.Nullable
        public Boolean hasNoTerrain;
        @jakarta.annotation.Nullable
        public Boolean hasParent;
        @jakarta.annotation.Nullable
        public Boolean hasPayment;
        @jakarta.annotation.Nullable
        public Boolean hasPaymentReport;
        @jakarta.annotation.Nullable
        public Boolean hasReplies;
        @jakarta.annotation.Nullable
        public Boolean hasReservation;
        @jakarta.annotation.Nullable
        public Boolean hasResolvedBy;
        @jakarta.annotation.Nullable
        public Boolean hasTask;
        @jakarta.annotation.Nullable
        public Boolean hasTasks;
        @jakarta.annotation.Nullable
        public Boolean hasTerrain;
        @jakarta.annotation.Nullable
        public String inboundEmailId;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String invoiceId;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String mentionedUserId;
        @jakarta.annotation.Nullable
        public String meterId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String parentId;
        @jakarta.annotation.Nullable
        public String paymentId;
        @jakarta.annotation.Nullable
        public String paymentReportId;
        @jakarta.annotation.Nullable
        public Boolean pinned;
        @jakarta.annotation.Nullable
        public String replyId;
        @jakarta.annotation.Nullable
        public String reservationId;
        @jakarta.annotation.Nullable
        public String resolvedAt;
        @jakarta.annotation.Nullable
        public String resolvedById;
        @jakarta.annotation.Nullable
        public String sanitizedContent;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String style;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public String terrainId;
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
            allQueryParams.put("attachmentId", attachmentId);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("content", content);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("createdById", createdById);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("emailReplyTokenId", emailReplyTokenId);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("hasAttachments", hasAttachments);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasCreatedBy", hasCreatedBy);
            allQueryParams.put("hasCustomer", hasCustomer);
            allQueryParams.put("hasEmailReplyTokens", hasEmailReplyTokens);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasInvoice", hasInvoice);
            allQueryParams.put("hasMentionedUsers", hasMentionedUsers);
            allQueryParams.put("hasMeter", hasMeter);
            allQueryParams.put("hasNoAttachments", hasNoAttachments);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoCreatedBy", hasNoCreatedBy);
            allQueryParams.put("hasNoCustomer", hasNoCustomer);
            allQueryParams.put("hasNoEmailReplyTokens", hasNoEmailReplyTokens);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoInvoice", hasNoInvoice);
            allQueryParams.put("hasNoMentionedUsers", hasNoMentionedUsers);
            allQueryParams.put("hasNoMeter", hasNoMeter);
            allQueryParams.put("hasNoParent", hasNoParent);
            allQueryParams.put("hasNoPayment", hasNoPayment);
            allQueryParams.put("hasNoPaymentReport", hasNoPaymentReport);
            allQueryParams.put("hasNoReplies", hasNoReplies);
            allQueryParams.put("hasNoReservation", hasNoReservation);
            allQueryParams.put("hasNoResolvedBy", hasNoResolvedBy);
            allQueryParams.put("hasNoTask", hasNoTask);
            allQueryParams.put("hasNoTasks", hasNoTasks);
            allQueryParams.put("hasNoTerrain", hasNoTerrain);
            allQueryParams.put("hasParent", hasParent);
            allQueryParams.put("hasPayment", hasPayment);
            allQueryParams.put("hasPaymentReport", hasPaymentReport);
            allQueryParams.put("hasReplies", hasReplies);
            allQueryParams.put("hasReservation", hasReservation);
            allQueryParams.put("hasResolvedBy", hasResolvedBy);
            allQueryParams.put("hasTask", hasTask);
            allQueryParams.put("hasTasks", hasTasks);
            allQueryParams.put("hasTerrain", hasTerrain);
            allQueryParams.put("inboundEmailId", inboundEmailId);
            allQueryParams.put("invoiceId", invoiceId);
            allQueryParams.put("limit", limit);
            allQueryParams.put("mentionedUserId", mentionedUserId);
            allQueryParams.put("meterId", meterId);
            allQueryParams.put("page", page);
            allQueryParams.put("parentId", parentId);
            allQueryParams.put("paymentId", paymentId);
            allQueryParams.put("paymentReportId", paymentReportId);
            allQueryParams.put("pinned", pinned);
            allQueryParams.put("replyId", replyId);
            allQueryParams.put("reservationId", reservationId);
            allQueryParams.put("resolvedAt", resolvedAt);
            allQueryParams.put("resolvedById", resolvedById);
            allQueryParams.put("sanitizedContent", sanitizedContent);
            allQueryParams.put("search", search);
            allQueryParams.put("style", style);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("terrainId", terrainId);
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
