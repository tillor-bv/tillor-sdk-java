package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.typing;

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
public class TypingGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The participantTyping property
     */
    private Boolean participantTyping;
    /**
     * The staffTypers property
     */
    private java.util.List<TypingGetResponseStaffTypers> staffTypers;
    /**
     * The staffTyping property
     */
    private Boolean staffTyping;
    /**
     * Instantiates a new {@link TypingGetResponse} and sets the default values.
     */
    public TypingGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TypingGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static TypingGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TypingGetResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("participantTyping", (n) -> { this.setParticipantTyping(n.getBooleanValue()); });
        deserializerMap.put("staffTypers", (n) -> { this.setStaffTypers(n.getCollectionOfObjectValues(TypingGetResponseStaffTypers::createFromDiscriminatorValue)); });
        deserializerMap.put("staffTyping", (n) -> { this.setStaffTyping(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the participantTyping property value. The participantTyping property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getParticipantTyping() {
        return this.participantTyping;
    }
    /**
     * Gets the staffTypers property value. The staffTypers property
     * @return a {@link java.util.List<TypingGetResponseStaffTypers>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TypingGetResponseStaffTypers> getStaffTypers() {
        return this.staffTypers;
    }
    /**
     * Gets the staffTyping property value. The staffTyping property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getStaffTyping() {
        return this.staffTyping;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("participantTyping", this.getParticipantTyping());
        writer.writeCollectionOfObjectValues("staffTypers", this.getStaffTypers());
        writer.writeBooleanValue("staffTyping", this.getStaffTyping());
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
     * Sets the participantTyping property value. The participantTyping property
     * @param value Value to set for the participantTyping property.
     */
    public void setParticipantTyping(@jakarta.annotation.Nullable final Boolean value) {
        this.participantTyping = value;
    }
    /**
     * Sets the staffTypers property value. The staffTypers property
     * @param value Value to set for the staffTypers property.
     */
    public void setStaffTypers(@jakarta.annotation.Nullable final java.util.List<TypingGetResponseStaffTypers> value) {
        this.staffTypers = value;
    }
    /**
     * Sets the staffTyping property value. The staffTyping property
     * @param value Value to set for the staffTyping property.
     */
    public void setStaffTyping(@jakarta.annotation.Nullable final Boolean value) {
        this.staffTyping = value;
    }
    /**
     * Composed type wrapper for classes {@link TypingGetResponseStaffTypersMember1}, {@link TypingGetResponseStaffTypersMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TypingGetResponseStaffTypers implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TypingGetResponseStaffTypersMember1}
         */
        private TypingGetResponseStaffTypersMember1 typingGetResponseStaffTypersMember1;
        /**
         * Composed type representation for type {@link TypingGetResponseStaffTypersMember2}
         */
        private TypingGetResponseStaffTypersMember2 typingGetResponseStaffTypersMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TypingGetResponseStaffTypers}
         */
        @jakarta.annotation.Nonnull
        public static TypingGetResponseStaffTypers createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TypingGetResponseStaffTypers result = new TypingGetResponseStaffTypers();
            result.setTypingGetResponseStaffTypersMember1(new TypingGetResponseStaffTypersMember1());
            result.setTypingGetResponseStaffTypersMember2(new TypingGetResponseStaffTypersMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTypingGetResponseStaffTypersMember1() != null || this.getTypingGetResponseStaffTypersMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTypingGetResponseStaffTypersMember1(), this.getTypingGetResponseStaffTypersMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the typingGetResponse_staffTypersMember1 property value. Composed type representation for type {@link TypingGetResponseStaffTypersMember1}
         * @return a {@link TypingGetResponseStaffTypersMember1}
         */
        @jakarta.annotation.Nullable
        public TypingGetResponseStaffTypersMember1 getTypingGetResponseStaffTypersMember1() {
            return this.typingGetResponseStaffTypersMember1;
        }
        /**
         * Gets the typingGetResponse_staffTypersMember2 property value. Composed type representation for type {@link TypingGetResponseStaffTypersMember2}
         * @return a {@link TypingGetResponseStaffTypersMember2}
         */
        @jakarta.annotation.Nullable
        public TypingGetResponseStaffTypersMember2 getTypingGetResponseStaffTypersMember2() {
            return this.typingGetResponseStaffTypersMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTypingGetResponseStaffTypersMember1(), this.getTypingGetResponseStaffTypersMember2());
        }
        /**
         * Sets the typingGetResponse_staffTypersMember1 property value. Composed type representation for type {@link TypingGetResponseStaffTypersMember1}
         * @param value Value to set for the typingGetResponse_staffTypersMember1 property.
         */
        public void setTypingGetResponseStaffTypersMember1(@jakarta.annotation.Nullable final TypingGetResponseStaffTypersMember1 value) {
            this.typingGetResponseStaffTypersMember1 = value;
        }
        /**
         * Sets the typingGetResponse_staffTypersMember2 property value. Composed type representation for type {@link TypingGetResponseStaffTypersMember2}
         * @param value Value to set for the typingGetResponse_staffTypersMember2 property.
         */
        public void setTypingGetResponseStaffTypersMember2(@jakarta.annotation.Nullable final TypingGetResponseStaffTypersMember2 value) {
            this.typingGetResponseStaffTypersMember2 = value;
        }
    }
}
