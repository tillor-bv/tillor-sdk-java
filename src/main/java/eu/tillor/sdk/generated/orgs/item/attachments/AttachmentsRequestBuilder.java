package eu.tillor.sdk.generated.orgs.item.attachments;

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
import eu.tillor.sdk.generated.orgs.item.attachments.item.AttachmentItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.attachments.link.LinkRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.attachments.upload.UploadRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/attachments
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AttachmentsRequestBuilder extends BaseRequestBuilder {
    /**
     * The link property
     * @return a {@link LinkRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LinkRequestBuilder link() {
        return new LinkRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The upload property
     * @return a {@link UploadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UploadRequestBuilder upload() {
        return new UploadRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.attachments.item collection
     * @param attachmentId Unique identifier of the item
     * @return a {@link AttachmentItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AttachmentItemRequestBuilder byAttachmentId(@jakarta.annotation.Nonnull final String attachmentId) {
        Objects.requireNonNull(attachmentId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("attachment%2Did", attachmentId);
        return new AttachmentItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link AttachmentsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AttachmentsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/attachments{?commentId*,createdAt*,createdById*,customFieldEntity*,customFieldPath*,eventLogId*,hasComment*,hasCreatedBy*,hasEventLog*,hasInboxMessage*,hasMeterReading*,hasNoComment*,hasNoCreatedBy*,hasNoEventLog*,hasNoInboxMessage*,hasNoMeterReading*,hasNoTask*,hasNoTillieKnowledgeSource*,hasTask*,hasTillieKnowledgeSource*,inboxMessageId*,include*,limit*,meterReadingId*,mimeType*,page*,previewS3Key*,s3Folder*,s3Key*,size*,sortBy*,sortDir*,storageType*,taskId*,tillieKnowledgeSourceId*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link AttachmentsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AttachmentsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/attachments{?commentId*,createdAt*,createdById*,customFieldEntity*,customFieldPath*,eventLogId*,hasComment*,hasCreatedBy*,hasEventLog*,hasInboxMessage*,hasMeterReading*,hasNoComment*,hasNoCreatedBy*,hasNoEventLog*,hasNoInboxMessage*,hasNoMeterReading*,hasNoTask*,hasNoTillieKnowledgeSource*,hasTask*,hasTillieKnowledgeSource*,inboxMessageId*,include*,limit*,meterReadingId*,mimeType*,page*,previewS3Key*,s3Folder*,s3Key*,size*,sortBy*,sortDir*,storageType*,taskId*,tillieKnowledgeSourceId*,updatedAt*}", rawUrl);
    }
    /**
     * Lists the attachments the caller may read, with filtering, sorting, and pagination: inbox attachments need `inbox:read`, task attachments `tasks:read` and a visible task, comment attachments `comments:read`, meter reading pictures `meters:read`, event log attachments read access to the entry; an upload not linked to anything yet only its uploader.
     * @return a {@link AttachmentsGetResponse}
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
    public AttachmentsGetResponse get() {
        return get(null);
    }
    /**
     * Lists the attachments the caller may read, with filtering, sorting, and pagination: inbox attachments need `inbox:read`, task attachments `tasks:read` and a visible task, comment attachments `comments:read`, meter reading pictures `meters:read`, event log attachments read access to the entry; an upload not linked to anything yet only its uploader.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link AttachmentsGetResponse}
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
    public AttachmentsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, AttachmentsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists the attachments the caller may read, with filtering, sorting, and pagination: inbox attachments need `inbox:read`, task attachments `tasks:read` and a visible task, comment attachments `comments:read`, meter reading pictures `meters:read`, event log attachments read access to the entry; an upload not linked to anything yet only its uploader.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists the attachments the caller may read, with filtering, sorting, and pagination: inbox attachments need `inbox:read`, task attachments `tasks:read` and a visible task, comment attachments `comments:read`, meter reading pictures `meters:read`, event log attachments read access to the entry; an upload not linked to anything yet only its uploader.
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
     * @return a {@link AttachmentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AttachmentsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AttachmentsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists the attachments the caller may read, with filtering, sorting, and pagination: inbox attachments need `inbox:read`, task attachments `tasks:read` and a visible task, comment attachments `comments:read`, meter reading pictures `meters:read`, event log attachments read access to the entry; an upload not linked to anything yet only its uploader.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String commentId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String createdById;
        @jakarta.annotation.Nullable
        public String customFieldEntity;
        @jakarta.annotation.Nullable
        public String customFieldPath;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean hasComment;
        @jakarta.annotation.Nullable
        public Boolean hasCreatedBy;
        @jakarta.annotation.Nullable
        public Boolean hasEventLog;
        @jakarta.annotation.Nullable
        public Boolean hasInboxMessage;
        @jakarta.annotation.Nullable
        public Boolean hasMeterReading;
        @jakarta.annotation.Nullable
        public Boolean hasNoComment;
        @jakarta.annotation.Nullable
        public Boolean hasNoCreatedBy;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLog;
        @jakarta.annotation.Nullable
        public Boolean hasNoInboxMessage;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeterReading;
        @jakarta.annotation.Nullable
        public Boolean hasNoTask;
        @jakarta.annotation.Nullable
        public Boolean hasNoTillieKnowledgeSource;
        @jakarta.annotation.Nullable
        public Boolean hasTask;
        @jakarta.annotation.Nullable
        public Boolean hasTillieKnowledgeSource;
        @jakarta.annotation.Nullable
        public String inboxMessageId;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String meterReadingId;
        @jakarta.annotation.Nullable
        public String mimeType;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String previewS3Key;
        @jakarta.annotation.Nullable
        public String s3Folder;
        @jakarta.annotation.Nullable
        public String s3Key;
        @jakarta.annotation.Nullable
        public Double size;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String storageType;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public String tillieKnowledgeSourceId;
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
            allQueryParams.put("commentId", commentId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("createdById", createdById);
            allQueryParams.put("customFieldEntity", customFieldEntity);
            allQueryParams.put("customFieldPath", customFieldPath);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("hasComment", hasComment);
            allQueryParams.put("hasCreatedBy", hasCreatedBy);
            allQueryParams.put("hasEventLog", hasEventLog);
            allQueryParams.put("hasInboxMessage", hasInboxMessage);
            allQueryParams.put("hasMeterReading", hasMeterReading);
            allQueryParams.put("hasNoComment", hasNoComment);
            allQueryParams.put("hasNoCreatedBy", hasNoCreatedBy);
            allQueryParams.put("hasNoEventLog", hasNoEventLog);
            allQueryParams.put("hasNoInboxMessage", hasNoInboxMessage);
            allQueryParams.put("hasNoMeterReading", hasNoMeterReading);
            allQueryParams.put("hasNoTask", hasNoTask);
            allQueryParams.put("hasNoTillieKnowledgeSource", hasNoTillieKnowledgeSource);
            allQueryParams.put("hasTask", hasTask);
            allQueryParams.put("hasTillieKnowledgeSource", hasTillieKnowledgeSource);
            allQueryParams.put("inboxMessageId", inboxMessageId);
            allQueryParams.put("limit", limit);
            allQueryParams.put("meterReadingId", meterReadingId);
            allQueryParams.put("mimeType", mimeType);
            allQueryParams.put("page", page);
            allQueryParams.put("previewS3Key", previewS3Key);
            allQueryParams.put("s3Folder", s3Folder);
            allQueryParams.put("s3Key", s3Key);
            allQueryParams.put("size", size);
            allQueryParams.put("storageType", storageType);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("tillieKnowledgeSourceId", tillieKnowledgeSourceId);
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
