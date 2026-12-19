package eu.tillor.sdk.generated.orgs.item.automationruns;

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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/automation-runs
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationRunsRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link AutomationRunsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AutomationRunsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/automation-runs{?automationId*,error*,eventKey*,finishedAt*,idempotencyKey*,include*,limit*,loopIndex*,nextNodeId*,page*,parentRunId*,resumeAt*,sortBy*,sortDir*,startedAt*,status*,subjectId*,traceId*,triggerRunId*,updatedAt*,waitEventKeys*,waitSubjectId*,wakeUpRunId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link AutomationRunsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public AutomationRunsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/automation-runs{?automationId*,error*,eventKey*,finishedAt*,idempotencyKey*,include*,limit*,loopIndex*,nextNodeId*,page*,parentRunId*,resumeAt*,sortBy*,sortDir*,startedAt*,status*,subjectId*,traceId*,triggerRunId*,updatedAt*,waitEventKeys*,waitSubjectId*,wakeUpRunId*}", rawUrl);
    }
    /**
     * Lists automation runs with what each step did; filter by automationId. With automations:write the runs carry the data each step read and wrote (HTTP responses, filled-in values); with only automations:read they show which steps ran and how, with that data replaced by .
     * @return a {@link AutomationRunsGetResponse}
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
    public AutomationRunsGetResponse get() {
        return get(null);
    }
    /**
     * Lists automation runs with what each step did; filter by automationId. With automations:write the runs carry the data each step read and wrote (HTTP responses, filled-in values); with only automations:read they show which steps ran and how, with that data replaced by .
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link AutomationRunsGetResponse}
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
    public AutomationRunsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, AutomationRunsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists automation runs with what each step did; filter by automationId. With automations:write the runs carry the data each step read and wrote (HTTP responses, filled-in values); with only automations:read they show which steps ran and how, with that data replaced by .
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists automation runs with what each step did; filter by automationId. With automations:write the runs carry the data each step read and wrote (HTTP responses, filled-in values); with only automations:read they show which steps ran and how, with that data replaced by .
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
     * @return a {@link AutomationRunsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AutomationRunsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new AutomationRunsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists automation runs with what each step did; filter by automationId. With automations:write the runs carry the data each step read and wrote (HTTP responses, filled-in values); with only automations:read they show which steps ran and how, with that data replaced by .
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String automationId;
        @jakarta.annotation.Nullable
        public String error;
        @jakarta.annotation.Nullable
        public String eventKey;
        @jakarta.annotation.Nullable
        public String finishedAt;
        @jakarta.annotation.Nullable
        public String idempotencyKey;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public Double loopIndex;
        @jakarta.annotation.Nullable
        public String nextNodeId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String parentRunId;
        @jakarta.annotation.Nullable
        public String resumeAt;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String startedAt;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String subjectId;
        @jakarta.annotation.Nullable
        public String traceId;
        @jakarta.annotation.Nullable
        public String triggerRunId;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String waitEventKeys;
        @jakarta.annotation.Nullable
        public String waitSubjectId;
        @jakarta.annotation.Nullable
        public String wakeUpRunId;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("automationId", automationId);
            allQueryParams.put("error", error);
            allQueryParams.put("eventKey", eventKey);
            allQueryParams.put("finishedAt", finishedAt);
            allQueryParams.put("idempotencyKey", idempotencyKey);
            allQueryParams.put("limit", limit);
            allQueryParams.put("loopIndex", loopIndex);
            allQueryParams.put("nextNodeId", nextNodeId);
            allQueryParams.put("page", page);
            allQueryParams.put("parentRunId", parentRunId);
            allQueryParams.put("resumeAt", resumeAt);
            allQueryParams.put("startedAt", startedAt);
            allQueryParams.put("status", status);
            allQueryParams.put("subjectId", subjectId);
            allQueryParams.put("traceId", traceId);
            allQueryParams.put("triggerRunId", triggerRunId);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("waitEventKeys", waitEventKeys);
            allQueryParams.put("waitSubjectId", waitSubjectId);
            allQueryParams.put("wakeUpRunId", wakeUpRunId);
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
