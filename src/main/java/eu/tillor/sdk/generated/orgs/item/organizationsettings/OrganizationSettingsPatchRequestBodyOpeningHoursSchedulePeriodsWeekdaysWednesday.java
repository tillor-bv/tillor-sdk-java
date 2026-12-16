package eu.tillor.sdk.generated.orgs.item.organizationsettings;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriodsWeekdaysWednesday implements Parsable {
    /**
     * The endMinutes property
     */
    private Integer endMinutes;
    /**
     * The startMinutes property
     */
    private Integer startMinutes;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriodsWeekdaysWednesday}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriodsWeekdaysWednesday createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationSettingsPatchRequestBodyOpeningHoursSchedulePeriodsWeekdaysWednesday();
    }
    /**
     * Gets the endMinutes property value. The endMinutes property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getEndMinutes() {
        return this.endMinutes;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("endMinutes", (n) -> { this.setEndMinutes(n.getIntegerValue()); });
        deserializerMap.put("startMinutes", (n) -> { this.setStartMinutes(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the startMinutes property value. The startMinutes property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getStartMinutes() {
        return this.startMinutes;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("endMinutes", this.getEndMinutes());
        writer.writeIntegerValue("startMinutes", this.getStartMinutes());
    }
    /**
     * Sets the endMinutes property value. The endMinutes property
     * @param value Value to set for the endMinutes property.
     */
    public void setEndMinutes(@jakarta.annotation.Nullable final Integer value) {
        this.endMinutes = value;
    }
    /**
     * Sets the startMinutes property value. The startMinutes property
     * @param value Value to set for the startMinutes property.
     */
    public void setStartMinutes(@jakarta.annotation.Nullable final Integer value) {
        this.startMinutes = value;
    }
}
