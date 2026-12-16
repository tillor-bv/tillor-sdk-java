package eu.tillor.sdk.generated.orgs.item.meters;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.Meter;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.meters.amperageoptions.AmperageOptionsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.meters.consumptiontrends.ConsumptionTrendsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.meters.export.ExportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.meters.external.ExternalRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.meters.importescaped.ImportRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.meters.item.WithMeterItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.meters.readings.ReadingsRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/meters
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MetersRequestBuilder extends BaseRequestBuilder {
    /**
     * The amperageOptions property
     * @return a {@link AmperageOptionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AmperageOptionsRequestBuilder amperageOptions() {
        return new AmperageOptionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The consumptionTrends property
     * @return a {@link ConsumptionTrendsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ConsumptionTrendsRequestBuilder consumptionTrends() {
        return new ConsumptionTrendsRequestBuilder(pathParameters, requestAdapter);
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
     * The external property
     * @return a {@link ExternalRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ExternalRequestBuilder external() {
        return new ExternalRequestBuilder(pathParameters, requestAdapter);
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
     * The readings property
     * @return a {@link ReadingsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReadingsRequestBuilder readings() {
        return new ReadingsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.meters.item collection
     * @param meterId Unique identifier of the item
     * @return a {@link WithMeterItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithMeterItemRequestBuilder byMeterId(@jakarta.annotation.Nonnull final String meterId) {
        Objects.requireNonNull(meterId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("meterId", meterId);
        return new WithMeterItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link MetersRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MetersRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/meters{?alarmId*,anomalyId*,auditLogId*,commentId*,consumptionBatchId*,createdAt*,customFields*,eventLogId*,hasActiveAlarms*,hasAlarms*,hasAnomalies*,hasAuditLogs*,hasComments*,hasConsumptionBatches*,hasEventLogs*,hasLastReading*,hasMeterCabinet*,hasNoAlarms*,hasNoAnomalies*,hasNoAuditLogs*,hasNoComments*,hasNoConsumptionBatches*,hasNoEventLogs*,hasNoLastReading*,hasNoMeterCabinet*,hasNoReadings*,hasNoTasks*,hasNoTerrain*,hasReadings*,hasTasks*,hasTerrain*,include*,lastReadingId*,limit*,manualMetadata*,meterCabinetId*,name*,page*,provider*,readingId*,search*,serial*,sortBy*,sortDir*,switchOn*,taskId*,terrainId*,type*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link MetersRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MetersRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/meters{?alarmId*,anomalyId*,auditLogId*,commentId*,consumptionBatchId*,createdAt*,customFields*,eventLogId*,hasActiveAlarms*,hasAlarms*,hasAnomalies*,hasAuditLogs*,hasComments*,hasConsumptionBatches*,hasEventLogs*,hasLastReading*,hasMeterCabinet*,hasNoAlarms*,hasNoAnomalies*,hasNoAuditLogs*,hasNoComments*,hasNoConsumptionBatches*,hasNoEventLogs*,hasNoLastReading*,hasNoMeterCabinet*,hasNoReadings*,hasNoTasks*,hasNoTerrain*,hasReadings*,hasTasks*,hasTerrain*,include*,lastReadingId*,limit*,manualMetadata*,meterCabinetId*,name*,page*,provider*,readingId*,search*,serial*,sortBy*,sortDir*,switchOn*,taskId*,terrainId*,type*,updatedAt*}", rawUrl);
    }
    /**
     * Lists meters with pagination, filtering, and sorting. Supports filtering by type, provider, terrain, and search. Can include relations like terrain (with nested occupations and customer), lastReading, alarms, and metadata. Use &apos;customer&apos; or &apos;occupation&apos; in include to fetch nested data through terrain.
     * @return a {@link MetersGetResponse}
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
    public MetersGetResponse get() {
        return get(null);
    }
    /**
     * Lists meters with pagination, filtering, and sorting. Supports filtering by type, provider, terrain, and search. Can include relations like terrain (with nested occupations and customer), lastReading, alarms, and metadata. Use &apos;customer&apos; or &apos;occupation&apos; in include to fetch nested data through terrain.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link MetersGetResponse}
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
    public MetersGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, MetersGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates a new meter with the provided data.
     * @param body The request body
     * @return a {@link Meter}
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
    public Meter post(@jakarta.annotation.Nonnull final MetersPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new meter with the provided data.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Meter}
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
    public Meter post(@jakarta.annotation.Nonnull final MetersPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, Meter::createFromDiscriminatorValue);
    }
    /**
     * Lists meters with pagination, filtering, and sorting. Supports filtering by type, provider, terrain, and search. Can include relations like terrain (with nested occupations and customer), lastReading, alarms, and metadata. Use &apos;customer&apos; or &apos;occupation&apos; in include to fetch nested data through terrain.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists meters with pagination, filtering, and sorting. Supports filtering by type, provider, terrain, and search. Can include relations like terrain (with nested occupations and customer), lastReading, alarms, and metadata. Use &apos;customer&apos; or &apos;occupation&apos; in include to fetch nested data through terrain.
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
     * Creates a new meter with the provided data.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final MetersPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new meter with the provided data.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final MetersPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link MetersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MetersRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new MetersRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists meters with pagination, filtering, and sorting. Supports filtering by type, provider, terrain, and search. Can include relations like terrain (with nested occupations and customer), lastReading, alarms, and metadata. Use &apos;customer&apos; or &apos;occupation&apos; in include to fetch nested data through terrain.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String alarmId;
        @jakarta.annotation.Nullable
        public String anomalyId;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String commentId;
        @jakarta.annotation.Nullable
        public String consumptionBatchId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customFields;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean hasActiveAlarms;
        @jakarta.annotation.Nullable
        public Boolean hasAlarms;
        @jakarta.annotation.Nullable
        public Boolean hasAnomalies;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasComments;
        @jakarta.annotation.Nullable
        public Boolean hasConsumptionBatches;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasLastReading;
        @jakarta.annotation.Nullable
        public Boolean hasMeterCabinet;
        @jakarta.annotation.Nullable
        public Boolean hasNoAlarms;
        @jakarta.annotation.Nullable
        public Boolean hasNoAnomalies;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoComments;
        @jakarta.annotation.Nullable
        public Boolean hasNoConsumptionBatches;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoLastReading;
        @jakarta.annotation.Nullable
        public Boolean hasNoMeterCabinet;
        @jakarta.annotation.Nullable
        public Boolean hasNoReadings;
        @jakarta.annotation.Nullable
        public Boolean hasNoTasks;
        @jakarta.annotation.Nullable
        public Boolean hasNoTerrain;
        @jakarta.annotation.Nullable
        public Boolean hasReadings;
        @jakarta.annotation.Nullable
        public Boolean hasTasks;
        @jakarta.annotation.Nullable
        public Boolean hasTerrain;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String lastReadingId;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String manualMetadata;
        @jakarta.annotation.Nullable
        public String meterCabinetId;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String provider;
        @jakarta.annotation.Nullable
        public String readingId;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public String serial;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public Boolean switchOn;
        @jakarta.annotation.Nullable
        public String taskId;
        @jakarta.annotation.Nullable
        public String terrainId;
        @jakarta.annotation.Nullable
        public String type;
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
            allQueryParams.put("alarmId", alarmId);
            allQueryParams.put("anomalyId", anomalyId);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("commentId", commentId);
            allQueryParams.put("consumptionBatchId", consumptionBatchId);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customFields", customFields);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("hasActiveAlarms", hasActiveAlarms);
            allQueryParams.put("hasAlarms", hasAlarms);
            allQueryParams.put("hasAnomalies", hasAnomalies);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasComments", hasComments);
            allQueryParams.put("hasConsumptionBatches", hasConsumptionBatches);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasLastReading", hasLastReading);
            allQueryParams.put("hasMeterCabinet", hasMeterCabinet);
            allQueryParams.put("hasNoAlarms", hasNoAlarms);
            allQueryParams.put("hasNoAnomalies", hasNoAnomalies);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoComments", hasNoComments);
            allQueryParams.put("hasNoConsumptionBatches", hasNoConsumptionBatches);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoLastReading", hasNoLastReading);
            allQueryParams.put("hasNoMeterCabinet", hasNoMeterCabinet);
            allQueryParams.put("hasNoReadings", hasNoReadings);
            allQueryParams.put("hasNoTasks", hasNoTasks);
            allQueryParams.put("hasNoTerrain", hasNoTerrain);
            allQueryParams.put("hasReadings", hasReadings);
            allQueryParams.put("hasTasks", hasTasks);
            allQueryParams.put("hasTerrain", hasTerrain);
            allQueryParams.put("lastReadingId", lastReadingId);
            allQueryParams.put("limit", limit);
            allQueryParams.put("manualMetadata", manualMetadata);
            allQueryParams.put("meterCabinetId", meterCabinetId);
            allQueryParams.put("name", name);
            allQueryParams.put("page", page);
            allQueryParams.put("provider", provider);
            allQueryParams.put("readingId", readingId);
            allQueryParams.put("search", search);
            allQueryParams.put("serial", serial);
            allQueryParams.put("switchOn", switchOn);
            allQueryParams.put("taskId", taskId);
            allQueryParams.put("terrainId", terrainId);
            allQueryParams.put("type", type);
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
     * Composed type wrapper for classes {@link MetersPostRequestBodyMember1}, {@link MetersPostRequestBodyMember2}, {@link MetersPostRequestBodyMember3}, {@link MetersPostRequestBodyMember4}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MetersPostRequestBody implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MetersPostRequestBodyMember1}
         */
        private MetersPostRequestBodyMember1 metersPostRequestBodyMember1;
        /**
         * Composed type representation for type {@link MetersPostRequestBodyMember2}
         */
        private MetersPostRequestBodyMember2 metersPostRequestBodyMember2;
        /**
         * Composed type representation for type {@link MetersPostRequestBodyMember3}
         */
        private MetersPostRequestBodyMember3 metersPostRequestBodyMember3;
        /**
         * Composed type representation for type {@link MetersPostRequestBodyMember4}
         */
        private MetersPostRequestBodyMember4 metersPostRequestBodyMember4;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MetersPostRequestBody}
         */
        @jakarta.annotation.Nonnull
        public static MetersPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MetersPostRequestBody result = new MetersPostRequestBody();
            result.setMetersPostRequestBodyMember1(new MetersPostRequestBodyMember1());
            result.setMetersPostRequestBodyMember2(new MetersPostRequestBodyMember2());
            result.setMetersPostRequestBodyMember3(new MetersPostRequestBodyMember3());
            result.setMetersPostRequestBodyMember4(new MetersPostRequestBodyMember4());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMetersPostRequestBodyMember1() != null || this.getMetersPostRequestBodyMember2() != null || this.getMetersPostRequestBodyMember3() != null || this.getMetersPostRequestBodyMember4() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMetersPostRequestBodyMember1(), this.getMetersPostRequestBodyMember2(), this.getMetersPostRequestBodyMember3(), this.getMetersPostRequestBodyMember4());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the metersPostRequestBodyMember1 property value. Composed type representation for type {@link MetersPostRequestBodyMember1}
         * @return a {@link MetersPostRequestBodyMember1}
         */
        @jakarta.annotation.Nullable
        public MetersPostRequestBodyMember1 getMetersPostRequestBodyMember1() {
            return this.metersPostRequestBodyMember1;
        }
        /**
         * Gets the metersPostRequestBodyMember2 property value. Composed type representation for type {@link MetersPostRequestBodyMember2}
         * @return a {@link MetersPostRequestBodyMember2}
         */
        @jakarta.annotation.Nullable
        public MetersPostRequestBodyMember2 getMetersPostRequestBodyMember2() {
            return this.metersPostRequestBodyMember2;
        }
        /**
         * Gets the metersPostRequestBodyMember3 property value. Composed type representation for type {@link MetersPostRequestBodyMember3}
         * @return a {@link MetersPostRequestBodyMember3}
         */
        @jakarta.annotation.Nullable
        public MetersPostRequestBodyMember3 getMetersPostRequestBodyMember3() {
            return this.metersPostRequestBodyMember3;
        }
        /**
         * Gets the metersPostRequestBodyMember4 property value. Composed type representation for type {@link MetersPostRequestBodyMember4}
         * @return a {@link MetersPostRequestBodyMember4}
         */
        @jakarta.annotation.Nullable
        public MetersPostRequestBodyMember4 getMetersPostRequestBodyMember4() {
            return this.metersPostRequestBodyMember4;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getMetersPostRequestBodyMember1(), this.getMetersPostRequestBodyMember2(), this.getMetersPostRequestBodyMember3(), this.getMetersPostRequestBodyMember4());
        }
        /**
         * Sets the metersPostRequestBodyMember1 property value. Composed type representation for type {@link MetersPostRequestBodyMember1}
         * @param value Value to set for the metersPostRequestBodyMember1 property.
         */
        public void setMetersPostRequestBodyMember1(@jakarta.annotation.Nullable final MetersPostRequestBodyMember1 value) {
            this.metersPostRequestBodyMember1 = value;
        }
        /**
         * Sets the metersPostRequestBodyMember2 property value. Composed type representation for type {@link MetersPostRequestBodyMember2}
         * @param value Value to set for the metersPostRequestBodyMember2 property.
         */
        public void setMetersPostRequestBodyMember2(@jakarta.annotation.Nullable final MetersPostRequestBodyMember2 value) {
            this.metersPostRequestBodyMember2 = value;
        }
        /**
         * Sets the metersPostRequestBodyMember3 property value. Composed type representation for type {@link MetersPostRequestBodyMember3}
         * @param value Value to set for the metersPostRequestBodyMember3 property.
         */
        public void setMetersPostRequestBodyMember3(@jakarta.annotation.Nullable final MetersPostRequestBodyMember3 value) {
            this.metersPostRequestBodyMember3 = value;
        }
        /**
         * Sets the metersPostRequestBodyMember4 property value. Composed type representation for type {@link MetersPostRequestBodyMember4}
         * @param value Value to set for the metersPostRequestBodyMember4 property.
         */
        public void setMetersPostRequestBodyMember4(@jakarta.annotation.Nullable final MetersPostRequestBodyMember4 value) {
            this.metersPostRequestBodyMember4 = value;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
