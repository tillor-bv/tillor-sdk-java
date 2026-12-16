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
public class DefinitionsPatchRequestBodyDefinitionMember5 implements AdditionalDataHolder, Parsable {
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
    private DefinitionsPatchRequestBodyDefinitionMember5Config config;
    /**
     * The description property
     */
    private DefinitionsPatchRequestBodyDefinitionMember5Description description;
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
    private DefinitionsPatchRequestBodyDefinitionMember5Layout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private DefinitionsPatchRequestBodyDefinitionMember5RequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<DefinitionsPatchRequestBodyDefinitionMember5Rules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private DefinitionsPatchRequestBodyDefinitionMember5VisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link DefinitionsPatchRequestBodyDefinitionMember5} and sets the default values.
     */
    public DefinitionsPatchRequestBodyDefinitionMember5() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPatchRequestBodyDefinitionMember5 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPatchRequestBodyDefinitionMember5();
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5Config}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember5Config getConfig() {
        return this.config;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5Description}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember5Description getDescription() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember5Config::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember5Description::createFromDiscriminatorValue)); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember5Layout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember5RequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(DefinitionsPatchRequestBodyDefinitionMember5Rules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(DefinitionsPatchRequestBodyDefinitionMember5VisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5Layout}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember5Layout getLayout() {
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhen}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember5RequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<DefinitionsPatchRequestBodyDefinitionMember5Rules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DefinitionsPatchRequestBodyDefinitionMember5Rules> getRules() {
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
     * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhen}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPatchRequestBodyDefinitionMember5VisibleWhen getVisibleWhen() {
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
    public void setConfig(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5Config value) {
        this.config = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5Description value) {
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
    public void setLayout(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5Layout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5RequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<DefinitionsPatchRequestBodyDefinitionMember5Rules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5VisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember5Description implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1 definitionsPatchRequestBodyDefinitionMember5DescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5Description}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember5Description createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember5Description result = new DefinitionsPatchRequestBodyDefinitionMember5Description();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1(new DefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember5_descriptionMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1 getDefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember5DescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1());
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
                writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1());
            }
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember5_descriptionMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember5_descriptionMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5DescriptionMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember5DescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1}, {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember5RequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1 definitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2}
         */
        private DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2 definitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember5RequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember5RequiredWhen result = new DefinitionsPatchRequestBodyDefinitionMember5RequiredWhen();
            result.setDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1(new DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1());
            result.setDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2(new DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2());
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember5_requiredWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1 getDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember5_requiredWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2 getDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2() {
            return this.definitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1() != null || this.getDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2());
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember5_requiredWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember5_requiredWhenMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember5RequiredWhenMember1 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember5_requiredWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember5_requiredWhenMember2 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2 value) {
            this.definitionsPatchRequestBodyDefinitionMember5RequiredWhenMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember5RulesMember1}, {@link DefinitionsPatchRequestBodyDefinitionMember5RulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember5Rules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RulesMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember5RulesMember1 definitionsPatchRequestBodyDefinitionMember5RulesMember1;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RulesMember2}
         */
        private DefinitionsPatchRequestBodyDefinitionMember5RulesMember2 definitionsPatchRequestBodyDefinitionMember5RulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5Rules}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember5Rules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember5Rules result = new DefinitionsPatchRequestBodyDefinitionMember5Rules();
            result.setDefinitionsPatchRequestBodyDefinitionMember5RulesMember1(new DefinitionsPatchRequestBodyDefinitionMember5RulesMember1());
            result.setDefinitionsPatchRequestBodyDefinitionMember5RulesMember2(new DefinitionsPatchRequestBodyDefinitionMember5RulesMember2());
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember5_rulesMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RulesMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5RulesMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember5RulesMember1 getDefinitionsPatchRequestBodyDefinitionMember5RulesMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember5RulesMember1;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember5_rulesMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RulesMember2}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5RulesMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember5RulesMember2 getDefinitionsPatchRequestBodyDefinitionMember5RulesMember2() {
            return this.definitionsPatchRequestBodyDefinitionMember5RulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember5RulesMember1() != null || this.getDefinitionsPatchRequestBodyDefinitionMember5RulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember5RulesMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember5RulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember5RulesMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember5RulesMember2());
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember5_rulesMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RulesMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember5_rulesMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember5RulesMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5RulesMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember5RulesMember1 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember5_rulesMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5RulesMember2}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember5_rulesMember2 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember5RulesMember2(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5RulesMember2 value) {
            this.definitionsPatchRequestBodyDefinitionMember5RulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1}, {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPatchRequestBodyDefinitionMember5VisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1}
         */
        private DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1 definitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1;
        /**
         * Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2}
         */
        private DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2 definitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPatchRequestBodyDefinitionMember5VisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPatchRequestBodyDefinitionMember5VisibleWhen result = new DefinitionsPatchRequestBodyDefinitionMember5VisibleWhen();
            result.setDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1(new DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1());
            result.setDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2(new DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2());
            return result;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember5_visibleWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1 getDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1() {
            return this.definitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1;
        }
        /**
         * Gets the DefinitionsPatchRequestBody_definitionMember5_visibleWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2}
         * @return a {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2 getDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2() {
            return this.definitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1() != null || this.getDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1(), this.getDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2());
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember5_visibleWhenMember1 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember5_visibleWhenMember1 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1 value) {
            this.definitionsPatchRequestBodyDefinitionMember5VisibleWhenMember1 = value;
        }
        /**
         * Sets the DefinitionsPatchRequestBody_definitionMember5_visibleWhenMember2 property value. Composed type representation for type {@link DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2}
         * @param value Value to set for the DefinitionsPatchRequestBody_definitionMember5_visibleWhenMember2 property.
         */
        public void setDefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2(@jakarta.annotation.Nullable final DefinitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2 value) {
            this.definitionsPatchRequestBodyDefinitionMember5VisibleWhenMember2 = value;
        }
    }
}
