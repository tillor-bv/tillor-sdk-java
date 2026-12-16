package eu.tillor.sdk.generated.orgs.item.paymentreports.export;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.paymentreports.export.monthly.MonthlyRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/payment-reports/export
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExportRequestBuilder extends BaseRequestBuilder {
    /**
     * The monthly property
     * @return a {@link MonthlyRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MonthlyRequestBuilder monthly() {
        return new MonthlyRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ExportRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ExportRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payment-reports/export", pathParameters);
    }
    /**
     * Instantiates a new {@link ExportRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ExportRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/payment-reports/export", rawUrl);
    }
}
