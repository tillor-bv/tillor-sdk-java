package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeleteWalletPassBackgroundOpeningHoursSchedule implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The exceptions property
     */
    private java.util.List<DeleteWalletPassBackgroundOpeningHoursScheduleExceptions> exceptions;
    /**
     * The periods property
     */
    private java.util.List<OpeningHoursSchedulePeriods> periods;
    /**
     * The weekdays property
     */
    private OpeningHoursScheduleWeekdays weekdays;
    /**
     * Instantiates a new {@link DeleteWalletPassBackgroundOpeningHoursSchedule} and sets the default values.
     */
    public DeleteWalletPassBackgroundOpeningHoursSchedule() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeleteWalletPassBackgroundOpeningHoursSchedule}
     */
    @jakarta.annotation.Nonnull
    public static DeleteWalletPassBackgroundOpeningHoursSchedule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeleteWalletPassBackgroundOpeningHoursSchedule();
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
     * Gets the exceptions property value. The exceptions property
     * @return a {@link java.util.List<DeleteWalletPassBackgroundOpeningHoursScheduleExceptions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DeleteWalletPassBackgroundOpeningHoursScheduleExceptions> getExceptions() {
        return this.exceptions;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("exceptions", (n) -> { this.setExceptions(n.getCollectionOfObjectValues(DeleteWalletPassBackgroundOpeningHoursScheduleExceptions::createFromDiscriminatorValue)); });
        deserializerMap.put("periods", (n) -> { this.setPeriods(n.getCollectionOfObjectValues(OpeningHoursSchedulePeriods::createFromDiscriminatorValue)); });
        deserializerMap.put("weekdays", (n) -> { this.setWeekdays(n.getObjectValue(OpeningHoursScheduleWeekdays::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the periods property value. The periods property
     * @return a {@link java.util.List<OpeningHoursSchedulePeriods>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpeningHoursSchedulePeriods> getPeriods() {
        return this.periods;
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
        writer.writeCollectionOfObjectValues("exceptions", this.getExceptions());
        writer.writeCollectionOfObjectValues("periods", this.getPeriods());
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
     * Sets the exceptions property value. The exceptions property
     * @param value Value to set for the exceptions property.
     */
    public void setExceptions(@jakarta.annotation.Nullable final java.util.List<DeleteWalletPassBackgroundOpeningHoursScheduleExceptions> value) {
        this.exceptions = value;
    }
    /**
     * Sets the periods property value. The periods property
     * @param value Value to set for the periods property.
     */
    public void setPeriods(@jakarta.annotation.Nullable final java.util.List<OpeningHoursSchedulePeriods> value) {
        this.periods = value;
    }
    /**
     * Sets the weekdays property value. The weekdays property
     * @param value Value to set for the weekdays property.
     */
    public void setWeekdays(@jakarta.annotation.Nullable final OpeningHoursScheduleWeekdays value) {
        this.weekdays = value;
    }
}
