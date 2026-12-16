package eu.tillor.sdk.generated.orgs.item.nfctags.item.topup;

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
 * Builds and executes requests for operations under /orgs/{organizationId}/nfc-tags/{-id}/top-up
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TopUpRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link TopUpRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TopUpRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/{%2Did}/top-up", pathParameters);
    }
    /**
     * Instantiates a new {@link TopUpRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TopUpRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/{%2Did}/top-up", rawUrl);
    }
    /**
     * Creates an invoice for topping up an NFC tag.
     * @param body The request body
     * @return a {@link TopUpPostResponse}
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
    public TopUpPostResponse post(@jakarta.annotation.Nonnull final TopUpPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates an invoice for topping up an NFC tag.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link TopUpPostResponse}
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
    public TopUpPostResponse post(@jakarta.annotation.Nonnull final TopUpPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, TopUpPostResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates an invoice for topping up an NFC tag.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TopUpPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates an invoice for topping up an NFC tag.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TopUpPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link TopUpRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TopUpRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new TopUpRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
    /**
     * Composed type wrapper for classes {@link TopUpPostResponseMember1}, {@link TopUpPostResponseMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TopUpPostResponse implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TopUpPostResponseMember1}
         */
        private TopUpPostResponseMember1 topUpPostResponseMember1;
        /**
         * Composed type representation for type {@link TopUpPostResponseMember2}
         */
        private TopUpPostResponseMember2 topUpPostResponseMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TopUpPostResponse}
         */
        @jakarta.annotation.Nonnull
        public static TopUpPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TopUpPostResponse result = new TopUpPostResponse();
            result.setTopUpPostResponseMember1(new TopUpPostResponseMember1());
            result.setTopUpPostResponseMember2(new TopUpPostResponseMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTopUpPostResponseMember1() != null || this.getTopUpPostResponseMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTopUpPostResponseMember1(), this.getTopUpPostResponseMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the topUpPostResponseMember1 property value. Composed type representation for type {@link TopUpPostResponseMember1}
         * @return a {@link TopUpPostResponseMember1}
         */
        @jakarta.annotation.Nullable
        public TopUpPostResponseMember1 getTopUpPostResponseMember1() {
            return this.topUpPostResponseMember1;
        }
        /**
         * Gets the topUpPostResponseMember2 property value. Composed type representation for type {@link TopUpPostResponseMember2}
         * @return a {@link TopUpPostResponseMember2}
         */
        @jakarta.annotation.Nullable
        public TopUpPostResponseMember2 getTopUpPostResponseMember2() {
            return this.topUpPostResponseMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTopUpPostResponseMember1(), this.getTopUpPostResponseMember2());
        }
        /**
         * Sets the topUpPostResponseMember1 property value. Composed type representation for type {@link TopUpPostResponseMember1}
         * @param value Value to set for the topUpPostResponseMember1 property.
         */
        public void setTopUpPostResponseMember1(@jakarta.annotation.Nullable final TopUpPostResponseMember1 value) {
            this.topUpPostResponseMember1 = value;
        }
        /**
         * Sets the topUpPostResponseMember2 property value. Composed type representation for type {@link TopUpPostResponseMember2}
         * @param value Value to set for the topUpPostResponseMember2 property.
         */
        public void setTopUpPostResponseMember2(@jakarta.annotation.Nullable final TopUpPostResponseMember2 value) {
            this.topUpPostResponseMember2 = value;
        }
    }
}
