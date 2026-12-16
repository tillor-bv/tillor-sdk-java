package eu.tillor.sdk.generated.account.updatephone;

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
public class UpdatePhonePostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The phone property
     */
    private UpdatePhonePostRequestBodyPhone phone;
    /**
     * Instantiates a new {@link UpdatePhonePostRequestBody} and sets the default values.
     */
    public UpdatePhonePostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdatePhonePostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static UpdatePhonePostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdatePhonePostRequestBody();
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
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getObjectValue(UpdatePhonePostRequestBodyPhone::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the phone property value. The phone property
     * @return a {@link UpdatePhonePostRequestBodyPhone}
     */
    @jakarta.annotation.Nullable
    public UpdatePhonePostRequestBodyPhone getPhone() {
        return this.phone;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("phone", this.getPhone());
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
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final UpdatePhonePostRequestBodyPhone value) {
        this.phone = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UpdatePhonePostRequestBodyPhoneMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UpdatePhonePostRequestBodyPhone implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UpdatePhonePostRequestBodyPhoneMember1}
         */
        private UpdatePhonePostRequestBodyPhoneMember1 updatePhonePostRequestBodyPhoneMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UpdatePhonePostRequestBodyPhone}
         */
        @jakarta.annotation.Nonnull
        public static UpdatePhonePostRequestBodyPhone createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UpdatePhonePostRequestBodyPhone result = new UpdatePhonePostRequestBodyPhone();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUpdatePhonePostRequestBodyPhoneMember1(new UpdatePhonePostRequestBodyPhoneMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUpdatePhonePostRequestBodyPhoneMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUpdatePhonePostRequestBodyPhoneMember1());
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
         * Gets the updatePhonePostRequestBody_phoneMember1 property value. Composed type representation for type {@link UpdatePhonePostRequestBodyPhoneMember1}
         * @return a {@link UpdatePhonePostRequestBodyPhoneMember1}
         */
        @jakarta.annotation.Nullable
        public UpdatePhonePostRequestBodyPhoneMember1 getUpdatePhonePostRequestBodyPhoneMember1() {
            return this.updatePhonePostRequestBodyPhoneMember1;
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
                writer.writeObjectValue(null, this.getUpdatePhonePostRequestBodyPhoneMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the updatePhonePostRequestBody_phoneMember1 property value. Composed type representation for type {@link UpdatePhonePostRequestBodyPhoneMember1}
         * @param value Value to set for the updatePhonePostRequestBody_phoneMember1 property.
         */
        public void setUpdatePhonePostRequestBodyPhoneMember1(@jakarta.annotation.Nullable final UpdatePhonePostRequestBodyPhoneMember1 value) {
            this.updatePhonePostRequestBodyPhoneMember1 = value;
        }
    }
}
