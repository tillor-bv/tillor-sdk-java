package eu.tillor.sdk.generated.orgs.item.accesslogs.item.camerasnapshot;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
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
 * Builds and executes requests for operations under /orgs/{organizationId}/access-logs/{id}/camera-snapshot
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CameraSnapshotRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link CameraSnapshotRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CameraSnapshotRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/access-logs/{id}/camera-snapshot{?exact*,offsetSeconds*}", pathParameters);
    }
    /**
     * Instantiates a new {@link CameraSnapshotRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CameraSnapshotRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/access-logs/{id}/camera-snapshot{?exact*,offsetSeconds*}", rawUrl);
    }
    /**
     * The camera frame at the entry&apos;s detection time. Without an offset it returns imageUrl, a short-lived Tillor URL to the stored frame (kept 12 months as a 960 px WebP; NFC/QR entries use their coupled LPR entry&apos;s frame); a frame not stored yet is fetched live through the on-site connector and stored first. With offsetSeconds it returns the live recording frame inline as imageDataUrl.
     * @return a {@link CameraSnapshotGetResponse}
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
    public CameraSnapshotGetResponse get() {
        return get(null);
    }
    /**
     * The camera frame at the entry&apos;s detection time. Without an offset it returns imageUrl, a short-lived Tillor URL to the stored frame (kept 12 months as a 960 px WebP; NFC/QR entries use their coupled LPR entry&apos;s frame); a frame not stored yet is fetched live through the on-site connector and stored first. With offsetSeconds it returns the live recording frame inline as imageDataUrl.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CameraSnapshotGetResponse}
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
    public CameraSnapshotGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, CameraSnapshotGetResponse::createFromDiscriminatorValue);
    }
    /**
     * The camera frame at the entry&apos;s detection time. Without an offset it returns imageUrl, a short-lived Tillor URL to the stored frame (kept 12 months as a 960 px WebP; NFC/QR entries use their coupled LPR entry&apos;s frame); a frame not stored yet is fetched live through the on-site connector and stored first. With offsetSeconds it returns the live recording frame inline as imageDataUrl.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * The camera frame at the entry&apos;s detection time. Without an offset it returns imageUrl, a short-lived Tillor URL to the stored frame (kept 12 months as a 960 px WebP; NFC/QR entries use their coupled LPR entry&apos;s frame); a frame not stored yet is fetched live through the on-site connector and stored first. With offsetSeconds it returns the live recording frame inline as imageDataUrl.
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
     * @return a {@link CameraSnapshotRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CameraSnapshotRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CameraSnapshotRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Composed type wrapper for classes {@link CameraSnapshotGetResponseMember1}, {@link CameraSnapshotGetResponseMember2}, {@link CameraSnapshotGetResponseMember3}, {@link CameraSnapshotGetResponseMember4}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CameraSnapshotGetResponse implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CameraSnapshotGetResponseMember1}
         */
        private CameraSnapshotGetResponseMember1 cameraSnapshotGetResponseMember1;
        /**
         * Composed type representation for type {@link CameraSnapshotGetResponseMember2}
         */
        private CameraSnapshotGetResponseMember2 cameraSnapshotGetResponseMember2;
        /**
         * Composed type representation for type {@link CameraSnapshotGetResponseMember3}
         */
        private CameraSnapshotGetResponseMember3 cameraSnapshotGetResponseMember3;
        /**
         * Composed type representation for type {@link CameraSnapshotGetResponseMember4}
         */
        private CameraSnapshotGetResponseMember4 cameraSnapshotGetResponseMember4;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CameraSnapshotGetResponse}
         */
        @jakarta.annotation.Nonnull
        public static CameraSnapshotGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CameraSnapshotGetResponse result = new CameraSnapshotGetResponse();
            result.setCameraSnapshotGetResponseMember1(new CameraSnapshotGetResponseMember1());
            result.setCameraSnapshotGetResponseMember2(new CameraSnapshotGetResponseMember2());
            result.setCameraSnapshotGetResponseMember3(new CameraSnapshotGetResponseMember3());
            result.setCameraSnapshotGetResponseMember4(new CameraSnapshotGetResponseMember4());
            return result;
        }
        /**
         * Gets the cameraSnapshotGetResponseMember1 property value. Composed type representation for type {@link CameraSnapshotGetResponseMember1}
         * @return a {@link CameraSnapshotGetResponseMember1}
         */
        @jakarta.annotation.Nullable
        public CameraSnapshotGetResponseMember1 getCameraSnapshotGetResponseMember1() {
            return this.cameraSnapshotGetResponseMember1;
        }
        /**
         * Gets the cameraSnapshotGetResponseMember2 property value. Composed type representation for type {@link CameraSnapshotGetResponseMember2}
         * @return a {@link CameraSnapshotGetResponseMember2}
         */
        @jakarta.annotation.Nullable
        public CameraSnapshotGetResponseMember2 getCameraSnapshotGetResponseMember2() {
            return this.cameraSnapshotGetResponseMember2;
        }
        /**
         * Gets the cameraSnapshotGetResponseMember3 property value. Composed type representation for type {@link CameraSnapshotGetResponseMember3}
         * @return a {@link CameraSnapshotGetResponseMember3}
         */
        @jakarta.annotation.Nullable
        public CameraSnapshotGetResponseMember3 getCameraSnapshotGetResponseMember3() {
            return this.cameraSnapshotGetResponseMember3;
        }
        /**
         * Gets the cameraSnapshotGetResponseMember4 property value. Composed type representation for type {@link CameraSnapshotGetResponseMember4}
         * @return a {@link CameraSnapshotGetResponseMember4}
         */
        @jakarta.annotation.Nullable
        public CameraSnapshotGetResponseMember4 getCameraSnapshotGetResponseMember4() {
            return this.cameraSnapshotGetResponseMember4;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCameraSnapshotGetResponseMember1() != null || this.getCameraSnapshotGetResponseMember2() != null || this.getCameraSnapshotGetResponseMember3() != null || this.getCameraSnapshotGetResponseMember4() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCameraSnapshotGetResponseMember1(), this.getCameraSnapshotGetResponseMember2(), this.getCameraSnapshotGetResponseMember3(), this.getCameraSnapshotGetResponseMember4());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCameraSnapshotGetResponseMember1(), this.getCameraSnapshotGetResponseMember2(), this.getCameraSnapshotGetResponseMember3(), this.getCameraSnapshotGetResponseMember4());
        }
        /**
         * Sets the cameraSnapshotGetResponseMember1 property value. Composed type representation for type {@link CameraSnapshotGetResponseMember1}
         * @param value Value to set for the cameraSnapshotGetResponseMember1 property.
         */
        public void setCameraSnapshotGetResponseMember1(@jakarta.annotation.Nullable final CameraSnapshotGetResponseMember1 value) {
            this.cameraSnapshotGetResponseMember1 = value;
        }
        /**
         * Sets the cameraSnapshotGetResponseMember2 property value. Composed type representation for type {@link CameraSnapshotGetResponseMember2}
         * @param value Value to set for the cameraSnapshotGetResponseMember2 property.
         */
        public void setCameraSnapshotGetResponseMember2(@jakarta.annotation.Nullable final CameraSnapshotGetResponseMember2 value) {
            this.cameraSnapshotGetResponseMember2 = value;
        }
        /**
         * Sets the cameraSnapshotGetResponseMember3 property value. Composed type representation for type {@link CameraSnapshotGetResponseMember3}
         * @param value Value to set for the cameraSnapshotGetResponseMember3 property.
         */
        public void setCameraSnapshotGetResponseMember3(@jakarta.annotation.Nullable final CameraSnapshotGetResponseMember3 value) {
            this.cameraSnapshotGetResponseMember3 = value;
        }
        /**
         * Sets the cameraSnapshotGetResponseMember4 property value. Composed type representation for type {@link CameraSnapshotGetResponseMember4}
         * @param value Value to set for the cameraSnapshotGetResponseMember4 property.
         */
        public void setCameraSnapshotGetResponseMember4(@jakarta.annotation.Nullable final CameraSnapshotGetResponseMember4 value) {
            this.cameraSnapshotGetResponseMember4 = value;
        }
    }
    /**
     * The camera frame at the entry&apos;s detection time. Without an offset it returns imageUrl, a short-lived Tillor URL to the stored frame (kept 12 months as a 960 px WebP; NFC/QR entries use their coupled LPR entry&apos;s frame); a frame not stored yet is fetched live through the on-site connector and stored first. With offsetSeconds it returns the live recording frame inline as imageDataUrl.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public Boolean exact;
        @jakarta.annotation.Nullable
        public Integer offsetSeconds;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("exact", exact);
            allQueryParams.put("offsetSeconds", offsetSeconds);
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
