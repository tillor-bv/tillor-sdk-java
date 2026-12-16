package eu.tillor.sdk.generated.orgs.item.nfctags.item;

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
import eu.tillor.sdk.generated.models.NfcTagWithRelations;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.assign.AssignRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.authorizedgroups.AuthorizedGroupsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.balance.BalanceRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.blocked.BlockedRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.cardlink.CardLinkRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.notifylowbalance.NotifyLowBalanceRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.personalurl.PersonalUrlRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.selfservice.SelfServiceRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.topup.TopUpRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.unassign.UnassignRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/nfc-tags/{-id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The assign property
     * @return a {@link AssignRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AssignRequestBuilder assign() {
        return new AssignRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The authorizedGroups property
     * @return a {@link AuthorizedGroupsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AuthorizedGroupsRequestBuilder authorizedGroups() {
        return new AuthorizedGroupsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The balance property
     * @return a {@link BalanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BalanceRequestBuilder balance() {
        return new BalanceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The blocked property
     * @return a {@link BlockedRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BlockedRequestBuilder blocked() {
        return new BlockedRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The cardLink property
     * @return a {@link CardLinkRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CardLinkRequestBuilder cardLink() {
        return new CardLinkRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The notifyLowBalance property
     * @return a {@link NotifyLowBalanceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NotifyLowBalanceRequestBuilder notifyLowBalance() {
        return new NotifyLowBalanceRequestBuilder(pathParameters, requestAdapter);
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
     * The selfService property
     * @return a {@link SelfServiceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SelfServiceRequestBuilder selfService() {
        return new SelfServiceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The topUp property
     * @return a {@link TopUpRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TopUpRequestBuilder topUp() {
        return new TopUpRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The unassign property
     * @return a {@link UnassignRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnassignRequestBuilder unassign() {
        return new UnassignRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/{%2Did}{?include*}", pathParameters);
    }
    /**
     * Instantiates a new {@link ItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags/{%2Did}{?include*}", rawUrl);
    }
    /**
     * Gets an NFC tag by its ID. Use include parameter to include relations like customer.
     * @return a {@link NfcTagWithRelations}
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
    public NfcTagWithRelations get() {
        return get(null);
    }
    /**
     * Gets an NFC tag by its ID. Use include parameter to include relations like customer.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link NfcTagWithRelations}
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
    public NfcTagWithRelations get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, NfcTagWithRelations::createFromDiscriminatorValue);
    }
    /**
     * Gets an NFC tag by its ID. Use include parameter to include relations like customer.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Gets an NFC tag by its ID. Use include parameter to include relations like customer.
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
     * Gets an NFC tag by its ID. Use include parameter to include relations like customer.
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
