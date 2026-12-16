package eu.tillor.sdk.generated.orgs.item.customfields.enums.item;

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
public class EnumsPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The description property
     */
    private EnumsPatchRequestBodyDescription description;
    /**
     * The label property
     */
    private String label;
    /**
     * The options property
     */
    private java.util.List<EnumsPatchRequestBodyOptions> options;
    /**
     * Instantiates a new {@link EnumsPatchRequestBody} and sets the default values.
     */
    public EnumsPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EnumsPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static EnumsPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EnumsPatchRequestBody();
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
     * @return a {@link EnumsPatchRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public EnumsPatchRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(EnumsPatchRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("options", (n) -> { this.setOptions(n.getCollectionOfObjectValues(EnumsPatchRequestBodyOptions::createFromDiscriminatorValue)); });
        return deserializerMap;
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
     * Gets the options property value. The options property
     * @return a {@link java.util.List<EnumsPatchRequestBodyOptions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EnumsPatchRequestBodyOptions> getOptions() {
        return this.options;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("description", this.getDescription());
        writer.writeStringValue("label", this.getLabel());
        writer.writeCollectionOfObjectValues("options", this.getOptions());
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
    public void setDescription(@jakarta.annotation.Nullable final EnumsPatchRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the options property value. The options property
     * @param value Value to set for the options property.
     */
    public void setOptions(@jakarta.annotation.Nullable final java.util.List<EnumsPatchRequestBodyOptions> value) {
        this.options = value;
    }
    /**
     * Composed type wrapper for classes {@link EnumsPatchRequestBodyDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class EnumsPatchRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link EnumsPatchRequestBodyDescriptionMember1}
         */
        private EnumsPatchRequestBodyDescriptionMember1 enumsPatchRequestBodyDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link EnumsPatchRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static EnumsPatchRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final EnumsPatchRequestBodyDescription result = new EnumsPatchRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setEnumsPatchRequestBodyDescriptionMember1(new EnumsPatchRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * Gets the EnumsPatchRequestBody_descriptionMember1 property value. Composed type representation for type {@link EnumsPatchRequestBodyDescriptionMember1}
         * @return a {@link EnumsPatchRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public EnumsPatchRequestBodyDescriptionMember1 getEnumsPatchRequestBodyDescriptionMember1() {
            return this.enumsPatchRequestBodyDescriptionMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getEnumsPatchRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getEnumsPatchRequestBodyDescriptionMember1());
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
                writer.writeObjectValue(null, this.getEnumsPatchRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the EnumsPatchRequestBody_descriptionMember1 property value. Composed type representation for type {@link EnumsPatchRequestBodyDescriptionMember1}
         * @param value Value to set for the EnumsPatchRequestBody_descriptionMember1 property.
         */
        public void setEnumsPatchRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final EnumsPatchRequestBodyDescriptionMember1 value) {
            this.enumsPatchRequestBodyDescriptionMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
