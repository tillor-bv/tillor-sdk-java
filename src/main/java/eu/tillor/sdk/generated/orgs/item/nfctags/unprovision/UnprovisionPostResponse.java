package eu.tillor.sdk.generated.orgs.item.nfctags.unprovision;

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
public class UnprovisionPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The alreadyUnprovisioned property
     */
    private Boolean alreadyUnprovisioned;
    /**
     * The tagId property
     */
    private UnprovisionPostResponseTagId tagId;
    /**
     * Instantiates a new {@link UnprovisionPostResponse} and sets the default values.
     */
    public UnprovisionPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UnprovisionPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static UnprovisionPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UnprovisionPostResponse();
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
     * Gets the alreadyUnprovisioned property value. The alreadyUnprovisioned property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAlreadyUnprovisioned() {
        return this.alreadyUnprovisioned;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("alreadyUnprovisioned", (n) -> { this.setAlreadyUnprovisioned(n.getBooleanValue()); });
        deserializerMap.put("tagId", (n) -> { this.setTagId(n.getObjectValue(UnprovisionPostResponseTagId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the tagId property value. The tagId property
     * @return a {@link UnprovisionPostResponseTagId}
     */
    @jakarta.annotation.Nullable
    public UnprovisionPostResponseTagId getTagId() {
        return this.tagId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("alreadyUnprovisioned", this.getAlreadyUnprovisioned());
        writer.writeObjectValue("tagId", this.getTagId());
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
     * Sets the alreadyUnprovisioned property value. The alreadyUnprovisioned property
     * @param value Value to set for the alreadyUnprovisioned property.
     */
    public void setAlreadyUnprovisioned(@jakarta.annotation.Nullable final Boolean value) {
        this.alreadyUnprovisioned = value;
    }
    /**
     * Sets the tagId property value. The tagId property
     * @param value Value to set for the tagId property.
     */
    public void setTagId(@jakarta.annotation.Nullable final UnprovisionPostResponseTagId value) {
        this.tagId = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UnprovisionPostResponseTagIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UnprovisionPostResponseTagId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UnprovisionPostResponseTagIdMember1}
         */
        private UnprovisionPostResponseTagIdMember1 unprovisionPostResponseTagIdMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UnprovisionPostResponseTagId}
         */
        @jakarta.annotation.Nonnull
        public static UnprovisionPostResponseTagId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UnprovisionPostResponseTagId result = new UnprovisionPostResponseTagId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUnprovisionPostResponseTagIdMember1(new UnprovisionPostResponseTagIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUnprovisionPostResponseTagIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUnprovisionPostResponseTagIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the unprovisionPostResponse_tagIdMember1 property value. Composed type representation for type {@link UnprovisionPostResponseTagIdMember1}
         * @return a {@link UnprovisionPostResponseTagIdMember1}
         */
        @jakarta.annotation.Nullable
        public UnprovisionPostResponseTagIdMember1 getUnprovisionPostResponseTagIdMember1() {
            return this.unprovisionPostResponseTagIdMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getUnprovisionPostResponseTagIdMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the unprovisionPostResponse_tagIdMember1 property value. Composed type representation for type {@link UnprovisionPostResponseTagIdMember1}
         * @param value Value to set for the unprovisionPostResponse_tagIdMember1 property.
         */
        public void setUnprovisionPostResponseTagIdMember1(@jakarta.annotation.Nullable final UnprovisionPostResponseTagIdMember1 value) {
            this.unprovisionPostResponseTagIdMember1 = value;
        }
    }
}
