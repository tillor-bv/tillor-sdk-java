package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomFieldDefinitionConfigFieldsGroup implements AdditionalDataHolder, Parsable {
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
    private Object config;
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
    private CustomFieldDefinitionConfigFieldsGroupLayout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private CustomFieldDefinitionConfigFieldsGroupRequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<CustomFieldDefinitionConfigFieldsGroupRules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private CustomFieldDefinitionConfigFieldsGroupVisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link CustomFieldDefinitionConfigFieldsGroup} and sets the default values.
     */
    public CustomFieldDefinitionConfigFieldsGroup() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionConfigFieldsGroup}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionConfigFieldsGroup createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionConfigFieldsGroup();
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
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getConfig() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(CustomFieldDefinitionConfigFieldsGroupLayout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsGroupRequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(CustomFieldDefinitionConfigFieldsGroupRules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsGroupVisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupLayout}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsGroupLayout getLayout() {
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
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupRequiredWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsGroupRequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<CustomFieldDefinitionConfigFieldsGroupRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomFieldDefinitionConfigFieldsGroupRules> getRules() {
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
     * @return a {@link CustomFieldDefinitionConfigFieldsGroupVisibleWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsGroupVisibleWhen getVisibleWhen() {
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
        writer.writeObjectValue("config", eu.tillor.sdk.internal.Json.toNode(this.getConfig()));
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
    public void setConfig(@jakarta.annotation.Nullable final Object value) {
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
    public void setLayout(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupLayout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupRequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<CustomFieldDefinitionConfigFieldsGroupRules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupVisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsGroupRequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1 customFieldDefinitionConfigFieldsGroupRequiredWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsGroupRequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsGroupRequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsGroupRequiredWhen result = new CustomFieldDefinitionConfigFieldsGroupRequiredWhen();
            result.setCustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1(new CustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsGroup_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1 getCustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1() {
            return this.customFieldDefinitionConfigFieldsGroupRequiredWhenMember1;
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
            if (this.getCustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsGroup_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsGroup_requiredWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupRequiredWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsGroupRequiredWhenMember1 = value;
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
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsGroupRulesMember1}, {@link CustomFieldDefinitionConfigFieldsGroupRulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsGroupRules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupRulesMember1}
         */
        private CustomFieldDefinitionConfigFieldsGroupRulesMember1 customFieldDefinitionConfigFieldsGroupRulesMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupRulesMember2}
         */
        private CustomFieldDefinitionConfigFieldsGroupRulesMember2 customFieldDefinitionConfigFieldsGroupRulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsGroupRules}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsGroupRules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsGroupRules result = new CustomFieldDefinitionConfigFieldsGroupRules();
            result.setCustomFieldDefinitionConfigFieldsGroupRulesMember1(new CustomFieldDefinitionConfigFieldsGroupRulesMember1());
            result.setCustomFieldDefinitionConfigFieldsGroupRulesMember2(new CustomFieldDefinitionConfigFieldsGroupRulesMember2());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsGroup_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupRulesMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsGroupRulesMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsGroupRulesMember1 getCustomFieldDefinitionConfigFieldsGroupRulesMember1() {
            return this.customFieldDefinitionConfigFieldsGroupRulesMember1;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsGroup_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupRulesMember2}
         * @return a {@link CustomFieldDefinitionConfigFieldsGroupRulesMember2}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsGroupRulesMember2 getCustomFieldDefinitionConfigFieldsGroupRulesMember2() {
            return this.customFieldDefinitionConfigFieldsGroupRulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionConfigFieldsGroupRulesMember1() != null || this.getCustomFieldDefinitionConfigFieldsGroupRulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsGroupRulesMember1(), this.getCustomFieldDefinitionConfigFieldsGroupRulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsGroupRulesMember1(), this.getCustomFieldDefinitionConfigFieldsGroupRulesMember2());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsGroup_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupRulesMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsGroup_rulesMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsGroupRulesMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupRulesMember1 value) {
            this.customFieldDefinitionConfigFieldsGroupRulesMember1 = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsGroup_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupRulesMember2}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsGroup_rulesMember2 property.
         */
        public void setCustomFieldDefinitionConfigFieldsGroupRulesMember2(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupRulesMember2 value) {
            this.customFieldDefinitionConfigFieldsGroupRulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsGroupVisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1 customFieldDefinitionConfigFieldsGroupVisibleWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsGroupVisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsGroupVisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsGroupVisibleWhen result = new CustomFieldDefinitionConfigFieldsGroupVisibleWhen();
            result.setCustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1(new CustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsGroup_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1 getCustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1() {
            return this.customFieldDefinitionConfigFieldsGroupVisibleWhenMember1;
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
            if (this.getCustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsGroup_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsGroup_visibleWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsGroupVisibleWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsGroupVisibleWhenMember1 = value;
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
