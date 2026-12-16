package eu.tillor.sdk.generated.orgs.item.printer;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.printer.printpdf.PrintPdfRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/printer
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PrinterRequestBuilder extends BaseRequestBuilder {
    /**
     * The printPdf property
     * @return a {@link PrintPdfRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PrintPdfRequestBuilder printPdf() {
        return new PrintPdfRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link PrinterRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PrinterRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/printer", pathParameters);
    }
    /**
     * Instantiates a new {@link PrinterRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PrinterRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/printer", rawUrl);
    }
}
