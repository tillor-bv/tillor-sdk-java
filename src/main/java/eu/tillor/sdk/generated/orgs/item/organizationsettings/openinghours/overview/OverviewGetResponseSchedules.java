package eu.tillor.sdk.generated.orgs.item.organizationsettings.openinghours.overview;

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
public class OverviewGetResponseSchedules implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * True for the schedule that applies today.
     */
    private Boolean current;
    /**
     * &quot;regular&quot; for the regular week, &quot;period-&lt;index&gt;&quot; for a period.
     */
    private String id;
    /**
     * The kind property
     */
    private OverviewGetResponseSchedulesKind kind;
    /**
     * The period label as configured; absent for regular.
     */
    private String label;
    /**
     * Yearly recurring range of a period; null for regular.
     */
    private OverviewGetResponseSchedulesRange range;
    /**
     * The weekdays property
     */
    private OverviewGetResponseSchedulesWeekdays weekdays;
    /**
     * Instantiates a new {@link OverviewGetResponseSchedules} and sets the default values.
     */
    public OverviewGetResponseSchedules() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OverviewGetResponseSchedules}
     */
    @jakarta.annotation.Nonnull
    public static OverviewGetResponseSchedules createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OverviewGetResponseSchedules();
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
     * Gets the current property value. True for the schedule that applies today.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCurrent() {
        return this.current;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("current", (n) -> { this.setCurrent(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(OverviewGetResponseSchedulesKind::forValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("range", (n) -> { this.setRange(n.getObjectValue(OverviewGetResponseSchedulesRange::createFromDiscriminatorValue)); });
        deserializerMap.put("weekdays", (n) -> { this.setWeekdays(n.getObjectValue(OverviewGetResponseSchedulesWeekdays::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. &quot;regular&quot; for the regular week, &quot;period-&lt;index&gt;&quot; for a period.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link OverviewGetResponseSchedulesKind}
     */
    @jakarta.annotation.Nullable
    public OverviewGetResponseSchedulesKind getKind() {
        return this.kind;
    }
    /**
     * Gets the label property value. The period label as configured; absent for regular.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the range property value. Yearly recurring range of a period; null for regular.
     * @return a {@link OverviewGetResponseSchedulesRange}
     */
    @jakarta.annotation.Nullable
    public OverviewGetResponseSchedulesRange getRange() {
        return this.range;
    }
    /**
     * Gets the weekdays property value. The weekdays property
     * @return a {@link OverviewGetResponseSchedulesWeekdays}
     */
    @jakarta.annotation.Nullable
    public OverviewGetResponseSchedulesWeekdays getWeekdays() {
        return this.weekdays;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("current", this.getCurrent());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("label", this.getLabel());
        writer.writeObjectValue("range", this.getRange());
        writer.writeObjectValue("weekdays", this.getWeekdays());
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
     * Sets the current property value. True for the schedule that applies today.
     * @param value Value to set for the current property.
     */
    public void setCurrent(@jakarta.annotation.Nullable final Boolean value) {
        this.current = value;
    }
    /**
     * Sets the id property value. &quot;regular&quot; for the regular week, &quot;period-&lt;index&gt;&quot; for a period.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final OverviewGetResponseSchedulesKind value) {
        this.kind = value;
    }
    /**
     * Sets the label property value. The period label as configured; absent for regular.
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the range property value. Yearly recurring range of a period; null for regular.
     * @param value Value to set for the range property.
     */
    public void setRange(@jakarta.annotation.Nullable final OverviewGetResponseSchedulesRange value) {
        this.range = value;
    }
    /**
     * Sets the weekdays property value. The weekdays property
     * @param value Value to set for the weekdays property.
     */
    public void setWeekdays(@jakarta.annotation.Nullable final OverviewGetResponseSchedulesWeekdays value) {
        this.weekdays = value;
    }
    /**
     * Composed type wrapper for classes {@link OverviewGetResponseSchedulesRangeMember1}, {@link OverviewGetResponseSchedulesRangeMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OverviewGetResponseSchedulesRange implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OverviewGetResponseSchedulesRangeMember1}
         */
        private OverviewGetResponseSchedulesRangeMember1 overviewGetResponseSchedulesRangeMember1;
        /**
         * Composed type representation for type {@link OverviewGetResponseSchedulesRangeMember2}
         */
        private OverviewGetResponseSchedulesRangeMember2 overviewGetResponseSchedulesRangeMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OverviewGetResponseSchedulesRange}
         */
        @jakarta.annotation.Nonnull
        public static OverviewGetResponseSchedulesRange createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OverviewGetResponseSchedulesRange result = new OverviewGetResponseSchedulesRange();
            result.setOverviewGetResponseSchedulesRangeMember1(new OverviewGetResponseSchedulesRangeMember1());
            result.setOverviewGetResponseSchedulesRangeMember2(new OverviewGetResponseSchedulesRangeMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOverviewGetResponseSchedulesRangeMember1() != null || this.getOverviewGetResponseSchedulesRangeMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOverviewGetResponseSchedulesRangeMember1(), this.getOverviewGetResponseSchedulesRangeMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the overviewGetResponse_schedules_rangeMember1 property value. Composed type representation for type {@link OverviewGetResponseSchedulesRangeMember1}
         * @return a {@link OverviewGetResponseSchedulesRangeMember1}
         */
        @jakarta.annotation.Nullable
        public OverviewGetResponseSchedulesRangeMember1 getOverviewGetResponseSchedulesRangeMember1() {
            return this.overviewGetResponseSchedulesRangeMember1;
        }
        /**
         * Gets the overviewGetResponse_schedules_rangeMember2 property value. Composed type representation for type {@link OverviewGetResponseSchedulesRangeMember2}
         * @return a {@link OverviewGetResponseSchedulesRangeMember2}
         */
        @jakarta.annotation.Nullable
        public OverviewGetResponseSchedulesRangeMember2 getOverviewGetResponseSchedulesRangeMember2() {
            return this.overviewGetResponseSchedulesRangeMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getOverviewGetResponseSchedulesRangeMember1(), this.getOverviewGetResponseSchedulesRangeMember2());
        }
        /**
         * Sets the overviewGetResponse_schedules_rangeMember1 property value. Composed type representation for type {@link OverviewGetResponseSchedulesRangeMember1}
         * @param value Value to set for the overviewGetResponse_schedules_rangeMember1 property.
         */
        public void setOverviewGetResponseSchedulesRangeMember1(@jakarta.annotation.Nullable final OverviewGetResponseSchedulesRangeMember1 value) {
            this.overviewGetResponseSchedulesRangeMember1 = value;
        }
        /**
         * Sets the overviewGetResponse_schedules_rangeMember2 property value. Composed type representation for type {@link OverviewGetResponseSchedulesRangeMember2}
         * @param value Value to set for the overviewGetResponse_schedules_rangeMember2 property.
         */
        public void setOverviewGetResponseSchedulesRangeMember2(@jakarta.annotation.Nullable final OverviewGetResponseSchedulesRangeMember2 value) {
            this.overviewGetResponseSchedulesRangeMember2 = value;
        }
    }
}
