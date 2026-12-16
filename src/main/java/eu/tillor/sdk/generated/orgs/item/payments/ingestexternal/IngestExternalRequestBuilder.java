package eu.tillor.sdk.generated.orgs.item.payments.ingestexternal;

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
 * Builds and executes requests for operations under /orgs/{organizationId}/payments/ingest-external
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IngestExternalRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link IngestExternalRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IngestExternalRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payments/ingest-external", pathParameters);
    }
    /**
     * Instantiates a new {@link IngestExternalRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public IngestExternalRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payments/ingest-external", rawUrl);
    }
    /**
     * Provider-discriminated ingest. `MOLLIE`: returns an existing Tillor payment when `channelInfo.externalId` matches `paymentId`, otherwise fetches from Mollie using `paymentId` + `profileId`. `MANUAL`: upserts a PAID transferrable payment by `externalId` and assigns it to an OPEN PaymentGroup (`paymentGroupName` / `paymentGroupExternalId`). Requires invoice correction permission.
     * @param body The request body
     * @return a {@link IngestExternalPostResponse}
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
    public IngestExternalPostResponse post(@jakarta.annotation.Nonnull final IngestExternalPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Provider-discriminated ingest. `MOLLIE`: returns an existing Tillor payment when `channelInfo.externalId` matches `paymentId`, otherwise fetches from Mollie using `paymentId` + `profileId`. `MANUAL`: upserts a PAID transferrable payment by `externalId` and assigns it to an OPEN PaymentGroup (`paymentGroupName` / `paymentGroupExternalId`). Requires invoice correction permission.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link IngestExternalPostResponse}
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
    public IngestExternalPostResponse post(@jakarta.annotation.Nonnull final IngestExternalPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, IngestExternalPostResponse::createFromDiscriminatorValue);
    }
    /**
     * Provider-discriminated ingest. `MOLLIE`: returns an existing Tillor payment when `channelInfo.externalId` matches `paymentId`, otherwise fetches from Mollie using `paymentId` + `profileId`. `MANUAL`: upserts a PAID transferrable payment by `externalId` and assigns it to an OPEN PaymentGroup (`paymentGroupName` / `paymentGroupExternalId`). Requires invoice correction permission.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final IngestExternalPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Provider-discriminated ingest. `MOLLIE`: returns an existing Tillor payment when `channelInfo.externalId` matches `paymentId`, otherwise fetches from Mollie using `paymentId` + `profileId`. `MANUAL`: upserts a PAID transferrable payment by `externalId` and assigns it to an OPEN PaymentGroup (`paymentGroupName` / `paymentGroupExternalId`). Requires invoice correction permission.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final IngestExternalPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link IngestExternalRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public IngestExternalRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new IngestExternalRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Composed type wrapper for classes {@link IngestExternalPostRequestBodyMember1}, {@link IngestExternalPostRequestBodyMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class IngestExternalPostRequestBody implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link IngestExternalPostRequestBodyMember1}
         */
        private IngestExternalPostRequestBodyMember1 ingestExternalPostRequestBodyMember1;
        /**
         * Composed type representation for type {@link IngestExternalPostRequestBodyMember2}
         */
        private IngestExternalPostRequestBodyMember2 ingestExternalPostRequestBodyMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link IngestExternalPostRequestBody}
         */
        @jakarta.annotation.Nonnull
        public static IngestExternalPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final IngestExternalPostRequestBody result = new IngestExternalPostRequestBody();
            result.setIngestExternalPostRequestBodyMember1(new IngestExternalPostRequestBodyMember1());
            result.setIngestExternalPostRequestBodyMember2(new IngestExternalPostRequestBodyMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getIngestExternalPostRequestBodyMember1() != null || this.getIngestExternalPostRequestBodyMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getIngestExternalPostRequestBodyMember1(), this.getIngestExternalPostRequestBodyMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the ingestExternalPostRequestBodyMember1 property value. Composed type representation for type {@link IngestExternalPostRequestBodyMember1}
         * @return a {@link IngestExternalPostRequestBodyMember1}
         */
        @jakarta.annotation.Nullable
        public IngestExternalPostRequestBodyMember1 getIngestExternalPostRequestBodyMember1() {
            return this.ingestExternalPostRequestBodyMember1;
        }
        /**
         * Gets the ingestExternalPostRequestBodyMember2 property value. Composed type representation for type {@link IngestExternalPostRequestBodyMember2}
         * @return a {@link IngestExternalPostRequestBodyMember2}
         */
        @jakarta.annotation.Nullable
        public IngestExternalPostRequestBodyMember2 getIngestExternalPostRequestBodyMember2() {
            return this.ingestExternalPostRequestBodyMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getIngestExternalPostRequestBodyMember1(), this.getIngestExternalPostRequestBodyMember2());
        }
        /**
         * Sets the ingestExternalPostRequestBodyMember1 property value. Composed type representation for type {@link IngestExternalPostRequestBodyMember1}
         * @param value Value to set for the ingestExternalPostRequestBodyMember1 property.
         */
        public void setIngestExternalPostRequestBodyMember1(@jakarta.annotation.Nullable final IngestExternalPostRequestBodyMember1 value) {
            this.ingestExternalPostRequestBodyMember1 = value;
        }
        /**
         * Sets the ingestExternalPostRequestBodyMember2 property value. Composed type representation for type {@link IngestExternalPostRequestBodyMember2}
         * @param value Value to set for the ingestExternalPostRequestBodyMember2 property.
         */
        public void setIngestExternalPostRequestBodyMember2(@jakarta.annotation.Nullable final IngestExternalPostRequestBodyMember2 value) {
            this.ingestExternalPostRequestBodyMember2 = value;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
