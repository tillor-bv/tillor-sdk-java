package eu.tillor.sdk.generated.apikeys.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiKeysPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The description property
     */
    private String description;
    /**
     * The name property
     */
    private String name;
    /**
     * The organizationIds property
     */
    private ApiKeysPutRequestBodyOrganizationIds organizationIds;
    /**
     * The scopes property
     */
    private ApiKeysPutRequestBodyScopes scopes;
    /**
     * Instantiates a new {@link ApiKeysPutRequestBody} and sets the default values.
     */
    public ApiKeysPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiKeysPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ApiKeysPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiKeysPutRequestBody();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return eu.tillor.sdk.internal.Json.nativeValues(this.additionalData);
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("organizationIds", (n) -> { this.setOrganizationIds(n.getObjectValue(ApiKeysPutRequestBodyOrganizationIds::createFromDiscriminatorValue)); });
        deserializerMap.put("scopes", (n) -> { this.setScopes(n.getObjectValue(ApiKeysPutRequestBodyScopes::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the organizationIds property value. The organizationIds property
     * @return a {@link ApiKeysPutRequestBodyOrganizationIds}
     */
    @jakarta.annotation.Nullable
    public ApiKeysPutRequestBodyOrganizationIds getOrganizationIds() {
        return this.organizationIds;
    }
    /**
     * Gets the scopes property value. The scopes property
     * @return a {@link ApiKeysPutRequestBodyScopes}
     */
    @jakarta.annotation.Nullable
    public ApiKeysPutRequestBodyScopes getScopes() {
        return this.scopes;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("organizationIds", this.getOrganizationIds());
        writer.writeObjectValue("scopes", this.getScopes());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the organizationIds property value. The organizationIds property
     * @param value Value to set for the organizationIds property.
     */
    public void setOrganizationIds(@jakarta.annotation.Nullable final ApiKeysPutRequestBodyOrganizationIds value) {
        this.organizationIds = value;
    }
    /**
     * Sets the scopes property value. The scopes property
     * @param value Value to set for the scopes property.
     */
    public void setScopes(@jakarta.annotation.Nullable final ApiKeysPutRequestBodyScopes value) {
        this.scopes = value;
    }
    /**
     * Composed type wrapper for classes {@link ApiKeysPutRequestBodyOrganizationIdsMember1}, {@link java.util.List<String>}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiKeysPutRequestBodyOrganizationIds implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiKeysPutRequestBodyOrganizationIdsMember1}
         */
        private ApiKeysPutRequestBodyOrganizationIdsMember1 apiKeysPutRequestBodyOrganizationIdsMember1;
        /**
         * Composed type representation for type {@link java.util.List<String>}
         */
        private java.util.List<String> string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiKeysPutRequestBodyOrganizationIds}
         */
        @jakarta.annotation.Nonnull
        public static ApiKeysPutRequestBodyOrganizationIds createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiKeysPutRequestBodyOrganizationIds result = new ApiKeysPutRequestBodyOrganizationIds();
            if (parseNode.getCollectionOfPrimitiveValues(String.class) != null) {
                result.setString(parseNode.getCollectionOfPrimitiveValues(String.class));
            } else {
                result.setApiKeysPutRequestBodyOrganizationIdsMember1(new ApiKeysPutRequestBodyOrganizationIdsMember1());
            }
            return result;
        }
        /**
         * Gets the ApiKeysPutRequestBody_organizationIdsMember1 property value. Composed type representation for type {@link ApiKeysPutRequestBodyOrganizationIdsMember1}
         * @return a {@link ApiKeysPutRequestBodyOrganizationIdsMember1}
         */
        @jakarta.annotation.Nullable
        public ApiKeysPutRequestBodyOrganizationIdsMember1 getApiKeysPutRequestBodyOrganizationIdsMember1() {
            return this.apiKeysPutRequestBodyOrganizationIdsMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiKeysPutRequestBodyOrganizationIdsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiKeysPutRequestBodyOrganizationIdsMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link java.util.List<String>}
         * @return a {@link java.util.List<String>}
         */
        @jakarta.annotation.Nullable
        public java.util.List<String> getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeCollectionOfPrimitiveValues(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getApiKeysPutRequestBodyOrganizationIdsMember1());
            }
        }
        /**
         * Sets the ApiKeysPutRequestBody_organizationIdsMember1 property value. Composed type representation for type {@link ApiKeysPutRequestBodyOrganizationIdsMember1}
         * @param value Value to set for the ApiKeysPutRequestBody_organizationIdsMember1 property.
         */
        public void setApiKeysPutRequestBodyOrganizationIdsMember1(@jakarta.annotation.Nullable final ApiKeysPutRequestBodyOrganizationIdsMember1 value) {
            this.apiKeysPutRequestBodyOrganizationIdsMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link java.util.List<String>}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final java.util.List<String> value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ApiKeysPutRequestBodyScopesMember1}, {@link java.util.List<String>}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiKeysPutRequestBodyScopes implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiKeysPutRequestBodyScopesMember1}
         */
        private ApiKeysPutRequestBodyScopesMember1 apiKeysPutRequestBodyScopesMember1;
        /**
         * Composed type representation for type {@link java.util.List<String>}
         */
        private java.util.List<String> string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiKeysPutRequestBodyScopes}
         */
        @jakarta.annotation.Nonnull
        public static ApiKeysPutRequestBodyScopes createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiKeysPutRequestBodyScopes result = new ApiKeysPutRequestBodyScopes();
            if (parseNode.getCollectionOfPrimitiveValues(String.class) != null) {
                result.setString(parseNode.getCollectionOfPrimitiveValues(String.class));
            } else {
                result.setApiKeysPutRequestBodyScopesMember1(new ApiKeysPutRequestBodyScopesMember1());
            }
            return result;
        }
        /**
         * Gets the ApiKeysPutRequestBody_scopesMember1 property value. Composed type representation for type {@link ApiKeysPutRequestBodyScopesMember1}
         * @return a {@link ApiKeysPutRequestBodyScopesMember1}
         */
        @jakarta.annotation.Nullable
        public ApiKeysPutRequestBodyScopesMember1 getApiKeysPutRequestBodyScopesMember1() {
            return this.apiKeysPutRequestBodyScopesMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiKeysPutRequestBodyScopesMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiKeysPutRequestBodyScopesMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link java.util.List<String>}
         * @return a {@link java.util.List<String>}
         */
        @jakarta.annotation.Nullable
        public java.util.List<String> getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeCollectionOfPrimitiveValues(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getApiKeysPutRequestBodyScopesMember1());
            }
        }
        /**
         * Sets the ApiKeysPutRequestBody_scopesMember1 property value. Composed type representation for type {@link ApiKeysPutRequestBodyScopesMember1}
         * @param value Value to set for the ApiKeysPutRequestBody_scopesMember1 property.
         */
        public void setApiKeysPutRequestBodyScopesMember1(@jakarta.annotation.Nullable final ApiKeysPutRequestBodyScopesMember1 value) {
            this.apiKeysPutRequestBodyScopesMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link java.util.List<String>}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final java.util.List<String> value) {
            this.string = value;
        }
    }
}
