package eu.tillor.sdk.generated.orgs.item.invoices.item;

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
import eu.tillor.sdk.generated.models.Invoice;
import eu.tillor.sdk.generated.models.InvoiceWithItemsAndPayments;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.invoices.item.automatedreminders.AutomatedRemindersRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.book.BookRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.copy.CopyRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.exporttoaccounting.ExportToAccountingRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.mandate.MandateRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.movetocustomer.MoveToCustomerRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.navigation.NavigationRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.paymentinfo.PaymentInfoRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.paymentlink.PaymentLinkRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.pdf.PdfRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.personalurl.PersonalUrlRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.printpdf.PrintPdfRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.recalculate.RecalculateRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.restoreversion.RestoreVersionRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.reverse.ReverseRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.reverttodraft.RevertToDraftRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.sendnotification.SendNotificationRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.sendoverpeppol.SendOverPeppolRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.sendpdftoipad.SendPdfToIpadRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.sendreminder.SendReminderRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.invoices.item.terminalpayments.TerminalPaymentsRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/invoices/{-id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The automatedReminders property
     * @return a {@link AutomatedRemindersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AutomatedRemindersRequestBuilder automatedReminders() {
        return new AutomatedRemindersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The book property
     * @return a {@link BookRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BookRequestBuilder book() {
        return new BookRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The copy property
     * @return a {@link CopyRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CopyRequestBuilder copy() {
        return new CopyRequestBuilder(pathParameters, requestAdapter);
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
     * The mandate property
     * @return a {@link MandateRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MandateRequestBuilder mandate() {
        return new MandateRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The moveToCustomer property
     * @return a {@link MoveToCustomerRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MoveToCustomerRequestBuilder moveToCustomer() {
        return new MoveToCustomerRequestBuilder(pathParameters, requestAdapter);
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
     * The paymentInfo property
     * @return a {@link PaymentInfoRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentInfoRequestBuilder paymentInfo() {
        return new PaymentInfoRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The paymentLink property
     * @return a {@link PaymentLinkRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentLinkRequestBuilder paymentLink() {
        return new PaymentLinkRequestBuilder(pathParameters, requestAdapter);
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
     * The personalUrl property
     * @return a {@link PersonalUrlRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PersonalUrlRequestBuilder personalUrl() {
        return new PersonalUrlRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The printPdf property
     * @return a {@link PrintPdfRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrintPdfRequestBuilder printPdf() {
        return new PrintPdfRequestBuilder(pathParameters, requestAdapter);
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
     * The restoreVersion property
     * @return a {@link RestoreVersionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RestoreVersionRequestBuilder restoreVersion() {
        return new RestoreVersionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The reverse property
     * @return a {@link ReverseRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReverseRequestBuilder reverse() {
        return new ReverseRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The revertToDraft property
     * @return a {@link RevertToDraftRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RevertToDraftRequestBuilder revertToDraft() {
        return new RevertToDraftRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sendNotification property
     * @return a {@link SendNotificationRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendNotificationRequestBuilder sendNotification() {
        return new SendNotificationRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The sendOverPeppol property
     * @return a {@link SendOverPeppolRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendOverPeppolRequestBuilder sendOverPeppol() {
        return new SendOverPeppolRequestBuilder(pathParameters, requestAdapter);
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
     * The sendReminder property
     * @return a {@link SendReminderRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SendReminderRequestBuilder sendReminder() {
        return new SendReminderRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The terminalPayments property
     * @return a {@link TerminalPaymentsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TerminalPaymentsRequestBuilder terminalPayments() {
        return new TerminalPaymentsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/invoices/{%2Did}{?include*}", pathParameters);
    }
    /**
     * Instantiates a new {@link ItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/invoices/{%2Did}{?include*}", rawUrl);
    }
    /**
     * Deletes an invoice by its ID.
     * @return a {@link Invoice}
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
    public Invoice delete() {
        return delete(null);
    }
    /**
     * Deletes an invoice by its ID.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Invoice}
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
    public Invoice delete(@jakarta.annotation.Nullable final java.util.function.Consumer<DeleteRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, Invoice::createFromDiscriminatorValue);
    }
    /**
     * Gets an invoice by its ID with optional includes. Use include parameter to include relations like items, customer.
     * @return a {@link GetResponse}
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
    public GetResponse get() {
        return get(null);
    }
    /**
     * Gets an invoice by its ID with optional includes. Use include parameter to include relations like items, customer.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link GetResponse}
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
    public GetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, GetResponse::createFromDiscriminatorValue);
    }
    /**
     * Replaces an existing invoice with new data. For lines whose product defines metadata.invoiceBundle, bundle child rows are regenerated server-side only when that anchor&apos;s product, quantity, or (Extend occupation period) occupation changed versus the stored invoice; otherwise the submitted bundle children are preserved.
     * @param body The request body
     * @return a {@link InvoiceWithItemsAndPayments}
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
    public InvoiceWithItemsAndPayments put(@jakarta.annotation.Nonnull final PutRequestBody body) {
        return put(body, null);
    }
    /**
     * Replaces an existing invoice with new data. For lines whose product defines metadata.invoiceBundle, bundle child rows are regenerated server-side only when that anchor&apos;s product, quantity, or (Extend occupation period) occupation changed versus the stored invoice; otherwise the submitted bundle children are preserved.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link InvoiceWithItemsAndPayments}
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
    public InvoiceWithItemsAndPayments put(@jakarta.annotation.Nonnull final PutRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PutRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPutRequestInformation(body, requestConfiguration);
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
        return this.requestAdapter.send(requestInfo, errorMapping, InvoiceWithItemsAndPayments::createFromDiscriminatorValue);
    }
    /**
     * Deletes an invoice by its ID.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toDeleteRequestInformation() {
        return toDeleteRequestInformation(null);
    }
    /**
     * Deletes an invoice by its ID.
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
     * Gets an invoice by its ID with optional includes. Use include parameter to include relations like items, customer.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Gets an invoice by its ID with optional includes. Use include parameter to include relations like items, customer.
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
     * Replaces an existing invoice with new data. For lines whose product defines metadata.invoiceBundle, bundle child rows are regenerated server-side only when that anchor&apos;s product, quantity, or (Extend occupation period) occupation changed versus the stored invoice; otherwise the submitted bundle children are preserved.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPutRequestInformation(@jakarta.annotation.Nonnull final PutRequestBody body) {
        return toPutRequestInformation(body, null);
    }
    /**
     * Replaces an existing invoice with new data. For lines whose product defines metadata.invoiceBundle, bundle child rows are regenerated server-side only when that anchor&apos;s product, quantity, or (Extend occupation period) occupation changed versus the stored invoice; otherwise the submitted bundle children are preserved.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPutRequestInformation(@jakarta.annotation.Nonnull final PutRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PutRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.PUT, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PutRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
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
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class DeleteRequestConfiguration extends BaseRequestConfiguration {
    }
    /**
     * Gets an invoice by its ID with optional includes. Use include parameter to include relations like items, customer.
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
    public class PutRequestConfiguration extends BaseRequestConfiguration {
    }
}
