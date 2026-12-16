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
public class ApiOperationsBodyFields implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The description property
     */
    private ApiOperationsBodyFieldsDescription description;
    /**
     * The enum property
     */
    private ApiOperationsBodyFieldsEnum enumEscaped;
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
     * Instantiates a new {@link ApiOperationsBodyFields} and sets the default values.
     */
    public ApiOperationsBodyFields() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiOperationsBodyFields}
     */
    @jakarta.annotation.Nonnull
    public static ApiOperationsBodyFields createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiOperationsBodyFields();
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
     * @return a {@link ApiOperationsBodyFieldsDescription}
     */
    @jakarta.annotation.Nullable
    public ApiOperationsBodyFieldsDescription getDescription() {
        return this.description;
    }
    /**
     * Gets the enum property value. The enum property
     * @return a {@link ApiOperationsBodyFieldsEnum}
     */
    @jakarta.annotation.Nullable
    public ApiOperationsBodyFieldsEnum getEnum() {
        return this.enumEscaped;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(ApiOperationsBodyFieldsDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("enum", (n) -> { this.setEnum(n.getObjectValue(ApiOperationsBodyFieldsEnum::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("schemaType", (n) -> { this.setSchemaType(n.getStringValue()); });
        return deserializerMap;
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
    public void setDescription(@jakarta.annotation.Nullable final ApiOperationsBodyFieldsDescription value) {
        this.description = value;
    }
    /**
     * Sets the enum property value. The enum property
     * @param value Value to set for the enum property.
     */
    public void setEnum(@jakarta.annotation.Nullable final ApiOperationsBodyFieldsEnum value) {
        this.enumEscaped = value;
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
     * Composed type wrapper for classes {@link ApiOperationsBodyFieldsDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiOperationsBodyFieldsDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiOperationsBodyFieldsDescriptionMember1}
         */
        private ApiOperationsBodyFieldsDescriptionMember1 apiOperationsBodyFieldsDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiOperationsBodyFieldsDescription}
         */
        @jakarta.annotation.Nonnull
        public static ApiOperationsBodyFieldsDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiOperationsBodyFieldsDescription result = new ApiOperationsBodyFieldsDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setApiOperationsBodyFieldsDescriptionMember1(new ApiOperationsBodyFieldsDescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the apiOperations_bodyFields_descriptionMember1 property value. Composed type representation for type {@link ApiOperationsBodyFieldsDescriptionMember1}
         * @return a {@link ApiOperationsBodyFieldsDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public ApiOperationsBodyFieldsDescriptionMember1 getApiOperationsBodyFieldsDescriptionMember1() {
            return this.apiOperationsBodyFieldsDescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiOperationsBodyFieldsDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiOperationsBodyFieldsDescriptionMember1());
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
                writer.writeObjectValue(null, this.getApiOperationsBodyFieldsDescriptionMember1());
            }
        }
        /**
         * Sets the apiOperations_bodyFields_descriptionMember1 property value. Composed type representation for type {@link ApiOperationsBodyFieldsDescriptionMember1}
         * @param value Value to set for the apiOperations_bodyFields_descriptionMember1 property.
         */
        public void setApiOperationsBodyFieldsDescriptionMember1(@jakarta.annotation.Nullable final ApiOperationsBodyFieldsDescriptionMember1 value) {
            this.apiOperationsBodyFieldsDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link ApiOperationsBodyFieldsEnumMember1}, {@link java.util.List<String>}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiOperationsBodyFieldsEnum implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiOperationsBodyFieldsEnumMember1}
         */
        private ApiOperationsBodyFieldsEnumMember1 apiOperationsBodyFieldsEnumMember1;
        /**
         * Composed type representation for type {@link java.util.List<String>}
         */
        private java.util.List<String> string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiOperationsBodyFieldsEnum}
         */
        @jakarta.annotation.Nonnull
        public static ApiOperationsBodyFieldsEnum createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiOperationsBodyFieldsEnum result = new ApiOperationsBodyFieldsEnum();
            if (parseNode.getCollectionOfPrimitiveValues(String.class) != null) {
                result.setString(parseNode.getCollectionOfPrimitiveValues(String.class));
            } else {
                result.setApiOperationsBodyFieldsEnumMember1(new ApiOperationsBodyFieldsEnumMember1());
            }
            return result;
        }
        /**
         * Gets the apiOperations_bodyFields_enumMember1 property value. Composed type representation for type {@link ApiOperationsBodyFieldsEnumMember1}
         * @return a {@link ApiOperationsBodyFieldsEnumMember1}
         */
        @jakarta.annotation.Nullable
        public ApiOperationsBodyFieldsEnumMember1 getApiOperationsBodyFieldsEnumMember1() {
            return this.apiOperationsBodyFieldsEnumMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiOperationsBodyFieldsEnumMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiOperationsBodyFieldsEnumMember1());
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
                writer.writeObjectValue(null, this.getApiOperationsBodyFieldsEnumMember1());
            }
        }
        /**
         * Sets the apiOperations_bodyFields_enumMember1 property value. Composed type representation for type {@link ApiOperationsBodyFieldsEnumMember1}
         * @param value Value to set for the apiOperations_bodyFields_enumMember1 property.
         */
        public void setApiOperationsBodyFieldsEnumMember1(@jakarta.annotation.Nullable final ApiOperationsBodyFieldsEnumMember1 value) {
            this.apiOperationsBodyFieldsEnumMember1 = value;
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
