package eu.tillor.sdk.generated.orgs.item.webhooks.retrydeliveries;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/webhooks/retry-deliveries
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RetryDeliveriesRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link RetryDeliveriesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RetryDeliveriesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/webhooks/retry-deliveries", pathParameters);
    }
    /**
     * Instantiates a new {@link RetryDeliveriesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RetryDeliveriesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/webhooks/retry-deliveries", rawUrl);
    }
    /**
     * Retries webhook dead-letter deliveries. Use `mode: failed` to re-queue permanently failed deliveries and attempt immediate redelivery (synchronous). Use `mode: force` to retry pending scheduled and permanently failed deliveries immediately in the background, ignoring retry wait times. Pass optional `id` to scope to one enabled webhook; omit `id` for all enabled webhooks.
     * @param body The request body
     * @return a {@link RetryDeliveriesPostResponse}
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
    public RetryDeliveriesPostResponse post(@jakarta.annotation.Nonnull final RetryDeliveriesPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Retries webhook dead-letter deliveries. Use `mode: failed` to re-queue permanently failed deliveries and attempt immediate redelivery (synchronous). Use `mode: force` to retry pending scheduled and permanently failed deliveries immediately in the background, ignoring retry wait times. Pass optional `id` to scope to one enabled webhook; omit `id` for all enabled webhooks.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RetryDeliveriesPostResponse}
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
    public RetryDeliveriesPostResponse post(@jakarta.annotation.Nonnull final RetryDeliveriesPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, RetryDeliveriesPostResponse::createFromDiscriminatorValue);
    }
    /**
     * Retries webhook dead-letter deliveries. Use `mode: failed` to re-queue permanently failed deliveries and attempt immediate redelivery (synchronous). Use `mode: force` to retry pending scheduled and permanently failed deliveries immediately in the background, ignoring retry wait times. Pass optional `id` to scope to one enabled webhook; omit `id` for all enabled webhooks.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final RetryDeliveriesPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Retries webhook dead-letter deliveries. Use `mode: failed` to re-queue permanently failed deliveries and attempt immediate redelivery (synchronous). Use `mode: force` to retry pending scheduled and permanently failed deliveries immediately in the background, ignoring retry wait times. Pass optional `id` to scope to one enabled webhook; omit `id` for all enabled webhooks.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final RetryDeliveriesPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link RetryDeliveriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RetryDeliveriesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new RetryDeliveriesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
    /**
     * Composed type wrapper for classes {@link RetryDeliveriesPostResponseMember1}, {@link RetryDeliveriesPostResponseMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class RetryDeliveriesPostResponse implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link RetryDeliveriesPostResponseMember1}
         */
        private RetryDeliveriesPostResponseMember1 retryDeliveriesPostResponseMember1;
        /**
         * Composed type representation for type {@link RetryDeliveriesPostResponseMember2}
         */
        private RetryDeliveriesPostResponseMember2 retryDeliveriesPostResponseMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link RetryDeliveriesPostResponse}
         */
        @jakarta.annotation.Nonnull
        public static RetryDeliveriesPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final RetryDeliveriesPostResponse result = new RetryDeliveriesPostResponse();
            result.setRetryDeliveriesPostResponseMember1(new RetryDeliveriesPostResponseMember1());
            result.setRetryDeliveriesPostResponseMember2(new RetryDeliveriesPostResponseMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getRetryDeliveriesPostResponseMember1() != null || this.getRetryDeliveriesPostResponseMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getRetryDeliveriesPostResponseMember1(), this.getRetryDeliveriesPostResponseMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the retryDeliveriesPostResponseMember1 property value. Composed type representation for type {@link RetryDeliveriesPostResponseMember1}
         * @return a {@link RetryDeliveriesPostResponseMember1}
         */
        @jakarta.annotation.Nullable
        public RetryDeliveriesPostResponseMember1 getRetryDeliveriesPostResponseMember1() {
            return this.retryDeliveriesPostResponseMember1;
        }
        /**
         * Gets the retryDeliveriesPostResponseMember2 property value. Composed type representation for type {@link RetryDeliveriesPostResponseMember2}
         * @return a {@link RetryDeliveriesPostResponseMember2}
         */
        @jakarta.annotation.Nullable
        public RetryDeliveriesPostResponseMember2 getRetryDeliveriesPostResponseMember2() {
            return this.retryDeliveriesPostResponseMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getRetryDeliveriesPostResponseMember1(), this.getRetryDeliveriesPostResponseMember2());
        }
        /**
         * Sets the retryDeliveriesPostResponseMember1 property value. Composed type representation for type {@link RetryDeliveriesPostResponseMember1}
         * @param value Value to set for the retryDeliveriesPostResponseMember1 property.
         */
        public void setRetryDeliveriesPostResponseMember1(@jakarta.annotation.Nullable final RetryDeliveriesPostResponseMember1 value) {
            this.retryDeliveriesPostResponseMember1 = value;
        }
        /**
         * Sets the retryDeliveriesPostResponseMember2 property value. Composed type representation for type {@link RetryDeliveriesPostResponseMember2}
         * @param value Value to set for the retryDeliveriesPostResponseMember2 property.
         */
        public void setRetryDeliveriesPostResponseMember2(@jakarta.annotation.Nullable final RetryDeliveriesPostResponseMember2 value) {
            this.retryDeliveriesPostResponseMember2 = value;
        }
    }
}
