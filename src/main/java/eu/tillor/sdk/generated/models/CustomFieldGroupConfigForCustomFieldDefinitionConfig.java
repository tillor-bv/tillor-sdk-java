package eu.tillor.sdk.generated.models;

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
public class CustomFieldGroupConfigForCustomFieldDefinitionConfig implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The columns property
     */
    private Double columns;
    /**
     * The display property
     */
    private CustomFieldGroupConfigForCustomFieldDefinitionConfigDisplay display;
    /**
     * The fields property
     */
    private java.util.List<CustomFieldGroupConfigForCustomFieldDefinitionConfigFields> fields;
    /**
     * The overflow property
     */
    private CustomFieldGroupConfigForCustomFieldDefinitionConfigOverflow overflow;
    /**
     * The separator property
     */
    private Boolean separator;
    /**
     * The showTitle property
     */
    private Boolean showTitle;
    /**
     * Instantiates a new {@link CustomFieldGroupConfigForCustomFieldDefinitionConfig} and sets the default values.
     */
    public CustomFieldGroupConfigForCustomFieldDefinitionConfig() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldGroupConfigForCustomFieldDefinitionConfig}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldGroupConfigForCustomFieldDefinitionConfig createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldGroupConfigForCustomFieldDefinitionConfig();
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
     * Gets the columns property value. The columns property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getColumns() {
        return this.columns;
    }
    /**
     * Gets the display property value. The display property
     * @return a {@link CustomFieldGroupConfigForCustomFieldDefinitionConfigDisplay}
     */
    @jakarta.annotation.Nullable
    public CustomFieldGroupConfigForCustomFieldDefinitionConfigDisplay getDisplay() {
        return this.display;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("columns", (n) -> { this.setColumns(n.getDoubleValue()); });
        deserializerMap.put("display", (n) -> { this.setDisplay(n.getEnumValue(CustomFieldGroupConfigForCustomFieldDefinitionConfigDisplay::forValue)); });
        deserializerMap.put("fields", (n) -> { this.setFields(n.getCollectionOfObjectValues(CustomFieldGroupConfigForCustomFieldDefinitionConfigFields::createFromDiscriminatorValue)); });
        deserializerMap.put("overflow", (n) -> { this.setOverflow(n.getEnumValue(CustomFieldGroupConfigForCustomFieldDefinitionConfigOverflow::forValue)); });
        deserializerMap.put("separator", (n) -> { this.setSeparator(n.getBooleanValue()); });
        deserializerMap.put("showTitle", (n) -> { this.setShowTitle(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fields property value. The fields property
     * @return a {@link java.util.List<CustomFieldGroupConfigForCustomFieldDefinitionConfigFields>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomFieldGroupConfigForCustomFieldDefinitionConfigFields> getFields() {
        return this.fields;
    }
    /**
     * Gets the overflow property value. The overflow property
     * @return a {@link CustomFieldGroupConfigForCustomFieldDefinitionConfigOverflow}
     */
    @jakarta.annotation.Nullable
    public CustomFieldGroupConfigForCustomFieldDefinitionConfigOverflow getOverflow() {
        return this.overflow;
    }
    /**
     * Gets the separator property value. The separator property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSeparator() {
        return this.separator;
    }
    /**
     * Gets the showTitle property value. The showTitle property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowTitle() {
        return this.showTitle;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("columns", this.getColumns());
        writer.writeEnumValue("display", this.getDisplay());
        writer.writeCollectionOfObjectValues("fields", this.getFields());
        writer.writeEnumValue("overflow", this.getOverflow());
        writer.writeBooleanValue("separator", this.getSeparator());
        writer.writeBooleanValue("showTitle", this.getShowTitle());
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
     * Sets the columns property value. The columns property
     * @param value Value to set for the columns property.
     */
    public void setColumns(@jakarta.annotation.Nullable final Double value) {
        this.columns = value;
    }
    /**
     * Sets the display property value. The display property
     * @param value Value to set for the display property.
     */
    public void setDisplay(@jakarta.annotation.Nullable final CustomFieldGroupConfigForCustomFieldDefinitionConfigDisplay value) {
        this.display = value;
    }
    /**
     * Sets the fields property value. The fields property
     * @param value Value to set for the fields property.
     */
    public void setFields(@jakarta.annotation.Nullable final java.util.List<CustomFieldGroupConfigForCustomFieldDefinitionConfigFields> value) {
        this.fields = value;
    }
    /**
     * Sets the overflow property value. The overflow property
     * @param value Value to set for the overflow property.
     */
    public void setOverflow(@jakarta.annotation.Nullable final CustomFieldGroupConfigForCustomFieldDefinitionConfigOverflow value) {
        this.overflow = value;
    }
    /**
     * Sets the separator property value. The separator property
     * @param value Value to set for the separator property.
     */
    public void setSeparator(@jakarta.annotation.Nullable final Boolean value) {
        this.separator = value;
    }
    /**
     * Sets the showTitle property value. The showTitle property
     * @param value Value to set for the showTitle property.
     */
    public void setShowTitle(@jakarta.annotation.Nullable final Boolean value) {
        this.showTitle = value;
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsBoolean}, {@link CustomFieldDefinitionConfigFieldsCurrency}, {@link CustomFieldDefinitionConfigFieldsDate}, {@link CustomFieldDefinitionConfigFieldsFile}, {@link CustomFieldDefinitionConfigFieldsGroup}, {@link CustomFieldDefinitionConfigFieldsJson}, {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields}, {@link CustomFieldDefinitionConfigFieldsLongText}, {@link CustomFieldDefinitionConfigFieldsMultiSelect}, {@link CustomFieldDefinitionConfigFieldsNumber}, {@link CustomFieldDefinitionConfigFieldsReference}, {@link CustomFieldDefinitionConfigFieldsSelect}, {@link CustomFieldDefinitionConfigFieldsText}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldGroupConfigForCustomFieldDefinitionConfigFields implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsBoolean}
         */
        private CustomFieldDefinitionConfigFieldsBoolean customFieldDefinitionConfigFieldsBoolean;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsCurrency}
         */
        private CustomFieldDefinitionConfigFieldsCurrency customFieldDefinitionConfigFieldsCurrency;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsDate}
         */
        private CustomFieldDefinitionConfigFieldsDate customFieldDefinitionConfigFieldsDate;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsFile}
         */
        private CustomFieldDefinitionConfigFieldsFile customFieldDefinitionConfigFieldsFile;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroup}
         */
        private CustomFieldDefinitionConfigFieldsGroup customFieldDefinitionConfigFieldsGroup;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJson}
         */
        private CustomFieldDefinitionConfigFieldsJson customFieldDefinitionConfigFieldsJson;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields}
         */
        private CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsLongText}
         */
        private CustomFieldDefinitionConfigFieldsLongText customFieldDefinitionConfigFieldsLongText;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelect}
         */
        private CustomFieldDefinitionConfigFieldsMultiSelect customFieldDefinitionConfigFieldsMultiSelect;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsNumber}
         */
        private CustomFieldDefinitionConfigFieldsNumber customFieldDefinitionConfigFieldsNumber;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsReference}
         */
        private CustomFieldDefinitionConfigFieldsReference customFieldDefinitionConfigFieldsReference;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelect}
         */
        private CustomFieldDefinitionConfigFieldsSelect customFieldDefinitionConfigFieldsSelect;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsText}
         */
        private CustomFieldDefinitionConfigFieldsText customFieldDefinitionConfigFieldsText;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldGroupConfigForCustomFieldDefinitionConfigFields}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldGroupConfigForCustomFieldDefinitionConfigFields createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldGroupConfigForCustomFieldDefinitionConfigFields result = new CustomFieldGroupConfigForCustomFieldDefinitionConfigFields();
            result.setCustomFieldDefinitionConfigFieldsBoolean(new CustomFieldDefinitionConfigFieldsBoolean());
            result.setCustomFieldDefinitionConfigFieldsCurrency(new CustomFieldDefinitionConfigFieldsCurrency());
            result.setCustomFieldDefinitionConfigFieldsDate(new CustomFieldDefinitionConfigFieldsDate());
            result.setCustomFieldDefinitionConfigFieldsFile(new CustomFieldDefinitionConfigFieldsFile());
            result.setCustomFieldDefinitionConfigFieldsGroup(new CustomFieldDefinitionConfigFieldsGroup());
            result.setCustomFieldDefinitionConfigFieldsJson(new CustomFieldDefinitionConfigFieldsJson());
            result.setCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields(new CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields());
            result.setCustomFieldDefinitionConfigFieldsLongText(new CustomFieldDefinitionConfigFieldsLongText());
            result.setCustomFieldDefinitionConfigFieldsMultiSelect(new CustomFieldDefinitionConfigFieldsMultiSelect());
            result.setCustomFieldDefinitionConfigFieldsNumber(new CustomFieldDefinitionConfigFieldsNumber());
            result.setCustomFieldDefinitionConfigFieldsReference(new CustomFieldDefinitionConfigFieldsReference());
            result.setCustomFieldDefinitionConfigFieldsSelect(new CustomFieldDefinitionConfigFieldsSelect());
            result.setCustomFieldDefinitionConfigFieldsText(new CustomFieldDefinitionConfigFieldsText());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsBoolean property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsBoolean}
         * @return a {@link CustomFieldDefinitionConfigFieldsBoolean}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsBoolean getCustomFieldDefinitionConfigFieldsBoolean() {
            return this.customFieldDefinitionConfigFieldsBoolean;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsCurrency property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsCurrency}
         * @return a {@link CustomFieldDefinitionConfigFieldsCurrency}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsCurrency getCustomFieldDefinitionConfigFieldsCurrency() {
            return this.customFieldDefinitionConfigFieldsCurrency;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsDate property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsDate}
         * @return a {@link CustomFieldDefinitionConfigFieldsDate}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsDate getCustomFieldDefinitionConfigFieldsDate() {
            return this.customFieldDefinitionConfigFieldsDate;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsFile property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsFile}
         * @return a {@link CustomFieldDefinitionConfigFieldsFile}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsFile getCustomFieldDefinitionConfigFieldsFile() {
            return this.customFieldDefinitionConfigFieldsFile;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsGroup property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroup}
         * @return a {@link CustomFieldDefinitionConfigFieldsGroup}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsGroup getCustomFieldDefinitionConfigFieldsGroup() {
            return this.customFieldDefinitionConfigFieldsGroup;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsJson property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJson}
         * @return a {@link CustomFieldDefinitionConfigFieldsJson}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsJson getCustomFieldDefinitionConfigFieldsJson() {
            return this.customFieldDefinitionConfigFieldsJson;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields}
         * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields() {
            return this.customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsLongText property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsLongText}
         * @return a {@link CustomFieldDefinitionConfigFieldsLongText}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsLongText getCustomFieldDefinitionConfigFieldsLongText() {
            return this.customFieldDefinitionConfigFieldsLongText;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsMultiSelect property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelect}
         * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelect}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsMultiSelect getCustomFieldDefinitionConfigFieldsMultiSelect() {
            return this.customFieldDefinitionConfigFieldsMultiSelect;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsNumber property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsNumber}
         * @return a {@link CustomFieldDefinitionConfigFieldsNumber}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsNumber getCustomFieldDefinitionConfigFieldsNumber() {
            return this.customFieldDefinitionConfigFieldsNumber;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsReference property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsReference}
         * @return a {@link CustomFieldDefinitionConfigFieldsReference}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsReference getCustomFieldDefinitionConfigFieldsReference() {
            return this.customFieldDefinitionConfigFieldsReference;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsSelect property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelect}
         * @return a {@link CustomFieldDefinitionConfigFieldsSelect}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsSelect getCustomFieldDefinitionConfigFieldsSelect() {
            return this.customFieldDefinitionConfigFieldsSelect;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsText property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsText}
         * @return a {@link CustomFieldDefinitionConfigFieldsText}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsText getCustomFieldDefinitionConfigFieldsText() {
            return this.customFieldDefinitionConfigFieldsText;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionConfigFieldsBoolean() != null || this.getCustomFieldDefinitionConfigFieldsCurrency() != null || this.getCustomFieldDefinitionConfigFieldsDate() != null || this.getCustomFieldDefinitionConfigFieldsFile() != null || this.getCustomFieldDefinitionConfigFieldsGroup() != null || this.getCustomFieldDefinitionConfigFieldsJson() != null || this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields() != null || this.getCustomFieldDefinitionConfigFieldsLongText() != null || this.getCustomFieldDefinitionConfigFieldsMultiSelect() != null || this.getCustomFieldDefinitionConfigFieldsNumber() != null || this.getCustomFieldDefinitionConfigFieldsReference() != null || this.getCustomFieldDefinitionConfigFieldsSelect() != null || this.getCustomFieldDefinitionConfigFieldsText() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsBoolean(), this.getCustomFieldDefinitionConfigFieldsCurrency(), this.getCustomFieldDefinitionConfigFieldsDate(), this.getCustomFieldDefinitionConfigFieldsFile(), this.getCustomFieldDefinitionConfigFieldsGroup(), this.getCustomFieldDefinitionConfigFieldsJson(), this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields(), this.getCustomFieldDefinitionConfigFieldsLongText(), this.getCustomFieldDefinitionConfigFieldsMultiSelect(), this.getCustomFieldDefinitionConfigFieldsNumber(), this.getCustomFieldDefinitionConfigFieldsReference(), this.getCustomFieldDefinitionConfigFieldsSelect(), this.getCustomFieldDefinitionConfigFieldsText());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsBoolean(), this.getCustomFieldDefinitionConfigFieldsCurrency(), this.getCustomFieldDefinitionConfigFieldsDate(), this.getCustomFieldDefinitionConfigFieldsFile(), this.getCustomFieldDefinitionConfigFieldsGroup(), this.getCustomFieldDefinitionConfigFieldsJson(), this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields(), this.getCustomFieldDefinitionConfigFieldsLongText(), this.getCustomFieldDefinitionConfigFieldsMultiSelect(), this.getCustomFieldDefinitionConfigFieldsNumber(), this.getCustomFieldDefinitionConfigFieldsReference(), this.getCustomFieldDefinitionConfigFieldsSelect(), this.getCustomFieldDefinitionConfigFieldsText());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsBoolean property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsBoolean}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsBoolean property.
         */
        public void setCustomFieldDefinitionConfigFieldsBoolean(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsBoolean value) {
            this.customFieldDefinitionConfigFieldsBoolean = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsCurrency property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsCurrency}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsCurrency property.
         */
        public void setCustomFieldDefinitionConfigFieldsCurrency(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsCurrency value) {
            this.customFieldDefinitionConfigFieldsCurrency = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsDate property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsDate}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsDate property.
         */
        public void setCustomFieldDefinitionConfigFieldsDate(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsDate value) {
            this.customFieldDefinitionConfigFieldsDate = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsFile property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsFile}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsFile property.
         */
        public void setCustomFieldDefinitionConfigFieldsFile(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsFile value) {
            this.customFieldDefinitionConfigFieldsFile = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsGroup property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroup}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsGroup property.
         */
        public void setCustomFieldDefinitionConfigFieldsGroup(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroup value) {
            this.customFieldDefinitionConfigFieldsGroup = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsJson property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJson}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsJson property.
         */
        public void setCustomFieldDefinitionConfigFieldsJson(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsJson value) {
            this.customFieldDefinitionConfigFieldsJson = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields property.
         */
        public void setCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields value) {
            this.customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsLongText property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsLongText}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsLongText property.
         */
        public void setCustomFieldDefinitionConfigFieldsLongText(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsLongText value) {
            this.customFieldDefinitionConfigFieldsLongText = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsMultiSelect property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelect}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsMultiSelect property.
         */
        public void setCustomFieldDefinitionConfigFieldsMultiSelect(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsMultiSelect value) {
            this.customFieldDefinitionConfigFieldsMultiSelect = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsNumber property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsNumber}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsNumber property.
         */
        public void setCustomFieldDefinitionConfigFieldsNumber(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsNumber value) {
            this.customFieldDefinitionConfigFieldsNumber = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsReference property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsReference}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsReference property.
         */
        public void setCustomFieldDefinitionConfigFieldsReference(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsReference value) {
            this.customFieldDefinitionConfigFieldsReference = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsSelect property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelect}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsSelect property.
         */
        public void setCustomFieldDefinitionConfigFieldsSelect(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsSelect value) {
            this.customFieldDefinitionConfigFieldsSelect = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsText property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsText}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsText property.
         */
        public void setCustomFieldDefinitionConfigFieldsText(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsText value) {
            this.customFieldDefinitionConfigFieldsText = value;
        }
    }
}
