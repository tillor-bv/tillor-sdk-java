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
public class CustomFieldDefinitionConfigFieldsMultiSelect implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The apiOnly property
     */
    private Boolean apiOnly;
    /**
     * The apiOnlyReadOnly property
     */
    private Boolean apiOnlyReadOnly;
    /**
     * The config property
     */
    private CustomFieldDefinitionConfigFieldsMultiSelectConfig config;
    /**
     * The description property
     */
    private String description;
    /**
     * The encrypted property
     */
    private Boolean encrypted;
    /**
     * The key property
     */
    private String key;
    /**
     * The label property
     */
    private String label;
    /**
     * The layout property
     */
    private CustomFieldDefinitionConfigFieldsMultiSelectLayout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<CustomFieldDefinitionConfigFieldsMultiSelectRules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link CustomFieldDefinitionConfigFieldsMultiSelect} and sets the default values.
     */
    public CustomFieldDefinitionConfigFieldsMultiSelect() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelect}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionConfigFieldsMultiSelect createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionConfigFieldsMultiSelect();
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
     * Gets the apiOnly property value. The apiOnly property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getApiOnly() {
        return this.apiOnly;
    }
    /**
     * Gets the apiOnlyReadOnly property value. The apiOnlyReadOnly property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getApiOnlyReadOnly() {
        return this.apiOnlyReadOnly;
    }
    /**
     * Gets the config property value. The config property
     * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectConfig}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsMultiSelectConfig getConfig() {
        return this.config;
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
     * Gets the encrypted property value. The encrypted property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEncrypted() {
        return this.encrypted;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("apiOnly", (n) -> { this.setApiOnly(n.getBooleanValue()); });
        deserializerMap.put("apiOnlyReadOnly", (n) -> { this.setApiOnlyReadOnly(n.getBooleanValue()); });
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(CustomFieldDefinitionConfigFieldsMultiSelectConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(CustomFieldDefinitionConfigFieldsMultiSelectLayout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(CustomFieldDefinitionConfigFieldsMultiSelectRules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhen::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the key property value. The key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKey() {
        return this.key;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the layout property value. The layout property
     * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectLayout}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsMultiSelectLayout getLayout() {
        return this.layout;
    }
    /**
     * Gets the required property value. The required property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequired() {
        return this.required;
    }
    /**
     * Gets the requiredWhen property value. The requiredWhen property
     * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<CustomFieldDefinitionConfigFieldsMultiSelectRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomFieldDefinitionConfigFieldsMultiSelectRules> getRules() {
        return this.rules;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Gets the visibleWhen property value. The visibleWhen property
     * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhen getVisibleWhen() {
        return this.visibleWhen;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("apiOnly", this.getApiOnly());
        writer.writeBooleanValue("apiOnlyReadOnly", this.getApiOnlyReadOnly());
        writer.writeObjectValue("config", this.getConfig());
        writer.writeStringValue("description", this.getDescription());
        writer.writeBooleanValue("encrypted", this.getEncrypted());
        writer.writeStringValue("key", this.getKey());
        writer.writeStringValue("label", this.getLabel());
        writer.writeObjectValue("layout", this.getLayout());
        writer.writeBooleanValue("required", this.getRequired());
        writer.writeObjectValue("requiredWhen", this.getRequiredWhen());
        writer.writeCollectionOfObjectValues("rules", this.getRules());
        writer.writeStringValue("type", this.getType());
        writer.writeObjectValue("visibleWhen", this.getVisibleWhen());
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
     * Sets the apiOnly property value. The apiOnly property
     * @param value Value to set for the apiOnly property.
     */
    public void setApiOnly(@jakarta.annotation.Nullable final Boolean value) {
        this.apiOnly = value;
    }
    /**
     * Sets the apiOnlyReadOnly property value. The apiOnlyReadOnly property
     * @param value Value to set for the apiOnlyReadOnly property.
     */
    public void setApiOnlyReadOnly(@jakarta.annotation.Nullable final Boolean value) {
        this.apiOnlyReadOnly = value;
    }
    /**
     * Sets the config property value. The config property
     * @param value Value to set for the config property.
     */
    public void setConfig(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsMultiSelectConfig value) {
        this.config = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the encrypted property value. The encrypted property
     * @param value Value to set for the encrypted property.
     */
    public void setEncrypted(@jakarta.annotation.Nullable final Boolean value) {
        this.encrypted = value;
    }
    /**
     * Sets the key property value. The key property
     * @param value Value to set for the key property.
     */
    public void setKey(@jakarta.annotation.Nullable final String value) {
        this.key = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the layout property value. The layout property
     * @param value Value to set for the layout property.
     */
    public void setLayout(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsMultiSelectLayout value) {
        this.layout = value;
    }
    /**
     * Sets the required property value. The required property
     * @param value Value to set for the required property.
     */
    public void setRequired(@jakarta.annotation.Nullable final Boolean value) {
        this.required = value;
    }
    /**
     * Sets the requiredWhen property value. The requiredWhen property
     * @param value Value to set for the requiredWhen property.
     */
    public void setRequiredWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<CustomFieldDefinitionConfigFieldsMultiSelectRules> value) {
        this.rules = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Sets the visibleWhen property value. The visibleWhen property
     * @param value Value to set for the visibleWhen property.
     */
    public void setVisibleWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1 customFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhen result = new CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhen();
            result.setCustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1(new CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsMultiSelect_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1 getCustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1() {
            return this.customFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1;
        }
        /**
         * Gets the CustomFieldDefinitionVisibleWhenGroup property value. Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         * @return a {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionVisibleWhenGroup getCustomFieldDefinitionVisibleWhenGroup() {
            return this.customFieldDefinitionVisibleWhenGroup;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsMultiSelect_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsMultiSelect_requiredWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsMultiSelectRequiredWhenMember1 = value;
        }
        /**
         * Sets the CustomFieldDefinitionVisibleWhenGroup property value. Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         * @param value Value to set for the CustomFieldDefinitionVisibleWhenGroup property.
         */
        public void setCustomFieldDefinitionVisibleWhenGroup(@jakarta.annotation.Nullable final CustomFieldDefinitionVisibleWhenGroup value) {
            this.customFieldDefinitionVisibleWhenGroup = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsMultiSelectRulesMember1}, {@link CustomFieldDefinitionConfigFieldsMultiSelectRulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsMultiSelectRules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectRulesMember1}
         */
        private CustomFieldDefinitionConfigFieldsMultiSelectRulesMember1 customFieldDefinitionConfigFieldsMultiSelectRulesMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectRulesMember2}
         */
        private CustomFieldDefinitionConfigFieldsMultiSelectRulesMember2 customFieldDefinitionConfigFieldsMultiSelectRulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectRules}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsMultiSelectRules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsMultiSelectRules result = new CustomFieldDefinitionConfigFieldsMultiSelectRules();
            result.setCustomFieldDefinitionConfigFieldsMultiSelectRulesMember1(new CustomFieldDefinitionConfigFieldsMultiSelectRulesMember1());
            result.setCustomFieldDefinitionConfigFieldsMultiSelectRulesMember2(new CustomFieldDefinitionConfigFieldsMultiSelectRulesMember2());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsMultiSelect_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectRulesMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectRulesMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsMultiSelectRulesMember1 getCustomFieldDefinitionConfigFieldsMultiSelectRulesMember1() {
            return this.customFieldDefinitionConfigFieldsMultiSelectRulesMember1;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsMultiSelect_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectRulesMember2}
         * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectRulesMember2}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsMultiSelectRulesMember2 getCustomFieldDefinitionConfigFieldsMultiSelectRulesMember2() {
            return this.customFieldDefinitionConfigFieldsMultiSelectRulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionConfigFieldsMultiSelectRulesMember1() != null || this.getCustomFieldDefinitionConfigFieldsMultiSelectRulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsMultiSelectRulesMember1(), this.getCustomFieldDefinitionConfigFieldsMultiSelectRulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsMultiSelectRulesMember1(), this.getCustomFieldDefinitionConfigFieldsMultiSelectRulesMember2());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsMultiSelect_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectRulesMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsMultiSelect_rulesMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsMultiSelectRulesMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsMultiSelectRulesMember1 value) {
            this.customFieldDefinitionConfigFieldsMultiSelectRulesMember1 = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsMultiSelect_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectRulesMember2}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsMultiSelect_rulesMember2 property.
         */
        public void setCustomFieldDefinitionConfigFieldsMultiSelectRulesMember2(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsMultiSelectRulesMember2 value) {
            this.customFieldDefinitionConfigFieldsMultiSelectRulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1 customFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhen result = new CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhen();
            result.setCustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1(new CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsMultiSelect_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1 getCustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1() {
            return this.customFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1;
        }
        /**
         * Gets the CustomFieldDefinitionVisibleWhenGroup property value. Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         * @return a {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionVisibleWhenGroup getCustomFieldDefinitionVisibleWhenGroup() {
            return this.customFieldDefinitionVisibleWhenGroup;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsMultiSelect_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsMultiSelect_visibleWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsMultiSelectVisibleWhenMember1 = value;
        }
        /**
         * Sets the CustomFieldDefinitionVisibleWhenGroup property value. Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         * @param value Value to set for the CustomFieldDefinitionVisibleWhenGroup property.
         */
        public void setCustomFieldDefinitionVisibleWhenGroup(@jakarta.annotation.Nullable final CustomFieldDefinitionVisibleWhenGroup value) {
            this.customFieldDefinitionVisibleWhenGroup = value;
        }
    }
}
