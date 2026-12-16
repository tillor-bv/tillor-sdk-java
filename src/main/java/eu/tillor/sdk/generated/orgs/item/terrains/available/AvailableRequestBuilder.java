package eu.tillor.sdk.generated.orgs.item.terrains.available;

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
import eu.tillor.sdk.generated.models.Terrain;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import java.time.OffsetDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/terrains/available
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AvailableRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link AvailableRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AvailableRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/terrains/available{?bookable*,checkIn*,checkOut*,excludeReservationId*,includeOccupied*,includeReserved*}", pathParameters);
    }
    /**
     * Instantiates a new {@link AvailableRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AvailableRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/terrains/available{?bookable*,checkIn*,checkOut*,excludeReservationId*,includeOccupied*,includeReserved*}", rawUrl);
    }
    /**
     * Lists terrains without occupation and without an active reservation that overlaps the stay. The stay is checkIn to checkOut (open-ended without checkOut); without checkIn it is tonight, today to tomorrow. Set includeOccupied=true to also return occupied terrains, includeReserved=true to ignore reservations, and bookable=true to limit to bookable terrains only.
     * @return a {@link java.util.List<Terrain>}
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
    public java.util.List<Terrain> get() {
        return get(null);
    }
    /**
     * Lists terrains without occupation and without an active reservation that overlaps the stay. The stay is checkIn to checkOut (open-ended without checkOut); without checkIn it is tonight, today to tomorrow. Set includeOccupied=true to also return occupied terrains, includeReserved=true to ignore reservations, and bookable=true to limit to bookable terrains only.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link java.util.List<Terrain>}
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
    public java.util.List<Terrain> get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.sendCollection(requestInfo, errorMapping, Terrain::createFromDiscriminatorValue);
    }
    /**
     * Lists terrains without occupation and without an active reservation that overlaps the stay. The stay is checkIn to checkOut (open-ended without checkOut); without checkIn it is tonight, today to tomorrow. Set includeOccupied=true to also return occupied terrains, includeReserved=true to ignore reservations, and bookable=true to limit to bookable terrains only.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists terrains without occupation and without an active reservation that overlaps the stay. The stay is checkIn to checkOut (open-ended without checkOut); without checkIn it is tonight, today to tomorrow. Set includeOccupied=true to also return occupied terrains, includeReserved=true to ignore reservations, and bookable=true to limit to bookable terrains only.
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
     * @return a {@link AvailableRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AvailableRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AvailableRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists terrains without occupation and without an active reservation that overlaps the stay. The stay is checkIn to checkOut (open-ended without checkOut); without checkIn it is tonight, today to tomorrow. Set includeOccupied=true to also return occupied terrains, includeReserved=true to ignore reservations, and bookable=true to limit to bookable terrains only.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public Boolean bookable;
        @jakarta.annotation.Nullable
        public OffsetDateTime checkIn;
        @jakarta.annotation.Nullable
        public OffsetDateTime checkOut;
        @jakarta.annotation.Nullable
        public String excludeReservationId;
        @jakarta.annotation.Nullable
        public Boolean includeOccupied;
        @jakarta.annotation.Nullable
        public Boolean includeReserved;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("bookable", bookable);
            allQueryParams.put("checkIn", checkIn);
            allQueryParams.put("checkOut", checkOut);
            allQueryParams.put("excludeReservationId", excludeReservationId);
            allQueryParams.put("includeOccupied", includeOccupied);
            allQueryParams.put("includeReserved", includeReserved);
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
