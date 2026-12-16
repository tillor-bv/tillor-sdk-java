package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.messages;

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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/inbox/threads/{-id}/messages
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MessagesRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link MessagesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MessagesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/inbox/threads/{%2Did}/messages{?attachmentId*,body*,createdAt*,deletedAt*,deliveredAt*,deliveryErrorMessage*,direction*,editedAt*,externalMessageId*,failedAt*,hasAttachments*,hasNoAttachments*,hasNoReplies*,hasNoReplyToMessage*,hasNoSentByUser*,hasReplies*,hasReplyToMessage*,hasSentByUser*,include*,limit*,metadata*,outboundSenderType*,page*,reactions*,readAt*,replyId*,replyToMessageId*,sentAt*,sentByUserId*,sortBy*,sortDir*}", pathParameters);
    }
    /**
     * Instantiates a new {@link MessagesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MessagesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/inbox/threads/{%2Did}/messages{?attachmentId*,body*,createdAt*,deletedAt*,deliveredAt*,deliveryErrorMessage*,direction*,editedAt*,externalMessageId*,failedAt*,hasAttachments*,hasNoAttachments*,hasNoReplies*,hasNoReplyToMessage*,hasNoSentByUser*,hasReplies*,hasReplyToMessage*,hasSentByUser*,include*,limit*,metadata*,outboundSenderType*,page*,reactions*,readAt*,replyId*,replyToMessageId*,sentAt*,sentByUserId*,sortBy*,sortDir*}", rawUrl);
    }
    /**
     * Returns paginated messages for an inbox thread in chronological order. Omit page to load the latest page first; use previousPage to load older messages.
     * @return a {@link MessagesGetResponse}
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
    public MessagesGetResponse get() {
        return get(null);
    }
    /**
     * Returns paginated messages for an inbox thread in chronological order. Omit page to load the latest page first; use previousPage to load older messages.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link MessagesGetResponse}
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
    public MessagesGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, MessagesGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Returns paginated messages for an inbox thread in chronological order. Omit page to load the latest page first; use previousPage to load older messages.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Returns paginated messages for an inbox thread in chronological order. Omit page to load the latest page first; use previousPage to load older messages.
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
     * @return a {@link MessagesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MessagesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new MessagesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Returns paginated messages for an inbox thread in chronological order. Omit page to load the latest page first; use previousPage to load older messages.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String attachmentId;
        @jakarta.annotation.Nullable
        public String body;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String deletedAt;
        @jakarta.annotation.Nullable
        public String deliveredAt;
        @jakarta.annotation.Nullable
        public String deliveryErrorMessage;
        @jakarta.annotation.Nullable
        public String direction;
        @jakarta.annotation.Nullable
        public String editedAt;
        @jakarta.annotation.Nullable
        public String externalMessageId;
        @jakarta.annotation.Nullable
        public String failedAt;
        @jakarta.annotation.Nullable
        public Boolean hasAttachments;
        @jakarta.annotation.Nullable
        public Boolean hasNoAttachments;
        @jakarta.annotation.Nullable
        public Boolean hasNoReplies;
        @jakarta.annotation.Nullable
        public Boolean hasNoReplyToMessage;
        @jakarta.annotation.Nullable
        public Boolean hasNoSentByUser;
        @jakarta.annotation.Nullable
        public Boolean hasReplies;
        @jakarta.annotation.Nullable
        public Boolean hasReplyToMessage;
        @jakarta.annotation.Nullable
        public Boolean hasSentByUser;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String outboundSenderType;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String reactions;
        @jakarta.annotation.Nullable
        public String readAt;
        @jakarta.annotation.Nullable
        public String replyId;
        @jakarta.annotation.Nullable
        public String replyToMessageId;
        @jakarta.annotation.Nullable
        public String sentAt;
        @jakarta.annotation.Nullable
        public String sentByUserId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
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
            allQueryParams.put("body", body);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("deletedAt", deletedAt);
            allQueryParams.put("deliveredAt", deliveredAt);
            allQueryParams.put("deliveryErrorMessage", deliveryErrorMessage);
            allQueryParams.put("direction", direction);
            allQueryParams.put("editedAt", editedAt);
            allQueryParams.put("externalMessageId", externalMessageId);
            allQueryParams.put("failedAt", failedAt);
            allQueryParams.put("hasAttachments", hasAttachments);
            allQueryParams.put("hasNoAttachments", hasNoAttachments);
            allQueryParams.put("hasNoReplies", hasNoReplies);
            allQueryParams.put("hasNoReplyToMessage", hasNoReplyToMessage);
            allQueryParams.put("hasNoSentByUser", hasNoSentByUser);
            allQueryParams.put("hasReplies", hasReplies);
            allQueryParams.put("hasReplyToMessage", hasReplyToMessage);
            allQueryParams.put("hasSentByUser", hasSentByUser);
            allQueryParams.put("limit", limit);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("outboundSenderType", outboundSenderType);
            allQueryParams.put("page", page);
            allQueryParams.put("reactions", reactions);
            allQueryParams.put("readAt", readAt);
            allQueryParams.put("replyId", replyId);
            allQueryParams.put("replyToMessageId", replyToMessageId);
            allQueryParams.put("sentAt", sentAt);
            allQueryParams.put("sentByUserId", sentByUserId);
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
