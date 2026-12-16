package eu.tillor.sdk.generated.orgs.item.reservationgroups.item.stays;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class StaysPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The checkIn property
     */
    private OffsetDateTime checkIn;
    /**
     * The checkOut property
     */
    private OffsetDateTime checkOut;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The licensePlates property
     */
    private java.util.List<String> licensePlates;
    /**
     * The note property
     */
    private String note;
    /**
     * The numberOfAdults property
     */
    private Integer numberOfAdults;
    /**
     * The numberOfAnimals property
     */
    private Integer numberOfAnimals;
    /**
     * The numberOfChildren property
     */
    private Integer numberOfChildren;
    /**
     * The numberOfToddlers property
     */
    private Integer numberOfToddlers;
    /**
     * The preferredTerrainId property
     */
    private String preferredTerrainId;
    /**
     * Instantiates a new {@link StaysPostRequestBody} and sets the default values.
     */
    public StaysPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setNumberOfAnimals(0);
        this.setNumberOfChildren(0);
        this.setNumberOfToddlers(0);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link StaysPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static StaysPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new StaysPostRequestBody();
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
     * Gets the checkIn property value. The checkIn property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCheckIn() {
        return this.checkIn;
    }
    /**
     * Gets the checkOut property value. The checkOut property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCheckOut() {
        return this.checkOut;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("checkIn", (n) -> { this.setCheckIn(n.getOffsetDateTimeValue()); });
        deserializerMap.put("checkOut", (n) -> { this.setCheckOut(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("licensePlates", (n) -> { this.setLicensePlates(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("numberOfAdults", (n) -> { this.setNumberOfAdults(n.getIntegerValue()); });
        deserializerMap.put("numberOfAnimals", (n) -> { this.setNumberOfAnimals(n.getIntegerValue()); });
        deserializerMap.put("numberOfChildren", (n) -> { this.setNumberOfChildren(n.getIntegerValue()); });
        deserializerMap.put("numberOfToddlers", (n) -> { this.setNumberOfToddlers(n.getIntegerValue()); });
        deserializerMap.put("preferredTerrainId", (n) -> { this.setPreferredTerrainId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the licensePlates property value. The licensePlates property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getLicensePlates() {
        return this.licensePlates;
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
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNumberOfAdults() {
        return this.numberOfAdults;
    }
    /**
     * Gets the numberOfAnimals property value. The numberOfAnimals property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNumberOfAnimals() {
        return this.numberOfAnimals;
    }
    /**
     * Gets the numberOfChildren property value. The numberOfChildren property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNumberOfChildren() {
        return this.numberOfChildren;
    }
    /**
     * Gets the numberOfToddlers property value. The numberOfToddlers property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getNumberOfToddlers() {
        return this.numberOfToddlers;
    }
    /**
     * Gets the preferredTerrainId property value. The preferredTerrainId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPreferredTerrainId() {
        return this.preferredTerrainId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("checkIn", this.getCheckIn());
        writer.writeOffsetDateTimeValue("checkOut", this.getCheckOut());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeCollectionOfPrimitiveValues("licensePlates", this.getLicensePlates());
        writer.writeStringValue("note", this.getNote());
        writer.writeIntegerValue("numberOfAdults", this.getNumberOfAdults());
        writer.writeIntegerValue("numberOfAnimals", this.getNumberOfAnimals());
        writer.writeIntegerValue("numberOfChildren", this.getNumberOfChildren());
        writer.writeIntegerValue("numberOfToddlers", this.getNumberOfToddlers());
        writer.writeStringValue("preferredTerrainId", this.getPreferredTerrainId());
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
     * Sets the checkIn property value. The checkIn property
     * @param value Value to set for the checkIn property.
     */
    public void setCheckIn(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.checkIn = value;
    }
    /**
     * Sets the checkOut property value. The checkOut property
     * @param value Value to set for the checkOut property.
     */
    public void setCheckOut(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.checkOut = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the licensePlates property value. The licensePlates property
     * @param value Value to set for the licensePlates property.
     */
    public void setLicensePlates(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.licensePlates = value;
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
    public void setNumberOfAdults(@jakarta.annotation.Nullable final Integer value) {
        this.numberOfAdults = value;
    }
    /**
     * Sets the numberOfAnimals property value. The numberOfAnimals property
     * @param value Value to set for the numberOfAnimals property.
     */
    public void setNumberOfAnimals(@jakarta.annotation.Nullable final Integer value) {
        this.numberOfAnimals = value;
    }
    /**
     * Sets the numberOfChildren property value. The numberOfChildren property
     * @param value Value to set for the numberOfChildren property.
     */
    public void setNumberOfChildren(@jakarta.annotation.Nullable final Integer value) {
        this.numberOfChildren = value;
    }
    /**
     * Sets the numberOfToddlers property value. The numberOfToddlers property
     * @param value Value to set for the numberOfToddlers property.
     */
    public void setNumberOfToddlers(@jakarta.annotation.Nullable final Integer value) {
        this.numberOfToddlers = value;
    }
    /**
     * Sets the preferredTerrainId property value. The preferredTerrainId property
     * @param value Value to set for the preferredTerrainId property.
     */
    public void setPreferredTerrainId(@jakarta.annotation.Nullable final String value) {
        this.preferredTerrainId = value;
    }
}
