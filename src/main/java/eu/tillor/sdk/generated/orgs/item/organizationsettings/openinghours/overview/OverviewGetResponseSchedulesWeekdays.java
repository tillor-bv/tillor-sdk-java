package eu.tillor.sdk.generated.orgs.item.organizationsettings.openinghours.overview;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OverviewGetResponseSchedulesWeekdays implements Parsable {
    /**
     * The friday property
     */
    private java.util.List<OverviewGetResponseSchedulesWeekdaysFriday> friday;
    /**
     * The monday property
     */
    private java.util.List<OverviewGetResponseSchedulesWeekdaysMonday> monday;
    /**
     * The saturday property
     */
    private java.util.List<OverviewGetResponseSchedulesWeekdaysSaturday> saturday;
    /**
     * The sunday property
     */
    private java.util.List<OverviewGetResponseSchedulesWeekdaysSunday> sunday;
    /**
     * The thursday property
     */
    private java.util.List<OverviewGetResponseSchedulesWeekdaysThursday> thursday;
    /**
     * The tuesday property
     */
    private java.util.List<OverviewGetResponseSchedulesWeekdaysTuesday> tuesday;
    /**
     * The wednesday property
     */
    private java.util.List<OverviewGetResponseSchedulesWeekdaysWednesday> wednesday;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OverviewGetResponseSchedulesWeekdays}
     */
    @jakarta.annotation.Nonnull
    public static OverviewGetResponseSchedulesWeekdays createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OverviewGetResponseSchedulesWeekdays();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("friday", (n) -> { this.setFriday(n.getCollectionOfObjectValues(OverviewGetResponseSchedulesWeekdaysFriday::createFromDiscriminatorValue)); });
        deserializerMap.put("monday", (n) -> { this.setMonday(n.getCollectionOfObjectValues(OverviewGetResponseSchedulesWeekdaysMonday::createFromDiscriminatorValue)); });
        deserializerMap.put("saturday", (n) -> { this.setSaturday(n.getCollectionOfObjectValues(OverviewGetResponseSchedulesWeekdaysSaturday::createFromDiscriminatorValue)); });
        deserializerMap.put("sunday", (n) -> { this.setSunday(n.getCollectionOfObjectValues(OverviewGetResponseSchedulesWeekdaysSunday::createFromDiscriminatorValue)); });
        deserializerMap.put("thursday", (n) -> { this.setThursday(n.getCollectionOfObjectValues(OverviewGetResponseSchedulesWeekdaysThursday::createFromDiscriminatorValue)); });
        deserializerMap.put("tuesday", (n) -> { this.setTuesday(n.getCollectionOfObjectValues(OverviewGetResponseSchedulesWeekdaysTuesday::createFromDiscriminatorValue)); });
        deserializerMap.put("wednesday", (n) -> { this.setWednesday(n.getCollectionOfObjectValues(OverviewGetResponseSchedulesWeekdaysWednesday::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the friday property value. The friday property
     * @return a {@link java.util.List<OverviewGetResponseSchedulesWeekdaysFriday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseSchedulesWeekdaysFriday> getFriday() {
        return this.friday;
    }
    /**
     * Gets the monday property value. The monday property
     * @return a {@link java.util.List<OverviewGetResponseSchedulesWeekdaysMonday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseSchedulesWeekdaysMonday> getMonday() {
        return this.monday;
    }
    /**
     * Gets the saturday property value. The saturday property
     * @return a {@link java.util.List<OverviewGetResponseSchedulesWeekdaysSaturday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseSchedulesWeekdaysSaturday> getSaturday() {
        return this.saturday;
    }
    /**
     * Gets the sunday property value. The sunday property
     * @return a {@link java.util.List<OverviewGetResponseSchedulesWeekdaysSunday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseSchedulesWeekdaysSunday> getSunday() {
        return this.sunday;
    }
    /**
     * Gets the thursday property value. The thursday property
     * @return a {@link java.util.List<OverviewGetResponseSchedulesWeekdaysThursday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseSchedulesWeekdaysThursday> getThursday() {
        return this.thursday;
    }
    /**
     * Gets the tuesday property value. The tuesday property
     * @return a {@link java.util.List<OverviewGetResponseSchedulesWeekdaysTuesday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseSchedulesWeekdaysTuesday> getTuesday() {
        return this.tuesday;
    }
    /**
     * Gets the wednesday property value. The wednesday property
     * @return a {@link java.util.List<OverviewGetResponseSchedulesWeekdaysWednesday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseSchedulesWeekdaysWednesday> getWednesday() {
        return this.wednesday;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("friday", this.getFriday());
        writer.writeCollectionOfObjectValues("monday", this.getMonday());
        writer.writeCollectionOfObjectValues("saturday", this.getSaturday());
        writer.writeCollectionOfObjectValues("sunday", this.getSunday());
        writer.writeCollectionOfObjectValues("thursday", this.getThursday());
        writer.writeCollectionOfObjectValues("tuesday", this.getTuesday());
        writer.writeCollectionOfObjectValues("wednesday", this.getWednesday());
    }
    /**
     * Sets the friday property value. The friday property
     * @param value Value to set for the friday property.
     */
    public void setFriday(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseSchedulesWeekdaysFriday> value) {
        this.friday = value;
    }
    /**
     * Sets the monday property value. The monday property
     * @param value Value to set for the monday property.
     */
    public void setMonday(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseSchedulesWeekdaysMonday> value) {
        this.monday = value;
    }
    /**
     * Sets the saturday property value. The saturday property
     * @param value Value to set for the saturday property.
     */
    public void setSaturday(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseSchedulesWeekdaysSaturday> value) {
        this.saturday = value;
    }
    /**
     * Sets the sunday property value. The sunday property
     * @param value Value to set for the sunday property.
     */
    public void setSunday(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseSchedulesWeekdaysSunday> value) {
        this.sunday = value;
    }
    /**
     * Sets the thursday property value. The thursday property
     * @param value Value to set for the thursday property.
     */
    public void setThursday(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseSchedulesWeekdaysThursday> value) {
        this.thursday = value;
    }
    /**
     * Sets the tuesday property value. The tuesday property
     * @param value Value to set for the tuesday property.
     */
    public void setTuesday(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseSchedulesWeekdaysTuesday> value) {
        this.tuesday = value;
    }
    /**
     * Sets the wednesday property value. The wednesday property
     * @param value Value to set for the wednesday property.
     */
    public void setWednesday(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseSchedulesWeekdaysWednesday> value) {
        this.wednesday = value;
    }
}
