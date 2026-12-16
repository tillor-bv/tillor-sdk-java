package eu.tillor.sdk.generated.orgs.item.customfields.definitions;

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
import eu.tillor.sdk.generated.models.CustomFieldDefinitionBoolean;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionCurrency;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionDate;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionFile;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionGroup;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionJson;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionList;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionLongText;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionMultiSelect;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionNumber;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionReference;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionSelect;
import eu.tillor.sdk.generated.models.CustomFieldDefinitionText;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TooManyRequestsError;
import eu.tillor.sdk.generated.models.UnprocessableContentError;
import eu.tillor.sdk.generated.orgs.item.customfields.definitions.item.DefinitionsItemRequestBuilder;
import eu.tillor.sdk.generated.orgs.item.customfields.definitions.reorder.ReorderRequestBuilder;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /orgs/{organizationId}/custom-fields/definitions
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DefinitionsRequestBuilder extends BaseRequestBuilder {
    /**
     * The reorder property
     * @return a {@link ReorderRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReorderRequestBuilder reorder() {
        return new ReorderRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the eu.tillor.sdk.generated.orgs.item.customFields.definitions.item collection
     * @param id Unique identifier of the item
     * @return a {@link DefinitionsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DefinitionsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new DefinitionsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link DefinitionsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DefinitionsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/custom-fields/definitions{?entity*,scope*}", pathParameters);
    }
    /**
     * Instantiates a new {@link DefinitionsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public DefinitionsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/orgs/{organizationId}/custom-fields/definitions{?entity*,scope*}", rawUrl);
    }
    /**
     * Lists the organization&apos;s custom field definitions, ordered per entity by position.
     * @return a {@link java.util.List<Definitions>}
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
    public java.util.List<Definitions> get() {
        return get(null);
    }
    /**
     * Lists the organization&apos;s custom field definitions, ordered per entity by position.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link java.util.List<Definitions>}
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
    public java.util.List<Definitions> get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.sendCollection(requestInfo, errorMapping, Definitions::createFromDiscriminatorValue);
    }
    /**
     * Adds a custom field to an entity. The key is immutable afterwards.
     * @param body The request body
     * @return a {@link DefinitionsPostResponse}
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
    public DefinitionsPostResponse post(@jakarta.annotation.Nonnull final DefinitionsPostRequestBody body) {
        return post(body, null);
    }
    /**
     * Adds a custom field to an entity. The key is immutable afterwards.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link DefinitionsPostResponse}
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
    public DefinitionsPostResponse post(@jakarta.annotation.Nonnull final DefinitionsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, DefinitionsPostResponse::createFromDiscriminatorValue);
    }
    /**
     * Lists the organization&apos;s custom field definitions, ordered per entity by position.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Lists the organization&apos;s custom field definitions, ordered per entity by position.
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
     * Adds a custom field to an entity. The key is immutable afterwards.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final DefinitionsPostRequestBody body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Adds a custom field to an entity. The key is immutable afterwards.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final DefinitionsPostRequestBody body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link DefinitionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DefinitionsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new DefinitionsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionBoolean}, {@link CustomFieldDefinitionCurrency}, {@link CustomFieldDefinitionDate}, {@link CustomFieldDefinitionFile}, {@link CustomFieldDefinitionGroup}, {@link CustomFieldDefinitionJson}, {@link CustomFieldDefinitionList}, {@link CustomFieldDefinitionLongText}, {@link CustomFieldDefinitionMultiSelect}, {@link CustomFieldDefinitionNumber}, {@link CustomFieldDefinitionReference}, {@link CustomFieldDefinitionSelect}, {@link CustomFieldDefinitionText}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class Definitions implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionBoolean}
         */
        private CustomFieldDefinitionBoolean customFieldDefinitionBoolean;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionCurrency}
         */
        private CustomFieldDefinitionCurrency customFieldDefinitionCurrency;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionDate}
         */
        private CustomFieldDefinitionDate customFieldDefinitionDate;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionFile}
         */
        private CustomFieldDefinitionFile customFieldDefinitionFile;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionGroup}
         */
        private CustomFieldDefinitionGroup customFieldDefinitionGroup;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionJson}
         */
        private CustomFieldDefinitionJson customFieldDefinitionJson;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionList}
         */
        private CustomFieldDefinitionList customFieldDefinitionList;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionLongText}
         */
        private CustomFieldDefinitionLongText customFieldDefinitionLongText;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionMultiSelect}
         */
        private CustomFieldDefinitionMultiSelect customFieldDefinitionMultiSelect;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionNumber}
         */
        private CustomFieldDefinitionNumber customFieldDefinitionNumber;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionReference}
         */
        private CustomFieldDefinitionReference customFieldDefinitionReference;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionSelect}
         */
        private CustomFieldDefinitionSelect customFieldDefinitionSelect;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionText}
         */
        private CustomFieldDefinitionText customFieldDefinitionText;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link Definitions}
         */
        @jakarta.annotation.Nonnull
        public static Definitions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final Definitions result = new Definitions();
            result.setCustomFieldDefinitionBoolean(new CustomFieldDefinitionBoolean());
            result.setCustomFieldDefinitionCurrency(new CustomFieldDefinitionCurrency());
            result.setCustomFieldDefinitionDate(new CustomFieldDefinitionDate());
            result.setCustomFieldDefinitionFile(new CustomFieldDefinitionFile());
            result.setCustomFieldDefinitionGroup(new CustomFieldDefinitionGroup());
            result.setCustomFieldDefinitionJson(new CustomFieldDefinitionJson());
            result.setCustomFieldDefinitionList(new CustomFieldDefinitionList());
            result.setCustomFieldDefinitionLongText(new CustomFieldDefinitionLongText());
            result.setCustomFieldDefinitionMultiSelect(new CustomFieldDefinitionMultiSelect());
            result.setCustomFieldDefinitionNumber(new CustomFieldDefinitionNumber());
            result.setCustomFieldDefinitionReference(new CustomFieldDefinitionReference());
            result.setCustomFieldDefinitionSelect(new CustomFieldDefinitionSelect());
            result.setCustomFieldDefinitionText(new CustomFieldDefinitionText());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionBoolean property value. Composed type representation for type {@link CustomFieldDefinitionBoolean}
         * @return a {@link CustomFieldDefinitionBoolean}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionBoolean getCustomFieldDefinitionBoolean() {
            return this.customFieldDefinitionBoolean;
        }
        /**
         * Gets the CustomFieldDefinitionCurrency property value. Composed type representation for type {@link CustomFieldDefinitionCurrency}
         * @return a {@link CustomFieldDefinitionCurrency}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionCurrency getCustomFieldDefinitionCurrency() {
            return this.customFieldDefinitionCurrency;
        }
        /**
         * Gets the CustomFieldDefinitionDate property value. Composed type representation for type {@link CustomFieldDefinitionDate}
         * @return a {@link CustomFieldDefinitionDate}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionDate getCustomFieldDefinitionDate() {
            return this.customFieldDefinitionDate;
        }
        /**
         * Gets the CustomFieldDefinitionFile property value. Composed type representation for type {@link CustomFieldDefinitionFile}
         * @return a {@link CustomFieldDefinitionFile}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionFile getCustomFieldDefinitionFile() {
            return this.customFieldDefinitionFile;
        }
        /**
         * Gets the CustomFieldDefinitionGroup property value. Composed type representation for type {@link CustomFieldDefinitionGroup}
         * @return a {@link CustomFieldDefinitionGroup}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionGroup getCustomFieldDefinitionGroup() {
            return this.customFieldDefinitionGroup;
        }
        /**
         * Gets the CustomFieldDefinitionJson property value. Composed type representation for type {@link CustomFieldDefinitionJson}
         * @return a {@link CustomFieldDefinitionJson}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionJson getCustomFieldDefinitionJson() {
            return this.customFieldDefinitionJson;
        }
        /**
         * Gets the CustomFieldDefinitionList property value. Composed type representation for type {@link CustomFieldDefinitionList}
         * @return a {@link CustomFieldDefinitionList}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionList getCustomFieldDefinitionList() {
            return this.customFieldDefinitionList;
        }
        /**
         * Gets the CustomFieldDefinitionLongText property value. Composed type representation for type {@link CustomFieldDefinitionLongText}
         * @return a {@link CustomFieldDefinitionLongText}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionLongText getCustomFieldDefinitionLongText() {
            return this.customFieldDefinitionLongText;
        }
        /**
         * Gets the CustomFieldDefinitionMultiSelect property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelect}
         * @return a {@link CustomFieldDefinitionMultiSelect}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionMultiSelect getCustomFieldDefinitionMultiSelect() {
            return this.customFieldDefinitionMultiSelect;
        }
        /**
         * Gets the CustomFieldDefinitionNumber property value. Composed type representation for type {@link CustomFieldDefinitionNumber}
         * @return a {@link CustomFieldDefinitionNumber}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionNumber getCustomFieldDefinitionNumber() {
            return this.customFieldDefinitionNumber;
        }
        /**
         * Gets the CustomFieldDefinitionReference property value. Composed type representation for type {@link CustomFieldDefinitionReference}
         * @return a {@link CustomFieldDefinitionReference}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionReference getCustomFieldDefinitionReference() {
            return this.customFieldDefinitionReference;
        }
        /**
         * Gets the CustomFieldDefinitionSelect property value. Composed type representation for type {@link CustomFieldDefinitionSelect}
         * @return a {@link CustomFieldDefinitionSelect}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionSelect getCustomFieldDefinitionSelect() {
            return this.customFieldDefinitionSelect;
        }
        /**
         * Gets the CustomFieldDefinitionText property value. Composed type representation for type {@link CustomFieldDefinitionText}
         * @return a {@link CustomFieldDefinitionText}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionText getCustomFieldDefinitionText() {
            return this.customFieldDefinitionText;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionBoolean() != null || this.getCustomFieldDefinitionCurrency() != null || this.getCustomFieldDefinitionDate() != null || this.getCustomFieldDefinitionFile() != null || this.getCustomFieldDefinitionGroup() != null || this.getCustomFieldDefinitionJson() != null || this.getCustomFieldDefinitionList() != null || this.getCustomFieldDefinitionLongText() != null || this.getCustomFieldDefinitionMultiSelect() != null || this.getCustomFieldDefinitionNumber() != null || this.getCustomFieldDefinitionReference() != null || this.getCustomFieldDefinitionSelect() != null || this.getCustomFieldDefinitionText() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionBoolean(), this.getCustomFieldDefinitionCurrency(), this.getCustomFieldDefinitionDate(), this.getCustomFieldDefinitionFile(), this.getCustomFieldDefinitionGroup(), this.getCustomFieldDefinitionJson(), this.getCustomFieldDefinitionList(), this.getCustomFieldDefinitionLongText(), this.getCustomFieldDefinitionMultiSelect(), this.getCustomFieldDefinitionNumber(), this.getCustomFieldDefinitionReference(), this.getCustomFieldDefinitionSelect(), this.getCustomFieldDefinitionText());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionBoolean(), this.getCustomFieldDefinitionCurrency(), this.getCustomFieldDefinitionDate(), this.getCustomFieldDefinitionFile(), this.getCustomFieldDefinitionGroup(), this.getCustomFieldDefinitionJson(), this.getCustomFieldDefinitionList(), this.getCustomFieldDefinitionLongText(), this.getCustomFieldDefinitionMultiSelect(), this.getCustomFieldDefinitionNumber(), this.getCustomFieldDefinitionReference(), this.getCustomFieldDefinitionSelect(), this.getCustomFieldDefinitionText());
        }
        /**
         * Sets the CustomFieldDefinitionBoolean property value. Composed type representation for type {@link CustomFieldDefinitionBoolean}
         * @param value Value to set for the CustomFieldDefinitionBoolean property.
         */
        public void setCustomFieldDefinitionBoolean(@jakarta.annotation.Nullable final CustomFieldDefinitionBoolean value) {
            this.customFieldDefinitionBoolean = value;
        }
        /**
         * Sets the CustomFieldDefinitionCurrency property value. Composed type representation for type {@link CustomFieldDefinitionCurrency}
         * @param value Value to set for the CustomFieldDefinitionCurrency property.
         */
        public void setCustomFieldDefinitionCurrency(@jakarta.annotation.Nullable final CustomFieldDefinitionCurrency value) {
            this.customFieldDefinitionCurrency = value;
        }
        /**
         * Sets the CustomFieldDefinitionDate property value. Composed type representation for type {@link CustomFieldDefinitionDate}
         * @param value Value to set for the CustomFieldDefinitionDate property.
         */
        public void setCustomFieldDefinitionDate(@jakarta.annotation.Nullable final CustomFieldDefinitionDate value) {
            this.customFieldDefinitionDate = value;
        }
        /**
         * Sets the CustomFieldDefinitionFile property value. Composed type representation for type {@link CustomFieldDefinitionFile}
         * @param value Value to set for the CustomFieldDefinitionFile property.
         */
        public void setCustomFieldDefinitionFile(@jakarta.annotation.Nullable final CustomFieldDefinitionFile value) {
            this.customFieldDefinitionFile = value;
        }
        /**
         * Sets the CustomFieldDefinitionGroup property value. Composed type representation for type {@link CustomFieldDefinitionGroup}
         * @param value Value to set for the CustomFieldDefinitionGroup property.
         */
        public void setCustomFieldDefinitionGroup(@jakarta.annotation.Nullable final CustomFieldDefinitionGroup value) {
            this.customFieldDefinitionGroup = value;
        }
        /**
         * Sets the CustomFieldDefinitionJson property value. Composed type representation for type {@link CustomFieldDefinitionJson}
         * @param value Value to set for the CustomFieldDefinitionJson property.
         */
        public void setCustomFieldDefinitionJson(@jakarta.annotation.Nullable final CustomFieldDefinitionJson value) {
            this.customFieldDefinitionJson = value;
        }
        /**
         * Sets the CustomFieldDefinitionList property value. Composed type representation for type {@link CustomFieldDefinitionList}
         * @param value Value to set for the CustomFieldDefinitionList property.
         */
        public void setCustomFieldDefinitionList(@jakarta.annotation.Nullable final CustomFieldDefinitionList value) {
            this.customFieldDefinitionList = value;
        }
        /**
         * Sets the CustomFieldDefinitionLongText property value. Composed type representation for type {@link CustomFieldDefinitionLongText}
         * @param value Value to set for the CustomFieldDefinitionLongText property.
         */
        public void setCustomFieldDefinitionLongText(@jakarta.annotation.Nullable final CustomFieldDefinitionLongText value) {
            this.customFieldDefinitionLongText = value;
        }
        /**
         * Sets the CustomFieldDefinitionMultiSelect property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelect}
         * @param value Value to set for the CustomFieldDefinitionMultiSelect property.
         */
        public void setCustomFieldDefinitionMultiSelect(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelect value) {
            this.customFieldDefinitionMultiSelect = value;
        }
        /**
         * Sets the CustomFieldDefinitionNumber property value. Composed type representation for type {@link CustomFieldDefinitionNumber}
         * @param value Value to set for the CustomFieldDefinitionNumber property.
         */
        public void setCustomFieldDefinitionNumber(@jakarta.annotation.Nullable final CustomFieldDefinitionNumber value) {
            this.customFieldDefinitionNumber = value;
        }
        /**
         * Sets the CustomFieldDefinitionReference property value. Composed type representation for type {@link CustomFieldDefinitionReference}
         * @param value Value to set for the CustomFieldDefinitionReference property.
         */
        public void setCustomFieldDefinitionReference(@jakarta.annotation.Nullable final CustomFieldDefinitionReference value) {
            this.customFieldDefinitionReference = value;
        }
        /**
         * Sets the CustomFieldDefinitionSelect property value. Composed type representation for type {@link CustomFieldDefinitionSelect}
         * @param value Value to set for the CustomFieldDefinitionSelect property.
         */
        public void setCustomFieldDefinitionSelect(@jakarta.annotation.Nullable final CustomFieldDefinitionSelect value) {
            this.customFieldDefinitionSelect = value;
        }
        /**
         * Sets the CustomFieldDefinitionText property value. Composed type representation for type {@link CustomFieldDefinitionText}
         * @param value Value to set for the CustomFieldDefinitionText property.
         */
        public void setCustomFieldDefinitionText(@jakarta.annotation.Nullable final CustomFieldDefinitionText value) {
            this.customFieldDefinitionText = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionBoolean}, {@link CustomFieldDefinitionCurrency}, {@link CustomFieldDefinitionDate}, {@link CustomFieldDefinitionFile}, {@link CustomFieldDefinitionGroup}, {@link CustomFieldDefinitionJson}, {@link CustomFieldDefinitionList}, {@link CustomFieldDefinitionLongText}, {@link CustomFieldDefinitionMultiSelect}, {@link CustomFieldDefinitionNumber}, {@link CustomFieldDefinitionReference}, {@link CustomFieldDefinitionSelect}, {@link CustomFieldDefinitionText}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPostResponse implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionBoolean}
         */
        private CustomFieldDefinitionBoolean customFieldDefinitionBoolean;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionCurrency}
         */
        private CustomFieldDefinitionCurrency customFieldDefinitionCurrency;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionDate}
         */
        private CustomFieldDefinitionDate customFieldDefinitionDate;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionFile}
         */
        private CustomFieldDefinitionFile customFieldDefinitionFile;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionGroup}
         */
        private CustomFieldDefinitionGroup customFieldDefinitionGroup;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionJson}
         */
        private CustomFieldDefinitionJson customFieldDefinitionJson;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionList}
         */
        private CustomFieldDefinitionList customFieldDefinitionList;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionLongText}
         */
        private CustomFieldDefinitionLongText customFieldDefinitionLongText;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionMultiSelect}
         */
        private CustomFieldDefinitionMultiSelect customFieldDefinitionMultiSelect;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionNumber}
         */
        private CustomFieldDefinitionNumber customFieldDefinitionNumber;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionReference}
         */
        private CustomFieldDefinitionReference customFieldDefinitionReference;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionSelect}
         */
        private CustomFieldDefinitionSelect customFieldDefinitionSelect;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionText}
         */
        private CustomFieldDefinitionText customFieldDefinitionText;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPostResponse}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPostResponse result = new DefinitionsPostResponse();
            result.setCustomFieldDefinitionBoolean(new CustomFieldDefinitionBoolean());
            result.setCustomFieldDefinitionCurrency(new CustomFieldDefinitionCurrency());
            result.setCustomFieldDefinitionDate(new CustomFieldDefinitionDate());
            result.setCustomFieldDefinitionFile(new CustomFieldDefinitionFile());
            result.setCustomFieldDefinitionGroup(new CustomFieldDefinitionGroup());
            result.setCustomFieldDefinitionJson(new CustomFieldDefinitionJson());
            result.setCustomFieldDefinitionList(new CustomFieldDefinitionList());
            result.setCustomFieldDefinitionLongText(new CustomFieldDefinitionLongText());
            result.setCustomFieldDefinitionMultiSelect(new CustomFieldDefinitionMultiSelect());
            result.setCustomFieldDefinitionNumber(new CustomFieldDefinitionNumber());
            result.setCustomFieldDefinitionReference(new CustomFieldDefinitionReference());
            result.setCustomFieldDefinitionSelect(new CustomFieldDefinitionSelect());
            result.setCustomFieldDefinitionText(new CustomFieldDefinitionText());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionBoolean property value. Composed type representation for type {@link CustomFieldDefinitionBoolean}
         * @return a {@link CustomFieldDefinitionBoolean}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionBoolean getCustomFieldDefinitionBoolean() {
            return this.customFieldDefinitionBoolean;
        }
        /**
         * Gets the CustomFieldDefinitionCurrency property value. Composed type representation for type {@link CustomFieldDefinitionCurrency}
         * @return a {@link CustomFieldDefinitionCurrency}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionCurrency getCustomFieldDefinitionCurrency() {
            return this.customFieldDefinitionCurrency;
        }
        /**
         * Gets the CustomFieldDefinitionDate property value. Composed type representation for type {@link CustomFieldDefinitionDate}
         * @return a {@link CustomFieldDefinitionDate}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionDate getCustomFieldDefinitionDate() {
            return this.customFieldDefinitionDate;
        }
        /**
         * Gets the CustomFieldDefinitionFile property value. Composed type representation for type {@link CustomFieldDefinitionFile}
         * @return a {@link CustomFieldDefinitionFile}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionFile getCustomFieldDefinitionFile() {
            return this.customFieldDefinitionFile;
        }
        /**
         * Gets the CustomFieldDefinitionGroup property value. Composed type representation for type {@link CustomFieldDefinitionGroup}
         * @return a {@link CustomFieldDefinitionGroup}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionGroup getCustomFieldDefinitionGroup() {
            return this.customFieldDefinitionGroup;
        }
        /**
         * Gets the CustomFieldDefinitionJson property value. Composed type representation for type {@link CustomFieldDefinitionJson}
         * @return a {@link CustomFieldDefinitionJson}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionJson getCustomFieldDefinitionJson() {
            return this.customFieldDefinitionJson;
        }
        /**
         * Gets the CustomFieldDefinitionList property value. Composed type representation for type {@link CustomFieldDefinitionList}
         * @return a {@link CustomFieldDefinitionList}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionList getCustomFieldDefinitionList() {
            return this.customFieldDefinitionList;
        }
        /**
         * Gets the CustomFieldDefinitionLongText property value. Composed type representation for type {@link CustomFieldDefinitionLongText}
         * @return a {@link CustomFieldDefinitionLongText}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionLongText getCustomFieldDefinitionLongText() {
            return this.customFieldDefinitionLongText;
        }
        /**
         * Gets the CustomFieldDefinitionMultiSelect property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelect}
         * @return a {@link CustomFieldDefinitionMultiSelect}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionMultiSelect getCustomFieldDefinitionMultiSelect() {
            return this.customFieldDefinitionMultiSelect;
        }
        /**
         * Gets the CustomFieldDefinitionNumber property value. Composed type representation for type {@link CustomFieldDefinitionNumber}
         * @return a {@link CustomFieldDefinitionNumber}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionNumber getCustomFieldDefinitionNumber() {
            return this.customFieldDefinitionNumber;
        }
        /**
         * Gets the CustomFieldDefinitionReference property value. Composed type representation for type {@link CustomFieldDefinitionReference}
         * @return a {@link CustomFieldDefinitionReference}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionReference getCustomFieldDefinitionReference() {
            return this.customFieldDefinitionReference;
        }
        /**
         * Gets the CustomFieldDefinitionSelect property value. Composed type representation for type {@link CustomFieldDefinitionSelect}
         * @return a {@link CustomFieldDefinitionSelect}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionSelect getCustomFieldDefinitionSelect() {
            return this.customFieldDefinitionSelect;
        }
        /**
         * Gets the CustomFieldDefinitionText property value. Composed type representation for type {@link CustomFieldDefinitionText}
         * @return a {@link CustomFieldDefinitionText}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionText getCustomFieldDefinitionText() {
            return this.customFieldDefinitionText;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionBoolean() != null || this.getCustomFieldDefinitionCurrency() != null || this.getCustomFieldDefinitionDate() != null || this.getCustomFieldDefinitionFile() != null || this.getCustomFieldDefinitionGroup() != null || this.getCustomFieldDefinitionJson() != null || this.getCustomFieldDefinitionList() != null || this.getCustomFieldDefinitionLongText() != null || this.getCustomFieldDefinitionMultiSelect() != null || this.getCustomFieldDefinitionNumber() != null || this.getCustomFieldDefinitionReference() != null || this.getCustomFieldDefinitionSelect() != null || this.getCustomFieldDefinitionText() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionBoolean(), this.getCustomFieldDefinitionCurrency(), this.getCustomFieldDefinitionDate(), this.getCustomFieldDefinitionFile(), this.getCustomFieldDefinitionGroup(), this.getCustomFieldDefinitionJson(), this.getCustomFieldDefinitionList(), this.getCustomFieldDefinitionLongText(), this.getCustomFieldDefinitionMultiSelect(), this.getCustomFieldDefinitionNumber(), this.getCustomFieldDefinitionReference(), this.getCustomFieldDefinitionSelect(), this.getCustomFieldDefinitionText());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionBoolean(), this.getCustomFieldDefinitionCurrency(), this.getCustomFieldDefinitionDate(), this.getCustomFieldDefinitionFile(), this.getCustomFieldDefinitionGroup(), this.getCustomFieldDefinitionJson(), this.getCustomFieldDefinitionList(), this.getCustomFieldDefinitionLongText(), this.getCustomFieldDefinitionMultiSelect(), this.getCustomFieldDefinitionNumber(), this.getCustomFieldDefinitionReference(), this.getCustomFieldDefinitionSelect(), this.getCustomFieldDefinitionText());
        }
        /**
         * Sets the CustomFieldDefinitionBoolean property value. Composed type representation for type {@link CustomFieldDefinitionBoolean}
         * @param value Value to set for the CustomFieldDefinitionBoolean property.
         */
        public void setCustomFieldDefinitionBoolean(@jakarta.annotation.Nullable final CustomFieldDefinitionBoolean value) {
            this.customFieldDefinitionBoolean = value;
        }
        /**
         * Sets the CustomFieldDefinitionCurrency property value. Composed type representation for type {@link CustomFieldDefinitionCurrency}
         * @param value Value to set for the CustomFieldDefinitionCurrency property.
         */
        public void setCustomFieldDefinitionCurrency(@jakarta.annotation.Nullable final CustomFieldDefinitionCurrency value) {
            this.customFieldDefinitionCurrency = value;
        }
        /**
         * Sets the CustomFieldDefinitionDate property value. Composed type representation for type {@link CustomFieldDefinitionDate}
         * @param value Value to set for the CustomFieldDefinitionDate property.
         */
        public void setCustomFieldDefinitionDate(@jakarta.annotation.Nullable final CustomFieldDefinitionDate value) {
            this.customFieldDefinitionDate = value;
        }
        /**
         * Sets the CustomFieldDefinitionFile property value. Composed type representation for type {@link CustomFieldDefinitionFile}
         * @param value Value to set for the CustomFieldDefinitionFile property.
         */
        public void setCustomFieldDefinitionFile(@jakarta.annotation.Nullable final CustomFieldDefinitionFile value) {
            this.customFieldDefinitionFile = value;
        }
        /**
         * Sets the CustomFieldDefinitionGroup property value. Composed type representation for type {@link CustomFieldDefinitionGroup}
         * @param value Value to set for the CustomFieldDefinitionGroup property.
         */
        public void setCustomFieldDefinitionGroup(@jakarta.annotation.Nullable final CustomFieldDefinitionGroup value) {
            this.customFieldDefinitionGroup = value;
        }
        /**
         * Sets the CustomFieldDefinitionJson property value. Composed type representation for type {@link CustomFieldDefinitionJson}
         * @param value Value to set for the CustomFieldDefinitionJson property.
         */
        public void setCustomFieldDefinitionJson(@jakarta.annotation.Nullable final CustomFieldDefinitionJson value) {
            this.customFieldDefinitionJson = value;
        }
        /**
         * Sets the CustomFieldDefinitionList property value. Composed type representation for type {@link CustomFieldDefinitionList}
         * @param value Value to set for the CustomFieldDefinitionList property.
         */
        public void setCustomFieldDefinitionList(@jakarta.annotation.Nullable final CustomFieldDefinitionList value) {
            this.customFieldDefinitionList = value;
        }
        /**
         * Sets the CustomFieldDefinitionLongText property value. Composed type representation for type {@link CustomFieldDefinitionLongText}
         * @param value Value to set for the CustomFieldDefinitionLongText property.
         */
        public void setCustomFieldDefinitionLongText(@jakarta.annotation.Nullable final CustomFieldDefinitionLongText value) {
            this.customFieldDefinitionLongText = value;
        }
        /**
         * Sets the CustomFieldDefinitionMultiSelect property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelect}
         * @param value Value to set for the CustomFieldDefinitionMultiSelect property.
         */
        public void setCustomFieldDefinitionMultiSelect(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelect value) {
            this.customFieldDefinitionMultiSelect = value;
        }
        /**
         * Sets the CustomFieldDefinitionNumber property value. Composed type representation for type {@link CustomFieldDefinitionNumber}
         * @param value Value to set for the CustomFieldDefinitionNumber property.
         */
        public void setCustomFieldDefinitionNumber(@jakarta.annotation.Nullable final CustomFieldDefinitionNumber value) {
            this.customFieldDefinitionNumber = value;
        }
        /**
         * Sets the CustomFieldDefinitionReference property value. Composed type representation for type {@link CustomFieldDefinitionReference}
         * @param value Value to set for the CustomFieldDefinitionReference property.
         */
        public void setCustomFieldDefinitionReference(@jakarta.annotation.Nullable final CustomFieldDefinitionReference value) {
            this.customFieldDefinitionReference = value;
        }
        /**
         * Sets the CustomFieldDefinitionSelect property value. Composed type representation for type {@link CustomFieldDefinitionSelect}
         * @param value Value to set for the CustomFieldDefinitionSelect property.
         */
        public void setCustomFieldDefinitionSelect(@jakarta.annotation.Nullable final CustomFieldDefinitionSelect value) {
            this.customFieldDefinitionSelect = value;
        }
        /**
         * Sets the CustomFieldDefinitionText property value. Composed type representation for type {@link CustomFieldDefinitionText}
         * @param value Value to set for the CustomFieldDefinitionText property.
         */
        public void setCustomFieldDefinitionText(@jakarta.annotation.Nullable final CustomFieldDefinitionText value) {
            this.customFieldDefinitionText = value;
        }
    }
    /**
     * Lists the organization&apos;s custom field definitions, ordered per entity by position.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public GetEntityQueryParameterType entity;
        @jakarta.annotation.Nullable
        public GetScopeQueryParameterType scope;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("entity", entity);
            allQueryParams.put("scope", scope);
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
