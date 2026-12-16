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
public class ApiOperationsResponseFields implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The enum property
     */
    private ApiOperationsResponseFieldsEnum enumEscaped;
    /**
     * The path property
     */
    private String path;
    /**
     * The schemaType property
     */
    private String schemaType;
    /**
     * Instantiates a new {@link ApiOperationsResponseFields} and sets the default values.
     */
    public ApiOperationsResponseFields() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiOperationsResponseFields}
     */
    @jakarta.annotation.Nonnull
    public static ApiOperationsResponseFields createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiOperationsResponseFields();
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
     * Gets the enum property value. The enum property
     * @return a {@link ApiOperationsResponseFieldsEnum}
     */
    @jakarta.annotation.Nullable
    public ApiOperationsResponseFieldsEnum getEnum() {
        return this.enumEscaped;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("enum", (n) -> { this.setEnum(n.getObjectValue(ApiOperationsResponseFieldsEnum::createFromDiscriminatorValue)); });
        deserializerMap.put("path", (n) -> { this.setPath(n.getStringValue()); });
        deserializerMap.put("schemaType", (n) -> { this.setSchemaType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the path property value. The path property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPath() {
        return this.path;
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
        writer.writeObjectValue("enum", this.getEnum());
        writer.writeStringValue("path", this.getPath());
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
     * Sets the enum property value. The enum property
     * @param value Value to set for the enum property.
     */
    public void setEnum(@jakarta.annotation.Nullable final ApiOperationsResponseFieldsEnum value) {
        this.enumEscaped = value;
    }
    /**
     * Sets the path property value. The path property
     * @param value Value to set for the path property.
     */
    public void setPath(@jakarta.annotation.Nullable final String value) {
        this.path = value;
    }
    /**
     * Sets the schemaType property value. The schemaType property
     * @param value Value to set for the schemaType property.
     */
    public void setSchemaType(@jakarta.annotation.Nullable final String value) {
        this.schemaType = value;
    }
    /**
     * Composed type wrapper for classes {@link ApiOperationsResponseFieldsEnumMember1}, {@link java.util.List<String>}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiOperationsResponseFieldsEnum implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiOperationsResponseFieldsEnumMember1}
         */
        private ApiOperationsResponseFieldsEnumMember1 apiOperationsResponseFieldsEnumMember1;
        /**
         * Composed type representation for type {@link java.util.List<String>}
         */
        private java.util.List<String> string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiOperationsResponseFieldsEnum}
         */
        @jakarta.annotation.Nonnull
        public static ApiOperationsResponseFieldsEnum createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiOperationsResponseFieldsEnum result = new ApiOperationsResponseFieldsEnum();
            if (parseNode.getCollectionOfPrimitiveValues(String.class) != null) {
                result.setString(parseNode.getCollectionOfPrimitiveValues(String.class));
            } else {
                result.setApiOperationsResponseFieldsEnumMember1(new ApiOperationsResponseFieldsEnumMember1());
            }
            return result;
        }
        /**
         * Gets the apiOperations_responseFields_enumMember1 property value. Composed type representation for type {@link ApiOperationsResponseFieldsEnumMember1}
         * @return a {@link ApiOperationsResponseFieldsEnumMember1}
         */
        @jakarta.annotation.Nullable
        public ApiOperationsResponseFieldsEnumMember1 getApiOperationsResponseFieldsEnumMember1() {
            return this.apiOperationsResponseFieldsEnumMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiOperationsResponseFieldsEnumMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiOperationsResponseFieldsEnumMember1());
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
                writer.writeObjectValue(null, this.getApiOperationsResponseFieldsEnumMember1());
            }
        }
        /**
         * Sets the apiOperations_responseFields_enumMember1 property value. Composed type representation for type {@link ApiOperationsResponseFieldsEnumMember1}
         * @param value Value to set for the apiOperations_responseFields_enumMember1 property.
         */
        public void setApiOperationsResponseFieldsEnumMember1(@jakarta.annotation.Nullable final ApiOperationsResponseFieldsEnumMember1 value) {
            this.apiOperationsResponseFieldsEnumMember1 = value;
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
