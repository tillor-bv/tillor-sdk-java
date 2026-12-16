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
public class CustomFieldListConfigForCustomFieldDefinitionConfig implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The errorMessage property
     */
    private String errorMessage;
    /**
     * The fields property
     */
    private java.util.List<CustomFieldListConfigForCustomFieldDefinitionConfigFields> fields;
    /**
     * The maxItems property
     */
    private Double maxItems;
    /**
     * The minItems property
     */
    private Double minItems;
    /**
     * Instantiates a new {@link CustomFieldListConfigForCustomFieldDefinitionConfig} and sets the default values.
     */
    public CustomFieldListConfigForCustomFieldDefinitionConfig() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldListConfigForCustomFieldDefinitionConfig}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldListConfigForCustomFieldDefinitionConfig createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldListConfigForCustomFieldDefinitionConfig();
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
     * Gets the errorMessage property value. The errorMessage property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getErrorMessage() {
        return this.errorMessage;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("errorMessage", (n) -> { this.setErrorMessage(n.getStringValue()); });
        deserializerMap.put("fields", (n) -> { this.setFields(n.getCollectionOfObjectValues(CustomFieldListConfigForCustomFieldDefinitionConfigFields::createFromDiscriminatorValue)); });
        deserializerMap.put("maxItems", (n) -> { this.setMaxItems(n.getDoubleValue()); });
        deserializerMap.put("minItems", (n) -> { this.setMinItems(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fields property value. The fields property
     * @return a {@link java.util.List<CustomFieldListConfigForCustomFieldDefinitionConfigFields>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomFieldListConfigForCustomFieldDefinitionConfigFields> getFields() {
        return this.fields;
    }
    /**
     * Gets the maxItems property value. The maxItems property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaxItems() {
        return this.maxItems;
    }
    /**
     * Gets the minItems property value. The minItems property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMinItems() {
        return this.minItems;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("errorMessage", this.getErrorMessage());
        writer.writeCollectionOfObjectValues("fields", this.getFields());
        writer.writeDoubleValue("maxItems", this.getMaxItems());
        writer.writeDoubleValue("minItems", this.getMinItems());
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
     * Sets the errorMessage property value. The errorMessage property
     * @param value Value to set for the errorMessage property.
     */
    public void setErrorMessage(@jakarta.annotation.Nullable final String value) {
        this.errorMessage = value;
    }
    /**
     * Sets the fields property value. The fields property
     * @param value Value to set for the fields property.
     */
    public void setFields(@jakarta.annotation.Nullable final java.util.List<CustomFieldListConfigForCustomFieldDefinitionConfigFields> value) {
        this.fields = value;
    }
    /**
     * Sets the maxItems property value. The maxItems property
     * @param value Value to set for the maxItems property.
     */
    public void setMaxItems(@jakarta.annotation.Nullable final Double value) {
        this.maxItems = value;
    }
    /**
     * Sets the minItems property value. The minItems property
     * @param value Value to set for the minItems property.
     */
    public void setMinItems(@jakarta.annotation.Nullable final Double value) {
        this.minItems = value;
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsBoolean}, {@link CustomFieldDefinitionConfigFieldsCurrency}, {@link CustomFieldDefinitionConfigFieldsDate}, {@link CustomFieldDefinitionConfigFieldsFile}, {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields}, {@link CustomFieldDefinitionConfigFieldsJson}, {@link CustomFieldDefinitionConfigFieldsList}, {@link CustomFieldDefinitionConfigFieldsLongText}, {@link CustomFieldDefinitionConfigFieldsMultiSelect}, {@link CustomFieldDefinitionConfigFieldsNumber}, {@link CustomFieldDefinitionConfigFieldsReference}, {@link CustomFieldDefinitionConfigFieldsSelect}, {@link CustomFieldDefinitionConfigFieldsText}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldListConfigForCustomFieldDefinitionConfigFields implements ComposedTypeWrapper, Parsable {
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
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields}
         */
        private CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields customFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJson}
         */
        private CustomFieldDefinitionConfigFieldsJson customFieldDefinitionConfigFieldsJson;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsList}
         */
        private CustomFieldDefinitionConfigFieldsList customFieldDefinitionConfigFieldsList;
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
         * @return a {@link CustomFieldListConfigForCustomFieldDefinitionConfigFields}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldListConfigForCustomFieldDefinitionConfigFields createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldListConfigForCustomFieldDefinitionConfigFields result = new CustomFieldListConfigForCustomFieldDefinitionConfigFields();
            result.setCustomFieldDefinitionConfigFieldsBoolean(new CustomFieldDefinitionConfigFieldsBoolean());
            result.setCustomFieldDefinitionConfigFieldsCurrency(new CustomFieldDefinitionConfigFieldsCurrency());
            result.setCustomFieldDefinitionConfigFieldsDate(new CustomFieldDefinitionConfigFieldsDate());
            result.setCustomFieldDefinitionConfigFieldsFile(new CustomFieldDefinitionConfigFieldsFile());
            result.setCustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields(new CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields());
            result.setCustomFieldDefinitionConfigFieldsJson(new CustomFieldDefinitionConfigFieldsJson());
            result.setCustomFieldDefinitionConfigFieldsList(new CustomFieldDefinitionConfigFieldsList());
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
         * Gets the CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields}
         * @return a {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields getCustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields() {
            return this.customFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields;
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
         * Gets the CustomFieldDefinitionConfigFieldsList property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsList}
         * @return a {@link CustomFieldDefinitionConfigFieldsList}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsList getCustomFieldDefinitionConfigFieldsList() {
            return this.customFieldDefinitionConfigFieldsList;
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
            if (this.getCustomFieldDefinitionConfigFieldsBoolean() != null || this.getCustomFieldDefinitionConfigFieldsCurrency() != null || this.getCustomFieldDefinitionConfigFieldsDate() != null || this.getCustomFieldDefinitionConfigFieldsFile() != null || this.getCustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields() != null || this.getCustomFieldDefinitionConfigFieldsJson() != null || this.getCustomFieldDefinitionConfigFieldsList() != null || this.getCustomFieldDefinitionConfigFieldsLongText() != null || this.getCustomFieldDefinitionConfigFieldsMultiSelect() != null || this.getCustomFieldDefinitionConfigFieldsNumber() != null || this.getCustomFieldDefinitionConfigFieldsReference() != null || this.getCustomFieldDefinitionConfigFieldsSelect() != null || this.getCustomFieldDefinitionConfigFieldsText() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsBoolean(), this.getCustomFieldDefinitionConfigFieldsCurrency(), this.getCustomFieldDefinitionConfigFieldsDate(), this.getCustomFieldDefinitionConfigFieldsFile(), this.getCustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields(), this.getCustomFieldDefinitionConfigFieldsJson(), this.getCustomFieldDefinitionConfigFieldsList(), this.getCustomFieldDefinitionConfigFieldsLongText(), this.getCustomFieldDefinitionConfigFieldsMultiSelect(), this.getCustomFieldDefinitionConfigFieldsNumber(), this.getCustomFieldDefinitionConfigFieldsReference(), this.getCustomFieldDefinitionConfigFieldsSelect(), this.getCustomFieldDefinitionConfigFieldsText());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsBoolean(), this.getCustomFieldDefinitionConfigFieldsCurrency(), this.getCustomFieldDefinitionConfigFieldsDate(), this.getCustomFieldDefinitionConfigFieldsFile(), this.getCustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields(), this.getCustomFieldDefinitionConfigFieldsJson(), this.getCustomFieldDefinitionConfigFieldsList(), this.getCustomFieldDefinitionConfigFieldsLongText(), this.getCustomFieldDefinitionConfigFieldsMultiSelect(), this.getCustomFieldDefinitionConfigFieldsNumber(), this.getCustomFieldDefinitionConfigFieldsReference(), this.getCustomFieldDefinitionConfigFieldsSelect(), this.getCustomFieldDefinitionConfigFieldsText());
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
         * Sets the CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields property.
         */
        public void setCustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields value) {
            this.customFieldDefinitionConfigFieldsGroupForCustomFieldDefinitionConfigFields = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsJson property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJson}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsJson property.
         */
        public void setCustomFieldDefinitionConfigFieldsJson(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsJson value) {
            this.customFieldDefinitionConfigFieldsJson = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsList property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsList}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsList property.
         */
        public void setCustomFieldDefinitionConfigFieldsList(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsList value) {
            this.customFieldDefinitionConfigFieldsList = value;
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
