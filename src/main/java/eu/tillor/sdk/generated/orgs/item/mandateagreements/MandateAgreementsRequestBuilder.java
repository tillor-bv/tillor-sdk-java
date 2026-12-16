package eu.tillor.sdk.generated.orgs.item.mandateagreements;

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
import eu.tillor.sdk.generated.models.MandateAgreement;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.mandateagreements.item.AgreementItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.mandateagreements.signingdevice.SigningDeviceRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/mandate-agreements
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MandateAgreementsRequestBuilder extends BaseRequestBuilder {
    /**
     * The signingDevice property
     * @return a {@link SigningDeviceRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SigningDeviceRequestBuilder signingDevice() {
        return new SigningDeviceRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.mandateAgreements.item collection
     * @param agreementId Unique identifier of the item
     * @return a {@link AgreementItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AgreementItemRequestBuilder byAgreementId(@jakarta.annotation.Nonnull final String agreementId) {
        Objects.requireNonNull(agreementId);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("agreement%2Did", agreementId);
        return new AgreementItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link MandateAgreementsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MandateAgreementsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/mandate-agreements{?codeSentAt*,createdAt*,createdById*,creditorSnapshot*,customerId*,debtorEmail*,debtorName*,documentSha256*,expiresAt*,expiryDayReminderSentAt*,failureReason*,halfwayReminderSentAt*,hasMandate*,hasNoMandate*,hasNoSignedDocument*,hasSignedDocument*,include*,limit*,locale*,mandateId*,page*,reference*,selectedMethod*,setupPaymentId*,signatureMethod*,signedAt*,signedDocumentId*,signedOnDeviceById*,signerIp*,signerUserAgent*,sortBy*,sortDir*,status*,templateVersion*,twoDayReminderSentAt*,updatedAt*,useForUtilityBills*,verificationCodeHash*,verificationTarget*,viewTokenHash*}", pathParameters);
    }
    /**
     * Instantiates a new {@link MandateAgreementsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public MandateAgreementsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/mandate-agreements{?codeSentAt*,createdAt*,createdById*,creditorSnapshot*,customerId*,debtorEmail*,debtorName*,documentSha256*,expiresAt*,expiryDayReminderSentAt*,failureReason*,halfwayReminderSentAt*,hasMandate*,hasNoMandate*,hasNoSignedDocument*,hasSignedDocument*,include*,limit*,locale*,mandateId*,page*,reference*,selectedMethod*,setupPaymentId*,signatureMethod*,signedAt*,signedDocumentId*,signedOnDeviceById*,signerIp*,signerUserAgent*,sortBy*,sortDir*,status*,templateVersion*,twoDayReminderSentAt*,updatedAt*,useForUtilityBills*,verificationCodeHash*,verificationTarget*,viewTokenHash*}", rawUrl);
    }
    /**
     * Lists mandate agreements with pagination, filtering (e.g. `customerId`, `status`) and sorting.
     * @return a {@link MandateAgreementsGetResponse}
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
    public MandateAgreementsGetResponse get() {
        return get(null);
    }
    /**
     * Lists mandate agreements with pagination, filtering (e.g. `customerId`, `status`) and sorting.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link MandateAgreementsGetResponse}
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
    public MandateAgreementsGetResponse get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, MandateAgreementsGetResponse::createFromDiscriminatorValue);
    }
    /**
     * Generates a SEPA mandate for the customer (IBAN optional) and sends it to sign: by email link, or on the reception iPad. The provider mandate is created once it is signed. Signed agreements are legal evidence, so there is no update or delete; use cancel or revoke.
     * @param body The request body
     * @return a {@link MandateAgreement}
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
    public MandateAgreement post(@jakarta.annotation.Nonnull final MandateAgreementsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Generates a SEPA mandate for the customer (IBAN optional) and sends it to sign: by email link, or on the reception iPad. The provider mandate is created once it is signed. Signed agreements are legal evidence, so there is no update or delete; use cancel or revoke.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link MandateAgreement}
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
    public MandateAgreement post(@jakarta.annotation.Nonnull final MandateAgreementsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, MandateAgreement::createFromDiscriminatorValue);
    }
    /**
     * Lists mandate agreements with pagination, filtering (e.g. `customerId`, `status`) and sorting.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists mandate agreements with pagination, filtering (e.g. `customerId`, `status`) and sorting.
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
     * Generates a SEPA mandate for the customer (IBAN optional) and sends it to sign: by email link, or on the reception iPad. The provider mandate is created once it is signed. Signed agreements are legal evidence, so there is no update or delete; use cancel or revoke.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final MandateAgreementsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Generates a SEPA mandate for the customer (IBAN optional) and sends it to sign: by email link, or on the reception iPad. The provider mandate is created once it is signed. Signed agreements are legal evidence, so there is no update or delete; use cancel or revoke.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final MandateAgreementsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link MandateAgreementsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MandateAgreementsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new MandateAgreementsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists mandate agreements with pagination, filtering (e.g. `customerId`, `status`) and sorting.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String codeSentAt;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String createdById;
        @jakarta.annotation.Nullable
        public String creditorSnapshot;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String debtorEmail;
        @jakarta.annotation.Nullable
        public String debtorName;
        @jakarta.annotation.Nullable
        public String documentSha256;
        @jakarta.annotation.Nullable
        public String expiresAt;
        @jakarta.annotation.Nullable
        public String expiryDayReminderSentAt;
        @jakarta.annotation.Nullable
        public String failureReason;
        @jakarta.annotation.Nullable
        public String halfwayReminderSentAt;
        @jakarta.annotation.Nullable
        public Boolean hasMandate;
        @jakarta.annotation.Nullable
        public Boolean hasNoMandate;
        @jakarta.annotation.Nullable
        public Boolean hasNoSignedDocument;
        @jakarta.annotation.Nullable
        public Boolean hasSignedDocument;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String locale;
        @jakarta.annotation.Nullable
        public String mandateId;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public String reference;
        @jakarta.annotation.Nullable
        public String selectedMethod;
        @jakarta.annotation.Nullable
        public String setupPaymentId;
        @jakarta.annotation.Nullable
        public String signatureMethod;
        @jakarta.annotation.Nullable
        public String signedAt;
        @jakarta.annotation.Nullable
        public String signedDocumentId;
        @jakarta.annotation.Nullable
        public String signedOnDeviceById;
        @jakarta.annotation.Nullable
        public String signerIp;
        @jakarta.annotation.Nullable
        public String signerUserAgent;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String templateVersion;
        @jakarta.annotation.Nullable
        public String twoDayReminderSentAt;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public Boolean useForUtilityBills;
        @jakarta.annotation.Nullable
        public String verificationCodeHash;
        @jakarta.annotation.Nullable
        public String verificationTarget;
        @jakarta.annotation.Nullable
        public String viewTokenHash;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("codeSentAt", codeSentAt);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("createdById", createdById);
            allQueryParams.put("creditorSnapshot", creditorSnapshot);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("debtorEmail", debtorEmail);
            allQueryParams.put("debtorName", debtorName);
            allQueryParams.put("documentSha256", documentSha256);
            allQueryParams.put("expiresAt", expiresAt);
            allQueryParams.put("expiryDayReminderSentAt", expiryDayReminderSentAt);
            allQueryParams.put("failureReason", failureReason);
            allQueryParams.put("halfwayReminderSentAt", halfwayReminderSentAt);
            allQueryParams.put("hasMandate", hasMandate);
            allQueryParams.put("hasNoMandate", hasNoMandate);
            allQueryParams.put("hasNoSignedDocument", hasNoSignedDocument);
            allQueryParams.put("hasSignedDocument", hasSignedDocument);
            allQueryParams.put("limit", limit);
            allQueryParams.put("locale", locale);
            allQueryParams.put("mandateId", mandateId);
            allQueryParams.put("page", page);
            allQueryParams.put("reference", reference);
            allQueryParams.put("selectedMethod", selectedMethod);
            allQueryParams.put("setupPaymentId", setupPaymentId);
            allQueryParams.put("signatureMethod", signatureMethod);
            allQueryParams.put("signedAt", signedAt);
            allQueryParams.put("signedDocumentId", signedDocumentId);
            allQueryParams.put("signedOnDeviceById", signedOnDeviceById);
            allQueryParams.put("signerIp", signerIp);
            allQueryParams.put("signerUserAgent", signerUserAgent);
            allQueryParams.put("status", status);
            allQueryParams.put("templateVersion", templateVersion);
            allQueryParams.put("twoDayReminderSentAt", twoDayReminderSentAt);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("useForUtilityBills", useForUtilityBills);
            allQueryParams.put("verificationCodeHash", verificationCodeHash);
            allQueryParams.put("verificationTarget", verificationTarget);
            allQueryParams.put("viewTokenHash", viewTokenHash);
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
