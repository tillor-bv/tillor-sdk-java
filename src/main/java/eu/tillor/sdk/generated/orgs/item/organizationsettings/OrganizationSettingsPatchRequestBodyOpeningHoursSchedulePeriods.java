package eu.tillor.sdk.generated.orgs.item.organizationsettings;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriods implements Parsable {
    /**
     * The fromDay property
     */
    private Integer fromDay;
    /**
     * The fromMonth property
     */
    private Integer fromMonth;
    /**
     * The label property
     */
    private String label;
    /**
     * The untilDay property
     */
    private Integer untilDay;
    /**
     * The untilMonth property
     */
    private Integer untilMonth;
    /**
     * The weekdays property
     */
    private OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriodsWeekdays weekdays;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriods}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriods createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriods();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("fromDay", (n) -> { this.setFromDay(n.getIntegerValue()); });
        deserializerMap.put("fromMonth", (n) -> { this.setFromMonth(n.getIntegerValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("untilDay", (n) -> { this.setUntilDay(n.getIntegerValue()); });
        deserializerMap.put("untilMonth", (n) -> { this.setUntilMonth(n.getIntegerValue()); });
        deserializerMap.put("weekdays", (n) -> { this.setWeekdays(n.getObjectValue(OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriodsWeekdays::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fromDay property value. The fromDay property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getFromDay() {
        return this.fromDay;
    }
    /**
     * Gets the fromMonth property value. The fromMonth property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getFromMonth() {
        return this.fromMonth;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the untilDay property value. The untilDay property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUntilDay() {
        return this.untilDay;
    }
    /**
     * Gets the untilMonth property value. The untilMonth property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUntilMonth() {
        return this.untilMonth;
    }
    /**
     * Gets the weekdays property value. The weekdays property
     * @return a {@link OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriodsWeekdays}
     */
    @jakarta.annotation.Nullable
    public OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriodsWeekdays getWeekdays() {
        return this.weekdays;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("fromDay", this.getFromDay());
        writer.writeIntegerValue("fromMonth", this.getFromMonth());
        writer.writeStringValue("label", this.getLabel());
        writer.writeIntegerValue("untilDay", this.getUntilDay());
        writer.writeIntegerValue("untilMonth", this.getUntilMonth());
        writer.writeObjectValue("weekdays", this.getWeekdays());
    }
    /**
     * Sets the fromDay property value. The fromDay property
     * @param value Value to set for the fromDay property.
     */
    public void setFromDay(@jakarta.annotation.Nullable final Integer value) {
        this.fromDay = value;
    }
    /**
     * Sets the fromMonth property value. The fromMonth property
     * @param value Value to set for the fromMonth property.
     */
    public void setFromMonth(@jakarta.annotation.Nullable final Integer value) {
        this.fromMonth = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the untilDay property value. The untilDay property
     * @param value Value to set for the untilDay property.
     */
    public void setUntilDay(@jakarta.annotation.Nullable final Integer value) {
        this.untilDay = value;
    }
    /**
     * Sets the untilMonth property value. The untilMonth property
     * @param value Value to set for the untilMonth property.
     */
    public void setUntilMonth(@jakarta.annotation.Nullable final Integer value) {
        this.untilMonth = value;
    }
    /**
     * Sets the weekdays property value. The weekdays property
     * @param value Value to set for the weekdays property.
     */
    public void setWeekdays(@jakarta.annotation.Nullable final OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriodsWeekdays value) {
        this.weekdays = value;
    }
}
