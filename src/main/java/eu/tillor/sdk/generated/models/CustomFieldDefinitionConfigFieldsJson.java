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
public class CustomFieldDefinitionConfigFieldsJson implements AdditionalDataHolder, Parsable {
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
    private CustomFieldDefinitionConfigFieldsJsonConfig config;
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
    private CustomFieldDefinitionConfigFieldsJsonLayout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private CustomFieldDefinitionConfigFieldsJsonRequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<CustomFieldDefinitionConfigFieldsJsonRules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private CustomFieldDefinitionConfigFieldsJsonVisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link CustomFieldDefinitionConfigFieldsJson} and sets the default values.
     */
    public CustomFieldDefinitionConfigFieldsJson() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionConfigFieldsJson}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionConfigFieldsJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionConfigFieldsJson();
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
     * @return a {@link CustomFieldDefinitionConfigFieldsJsonConfig}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsJsonConfig getConfig() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(CustomFieldDefinitionConfigFieldsJsonConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(CustomFieldDefinitionConfigFieldsJsonLayout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsJsonRequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(CustomFieldDefinitionConfigFieldsJsonRules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsJsonVisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link CustomFieldDefinitionConfigFieldsJsonLayout}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsJsonLayout getLayout() {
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
     * @return a {@link CustomFieldDefinitionConfigFieldsJsonRequiredWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsJsonRequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<CustomFieldDefinitionConfigFieldsJsonRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomFieldDefinitionConfigFieldsJsonRules> getRules() {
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
     * @return a {@link CustomFieldDefinitionConfigFieldsJsonVisibleWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsJsonVisibleWhen getVisibleWhen() {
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
    public void setConfig(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsJsonConfig value) {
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
    public void setLayout(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsJsonLayout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsJsonRequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<CustomFieldDefinitionConfigFieldsJsonRules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsJsonVisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsJsonRequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1 customFieldDefinitionConfigFieldsJsonRequiredWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsJsonRequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsJsonRequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsJsonRequiredWhen result = new CustomFieldDefinitionConfigFieldsJsonRequiredWhen();
            result.setCustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1(new CustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsJson_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1 getCustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1() {
            return this.customFieldDefinitionConfigFieldsJsonRequiredWhenMember1;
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
            if (this.getCustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsJson_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsJson_requiredWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsJsonRequiredWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsJsonRequiredWhenMember1 = value;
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
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsJsonRulesMember1}, {@link CustomFieldDefinitionConfigFieldsJsonRulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsJsonRules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonRulesMember1}
         */
        private CustomFieldDefinitionConfigFieldsJsonRulesMember1 customFieldDefinitionConfigFieldsJsonRulesMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonRulesMember2}
         */
        private CustomFieldDefinitionConfigFieldsJsonRulesMember2 customFieldDefinitionConfigFieldsJsonRulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsJsonRules}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsJsonRules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsJsonRules result = new CustomFieldDefinitionConfigFieldsJsonRules();
            result.setCustomFieldDefinitionConfigFieldsJsonRulesMember1(new CustomFieldDefinitionConfigFieldsJsonRulesMember1());
            result.setCustomFieldDefinitionConfigFieldsJsonRulesMember2(new CustomFieldDefinitionConfigFieldsJsonRulesMember2());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsJson_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonRulesMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsJsonRulesMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsJsonRulesMember1 getCustomFieldDefinitionConfigFieldsJsonRulesMember1() {
            return this.customFieldDefinitionConfigFieldsJsonRulesMember1;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsJson_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonRulesMember2}
         * @return a {@link CustomFieldDefinitionConfigFieldsJsonRulesMember2}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsJsonRulesMember2 getCustomFieldDefinitionConfigFieldsJsonRulesMember2() {
            return this.customFieldDefinitionConfigFieldsJsonRulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionConfigFieldsJsonRulesMember1() != null || this.getCustomFieldDefinitionConfigFieldsJsonRulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsJsonRulesMember1(), this.getCustomFieldDefinitionConfigFieldsJsonRulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsJsonRulesMember1(), this.getCustomFieldDefinitionConfigFieldsJsonRulesMember2());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsJson_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonRulesMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsJson_rulesMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsJsonRulesMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsJsonRulesMember1 value) {
            this.customFieldDefinitionConfigFieldsJsonRulesMember1 = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsJson_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonRulesMember2}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsJson_rulesMember2 property.
         */
        public void setCustomFieldDefinitionConfigFieldsJsonRulesMember2(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsJsonRulesMember2 value) {
            this.customFieldDefinitionConfigFieldsJsonRulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsJsonVisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1 customFieldDefinitionConfigFieldsJsonVisibleWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsJsonVisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsJsonVisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsJsonVisibleWhen result = new CustomFieldDefinitionConfigFieldsJsonVisibleWhen();
            result.setCustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1(new CustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsJson_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1 getCustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1() {
            return this.customFieldDefinitionConfigFieldsJsonVisibleWhenMember1;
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
            if (this.getCustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsJson_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsJson_visibleWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsJsonVisibleWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsJsonVisibleWhenMember1 = value;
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
