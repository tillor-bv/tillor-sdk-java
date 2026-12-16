package eu.tillor.sdk.generated.orgs.item.occupations.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsDeleteRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The endDate property
     */
    private OffsetDateTime endDate;
    /**
     * The endReadings property
     */
    private java.util.List<OccupationsDeleteRequestBodyEndReadings> endReadings;
    /**
     * Instantiates a new {@link OccupationsDeleteRequestBody} and sets the default values.
     */
    public OccupationsDeleteRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsDeleteRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsDeleteRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsDeleteRequestBody();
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
     * Gets the endDate property value. The endDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getEndDate() {
        return this.endDate;
    }
    /**
     * Gets the endReadings property value. The endReadings property
     * @return a {@link java.util.List<OccupationsDeleteRequestBodyEndReadings>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OccupationsDeleteRequestBodyEndReadings> getEndReadings() {
        return this.endReadings;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("endDate", (n) -> { this.setEndDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("endReadings", (n) -> { this.setEndReadings(n.getCollectionOfObjectValues(OccupationsDeleteRequestBodyEndReadings::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("endDate", this.getEndDate());
        writer.writeCollectionOfObjectValues("endReadings", this.getEndReadings());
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
     * Sets the endDate property value. The endDate property
     * @param value Value to set for the endDate property.
     */
    public void setEndDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.endDate = value;
    }
    /**
     * Sets the endReadings property value. The endReadings property
     * @param value Value to set for the endReadings property.
     */
    public void setEndReadings(@jakarta.annotation.Nullable final java.util.List<OccupationsDeleteRequestBodyEndReadings> value) {
        this.endReadings = value;
    }
}
