package eu.tillor.sdk.generated.orgs.item.notificationinbox;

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
import eu.tillor.sdk.generated.orgs.item.notificationinbox.item.NotificationInboxItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.notificationinbox.markread.MarkReadRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.notificationinbox.markunread.MarkUnreadRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.notificationinbox.unreadcount.UnreadCountRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/notification-inbox
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NotificationInboxRequestBuilder extends BaseRequestBuilder {
    /**
     * The markRead property
     * @return a {@link MarkReadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MarkReadRequestBuilder markRead() {
        return new MarkReadRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The markUnread property
     * @return a {@link MarkUnreadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MarkUnreadRequestBuilder markUnread() {
        return new MarkUnreadRequestBuilder(pathParameters, requestAdapter);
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
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.notificationInbox.item collection
     * @param id Unique identifier of the item
     * @return a {@link NotificationInboxItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NotificationInboxItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new NotificationInboxItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link NotificationInboxRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public NotificationInboxRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/notification-inbox{?createdAt*,createdByApiKeyId*,createdByApiKeyName*,customerId*,emailDeliveryId*,externalReference*,externalSource*,hasCustomer*,hasEmailDeliveries*,hasInvoice*,hasNoCustomer*,hasNoEmailDeliveries*,hasNoInvoice*,hasNoPayment*,hasNoPostDeliveries*,hasNoPushDeliveries*,hasNoSmsDeliveries*,hasNoTriggeredByUser*,hasNoVoiceDeliveries*,hasNoWhatsappDeliveries*,hasPayment*,hasPostDeliveries*,hasPushDeliveries*,hasSmsDeliveries*,hasTriggeredByUser*,hasVoiceDeliveries*,hasWhatsappDeliveries*,invoiceId*,limit*,metadata*,notificationName*,notificationType*,page*,paymentId*,postDeliveryId*,pushDeliveryId*,smsDeliveryId*,sortBy*,sortDir*,source*,triggeredByUserId*,unread*,updatedAt*,voiceDeliveryId*,whatsappDeliveryId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link NotificationInboxRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public NotificationInboxRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/notification-inbox{?createdAt*,createdByApiKeyId*,createdByApiKeyName*,customerId*,emailDeliveryId*,externalReference*,externalSource*,hasCustomer*,hasEmailDeliveries*,hasInvoice*,hasNoCustomer*,hasNoEmailDeliveries*,hasNoInvoice*,hasNoPayment*,hasNoPostDeliveries*,hasNoPushDeliveries*,hasNoSmsDeliveries*,hasNoTriggeredByUser*,hasNoVoiceDeliveries*,hasNoWhatsappDeliveries*,hasPayment*,hasPostDeliveries*,hasPushDeliveries*,hasSmsDeliveries*,hasTriggeredByUser*,hasVoiceDeliveries*,hasWhatsappDeliveries*,invoiceId*,limit*,metadata*,notificationName*,notificationType*,page*,paymentId*,postDeliveryId*,pushDeliveryId*,smsDeliveryId*,sortBy*,sortDir*,source*,triggeredByUserId*,unread*,updatedAt*,voiceDeliveryId*,whatsappDeliveryId*}", rawUrl);
    }
    /**
     * Lists the notifications sent to the caller, newest first, one item per notification whatever the number of channels. Pass unread=true for unread items only.
     * @return a {@link NotificationInboxGetResponse}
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
    public NotificationInboxGetResponse get() {
        return get(null);
    }
    /**
     * Lists the notifications sent to the caller, newest first, one item per notification whatever the number of channels. Pass unread=true for unread items only.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link NotificationInboxGetResponse}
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
    public NotificationInboxGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, NotificationInboxGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists the notifications sent to the caller, newest first, one item per notification whatever the number of channels. Pass unread=true for unread items only.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists the notifications sent to the caller, newest first, one item per notification whatever the number of channels. Pass unread=true for unread items only.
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
     * @return a {@link NotificationInboxRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NotificationInboxRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new NotificationInboxRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists the notifications sent to the caller, newest first, one item per notification whatever the number of channels. Pass unread=true for unread items only.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String createdByApiKeyId;
        @jakarta.annotation.Nullable
        public String createdByApiKeyName;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String emailDeliveryId;
        @jakarta.annotation.Nullable
        public String externalReference;
        @jakarta.annotation.Nullable
        public String externalSource;
        @jakarta.annotation.Nullable
        public Boolean hasCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasEmailDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoEmailDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasNoInvoice;
        @jakarta.annotation.Nullable
        public Boolean hasNoPayment;
        @jakarta.annotation.Nullable
        public Boolean hasNoPostDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasNoPushDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasNoSmsDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasNoTriggeredByUser;
        @jakarta.annotation.Nullable
        public Boolean hasNoVoiceDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasNoWhatsappDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasPayment;
        @jakarta.annotation.Nullable
        public Boolean hasPostDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasPushDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasSmsDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasTriggeredByUser;
        @jakarta.annotation.Nullable
        public Boolean hasVoiceDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasWhatsappDeliveries;
        @jakarta.annotation.Nullable
        public String invoiceId;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String notificationName;
        @jakarta.annotation.Nullable
        public String notificationType;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paymentId;
        @jakarta.annotation.Nullable
        public String postDeliveryId;
        @jakarta.annotation.Nullable
        public String pushDeliveryId;
        @jakarta.annotation.Nullable
        public String smsDeliveryId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String source;
        @jakarta.annotation.Nullable
        public String triggeredByUserId;
        @jakarta.annotation.Nullable
        public Boolean unread;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String voiceDeliveryId;
        @jakarta.annotation.Nullable
        public String whatsappDeliveryId;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("createdByApiKeyId", createdByApiKeyId);
            allQueryParams.put("createdByApiKeyName", createdByApiKeyName);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("emailDeliveryId", emailDeliveryId);
            allQueryParams.put("externalReference", externalReference);
            allQueryParams.put("externalSource", externalSource);
            allQueryParams.put("hasCustomer", hasCustomer);
            allQueryParams.put("hasEmailDeliveries", hasEmailDeliveries);
            allQueryParams.put("hasInvoice", hasInvoice);
            allQueryParams.put("hasNoCustomer", hasNoCustomer);
            allQueryParams.put("hasNoEmailDeliveries", hasNoEmailDeliveries);
            allQueryParams.put("hasNoInvoice", hasNoInvoice);
            allQueryParams.put("hasNoPayment", hasNoPayment);
            allQueryParams.put("hasNoPostDeliveries", hasNoPostDeliveries);
            allQueryParams.put("hasNoPushDeliveries", hasNoPushDeliveries);
            allQueryParams.put("hasNoSmsDeliveries", hasNoSmsDeliveries);
            allQueryParams.put("hasNoTriggeredByUser", hasNoTriggeredByUser);
            allQueryParams.put("hasNoVoiceDeliveries", hasNoVoiceDeliveries);
            allQueryParams.put("hasNoWhatsappDeliveries", hasNoWhatsappDeliveries);
            allQueryParams.put("hasPayment", hasPayment);
            allQueryParams.put("hasPostDeliveries", hasPostDeliveries);
            allQueryParams.put("hasPushDeliveries", hasPushDeliveries);
            allQueryParams.put("hasSmsDeliveries", hasSmsDeliveries);
            allQueryParams.put("hasTriggeredByUser", hasTriggeredByUser);
            allQueryParams.put("hasVoiceDeliveries", hasVoiceDeliveries);
            allQueryParams.put("hasWhatsappDeliveries", hasWhatsappDeliveries);
            allQueryParams.put("invoiceId", invoiceId);
            allQueryParams.put("limit", limit);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("notificationName", notificationName);
            allQueryParams.put("notificationType", notificationType);
            allQueryParams.put("page", page);
            allQueryParams.put("paymentId", paymentId);
            allQueryParams.put("postDeliveryId", postDeliveryId);
            allQueryParams.put("pushDeliveryId", pushDeliveryId);
            allQueryParams.put("smsDeliveryId", smsDeliveryId);
            allQueryParams.put("source", source);
            allQueryParams.put("triggeredByUserId", triggeredByUserId);
            allQueryParams.put("unread", unread);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("voiceDeliveryId", voiceDeliveryId);
            allQueryParams.put("whatsappDeliveryId", whatsappDeliveryId);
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
