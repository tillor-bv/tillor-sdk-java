package eu.tillor.sdk.generated.orgs.item.inbox.threads.item;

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
import eu.tillor.sdk.generated.models.InboxThreadWithRelations;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.archive.ArchiveRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.detectlanguage.DetectLanguageRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.ensuretranslations.EnsureTranslationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.export.ExportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.generateaidraftreply.GenerateAiDraftReplyRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.markinbounddelivered.MarkInboundDeliveredRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.messages.MessagesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.participantavatar.ParticipantAvatarRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.participantprofile.ParticipantProfileRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.pin.PinRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.previewoutboundtranslation.PreviewOutboundTranslationRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.sync.SyncRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.typing.TypingRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.unarchive.UnarchiveRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.inbox.threads.item.unpin.UnpinRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/inbox/threads/{-id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The archive property
     * @return a {@link ArchiveRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ArchiveRequestBuilder archive() {
        return new ArchiveRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The detectLanguage property
     * @return a {@link DetectLanguageRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DetectLanguageRequestBuilder detectLanguage() {
        return new DetectLanguageRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The ensureTranslations property
     * @return a {@link EnsureTranslationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EnsureTranslationsRequestBuilder ensureTranslations() {
        return new EnsureTranslationsRequestBuilder(pathParameters, requestAdapter);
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
     * The generateAiDraftReply property
     * @return a {@link GenerateAiDraftReplyRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GenerateAiDraftReplyRequestBuilder generateAiDraftReply() {
        return new GenerateAiDraftReplyRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The markInboundDelivered property
     * @return a {@link MarkInboundDeliveredRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MarkInboundDeliveredRequestBuilder markInboundDelivered() {
        return new MarkInboundDeliveredRequestBuilder(pathParameters, requestAdapter);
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
     * The participantAvatar property
     * @return a {@link ParticipantAvatarRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ParticipantAvatarRequestBuilder participantAvatar() {
        return new ParticipantAvatarRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The participantProfile property
     * @return a {@link ParticipantProfileRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ParticipantProfileRequestBuilder participantProfile() {
        return new ParticipantProfileRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The pin property
     * @return a {@link PinRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PinRequestBuilder pin() {
        return new PinRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The previewOutboundTranslation property
     * @return a {@link PreviewOutboundTranslationRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PreviewOutboundTranslationRequestBuilder previewOutboundTranslation() {
        return new PreviewOutboundTranslationRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sync property
     * @return a {@link SyncRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SyncRequestBuilder sync() {
        return new SyncRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The typing property
     * @return a {@link TypingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TypingRequestBuilder typing() {
        return new TypingRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The unarchive property
     * @return a {@link UnarchiveRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnarchiveRequestBuilder unarchive() {
        return new UnarchiveRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The unpin property
     * @return a {@link UnpinRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnpinRequestBuilder unpin() {
        return new UnpinRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/inbox/threads/{%2Did}{?include*}", pathParameters);
    }
    /**
     * Instantiates a new {@link ItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/inbox/threads/{%2Did}{?include*}", rawUrl);
    }
    /**
     * Returns a single inbox thread (metadata without messages).
     * @return a {@link GetResponse}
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
    public GetResponse get() {
        return get(null);
    }
    /**
     * Returns a single inbox thread (metadata without messages).
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link GetResponse}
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
    public GetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, GetResponse::createFromDiscriminatorValue);
    }
    /**
     * Partially updates an inbox thread. Use `hasUnread` to mark a conversation read or unread. Use `aiAssistantMode` to force the AI assistant on, off, or back to automatic (30-minute pause after staff replies). Use `tagIds` to replace assigned inbox tags (requires inbox:write).
     * @param body The request body
     * @return a {@link InboxThreadWithRelations}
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
    public InboxThreadWithRelations patch(@jakarta.annotation.Nonnull final PatchRequestBody body) {
        return patch(body, null);
    }
    /**
     * Partially updates an inbox thread. Use `hasUnread` to mark a conversation read or unread. Use `aiAssistantMode` to force the AI assistant on, off, or back to automatic (30-minute pause after staff replies). Use `tagIds` to replace assigned inbox tags (requires inbox:write).
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link InboxThreadWithRelations}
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
    public InboxThreadWithRelations patch(@jakarta.annotation.Nonnull final PatchRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PatchRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPatchRequestInformation(body, requestConfiguration);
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
        return this.requestAdapter.send(requestInfo, errorMapping, InboxThreadWithRelations::createFromDiscriminatorValue);
    }
    /**
     * Returns a single inbox thread (metadata without messages).
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Returns a single inbox thread (metadata without messages).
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
     * Partially updates an inbox thread. Use `hasUnread` to mark a conversation read or unread. Use `aiAssistantMode` to force the AI assistant on, off, or back to automatic (30-minute pause after staff replies). Use `tagIds` to replace assigned inbox tags (requires inbox:write).
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPatchRequestInformation(@jakarta.annotation.Nonnull final PatchRequestBody body) {
        return toPatchRequestInformation(body, null);
    }
    /**
     * Partially updates an inbox thread. Use `hasUnread` to mark a conversation read or unread. Use `aiAssistantMode` to force the AI assistant on, off, or back to automatic (30-minute pause after staff replies). Use `tagIds` to replace assigned inbox tags (requires inbox:write).
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPatchRequestInformation(@jakarta.annotation.Nonnull final PatchRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PatchRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.PATCH, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PatchRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link ItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Returns a single inbox thread (metadata without messages).
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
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
    public class PatchRequestConfiguration extends BaseRequestConfiguration {
    }
}
