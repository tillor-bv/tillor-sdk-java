package eu.tillor.sdk.generated.oauthclients.item;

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
public class WithClientPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The clientName property
     */
    private String clientName;
    /**
     * The redirectUris property
     */
    private java.util.List<String> redirectUris;
    /**
     * The restriction property
     */
    private WithClientPutRequestBodyRestriction restriction;
    /**
     * Instantiates a new {@link WithClientPutRequestBody} and sets the default values.
     */
    public WithClientPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithClientPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static WithClientPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithClientPutRequestBody();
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
     * Gets the clientName property value. The clientName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getClientName() {
        return this.clientName;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("clientName", (n) -> { this.setClientName(n.getStringValue()); });
        deserializerMap.put("redirectUris", (n) -> { this.setRedirectUris(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("restriction", (n) -> { this.setRestriction(n.getObjectValue(WithClientPutRequestBodyRestriction::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the redirectUris property value. The redirectUris property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getRedirectUris() {
        return this.redirectUris;
    }
    /**
     * Gets the restriction property value. The restriction property
     * @return a {@link WithClientPutRequestBodyRestriction}
     */
    @jakarta.annotation.Nullable
    public WithClientPutRequestBodyRestriction getRestriction() {
        return this.restriction;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("clientName", this.getClientName());
        writer.writeCollectionOfPrimitiveValues("redirectUris", this.getRedirectUris());
        writer.writeObjectValue("restriction", this.getRestriction());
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
     * Sets the clientName property value. The clientName property
     * @param value Value to set for the clientName property.
     */
    public void setClientName(@jakarta.annotation.Nullable final String value) {
        this.clientName = value;
    }
    /**
     * Sets the redirectUris property value. The redirectUris property
     * @param value Value to set for the redirectUris property.
     */
    public void setRedirectUris(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.redirectUris = value;
    }
    /**
     * Sets the restriction property value. The restriction property
     * @param value Value to set for the restriction property.
     */
    public void setRestriction(@jakarta.annotation.Nullable final WithClientPutRequestBodyRestriction value) {
        this.restriction = value;
    }
    /**
     * Composed type wrapper for classes {@link WithClientPutRequestBodyRestrictionMember1}, {@link WithClientPutRequestBodyRestrictionMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class WithClientPutRequestBodyRestriction implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link WithClientPutRequestBodyRestrictionMember1}
         */
        private WithClientPutRequestBodyRestrictionMember1 withClientPutRequestBodyRestrictionMember1;
        /**
         * Composed type representation for type {@link WithClientPutRequestBodyRestrictionMember2}
         */
        private WithClientPutRequestBodyRestrictionMember2 withClientPutRequestBodyRestrictionMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link WithClientPutRequestBodyRestriction}
         */
        @jakarta.annotation.Nonnull
        public static WithClientPutRequestBodyRestriction createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final WithClientPutRequestBodyRestriction result = new WithClientPutRequestBodyRestriction();
            result.setWithClientPutRequestBodyRestrictionMember1(new WithClientPutRequestBodyRestrictionMember1());
            result.setWithClientPutRequestBodyRestrictionMember2(new WithClientPutRequestBodyRestrictionMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getWithClientPutRequestBodyRestrictionMember1() != null || this.getWithClientPutRequestBodyRestrictionMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getWithClientPutRequestBodyRestrictionMember1(), this.getWithClientPutRequestBodyRestrictionMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the WithClientPutRequestBody_restrictionMember1 property value. Composed type representation for type {@link WithClientPutRequestBodyRestrictionMember1}
         * @return a {@link WithClientPutRequestBodyRestrictionMember1}
         */
        @jakarta.annotation.Nullable
        public WithClientPutRequestBodyRestrictionMember1 getWithClientPutRequestBodyRestrictionMember1() {
            return this.withClientPutRequestBodyRestrictionMember1;
        }
        /**
         * Gets the WithClientPutRequestBody_restrictionMember2 property value. Composed type representation for type {@link WithClientPutRequestBodyRestrictionMember2}
         * @return a {@link WithClientPutRequestBodyRestrictionMember2}
         */
        @jakarta.annotation.Nullable
        public WithClientPutRequestBodyRestrictionMember2 getWithClientPutRequestBodyRestrictionMember2() {
            return this.withClientPutRequestBodyRestrictionMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getWithClientPutRequestBodyRestrictionMember1(), this.getWithClientPutRequestBodyRestrictionMember2());
        }
        /**
         * Sets the WithClientPutRequestBody_restrictionMember1 property value. Composed type representation for type {@link WithClientPutRequestBodyRestrictionMember1}
         * @param value Value to set for the WithClientPutRequestBody_restrictionMember1 property.
         */
        public void setWithClientPutRequestBodyRestrictionMember1(@jakarta.annotation.Nullable final WithClientPutRequestBodyRestrictionMember1 value) {
            this.withClientPutRequestBodyRestrictionMember1 = value;
        }
        /**
         * Sets the WithClientPutRequestBody_restrictionMember2 property value. Composed type representation for type {@link WithClientPutRequestBodyRestrictionMember2}
         * @param value Value to set for the WithClientPutRequestBody_restrictionMember2 property.
         */
        public void setWithClientPutRequestBodyRestrictionMember2(@jakarta.annotation.Nullable final WithClientPutRequestBodyRestrictionMember2 value) {
            this.withClientPutRequestBodyRestrictionMember2 = value;
        }
    }
}
