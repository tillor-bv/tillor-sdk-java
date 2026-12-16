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
public class DefinitionsPatchRequestBodyDefinitionMember8 implements AdditionalDataHolder, Parsable {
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
    private DefinitionsPatchRequestBodyDefinitionMember8Config config;
    /**
     * The description property
     */
    private DefinitionsPatchRequestBodyDefinitionMember8Description description;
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
    private DefinitionsPatchRequestBodyDefinitionMember8Layout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private DefinitionsPatchRequestBodyDefinitionMember8RequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<DefinitionsPatchRequestBodyDefinitionMember8Rules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private DefinitionsPatchRequestBodyDefinitionMember8VisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember8} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember8() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember8 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember8();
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8Config}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember8Config getConfig() {
        return this.config;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8Description}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember8Description getDescription() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember8Config::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember8Description::createFromDiscriminatorValue)); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember8Layout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember8RequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(DefinitionsPatchRequestBodyDefinitionMember8Rules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember8VisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8Layout}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember8Layout getLayout() {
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhen}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember8RequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<DefinitionsPatchRequestBodyDefinitionMember8Rules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DefinitionsPatchRequestBodyDefinitionMember8Rules> getRules() {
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhen}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember8VisibleWhen getVisibleWhen() {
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
    public void setConfig(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8Config value) {
        this.config = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8Description value) {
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
    public void setLayout(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8Layout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8RequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<DefinitionsPatchRequestBodyDefinitionMember8Rules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8VisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember8Description implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1 definitionsPatchRequestBodyDefinitionMember8DescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8Description}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember8Description createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember8Description result = new DefinitionsPatchRequestBodyDefinitionMember8Description();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1(new DefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember8_descriptionMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1 getDefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember8DescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1());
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
                writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1());
            }
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember8_descriptionMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember8_descriptionMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8DescriptionMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember8DescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1}, {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember8RequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1 definitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2}
         */
        private DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2 definitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember8RequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember8RequiredWhen result = new DefinitionsPatchRequestBodyDefinitionMember8RequiredWhen();
            result.setDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1(new DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1());
            result.setDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2(new DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2());
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember8_requiredWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1 getDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember8_requiredWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2 getDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2() {
            return this.definitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1() != null || this.getDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2());
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember8_requiredWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember8_requiredWhenMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember8RequiredWhenMember1 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember8_requiredWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember8_requiredWhenMember2 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2 value) {
            this.definitionsPatchRequestBodyDefinitionMember8RequiredWhenMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember8RulesMember1}, {@link DefinitionsPatchRequestBodyDefinitionMember8RulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember8Rules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RulesMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember8RulesMember1 definitionsPatchRequestBodyDefinitionMember8RulesMember1;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RulesMember2}
         */
        private DefinitionsPatchRequestBodyDefinitionMember8RulesMember2 definitionsPatchRequestBodyDefinitionMember8RulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8Rules}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember8Rules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember8Rules result = new DefinitionsPatchRequestBodyDefinitionMember8Rules();
            result.setDefinitionsPatchRequestBodyDefinitionMember8RulesMember1(new DefinitionsPatchRequestBodyDefinitionMember8RulesMember1());
            result.setDefinitionsPatchRequestBodyDefinitionMember8RulesMember2(new DefinitionsPatchRequestBodyDefinitionMember8RulesMember2());
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember8_rulesMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RulesMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8RulesMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember8RulesMember1 getDefinitionsPatchRequestBodyDefinitionMember8RulesMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember8RulesMember1;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember8_rulesMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RulesMember2}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8RulesMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember8RulesMember2 getDefinitionsPatchRequestBodyDefinitionMember8RulesMember2() {
            return this.definitionsPatchRequestBodyDefinitionMember8RulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember8RulesMember1() != null || this.getDefinitionsPatchRequestBodyDefinitionMember8RulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember8RulesMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember8RulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember8RulesMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember8RulesMember2());
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember8_rulesMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RulesMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember8_rulesMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember8RulesMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8RulesMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember8RulesMember1 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember8_rulesMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8RulesMember2}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember8_rulesMember2 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember8RulesMember2(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8RulesMember2 value) {
            this.definitionsPatchRequestBodyDefinitionMember8RulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1}, {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember8VisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1 definitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2}
         */
        private DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2 definitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember8VisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember8VisibleWhen result = new DefinitionsPatchRequestBodyDefinitionMember8VisibleWhen();
            result.setDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1(new DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1());
            result.setDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2(new DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2());
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember8_visibleWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1 getDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember8_visibleWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2 getDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2() {
            return this.definitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1() != null || this.getDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2());
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember8_visibleWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember8_visibleWhenMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember8VisibleWhenMember1 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember8_visibleWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember8_visibleWhenMember2 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2 value) {
            this.definitionsPatchRequestBodyDefinitionMember8VisibleWhenMember2 = value;
        }
    }
}
