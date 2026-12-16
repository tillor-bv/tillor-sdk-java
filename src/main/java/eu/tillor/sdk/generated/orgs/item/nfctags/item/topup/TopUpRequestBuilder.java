package eu.tillor.sdk.generated.orgs.item.nfctags.item.topup;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.topup.item.WithPaymentItemRequestBuilder;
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
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.nfcTags.item.topUp.item collection
     * @param paymentId Unique identifier of the item
     * @return a {@link WithPaymentItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithPaymentItemRequestBuilder byPaymentId(@jakarta.annotation.Nonnull final String paymentId) {
        Objects.requireNonNull(paymentId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("paymentId", paymentId);
        return new WithPaymentItemRequestBuilder(urlTplParams, requestAdapter);
    }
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
     * Creates the online payment for a top-up of an NFC tag, for whoever holds the tag&apos;s verification code: the provider page to open, and a QR code or app link when the method allows finishing in place. No invoice exists until the payment is paid; then the top-up is invoiced and the tag credited. Repeating a request with the same topupId returns the first payment.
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
     * Creates the online payment for a top-up of an NFC tag, for whoever holds the tag&apos;s verification code: the provider page to open, and a QR code or app link when the method allows finishing in place. No invoice exists until the payment is paid; then the top-up is invoiced and the tag credited. Repeating a request with the same topupId returns the first payment.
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
     * Creates the online payment for a top-up of an NFC tag, for whoever holds the tag&apos;s verification code: the provider page to open, and a QR code or app link when the method allows finishing in place. No invoice exists until the payment is paid; then the top-up is invoiced and the tag credited. Repeating a request with the same topupId returns the first payment.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TopUpPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates the online payment for a top-up of an NFC tag, for whoever holds the tag&apos;s verification code: the provider page to open, and a QR code or app link when the method allows finishing in place. No invoice exists until the payment is paid; then the top-up is invoiced and the tag credited. Repeating a request with the same topupId returns the first payment.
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
}
