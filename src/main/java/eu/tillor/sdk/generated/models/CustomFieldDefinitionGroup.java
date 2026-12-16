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
public class CustomFieldDefinitionGroup implements AdditionalDataHolder, Parsable {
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
    private CustomFieldGroupConfigForCustomFieldDefinitionConfig config;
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
    private CustomFieldDefinitionGroupEntity entity;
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
    private CustomFieldDefinitionGroupLayout layout;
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
    private CustomFieldDefinitionGroupRequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<CustomFieldDefinitionGroupRules> rules;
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
    private CustomFieldDefinitionGroupVisibleWhen visibleWhen;
    /**
     * The writeAccess property
     */
    private CustomFieldAccess writeAccess;
    /**
     * Instantiates a new {@link CustomFieldDefinitionGroup} and sets the default values.
     */
    public CustomFieldDefinitionGroup() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomFieldDefinitionGroup}
     */
    @jakarta.annotation.Nonnull
    public static CustomFieldDefinitionGroup createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomFieldDefinitionGroup();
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
     * @return a {@link CustomFieldGroupConfigForCustomFieldDefinitionConfig}
     */
    @jakarta.annotation.Nullable
    public CustomFieldGroupConfigForCustomFieldDefinitionConfig getConfig() {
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
     * @return a {@link CustomFieldDefinitionGroupEntity}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionGroupEntity getEntity() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(CustomFieldGroupConfigForCustomFieldDefinitionConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("editable", (n) -> { this.setEditable(n.getBooleanValue()); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("entity", (n) -> { this.setEntity(n.getEnumValue(CustomFieldDefinitionGroupEntity::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(CustomFieldDefinitionGroupLayout::createFromDiscriminatorValue)); });
        deserializerMap.put("position", (n) -> { this.setPosition(n.getDoubleValue()); });
        deserializerMap.put("readAccess", (n) -> { this.setReadAccess(n.getObjectValue(CustomFieldAccess::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(CustomFieldDefinitionGroupRequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(CustomFieldDefinitionGroupRules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(CustomFieldDefinitionGroupVisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link CustomFieldDefinitionGroupLayout}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionGroupLayout getLayout() {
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
     * @return a {@link CustomFieldDefinitionGroupRequiredWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionGroupRequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<CustomFieldDefinitionGroupRules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CustomFieldDefinitionGroupRules> getRules() {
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
     * @return a {@link CustomFieldDefinitionGroupVisibleWhen}
     */
    @jakarta.annotation.Nullable
    public CustomFieldDefinitionGroupVisibleWhen getVisibleWhen() {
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
    public void setConfig(@jakarta.annotation.Nullable final CustomFieldGroupConfigForCustomFieldDefinitionConfig value) {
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
    public void setEntity(@jakarta.annotation.Nullable final CustomFieldDefinitionGroupEntity value) {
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
    public void setLayout(@jakarta.annotation.Nullable final CustomFieldDefinitionGroupLayout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionGroupRequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<CustomFieldDefinitionGroupRules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final CustomFieldDefinitionGroupVisibleWhen value) {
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
     * Composed type wrapper for classes {@link CustomFieldDefinitionGroupRequiredWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionGroupRequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionGroupRequiredWhenMember1}
         */
        private CustomFieldDefinitionGroupRequiredWhenMember1 customFieldDefinitionGroupRequiredWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionGroupRequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionGroupRequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionGroupRequiredWhen result = new CustomFieldDefinitionGroupRequiredWhen();
            result.setCustomFieldDefinitionGroupRequiredWhenMember1(new CustomFieldDefinitionGroupRequiredWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionGroup_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionGroupRequiredWhenMember1}
         * @return a {@link CustomFieldDefinitionGroupRequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionGroupRequiredWhenMember1 getCustomFieldDefinitionGroupRequiredWhenMember1() {
            return this.customFieldDefinitionGroupRequiredWhenMember1;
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
            if (this.getCustomFieldDefinitionGroupRequiredWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionGroupRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionGroupRequiredWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionGroup_requiredWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionGroupRequiredWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionGroup_requiredWhenMember1 property.
         */
        public void setCustomFieldDefinitionGroupRequiredWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionGroupRequiredWhenMember1 value) {
            this.customFieldDefinitionGroupRequiredWhenMember1 = value;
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
     * Composed type wrapper for classes {@link CustomFieldDefinitionGroupRulesMember1}, {@link CustomFieldDefinitionGroupRulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionGroupRules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionGroupRulesMember1}
         */
        private CustomFieldDefinitionGroupRulesMember1 customFieldDefinitionGroupRulesMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionGroupRulesMember2}
         */
        private CustomFieldDefinitionGroupRulesMember2 customFieldDefinitionGroupRulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionGroupRules}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionGroupRules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionGroupRules result = new CustomFieldDefinitionGroupRules();
            result.setCustomFieldDefinitionGroupRulesMember1(new CustomFieldDefinitionGroupRulesMember1());
            result.setCustomFieldDefinitionGroupRulesMember2(new CustomFieldDefinitionGroupRulesMember2());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionGroup_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionGroupRulesMember1}
         * @return a {@link CustomFieldDefinitionGroupRulesMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionGroupRulesMember1 getCustomFieldDefinitionGroupRulesMember1() {
            return this.customFieldDefinitionGroupRulesMember1;
        }
        /**
         * Gets the CustomFieldDefinitionGroup_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionGroupRulesMember2}
         * @return a {@link CustomFieldDefinitionGroupRulesMember2}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionGroupRulesMember2 getCustomFieldDefinitionGroupRulesMember2() {
            return this.customFieldDefinitionGroupRulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCustomFieldDefinitionGroupRulesMember1() != null || this.getCustomFieldDefinitionGroupRulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionGroupRulesMember1(), this.getCustomFieldDefinitionGroupRulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionGroupRulesMember1(), this.getCustomFieldDefinitionGroupRulesMember2());
        }
        /**
         * Sets the CustomFieldDefinitionGroup_rulesMember1 property value. Composed type representation for type {@link CustomFieldDefinitionGroupRulesMember1}
         * @param value Value to set for the CustomFieldDefinitionGroup_rulesMember1 property.
         */
        public void setCustomFieldDefinitionGroupRulesMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionGroupRulesMember1 value) {
            this.customFieldDefinitionGroupRulesMember1 = value;
        }
        /**
         * Sets the CustomFieldDefinitionGroup_rulesMember2 property value. Composed type representation for type {@link CustomFieldDefinitionGroupRulesMember2}
         * @param value Value to set for the CustomFieldDefinitionGroup_rulesMember2 property.
         */
        public void setCustomFieldDefinitionGroupRulesMember2(@jakarta.annotation.Nullable final CustomFieldDefinitionGroupRulesMember2 value) {
            this.customFieldDefinitionGroupRulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link CustomFieldDefinitionGroupVisibleWhenMember1}, {@link CustomFieldDefinitionVisibleWhenGroup}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CustomFieldDefinitionGroupVisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CustomFieldDefinitionGroupVisibleWhenMember1}
         */
        private CustomFieldDefinitionGroupVisibleWhenMember1 customFieldDefinitionGroupVisibleWhenMember1;
        /**
         * Composed type representation for type {@link CustomFieldDefinitionVisibleWhenGroup}
         */
        private CustomFieldDefinitionVisibleWhenGroup customFieldDefinitionVisibleWhenGroup;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CustomFieldDefinitionGroupVisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static CustomFieldDefinitionGroupVisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CustomFieldDefinitionGroupVisibleWhen result = new CustomFieldDefinitionGroupVisibleWhen();
            result.setCustomFieldDefinitionGroupVisibleWhenMember1(new CustomFieldDefinitionGroupVisibleWhenMember1());
            result.setCustomFieldDefinitionVisibleWhenGroup(new CustomFieldDefinitionVisibleWhenGroup());
            return result;
        }
        /**
         * Gets the CustomFieldDefinitionGroup_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionGroupVisibleWhenMember1}
         * @return a {@link CustomFieldDefinitionGroupVisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public CustomFieldDefinitionGroupVisibleWhenMember1 getCustomFieldDefinitionGroupVisibleWhenMember1() {
            return this.customFieldDefinitionGroupVisibleWhenMember1;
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
            if (this.getCustomFieldDefinitionGroupVisibleWhenMember1() != null || this.getCustomFieldDefinitionVisibleWhenGroup() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCustomFieldDefinitionGroupVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getCustomFieldDefinitionGroupVisibleWhenMember1(), this.getCustomFieldDefinitionVisibleWhenGroup());
        }
        /**
         * Sets the CustomFieldDefinitionGroup_visibleWhenMember1 property value. Composed type representation for type {@link CustomFieldDefinitionGroupVisibleWhenMember1}
         * @param value Value to set for the CustomFieldDefinitionGroup_visibleWhenMember1 property.
         */
        public void setCustomFieldDefinitionGroupVisibleWhenMember1(@jakarta.annotation.Nullable final CustomFieldDefinitionGroupVisibleWhenMember1 value) {
            this.customFieldDefinitionGroupVisibleWhenMember1 = value;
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
