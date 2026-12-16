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
public class DefinitionsPostRequestBodyDefinitionMember11 implements AdditionalDataHolder, Parsable {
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
    private DefinitionsPostRequestBodyDefinitionMember11Config config;
    /**
     * The description property
     */
    private DefinitionsPostRequestBodyDefinitionMember11Description description;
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
    private DefinitionsPostRequestBodyDefinitionMember11Layout layout;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The requiredWhen property
     */
    private DefinitionsPostRequestBodyDefinitionMember11RequiredWhen requiredWhen;
    /**
     * The rules property
     */
    private java.util.List<DefinitionsPostRequestBodyDefinitionMember11Rules> rules;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibleWhen property
     */
    private DefinitionsPostRequestBodyDefinitionMember11VisibleWhen visibleWhen;
    /**
     * Instantiates a new {@link DefinitionsPostRequestBodyDefinitionMember11} and sets the default values.
     */
    public DefinitionsPostRequestBodyDefinitionMember11() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember11}
     */
    @jakarta.annotation.Nonnull
    public static DefinitionsPostRequestBodyDefinitionMember11 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DefinitionsPostRequestBodyDefinitionMember11();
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
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember11Config}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinitionMember11Config getConfig() {
        return this.config;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember11Description}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinitionMember11Description getDescription() {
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
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(DefinitionsPostRequestBodyDefinitionMember11Config::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(DefinitionsPostRequestBodyDefinitionMember11Description::createFromDiscriminatorValue)); });
        deserializerMap.put("encrypted", (n) -> { this.setEncrypted(n.getBooleanValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getObjectValue(DefinitionsPostRequestBodyDefinitionMember11Layout::createFromDiscriminatorValue)); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("requiredWhen", (n) -> { this.setRequiredWhen(n.getObjectValue(DefinitionsPostRequestBodyDefinitionMember11RequiredWhen::createFromDiscriminatorValue)); });
        deserializerMap.put("rules", (n) -> { this.setRules(n.getCollectionOfObjectValues(DefinitionsPostRequestBodyDefinitionMember11Rules::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibleWhen", (n) -> { this.setVisibleWhen(n.getObjectValue(DefinitionsPostRequestBodyDefinitionMember11VisibleWhen::createFromDiscriminatorValue)); });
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
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember11Layout}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinitionMember11Layout getLayout() {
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
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhen}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinitionMember11RequiredWhen getRequiredWhen() {
        return this.requiredWhen;
    }
    /**
     * Gets the rules property value. The rules property
     * @return a {@link java.util.List<DefinitionsPostRequestBodyDefinitionMember11Rules>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DefinitionsPostRequestBodyDefinitionMember11Rules> getRules() {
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
     * @return a {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhen}
     */
    @jakarta.annotation.Nullable
    public DefinitionsPostRequestBodyDefinitionMember11VisibleWhen getVisibleWhen() {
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
    public void setConfig(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11Config value) {
        this.config = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11Description value) {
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
    public void setLayout(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11Layout value) {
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
    public void setRequiredWhen(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11RequiredWhen value) {
        this.requiredWhen = value;
    }
    /**
     * Sets the rules property value. The rules property
     * @param value Value to set for the rules property.
     */
    public void setRules(@jakarta.annotation.Nullable final java.util.List<DefinitionsPostRequestBodyDefinitionMember11Rules> value) {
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
    public void setVisibleWhen(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11VisibleWhen value) {
        this.visibleWhen = value;
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPostRequestBodyDefinitionMember11DescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPostRequestBodyDefinitionMember11Description implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11DescriptionMember1}
         */
        private DefinitionsPostRequestBodyDefinitionMember11DescriptionMember1 definitionsPostRequestBodyDefinitionMember11DescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11Description}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPostRequestBodyDefinitionMember11Description createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPostRequestBodyDefinitionMember11Description result = new DefinitionsPostRequestBodyDefinitionMember11Description();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDefinitionsPostRequestBodyDefinitionMember11DescriptionMember1(new DefinitionsPostRequestBodyDefinitionMember11DescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember11_descriptionMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11DescriptionMember1}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11DescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember11DescriptionMember1 getDefinitionsPostRequestBodyDefinitionMember11DescriptionMember1() {
            return this.definitionsPostRequestBodyDefinitionMember11DescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPostRequestBodyDefinitionMember11DescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPostRequestBodyDefinitionMember11DescriptionMember1());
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
                writer.writeObjectValue(null, this.getDefinitionsPostRequestBodyDefinitionMember11DescriptionMember1());
            }
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember11_descriptionMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11DescriptionMember1}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember11_descriptionMember1 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember11DescriptionMember1(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11DescriptionMember1 value) {
            this.definitionsPostRequestBodyDefinitionMember11DescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1}, {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPostRequestBodyDefinitionMember11RequiredWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1}
         */
        private DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1 definitionsPostRequestBodyDefinitionMember11RequiredWhenMember1;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2}
         */
        private DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2 definitionsPostRequestBodyDefinitionMember11RequiredWhenMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhen}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPostRequestBodyDefinitionMember11RequiredWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPostRequestBodyDefinitionMember11RequiredWhen result = new DefinitionsPostRequestBodyDefinitionMember11RequiredWhen();
            result.setDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1(new DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1());
            result.setDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2(new DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2());
            return result;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember11_requiredWhenMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1 getDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1() {
            return this.definitionsPostRequestBodyDefinitionMember11RequiredWhenMember1;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember11_requiredWhenMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2 getDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2() {
            return this.definitionsPostRequestBodyDefinitionMember11RequiredWhenMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1() != null || this.getDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1(), this.getDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1(), this.getDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2());
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember11_requiredWhenMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember11_requiredWhenMember1 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember1 value) {
            this.definitionsPostRequestBodyDefinitionMember11RequiredWhenMember1 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember11_requiredWhenMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember11_requiredWhenMember2 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11RequiredWhenMember2 value) {
            this.definitionsPostRequestBodyDefinitionMember11RequiredWhenMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPostRequestBodyDefinitionMember11RulesMember1}, {@link DefinitionsPostRequestBodyDefinitionMember11RulesMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPostRequestBodyDefinitionMember11Rules implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RulesMember1}
         */
        private DefinitionsPostRequestBodyDefinitionMember11RulesMember1 definitionsPostRequestBodyDefinitionMember11RulesMember1;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RulesMember2}
         */
        private DefinitionsPostRequestBodyDefinitionMember11RulesMember2 definitionsPostRequestBodyDefinitionMember11RulesMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11Rules}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPostRequestBodyDefinitionMember11Rules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPostRequestBodyDefinitionMember11Rules result = new DefinitionsPostRequestBodyDefinitionMember11Rules();
            result.setDefinitionsPostRequestBodyDefinitionMember11RulesMember1(new DefinitionsPostRequestBodyDefinitionMember11RulesMember1());
            result.setDefinitionsPostRequestBodyDefinitionMember11RulesMember2(new DefinitionsPostRequestBodyDefinitionMember11RulesMember2());
            return result;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember11_rulesMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RulesMember1}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11RulesMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember11RulesMember1 getDefinitionsPostRequestBodyDefinitionMember11RulesMember1() {
            return this.definitionsPostRequestBodyDefinitionMember11RulesMember1;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember11_rulesMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RulesMember2}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11RulesMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember11RulesMember2 getDefinitionsPostRequestBodyDefinitionMember11RulesMember2() {
            return this.definitionsPostRequestBodyDefinitionMember11RulesMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPostRequestBodyDefinitionMember11RulesMember1() != null || this.getDefinitionsPostRequestBodyDefinitionMember11RulesMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPostRequestBodyDefinitionMember11RulesMember1(), this.getDefinitionsPostRequestBodyDefinitionMember11RulesMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPostRequestBodyDefinitionMember11RulesMember1(), this.getDefinitionsPostRequestBodyDefinitionMember11RulesMember2());
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember11_rulesMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RulesMember1}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember11_rulesMember1 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember11RulesMember1(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11RulesMember1 value) {
            this.definitionsPostRequestBodyDefinitionMember11RulesMember1 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember11_rulesMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11RulesMember2}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember11_rulesMember2 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember11RulesMember2(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11RulesMember2 value) {
            this.definitionsPostRequestBodyDefinitionMember11RulesMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1}, {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DefinitionsPostRequestBodyDefinitionMember11VisibleWhen implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1}
         */
        private DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1 definitionsPostRequestBodyDefinitionMember11VisibleWhenMember1;
        /**
         * Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2}
         */
        private DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2 definitionsPostRequestBodyDefinitionMember11VisibleWhenMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhen}
         */
        @jakarta.annotation.Nonnull
        public static DefinitionsPostRequestBodyDefinitionMember11VisibleWhen createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DefinitionsPostRequestBodyDefinitionMember11VisibleWhen result = new DefinitionsPostRequestBodyDefinitionMember11VisibleWhen();
            result.setDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1(new DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1());
            result.setDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2(new DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2());
            return result;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember11_visibleWhenMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1 getDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1() {
            return this.definitionsPostRequestBodyDefinitionMember11VisibleWhenMember1;
        }
        /**
         * Gets the definitionsPostRequestBody_definitionMember11_visibleWhenMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2}
         * @return a {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2}
         */
        @jakarta.annotation.Nullable
        public DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2 getDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2() {
            return this.definitionsPostRequestBodyDefinitionMember11VisibleWhenMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1() != null || this.getDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1(), this.getDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1(), this.getDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2());
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember11_visibleWhenMember1 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember11_visibleWhenMember1 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember1 value) {
            this.definitionsPostRequestBodyDefinitionMember11VisibleWhenMember1 = value;
        }
        /**
         * Sets the definitionsPostRequestBody_definitionMember11_visibleWhenMember2 property value. Composed type representation for type {@link DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2}
         * @param value Value to set for the definitionsPostRequestBody_definitionMember11_visibleWhenMember2 property.
         */
        public void setDefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2(@jakarta.annotation.Nullable final DefinitionsPostRequestBodyDefinitionMember11VisibleWhenMember2 value) {
            this.definitionsPostRequestBodyDefinitionMember11VisibleWhenMember2 = value;
        }
    }
}
