package eu.tillor.sdk.generated.orgs.item.customers.item.mandates;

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
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/customers/{customer-id}/mandates
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MandatesRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link MandatesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MandatesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers/{customer%2Did}/mandates{?auditLogId*,createdAt*,currency*,customerInvoicingSettingId*,eventLogId*,expiresAt*,hasAuditLogs*,hasCustomerInvoicingSettings*,hasEventLogs*,hasInvoices*,hasNoAuditLogs*,hasNoCustomerInvoicingSettings*,hasNoEventLogs*,hasNoInvoices*,hasNoPayments*,hasNoSetupPayment*,hasPayments*,hasSetupPayment*,include*,invoiceId*,lastUsedAt*,limit*,mandateId*,maximumAmount*,page*,paymentId*,paymentMethod*,provider*,providerInfo*,setupPaymentId*,sortBy*,sortDir*,status*,updatedAt*}", pathParameters);
    }
    /**
     * Instantiates a new {@link MandatesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MandatesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/customers/{customer%2Did}/mandates{?auditLogId*,createdAt*,currency*,customerInvoicingSettingId*,eventLogId*,expiresAt*,hasAuditLogs*,hasCustomerInvoicingSettings*,hasEventLogs*,hasInvoices*,hasNoAuditLogs*,hasNoCustomerInvoicingSettings*,hasNoEventLogs*,hasNoInvoices*,hasNoPayments*,hasNoSetupPayment*,hasPayments*,hasSetupPayment*,include*,invoiceId*,lastUsedAt*,limit*,mandateId*,maximumAmount*,page*,paymentId*,paymentMethod*,provider*,providerInfo*,setupPaymentId*,sortBy*,sortDir*,status*,updatedAt*}", rawUrl);
    }
    /**
     * Lists mandates with pagination, filtering, and sorting. Scoped to the customer in the path.
     * @return a {@link MandatesGetResponse}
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
    public MandatesGetResponse get() {
        return get(null);
    }
    /**
     * Lists mandates with pagination, filtering, and sorting. Scoped to the customer in the path.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link MandatesGetResponse}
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
    public MandatesGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, MandatesGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Creates a new mandate for a customer.
     * @param body The request body
     * @return a {@link MandatesPostResponse}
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
    public MandatesPostResponse post(@jakarta.annotation.Nonnull final MandatesPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Creates a new mandate for a customer.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link MandatesPostResponse}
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
    public MandatesPostResponse post(@jakarta.annotation.Nonnull final MandatesPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, MandatesPostResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists mandates with pagination, filtering, and sorting. Scoped to the customer in the path.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists mandates with pagination, filtering, and sorting. Scoped to the customer in the path.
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
     * Creates a new mandate for a customer.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final MandatesPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new mandate for a customer.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final MandatesPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link MandatesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MandatesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new MandatesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists mandates with pagination, filtering, and sorting. Scoped to the customer in the path.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String currency;
        @jakarta.annotation.Nullable
        public String customerInvoicingSettingId;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public String expiresAt;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasCustomerInvoicingSettings;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasInvoices;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomerInvoicingSettings;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoInvoices;
        @jakarta.annotation.Nullable
        public Boolean hasNoPayments;
        @jakarta.annotation.Nullable
        public Boolean hasNoSetupPayment;
        @jakarta.annotation.Nullable
        public Boolean hasPayments;
        @jakarta.annotation.Nullable
        public Boolean hasSetupPayment;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public String invoiceId;
        @jakarta.annotation.Nullable
        public String lastUsedAt;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String mandateId;
        @jakarta.annotation.Nullable
        public Double maximumAmount;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String paymentId;
        @jakarta.annotation.Nullable
        public String paymentMethod;
        @jakarta.annotation.Nullable
        public String provider;
        @jakarta.annotation.Nullable
        public String providerInfo;
        @jakarta.annotation.Nullable
        public String setupPaymentId;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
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
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("currency", currency);
            allQueryParams.put("customerInvoicingSettingId", customerInvoicingSettingId);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("expiresAt", expiresAt);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasCustomerInvoicingSettings", hasCustomerInvoicingSettings);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasInvoices", hasInvoices);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoCustomerInvoicingSettings", hasNoCustomerInvoicingSettings);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoInvoices", hasNoInvoices);
            allQueryParams.put("hasNoPayments", hasNoPayments);
            allQueryParams.put("hasNoSetupPayment", hasNoSetupPayment);
            allQueryParams.put("hasPayments", hasPayments);
            allQueryParams.put("hasSetupPayment", hasSetupPayment);
            allQueryParams.put("invoiceId", invoiceId);
            allQueryParams.put("lastUsedAt", lastUsedAt);
            allQueryParams.put("limit", limit);
            allQueryParams.put("mandateId", mandateId);
            allQueryParams.put("maximumAmount", maximumAmount);
            allQueryParams.put("page", page);
            allQueryParams.put("paymentId", paymentId);
            allQueryParams.put("paymentMethod", paymentMethod);
            allQueryParams.put("provider", provider);
            allQueryParams.put("providerInfo", providerInfo);
            allQueryParams.put("setupPaymentId", setupPaymentId);
            allQueryParams.put("status", status);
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
     * Composed type wrapper for classes {@link MandatesPostResponseMember1}, {@link MandatesPostResponseMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MandatesPostResponse implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MandatesPostResponseMember1}
         */
        private MandatesPostResponseMember1 mandatesPostResponseMember1;
        /**
         * Composed type representation for type {@link MandatesPostResponseMember2}
         */
        private MandatesPostResponseMember2 mandatesPostResponseMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MandatesPostResponse}
         */
        @jakarta.annotation.Nonnull
        public static MandatesPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MandatesPostResponse result = new MandatesPostResponse();
            result.setMandatesPostResponseMember1(new MandatesPostResponseMember1());
            result.setMandatesPostResponseMember2(new MandatesPostResponseMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMandatesPostResponseMember1() != null || this.getMandatesPostResponseMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMandatesPostResponseMember1(), this.getMandatesPostResponseMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the mandatesPostResponseMember1 property value. Composed type representation for type {@link MandatesPostResponseMember1}
         * @return a {@link MandatesPostResponseMember1}
         */
        @jakarta.annotation.Nullable
        public MandatesPostResponseMember1 getMandatesPostResponseMember1() {
            return this.mandatesPostResponseMember1;
        }
        /**
         * Gets the mandatesPostResponseMember2 property value. Composed type representation for type {@link MandatesPostResponseMember2}
         * @return a {@link MandatesPostResponseMember2}
         */
        @jakarta.annotation.Nullable
        public MandatesPostResponseMember2 getMandatesPostResponseMember2() {
            return this.mandatesPostResponseMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getMandatesPostResponseMember1(), this.getMandatesPostResponseMember2());
        }
        /**
         * Sets the mandatesPostResponseMember1 property value. Composed type representation for type {@link MandatesPostResponseMember1}
         * @param value Value to set for the mandatesPostResponseMember1 property.
         */
        public void setMandatesPostResponseMember1(@jakarta.annotation.Nullable final MandatesPostResponseMember1 value) {
            this.mandatesPostResponseMember1 = value;
        }
        /**
         * Sets the mandatesPostResponseMember2 property value. Composed type representation for type {@link MandatesPostResponseMember2}
         * @param value Value to set for the mandatesPostResponseMember2 property.
         */
        public void setMandatesPostResponseMember2(@jakarta.annotation.Nullable final MandatesPostResponseMember2 value) {
            this.mandatesPostResponseMember2 = value;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
