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
public class CustomFieldDefinitionConfigFieldsText implements AdditionalDataHolder, Parsable {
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
    private CustomFieldDefinitionConfigFieldsTextConfig config;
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
    private CustomFieldDefinitionConfigFieldsTextLayout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private CustomFieldDefinitionConfigFieldsTextRequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<CustomFieldDefinitionConfigFieldsTextRules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private CustomFieldDefinitionConfigFieldsTextVisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link CustomFieldDefinitionConfigFieldsText} and sets the default values.
     */
    public CustomFieldDefinitionConfigFieldsText() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionConfigFieldsText}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionConfigFieldsText createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionConfigFieldsText();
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
     * @return a {@link CustomFieldDefinitionConfigFieldsTextConfig}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsTextConfig getConfig() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(CustomFieldDefinitionConfigFieldsTextConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(CustomFieldDefinitionConfigFieldsTextLayout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsTextRequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(CustomFieldDefinitionConfigFieldsTextRules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsTextVisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link CustomFieldDefinitionConfigFieldsTextLayout}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsTextLayout getLayout() {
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
     * @return a {@link CustomFieldDefinitionConfigFieldsTextRequiredWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsTextRequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<CustomFieldDefinitionConfigFieldsTextRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomFieldDefinitionConfigFieldsTextRules> getRules() {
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
     * @return a {@link CustomFieldDefinitionConfigFieldsTextVisibleWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsTextVisibleWhen getVisibleWhen() {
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
    public void setConfig(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsTextConfig value) {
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
    public void setLayout(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsTextLayout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsTextRequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<CustomFieldDefinitionConfigFieldsTextRules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsTextVisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsTextRequiredWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsTextRequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextRequiredWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsTextRequiredWhenMember1 customFieldDefinitionConfigFieldsTextRequiredWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsTextRequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsTextRequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsTextRequiredWhen result = new CustomFieldDefinitionConfigFieldsTextRequiredWhen();
            result.setCustomFieldDefinitionConfigFieldsTextRequiredWhenMember1(new CustomFieldDefinitionConfigFieldsTextRequiredWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsText_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextRequiredWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsTextRequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsTextRequiredWhenMember1 getCustomFieldDefinitionConfigFieldsTextRequiredWhenMember1() {
            return this.customFieldDefinitionConfigFieldsTextRequiredWhenMember1;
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
            if (this.getCustomFieldDefinitionConfigFieldsTextRequiredWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsTextRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsTextRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsText_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextRequiredWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsText_requiredWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsTextRequiredWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsTextRequiredWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsTextRequiredWhenMember1 = value;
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
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsTextRulesMember1}, {@link CustomFieldDefinitionConfigFieldsTextRulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsTextRules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextRulesMember1}
         */
        private CustomFieldDefinitionConfigFieldsTextRulesMember1 customFieldDefinitionConfigFieldsTextRulesMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextRulesMember2}
         */
        private CustomFieldDefinitionConfigFieldsTextRulesMember2 customFieldDefinitionConfigFieldsTextRulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsTextRules}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsTextRules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsTextRules result = new CustomFieldDefinitionConfigFieldsTextRules();
            result.setCustomFieldDefinitionConfigFieldsTextRulesMember1(new CustomFieldDefinitionConfigFieldsTextRulesMember1());
            result.setCustomFieldDefinitionConfigFieldsTextRulesMember2(new CustomFieldDefinitionConfigFieldsTextRulesMember2());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsText_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextRulesMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsTextRulesMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsTextRulesMember1 getCustomFieldDefinitionConfigFieldsTextRulesMember1() {
            return this.customFieldDefinitionConfigFieldsTextRulesMember1;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsText_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextRulesMember2}
         * @return a {@link CustomFieldDefinitionConfigFieldsTextRulesMember2}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsTextRulesMember2 getCustomFieldDefinitionConfigFieldsTextRulesMember2() {
            return this.customFieldDefinitionConfigFieldsTextRulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionConfigFieldsTextRulesMember1() != null || this.getCustomFieldDefinitionConfigFieldsTextRulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsTextRulesMember1(), this.getCustomFieldDefinitionConfigFieldsTextRulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsTextRulesMember1(), this.getCustomFieldDefinitionConfigFieldsTextRulesMember2());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsText_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextRulesMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsText_rulesMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsTextRulesMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsTextRulesMember1 value) {
            this.customFieldDefinitionConfigFieldsTextRulesMember1 = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsText_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextRulesMember2}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsText_rulesMember2 property.
         */
        public void setCustomFieldDefinitionConfigFieldsTextRulesMember2(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsTextRulesMember2 value) {
            this.customFieldDefinitionConfigFieldsTextRulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsTextVisibleWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsTextVisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextVisibleWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsTextVisibleWhenMember1 customFieldDefinitionConfigFieldsTextVisibleWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsTextVisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsTextVisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsTextVisibleWhen result = new CustomFieldDefinitionConfigFieldsTextVisibleWhen();
            result.setCustomFieldDefinitionConfigFieldsTextVisibleWhenMember1(new CustomFieldDefinitionConfigFieldsTextVisibleWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsText_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextVisibleWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsTextVisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsTextVisibleWhenMember1 getCustomFieldDefinitionConfigFieldsTextVisibleWhenMember1() {
            return this.customFieldDefinitionConfigFieldsTextVisibleWhenMember1;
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
            if (this.getCustomFieldDefinitionConfigFieldsTextVisibleWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsTextVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsTextVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsText_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsTextVisibleWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsText_visibleWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsTextVisibleWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsTextVisibleWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsTextVisibleWhenMember1 = value;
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
