package eu.tillor.sdk.generated.orgs.item.customfields.definitions.item;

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
public class DefinitionsPatchRequestBodyDefinitionMember6 implements AdditionalDataHolder, Parsable {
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
    private DefinitionsPatchRequestBodyDefinitionMember6Config config;
    /**
     * The description property
     */
    private DefinitionsPatchRequestBodyDefinitionMember6Description description;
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
    private DefinitionsPatchRequestBodyDefinitionMember6Layout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private DefinitionsPatchRequestBodyDefinitionMember6RequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<DefinitionsPatchRequestBodyDefinitionMember6Rules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private DefinitionsPatchRequestBodyDefinitionMember6VisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember6} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember6() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember6 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember6();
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6Config}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember6Config getConfig() {
        return this.config;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6Description}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember6Description getDescription() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember6Config::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember6Description::createFromDiscriminatorValue)); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember6Layout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember6RequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(DefinitionsPatchRequestBodyDefinitionMember6Rules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember6VisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6Layout}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember6Layout getLayout() {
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhen}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember6RequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<DefinitionsPatchRequestBodyDefinitionMember6Rules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DefinitionsPatchRequestBodyDefinitionMember6Rules> getRules() {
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhen}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember6VisibleWhen getVisibleWhen() {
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
        writer.writeObjectValue("description", this.getDescription());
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
    public void setConfig(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6Config value) {
        this.config = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6Description value) {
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
    public void setLayout(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6Layout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6RequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<DefinitionsPatchRequestBodyDefinitionMember6Rules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6VisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember6Description implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1 definitionsPatchRequestBodyDefinitionMember6DescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6Description}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember6Description createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember6Description result = new DefinitionsPatchRequestBodyDefinitionMember6Description();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1(new DefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember6_descriptionMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1 getDefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember6DescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1());
            }
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember6_descriptionMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember6_descriptionMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6DescriptionMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember6DescriptionMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1}, {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember6RequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1 definitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2}
         */
        private DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2 definitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember6RequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember6RequiredWhen result = new DefinitionsPatchRequestBodyDefinitionMember6RequiredWhen();
            result.setDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1(new DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1());
            result.setDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2(new DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2());
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember6_requiredWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1 getDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember6_requiredWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2 getDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2() {
            return this.definitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1() != null || this.getDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2());
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember6_requiredWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember6_requiredWhenMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember6RequiredWhenMember1 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember6_requiredWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember6_requiredWhenMember2 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2 value) {
            this.definitionsPatchRequestBodyDefinitionMember6RequiredWhenMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember6RulesMember1}, {@link DefinitionsPatchRequestBodyDefinitionMember6RulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember6Rules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RulesMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember6RulesMember1 definitionsPatchRequestBodyDefinitionMember6RulesMember1;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RulesMember2}
         */
        private DefinitionsPatchRequestBodyDefinitionMember6RulesMember2 definitionsPatchRequestBodyDefinitionMember6RulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6Rules}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember6Rules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember6Rules result = new DefinitionsPatchRequestBodyDefinitionMember6Rules();
            result.setDefinitionsPatchRequestBodyDefinitionMember6RulesMember1(new DefinitionsPatchRequestBodyDefinitionMember6RulesMember1());
            result.setDefinitionsPatchRequestBodyDefinitionMember6RulesMember2(new DefinitionsPatchRequestBodyDefinitionMember6RulesMember2());
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember6_rulesMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RulesMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6RulesMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember6RulesMember1 getDefinitionsPatchRequestBodyDefinitionMember6RulesMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember6RulesMember1;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember6_rulesMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RulesMember2}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6RulesMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember6RulesMember2 getDefinitionsPatchRequestBodyDefinitionMember6RulesMember2() {
            return this.definitionsPatchRequestBodyDefinitionMember6RulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember6RulesMember1() != null || this.getDefinitionsPatchRequestBodyDefinitionMember6RulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember6RulesMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember6RulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember6RulesMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember6RulesMember2());
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember6_rulesMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RulesMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember6_rulesMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember6RulesMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6RulesMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember6RulesMember1 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember6_rulesMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6RulesMember2}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember6_rulesMember2 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember6RulesMember2(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6RulesMember2 value) {
            this.definitionsPatchRequestBodyDefinitionMember6RulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1}, {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember6VisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1 definitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2}
         */
        private DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2 definitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember6VisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember6VisibleWhen result = new DefinitionsPatchRequestBodyDefinitionMember6VisibleWhen();
            result.setDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1(new DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1());
            result.setDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2(new DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2());
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember6_visibleWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1 getDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember6_visibleWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2 getDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2() {
            return this.definitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1() != null || this.getDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2());
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember6_visibleWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember6_visibleWhenMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember6VisibleWhenMember1 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember6_visibleWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember6_visibleWhenMember2 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2 value) {
            this.definitionsPatchRequestBodyDefinitionMember6VisibleWhenMember2 = value;
        }
    }
}
