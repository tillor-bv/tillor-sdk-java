package eu.tillor.sdk.generated.orgs.item.organizationsettings;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationSettingsPatchRequestBodyOpeningHoursSchedule implements Parsable {
    /**
     * The exceptions property
     */
    private java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptions> exceptions;
    /**
     * The periods property
     */
    private java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriods> periods;
    /**
     * The weekdays property
     */
    private OrganizationSettingsPatchRequestBodyOpeningHoursScheduleWeekdays weekdays;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationSettingsPatchRequestBodyOpeningHoursSchedule}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationSettingsPatchRequestBodyOpeningHoursSchedule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationSettingsPatchRequestBodyOpeningHoursSchedule();
    }
    /**
     * Gets the exceptions property value. The exceptions property
     * @return a {@link java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptions> getExceptions() {
        return this.exceptions;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("exceptions", (n) -> { this.setExceptions(n.getCollectionOfObjectValues(OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptions::createFromDiscriminatorValue)); });
        deserializerMap.put("periods", (n) -> { this.setPeriods(n.getCollectionOfObjectValues(OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriods::createFromDiscriminatorValue)); });
        deserializerMap.put("weekdays", (n) -> { this.setWeekdays(n.getObjectValue(OrganizationSettingsPatchRequestBodyOpeningHoursScheduleWeekdays::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the periods property value. The periods property
     * @return a {@link java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriods>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriods> getPeriods() {
        return this.periods;
    }
    /**
     * Gets the weekdays property value. The weekdays property
     * @return a {@link OrganizationSettingsPatchRequestBodyOpeningHoursScheduleWeekdays}
     */
    @jakarta.annotation.Nullable
    public OrganizationSettingsPatchRequestBodyOpeningHoursScheduleWeekdays getWeekdays() {
        return this.weekdays;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("exceptions", this.getExceptions());
        writer.writeCollectionOfObjectValues("periods", this.getPeriods());
        writer.writeObjectValue("weekdays", this.getWeekdays());
    }
    /**
     * Sets the exceptions property value. The exceptions property
     * @param value Value to set for the exceptions property.
     */
    public void setExceptions(@jakarta.annotation.Nullable final java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptions> value) {
        this.exceptions = value;
    }
    /**
     * Sets the periods property value. The periods property
     * @param value Value to set for the periods property.
     */
    public void setPeriods(@jakarta.annotation.Nullable final java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriods> value) {
        this.periods = value;
    }
    /**
     * Sets the weekdays property value. The weekdays property
     * @param value Value to set for the weekdays property.
     */
    public void setWeekdays(@jakarta.annotation.Nullable final OrganizationSettingsPatchRequestBodyOpeningHoursScheduleWeekdays value) {
        this.weekdays = value;
    }
}
