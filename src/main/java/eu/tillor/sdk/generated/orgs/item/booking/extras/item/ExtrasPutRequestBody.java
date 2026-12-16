package eu.tillor.sdk.generated.orgs.item.booking.extras.item;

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
public class ExtrasPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The choiceGroup property
     */
    private ExtrasPutRequestBodyChoiceGroup choiceGroup;
    /**
     * The description property
     */
    private ExtrasPutRequestBodyDescription description;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The maxQuantity property
     */
    private Integer maxQuantity;
    /**
     * The name property
     */
    private String name;
    /**
     * The price property
     */
    private Double price;
    /**
     * The sortOrder property
     */
    private Integer sortOrder;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The terrainTypeIds property
     */
    private java.util.List<String> terrainTypeIds;
    /**
     * The unit property
     */
    private ExtrasPutRequestBodyUnit unit;
    /**
     * Instantiates a new {@link ExtrasPutRequestBody} and sets the default values.
     */
    public ExtrasPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setEnabled(true);
        this.setMaxQuantity(1);
        this.setSortOrder(0);
        this.setTaxPercentage(21d);
        this.setUnit(ExtrasPutRequestBodyUnit.forValue("PER_STAY"));
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExtrasPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ExtrasPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExtrasPutRequestBody();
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
     * Gets the choiceGroup property value. The choiceGroup property
     * @return a {@link ExtrasPutRequestBodyChoiceGroup}
     */
    @jakarta.annotation.Nullable
    public ExtrasPutRequestBodyChoiceGroup getChoiceGroup() {
        return this.choiceGroup;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link ExtrasPutRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public ExtrasPutRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * Gets the enabled property value. The enabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("choiceGroup", (n) -> { this.setChoiceGroup(n.getObjectValue(ExtrasPutRequestBodyChoiceGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(ExtrasPutRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("maxQuantity", (n) -> { this.setMaxQuantity(n.getIntegerValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("price", (n) -> { this.setPrice(n.getDoubleValue()); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getIntegerValue()); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("terrainTypeIds", (n) -> { this.setTerrainTypeIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("unit", (n) -> { this.setUnit(n.getEnumValue(ExtrasPutRequestBodyUnit::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the maxQuantity property value. The maxQuantity property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxQuantity() {
        return this.maxQuantity;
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
     * Gets the price property value. The price property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPrice() {
        return this.price;
    }
    /**
     * Gets the sortOrder property value. The sortOrder property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSortOrder() {
        return this.sortOrder;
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
     * Gets the terrainTypeIds property value. The terrainTypeIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getTerrainTypeIds() {
        return this.terrainTypeIds;
    }
    /**
     * Gets the unit property value. The unit property
     * @return a {@link ExtrasPutRequestBodyUnit}
     */
    @jakarta.annotation.Nullable
    public ExtrasPutRequestBodyUnit getUnit() {
        return this.unit;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("choiceGroup", this.getChoiceGroup());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeIntegerValue("maxQuantity", this.getMaxQuantity());
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("price", this.getPrice());
        writer.writeIntegerValue("sortOrder", this.getSortOrder());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeCollectionOfPrimitiveValues("terrainTypeIds", this.getTerrainTypeIds());
        writer.writeEnumValue("unit", this.getUnit());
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
     * Sets the choiceGroup property value. The choiceGroup property
     * @param value Value to set for the choiceGroup property.
     */
    public void setChoiceGroup(@jakarta.annotation.Nullable final ExtrasPutRequestBodyChoiceGroup value) {
        this.choiceGroup = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final ExtrasPutRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the maxQuantity property value. The maxQuantity property
     * @param value Value to set for the maxQuantity property.
     */
    public void setMaxQuantity(@jakarta.annotation.Nullable final Integer value) {
        this.maxQuantity = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the price property value. The price property
     * @param value Value to set for the price property.
     */
    public void setPrice(@jakarta.annotation.Nullable final Double value) {
        this.price = value;
    }
    /**
     * Sets the sortOrder property value. The sortOrder property
     * @param value Value to set for the sortOrder property.
     */
    public void setSortOrder(@jakarta.annotation.Nullable final Integer value) {
        this.sortOrder = value;
    }
    /**
     * Sets the taxPercentage property value. The taxPercentage property
     * @param value Value to set for the taxPercentage property.
     */
    public void setTaxPercentage(@jakarta.annotation.Nullable final Double value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the terrainTypeIds property value. The terrainTypeIds property
     * @param value Value to set for the terrainTypeIds property.
     */
    public void setTerrainTypeIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.terrainTypeIds = value;
    }
    /**
     * Sets the unit property value. The unit property
     * @param value Value to set for the unit property.
     */
    public void setUnit(@jakarta.annotation.Nullable final ExtrasPutRequestBodyUnit value) {
        this.unit = value;
    }
    /**
     * Composed type wrapper for classes {@link ExtrasPutRequestBodyChoiceGroupMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ExtrasPutRequestBodyChoiceGroup implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ExtrasPutRequestBodyChoiceGroupMember1}
         */
        private ExtrasPutRequestBodyChoiceGroupMember1 extrasPutRequestBodyChoiceGroupMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ExtrasPutRequestBodyChoiceGroup}
         */
        @jakarta.annotation.Nonnull
        public static ExtrasPutRequestBodyChoiceGroup createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ExtrasPutRequestBodyChoiceGroup result = new ExtrasPutRequestBodyChoiceGroup();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setExtrasPutRequestBodyChoiceGroupMember1(new ExtrasPutRequestBodyChoiceGroupMember1());
            }
            return result;
        }
        /**
         * Gets the ExtrasPutRequestBody_choiceGroupMember1 property value. Composed type representation for type {@link ExtrasPutRequestBodyChoiceGroupMember1}
         * @return a {@link ExtrasPutRequestBodyChoiceGroupMember1}
         */
        @jakarta.annotation.Nullable
        public ExtrasPutRequestBodyChoiceGroupMember1 getExtrasPutRequestBodyChoiceGroupMember1() {
            return this.extrasPutRequestBodyChoiceGroupMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getExtrasPutRequestBodyChoiceGroupMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getExtrasPutRequestBodyChoiceGroupMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getExtrasPutRequestBodyChoiceGroupMember1());
            }
        }
        /**
         * Sets the ExtrasPutRequestBody_choiceGroupMember1 property value. Composed type representation for type {@link ExtrasPutRequestBodyChoiceGroupMember1}
         * @param value Value to set for the ExtrasPutRequestBody_choiceGroupMember1 property.
         */
        public void setExtrasPutRequestBodyChoiceGroupMember1(@jakarta.annotation.Nullable final ExtrasPutRequestBodyChoiceGroupMember1 value) {
            this.extrasPutRequestBodyChoiceGroupMember1 = value;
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
     * Composed type wrapper for classes {@link ExtrasPutRequestBodyDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ExtrasPutRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ExtrasPutRequestBodyDescriptionMember1}
         */
        private ExtrasPutRequestBodyDescriptionMember1 extrasPutRequestBodyDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ExtrasPutRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static ExtrasPutRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ExtrasPutRequestBodyDescription result = new ExtrasPutRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setExtrasPutRequestBodyDescriptionMember1(new ExtrasPutRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the ExtrasPutRequestBody_descriptionMember1 property value. Composed type representation for type {@link ExtrasPutRequestBodyDescriptionMember1}
         * @return a {@link ExtrasPutRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public ExtrasPutRequestBodyDescriptionMember1 getExtrasPutRequestBodyDescriptionMember1() {
            return this.extrasPutRequestBodyDescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getExtrasPutRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getExtrasPutRequestBodyDescriptionMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getExtrasPutRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the ExtrasPutRequestBody_descriptionMember1 property value. Composed type representation for type {@link ExtrasPutRequestBodyDescriptionMember1}
         * @param value Value to set for the ExtrasPutRequestBody_descriptionMember1 property.
         */
        public void setExtrasPutRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final ExtrasPutRequestBodyDescriptionMember1 value) {
            this.extrasPutRequestBodyDescriptionMember1 = value;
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
