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
public class CustomFieldDefinitionConfigFieldsSelect implements AdditionalDataHolder, Parsable {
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
    private CustomFieldDefinitionConfigFieldsSelectConfig config;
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
    private CustomFieldDefinitionConfigFieldsSelectLayout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private CustomFieldDefinitionConfigFieldsSelectRequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<CustomFieldDefinitionConfigFieldsSelectRules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private CustomFieldDefinitionConfigFieldsSelectVisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link CustomFieldDefinitionConfigFieldsSelect} and sets the default values.
     */
    public CustomFieldDefinitionConfigFieldsSelect() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionConfigFieldsSelect}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionConfigFieldsSelect createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionConfigFieldsSelect();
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
     * @return a {@link CustomFieldDefinitionConfigFieldsSelectConfig}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsSelectConfig getConfig() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(CustomFieldDefinitionConfigFieldsSelectConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(CustomFieldDefinitionConfigFieldsSelectLayout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsSelectRequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(CustomFieldDefinitionConfigFieldsSelectRules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsSelectVisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link CustomFieldDefinitionConfigFieldsSelectLayout}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsSelectLayout getLayout() {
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
     * @return a {@link CustomFieldDefinitionConfigFieldsSelectRequiredWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsSelectRequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<CustomFieldDefinitionConfigFieldsSelectRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomFieldDefinitionConfigFieldsSelectRules> getRules() {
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
     * @return a {@link CustomFieldDefinitionConfigFieldsSelectVisibleWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsSelectVisibleWhen getVisibleWhen() {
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
    public void setConfig(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsSelectConfig value) {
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
    public void setLayout(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsSelectLayout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsSelectRequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<CustomFieldDefinitionConfigFieldsSelectRules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsSelectVisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsSelectRequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1 customFieldDefinitionConfigFieldsSelectRequiredWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsSelectRequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsSelectRequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsSelectRequiredWhen result = new CustomFieldDefinitionConfigFieldsSelectRequiredWhen();
            result.setCustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1(new CustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsSelect_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1 getCustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1() {
            return this.customFieldDefinitionConfigFieldsSelectRequiredWhenMember1;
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
            if (this.getCustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsSelect_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsSelect_requiredWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsSelectRequiredWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsSelectRequiredWhenMember1 = value;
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
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsSelectRulesMember1}, {@link CustomFieldDefinitionConfigFieldsSelectRulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsSelectRules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectRulesMember1}
         */
        private CustomFieldDefinitionConfigFieldsSelectRulesMember1 customFieldDefinitionConfigFieldsSelectRulesMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectRulesMember2}
         */
        private CustomFieldDefinitionConfigFieldsSelectRulesMember2 customFieldDefinitionConfigFieldsSelectRulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsSelectRules}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsSelectRules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsSelectRules result = new CustomFieldDefinitionConfigFieldsSelectRules();
            result.setCustomFieldDefinitionConfigFieldsSelectRulesMember1(new CustomFieldDefinitionConfigFieldsSelectRulesMember1());
            result.setCustomFieldDefinitionConfigFieldsSelectRulesMember2(new CustomFieldDefinitionConfigFieldsSelectRulesMember2());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsSelect_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectRulesMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsSelectRulesMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsSelectRulesMember1 getCustomFieldDefinitionConfigFieldsSelectRulesMember1() {
            return this.customFieldDefinitionConfigFieldsSelectRulesMember1;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsSelect_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectRulesMember2}
         * @return a {@link CustomFieldDefinitionConfigFieldsSelectRulesMember2}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsSelectRulesMember2 getCustomFieldDefinitionConfigFieldsSelectRulesMember2() {
            return this.customFieldDefinitionConfigFieldsSelectRulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionConfigFieldsSelectRulesMember1() != null || this.getCustomFieldDefinitionConfigFieldsSelectRulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsSelectRulesMember1(), this.getCustomFieldDefinitionConfigFieldsSelectRulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsSelectRulesMember1(), this.getCustomFieldDefinitionConfigFieldsSelectRulesMember2());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsSelect_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectRulesMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsSelect_rulesMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsSelectRulesMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsSelectRulesMember1 value) {
            this.customFieldDefinitionConfigFieldsSelectRulesMember1 = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsSelect_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectRulesMember2}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsSelect_rulesMember2 property.
         */
        public void setCustomFieldDefinitionConfigFieldsSelectRulesMember2(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsSelectRulesMember2 value) {
            this.customFieldDefinitionConfigFieldsSelectRulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsSelectVisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1 customFieldDefinitionConfigFieldsSelectVisibleWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsSelectVisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsSelectVisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsSelectVisibleWhen result = new CustomFieldDefinitionConfigFieldsSelectVisibleWhen();
            result.setCustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1(new CustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsSelect_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1 getCustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1() {
            return this.customFieldDefinitionConfigFieldsSelectVisibleWhenMember1;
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
            if (this.getCustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsSelect_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsSelect_visibleWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsSelectVisibleWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsSelectVisibleWhenMember1 = value;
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
