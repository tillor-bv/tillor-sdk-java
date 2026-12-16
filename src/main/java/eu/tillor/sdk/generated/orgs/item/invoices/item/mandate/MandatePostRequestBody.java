package eu.tillor.sdk.generated.orgs.item.invoices.item.mandate;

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
public class MandatePostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The mandateId property
     */
    private MandatePostRequestBodyMandateId mandateId;
    /**
     * Instantiates a new {@link MandatePostRequestBody} and sets the default values.
     */
    public MandatePostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MandatePostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static MandatePostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MandatePostRequestBody();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getObjectValue(MandatePostRequestBodyMandateId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the mandateId property value. The mandateId property
     * @return a {@link MandatePostRequestBodyMandateId}
     */
    @jakarta.annotation.Nullable
    public MandatePostRequestBodyMandateId getMandateId() {
        return this.mandateId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("mandateId", this.getMandateId());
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
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final MandatePostRequestBodyMandateId value) {
        this.mandateId = value;
    }
    /**
     * Composed type wrapper for classes {@link MandatePostRequestBodyMandateIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class MandatePostRequestBodyMandateId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link MandatePostRequestBodyMandateIdMember1}
         */
        private MandatePostRequestBodyMandateIdMember1 mandatePostRequestBodyMandateIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link MandatePostRequestBodyMandateId}
         */
        @jakarta.annotation.Nonnull
        public static MandatePostRequestBodyMandateId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final MandatePostRequestBodyMandateId result = new MandatePostRequestBodyMandateId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setMandatePostRequestBodyMandateIdMember1(new MandatePostRequestBodyMandateIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getMandatePostRequestBodyMandateIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getMandatePostRequestBodyMandateIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the mandatePostRequestBody_mandateIdMember1 property value. Composed type representation for type {@link MandatePostRequestBodyMandateIdMember1}
         * @return a {@link MandatePostRequestBodyMandateIdMember1}
         */
        @jakarta.annotation.Nullable
        public MandatePostRequestBodyMandateIdMember1 getMandatePostRequestBodyMandateIdMember1() {
            return this.mandatePostRequestBodyMandateIdMember1;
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
                writer.writeObjectValue(null, this.getMandatePostRequestBodyMandateIdMember1());
            }
        }
        /**
         * Sets the mandatePostRequestBody_mandateIdMember1 property value. Composed type representation for type {@link MandatePostRequestBodyMandateIdMember1}
         * @param value Value to set for the mandatePostRequestBody_mandateIdMember1 property.
         */
        public void setMandatePostRequestBodyMandateIdMember1(@jakarta.annotation.Nullable final MandatePostRequestBodyMandateIdMember1 value) {
            this.mandatePostRequestBodyMandateIdMember1 = value;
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
