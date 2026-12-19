package eu.tillor.sdk.generated.orgs.item.organization.memberships;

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
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.organization.memberships.item.WithMembershipItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/organization/memberships
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MembershipsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.organization.memberships.item collection
     * @param membershipId Unique identifier of the item
     * @return a {@link WithMembershipItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithMembershipItemRequestBuilder byMembershipId(@jakarta.annotation.Nonnull final String membershipId) {
        Objects.requireNonNull(membershipId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("membershipId", membershipId);
        return new WithMembershipItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link MembershipsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MembershipsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/organization/memberships{?include*,limit*,notificationPreferences*,organizationId*,page*,permissions*,sortBy*,sortDir*,userId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link MembershipsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MembershipsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/organization/memberships{?include*,limit*,notificationPreferences*,organizationId*,page*,permissions*,sortBy*,sortDir*,userId*}", rawUrl);
    }
    /**
     * Returns paginated organization memberships for the current organization. Supports filters, sorting, and optional includes. `user` gives the member&apos;s id, name and image, plus e-mail and phone for callers who may open the members settings (organization:memberships:write, organization:settings:read or :write, organization:integrations:read or :write). `organization` leaves out the VAT number, bank account and accountant addresses without organization:settings:read or :write.
     * @return a {@link MembershipsGetResponse}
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
    public MembershipsGetResponse get() {
        return get(null);
    }
    /**
     * Returns paginated organization memberships for the current organization. Supports filters, sorting, and optional includes. `user` gives the member&apos;s id, name and image, plus e-mail and phone for callers who may open the members settings (organization:memberships:write, organization:settings:read or :write, organization:integrations:read or :write). `organization` leaves out the VAT number, bank account and accountant addresses without organization:settings:read or :write.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link MembershipsGetResponse}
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
    public MembershipsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, MembershipsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Returns paginated organization memberships for the current organization. Supports filters, sorting, and optional includes. `user` gives the member&apos;s id, name and image, plus e-mail and phone for callers who may open the members settings (organization:memberships:write, organization:settings:read or :write, organization:integrations:read or :write). `organization` leaves out the VAT number, bank account and accountant addresses without organization:settings:read or :write.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Returns paginated organization memberships for the current organization. Supports filters, sorting, and optional includes. `user` gives the member&apos;s id, name and image, plus e-mail and phone for callers who may open the members settings (organization:memberships:write, organization:settings:read or :write, organization:integrations:read or :write). `organization` leaves out the VAT number, bank account and accountant addresses without organization:settings:read or :write.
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
     * @return a {@link MembershipsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MembershipsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new MembershipsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Returns paginated organization memberships for the current organization. Supports filters, sorting, and optional includes. `user` gives the member&apos;s id, name and image, plus e-mail and phone for callers who may open the members settings (organization:memberships:write, organization:settings:read or :write, organization:integrations:read or :write). `organization` leaves out the VAT number, bank account and accountant addresses without organization:settings:read or :write.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String notificationPreferences;
        @jakarta.annotation.Nullable
        public String organizationId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String permissions;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String userId;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("limit", limit);
            allQueryParams.put("notificationPreferences", notificationPreferences);
            allQueryParams.put("organizationId", organizationId);
            allQueryParams.put("page", page);
            allQueryParams.put("permissions", permissions);
            allQueryParams.put("userId", userId);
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
