package eu.tillor.sdk.generated.orgs.item.automations.apioperations;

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
public class ApiOperationsParameters implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The description property
     */
    private ApiOperationsParametersDescription description;
    /**
     * The enum property
     */
    private ApiOperationsParametersEnum enumEscaped;
    /**
     * The in property
     */
    private ApiOperationsParametersIn in;
    /**
     * The name property
     */
    private String name;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The schemaType property
     */
    private String schemaType;
    /**
     * Instantiates a new {@link ApiOperationsParameters} and sets the default values.
     */
    public ApiOperationsParameters() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiOperationsParameters}
     */
    @jakarta.annotation.Nonnull
    public static ApiOperationsParameters createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiOperationsParameters();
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
     * Gets the description property value. The description property
     * @return a {@link ApiOperationsParametersDescription}
     */
    @jakarta.annotation.Nullable
    public ApiOperationsParametersDescription getDescription() {
        return this.description;
    }
    /**
     * Gets the enum property value. The enum property
     * @return a {@link ApiOperationsParametersEnum}
     */
    @jakarta.annotation.Nullable
    public ApiOperationsParametersEnum getEnum() {
        return this.enumEscaped;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(ApiOperationsParametersDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("enum", (n) -> { this.setEnum(n.getObjectValue(ApiOperationsParametersEnum::createFromDiscriminatorValue)); });
        deserializerMap.put("in", (n) -> { this.setIn(n.getEnumValue(ApiOperationsParametersIn::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("schemaType", (n) -> { this.setSchemaType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the in property value. The in property
     * @return a {@link ApiOperationsParametersIn}
     */
    @jakarta.annotation.Nullable
    public ApiOperationsParametersIn getIn() {
        return this.in;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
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
     * Gets the schemaType property value. The schemaType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSchemaType() {
        return this.schemaType;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("description", this.getDescription());
        writer.writeObjectValue("enum", this.getEnum());
        writer.writeEnumValue("in", this.getIn());
        writer.writeStringValue("name", this.getName());
        writer.writeBooleanValue("required", this.getRequired());
        writer.writeStringValue("schemaType", this.getSchemaType());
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
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final ApiOperationsParametersDescription value) {
        this.description = value;
    }
    /**
     * Sets the enum property value. The enum property
     * @param value Value to set for the enum property.
     */
    public void setEnum(@jakarta.annotation.Nullable final ApiOperationsParametersEnum value) {
        this.enumEscaped = value;
    }
    /**
     * Sets the in property value. The in property
     * @param value Value to set for the in property.
     */
    public void setIn(@jakarta.annotation.Nullable final ApiOperationsParametersIn value) {
        this.in = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the required property value. The required property
     * @param value Value to set for the required property.
     */
    public void setRequired(@jakarta.annotation.Nullable final Boolean value) {
        this.required = value;
    }
    /**
     * Sets the schemaType property value. The schemaType property
     * @param value Value to set for the schemaType property.
     */
    public void setSchemaType(@jakarta.annotation.Nullable final String value) {
        this.schemaType = value;
    }
    /**
     * Composed type wrapper for classes {@link ApiOperationsParametersDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiOperationsParametersDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiOperationsParametersDescriptionMember1}
         */
        private ApiOperationsParametersDescriptionMember1 apiOperationsParametersDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiOperationsParametersDescription}
         */
        @jakarta.annotation.Nonnull
        public static ApiOperationsParametersDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiOperationsParametersDescription result = new ApiOperationsParametersDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setApiOperationsParametersDescriptionMember1(new ApiOperationsParametersDescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the apiOperations_parameters_descriptionMember1 property value. Composed type representation for type {@link ApiOperationsParametersDescriptionMember1}
         * @return a {@link ApiOperationsParametersDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public ApiOperationsParametersDescriptionMember1 getApiOperationsParametersDescriptionMember1() {
            return this.apiOperationsParametersDescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiOperationsParametersDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiOperationsParametersDescriptionMember1());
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
                writer.writeObjectValue(null, this.getApiOperationsParametersDescriptionMember1());
            }
        }
        /**
         * Sets the apiOperations_parameters_descriptionMember1 property value. Composed type representation for type {@link ApiOperationsParametersDescriptionMember1}
         * @param value Value to set for the apiOperations_parameters_descriptionMember1 property.
         */
        public void setApiOperationsParametersDescriptionMember1(@jakarta.annotation.Nullable final ApiOperationsParametersDescriptionMember1 value) {
            this.apiOperationsParametersDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link ApiOperationsParametersEnumMember1}, {@link java.util.List<String>}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiOperationsParametersEnum implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiOperationsParametersEnumMember1}
         */
        private ApiOperationsParametersEnumMember1 apiOperationsParametersEnumMember1;
        /**
         * Composed type representation for type {@link java.util.List<String>}
         */
        private java.util.List<String> string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiOperationsParametersEnum}
         */
        @jakarta.annotation.Nonnull
        public static ApiOperationsParametersEnum createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiOperationsParametersEnum result = new ApiOperationsParametersEnum();
            if (parseNode.getCollectionOfPrimitiveValues(String.class) != null) {
                result.setString(parseNode.getCollectionOfPrimitiveValues(String.class));
            } else {
                result.setApiOperationsParametersEnumMember1(new ApiOperationsParametersEnumMember1());
            }
            return result;
        }
        /**
         * Gets the apiOperations_parameters_enumMember1 property value. Composed type representation for type {@link ApiOperationsParametersEnumMember1}
         * @return a {@link ApiOperationsParametersEnumMember1}
         */
        @jakarta.annotation.Nullable
        public ApiOperationsParametersEnumMember1 getApiOperationsParametersEnumMember1() {
            return this.apiOperationsParametersEnumMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiOperationsParametersEnumMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiOperationsParametersEnumMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link java.util.List<String>}
         * @return a {@link java.util.List<String>}
         */
        @jakarta.annotation.Nullable
        public java.util.List<String> getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeCollectionOfPrimitiveValues(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getApiOperationsParametersEnumMember1());
            }
        }
        /**
         * Sets the apiOperations_parameters_enumMember1 property value. Composed type representation for type {@link ApiOperationsParametersEnumMember1}
         * @param value Value to set for the apiOperations_parameters_enumMember1 property.
         */
        public void setApiOperationsParametersEnumMember1(@jakarta.annotation.Nullable final ApiOperationsParametersEnumMember1 value) {
            this.apiOperationsParametersEnumMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link java.util.List<String>}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final java.util.List<String> value) {
            this.string = value;
        }
    }
}
