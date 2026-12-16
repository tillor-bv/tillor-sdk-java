package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CustomFieldDefinitionMultiSelect implements AdditionalDataHolder, Parsable {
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
    private CustomFieldDefinitionMultiSelectConfig config;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The description property
     */
    private String description;
    /**
     * The editable property
     */
    private Boolean editable;
    /**
     * The encrypted property
     */
    private Boolean encrypted;
    /**
     * The entity property
     */
    private CustomFieldDefinitionMultiSelectEntity entity;
    /**
     * The id property
     */
    private String id;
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
    private CustomFieldDefinitionMultiSelectLayout layout;
    /**
     * The position property
     */
    private Double position;
    /**
     * The readAccess property
     */
    private CustomFieldAccess readAccess;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private CustomFieldDefinitionMultiSelectRequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<CustomFieldDefinitionMultiSelectRules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The visibleWhen property
     */
    private CustomFieldDefinitionMultiSelectVisibleWhen visibleWhen;
    /**
     * The writeAccess property
     */
    private CustomFieldAccess writeAccess;
    /**
     * Instantiates a new {@link CustomFieldDefinitionMultiSelect} and sets the default values.
     */
    public CustomFieldDefinitionMultiSelect() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionMultiSelect}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionMultiSelect createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionMultiSelect();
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
     * @return a {@link CustomFieldDefinitionMultiSelectConfig}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionMultiSelectConfig getConfig() {
        return this.config;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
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
     * Gets the editable property value. The editable property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEditable() {
        return this.editable;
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
     * Gets the entity property value. The entity property
     * @return a {@link CustomFieldDefinitionMultiSelectEntity}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionMultiSelectEntity getEntity() {
        return this.entity;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("apiOnly", (n) -> { this.setApiOnly(n.getBooleanValue()); });
        deserializerMap.put("apiOnlyReadOnly", (n) -> { this.setApiOnlyReadOnly(n.getBooleanValue()); });
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(CustomFieldDefinitionMultiSelectConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("editable", (n) -> { this.setEditable(n.getBooleanValue()); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("entity", (n) -> { this.setEntity(n.getEnumValue(CustomFieldDefinitionMultiSelectEntity::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(CustomFieldDefinitionMultiSelectLayout::createFromDiscriminatorValue)); });
        deserializerMap.put("position", (n) -> { this.setPosition(n.getDoubleValue()); });
        deserializerMap.put("readAccess", (n) -> { this.setReadAccess(n.getObjectValue(CustomFieldAccess::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(CustomFieldDefinitionMultiSelectRequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(CustomFieldDefinitionMultiSelectRules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(CustomFieldDefinitionMultiSelectVisibleWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("writeAccess", (n) -> { this.setWriteAccess(n.getObjectValue(CustomFieldAccess::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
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
     * @return a {@link CustomFieldDefinitionMultiSelectLayout}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionMultiSelectLayout getLayout() {
        return this.layout;
    }
    /**
     * Gets the position property value. The position property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPosition() {
        return this.position;
    }
    /**
     * Gets the readAccess property value. The readAccess property
     * @return a {@link CustomFieldAccess}
     */
    @jakarta.annotation.Nullable
    public CustomFieldAccess getReadAccess() {
        return this.readAccess;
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
     * @return a {@link CustomFieldDefinitionMultiSelectRequiredWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionMultiSelectRequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<CustomFieldDefinitionMultiSelectRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomFieldDefinitionMultiSelectRules> getRules() {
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
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the visibleWhen property value. The visibleWhen property
     * @return a {@link CustomFieldDefinitionMultiSelectVisibleWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionMultiSelectVisibleWhen getVisibleWhen() {
        return this.visibleWhen;
    }
    /**
     * Gets the writeAccess property value. The writeAccess property
     * @return a {@link CustomFieldAccess}
     */
    @jakarta.annotation.Nullable
    public CustomFieldAccess getWriteAccess() {
        return this.writeAccess;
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
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeBooleanValue("editable", this.getEditable());
        writer.writeBooleanValue("encrypted", this.getEncrypted());
        writer.writeEnumValue("entity", this.getEntity());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("key", this.getKey());
        writer.writeStringValue("label", this.getLabel());
        writer.writeObjectValue("layout", this.getLayout());
        writer.writeDoubleValue("position", this.getPosition());
        writer.writeObjectValue("readAccess", this.getReadAccess());
        writer.writeBooleanValue("required", this.getRequired());
        writer.writeObjectValue("requiredWhen", this.getRequiredWhen());
        writer.writeCollectionOfObjectValues("rules", this.getRules());
        writer.writeStringValue("type", this.getType());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeObjectValue("visibleWhen", this.getVisibleWhen());
        writer.writeObjectValue("writeAccess", this.getWriteAccess());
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
    public void setConfig(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelectConfig value) {
        this.config = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the editable property value. The editable property
     * @param value Value to set for the editable property.
     */
    public void setEditable(@jakarta.annotation.Nullable final Boolean value) {
        this.editable = value;
    }
    /**
     * Sets the encrypted property value. The encrypted property
     * @param value Value to set for the encrypted property.
     */
    public void setEncrypted(@jakarta.annotation.Nullable final Boolean value) {
        this.encrypted = value;
    }
    /**
     * Sets the entity property value. The entity property
     * @param value Value to set for the entity property.
     */
    public void setEntity(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelectEntity value) {
        this.entity = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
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
    public void setLayout(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelectLayout value) {
        this.layout = value;
    }
    /**
     * Sets the position property value. The position property
     * @param value Value to set for the position property.
     */
    public void setPosition(@jakarta.annotation.Nullable final Double value) {
        this.position = value;
    }
    /**
     * Sets the readAccess property value. The readAccess property
     * @param value Value to set for the readAccess property.
     */
    public void setReadAccess(@jakarta.annotation.Nullable final CustomFieldAccess value) {
        this.readAccess = value;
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelectRequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<CustomFieldDefinitionMultiSelectRules> value) {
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
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the visibleWhen property value. The visibleWhen property
     * @param value Value to set for the visibleWhen property.
     */
    public void setVisibleWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelectVisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Sets the writeAccess property value. The writeAccess property
     * @param value Value to set for the writeAccess property.
     */
    public void setWriteAccess(@jakarta.annotation.Nullable final CustomFieldAccess value) {
        this.writeAccess = value;
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionMultiSelectRequiredWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionMultiSelectRequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionMultiSelectRequiredWhenMember1}
         */
        private CustomFieldDefinitionMultiSelectRequiredWhenMember1 customFieldDefinitionMultiSelectRequiredWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionMultiSelectRequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionMultiSelectRequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionMultiSelectRequiredWhen result = new CustomFieldDefinitionMultiSelectRequiredWhen();
            result.setCustomFieldDefinitionMultiSelectRequiredWhenMember1(new CustomFieldDefinitionMultiSelectRequiredWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionMultiSelect_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelectRequiredWhenMember1}
         * @return a {@link CustomFieldDefinitionMultiSelectRequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionMultiSelectRequiredWhenMember1 getCustomFieldDefinitionMultiSelectRequiredWhenMember1() {
            return this.customFieldDefinitionMultiSelectRequiredWhenMember1;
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
            if (this.getCustomFieldDefinitionMultiSelectRequiredWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionMultiSelectRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionMultiSelectRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionMultiSelect_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelectRequiredWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionMultiSelect_requiredWhenMember1 property.
         */
        public void setCustomFieldDefinitionMultiSelectRequiredWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelectRequiredWhenMember1 value) {
            this.customFieldDefinitionMultiSelectRequiredWhenMember1 = value;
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
     * Composed type wrapper for classes {@link CustomFieldDefinitionMultiSelectRulesMember1}, {@link CustomFieldDefinitionMultiSelectRulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionMultiSelectRules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionMultiSelectRulesMember1}
         */
        private CustomFieldDefinitionMultiSelectRulesMember1 customFieldDefinitionMultiSelectRulesMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionMultiSelectRulesMember2}
         */
        private CustomFieldDefinitionMultiSelectRulesMember2 customFieldDefinitionMultiSelectRulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionMultiSelectRules}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionMultiSelectRules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionMultiSelectRules result = new CustomFieldDefinitionMultiSelectRules();
            result.setCustomFieldDefinitionMultiSelectRulesMember1(new CustomFieldDefinitionMultiSelectRulesMember1());
            result.setCustomFieldDefinitionMultiSelectRulesMember2(new CustomFieldDefinitionMultiSelectRulesMember2());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionMultiSelect_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelectRulesMember1}
         * @return a {@link CustomFieldDefinitionMultiSelectRulesMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionMultiSelectRulesMember1 getCustomFieldDefinitionMultiSelectRulesMember1() {
            return this.customFieldDefinitionMultiSelectRulesMember1;
        }
        /**
         * Gets the CustomFieldDefinitionMultiSelect_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelectRulesMember2}
         * @return a {@link CustomFieldDefinitionMultiSelectRulesMember2}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionMultiSelectRulesMember2 getCustomFieldDefinitionMultiSelectRulesMember2() {
            return this.customFieldDefinitionMultiSelectRulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionMultiSelectRulesMember1() != null || this.getCustomFieldDefinitionMultiSelectRulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionMultiSelectRulesMember1(), this.getCustomFieldDefinitionMultiSelectRulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionMultiSelectRulesMember1(), this.getCustomFieldDefinitionMultiSelectRulesMember2());
        }
        /**
         * Sets the CustomFieldDefinitionMultiSelect_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelectRulesMember1}
         * @param value Value to set for the CustomFieldDefinitionMultiSelect_rulesMember1 property.
         */
        public void setCustomFieldDefinitionMultiSelectRulesMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelectRulesMember1 value) {
            this.customFieldDefinitionMultiSelectRulesMember1 = value;
        }
        /**
         * Sets the CustomFieldDefinitionMultiSelect_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelectRulesMember2}
         * @param value Value to set for the CustomFieldDefinitionMultiSelect_rulesMember2 property.
         */
        public void setCustomFieldDefinitionMultiSelectRulesMember2(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelectRulesMember2 value) {
            this.customFieldDefinitionMultiSelectRulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionMultiSelectVisibleWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionMultiSelectVisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionMultiSelectVisibleWhenMember1}
         */
        private CustomFieldDefinitionMultiSelectVisibleWhenMember1 customFieldDefinitionMultiSelectVisibleWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionMultiSelectVisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionMultiSelectVisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionMultiSelectVisibleWhen result = new CustomFieldDefinitionMultiSelectVisibleWhen();
            result.setCustomFieldDefinitionMultiSelectVisibleWhenMember1(new CustomFieldDefinitionMultiSelectVisibleWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionMultiSelect_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelectVisibleWhenMember1}
         * @return a {@link CustomFieldDefinitionMultiSelectVisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionMultiSelectVisibleWhenMember1 getCustomFieldDefinitionMultiSelectVisibleWhenMember1() {
            return this.customFieldDefinitionMultiSelectVisibleWhenMember1;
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
            if (this.getCustomFieldDefinitionMultiSelectVisibleWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionMultiSelectVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionMultiSelectVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionMultiSelect_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionMultiSelectVisibleWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionMultiSelect_visibleWhenMember1 property.
         */
        public void setCustomFieldDefinitionMultiSelectVisibleWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionMultiSelectVisibleWhenMember1 value) {
            this.customFieldDefinitionMultiSelectVisibleWhenMember1 = value;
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
