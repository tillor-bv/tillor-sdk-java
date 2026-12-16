package eu.tillor.sdk.generated.orgs.item.invoices.previewbundlelines;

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
public class PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The itemId property
     */
    private String itemId;
    /**
     * The productId property
     */
    private PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductId productId;
    /**
     * The quantity property
     */
    private Double quantity;
    /**
     * The terrainId property
     */
    private PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainId terrainId;
    /**
     * Instantiates a new {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots} and sets the default values.
     */
    public PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots}
     */
    @jakarta.annotation.Nonnull
    public static PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("itemId", (n) -> { this.setItemId(n.getStringValue()); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getObjectValue(PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductId::createFromDiscriminatorValue)); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getDoubleValue()); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getObjectValue(PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the itemId property value. The itemId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getItemId() {
        return this.itemId;
    }
    /**
     * Gets the productId property value. The productId property
     * @return a {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductId}
     */
    @jakarta.annotation.Nullable
    public PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductId getProductId() {
        return this.productId;
    }
    /**
     * Gets the quantity property value. The quantity property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getQuantity() {
        return this.quantity;
    }
    /**
     * Gets the terrainId property value. The terrainId property
     * @return a {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainId}
     */
    @jakarta.annotation.Nullable
    public PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainId getTerrainId() {
        return this.terrainId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("itemId", this.getItemId());
        writer.writeObjectValue("productId", this.getProductId());
        writer.writeDoubleValue("quantity", this.getQuantity());
        writer.writeObjectValue("terrainId", this.getTerrainId());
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
     * Sets the itemId property value. The itemId property
     * @param value Value to set for the itemId property.
     */
    public void setItemId(@jakarta.annotation.Nullable final String value) {
        this.itemId = value;
    }
    /**
     * Sets the productId property value. The productId property
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductId value) {
        this.productId = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Double value) {
        this.quantity = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainId value) {
        this.terrainId = value;
    }
    /**
     * Composed type wrapper for classes {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1}
         */
        private PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1 previewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductId}
         */
        @jakarta.annotation.Nonnull
        public static PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductId result = new PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1(new PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the previewBundleLinesPostRequestBody_existingAnchorSnapshots_productIdMember1 property value. Composed type representation for type {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1}
         * @return a {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1}
         */
        @jakarta.annotation.Nullable
        public PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1 getPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1() {
            return this.previewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1;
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1());
            }
        }
        /**
         * Sets the previewBundleLinesPostRequestBody_existingAnchorSnapshots_productIdMember1 property value. Composed type representation for type {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1}
         * @param value Value to set for the previewBundleLinesPostRequestBody_existingAnchorSnapshots_productIdMember1 property.
         */
        public void setPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1(@jakarta.annotation.Nullable final PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1 value) {
            this.previewBundleLinesPostRequestBodyExistingAnchorSnapshotsProductIdMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1}
         */
        private PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1 previewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainId}
         */
        @jakarta.annotation.Nonnull
        public static PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainId result = new PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1(new PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the previewBundleLinesPostRequestBody_existingAnchorSnapshots_terrainIdMember1 property value. Composed type representation for type {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1}
         * @return a {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1}
         */
        @jakarta.annotation.Nullable
        public PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1 getPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1() {
            return this.previewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1;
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1());
            }
        }
        /**
         * Sets the previewBundleLinesPostRequestBody_existingAnchorSnapshots_terrainIdMember1 property value. Composed type representation for type {@link PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1}
         * @param value Value to set for the previewBundleLinesPostRequestBody_existingAnchorSnapshots_terrainIdMember1 property.
         */
        public void setPreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1(@jakarta.annotation.Nullable final PreviewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1 value) {
            this.previewBundleLinesPostRequestBodyExistingAnchorSnapshotsTerrainIdMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
