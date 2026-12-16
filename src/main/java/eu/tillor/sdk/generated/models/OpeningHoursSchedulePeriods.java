package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OpeningHoursSchedulePeriods implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The fromDay property
     */
    private Double fromDay;
    /**
     * The fromMonth property
     */
    private Double fromMonth;
    /**
     * The label property
     */
    private String label;
    /**
     * The untilDay property
     */
    private Double untilDay;
    /**
     * The untilMonth property
     */
    private Double untilMonth;
    /**
     * The weekdays property
     */
    private OpeningHoursScheduleWeekdays weekdays;
    /**
     * Instantiates a new {@link OpeningHoursSchedulePeriods} and sets the default values.
     */
    public OpeningHoursSchedulePeriods() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OpeningHoursSchedulePeriods}
     */
    @jakarta.annotation.Nonnull
    public static OpeningHoursSchedulePeriods createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OpeningHoursSchedulePeriods();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("fromDay", (n) -> { this.setFromDay(n.getDoubleValue()); });
        deserializerMap.put("fromMonth", (n) -> { this.setFromMonth(n.getDoubleValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("untilDay", (n) -> { this.setUntilDay(n.getDoubleValue()); });
        deserializerMap.put("untilMonth", (n) -> { this.setUntilMonth(n.getDoubleValue()); });
        deserializerMap.put("weekdays", (n) -> { this.setWeekdays(n.getObjectValue(OpeningHoursScheduleWeekdays::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fromDay property value. The fromDay property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFromDay() {
        return this.fromDay;
    }
    /**
     * Gets the fromMonth property value. The fromMonth property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFromMonth() {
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
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUntilDay() {
        return this.untilDay;
    }
    /**
     * Gets the untilMonth property value. The untilMonth property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUntilMonth() {
        return this.untilMonth;
    }
    /**
     * Gets the weekdays property value. The weekdays property
     * @return a {@link OpeningHoursScheduleWeekdays}
     */
    @jakarta.annotation.Nullable
    public OpeningHoursScheduleWeekdays getWeekdays() {
        return this.weekdays;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("fromDay", this.getFromDay());
        writer.writeDoubleValue("fromMonth", this.getFromMonth());
        writer.writeStringValue("label", this.getLabel());
        writer.writeDoubleValue("untilDay", this.getUntilDay());
        writer.writeDoubleValue("untilMonth", this.getUntilMonth());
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
     * Sets the fromDay property value. The fromDay property
     * @param value Value to set for the fromDay property.
     */
    public void setFromDay(@jakarta.annotation.Nullable final Double value) {
        this.fromDay = value;
    }
    /**
     * Sets the fromMonth property value. The fromMonth property
     * @param value Value to set for the fromMonth property.
     */
    public void setFromMonth(@jakarta.annotation.Nullable final Double value) {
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
    public void setUntilDay(@jakarta.annotation.Nullable final Double value) {
        this.untilDay = value;
    }
    /**
     * Sets the untilMonth property value. The untilMonth property
     * @param value Value to set for the untilMonth property.
     */
    public void setUntilMonth(@jakarta.annotation.Nullable final Double value) {
        this.untilMonth = value;
    }
    /**
     * Sets the weekdays property value. The weekdays property
     * @param value Value to set for the weekdays property.
     */
    public void setWeekdays(@jakarta.annotation.Nullable final OpeningHoursScheduleWeekdays value) {
        this.weekdays = value;
    }
}
