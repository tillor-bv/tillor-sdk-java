package eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item.activity;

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
public class ActivityGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * The addedFrom property
     */
    private java.util.List<ActivityGetResponseAddedFrom> addedFrom;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The apple property
     */
    private ActivityGetResponseApple apple;
    /**
     * The google property
     */
    private ActivityGetResponseGoogle google;
    /**
     * The lastTap property
     */
    private ActivityGetResponseLastTap lastTap;
    /**
     * Instantiates a new {@link ActivityGetResponse} and sets the default values.
     */
    public ActivityGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ActivityGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static ActivityGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ActivityGetResponse();
    }
    /**
     * Gets the addedFrom property value. The addedFrom property
     * @return a {@link java.util.List<ActivityGetResponseAddedFrom>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ActivityGetResponseAddedFrom> getAddedFrom() {
        return this.addedFrom;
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
     * Gets the apple property value. The apple property
     * @return a {@link ActivityGetResponseApple}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseApple getApple() {
        return this.apple;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("addedFrom", (n) -> { this.setAddedFrom(n.getCollectionOfObjectValues(ActivityGetResponseAddedFrom::createFromDiscriminatorValue)); });
        deserializerMap.put("apple", (n) -> { this.setApple(n.getObjectValue(ActivityGetResponseApple::createFromDiscriminatorValue)); });
        deserializerMap.put("google", (n) -> { this.setGoogle(n.getObjectValue(ActivityGetResponseGoogle::createFromDiscriminatorValue)); });
        deserializerMap.put("lastTap", (n) -> { this.setLastTap(n.getObjectValue(ActivityGetResponseLastTap::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the google property value. The google property
     * @return a {@link ActivityGetResponseGoogle}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseGoogle getGoogle() {
        return this.google;
    }
    /**
     * Gets the lastTap property value. The lastTap property
     * @return a {@link ActivityGetResponseLastTap}
     */
    @jakarta.annotation.Nullable
    public ActivityGetResponseLastTap getLastTap() {
        return this.lastTap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("addedFrom", this.getAddedFrom());
        writer.writeObjectValue("apple", this.getApple());
        writer.writeObjectValue("google", this.getGoogle());
        writer.writeObjectValue("lastTap", this.getLastTap());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the addedFrom property value. The addedFrom property
     * @param value Value to set for the addedFrom property.
     */
    public void setAddedFrom(@jakarta.annotation.Nullable final java.util.List<ActivityGetResponseAddedFrom> value) {
        this.addedFrom = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the apple property value. The apple property
     * @param value Value to set for the apple property.
     */
    public void setApple(@jakarta.annotation.Nullable final ActivityGetResponseApple value) {
        this.apple = value;
    }
    /**
     * Sets the google property value. The google property
     * @param value Value to set for the google property.
     */
    public void setGoogle(@jakarta.annotation.Nullable final ActivityGetResponseGoogle value) {
        this.google = value;
    }
    /**
     * Sets the lastTap property value. The lastTap property
     * @param value Value to set for the lastTap property.
     */
    public void setLastTap(@jakarta.annotation.Nullable final ActivityGetResponseLastTap value) {
        this.lastTap = value;
    }
    /**
     * Composed type wrapper for classes {@link ActivityGetResponseAppleMember1}, {@link ActivityGetResponseAppleMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseApple implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseAppleMember1}
         */
        private ActivityGetResponseAppleMember1 activityGetResponseAppleMember1;
        /**
         * Composed type representation for type {@link ActivityGetResponseAppleMember2}
         */
        private ActivityGetResponseAppleMember2 activityGetResponseAppleMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseApple}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseApple createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseApple result = new ActivityGetResponseApple();
            result.setActivityGetResponseAppleMember1(new ActivityGetResponseAppleMember1());
            result.setActivityGetResponseAppleMember2(new ActivityGetResponseAppleMember2());
            return result;
        }
        /**
         * Gets the activityGetResponse_appleMember1 property value. Composed type representation for type {@link ActivityGetResponseAppleMember1}
         * @return a {@link ActivityGetResponseAppleMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseAppleMember1 getActivityGetResponseAppleMember1() {
            return this.activityGetResponseAppleMember1;
        }
        /**
         * Gets the activityGetResponse_appleMember2 property value. Composed type representation for type {@link ActivityGetResponseAppleMember2}
         * @return a {@link ActivityGetResponseAppleMember2}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseAppleMember2 getActivityGetResponseAppleMember2() {
            return this.activityGetResponseAppleMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getActivityGetResponseAppleMember1() != null || this.getActivityGetResponseAppleMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseAppleMember1(), this.getActivityGetResponseAppleMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getActivityGetResponseAppleMember1(), this.getActivityGetResponseAppleMember2());
        }
        /**
         * Sets the activityGetResponse_appleMember1 property value. Composed type representation for type {@link ActivityGetResponseAppleMember1}
         * @param value Value to set for the activityGetResponse_appleMember1 property.
         */
        public void setActivityGetResponseAppleMember1(@jakarta.annotation.Nullable final ActivityGetResponseAppleMember1 value) {
            this.activityGetResponseAppleMember1 = value;
        }
        /**
         * Sets the activityGetResponse_appleMember2 property value. Composed type representation for type {@link ActivityGetResponseAppleMember2}
         * @param value Value to set for the activityGetResponse_appleMember2 property.
         */
        public void setActivityGetResponseAppleMember2(@jakarta.annotation.Nullable final ActivityGetResponseAppleMember2 value) {
            this.activityGetResponseAppleMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ActivityGetResponseGoogleMember1}, {@link ActivityGetResponseGoogleMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseGoogle implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseGoogleMember1}
         */
        private ActivityGetResponseGoogleMember1 activityGetResponseGoogleMember1;
        /**
         * Composed type representation for type {@link ActivityGetResponseGoogleMember2}
         */
        private ActivityGetResponseGoogleMember2 activityGetResponseGoogleMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseGoogle}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseGoogle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseGoogle result = new ActivityGetResponseGoogle();
            result.setActivityGetResponseGoogleMember1(new ActivityGetResponseGoogleMember1());
            result.setActivityGetResponseGoogleMember2(new ActivityGetResponseGoogleMember2());
            return result;
        }
        /**
         * Gets the activityGetResponse_googleMember1 property value. Composed type representation for type {@link ActivityGetResponseGoogleMember1}
         * @return a {@link ActivityGetResponseGoogleMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseGoogleMember1 getActivityGetResponseGoogleMember1() {
            return this.activityGetResponseGoogleMember1;
        }
        /**
         * Gets the activityGetResponse_googleMember2 property value. Composed type representation for type {@link ActivityGetResponseGoogleMember2}
         * @return a {@link ActivityGetResponseGoogleMember2}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseGoogleMember2 getActivityGetResponseGoogleMember2() {
            return this.activityGetResponseGoogleMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getActivityGetResponseGoogleMember1() != null || this.getActivityGetResponseGoogleMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseGoogleMember1(), this.getActivityGetResponseGoogleMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getActivityGetResponseGoogleMember1(), this.getActivityGetResponseGoogleMember2());
        }
        /**
         * Sets the activityGetResponse_googleMember1 property value. Composed type representation for type {@link ActivityGetResponseGoogleMember1}
         * @param value Value to set for the activityGetResponse_googleMember1 property.
         */
        public void setActivityGetResponseGoogleMember1(@jakarta.annotation.Nullable final ActivityGetResponseGoogleMember1 value) {
            this.activityGetResponseGoogleMember1 = value;
        }
        /**
         * Sets the activityGetResponse_googleMember2 property value. Composed type representation for type {@link ActivityGetResponseGoogleMember2}
         * @param value Value to set for the activityGetResponse_googleMember2 property.
         */
        public void setActivityGetResponseGoogleMember2(@jakarta.annotation.Nullable final ActivityGetResponseGoogleMember2 value) {
            this.activityGetResponseGoogleMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ActivityGetResponseLastTapMember1}, {@link ActivityGetResponseLastTapMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ActivityGetResponseLastTap implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ActivityGetResponseLastTapMember1}
         */
        private ActivityGetResponseLastTapMember1 activityGetResponseLastTapMember1;
        /**
         * Composed type representation for type {@link ActivityGetResponseLastTapMember2}
         */
        private ActivityGetResponseLastTapMember2 activityGetResponseLastTapMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ActivityGetResponseLastTap}
         */
        @jakarta.annotation.Nonnull
        public static ActivityGetResponseLastTap createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ActivityGetResponseLastTap result = new ActivityGetResponseLastTap();
            result.setActivityGetResponseLastTapMember1(new ActivityGetResponseLastTapMember1());
            result.setActivityGetResponseLastTapMember2(new ActivityGetResponseLastTapMember2());
            return result;
        }
        /**
         * Gets the activityGetResponse_lastTapMember1 property value. Composed type representation for type {@link ActivityGetResponseLastTapMember1}
         * @return a {@link ActivityGetResponseLastTapMember1}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseLastTapMember1 getActivityGetResponseLastTapMember1() {
            return this.activityGetResponseLastTapMember1;
        }
        /**
         * Gets the activityGetResponse_lastTapMember2 property value. Composed type representation for type {@link ActivityGetResponseLastTapMember2}
         * @return a {@link ActivityGetResponseLastTapMember2}
         */
        @jakarta.annotation.Nullable
        public ActivityGetResponseLastTapMember2 getActivityGetResponseLastTapMember2() {
            return this.activityGetResponseLastTapMember2;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getActivityGetResponseLastTapMember1() != null || this.getActivityGetResponseLastTapMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getActivityGetResponseLastTapMember1(), this.getActivityGetResponseLastTapMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getActivityGetResponseLastTapMember1(), this.getActivityGetResponseLastTapMember2());
        }
        /**
         * Sets the activityGetResponse_lastTapMember1 property value. Composed type representation for type {@link ActivityGetResponseLastTapMember1}
         * @param value Value to set for the activityGetResponse_lastTapMember1 property.
         */
        public void setActivityGetResponseLastTapMember1(@jakarta.annotation.Nullable final ActivityGetResponseLastTapMember1 value) {
            this.activityGetResponseLastTapMember1 = value;
        }
        /**
         * Sets the activityGetResponse_lastTapMember2 property value. Composed type representation for type {@link ActivityGetResponseLastTapMember2}
         * @param value Value to set for the activityGetResponse_lastTapMember2 property.
         */
        public void setActivityGetResponseLastTapMember2(@jakarta.annotation.Nullable final ActivityGetResponseLastTapMember2 value) {
            this.activityGetResponseLastTapMember2 = value;
        }
    }
}
