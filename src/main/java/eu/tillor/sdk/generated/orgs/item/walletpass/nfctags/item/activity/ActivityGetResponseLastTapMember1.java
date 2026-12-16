package eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item.activity;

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
public class ActivityGetResponseLastTapMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The controllerName property
     */
    private ActivityGetResponseLastTapMember1ControllerName controllerName;
    /**
     * The occurredAt property
     */
    private OffsetDateTime occurredAt;
    /**
     * Instantiates a new {@link ActivityGetResponseLastTapMember1} and sets the default values.
     */
    public ActivityGetResponseLastTapMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ActivityGetResponseLastTapMember1}
     */
    @jakarta.annotation.Nonnull
    public static ActivityGetResponseLastTapMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ActivityGetResponseLastTapMember1();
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
     * Gets the amount property value. The amount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmount() {
        return this.amount;
    }
    /**
     * Gets the controllerName property value. The controllerName property
     * @return a {@link ActivityGetResponseLastTapMember1ControllerName}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseLastTapMember1ControllerName getControllerName() {
        return this.controllerName;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("controllerName", (n) -> { this.setControllerName(n.getObjectValue(ActivityGetResponseLastTapMember1ControllerName::createFromDiscriminatorValue)); });
        deserializerMap.put("occurredAt", (n) -> { this.setOccurredAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the occurredAt property value. The occurredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getOccurredAt() {
        return this.occurredAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeObjectValue("controllerName", this.getControllerName());
        writer.writeOffsetDateTimeValue("occurredAt", this.getOccurredAt());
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Double value) {
        this.amount = value;
    }
    /**
     * Sets the controllerName property value. The controllerName property
     * @param value Value to set for the controllerName property.
     */
    public void setControllerName(@jakarta.annotation.Nullable final ActivityGetResponseLastTapMember1ControllerName value) {
        this.controllerName = value;
    }
    /**
     * Sets the occurredAt property value. The occurredAt property
     * @param value Value to set for the occurredAt property.
     */
    public void setOccurredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.occurredAt = value;
    }
    /**
     * Composed type wrapper for classes {@link ActivityGetResponseLastTapMember1ControllerNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseLastTapMember1ControllerName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseLastTapMember1ControllerNameMember1}
         */
        private ActivityGetResponseLastTapMember1ControllerNameMember1 activityGetResponseLastTapMember1ControllerNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseLastTapMember1ControllerName}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseLastTapMember1ControllerName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseLastTapMember1ControllerName result = new ActivityGetResponseLastTapMember1ControllerName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setActivityGetResponseLastTapMember1ControllerNameMember1(new ActivityGetResponseLastTapMember1ControllerNameMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_lastTapMember1_controllerNameMember1 property value. Composed type representation for type {@link ActivityGetResponseLastTapMember1ControllerNameMember1}
         * @return a {@link ActivityGetResponseLastTapMember1ControllerNameMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseLastTapMember1ControllerNameMember1 getActivityGetResponseLastTapMember1ControllerNameMember1() {
            return this.activityGetResponseLastTapMember1ControllerNameMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getActivityGetResponseLastTapMember1ControllerNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseLastTapMember1ControllerNameMember1());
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
                writer.writeObjectValue(null, this.getActivityGetResponseLastTapMember1ControllerNameMember1());
            }
        }
        /**
         * Sets the activityGetResponse_lastTapMember1_controllerNameMember1 property value. Composed type representation for type {@link ActivityGetResponseLastTapMember1ControllerNameMember1}
         * @param value Value to set for the activityGetResponse_lastTapMember1_controllerNameMember1 property.
         */
        public void setActivityGetResponseLastTapMember1ControllerNameMember1(@jakarta.annotation.Nullable final ActivityGetResponseLastTapMember1ControllerNameMember1 value) {
            this.activityGetResponseLastTapMember1ControllerNameMember1 = value;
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
