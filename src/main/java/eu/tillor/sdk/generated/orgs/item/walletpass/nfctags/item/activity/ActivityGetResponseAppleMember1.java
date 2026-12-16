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
public class ActivityGetResponseAppleMember1 implements AdditionalDataHolder, Parsable {
    /**
     * The activeDevices property
     */
    private Integer activeDevices;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The lastRegisteredAt property
     */
    private ActivityGetResponseAppleMember1LastRegisteredAt lastRegisteredAt;
    /**
     * The lastUnregisteredAt property
     */
    private ActivityGetResponseAppleMember1LastUnregisteredAt lastUnregisteredAt;
    /**
     * Instantiates a new {@link ActivityGetResponseAppleMember1} and sets the default values.
     */
    public ActivityGetResponseAppleMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ActivityGetResponseAppleMember1}
     */
    @jakarta.annotation.Nonnull
    public static ActivityGetResponseAppleMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ActivityGetResponseAppleMember1();
    }
    /**
     * Gets the activeDevices property value. The activeDevices property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getActiveDevices() {
        return this.activeDevices;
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
        deserializerMap.put("activeDevices", (n) -> { this.setActiveDevices(n.getIntegerValue()); });
        deserializerMap.put("lastRegisteredAt", (n) -> { this.setLastRegisteredAt(n.getObjectValue(ActivityGetResponseAppleMember1LastRegisteredAt::createFromDiscriminatorValue)); });
        deserializerMap.put("lastUnregisteredAt", (n) -> { this.setLastUnregisteredAt(n.getObjectValue(ActivityGetResponseAppleMember1LastUnregisteredAt::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the lastRegisteredAt property value. The lastRegisteredAt property
     * @return a {@link ActivityGetResponseAppleMember1LastRegisteredAt}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseAppleMember1LastRegisteredAt getLastRegisteredAt() {
        return this.lastRegisteredAt;
    }
    /**
     * Gets the lastUnregisteredAt property value. The lastUnregisteredAt property
     * @return a {@link ActivityGetResponseAppleMember1LastUnregisteredAt}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseAppleMember1LastUnregisteredAt getLastUnregisteredAt() {
        return this.lastUnregisteredAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("activeDevices", this.getActiveDevices());
        writer.writeObjectValue("lastRegisteredAt", this.getLastRegisteredAt());
        writer.writeObjectValue("lastUnregisteredAt", this.getLastUnregisteredAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the activeDevices property value. The activeDevices property
     * @param value Value to set for the activeDevices property.
     */
    public void setActiveDevices(@jakarta.annotation.Nullable final Integer value) {
        this.activeDevices = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the lastRegisteredAt property value. The lastRegisteredAt property
     * @param value Value to set for the lastRegisteredAt property.
     */
    public void setLastRegisteredAt(@jakarta.annotation.Nullable final ActivityGetResponseAppleMember1LastRegisteredAt value) {
        this.lastRegisteredAt = value;
    }
    /**
     * Sets the lastUnregisteredAt property value. The lastUnregisteredAt property
     * @param value Value to set for the lastUnregisteredAt property.
     */
    public void setLastUnregisteredAt(@jakarta.annotation.Nullable final ActivityGetResponseAppleMember1LastUnregisteredAt value) {
        this.lastUnregisteredAt = value;
    }
    /**
     * Composed type wrapper for classes {@link ActivityGetResponseAppleMember1LastRegisteredAtMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseAppleMember1LastRegisteredAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseAppleMember1LastRegisteredAtMember1}
         */
        private ActivityGetResponseAppleMember1LastRegisteredAtMember1 activityGetResponseAppleMember1LastRegisteredAtMember1;
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseAppleMember1LastRegisteredAt}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseAppleMember1LastRegisteredAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseAppleMember1LastRegisteredAt result = new ActivityGetResponseAppleMember1LastRegisteredAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setActivityGetResponseAppleMember1LastRegisteredAtMember1(new ActivityGetResponseAppleMember1LastRegisteredAtMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_appleMember1_lastRegisteredAtMember1 property value. Composed type representation for type {@link ActivityGetResponseAppleMember1LastRegisteredAtMember1}
         * @return a {@link ActivityGetResponseAppleMember1LastRegisteredAtMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseAppleMember1LastRegisteredAtMember1 getActivityGetResponseAppleMember1LastRegisteredAtMember1() {
            return this.activityGetResponseAppleMember1LastRegisteredAtMember1;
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
            if (this.getActivityGetResponseAppleMember1LastRegisteredAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseAppleMember1LastRegisteredAtMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
                writer.writeObjectValue(null, this.getActivityGetResponseAppleMember1LastRegisteredAtMember1());
            }
        }
        /**
         * Sets the activityGetResponse_appleMember1_lastRegisteredAtMember1 property value. Composed type representation for type {@link ActivityGetResponseAppleMember1LastRegisteredAtMember1}
         * @param value Value to set for the activityGetResponse_appleMember1_lastRegisteredAtMember1 property.
         */
        public void setActivityGetResponseAppleMember1LastRegisteredAtMember1(@jakarta.annotation.Nullable final ActivityGetResponseAppleMember1LastRegisteredAtMember1 value) {
            this.activityGetResponseAppleMember1LastRegisteredAtMember1 = value;
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ActivityGetResponseAppleMember1LastUnregisteredAtMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseAppleMember1LastUnregisteredAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseAppleMember1LastUnregisteredAtMember1}
         */
        private ActivityGetResponseAppleMember1LastUnregisteredAtMember1 activityGetResponseAppleMember1LastUnregisteredAtMember1;
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseAppleMember1LastUnregisteredAt}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseAppleMember1LastUnregisteredAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseAppleMember1LastUnregisteredAt result = new ActivityGetResponseAppleMember1LastUnregisteredAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setActivityGetResponseAppleMember1LastUnregisteredAtMember1(new ActivityGetResponseAppleMember1LastUnregisteredAtMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_appleMember1_lastUnregisteredAtMember1 property value. Composed type representation for type {@link ActivityGetResponseAppleMember1LastUnregisteredAtMember1}
         * @return a {@link ActivityGetResponseAppleMember1LastUnregisteredAtMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseAppleMember1LastUnregisteredAtMember1 getActivityGetResponseAppleMember1LastUnregisteredAtMember1() {
            return this.activityGetResponseAppleMember1LastUnregisteredAtMember1;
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
            if (this.getActivityGetResponseAppleMember1LastUnregisteredAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseAppleMember1LastUnregisteredAtMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
                writer.writeObjectValue(null, this.getActivityGetResponseAppleMember1LastUnregisteredAtMember1());
            }
        }
        /**
         * Sets the activityGetResponse_appleMember1_lastUnregisteredAtMember1 property value. Composed type representation for type {@link ActivityGetResponseAppleMember1LastUnregisteredAtMember1}
         * @param value Value to set for the activityGetResponse_appleMember1_lastUnregisteredAtMember1 property.
         */
        public void setActivityGetResponseAppleMember1LastUnregisteredAtMember1(@jakarta.annotation.Nullable final ActivityGetResponseAppleMember1LastUnregisteredAtMember1 value) {
            this.activityGetResponseAppleMember1LastUnregisteredAtMember1 = value;
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
    }
}
