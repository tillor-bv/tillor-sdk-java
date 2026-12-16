package eu.tillor.sdk.generated.orgs.item.mandateagreements.item;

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
import eu.tillor.sdk.generated.models.MandateAgreementWithCustomerAndMandateAndSignedDocument;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.mandateagreements.item.cancel.CancelRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device.DeviceRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mandateagreements.item.remind.RemindRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mandateagreements.item.resend.ResendRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mandateagreements.item.revoke.RevokeRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mandateagreements.item.sendtodevice.SendToDeviceRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mandateagreements.item.signeddocumenturl.SignedDocumentUrlRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/mandate-agreements/{agreement-id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AgreementItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The cancel property
     * @return a {@link CancelRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CancelRequestBuilder cancel() {
        return new CancelRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The device property
     * @return a {@link DeviceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DeviceRequestBuilder device() {
        return new DeviceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The remind property
     * @return a {@link RemindRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RemindRequestBuilder remind() {
        return new RemindRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The resend property
     * @return a {@link ResendRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ResendRequestBuilder resend() {
        return new ResendRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The revoke property
     * @return a {@link RevokeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RevokeRequestBuilder revoke() {
        return new RevokeRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sendToDevice property
     * @return a {@link SendToDeviceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendToDeviceRequestBuilder sendToDevice() {
        return new SendToDeviceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The signedDocumentUrl property
     * @return a {@link SignedDocumentUrlRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SignedDocumentUrlRequestBuilder signedDocumentUrl() {
        return new SignedDocumentUrlRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link AgreementItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AgreementItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/mandate-agreements/{agreement%2Did}{?include*}", pathParameters);
    }
    /**
     * Instantiates a new {@link AgreementItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AgreementItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/mandate-agreements/{agreement%2Did}{?include*}", rawUrl);
    }
    /**
     * Returns one mandate agreement, optionally with its customer, mandate or document.
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocument}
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
    public MandateAgreementWithCustomerAndMandateAndSignedDocument get() {
        return get(null);
    }
    /**
     * Returns one mandate agreement, optionally with its customer, mandate or document.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link MandateAgreementWithCustomerAndMandateAndSignedDocument}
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
    public MandateAgreementWithCustomerAndMandateAndSignedDocument get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, MandateAgreementWithCustomerAndMandateAndSignedDocument::createFromDiscriminatorValue);
    }
    /**
     * Returns one mandate agreement, optionally with its customer, mandate or document.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Returns one mandate agreement, optionally with its customer, mandate or document.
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
     * @return a {@link AgreementItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AgreementItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AgreementItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Returns one mandate agreement, optionally with its customer, mandate or document.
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
}
