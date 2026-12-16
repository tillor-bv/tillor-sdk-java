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
public class CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields implements AdditionalDataHolder, Parsable {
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
    private CustomFieldListConfig config;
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
    private CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsLayout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields} and sets the default values.
     */
    public CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields();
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
     * @return a {@link CustomFieldListConfig}
     */
    @jakarta.annotation.Nullable
    public CustomFieldListConfig getConfig() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(CustomFieldListConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsLayout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsLayout}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsLayout getLayout() {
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
     * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRules> getRules() {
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
     * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhen getVisibleWhen() {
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
    public void setConfig(@jakarta.annotation.Nullable final CustomFieldListConfig value) {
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
    public void setLayout(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsLayout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1 customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhen result = new CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhen();
            result.setCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1(new CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1 getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1() {
            return this.customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1;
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
            if (this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_requiredWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRequiredWhenMember1 = value;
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
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1}, {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1}
         */
        private CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1 customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2}
         */
        private CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2 customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRules}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRules result = new CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRules();
            result.setCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1(new CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1());
            result.setCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2(new CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1 getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1() {
            return this.customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2}
         * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2 getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2() {
            return this.customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1() != null || this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1(), this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1(), this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_rulesMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1 value) {
            this.customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember1 = value;
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_rulesMember2 property.
         */
        public void setCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2 value) {
            this.customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsRulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1}
         */
        private CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1 customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhen result = new CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhen();
            result.setCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1(new CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1}
         * @return a {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1 getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1() {
            return this.customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1;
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
            if (this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFields_visibleWhenMember1 property.
         */
        public void setCustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1 value) {
            this.customFieldDefinitionConfigFieldsListForCustomFieldDefinitionConfigFieldsVisibleWhenMember1 = value;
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
