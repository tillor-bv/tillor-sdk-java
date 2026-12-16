package eu.tillor.sdk.generated.orgs.item.customers.item;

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
import eu.tillor.sdk.generated.models.Customer;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.customers.item.callcard.CallCardRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.communication.CommunicationRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.communicationsettings.CommunicationSettingsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.consumption.ConsumptionRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.contacts.ContactsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.documents.DocumentsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.events.EventsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.exporttoaccounting.ExportToAccountingRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.faceportrait.FacePortraitRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.invoiceoverviewpdf.InvoiceOverviewPdfRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.invoiceoverviewxlsx.InvoiceOverviewXlsxRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.invoices.InvoicesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.keyinfo.KeyInfoRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.ledgeropeningbalances.LedgerOpeningBalancesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.mandates.MandatesRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.meters.MetersRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.nfctags.NfcTagsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.reservations.ReservationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.sendinvoiceoverviewpdftoipad.SendInvoiceOverviewPdfToIpadRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customers.item.tasks.TasksRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/customers/{customer-id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomerItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The callCard property
     * @return a {@link CallCardRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CallCardRequestBuilder callCard() {
        return new CallCardRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The communication property
     * @return a {@link CommunicationRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CommunicationRequestBuilder communication() {
        return new CommunicationRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The communicationSettings property
     * @return a {@link CommunicationSettingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CommunicationSettingsRequestBuilder communicationSettings() {
        return new CommunicationSettingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The consumption property
     * @return a {@link ConsumptionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConsumptionRequestBuilder consumption() {
        return new ConsumptionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The contacts property
     * @return a {@link ContactsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ContactsRequestBuilder contacts() {
        return new ContactsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The documents property
     * @return a {@link DocumentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DocumentsRequestBuilder documents() {
        return new DocumentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The events property
     * @return a {@link EventsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EventsRequestBuilder events() {
        return new EventsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The exportToAccounting property
     * @return a {@link ExportToAccountingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExportToAccountingRequestBuilder exportToAccounting() {
        return new ExportToAccountingRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The facePortrait property
     * @return a {@link FacePortraitRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public FacePortraitRequestBuilder facePortrait() {
        return new FacePortraitRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The invoiceOverviewPdf property
     * @return a {@link InvoiceOverviewPdfRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoiceOverviewPdfRequestBuilder invoiceOverviewPdf() {
        return new InvoiceOverviewPdfRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The invoiceOverviewXlsx property
     * @return a {@link InvoiceOverviewXlsxRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoiceOverviewXlsxRequestBuilder invoiceOverviewXlsx() {
        return new InvoiceOverviewXlsxRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The invoices property
     * @return a {@link InvoicesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public InvoicesRequestBuilder invoices() {
        return new InvoicesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The keyInfo property
     * @return a {@link KeyInfoRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public KeyInfoRequestBuilder keyInfo() {
        return new KeyInfoRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The ledgerOpeningBalances property
     * @return a {@link LedgerOpeningBalancesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LedgerOpeningBalancesRequestBuilder ledgerOpeningBalances() {
        return new LedgerOpeningBalancesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The mandates property
     * @return a {@link MandatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MandatesRequestBuilder mandates() {
        return new MandatesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The meters property
     * @return a {@link MetersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MetersRequestBuilder meters() {
        return new MetersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The nfcTags property
     * @return a {@link NfcTagsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NfcTagsRequestBuilder nfcTags() {
        return new NfcTagsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The reservations property
     * @return a {@link ReservationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReservationsRequestBuilder reservations() {
        return new ReservationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sendInvoiceOverviewPdfToIpad property
     * @return a {@link SendInvoiceOverviewPdfToIpadRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendInvoiceOverviewPdfToIpadRequestBuilder sendInvoiceOverviewPdfToIpad() {
        return new SendInvoiceOverviewPdfToIpadRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tasks property
     * @return a {@link TasksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TasksRequestBuilder tasks() {
        return new TasksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link CustomerItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CustomerItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers/{customer%2Did}{?include*}", pathParameters);
    }
    /**
     * Instantiates a new {@link CustomerItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CustomerItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers/{customer%2Did}{?include*}", rawUrl);
    }
    /**
     * Deletes a customer by their ID.
     * @return a {@link Customer}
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
    public Customer delete() {
        return delete(null);
    }
    /**
     * Deletes a customer by their ID.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Customer}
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
    public Customer delete(@jakarta.annotation.Nullable final java.util.function.Consumer<DeleteRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toDeleteRequestInformation(requestConfiguration);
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
        return this.requestAdapter.send(requestInfo, errorMapping, Customer::createFromDiscriminatorValue);
    }
    /**
     * Retrieves a customer by their ID. Supports virtual fields: terrains, meters, consumption (same as list endpoint).
     * @return a {@link CustomerGetResponse}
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
    public CustomerGetResponse get() {
        return get(null);
    }
    /**
     * Retrieves a customer by their ID. Supports virtual fields: terrains, meters, consumption (same as list endpoint).
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CustomerGetResponse}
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
    public CustomerGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, CustomerGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Updates an existing customer with partial data. Omitted fields stay unchanged; `null` or an empty string clears a nullable field.
     * @param body The request body
     * @return a {@link Customer}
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
    public Customer patch(@jakarta.annotation.Nonnull final CustomerPatchRequestBody body) {
        return patch(body, null);
    }
    /**
     * Updates an existing customer with partial data. Omitted fields stay unchanged; `null` or an empty string clears a nullable field.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Customer}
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
    public Customer patch(@jakarta.annotation.Nonnull final CustomerPatchRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PatchRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, Customer::createFromDiscriminatorValue);
    }
    /**
     * Deletes a customer by their ID.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toDeleteRequestInformation() {
        return toDeleteRequestInformation(null);
    }
    /**
     * Deletes a customer by their ID.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toDeleteRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<DeleteRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.DELETE, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, DeleteRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Retrieves a customer by their ID. Supports virtual fields: terrains, meters, consumption (same as list endpoint).
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Retrieves a customer by their ID. Supports virtual fields: terrains, meters, consumption (same as list endpoint).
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
     * Updates an existing customer with partial data. Omitted fields stay unchanged; `null` or an empty string clears a nullable field.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPatchRequestInformation(@jakarta.annotation.Nonnull final CustomerPatchRequestBody body) {
        return toPatchRequestInformation(body, null);
    }
    /**
     * Updates an existing customer with partial data. Omitted fields stay unchanged; `null` or an empty string clears a nullable field.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPatchRequestInformation(@jakarta.annotation.Nonnull final CustomerPatchRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PatchRequestConfiguration> requestConfiguration) {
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
     * @return a {@link CustomerItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CustomerItemRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CustomerItemRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class DeleteRequestConfiguration extends BaseRequestConfiguration {
    }
    /**
     * Retrieves a customer by their ID. Supports virtual fields: terrains, meters, consumption (same as list endpoint).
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
