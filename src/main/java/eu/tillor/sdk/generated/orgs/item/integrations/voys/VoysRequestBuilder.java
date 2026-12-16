package eu.tillor.sdk.generated.orgs.item.integrations.voys;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import eu.tillor.sdk.generated.orgs.item.integrations.voys.accounts.AccountsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.integrations.voys.phonebook.PhonebookRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/integrations/voys
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class VoysRequestBuilder extends BaseRequestBuilder {
    /**
     * The accounts property
     * @return a {@link AccountsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccountsRequestBuilder accounts() {
        return new AccountsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The phonebook property
     * @return a {@link PhonebookRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PhonebookRequestBuilder phonebook() {
        return new PhonebookRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link VoysRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public VoysRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/integrations/voys", pathParameters);
    }
    /**
     * Instantiates a new {@link VoysRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public VoysRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/integrations/voys", rawUrl);
    }
}
