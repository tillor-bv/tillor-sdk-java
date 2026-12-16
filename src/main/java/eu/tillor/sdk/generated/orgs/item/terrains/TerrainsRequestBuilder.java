package eu.tillor.sdk.generated.orgs.item.terrains;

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
import eu.tillor.sdk.generated.orgs.item.terrains.available.AvailableRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.terrains.export.ExportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.terrains.importescaped.ImportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.terrains.item.TerrainsItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.terrains.mappdf.MapPdfRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/terrains
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TerrainsRequestBuilder extends BaseRequestBuilder {
    /**
     * The available property
     * @return a {@link AvailableRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AvailableRequestBuilder available() {
        return new AvailableRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The export property
     * @return a {@link ExportRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExportRequestBuilder export() {
        return new ExportRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The import property
     * @return a {@link ImportRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ImportRequestBuilder importEscaped() {
        return new ImportRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The mapPdf property
     * @return a {@link MapPdfRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MapPdfRequestBuilder mapPdf() {
        return new MapPdfRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.terrains.item collection
     * @param id Unique identifier of the item
     * @return a {@link TerrainsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TerrainsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new TerrainsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link TerrainsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TerrainsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/terrains{?auditLogId*,bookable*,calculatedTariff*,commentId*,createdAt*,customFields*,description*,eventLogId*,geoJson*,hasAuditLogs*,hasComments*,hasEventLogs*,hasMeterCabinets*,hasMeters*,hasNoAuditLogs*,hasNoComments*,hasNoEventLogs*,hasNoMeterCabinets*,hasNoMeters*,hasNoOccupations*,hasNoReservations*,hasNoTasks*,hasNoTerrainType*,hasNoThermostats*,hasOccupations*,hasReservations*,hasTasks*,hasTerrainType*,hasThermostats*,include*,limit*,metadata*,meterCabinetId*,meterId*,name*,occupationId*,page*,reservationId*,search*,sortBy*,sortDir*,surfaceArea*,taskId*,terrainTypeId*,thermostatId*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link TerrainsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public TerrainsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/terrains{?auditLogId*,bookable*,calculatedTariff*,commentId*,createdAt*,customFields*,description*,eventLogId*,geoJson*,hasAuditLogs*,hasComments*,hasEventLogs*,hasMeterCabinets*,hasMeters*,hasNoAuditLogs*,hasNoComments*,hasNoEventLogs*,hasNoMeterCabinets*,hasNoMeters*,hasNoOccupations*,hasNoReservations*,hasNoTasks*,hasNoTerrainType*,hasNoThermostats*,hasOccupations*,hasReservations*,hasTasks*,hasTerrainType*,hasThermostats*,include*,limit*,metadata*,meterCabinetId*,meterId*,name*,occupationId*,page*,reservationId*,search*,sortBy*,sortDir*,surfaceArea*,taskId*,terrainTypeId*,thermostatId*,updatedAt*}", rawUrl);
    }
    /**
     * Lists terrains with pagination, filtering, sorting, and includes. Supports virtual fields: customer and occupation. Supports direct relations: meters, occupations, reservations, comments.
     * @return a {@link TerrainsGetResponse}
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
    public TerrainsGetResponse get() {
        return get(null);
    }
    /**
     * Lists terrains with pagination, filtering, sorting, and includes. Supports virtual fields: customer and occupation. Supports direct relations: meters, occupations, reservations, comments.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link TerrainsGetResponse}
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
    public TerrainsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, TerrainsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates a new terrain with the provided data.
     * @param body The request body
     * @return a {@link Terrain}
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
    public Terrain post(@jakarta.annotation.Nonnull final TerrainsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new terrain with the provided data.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Terrain}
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
    public Terrain post(@jakarta.annotation.Nonnull final TerrainsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, Terrain::createFromDiscriminatorValue);
    }
    /**
     * Lists terrains with pagination, filtering, sorting, and includes. Supports virtual fields: customer and occupation. Supports direct relations: meters, occupations, reservations, comments.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists terrains with pagination, filtering, sorting, and includes. Supports virtual fields: customer and occupation. Supports direct relations: meters, occupations, reservations, comments.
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
     * Creates a new terrain with the provided data.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TerrainsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new terrain with the provided data.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final TerrainsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link TerrainsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TerrainsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new TerrainsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists terrains with pagination, filtering, sorting, and includes. Supports virtual fields: customer and occupation. Supports direct relations: meters, occupations, reservations, comments.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public Boolean bookable;
        @jakarta.annotation.Nullable
        public String calculatedTariff;
        @jakarta.annotation.Nullable
        public String commentId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customFields;
        @jakarta.annotation.Nullable
        public String description;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String geoJson;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasComments;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasMeterCabinets;
        @jakarta.annotation.Nullable
        public Boolean hasMeters;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoComments;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeterCabinets;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeters;
        @jakarta.annotation.Nullable
        public Boolean hasNoOccupations;
        @jakarta.annotation.Nullable
        public Boolean hasNoReservations;
        @jakarta.annotation.Nullable
        public Boolean hasNoTasks;
        @jakarta.annotation.Nullable
        public Boolean hasNoTerrainType;
        @jakarta.annotation.Nullable
        public Boolean hasNoThermostats;
        @jakarta.annotation.Nullable
        public Boolean hasOccupations;
        @jakarta.annotation.Nullable
        public Boolean hasReservations;
        @jakarta.annotation.Nullable
        public Boolean hasTasks;
        @jakarta.annotation.Nullable
        public Boolean hasTerrainType;
        @jakarta.annotation.Nullable
        public Boolean hasThermostats;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String metadata;
        @jakarta.annotation.Nullable
        public String meterCabinetId;
        @jakarta.annotation.Nullable
        public String meterId;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public String occupationId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String reservationId;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public Double surfaceArea;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public String terrainTypeId;
        @jakarta.annotation.Nullable
        public String thermostatId;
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
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("bookable", bookable);
            allQueryParams.put("calculatedTariff", calculatedTariff);
            allQueryParams.put("commentId", commentId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customFields", customFields);
            allQueryParams.put("description", description);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("geoJson", geoJson);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasComments", hasComments);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasMeterCabinets", hasMeterCabinets);
            allQueryParams.put("hasMeters", hasMeters);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoComments", hasNoComments);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoMeterCabinets", hasNoMeterCabinets);
            allQueryParams.put("hasNoMeters", hasNoMeters);
            allQueryParams.put("hasNoOccupations", hasNoOccupations);
            allQueryParams.put("hasNoReservations", hasNoReservations);
            allQueryParams.put("hasNoTasks", hasNoTasks);
            allQueryParams.put("hasNoTerrainType", hasNoTerrainType);
            allQueryParams.put("hasNoThermostats", hasNoThermostats);
            allQueryParams.put("hasOccupations", hasOccupations);
            allQueryParams.put("hasReservations", hasReservations);
            allQueryParams.put("hasTasks", hasTasks);
            allQueryParams.put("hasTerrainType", hasTerrainType);
            allQueryParams.put("hasThermostats", hasThermostats);
            allQueryParams.put("limit", limit);
            allQueryParams.put("metadata", metadata);
            allQueryParams.put("meterCabinetId", meterCabinetId);
            allQueryParams.put("meterId", meterId);
            allQueryParams.put("name", name);
            allQueryParams.put("occupationId", occupationId);
            allQueryParams.put("page", page);
            allQueryParams.put("reservationId", reservationId);
            allQueryParams.put("search", search);
            allQueryParams.put("surfaceArea", surfaceArea);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("terrainTypeId", terrainTypeId);
            allQueryParams.put("thermostatId", thermostatId);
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
