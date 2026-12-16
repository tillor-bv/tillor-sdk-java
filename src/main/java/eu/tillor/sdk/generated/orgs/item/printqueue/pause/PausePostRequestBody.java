package eu.tillor.sdk.generated.orgs.item.printqueue.pause;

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
public class PausePostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The duration property
     */
    private PausePostRequestBodyDuration duration;
    /**
     * Instantiates a new {@link PausePostRequestBody} and sets the default values.
     */
    public PausePostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PausePostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PausePostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PausePostRequestBody();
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
     * Gets the duration property value. The duration property
     * @return a {@link PausePostRequestBodyDuration}
     */
    @jakarta.annotation.Nullable
    public PausePostRequestBodyDuration getDuration() {
        return this.duration;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("duration", (n) -> { this.setDuration(n.getObjectValue(PausePostRequestBodyDuration::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("duration", this.getDuration());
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
     * Sets the duration property value. The duration property
     * @param value Value to set for the duration property.
     */
    public void setDuration(@jakarta.annotation.Nullable final PausePostRequestBodyDuration value) {
        this.duration = value;
    }
    /**
     * Composed type wrapper for classes {@link PausePostRequestBodyDurationMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PausePostRequestBodyDuration implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PausePostRequestBodyDurationMember1}
         */
        private PausePostRequestBodyDurationMember1 pausePostRequestBodyDurationMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PausePostRequestBodyDuration}
         */
        @jakarta.annotation.Nonnull
        public static PausePostRequestBodyDuration createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PausePostRequestBodyDuration result = new PausePostRequestBodyDuration();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPausePostRequestBodyDurationMember1(new PausePostRequestBodyDurationMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPausePostRequestBodyDurationMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPausePostRequestBodyDurationMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the pausePostRequestBody_durationMember1 property value. Composed type representation for type {@link PausePostRequestBodyDurationMember1}
         * @return a {@link PausePostRequestBodyDurationMember1}
         */
        @jakarta.annotation.Nullable
        public PausePostRequestBodyDurationMember1 getPausePostRequestBodyDurationMember1() {
            return this.pausePostRequestBodyDurationMember1;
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
                writer.writeObjectValue(null, this.getPausePostRequestBodyDurationMember1());
            }
        }
        /**
         * Sets the pausePostRequestBody_durationMember1 property value. Composed type representation for type {@link PausePostRequestBodyDurationMember1}
         * @param value Value to set for the pausePostRequestBody_durationMember1 property.
         */
        public void setPausePostRequestBodyDurationMember1(@jakarta.annotation.Nullable final PausePostRequestBodyDurationMember1 value) {
            this.pausePostRequestBodyDurationMember1 = value;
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
