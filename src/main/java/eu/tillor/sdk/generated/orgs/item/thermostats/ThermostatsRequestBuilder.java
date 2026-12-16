package eu.tillor.sdk.generated.orgs.item.thermostats;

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
import eu.tillor.sdk.generated.models.Thermostat;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.thermostats.item.ThermostatsItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/thermostats
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ThermostatsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.thermostats.item collection
     * @param id Unique identifier of the item
     * @return a {@link ThermostatsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ThermostatsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new ThermostatsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link ThermostatsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ThermostatsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/thermostats{?auditLogId*,controlStatus*,createdAt*,devEui*,downlinkSettledAt*,eventLogId*,fanMode*,fanStatus*,firmwareVersion*,hardwareVersion*,hasAuditLogs*,hasEventLogs*,hasNoAuditLogs*,hasNoEventLogs*,hasNoTerrain*,hasNoThermostatCommands*,hasTerrain*,hasThermostatCommands*,heardDownlinkFrame*,heardDownlinkFrameAt*,humidity*,humiditySensorError*,include*,lastDownlinkAt*,lastSeenAt*,limit*,loraApplicationId*,lorawanClass*,mode*,name*,page*,planEvent*,relays*,rssi*,search*,serialNumber*,sf*,signalQuality*,snr*,sortBy*,sortDir*,supported*,systemOn*,targetTemperature*,temperature*,temperatureAlarm*,temperatureAlarmAt*,temperatureSensorError*,terrainId*,thermostatCommandId*,updatedAt*,wiring*}", pathParameters);
    }
    /**
     * Instantiates a new {@link ThermostatsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ThermostatsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/thermostats{?auditLogId*,controlStatus*,createdAt*,devEui*,downlinkSettledAt*,eventLogId*,fanMode*,fanStatus*,firmwareVersion*,hardwareVersion*,hasAuditLogs*,hasEventLogs*,hasNoAuditLogs*,hasNoEventLogs*,hasNoTerrain*,hasNoThermostatCommands*,hasTerrain*,hasThermostatCommands*,heardDownlinkFrame*,heardDownlinkFrameAt*,humidity*,humiditySensorError*,include*,lastDownlinkAt*,lastSeenAt*,limit*,loraApplicationId*,lorawanClass*,mode*,name*,page*,planEvent*,relays*,rssi*,search*,serialNumber*,sf*,signalQuality*,snr*,sortBy*,sortDir*,supported*,systemOn*,targetTemperature*,temperature*,temperatureAlarm*,temperatureAlarmAt*,temperatureSensorError*,terrainId*,thermostatCommandId*,updatedAt*,wiring*}", rawUrl);
    }
    /**
     * Lists thermostats with their latest reported state and, in `pendingSettings`, the desired values the device has not confirmed yet.
     * @return a {@link ThermostatsGetResponse}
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
    public ThermostatsGetResponse get() {
        return get(null);
    }
    /**
     * Lists thermostats with their latest reported state and, in `pendingSettings`, the desired values the device has not confirmed yet.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link ThermostatsGetResponse}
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
    public ThermostatsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, ThermostatsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Registers a LoRaWAN thermostat by its DevEUI.
     * @param body The request body
     * @return a {@link Thermostat}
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
    public Thermostat post(@jakarta.annotation.Nonnull final ThermostatsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Registers a LoRaWAN thermostat by its DevEUI.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Thermostat}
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
    public Thermostat post(@jakarta.annotation.Nonnull final ThermostatsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, Thermostat::createFromDiscriminatorValue);
    }
    /**
     * Lists thermostats with their latest reported state and, in `pendingSettings`, the desired values the device has not confirmed yet.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists thermostats with their latest reported state and, in `pendingSettings`, the desired values the device has not confirmed yet.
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
     * Registers a LoRaWAN thermostat by its DevEUI.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final ThermostatsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Registers a LoRaWAN thermostat by its DevEUI.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final ThermostatsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link ThermostatsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ThermostatsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new ThermostatsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists thermostats with their latest reported state and, in `pendingSettings`, the desired values the device has not confirmed yet.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String controlStatus;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String devEui;
        @jakarta.annotation.Nullable
        public String downlinkSettledAt;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String fanMode;
        @jakarta.annotation.Nullable
        public String fanStatus;
        @jakarta.annotation.Nullable
        public String firmwareVersion;
        @jakarta.annotation.Nullable
        public String hardwareVersion;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoTerrain;
        @jakarta.annotation.Nullable
        public Boolean hasNoThermostatCommands;
        @jakarta.annotation.Nullable
        public Boolean hasTerrain;
        @jakarta.annotation.Nullable
        public Boolean hasThermostatCommands;
        @jakarta.annotation.Nullable
        public Double heardDownlinkFrame;
        @jakarta.annotation.Nullable
        public String heardDownlinkFrameAt;
        @jakarta.annotation.Nullable
        public Double humidity;
        @jakarta.annotation.Nullable
        public String humiditySensorError;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String lastDownlinkAt;
        @jakarta.annotation.Nullable
        public String lastSeenAt;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String loraApplicationId;
        @jakarta.annotation.Nullable
        public String lorawanClass;
        @jakarta.annotation.Nullable
        public String mode;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String planEvent;
        @jakarta.annotation.Nullable
        public String relays;
        @jakarta.annotation.Nullable
        public Double rssi;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public String serialNumber;
        @jakarta.annotation.Nullable
        public Double sf;
        @jakarta.annotation.Nullable
        public Double signalQuality;
        @jakarta.annotation.Nullable
        public Double snr;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String supported;
        @jakarta.annotation.Nullable
        public Boolean systemOn;
        @jakarta.annotation.Nullable
        public Double targetTemperature;
        @jakarta.annotation.Nullable
        public Double temperature;
        @jakarta.annotation.Nullable
        public String temperatureAlarm;
        @jakarta.annotation.Nullable
        public String temperatureAlarmAt;
        @jakarta.annotation.Nullable
        public String temperatureSensorError;
        @jakarta.annotation.Nullable
        public String terrainId;
        @jakarta.annotation.Nullable
        public String thermostatCommandId;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String wiring;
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
            allQueryParams.put("controlStatus", controlStatus);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("devEui", devEui);
            allQueryParams.put("downlinkSettledAt", downlinkSettledAt);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("fanMode", fanMode);
            allQueryParams.put("fanStatus", fanStatus);
            allQueryParams.put("firmwareVersion", firmwareVersion);
            allQueryParams.put("hardwareVersion", hardwareVersion);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoTerrain", hasNoTerrain);
            allQueryParams.put("hasNoThermostatCommands", hasNoThermostatCommands);
            allQueryParams.put("hasTerrain", hasTerrain);
            allQueryParams.put("hasThermostatCommands", hasThermostatCommands);
            allQueryParams.put("heardDownlinkFrame", heardDownlinkFrame);
            allQueryParams.put("heardDownlinkFrameAt", heardDownlinkFrameAt);
            allQueryParams.put("humidity", humidity);
            allQueryParams.put("humiditySensorError", humiditySensorError);
            allQueryParams.put("lastDownlinkAt", lastDownlinkAt);
            allQueryParams.put("lastSeenAt", lastSeenAt);
            allQueryParams.put("limit", limit);
            allQueryParams.put("loraApplicationId", loraApplicationId);
            allQueryParams.put("lorawanClass", lorawanClass);
            allQueryParams.put("mode", mode);
            allQueryParams.put("name", name);
            allQueryParams.put("page", page);
            allQueryParams.put("planEvent", planEvent);
            allQueryParams.put("relays", relays);
            allQueryParams.put("rssi", rssi);
            allQueryParams.put("search", search);
            allQueryParams.put("serialNumber", serialNumber);
            allQueryParams.put("sf", sf);
            allQueryParams.put("signalQuality", signalQuality);
            allQueryParams.put("snr", snr);
            allQueryParams.put("supported", supported);
            allQueryParams.put("systemOn", systemOn);
            allQueryParams.put("targetTemperature", targetTemperature);
            allQueryParams.put("temperature", temperature);
            allQueryParams.put("temperatureAlarm", temperatureAlarm);
            allQueryParams.put("temperatureAlarmAt", temperatureAlarmAt);
            allQueryParams.put("temperatureSensorError", temperatureSensorError);
            allQueryParams.put("terrainId", terrainId);
            allQueryParams.put("thermostatCommandId", thermostatCommandId);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("wiring", wiring);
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
