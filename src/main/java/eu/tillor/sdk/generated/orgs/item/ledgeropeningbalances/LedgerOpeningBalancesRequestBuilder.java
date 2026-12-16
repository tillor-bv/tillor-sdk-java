package eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.importescaped.ImportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.item.LedgerOpeningBalancesItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/ledger-opening-balances
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LedgerOpeningBalancesRequestBuilder extends BaseRequestBuilder {
    /**
     * The import property
     * @return a {@link ImportRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ImportRequestBuilder importEscaped() {
        return new ImportRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.ledgerOpeningBalances.item collection
     * @param id Unique identifier of the item
     * @return a {@link LedgerOpeningBalancesItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LedgerOpeningBalancesItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new LedgerOpeningBalancesItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link LedgerOpeningBalancesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public LedgerOpeningBalancesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/ledger-opening-balances", pathParameters);
    }
    /**
     * Instantiates a new {@link LedgerOpeningBalancesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public LedgerOpeningBalancesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/ledger-opening-balances", rawUrl);
    }
}
