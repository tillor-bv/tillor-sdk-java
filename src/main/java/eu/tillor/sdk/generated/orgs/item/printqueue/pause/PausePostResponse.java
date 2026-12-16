package eu.tillor.sdk.generated.orgs.item.printqueue.pause;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PausePostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The pausedUntil property
     */
    private PausePostResponsePausedUntil pausedUntil;
    /**
     * Instantiates a new {@link PausePostResponse} and sets the default values.
     */
    public PausePostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PausePostResponse}
     */
    @jakarta.annotation.Nonnull
    public static PausePostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PausePostResponse();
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
        deserializerMap.put("pausedUntil", (n) -> { this.setPausedUntil(n.getObjectValue(PausePostResponsePausedUntil::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the pausedUntil property value. The pausedUntil property
     * @return a {@link PausePostResponsePausedUntil}
     */
    @jakarta.annotation.Nullable
    public PausePostResponsePausedUntil getPausedUntil() {
        return this.pausedUntil;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("pausedUntil", this.getPausedUntil());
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
     * Sets the pausedUntil property value. The pausedUntil property
     * @param value Value to set for the pausedUntil property.
     */
    public void setPausedUntil(@jakarta.annotation.Nullable final PausePostResponsePausedUntil value) {
        this.pausedUntil = value;
    }
    /**
     * Composed type wrapper for classes {@link OffsetDateTime}, {@link PausePostResponsePausedUntilMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PausePostResponsePausedUntil implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link PausePostResponsePausedUntilMember1}
         */
        private PausePostResponsePausedUntilMember1 pausePostResponsePausedUntilMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PausePostResponsePausedUntil}
         */
        @jakarta.annotation.Nonnull
        public static PausePostResponsePausedUntil createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PausePostResponsePausedUntil result = new PausePostResponsePausedUntil();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setPausePostResponsePausedUntilMember1(new PausePostResponsePausedUntilMember1());
            }
            return result;
        }
        /**
         * Gets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @return a {@link OffsetDateTime}
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime getDateTimeOffset() {
            return this.dateTimeOffset;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPausePostResponsePausedUntilMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPausePostResponsePausedUntilMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the pausePostResponse_pausedUntilMember1 property value. Composed type representation for type {@link PausePostResponsePausedUntilMember1}
         * @return a {@link PausePostResponsePausedUntilMember1}
         */
        @jakarta.annotation.Nullable
        public PausePostResponsePausedUntilMember1 getPausePostResponsePausedUntilMember1() {
            return this.pausePostResponsePausedUntilMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else {
                writer.writeObjectValue(null, this.getPausePostResponsePausedUntilMember1());
            }
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
        /**
         * Sets the pausePostResponse_pausedUntilMember1 property value. Composed type representation for type {@link PausePostResponsePausedUntilMember1}
         * @param value Value to set for the pausePostResponse_pausedUntilMember1 property.
         */
        public void setPausePostResponsePausedUntilMember1(@jakarta.annotation.Nullable final PausePostResponsePausedUntilMember1 value) {
            this.pausePostResponsePausedUntilMember1 = value;
        }
    }
}
