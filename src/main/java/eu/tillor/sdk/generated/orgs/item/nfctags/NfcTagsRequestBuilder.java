package eu.tillor.sdk.generated.orgs.item.nfctags;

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
import eu.tillor.sdk.generated.models.NfcTagWithRelationsPage;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.nfctags.byuid.ByUidRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.cardkey.CardKeyRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.item.ItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.physicalcheck.PhysicalCheckRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.postopups.PosTopUpsRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.registerprovision.RegisterProvisionRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.tap.TapRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.unprovision.UnprovisionRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.nfctags.virtual.VirtualRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/nfc-tags
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NfcTagsRequestBuilder extends BaseRequestBuilder {
    /**
     * The byUid property
     * @return a {@link ByUidRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ByUidRequestBuilder byUid() {
        return new ByUidRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The cardKey property
     * @return a {@link CardKeyRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CardKeyRequestBuilder cardKey() {
        return new CardKeyRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The physicalCheck property
     * @return a {@link PhysicalCheckRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PhysicalCheckRequestBuilder physicalCheck() {
        return new PhysicalCheckRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The posTopUps property
     * @return a {@link PosTopUpsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PosTopUpsRequestBuilder posTopUps() {
        return new PosTopUpsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The registerProvision property
     * @return a {@link RegisterProvisionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RegisterProvisionRequestBuilder registerProvision() {
        return new RegisterProvisionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tap property
     * @return a {@link TapRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TapRequestBuilder tap() {
        return new TapRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The unprovision property
     * @return a {@link UnprovisionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UnprovisionRequestBuilder unprovision() {
        return new UnprovisionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The virtual property
     * @return a {@link VirtualRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public VirtualRequestBuilder virtual() {
        return new VirtualRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.nfcTags.item collection
     * @param id Unique identifier of the item
     * @return a {@link ItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("%2Did", id);
        return new ItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link NfcTagsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public NfcTagsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags{?activatedFrom*,activatedUntil*,auditLogId*,authorizedGroupId*,balance*,blockedAt*,createdAt*,customerId*,displayName*,eventLogId*,hasAuditLogs*,hasAuthorizedGroups*,hasCustomer*,hasEventLogs*,hasNoAuditLogs*,hasNoAuthorizedGroups*,hasNoCustomer*,hasNoEventLogs*,hasNoPhysicalCheckReceipts*,hasNoTransactions*,hasNoWalletPasses*,hasPhysicalCheckReceipts*,hasTransactions*,hasWalletPasses*,include*,limit*,ndefUrl*,ndefUrlSeenAt*,page*,physicalBalance*,physicalCheckReceiptId*,physicalChecked*,physicalCheckedAt*,physicalUnchecked*,search*,sortBy*,sortDir*,status*,transactionId*,type*,uid*,updatedAt*,walletPassId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link NfcTagsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public NfcTagsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/nfc-tags{?activatedFrom*,activatedUntil*,auditLogId*,authorizedGroupId*,balance*,blockedAt*,createdAt*,customerId*,displayName*,eventLogId*,hasAuditLogs*,hasAuthorizedGroups*,hasCustomer*,hasEventLogs*,hasNoAuditLogs*,hasNoAuthorizedGroups*,hasNoCustomer*,hasNoEventLogs*,hasNoPhysicalCheckReceipts*,hasNoTransactions*,hasNoWalletPasses*,hasPhysicalCheckReceipts*,hasTransactions*,hasWalletPasses*,include*,limit*,ndefUrl*,ndefUrlSeenAt*,page*,physicalBalance*,physicalCheckReceiptId*,physicalChecked*,physicalCheckedAt*,physicalUnchecked*,search*,sortBy*,sortDir*,status*,transactionId*,type*,uid*,updatedAt*,walletPassId*}", rawUrl);
    }
    /**
     * Lists NFC tags with pagination, filtering, and sorting. Use include for relations.
     * @return a {@link NfcTagWithRelationsPage}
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
    public NfcTagWithRelationsPage get() {
        return get(null);
    }
    /**
     * Lists NFC tags with pagination, filtering, and sorting. Use include for relations.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link NfcTagWithRelationsPage}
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
    public NfcTagWithRelationsPage get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, NfcTagWithRelationsPage::createFromDiscriminatorValue);
    }
    /**
     * Lists NFC tags with pagination, filtering, and sorting. Use include for relations.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists NFC tags with pagination, filtering, and sorting. Use include for relations.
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
     * @return a {@link NfcTagsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public NfcTagsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new NfcTagsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Lists NFC tags with pagination, filtering, and sorting. Use include for relations.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String activatedFrom;
        @jakarta.annotation.Nullable
        public String activatedUntil;
        @jakarta.annotation.Nullable
        public String auditLogId;
        @jakarta.annotation.Nullable
        public String authorizedGroupId;
        @jakarta.annotation.Nullable
        public Double balance;
        @jakarta.annotation.Nullable
        public String blockedAt;
        @jakarta.annotation.Nullable
        public String createdAt;
        @jakarta.annotation.Nullable
        public String customerId;
        @jakarta.annotation.Nullable
        public String displayName;
        @jakarta.annotation.Nullable
        public String eventLogId;
        @jakarta.annotation.Nullable
        public Boolean hasAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasAuthorizedGroups;
        @jakarta.annotation.Nullable
        public Boolean hasCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuditLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoAuthorizedGroups;
        @jakarta.annotation.Nullable
        public Boolean hasNoCustomer;
        @jakarta.annotation.Nullable
        public Boolean hasNoEventLogs;
        @jakarta.annotation.Nullable
        public Boolean hasNoPhysicalCheckReceipts;
        @jakarta.annotation.Nullable
        public Boolean hasNoTransactions;
        @jakarta.annotation.Nullable
        public Boolean hasNoWalletPasses;
        @jakarta.annotation.Nullable
        public Boolean hasPhysicalCheckReceipts;
        @jakarta.annotation.Nullable
        public Boolean hasTransactions;
        @jakarta.annotation.Nullable
        public Boolean hasWalletPasses;
        @jakarta.annotation.Nonnull
        public GetIncludeQueryParameterType[] include;
        @jakarta.annotation.Nullable
        public Integer limit;
        @jakarta.annotation.Nullable
        public String ndefUrl;
        @jakarta.annotation.Nullable
        public String ndefUrlSeenAt;
        @jakarta.annotation.Nullable
        public Integer page;
        @jakarta.annotation.Nullable
        public Double physicalBalance;
        @jakarta.annotation.Nullable
        public Boolean physicalChecked;
        @jakarta.annotation.Nullable
        public String physicalCheckedAt;
        @jakarta.annotation.Nullable
        public String physicalCheckReceiptId;
        @jakarta.annotation.Nullable
        public Boolean physicalUnchecked;
        @jakarta.annotation.Nullable
        public String search;
        @jakarta.annotation.Nullable
        public GetSortByQueryParameterType sortBy;
        @jakarta.annotation.Nullable
        public GetSortDirQueryParameterType sortDir;
        @jakarta.annotation.Nullable
        public String status;
        @jakarta.annotation.Nullable
        public String transactionId;
        @jakarta.annotation.Nullable
        public String type;
        @jakarta.annotation.Nullable
        public String uid;
        @jakarta.annotation.Nullable
        public String updatedAt;
        @jakarta.annotation.Nullable
        public String walletPassId;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("sortBy", sortBy);
            allQueryParams.put("sortDir", sortDir);
            allQueryParams.put("activatedFrom", activatedFrom);
            allQueryParams.put("activatedUntil", activatedUntil);
            allQueryParams.put("auditLogId", auditLogId);
            allQueryParams.put("authorizedGroupId", authorizedGroupId);
            allQueryParams.put("balance", balance);
            allQueryParams.put("blockedAt", blockedAt);
            allQueryParams.put("createdAt", createdAt);
            allQueryParams.put("customerId", customerId);
            allQueryParams.put("displayName", displayName);
            allQueryParams.put("eventLogId", eventLogId);
            allQueryParams.put("hasAuditLogs", hasAuditLogs);
            allQueryParams.put("hasAuthorizedGroups", hasAuthorizedGroups);
            allQueryParams.put("hasCustomer", hasCustomer);
            allQueryParams.put("hasEventLogs", hasEventLogs);
            allQueryParams.put("hasNoAuditLogs", hasNoAuditLogs);
            allQueryParams.put("hasNoAuthorizedGroups", hasNoAuthorizedGroups);
            allQueryParams.put("hasNoCustomer", hasNoCustomer);
            allQueryParams.put("hasNoEventLogs", hasNoEventLogs);
            allQueryParams.put("hasNoPhysicalCheckReceipts", hasNoPhysicalCheckReceipts);
            allQueryParams.put("hasNoTransactions", hasNoTransactions);
            allQueryParams.put("hasNoWalletPasses", hasNoWalletPasses);
            allQueryParams.put("hasPhysicalCheckReceipts", hasPhysicalCheckReceipts);
            allQueryParams.put("hasTransactions", hasTransactions);
            allQueryParams.put("hasWalletPasses", hasWalletPasses);
            allQueryParams.put("limit", limit);
            allQueryParams.put("ndefUrl", ndefUrl);
            allQueryParams.put("ndefUrlSeenAt", ndefUrlSeenAt);
            allQueryParams.put("page", page);
            allQueryParams.put("physicalBalance", physicalBalance);
            allQueryParams.put("physicalCheckReceiptId", physicalCheckReceiptId);
            allQueryParams.put("physicalChecked", physicalChecked);
            allQueryParams.put("physicalCheckedAt", physicalCheckedAt);
            allQueryParams.put("physicalUnchecked", physicalUnchecked);
            allQueryParams.put("search", search);
            allQueryParams.put("status", status);
            allQueryParams.put("transactionId", transactionId);
            allQueryParams.put("type", type);
            allQueryParams.put("uid", uid);
            allQueryParams.put("updatedAt", updatedAt);
            allQueryParams.put("walletPassId", walletPassId);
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
