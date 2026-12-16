package eu.tillor.sdk.generated.orgs.item.paymentreports.item;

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
import eu.tillor.sdk.generated.models.PaymentReportWithRelations;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.paymentreports.item.exporttoaccounting.ExportToAccountingRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.paymentreports.item.navigation.NavigationRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.paymentreports.item.pdf.PdfRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.paymentreports.item.print.PrintRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.paymentreports.item.recalculate.RecalculateRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/payment-reports/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PaymentReportsItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The exportToAccounting property
     * @return a {@link ExportToAccountingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExportToAccountingRequestBuilder exportToAccounting() {
        return new ExportToAccountingRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The navigation property
     * @return a {@link NavigationRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NavigationRequestBuilder navigation() {
        return new NavigationRequestBuilder(pathParameters, requestAdapter);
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
     * The print property
     * @return a {@link PrintRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrintRequestBuilder print() {
        return new PrintRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The recalculate property
     * @return a {@link RecalculateRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RecalculateRequestBuilder recalculate() {
        return new RecalculateRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link PaymentReportsItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PaymentReportsItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payment-reports/{id}{?include*}", pathParameters);
    }
    /**
     * Instantiates a new {@link PaymentReportsItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PaymentReportsItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payment-reports/{id}{?include*}", rawUrl);
    }
    /**
     * Retrieves a payment report by its ID with associated payments.
     * @return a {@link PaymentReportWithRelations}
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
    public PaymentReportWithRelations get() {
        return get(null);
    }
    /**
     * Retrieves a payment report by its ID with associated payments.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link PaymentReportWithRelations}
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
    public PaymentReportWithRelations get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, PaymentReportWithRelations::createFromDiscriminatorValue);
    }
    /**
     * Retrieves a payment report by its ID with associated payments.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Retrieves a payment report by its ID with associated payments.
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
     * @return a {@link PaymentReportsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentReportsItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new PaymentReportsItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Retrieves a payment report by its ID with associated payments.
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
