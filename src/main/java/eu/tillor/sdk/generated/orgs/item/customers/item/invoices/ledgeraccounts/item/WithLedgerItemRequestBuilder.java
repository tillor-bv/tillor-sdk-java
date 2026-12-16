package eu.tillor.sdk.generated.orgs.item.customers.item.invoices.ledgeraccounts.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.customers.item.invoices.ledgeraccounts.item.entries.EntriesRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/customers/{customer-id}/invoices/ledger-accounts/{ledger}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithLedgerItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The entries property
     * @return a {@link EntriesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EntriesRequestBuilder entries() {
        return new EntriesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link WithLedgerItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithLedgerItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers/{customer%2Did}/invoices/ledger-accounts/{ledger}", pathParameters);
    }
    /**
     * Instantiates a new {@link WithLedgerItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public WithLedgerItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers/{customer%2Did}/invoices/ledger-accounts/{ledger}", rawUrl);
    }
}
