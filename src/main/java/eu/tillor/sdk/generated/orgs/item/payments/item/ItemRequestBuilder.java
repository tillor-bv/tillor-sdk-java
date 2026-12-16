package eu.tillor.sdk.generated.orgs.item.payments.item;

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
import eu.tillor.sdk.generated.models.PaymentWithRelations;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.payments.item.creditrefundepcqr.CreditRefundEpcQrRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.item.invoice.InvoiceRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.item.pdf.PdfRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.item.sendmanualbanktransferreminder.SendManualBankTransferReminderRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.item.sendpdftoipad.SendPdfToIpadRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.item.skipdelay.SkipDelayRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.payments.item.sync.SyncRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/payments/{-id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The creditRefundEpcQr property
     * @return a {@link CreditRefundEpcQrRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CreditRefundEpcQrRequestBuilder creditRefundEpcQr() {
        return new CreditRefundEpcQrRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The invoice property
     * @return a {@link InvoiceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoiceRequestBuilder invoice() {
        return new InvoiceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The pdf property
     * @return a {@link PdfRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PdfRequestBuilder pdf() {
        return new PdfRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sendManualBankTransferReminder property
     * @return a {@link SendManualBankTransferReminderRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendManualBankTransferReminderRequestBuilder sendManualBankTransferReminder() {
        return new SendManualBankTransferReminderRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sendPdfToIpad property
     * @return a {@link SendPdfToIpadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendPdfToIpadRequestBuilder sendPdfToIpad() {
        return new SendPdfToIpadRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The skipDelay property
     * @return a {@link SkipDelayRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SkipDelayRequestBuilder skipDelay() {
        return new SkipDelayRequestBuilder(pathParameters, requestAdapter);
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
     * Instantiates a new {@link ItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payments/{%2Did}{?include*}", pathParameters);
    }
    /**
     * Instantiates a new {@link ItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payments/{%2Did}{?include*}", rawUrl);
    }
    /**
     * Returns a single payment by ID with optional relation includes (e.g. customer, invoice).
     * @return a {@link PaymentWithRelations}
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
    public PaymentWithRelations get() {
        return get(null);
    }
    /**
     * Returns a single payment by ID with optional relation includes (e.g. customer, invoice).
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link PaymentWithRelations}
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
    public PaymentWithRelations get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, PaymentWithRelations::createFromDiscriminatorValue);
    }
    /**
     * Returns a single payment by ID with optional relation includes (e.g. customer, invoice).
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Returns a single payment by ID with optional relation includes (e.g. customer, invoice).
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
     * @return a {@link ItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Returns a single payment by ID with optional relation includes (e.g. customer, invoice).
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
