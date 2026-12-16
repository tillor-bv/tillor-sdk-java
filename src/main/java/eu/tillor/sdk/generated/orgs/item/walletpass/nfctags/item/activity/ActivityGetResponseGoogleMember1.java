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
public class ActivityGetResponseGoogleMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The deleteCount property
     */
    private Integer deleteCount;
    /**
     * The lastDeletedAt property
     */
    private ActivityGetResponseGoogleMember1LastDeletedAt lastDeletedAt;
    /**
     * The lastSavedAt property
     */
    private ActivityGetResponseGoogleMember1LastSavedAt lastSavedAt;
    /**
     * The saveCount property
     */
    private Integer saveCount;
    /**
     * The saved property
     */
    private ActivityGetResponseGoogleMember1Saved saved;
    /**
     * Instantiates a new {@link ActivityGetResponseGoogleMember1} and sets the default values.
     */
    public ActivityGetResponseGoogleMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ActivityGetResponseGoogleMember1}
     */
    @jakarta.annotation.Nonnull
    public static ActivityGetResponseGoogleMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ActivityGetResponseGoogleMember1();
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
     * Gets the deleteCount property value. The deleteCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getDeleteCount() {
        return this.deleteCount;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("deleteCount", (n) -> { this.setDeleteCount(n.getIntegerValue()); });
        deserializerMap.put("lastDeletedAt", (n) -> { this.setLastDeletedAt(n.getObjectValue(ActivityGetResponseGoogleMember1LastDeletedAt::createFromDiscriminatorValue)); });
        deserializerMap.put("lastSavedAt", (n) -> { this.setLastSavedAt(n.getObjectValue(ActivityGetResponseGoogleMember1LastSavedAt::createFromDiscriminatorValue)); });
        deserializerMap.put("saveCount", (n) -> { this.setSaveCount(n.getIntegerValue()); });
        deserializerMap.put("saved", (n) -> { this.setSaved(n.getObjectValue(ActivityGetResponseGoogleMember1Saved::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the lastDeletedAt property value. The lastDeletedAt property
     * @return a {@link ActivityGetResponseGoogleMember1LastDeletedAt}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseGoogleMember1LastDeletedAt getLastDeletedAt() {
        return this.lastDeletedAt;
    }
    /**
     * Gets the lastSavedAt property value. The lastSavedAt property
     * @return a {@link ActivityGetResponseGoogleMember1LastSavedAt}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseGoogleMember1LastSavedAt getLastSavedAt() {
        return this.lastSavedAt;
    }
    /**
     * Gets the saveCount property value. The saveCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSaveCount() {
        return this.saveCount;
    }
    /**
     * Gets the saved property value. The saved property
     * @return a {@link ActivityGetResponseGoogleMember1Saved}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseGoogleMember1Saved getSaved() {
        return this.saved;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("deleteCount", this.getDeleteCount());
        writer.writeObjectValue("lastDeletedAt", this.getLastDeletedAt());
        writer.writeObjectValue("lastSavedAt", this.getLastSavedAt());
        writer.writeIntegerValue("saveCount", this.getSaveCount());
        writer.writeObjectValue("saved", this.getSaved());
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
     * Sets the deleteCount property value. The deleteCount property
     * @param value Value to set for the deleteCount property.
     */
    public void setDeleteCount(@jakarta.annotation.Nullable final Integer value) {
        this.deleteCount = value;
    }
    /**
     * Sets the lastDeletedAt property value. The lastDeletedAt property
     * @param value Value to set for the lastDeletedAt property.
     */
    public void setLastDeletedAt(@jakarta.annotation.Nullable final ActivityGetResponseGoogleMember1LastDeletedAt value) {
        this.lastDeletedAt = value;
    }
    /**
     * Sets the lastSavedAt property value. The lastSavedAt property
     * @param value Value to set for the lastSavedAt property.
     */
    public void setLastSavedAt(@jakarta.annotation.Nullable final ActivityGetResponseGoogleMember1LastSavedAt value) {
        this.lastSavedAt = value;
    }
    /**
     * Sets the saveCount property value. The saveCount property
     * @param value Value to set for the saveCount property.
     */
    public void setSaveCount(@jakarta.annotation.Nullable final Integer value) {
        this.saveCount = value;
    }
    /**
     * Sets the saved property value. The saved property
     * @param value Value to set for the saved property.
     */
    public void setSaved(@jakarta.annotation.Nullable final ActivityGetResponseGoogleMember1Saved value) {
        this.saved = value;
    }
    /**
     * Composed type wrapper for classes {@link ActivityGetResponseGoogleMember1LastDeletedAtMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseGoogleMember1LastDeletedAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseGoogleMember1LastDeletedAtMember1}
         */
        private ActivityGetResponseGoogleMember1LastDeletedAtMember1 activityGetResponseGoogleMember1LastDeletedAtMember1;
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseGoogleMember1LastDeletedAt}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseGoogleMember1LastDeletedAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseGoogleMember1LastDeletedAt result = new ActivityGetResponseGoogleMember1LastDeletedAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setActivityGetResponseGoogleMember1LastDeletedAtMember1(new ActivityGetResponseGoogleMember1LastDeletedAtMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_googleMember1_lastDeletedAtMember1 property value. Composed type representation for type {@link ActivityGetResponseGoogleMember1LastDeletedAtMember1}
         * @return a {@link ActivityGetResponseGoogleMember1LastDeletedAtMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseGoogleMember1LastDeletedAtMember1 getActivityGetResponseGoogleMember1LastDeletedAtMember1() {
            return this.activityGetResponseGoogleMember1LastDeletedAtMember1;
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
            if (this.getActivityGetResponseGoogleMember1LastDeletedAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseGoogleMember1LastDeletedAtMember1());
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
                writer.writeObjectValue(null, this.getActivityGetResponseGoogleMember1LastDeletedAtMember1());
            }
        }
        /**
         * Sets the activityGetResponse_googleMember1_lastDeletedAtMember1 property value. Composed type representation for type {@link ActivityGetResponseGoogleMember1LastDeletedAtMember1}
         * @param value Value to set for the activityGetResponse_googleMember1_lastDeletedAtMember1 property.
         */
        public void setActivityGetResponseGoogleMember1LastDeletedAtMember1(@jakarta.annotation.Nullable final ActivityGetResponseGoogleMember1LastDeletedAtMember1 value) {
            this.activityGetResponseGoogleMember1LastDeletedAtMember1 = value;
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
     * Composed type wrapper for classes {@link ActivityGetResponseGoogleMember1LastSavedAtMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseGoogleMember1LastSavedAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseGoogleMember1LastSavedAtMember1}
         */
        private ActivityGetResponseGoogleMember1LastSavedAtMember1 activityGetResponseGoogleMember1LastSavedAtMember1;
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseGoogleMember1LastSavedAt}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseGoogleMember1LastSavedAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseGoogleMember1LastSavedAt result = new ActivityGetResponseGoogleMember1LastSavedAt();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setActivityGetResponseGoogleMember1LastSavedAtMember1(new ActivityGetResponseGoogleMember1LastSavedAtMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_googleMember1_lastSavedAtMember1 property value. Composed type representation for type {@link ActivityGetResponseGoogleMember1LastSavedAtMember1}
         * @return a {@link ActivityGetResponseGoogleMember1LastSavedAtMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseGoogleMember1LastSavedAtMember1 getActivityGetResponseGoogleMember1LastSavedAtMember1() {
            return this.activityGetResponseGoogleMember1LastSavedAtMember1;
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
            if (this.getActivityGetResponseGoogleMember1LastSavedAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseGoogleMember1LastSavedAtMember1());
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
                writer.writeObjectValue(null, this.getActivityGetResponseGoogleMember1LastSavedAtMember1());
            }
        }
        /**
         * Sets the activityGetResponse_googleMember1_lastSavedAtMember1 property value. Composed type representation for type {@link ActivityGetResponseGoogleMember1LastSavedAtMember1}
         * @param value Value to set for the activityGetResponse_googleMember1_lastSavedAtMember1 property.
         */
        public void setActivityGetResponseGoogleMember1LastSavedAtMember1(@jakarta.annotation.Nullable final ActivityGetResponseGoogleMember1LastSavedAtMember1 value) {
            this.activityGetResponseGoogleMember1LastSavedAtMember1 = value;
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
     * Composed type wrapper for classes {@link ActivityGetResponseGoogleMember1SavedMember1}, {@link Boolean}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseGoogleMember1Saved implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseGoogleMember1SavedMember1}
         */
        private ActivityGetResponseGoogleMember1SavedMember1 activityGetResponseGoogleMember1SavedMember1;
        /**
         * Composed type representation for type {@link Boolean}
         */
        private Boolean booleanEscaped;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseGoogleMember1Saved}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseGoogleMember1Saved createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseGoogleMember1Saved result = new ActivityGetResponseGoogleMember1Saved();
            if (parseNode.getBooleanValue() != null) {
                result.setBoolean(parseNode.getBooleanValue());
            } else {
                result.setActivityGetResponseGoogleMember1SavedMember1(new ActivityGetResponseGoogleMember1SavedMember1());
            }
            return result;
        }
        /**
         * Gets the activityGetResponse_googleMember1_savedMember1 property value. Composed type representation for type {@link ActivityGetResponseGoogleMember1SavedMember1}
         * @return a {@link ActivityGetResponseGoogleMember1SavedMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseGoogleMember1SavedMember1 getActivityGetResponseGoogleMember1SavedMember1() {
            return this.activityGetResponseGoogleMember1SavedMember1;
        }
        /**
         * Gets the boolean property value. Composed type representation for type {@link Boolean}
         * @return a {@link Boolean}
         */
        @jakarta.annotation.Nullable
        public Boolean getBoolean() {
            return this.booleanEscaped;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getActivityGetResponseGoogleMember1SavedMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseGoogleMember1SavedMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getBoolean() != null) {
                writer.writeBooleanValue(null, this.getBoolean());
            } else {
                writer.writeObjectValue(null, this.getActivityGetResponseGoogleMember1SavedMember1());
            }
        }
        /**
         * Sets the activityGetResponse_googleMember1_savedMember1 property value. Composed type representation for type {@link ActivityGetResponseGoogleMember1SavedMember1}
         * @param value Value to set for the activityGetResponse_googleMember1_savedMember1 property.
         */
        public void setActivityGetResponseGoogleMember1SavedMember1(@jakarta.annotation.Nullable final ActivityGetResponseGoogleMember1SavedMember1 value) {
            this.activityGetResponseGoogleMember1SavedMember1 = value;
        }
        /**
         * Sets the boolean property value. Composed type representation for type {@link Boolean}
         * @param value Value to set for the boolean property.
         */
        public void setBoolean(@jakarta.annotation.Nullable final Boolean value) {
            this.booleanEscaped = value;
        }
    }
}
