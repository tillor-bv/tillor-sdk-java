package eu.tillor.sdk.generated.orgs.item.invoices.item;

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
public class PutRequestBodyItems implements AdditionalDataHolder, Parsable {
    /**
     * The actions property
     */
    private java.util.List<PutRequestBodyItemsActions> actions;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountPerUnitWithTax property
     */
    private Double amountPerUnitWithTax;
    /**
     * The description property
     */
    private PutRequestBodyItemsDescription description;
    /**
     * The fieldKey property
     */
    private String fieldKey;
    /**
     * The id property
     */
    private PutRequestBodyItemsId id;
    /**
     * The parentItemId property
     */
    private PutRequestBodyItemsParentItemId parentItemId;
    /**
     * The parentItemListIndex property
     */
    private PutRequestBodyItemsParentItemListIndex parentItemListIndex;
    /**
     * The productId property
     */
    private String productId;
    /**
     * The quantity property
     */
    private Double quantity;
    /**
     * The style property
     */
    private PutRequestBodyItemsStyle style;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The taxRegime property
     */
    private PutRequestBodyItemsTaxRegime taxRegime;
    /**
     * Instantiates a new {@link PutRequestBodyItems} and sets the default values.
     */
    public PutRequestBodyItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PutRequestBodyItems}
     */
    @jakarta.annotation.Nonnull
    public static PutRequestBodyItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PutRequestBodyItems();
    }
    /**
     * Gets the actions property value. The actions property
     * @return a {@link java.util.List<PutRequestBodyItemsActions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PutRequestBodyItemsActions> getActions() {
        return this.actions;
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
     * Gets the amountPerUnitWithTax property value. The amountPerUnitWithTax property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountPerUnitWithTax() {
        return this.amountPerUnitWithTax;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link PutRequestBodyItemsDescription}
     */
    @jakarta.annotation.Nullable
    public PutRequestBodyItemsDescription getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("actions", (n) -> { this.setActions(n.getCollectionOfObjectValues(PutRequestBodyItemsActions::createFromDiscriminatorValue)); });
        deserializerMap.put("amountPerUnitWithTax", (n) -> { this.setAmountPerUnitWithTax(n.getDoubleValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(PutRequestBodyItemsDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("fieldKey", (n) -> { this.setFieldKey(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getObjectValue(PutRequestBodyItemsId::createFromDiscriminatorValue)); });
        deserializerMap.put("parentItemId", (n) -> { this.setParentItemId(n.getObjectValue(PutRequestBodyItemsParentItemId::createFromDiscriminatorValue)); });
        deserializerMap.put("parentItemListIndex", (n) -> { this.setParentItemListIndex(n.getObjectValue(PutRequestBodyItemsParentItemListIndex::createFromDiscriminatorValue)); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getDoubleValue()); });
        deserializerMap.put("style", (n) -> { this.setStyle(n.getEnumValue(PutRequestBodyItemsStyle::forValue)); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("taxRegime", (n) -> { this.setTaxRegime(n.getEnumValue(PutRequestBodyItemsTaxRegime::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fieldKey property value. The fieldKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFieldKey() {
        return this.fieldKey;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link PutRequestBodyItemsId}
     */
    @jakarta.annotation.Nullable
    public PutRequestBodyItemsId getId() {
        return this.id;
    }
    /**
     * Gets the parentItemId property value. The parentItemId property
     * @return a {@link PutRequestBodyItemsParentItemId}
     */
    @jakarta.annotation.Nullable
    public PutRequestBodyItemsParentItemId getParentItemId() {
        return this.parentItemId;
    }
    /**
     * Gets the parentItemListIndex property value. The parentItemListIndex property
     * @return a {@link PutRequestBodyItemsParentItemListIndex}
     */
    @jakarta.annotation.Nullable
    public PutRequestBodyItemsParentItemListIndex getParentItemListIndex() {
        return this.parentItemListIndex;
    }
    /**
     * Gets the productId property value. The productId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProductId() {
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
     * Gets the style property value. The style property
     * @return a {@link PutRequestBodyItemsStyle}
     */
    @jakarta.annotation.Nullable
    public PutRequestBodyItemsStyle getStyle() {
        return this.style;
    }
    /**
     * Gets the taxPercentage property value. The taxPercentage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTaxPercentage() {
        return this.taxPercentage;
    }
    /**
     * Gets the taxRegime property value. The taxRegime property
     * @return a {@link PutRequestBodyItemsTaxRegime}
     */
    @jakarta.annotation.Nullable
    public PutRequestBodyItemsTaxRegime getTaxRegime() {
        return this.taxRegime;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("actions", this.getActions());
        writer.writeDoubleValue("amountPerUnitWithTax", this.getAmountPerUnitWithTax());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeStringValue("fieldKey", this.getFieldKey());
        writer.writeObjectValue("id", this.getId());
        writer.writeObjectValue("parentItemId", this.getParentItemId());
        writer.writeObjectValue("parentItemListIndex", this.getParentItemListIndex());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeDoubleValue("quantity", this.getQuantity());
        writer.writeEnumValue("style", this.getStyle());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeEnumValue("taxRegime", this.getTaxRegime());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actions property value. The actions property
     * @param value Value to set for the actions property.
     */
    public void setActions(@jakarta.annotation.Nullable final java.util.List<PutRequestBodyItemsActions> value) {
        this.actions = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the amountPerUnitWithTax property value. The amountPerUnitWithTax property
     * @param value Value to set for the amountPerUnitWithTax property.
     */
    public void setAmountPerUnitWithTax(@jakarta.annotation.Nullable final Double value) {
        this.amountPerUnitWithTax = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final PutRequestBodyItemsDescription value) {
        this.description = value;
    }
    /**
     * Sets the fieldKey property value. The fieldKey property
     * @param value Value to set for the fieldKey property.
     */
    public void setFieldKey(@jakarta.annotation.Nullable final String value) {
        this.fieldKey = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final PutRequestBodyItemsId value) {
        this.id = value;
    }
    /**
     * Sets the parentItemId property value. The parentItemId property
     * @param value Value to set for the parentItemId property.
     */
    public void setParentItemId(@jakarta.annotation.Nullable final PutRequestBodyItemsParentItemId value) {
        this.parentItemId = value;
    }
    /**
     * Sets the parentItemListIndex property value. The parentItemListIndex property
     * @param value Value to set for the parentItemListIndex property.
     */
    public void setParentItemListIndex(@jakarta.annotation.Nullable final PutRequestBodyItemsParentItemListIndex value) {
        this.parentItemListIndex = value;
    }
    /**
     * Sets the productId property value. The productId property
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final String value) {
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
     * Sets the style property value. The style property
     * @param value Value to set for the style property.
     */
    public void setStyle(@jakarta.annotation.Nullable final PutRequestBodyItemsStyle value) {
        this.style = value;
    }
    /**
     * Sets the taxPercentage property value. The taxPercentage property
     * @param value Value to set for the taxPercentage property.
     */
    public void setTaxPercentage(@jakarta.annotation.Nullable final Double value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the taxRegime property value. The taxRegime property
     * @param value Value to set for the taxRegime property.
     */
    public void setTaxRegime(@jakarta.annotation.Nullable final PutRequestBodyItemsTaxRegime value) {
        this.taxRegime = value;
    }
    /**
     * Composed type wrapper for classes {@link PutRequestBodyItemsDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PutRequestBodyItemsDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PutRequestBodyItemsDescriptionMember1}
         */
        private PutRequestBodyItemsDescriptionMember1 putRequestBodyItemsDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PutRequestBodyItemsDescription}
         */
        @jakarta.annotation.Nonnull
        public static PutRequestBodyItemsDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PutRequestBodyItemsDescription result = new PutRequestBodyItemsDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPutRequestBodyItemsDescriptionMember1(new PutRequestBodyItemsDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPutRequestBodyItemsDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPutRequestBodyItemsDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PutRequestBody_items_descriptionMember1 property value. Composed type representation for type {@link PutRequestBodyItemsDescriptionMember1}
         * @return a {@link PutRequestBodyItemsDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public PutRequestBodyItemsDescriptionMember1 getPutRequestBodyItemsDescriptionMember1() {
            return this.putRequestBodyItemsDescriptionMember1;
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
                writer.writeObjectValue(null, this.getPutRequestBodyItemsDescriptionMember1());
            }
        }
        /**
         * Sets the PutRequestBody_items_descriptionMember1 property value. Composed type representation for type {@link PutRequestBodyItemsDescriptionMember1}
         * @param value Value to set for the PutRequestBody_items_descriptionMember1 property.
         */
        public void setPutRequestBodyItemsDescriptionMember1(@jakarta.annotation.Nullable final PutRequestBodyItemsDescriptionMember1 value) {
            this.putRequestBodyItemsDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link PutRequestBodyItemsIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PutRequestBodyItemsId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PutRequestBodyItemsIdMember1}
         */
        private PutRequestBodyItemsIdMember1 putRequestBodyItemsIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PutRequestBodyItemsId}
         */
        @jakarta.annotation.Nonnull
        public static PutRequestBodyItemsId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PutRequestBodyItemsId result = new PutRequestBodyItemsId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPutRequestBodyItemsIdMember1(new PutRequestBodyItemsIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPutRequestBodyItemsIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPutRequestBodyItemsIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PutRequestBody_items_idMember1 property value. Composed type representation for type {@link PutRequestBodyItemsIdMember1}
         * @return a {@link PutRequestBodyItemsIdMember1}
         */
        @jakarta.annotation.Nullable
        public PutRequestBodyItemsIdMember1 getPutRequestBodyItemsIdMember1() {
            return this.putRequestBodyItemsIdMember1;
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
                writer.writeObjectValue(null, this.getPutRequestBodyItemsIdMember1());
            }
        }
        /**
         * Sets the PutRequestBody_items_idMember1 property value. Composed type representation for type {@link PutRequestBodyItemsIdMember1}
         * @param value Value to set for the PutRequestBody_items_idMember1 property.
         */
        public void setPutRequestBodyItemsIdMember1(@jakarta.annotation.Nullable final PutRequestBodyItemsIdMember1 value) {
            this.putRequestBodyItemsIdMember1 = value;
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
     * Composed type wrapper for classes {@link PutRequestBodyItemsParentItemIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PutRequestBodyItemsParentItemId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PutRequestBodyItemsParentItemIdMember1}
         */
        private PutRequestBodyItemsParentItemIdMember1 putRequestBodyItemsParentItemIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PutRequestBodyItemsParentItemId}
         */
        @jakarta.annotation.Nonnull
        public static PutRequestBodyItemsParentItemId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PutRequestBodyItemsParentItemId result = new PutRequestBodyItemsParentItemId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPutRequestBodyItemsParentItemIdMember1(new PutRequestBodyItemsParentItemIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPutRequestBodyItemsParentItemIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPutRequestBodyItemsParentItemIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PutRequestBody_items_parentItemIdMember1 property value. Composed type representation for type {@link PutRequestBodyItemsParentItemIdMember1}
         * @return a {@link PutRequestBodyItemsParentItemIdMember1}
         */
        @jakarta.annotation.Nullable
        public PutRequestBodyItemsParentItemIdMember1 getPutRequestBodyItemsParentItemIdMember1() {
            return this.putRequestBodyItemsParentItemIdMember1;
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
                writer.writeObjectValue(null, this.getPutRequestBodyItemsParentItemIdMember1());
            }
        }
        /**
         * Sets the PutRequestBody_items_parentItemIdMember1 property value. Composed type representation for type {@link PutRequestBodyItemsParentItemIdMember1}
         * @param value Value to set for the PutRequestBody_items_parentItemIdMember1 property.
         */
        public void setPutRequestBodyItemsParentItemIdMember1(@jakarta.annotation.Nullable final PutRequestBodyItemsParentItemIdMember1 value) {
            this.putRequestBodyItemsParentItemIdMember1 = value;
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
     * Composed type wrapper for classes {@link Integer}, {@link PutRequestBodyItemsParentItemListIndexMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PutRequestBodyItemsParentItemListIndex implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link PutRequestBodyItemsParentItemListIndexMember1}
         */
        private PutRequestBodyItemsParentItemListIndexMember1 putRequestBodyItemsParentItemListIndexMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PutRequestBodyItemsParentItemListIndex}
         */
        @jakarta.annotation.Nonnull
        public static PutRequestBodyItemsParentItemListIndex createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PutRequestBodyItemsParentItemListIndex result = new PutRequestBodyItemsParentItemListIndex();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setPutRequestBodyItemsParentItemListIndexMember1(new PutRequestBodyItemsParentItemListIndexMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPutRequestBodyItemsParentItemListIndexMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPutRequestBodyItemsParentItemListIndexMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.integer;
        }
        /**
         * Gets the PutRequestBody_items_parentItemListIndexMember1 property value. Composed type representation for type {@link PutRequestBodyItemsParentItemListIndexMember1}
         * @return a {@link PutRequestBodyItemsParentItemListIndexMember1}
         */
        @jakarta.annotation.Nullable
        public PutRequestBodyItemsParentItemListIndexMember1 getPutRequestBodyItemsParentItemListIndexMember1() {
            return this.putRequestBodyItemsParentItemListIndexMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getPutRequestBodyItemsParentItemListIndexMember1());
            }
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
        /**
         * Sets the PutRequestBody_items_parentItemListIndexMember1 property value. Composed type representation for type {@link PutRequestBodyItemsParentItemListIndexMember1}
         * @param value Value to set for the PutRequestBody_items_parentItemListIndexMember1 property.
         */
        public void setPutRequestBodyItemsParentItemListIndexMember1(@jakarta.annotation.Nullable final PutRequestBodyItemsParentItemListIndexMember1 value) {
            this.putRequestBodyItemsParentItemListIndexMember1 = value;
        }
    }
}
