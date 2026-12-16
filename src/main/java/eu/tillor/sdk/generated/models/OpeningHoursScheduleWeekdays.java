package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OpeningHoursScheduleWeekdays implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The friday property
     */
    private java.util.List<OpeningHoursScheduleWeekdaysFriday> friday;
    /**
     * The monday property
     */
    private java.util.List<OpeningHoursScheduleWeekdaysMonday> monday;
    /**
     * The saturday property
     */
    private java.util.List<OpeningHoursScheduleWeekdaysSaturday> saturday;
    /**
     * The sunday property
     */
    private java.util.List<OpeningHoursScheduleWeekdaysSunday> sunday;
    /**
     * The thursday property
     */
    private java.util.List<OpeningHoursScheduleWeekdaysThursday> thursday;
    /**
     * The tuesday property
     */
    private java.util.List<OpeningHoursScheduleWeekdaysTuesday> tuesday;
    /**
     * The wednesday property
     */
    private java.util.List<OpeningHoursScheduleWeekdaysWednesday> wednesday;
    /**
     * Instantiates a new {@link OpeningHoursScheduleWeekdays} and sets the default values.
     */
    public OpeningHoursScheduleWeekdays() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OpeningHoursScheduleWeekdays}
     */
    @jakarta.annotation.Nonnull
    public static OpeningHoursScheduleWeekdays createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OpeningHoursScheduleWeekdays();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("friday", (n) -> { this.setFriday(n.getCollectionOfObjectValues(OpeningHoursScheduleWeekdaysFriday::createFromDiscriminatorValue)); });
        deserializerMap.put("monday", (n) -> { this.setMonday(n.getCollectionOfObjectValues(OpeningHoursScheduleWeekdaysMonday::createFromDiscriminatorValue)); });
        deserializerMap.put("saturday", (n) -> { this.setSaturday(n.getCollectionOfObjectValues(OpeningHoursScheduleWeekdaysSaturday::createFromDiscriminatorValue)); });
        deserializerMap.put("sunday", (n) -> { this.setSunday(n.getCollectionOfObjectValues(OpeningHoursScheduleWeekdaysSunday::createFromDiscriminatorValue)); });
        deserializerMap.put("thursday", (n) -> { this.setThursday(n.getCollectionOfObjectValues(OpeningHoursScheduleWeekdaysThursday::createFromDiscriminatorValue)); });
        deserializerMap.put("tuesday", (n) -> { this.setTuesday(n.getCollectionOfObjectValues(OpeningHoursScheduleWeekdaysTuesday::createFromDiscriminatorValue)); });
        deserializerMap.put("wednesday", (n) -> { this.setWednesday(n.getCollectionOfObjectValues(OpeningHoursScheduleWeekdaysWednesday::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the friday property value. The friday property
     * @return a {@link java.util.List<OpeningHoursScheduleWeekdaysFriday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpeningHoursScheduleWeekdaysFriday> getFriday() {
        return this.friday;
    }
    /**
     * Gets the monday property value. The monday property
     * @return a {@link java.util.List<OpeningHoursScheduleWeekdaysMonday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpeningHoursScheduleWeekdaysMonday> getMonday() {
        return this.monday;
    }
    /**
     * Gets the saturday property value. The saturday property
     * @return a {@link java.util.List<OpeningHoursScheduleWeekdaysSaturday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpeningHoursScheduleWeekdaysSaturday> getSaturday() {
        return this.saturday;
    }
    /**
     * Gets the sunday property value. The sunday property
     * @return a {@link java.util.List<OpeningHoursScheduleWeekdaysSunday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpeningHoursScheduleWeekdaysSunday> getSunday() {
        return this.sunday;
    }
    /**
     * Gets the thursday property value. The thursday property
     * @return a {@link java.util.List<OpeningHoursScheduleWeekdaysThursday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpeningHoursScheduleWeekdaysThursday> getThursday() {
        return this.thursday;
    }
    /**
     * Gets the tuesday property value. The tuesday property
     * @return a {@link java.util.List<OpeningHoursScheduleWeekdaysTuesday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpeningHoursScheduleWeekdaysTuesday> getTuesday() {
        return this.tuesday;
    }
    /**
     * Gets the wednesday property value. The wednesday property
     * @return a {@link java.util.List<OpeningHoursScheduleWeekdaysWednesday>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpeningHoursScheduleWeekdaysWednesday> getWednesday() {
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
     * Sets the friday property value. The friday property
     * @param value Value to set for the friday property.
     */
    public void setFriday(@jakarta.annotation.Nullable final java.util.List<OpeningHoursScheduleWeekdaysFriday> value) {
        this.friday = value;
    }
    /**
     * Sets the monday property value. The monday property
     * @param value Value to set for the monday property.
     */
    public void setMonday(@jakarta.annotation.Nullable final java.util.List<OpeningHoursScheduleWeekdaysMonday> value) {
        this.monday = value;
    }
    /**
     * Sets the saturday property value. The saturday property
     * @param value Value to set for the saturday property.
     */
    public void setSaturday(@jakarta.annotation.Nullable final java.util.List<OpeningHoursScheduleWeekdaysSaturday> value) {
        this.saturday = value;
    }
    /**
     * Sets the sunday property value. The sunday property
     * @param value Value to set for the sunday property.
     */
    public void setSunday(@jakarta.annotation.Nullable final java.util.List<OpeningHoursScheduleWeekdaysSunday> value) {
        this.sunday = value;
    }
    /**
     * Sets the thursday property value. The thursday property
     * @param value Value to set for the thursday property.
     */
    public void setThursday(@jakarta.annotation.Nullable final java.util.List<OpeningHoursScheduleWeekdaysThursday> value) {
        this.thursday = value;
    }
    /**
     * Sets the tuesday property value. The tuesday property
     * @param value Value to set for the tuesday property.
     */
    public void setTuesday(@jakarta.annotation.Nullable final java.util.List<OpeningHoursScheduleWeekdaysTuesday> value) {
        this.tuesday = value;
    }
    /**
     * Sets the wednesday property value. The wednesday property
     * @param value Value to set for the wednesday property.
     */
    public void setWednesday(@jakarta.annotation.Nullable final java.util.List<OpeningHoursScheduleWeekdaysWednesday> value) {
        this.wednesday = value;
    }
}
