package eu.tillor.sdk.generated.orgs.item.reservations.item.guestsegments;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GuestSegmentsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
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
     * The startsOn property
     */
    private OffsetDateTime startsOn;
    /**
     * Instantiates a new {@link GuestSegmentsPostRequestBody} and sets the default values.
     */
    public GuestSegmentsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setNumberOfAnimals(0);
        this.setNumberOfChildren(0);
        this.setNumberOfToddlers(0);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GuestSegmentsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static GuestSegmentsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GuestSegmentsPostRequestBody();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("endsOn", (n) -> { this.setEndsOn(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("numberOfAdults", (n) -> { this.setNumberOfAdults(n.getIntegerValue()); });
        deserializerMap.put("numberOfAnimals", (n) -> { this.setNumberOfAnimals(n.getIntegerValue()); });
        deserializerMap.put("numberOfChildren", (n) -> { this.setNumberOfChildren(n.getIntegerValue()); });
        deserializerMap.put("numberOfToddlers", (n) -> { this.setNumberOfToddlers(n.getIntegerValue()); });
        deserializerMap.put("startsOn", (n) -> { this.setStartsOn(n.getOffsetDateTimeValue()); });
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
     * Gets the startsOn property value. The startsOn property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStartsOn() {
        return this.startsOn;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("endsOn", this.getEndsOn());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("note", this.getNote());
        writer.writeIntegerValue("numberOfAdults", this.getNumberOfAdults());
        writer.writeIntegerValue("numberOfAnimals", this.getNumberOfAnimals());
        writer.writeIntegerValue("numberOfChildren", this.getNumberOfChildren());
        writer.writeIntegerValue("numberOfToddlers", this.getNumberOfToddlers());
        writer.writeOffsetDateTimeValue("startsOn", this.getStartsOn());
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
     * Sets the startsOn property value. The startsOn property
     * @param value Value to set for the startsOn property.
     */
    public void setStartsOn(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.startsOn = value;
    }
}
