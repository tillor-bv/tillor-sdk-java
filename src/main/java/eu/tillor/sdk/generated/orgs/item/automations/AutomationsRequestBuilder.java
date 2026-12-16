package eu.tillor.sdk.generated.orgs.item.automations;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import eu.tillor.sdk.generated.models.Automation;
import eu.tillor.sdk.generated.models.ConflictError;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.automations.apioperations.ApiOperationsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.automations.item.AutomationItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.automations.requestsample.RequestSampleRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.automations.steprequests.StepRequestsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.automations.testcontext.TestContextRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.automations.testrecords.TestRecordsRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/automations
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationsRequestBuilder extends BaseRequestBuilder {
    /**
     * The apiOperations property
     * @return a {@link ApiOperationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ApiOperationsRequestBuilder apiOperations() {
        return new ApiOperationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The requestSample property
     * @return a {@link RequestSampleRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RequestSampleRequestBuilder requestSample() {
        return new RequestSampleRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The stepRequests property
     * @return a {@link StepRequestsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public StepRequestsRequestBuilder stepRequests() {
        return new StepRequestsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The testContext property
     * @return a {@link TestContextRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TestContextRequestBuilder testContext() {
        return new TestContextRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The testRecords property
     * @return a {@link TestRecordsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TestRecordsRequestBuilder testRecords() {
        return new TestRecordsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.automations.item collection
     * @param automationId Unique identifier of the item
     * @return a {@link AutomationItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AutomationItemRequestBuilder byAutomationId(@jakarta.annotation.Nonnull final String automationId) {
        Objects.requireNonNull(automationId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("automation%2Did", automationId);
        return new AutomationItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link AutomationsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AutomationsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/automations{?auditLogId*,createdAt*,createdById*,description*,enabled*,eventLogId*,hasAuditLogs*,hasEventLogs*,hasNoAuditLogs*,hasNoEventLogs*,hasNoRuns*,hasNoTaskActions*,hasNoWebhookDeliveries*,hasRuns*,hasTaskActions*,hasWebhookDeliveries*,include*,limit*,name*,page*,runId*,sortBy*,sortDir*,taskActionId*,triggerEventKey*,triggerEventKeys*,updatedAt*,webhookDeliveryId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link AutomationsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AutomationsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/automations{?auditLogId*,createdAt*,createdById*,description*,enabled*,eventLogId*,hasAuditLogs*,hasEventLogs*,hasNoAuditLogs*,hasNoEventLogs*,hasNoRuns*,hasNoTaskActions*,hasNoWebhookDeliveries*,hasRuns*,hasTaskActions*,hasWebhookDeliveries*,include*,limit*,name*,page*,runId*,sortBy*,sortDir*,taskActionId*,triggerEventKey*,triggerEventKeys*,updatedAt*,webhookDeliveryId*}", rawUrl);
    }
    /**
     * Lists the organization&apos;s automations. Needs automations:read (viewing) or automations:write (changing).
     * @return a {@link AutomationsGetResponse}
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
    public AutomationsGetResponse get() {
        return get(null);
    }
    /**
     * Lists the organization&apos;s automations. Needs automations:read (viewing) or automations:write (changing).
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link AutomationsGetResponse}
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
    public AutomationsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, AutomationsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates an automation. It starts disabled. Needs automations:read (viewing) or automations:write (changing).
     * @param body The request body
     * @return a {@link Automation}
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
    public Automation post(@jakarta.annotation.Nonnull final AutomationsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates an automation. It starts disabled. Needs automations:read (viewing) or automations:write (changing).
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link Automation}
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
    public Automation post(@jakarta.annotation.Nonnull final AutomationsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, Automation::createFromDiscriminatorValue);
    }
    /**
     * Lists the organization&apos;s automations. Needs automations:read (viewing) or automations:write (changing).
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists the organization&apos;s automations. Needs automations:read (viewing) or automations:write (changing).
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
     * Creates an automation. It starts disabled. Needs automations:read (viewing) or automations:write (changing).
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final AutomationsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates an automation. It starts disabled. Needs automations:read (viewing) or automations:write (changing).
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final AutomationsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link AutomationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AutomationsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AutomationsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists the organization&apos;s automations. Needs automations:read (viewing) or automations:write (changing).
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String createdById;
        @jakarta.annotation.Nullable
        public String description;
        @jakarta.annotation.Nullable
        public Boolean enabled;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoRuns;
        @jakarta.annotation.Nullable
        public Boolean hasNoTaskActions;
        @jakarta.annotation.Nullable
        public Boolean hasNoWebhookDeliveries;
        @jakarta.annotation.Nullable
        public Boolean hasRuns;
        @jakarta.annotation.Nullable
        public Boolean hasTaskActions;
        @jakarta.annotation.Nullable
        public Boolean hasWebhookDeliveries;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String name;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String runId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String taskActionId;
        @jakarta.annotation.Nullable
        public String triggerEventKey;
        @jakarta.annotation.Nullable
        public String triggerEventKeys;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String webhookDeliveryId;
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
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("createdById", createdById);
            allQueryParams.put("description", description);
            allQueryParams.put("enabled", enabled);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoRuns", hasNoRuns);
            allQueryParams.put("hasNoTaskActions", hasNoTaskActions);
            allQueryParams.put("hasNoWebhookDeliveries", hasNoWebhookDeliveries);
            allQueryParams.put("hasRuns", hasRuns);
            allQueryParams.put("hasTaskActions", hasTaskActions);
            allQueryParams.put("hasWebhookDeliveries", hasWebhookDeliveries);
            allQueryParams.put("limit", limit);
            allQueryParams.put("name", name);
            allQueryParams.put("page", page);
            allQueryParams.put("runId", runId);
            allQueryParams.put("taskActionId", taskActionId);
            allQueryParams.put("triggerEventKey", triggerEventKey);
            allQueryParams.put("triggerEventKeys", triggerEventKeys);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("webhookDeliveryId", webhookDeliveryId);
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
