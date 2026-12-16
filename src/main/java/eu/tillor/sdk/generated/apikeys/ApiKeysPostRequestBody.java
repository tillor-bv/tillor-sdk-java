package eu.tillor.sdk.generated.apikeys;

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
public class ApiKeysPostRequestBody implements AdditionalDataHolder, Parsable {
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
    private ApiKeysPostRequestBodyOrganizationIds organizationIds;
    /**
     * The scopes property
     */
    private ApiKeysPostRequestBodyScopes scopes;
    /**
     * Instantiates a new {@link ApiKeysPostRequestBody} and sets the default values.
     */
    public ApiKeysPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiKeysPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ApiKeysPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiKeysPostRequestBody();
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
        deserializerMap.put("organizationIds", (n) -> { this.setOrganizationIds(n.getObjectValue(ApiKeysPostRequestBodyOrganizationIds::createFromDiscriminatorValue)); });
        deserializerMap.put("scopes", (n) -> { this.setScopes(n.getObjectValue(ApiKeysPostRequestBodyScopes::createFromDiscriminatorValue)); });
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
     * @return a {@link ApiKeysPostRequestBodyOrganizationIds}
     */
    @jakarta.annotation.Nullable
    public ApiKeysPostRequestBodyOrganizationIds getOrganizationIds() {
        return this.organizationIds;
    }
    /**
     * Gets the scopes property value. The scopes property
     * @return a {@link ApiKeysPostRequestBodyScopes}
     */
    @jakarta.annotation.Nullable
    public ApiKeysPostRequestBodyScopes getScopes() {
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
    public void setOrganizationIds(@jakarta.annotation.Nullable final ApiKeysPostRequestBodyOrganizationIds value) {
        this.organizationIds = value;
    }
    /**
     * Sets the scopes property value. The scopes property
     * @param value Value to set for the scopes property.
     */
    public void setScopes(@jakarta.annotation.Nullable final ApiKeysPostRequestBodyScopes value) {
        this.scopes = value;
    }
    /**
     * Composed type wrapper for classes {@link ApiKeysPostRequestBodyOrganizationIdsMember1}, {@link java.util.List<String>}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiKeysPostRequestBodyOrganizationIds implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiKeysPostRequestBodyOrganizationIdsMember1}
         */
        private ApiKeysPostRequestBodyOrganizationIdsMember1 apiKeysPostRequestBodyOrganizationIdsMember1;
        /**
         * Composed type representation for type {@link java.util.List<String>}
         */
        private java.util.List<String> string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiKeysPostRequestBodyOrganizationIds}
         */
        @jakarta.annotation.Nonnull
        public static ApiKeysPostRequestBodyOrganizationIds createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiKeysPostRequestBodyOrganizationIds result = new ApiKeysPostRequestBodyOrganizationIds();
            if (parseNode.getCollectionOfPrimitiveValues(String.class) != null) {
                result.setString(parseNode.getCollectionOfPrimitiveValues(String.class));
            } else {
                result.setApiKeysPostRequestBodyOrganizationIdsMember1(new ApiKeysPostRequestBodyOrganizationIdsMember1());
            }
            return result;
        }
        /**
         * Gets the apiKeysPostRequestBody_organizationIdsMember1 property value. Composed type representation for type {@link ApiKeysPostRequestBodyOrganizationIdsMember1}
         * @return a {@link ApiKeysPostRequestBodyOrganizationIdsMember1}
         */
        @jakarta.annotation.Nullable
        public ApiKeysPostRequestBodyOrganizationIdsMember1 getApiKeysPostRequestBodyOrganizationIdsMember1() {
            return this.apiKeysPostRequestBodyOrganizationIdsMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiKeysPostRequestBodyOrganizationIdsMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiKeysPostRequestBodyOrganizationIdsMember1());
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
                writer.writeObjectValue(null, this.getApiKeysPostRequestBodyOrganizationIdsMember1());
            }
        }
        /**
         * Sets the apiKeysPostRequestBody_organizationIdsMember1 property value. Composed type representation for type {@link ApiKeysPostRequestBodyOrganizationIdsMember1}
         * @param value Value to set for the apiKeysPostRequestBody_organizationIdsMember1 property.
         */
        public void setApiKeysPostRequestBodyOrganizationIdsMember1(@jakarta.annotation.Nullable final ApiKeysPostRequestBodyOrganizationIdsMember1 value) {
            this.apiKeysPostRequestBodyOrganizationIdsMember1 = value;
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
     * Composed type wrapper for classes {@link ApiKeysPostRequestBodyScopesMember1}, {@link java.util.List<String>}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiKeysPostRequestBodyScopes implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiKeysPostRequestBodyScopesMember1}
         */
        private ApiKeysPostRequestBodyScopesMember1 apiKeysPostRequestBodyScopesMember1;
        /**
         * Composed type representation for type {@link java.util.List<String>}
         */
        private java.util.List<String> string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiKeysPostRequestBodyScopes}
         */
        @jakarta.annotation.Nonnull
        public static ApiKeysPostRequestBodyScopes createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiKeysPostRequestBodyScopes result = new ApiKeysPostRequestBodyScopes();
            if (parseNode.getCollectionOfPrimitiveValues(String.class) != null) {
                result.setString(parseNode.getCollectionOfPrimitiveValues(String.class));
            } else {
                result.setApiKeysPostRequestBodyScopesMember1(new ApiKeysPostRequestBodyScopesMember1());
            }
            return result;
        }
        /**
         * Gets the apiKeysPostRequestBody_scopesMember1 property value. Composed type representation for type {@link ApiKeysPostRequestBodyScopesMember1}
         * @return a {@link ApiKeysPostRequestBodyScopesMember1}
         */
        @jakarta.annotation.Nullable
        public ApiKeysPostRequestBodyScopesMember1 getApiKeysPostRequestBodyScopesMember1() {
            return this.apiKeysPostRequestBodyScopesMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiKeysPostRequestBodyScopesMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiKeysPostRequestBodyScopesMember1());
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
                writer.writeObjectValue(null, this.getApiKeysPostRequestBodyScopesMember1());
            }
        }
        /**
         * Sets the apiKeysPostRequestBody_scopesMember1 property value. Composed type representation for type {@link ApiKeysPostRequestBodyScopesMember1}
         * @param value Value to set for the apiKeysPostRequestBody_scopesMember1 property.
         */
        public void setApiKeysPostRequestBodyScopesMember1(@jakarta.annotation.Nullable final ApiKeysPostRequestBodyScopesMember1 value) {
            this.apiKeysPostRequestBodyScopesMember1 = value;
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
