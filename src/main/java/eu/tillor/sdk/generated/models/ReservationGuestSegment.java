package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReservationGuestSegment implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The endsOn property
     */
    private OffsetDateTime endsOn;
    /**
     * The id property
     */
    private String id;
    /**
     * The note property
     */
    private String note;
    /**
     * The numberOfAdults property
     */
    private Double numberOfAdults;
    /**
     * The numberOfAnimals property
     */
    private Double numberOfAnimals;
    /**
     * The numberOfChildren property
     */
    private Double numberOfChildren;
    /**
     * The numberOfToddlers property
     */
    private Double numberOfToddlers;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The startsOn property
     */
    private OffsetDateTime startsOn;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link ReservationGuestSegment} and sets the default values.
     */
    public ReservationGuestSegment() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReservationGuestSegment}
     */
    @jakarta.annotation.Nonnull
    public static ReservationGuestSegment createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReservationGuestSegment();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the endsOn property value. The endsOn property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getEndsOn() {
        return this.endsOn;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("endsOn", (n) -> { this.setEndsOn(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("numberOfAdults", (n) -> { this.setNumberOfAdults(n.getDoubleValue()); });
        deserializerMap.put("numberOfAnimals", (n) -> { this.setNumberOfAnimals(n.getDoubleValue()); });
        deserializerMap.put("numberOfChildren", (n) -> { this.setNumberOfChildren(n.getDoubleValue()); });
        deserializerMap.put("numberOfToddlers", (n) -> { this.setNumberOfToddlers(n.getDoubleValue()); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("startsOn", (n) -> { this.setStartsOn(n.getOffsetDateTimeValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the note property value. The note property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNote() {
        return this.note;
    }
    /**
     * Gets the numberOfAdults property value. The numberOfAdults property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNumberOfAdults() {
        return this.numberOfAdults;
    }
    /**
     * Gets the numberOfAnimals property value. The numberOfAnimals property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNumberOfAnimals() {
        return this.numberOfAnimals;
    }
    /**
     * Gets the numberOfChildren property value. The numberOfChildren property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNumberOfChildren() {
        return this.numberOfChildren;
    }
    /**
     * Gets the numberOfToddlers property value. The numberOfToddlers property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNumberOfToddlers() {
        return this.numberOfToddlers;
    }
    /**
     * Gets the reservationId property value. The reservationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReservationId() {
        return this.reservationId;
    }
    /**
     * Gets the startsOn property value. The startsOn property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStartsOn() {
        return this.startsOn;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("endsOn", this.getEndsOn());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("note", this.getNote());
        writer.writeDoubleValue("numberOfAdults", this.getNumberOfAdults());
        writer.writeDoubleValue("numberOfAnimals", this.getNumberOfAnimals());
        writer.writeDoubleValue("numberOfChildren", this.getNumberOfChildren());
        writer.writeDoubleValue("numberOfToddlers", this.getNumberOfToddlers());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeOffsetDateTimeValue("startsOn", this.getStartsOn());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the endsOn property value. The endsOn property
     * @param value Value to set for the endsOn property.
     */
    public void setEndsOn(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.endsOn = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final String value) {
        this.note = value;
    }
    /**
     * Sets the numberOfAdults property value. The numberOfAdults property
     * @param value Value to set for the numberOfAdults property.
     */
    public void setNumberOfAdults(@jakarta.annotation.Nullable final Double value) {
        this.numberOfAdults = value;
    }
    /**
     * Sets the numberOfAnimals property value. The numberOfAnimals property
     * @param value Value to set for the numberOfAnimals property.
     */
    public void setNumberOfAnimals(@jakarta.annotation.Nullable final Double value) {
        this.numberOfAnimals = value;
    }
    /**
     * Sets the numberOfChildren property value. The numberOfChildren property
     * @param value Value to set for the numberOfChildren property.
     */
    public void setNumberOfChildren(@jakarta.annotation.Nullable final Double value) {
        this.numberOfChildren = value;
    }
    /**
     * Sets the numberOfToddlers property value. The numberOfToddlers property
     * @param value Value to set for the numberOfToddlers property.
     */
    public void setNumberOfToddlers(@jakarta.annotation.Nullable final Double value) {
        this.numberOfToddlers = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the startsOn property value. The startsOn property
     * @param value Value to set for the startsOn property.
     */
    public void setStartsOn(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.startsOn = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
