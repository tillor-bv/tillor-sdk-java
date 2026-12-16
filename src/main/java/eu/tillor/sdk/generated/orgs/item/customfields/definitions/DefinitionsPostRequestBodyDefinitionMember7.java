package eu.tillor.sdk.generated.orgs.item.customfields.definitions;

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
public class DefinitionsPostRequestBodyDefinitionMember7 implements AdditionalDataHolder, Parsable {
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
    private DefinitionsPostRequestBodyDefinitionMember7Config config;
    /**
     * The description property
     */
    private DefinitionsPostRequestBodyDefinitionMember7Description description;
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
    private DefinitionsPostRequestBodyDefinitionMember7Layout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private DefinitionsPostRequestBodyDefinitionMember7RequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<DefinitionsPostRequestBodyDefinitionMember7Rules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private DefinitionsPostRequestBodyDefinitionMember7VisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link DefinitionsPostRequestBodyDefinitionMember7} and sets the default values.
     */
    public DefinitionsPostRequestBodyDefinitionMember7() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember7}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPostRequestBodyDefinitionMember7 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPostRequestBodyDefinitionMember7();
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
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember7Config}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinitionMember7Config getConfig() {
        return this.config;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember7Description}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinitionMember7Description getDescription() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(DefinitionsPostRequestBodyDefinitionMember7Config::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(DefinitionsPostRequestBodyDefinitionMember7Description::createFromDiscriminatorValue)); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(DefinitionsPostRequestBodyDefinitionMember7Layout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(DefinitionsPostRequestBodyDefinitionMember7RequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(DefinitionsPostRequestBodyDefinitionMember7Rules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(DefinitionsPostRequestBodyDefinitionMember7VisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember7Layout}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinitionMember7Layout getLayout() {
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
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhen}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinitionMember7RequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<DefinitionsPostRequestBodyDefinitionMember7Rules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DefinitionsPostRequestBodyDefinitionMember7Rules> getRules() {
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
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhen}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinitionMember7VisibleWhen getVisibleWhen() {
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
    public void setConfig(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7Config value) {
        this.config = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7Description value) {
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
    public void setLayout(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7Layout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7RequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<DefinitionsPostRequestBodyDefinitionMember7Rules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7VisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPostRequestBodyDefinitionMember7DescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPostRequestBodyDefinitionMember7Description implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7DescriptionMember1}
         */
        private DefinitionsPostRequestBodyDefinitionMember7DescriptionMember1 definitionsPostRequestBodyDefinitionMember7DescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7Description}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPostRequestBodyDefinitionMember7Description createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPostRequestBodyDefinitionMember7Description result = new DefinitionsPostRequestBodyDefinitionMember7Description();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDefinitionsPostRequestBodyDefinitionMember7DescriptionMember1(new DefinitionsPostRequestBodyDefinitionMember7DescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember7_descriptionMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7DescriptionMember1}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7DescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember7DescriptionMember1 getDefinitionsPostRequestBodyDefinitionMember7DescriptionMember1() {
            return this.definitionsPostRequestBodyDefinitionMember7DescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPostRequestBodyDefinitionMember7DescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPostRequestBodyDefinitionMember7DescriptionMember1());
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
                writer.writeObjectValue(null, this.getDefinitionsPostRequestBodyDefinitionMember7DescriptionMember1());
            }
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember7_descriptionMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7DescriptionMember1}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember7_descriptionMember1 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember7DescriptionMember1(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7DescriptionMember1 value) {
            this.definitionsPostRequestBodyDefinitionMember7DescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1}, {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPostRequestBodyDefinitionMember7RequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1}
         */
        private DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1 definitionsPostRequestBodyDefinitionMember7RequiredWhenMember1;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2}
         */
        private DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2 definitionsPostRequestBodyDefinitionMember7RequiredWhenMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPostRequestBodyDefinitionMember7RequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPostRequestBodyDefinitionMember7RequiredWhen result = new DefinitionsPostRequestBodyDefinitionMember7RequiredWhen();
            result.setDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1(new DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1());
            result.setDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2(new DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2());
            return result;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember7_requiredWhenMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1 getDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1() {
            return this.definitionsPostRequestBodyDefinitionMember7RequiredWhenMember1;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember7_requiredWhenMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2 getDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2() {
            return this.definitionsPostRequestBodyDefinitionMember7RequiredWhenMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1() != null || this.getDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1(), this.getDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1(), this.getDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2());
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember7_requiredWhenMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember7_requiredWhenMember1 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember1 value) {
            this.definitionsPostRequestBodyDefinitionMember7RequiredWhenMember1 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember7_requiredWhenMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember7_requiredWhenMember2 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7RequiredWhenMember2 value) {
            this.definitionsPostRequestBodyDefinitionMember7RequiredWhenMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPostRequestBodyDefinitionMember7RulesMember1}, {@link DefinitionsPostRequestBodyDefinitionMember7RulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPostRequestBodyDefinitionMember7Rules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RulesMember1}
         */
        private DefinitionsPostRequestBodyDefinitionMember7RulesMember1 definitionsPostRequestBodyDefinitionMember7RulesMember1;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RulesMember2}
         */
        private DefinitionsPostRequestBodyDefinitionMember7RulesMember2 definitionsPostRequestBodyDefinitionMember7RulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7Rules}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPostRequestBodyDefinitionMember7Rules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPostRequestBodyDefinitionMember7Rules result = new DefinitionsPostRequestBodyDefinitionMember7Rules();
            result.setDefinitionsPostRequestBodyDefinitionMember7RulesMember1(new DefinitionsPostRequestBodyDefinitionMember7RulesMember1());
            result.setDefinitionsPostRequestBodyDefinitionMember7RulesMember2(new DefinitionsPostRequestBodyDefinitionMember7RulesMember2());
            return result;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember7_rulesMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RulesMember1}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7RulesMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember7RulesMember1 getDefinitionsPostRequestBodyDefinitionMember7RulesMember1() {
            return this.definitionsPostRequestBodyDefinitionMember7RulesMember1;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember7_rulesMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RulesMember2}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7RulesMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember7RulesMember2 getDefinitionsPostRequestBodyDefinitionMember7RulesMember2() {
            return this.definitionsPostRequestBodyDefinitionMember7RulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPostRequestBodyDefinitionMember7RulesMember1() != null || this.getDefinitionsPostRequestBodyDefinitionMember7RulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPostRequestBodyDefinitionMember7RulesMember1(), this.getDefinitionsPostRequestBodyDefinitionMember7RulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPostRequestBodyDefinitionMember7RulesMember1(), this.getDefinitionsPostRequestBodyDefinitionMember7RulesMember2());
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember7_rulesMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RulesMember1}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember7_rulesMember1 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember7RulesMember1(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7RulesMember1 value) {
            this.definitionsPostRequestBodyDefinitionMember7RulesMember1 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember7_rulesMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7RulesMember2}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember7_rulesMember2 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember7RulesMember2(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7RulesMember2 value) {
            this.definitionsPostRequestBodyDefinitionMember7RulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1}, {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPostRequestBodyDefinitionMember7VisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1}
         */
        private DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1 definitionsPostRequestBodyDefinitionMember7VisibleWhenMember1;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2}
         */
        private DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2 definitionsPostRequestBodyDefinitionMember7VisibleWhenMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPostRequestBodyDefinitionMember7VisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPostRequestBodyDefinitionMember7VisibleWhen result = new DefinitionsPostRequestBodyDefinitionMember7VisibleWhen();
            result.setDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1(new DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1());
            result.setDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2(new DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2());
            return result;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember7_visibleWhenMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1 getDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1() {
            return this.definitionsPostRequestBodyDefinitionMember7VisibleWhenMember1;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember7_visibleWhenMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2 getDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2() {
            return this.definitionsPostRequestBodyDefinitionMember7VisibleWhenMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1() != null || this.getDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1(), this.getDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1(), this.getDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2());
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember7_visibleWhenMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember7_visibleWhenMember1 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember1 value) {
            this.definitionsPostRequestBodyDefinitionMember7VisibleWhenMember1 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember7_visibleWhenMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember7_visibleWhenMember2 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember7VisibleWhenMember2 value) {
            this.definitionsPostRequestBodyDefinitionMember7VisibleWhenMember2 = value;
        }
    }
}
