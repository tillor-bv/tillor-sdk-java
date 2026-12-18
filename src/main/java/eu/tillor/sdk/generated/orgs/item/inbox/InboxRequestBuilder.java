package eu.tillor.sdk.generated.orgs.item.inbox;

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
import eu.tillor.sdk.generated.orgs.item.inbox.channelavailability.ChannelAvailabilityRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.messages.MessagesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.syncmessengerconversations.SyncMessengerConversationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.tags.TagsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.ThreadsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.translationsettings.TranslationSettingsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.unreadcount.UnreadCountRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.website.WebsiteRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/inbox
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class InboxRequestBuilder extends BaseRequestBuilder {
    /**
     * The channelAvailability property
     * @return a {@link ChannelAvailabilityRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ChannelAvailabilityRequestBuilder channelAvailability() {
        return new ChannelAvailabilityRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The messages property
     * @return a {@link MessagesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MessagesRequestBuilder messages() {
        return new MessagesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The syncMessengerConversations property
     * @return a {@link SyncMessengerConversationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SyncMessengerConversationsRequestBuilder syncMessengerConversations() {
        return new SyncMessengerConversationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tags property
     * @return a {@link TagsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TagsRequestBuilder tags() {
        return new TagsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The threads property
     * @return a {@link ThreadsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ThreadsRequestBuilder threads() {
        return new ThreadsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The translationSettings property
     * @return a {@link TranslationSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TranslationSettingsRequestBuilder translationSettings() {
        return new TranslationSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The unreadCount property
     * @return a {@link UnreadCountRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnreadCountRequestBuilder unreadCount() {
        return new UnreadCountRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The website property
     * @return a {@link WebsiteRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WebsiteRequestBuilder website() {
        return new WebsiteRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link InboxRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public InboxRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/inbox{?aiAssistantMode*,aiAssistantPausedUntil*,aiHandoffId*,channel*,contactId*,createdAt*,customerId*,emailReplyTokenId*,eventId*,externalThreadId*,hasAiHandoffs*,hasContact*,hasCustomer*,hasEmailReplyTokens*,hasEvents*,hasMessages*,hasNoAiHandoffs*,hasNoContact*,hasNoCustomer*,hasNoEmailReplyTokens*,hasNoEvents*,hasNoMessages*,hasNoSendOperations*,hasNoTags*,hasNoTasks*,hasSendOperations*,hasTags*,hasTasks*,hasUnread*,include*,lastMessageAt*,lastMessageDirection*,lastMessagePreview*,limit*,messageId*,page*,participantAvatarS3Folder*,participantAvatarS3Key*,participantCurrentPageUrl*,participantCustomFields*,participantDisplayName*,participantEmail*,participantExternalId*,participantIpAddress*,participantLastSeenAt*,participantLocale*,participantPhone*,participantTracingData*,participantTypingExpiresAt*,participantUnreadFollowupEmailSentAt*,participantUserAgent*,pinnedAt*,search*,sendOperationId*,sortBy*,sortDir*,staffTypingExpiresAt*,status*,tagId*,taskId*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link InboxRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public InboxRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/inbox{?aiAssistantMode*,aiAssistantPausedUntil*,aiHandoffId*,channel*,contactId*,createdAt*,customerId*,emailReplyTokenId*,eventId*,externalThreadId*,hasAiHandoffs*,hasContact*,hasCustomer*,hasEmailReplyTokens*,hasEvents*,hasMessages*,hasNoAiHandoffs*,hasNoContact*,hasNoCustomer*,hasNoEmailReplyTokens*,hasNoEvents*,hasNoMessages*,hasNoSendOperations*,hasNoTags*,hasNoTasks*,hasSendOperations*,hasTags*,hasTasks*,hasUnread*,include*,lastMessageAt*,lastMessageDirection*,lastMessagePreview*,limit*,messageId*,page*,participantAvatarS3Folder*,participantAvatarS3Key*,participantCurrentPageUrl*,participantCustomFields*,participantDisplayName*,participantEmail*,participantExternalId*,participantIpAddress*,participantLastSeenAt*,participantLocale*,participantPhone*,participantTracingData*,participantTypingExpiresAt*,participantUnreadFollowupEmailSentAt*,participantUserAgent*,pinnedAt*,search*,sendOperationId*,sortBy*,sortDir*,staffTypingExpiresAt*,status*,tagId*,taskId*,updatedAt*}", rawUrl);
    }
    /**
     * Lists omnichannel inbox conversation threads for the organization.
     * @return a {@link InboxGetResponse}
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
    public InboxGetResponse get() {
        return get(null);
    }
    /**
     * Lists omnichannel inbox conversation threads for the organization.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link InboxGetResponse}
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
    public InboxGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, InboxGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists omnichannel inbox conversation threads for the organization.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists omnichannel inbox conversation threads for the organization.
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
     * @return a {@link InboxRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InboxRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new InboxRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists omnichannel inbox conversation threads for the organization.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String aiAssistantMode;
        @jakarta.annotation.Nullable
        public String aiAssistantPausedUntil;
        @jakarta.annotation.Nullable
        public String aiHandoffId;
        @jakarta.annotation.Nullable
        public String channel;
        @jakarta.annotation.Nullable
        public String contactId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String emailReplyTokenId;
        @jakarta.annotation.Nullable
        public String eventId;
        @jakarta.annotation.Nullable
        public String externalThreadId;
        @jakarta.annotation.Nullable
        public Boolean hasAiHandoffs;
        @jakarta.annotation.Nullable
        public Boolean hasContact;
        @jakarta.annotation.Nullable
        public Boolean hasCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasEmailReplyTokens;
        @jakarta.annotation.Nullable
        public Boolean hasEvents;
        @jakarta.annotation.Nullable
        public Boolean hasMessages;
        @jakarta.annotation.Nullable
        public Boolean hasNoAiHandoffs;
        @jakarta.annotation.Nullable
        public Boolean hasNoContact;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoEmailReplyTokens;
        @jakarta.annotation.Nullable
        public Boolean hasNoEvents;
        @jakarta.annotation.Nullable
        public Boolean hasNoMessages;
        @jakarta.annotation.Nullable
        public Boolean hasNoSendOperations;
        @jakarta.annotation.Nullable
        public Boolean hasNoTags;
        @jakarta.annotation.Nullable
        public Boolean hasNoTasks;
        @jakarta.annotation.Nullable
        public Boolean hasSendOperations;
        @jakarta.annotation.Nullable
        public Boolean hasTags;
        @jakarta.annotation.Nullable
        public Boolean hasTasks;
        @jakarta.annotation.Nullable
        public Boolean hasUnread;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String lastMessageAt;
        @jakarta.annotation.Nullable
        public String lastMessageDirection;
        @jakarta.annotation.Nullable
        public String lastMessagePreview;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String messageId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String participantAvatarS3Folder;
        @jakarta.annotation.Nullable
        public String participantAvatarS3Key;
        @jakarta.annotation.Nullable
        public String participantCurrentPageUrl;
        @jakarta.annotation.Nullable
        public String participantCustomFields;
        @jakarta.annotation.Nullable
        public String participantDisplayName;
        @jakarta.annotation.Nullable
        public String participantEmail;
        @jakarta.annotation.Nullable
        public String participantExternalId;
        @jakarta.annotation.Nullable
        public String participantIpAddress;
        @jakarta.annotation.Nullable
        public String participantLastSeenAt;
        @jakarta.annotation.Nullable
        public String participantLocale;
        @jakarta.annotation.Nullable
        public String participantPhone;
        @jakarta.annotation.Nullable
        public String participantTracingData;
        @jakarta.annotation.Nullable
        public String participantTypingExpiresAt;
        @jakarta.annotation.Nullable
        public String participantUnreadFollowupEmailSentAt;
        @jakarta.annotation.Nullable
        public String participantUserAgent;
        @jakarta.annotation.Nullable
        public String pinnedAt;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public String sendOperationId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String staffTypingExpiresAt;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String tagId;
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
            allQueryParams.put("aiAssistantMode", aiAssistantMode);
            allQueryParams.put("aiAssistantPausedUntil", aiAssistantPausedUntil);
            allQueryParams.put("aiHandoffId", aiHandoffId);
            allQueryParams.put("channel", channel);
            allQueryParams.put("contactId", contactId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("emailReplyTokenId", emailReplyTokenId);
            allQueryParams.put("eventId", eventId);
            allQueryParams.put("externalThreadId", externalThreadId);
            allQueryParams.put("hasAiHandoffs", hasAiHandoffs);
            allQueryParams.put("hasContact", hasContact);
            allQueryParams.put("hasCustomer", hasCustomer);
            allQueryParams.put("hasEmailReplyTokens", hasEmailReplyTokens);
            allQueryParams.put("hasEvents", hasEvents);
            allQueryParams.put("hasMessages", hasMessages);
            allQueryParams.put("hasNoAiHandoffs", hasNoAiHandoffs);
            allQueryParams.put("hasNoContact", hasNoContact);
            allQueryParams.put("hasNoCustomer", hasNoCustomer);
            allQueryParams.put("hasNoEmailReplyTokens", hasNoEmailReplyTokens);
            allQueryParams.put("hasNoEvents", hasNoEvents);
            allQueryParams.put("hasNoMessages", hasNoMessages);
            allQueryParams.put("hasNoSendOperations", hasNoSendOperations);
            allQueryParams.put("hasNoTags", hasNoTags);
            allQueryParams.put("hasNoTasks", hasNoTasks);
            allQueryParams.put("hasSendOperations", hasSendOperations);
            allQueryParams.put("hasTags", hasTags);
            allQueryParams.put("hasTasks", hasTasks);
            allQueryParams.put("hasUnread", hasUnread);
            allQueryParams.put("lastMessageAt", lastMessageAt);
            allQueryParams.put("lastMessageDirection", lastMessageDirection);
            allQueryParams.put("lastMessagePreview", lastMessagePreview);
            allQueryParams.put("limit", limit);
            allQueryParams.put("messageId", messageId);
            allQueryParams.put("page", page);
            allQueryParams.put("participantAvatarS3Folder", participantAvatarS3Folder);
            allQueryParams.put("participantAvatarS3Key", participantAvatarS3Key);
            allQueryParams.put("participantCurrentPageUrl", participantCurrentPageUrl);
            allQueryParams.put("participantCustomFields", participantCustomFields);
            allQueryParams.put("participantDisplayName", participantDisplayName);
            allQueryParams.put("participantEmail", participantEmail);
            allQueryParams.put("participantExternalId", participantExternalId);
            allQueryParams.put("participantIpAddress", participantIpAddress);
            allQueryParams.put("participantLastSeenAt", participantLastSeenAt);
            allQueryParams.put("participantLocale", participantLocale);
            allQueryParams.put("participantPhone", participantPhone);
            allQueryParams.put("participantTracingData", participantTracingData);
            allQueryParams.put("participantTypingExpiresAt", participantTypingExpiresAt);
            allQueryParams.put("participantUnreadFollowupEmailSentAt", participantUnreadFollowupEmailSentAt);
            allQueryParams.put("participantUserAgent", participantUserAgent);
            allQueryParams.put("pinnedAt", pinnedAt);
            allQueryParams.put("search", search);
            allQueryParams.put("sendOperationId", sendOperationId);
            allQueryParams.put("staffTypingExpiresAt", staffTypingExpiresAt);
            allQueryParams.put("status", status);
            allQueryParams.put("tagId", tagId);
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
}
