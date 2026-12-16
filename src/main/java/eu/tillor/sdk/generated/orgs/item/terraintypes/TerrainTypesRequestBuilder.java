package eu.tillor.sdk.generated.orgs.item.terraintypes;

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
import eu.tillor.sdk.generated.models.TerrainType;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.terraintypes.item.TerrainTypesItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/terrain-types
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TerrainTypesRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.terrainTypes.item collection
     * @param id Unique identifier of the item
     * @return a {@link TerrainTypesItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TerrainTypesItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new TerrainTypesItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link TerrainTypesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TerrainTypesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/terrain-types{?amenities*,auditLogId*,basePricePerNight*,bookableOnline*,bookingClosureId*,bookingExtraId*,bookingPromoCodeId*,bookingRateId*,color*,createdAt*,description*,eventLogId*,hasAuditLogs*,hasBookingClosures*,hasBookingExtras*,hasBookingPromoCodes*,hasBookingRates*,hasEventLogs*,hasNoAuditLogs*,hasNoBookingClosures*,hasNoBookingExtras*,hasNoBookingPromoCodes*,hasNoBookingRates*,hasNoEventLogs*,hasNoTerrains*,hasTerrains*,imageUrls*,include*,includedPersons*,limit*,maxNights*,maxPersons*,minNights*,name*,page*,pricePerAdultPerNight*,pricePerAnimalPerNight*,pricePerChildPerNight*,publicDescription*,search*,sortBy*,sortDir*,sortOrder*,taxPercentage*,terrainId*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link TerrainTypesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TerrainTypesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/terrain-types{?amenities*,auditLogId*,basePricePerNight*,bookableOnline*,bookingClosureId*,bookingExtraId*,bookingPromoCodeId*,bookingRateId*,color*,createdAt*,description*,eventLogId*,hasAuditLogs*,hasBookingClosures*,hasBookingExtras*,hasBookingPromoCodes*,hasBookingRates*,hasEventLogs*,hasNoAuditLogs*,hasNoBookingClosures*,hasNoBookingExtras*,hasNoBookingPromoCodes*,hasNoBookingRates*,hasNoEventLogs*,hasNoTerrains*,hasTerrains*,imageUrls*,include*,includedPersons*,limit*,maxNights*,maxPersons*,minNights*,name*,page*,pricePerAdultPerNight*,pricePerAnimalPerNight*,pricePerChildPerNight*,publicDescription*,search*,sortBy*,sortDir*,sortOrder*,taxPercentage*,terrainId*,updatedAt*}", rawUrl);
    }
    /**
     * Lists all terrain types with optional filtering and sorting.
     * @return a {@link TerrainTypesGetResponse}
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
    public TerrainTypesGetResponse get() {
        return get(null);
    }
    /**
     * Lists all terrain types with optional filtering and sorting.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link TerrainTypesGetResponse}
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
    public TerrainTypesGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, TerrainTypesGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates a new terrain type.
     * @param body The request body
     * @return a {@link TerrainType}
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
    public TerrainType post(@jakarta.annotation.Nonnull final TerrainTypesPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new terrain type.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link TerrainType}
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
    public TerrainType post(@jakarta.annotation.Nonnull final TerrainTypesPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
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
        return this.requestAdapter.send(requestInfo, errorMapping, TerrainType::createFromDiscriminatorValue);
    }
    /**
     * Lists all terrain types with optional filtering and sorting.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists all terrain types with optional filtering and sorting.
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
     * Creates a new terrain type.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TerrainTypesPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new terrain type.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TerrainTypesPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link TerrainTypesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TerrainTypesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new TerrainTypesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists all terrain types with optional filtering and sorting.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String amenities;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public Double basePricePerNight;
        @jakarta.annotation.Nullable
        public Boolean bookableOnline;
        @jakarta.annotation.Nullable
        public String bookingClosureId;
        @jakarta.annotation.Nullable
        public String bookingExtraId;
        @jakarta.annotation.Nullable
        public String bookingPromoCodeId;
        @jakarta.annotation.Nullable
        public String bookingRateId;
        @jakarta.annotation.Nullable
        public String color;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String description;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasBookingClosures;
        @jakarta.annotation.Nullable
        public Boolean hasBookingExtras;
        @jakarta.annotation.Nullable
        public Boolean hasBookingPromoCodes;
        @jakarta.annotation.Nullable
        public Boolean hasBookingRates;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoBookingClosures;
        @jakarta.annotation.Nullable
        public Boolean hasNoBookingExtras;
        @jakarta.annotation.Nullable
        public Boolean hasNoBookingPromoCodes;
        @jakarta.annotation.Nullable
        public Boolean hasNoBookingRates;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoTerrains;
        @jakarta.annotation.Nullable
        public Boolean hasTerrains;
        @jakarta.annotation.Nullable
        public String imageUrls;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Double includedPersons;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public Double maxNights;
        @jakarta.annotation.Nullable
        public Double maxPersons;
        @jakarta.annotation.Nullable
        public Double minNights;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public Double pricePerAdultPerNight;
        @jakarta.annotation.Nullable
        public Double pricePerAnimalPerNight;
        @jakarta.annotation.Nullable
        public Double pricePerChildPerNight;
        @jakarta.annotation.Nullable
        public String publicDescription;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public Double sortOrder;
        @jakarta.annotation.Nullable
        public Double taxPercentage;
        @jakarta.annotation.Nullable
        public String terrainId;
        @jakarta.annotation.Nullable
        public String updatedAt;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("amenities", amenities);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("basePricePerNight", basePricePerNight);
            allQueryParams.put("bookableOnline", bookableOnline);
            allQueryParams.put("bookingClosureId", bookingClosureId);
            allQueryParams.put("bookingExtraId", bookingExtraId);
            allQueryParams.put("bookingPromoCodeId", bookingPromoCodeId);
            allQueryParams.put("bookingRateId", bookingRateId);
            allQueryParams.put("color", color);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("description", description);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasBookingClosures", hasBookingClosures);
            allQueryParams.put("hasBookingExtras", hasBookingExtras);
            allQueryParams.put("hasBookingPromoCodes", hasBookingPromoCodes);
            allQueryParams.put("hasBookingRates", hasBookingRates);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoBookingClosures", hasNoBookingClosures);
            allQueryParams.put("hasNoBookingExtras", hasNoBookingExtras);
            allQueryParams.put("hasNoBookingPromoCodes", hasNoBookingPromoCodes);
            allQueryParams.put("hasNoBookingRates", hasNoBookingRates);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoTerrains", hasNoTerrains);
            allQueryParams.put("hasTerrains", hasTerrains);
            allQueryParams.put("imageUrls", imageUrls);
            allQueryParams.put("includedPersons", includedPersons);
            allQueryParams.put("limit", limit);
            allQueryParams.put("maxNights", maxNights);
            allQueryParams.put("maxPersons", maxPersons);
            allQueryParams.put("minNights", minNights);
            allQueryParams.put("name", name);
            allQueryParams.put("page", page);
            allQueryParams.put("pricePerAdultPerNight", pricePerAdultPerNight);
            allQueryParams.put("pricePerAnimalPerNight", pricePerAnimalPerNight);
            allQueryParams.put("pricePerChildPerNight", pricePerChildPerNight);
            allQueryParams.put("publicDescription", publicDescription);
            allQueryParams.put("search", search);
            allQueryParams.put("sortOrder", sortOrder);
            allQueryParams.put("taxPercentage", taxPercentage);
            allQueryParams.put("terrainId", terrainId);
            allQueryParams.put("updatedAt", updatedAt);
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
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
