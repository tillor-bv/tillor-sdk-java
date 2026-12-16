package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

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
import eu.tillor.sdk.generated.models.ThermostatCommand;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.thermostats.item.commands.item.WithCommandItemRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/thermostats/{id}/commands
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CommandsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.thermostats.item.commands.item collection
     * @param commandId Unique identifier of the item
     * @return a {@link WithCommandItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WithCommandItemRequestBuilder byCommandId(@jakarta.annotation.Nonnull final String commandId) {
        Objects.requireNonNull(commandId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("commandId", commandId);
        return new WithCommandItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link CommandsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CommandsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/thermostats/{id}/commands{?attempts*,createdAt*,createdById*,evidence*,finishedAt*,firstSentAt*,include*,kind*,lastError*,lastSentAt*,limit*,nextAttemptAt*,page*,parameters*,payload*,settingKey*,sortBy*,sortDir*,status*,type*}", pathParameters);
    }
    /**
     * Instantiates a new {@link CommandsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CommandsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/thermostats/{id}/commands{?attempts*,createdAt*,createdById*,evidence*,finishedAt*,firstSentAt*,include*,kind*,lastError*,lastSentAt*,limit*,nextAttemptAt*,page*,parameters*,payload*,settingKey*,sortBy*,sortDir*,status*,type*}", rawUrl);
    }
    /**
     * Lists a thermostat&apos;s commands and how far each is confirmed, newest first.
     * @return a {@link CommandsGetResponse}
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
    public CommandsGetResponse get() {
        return get(null);
    }
    /**
     * Lists a thermostat&apos;s commands and how far each is confirmed, newest first.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CommandsGetResponse}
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
    public CommandsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, CommandsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Saves a command and returns at once; it is sent right away, or once the previous downlink to the device is settled. A setting becomes the desired value, replaces the unconfirmed one before it and is sent again until the device confirms it; an action is sent once. Returns the saved commands: one per schedule slot, plan, button or other entry, and none when a setting is only set back to what the device reports before anything was sent. Commands that touch the installation also need `thermostats:write`.
     * @param body The request body
     * @return a {@link java.util.List<ThermostatCommand>}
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
    public java.util.List<ThermostatCommand> post(@jakarta.annotation.Nonnull final CommandsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Saves a command and returns at once; it is sent right away, or once the previous downlink to the device is settled. A setting becomes the desired value, replaces the unconfirmed one before it and is sent again until the device confirms it; an action is sent once. Returns the saved commands: one per schedule slot, plan, button or other entry, and none when a setting is only set back to what the device reports before anything was sent. Commands that touch the installation also need `thermostats:write`.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link java.util.List<ThermostatCommand>}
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
    public java.util.List<ThermostatCommand> post(@jakarta.annotation.Nonnull final CommandsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.sendCollection(requestInfo, errorMapping, ThermostatCommand::createFromDiscriminatorValue);
    }
    /**
     * Lists a thermostat&apos;s commands and how far each is confirmed, newest first.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists a thermostat&apos;s commands and how far each is confirmed, newest first.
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
     * Saves a command and returns at once; it is sent right away, or once the previous downlink to the device is settled. A setting becomes the desired value, replaces the unconfirmed one before it and is sent again until the device confirms it; an action is sent once. Returns the saved commands: one per schedule slot, plan, button or other entry, and none when a setting is only set back to what the device reports before anything was sent. Commands that touch the installation also need `thermostats:write`.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CommandsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Saves a command and returns at once; it is sent right away, or once the previous downlink to the device is settled. A setting becomes the desired value, replaces the unconfirmed one before it and is sent again until the device confirms it; an action is sent once. Returns the saved commands: one per schedule slot, plan, button or other entry, and none when a setting is only set back to what the device reports before anything was sent. Commands that touch the installation also need `thermostats:write`.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CommandsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link CommandsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CommandsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CommandsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists a thermostat&apos;s commands and how far each is confirmed, newest first.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public Double attempts;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String createdById;
        @jakarta.annotation.Nullable
        public String evidence;
        @jakarta.annotation.Nullable
        public String finishedAt;
        @jakarta.annotation.Nullable
        public String firstSentAt;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String kind;
        @jakarta.annotation.Nullable
        public String lastError;
        @jakarta.annotation.Nullable
        public String lastSentAt;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String nextAttemptAt;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String parameters;
        @jakarta.annotation.Nullable
        public String payload;
        @jakarta.annotation.Nullable
        public String settingKey;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String type;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("attempts", attempts);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("createdById", createdById);
            allQueryParams.put("evidence", evidence);
            allQueryParams.put("finishedAt", finishedAt);
            allQueryParams.put("firstSentAt", firstSentAt);
            allQueryParams.put("kind", kind);
            allQueryParams.put("lastError", lastError);
            allQueryParams.put("lastSentAt", lastSentAt);
            allQueryParams.put("limit", limit);
            allQueryParams.put("nextAttemptAt", nextAttemptAt);
            allQueryParams.put("page", page);
            allQueryParams.put("parameters", parameters);
            allQueryParams.put("payload", payload);
            allQueryParams.put("settingKey", settingKey);
            allQueryParams.put("status", status);
            allQueryParams.put("type", type);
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
