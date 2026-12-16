package eu.tillor.sdk.generated.orgs.item.vehiclepresences.trends;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TrendsGetResponseStats implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The currentInside property
     */
    private Double currentInside;
    /**
     * The peakBucket property
     */
    private String peakBucket;
    /**
     * The peakOccupancy property
     */
    private Double peakOccupancy;
    /**
     * The totalEntries property
     */
    private Double totalEntries;
    /**
     * The totalExits property
     */
    private Double totalExits;
    /**
     * Instantiates a new {@link TrendsGetResponseStats} and sets the default values.
     */
    public TrendsGetResponseStats() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TrendsGetResponseStats}
     */
    @jakarta.annotation.Nonnull
    public static TrendsGetResponseStats createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TrendsGetResponseStats();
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
     * Gets the currentInside property value. The currentInside property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCurrentInside() {
        return this.currentInside;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("currentInside", (n) -> { this.setCurrentInside(n.getDoubleValue()); });
        deserializerMap.put("peakBucket", (n) -> { this.setPeakBucket(n.getStringValue()); });
        deserializerMap.put("peakOccupancy", (n) -> { this.setPeakOccupancy(n.getDoubleValue()); });
        deserializerMap.put("totalEntries", (n) -> { this.setTotalEntries(n.getDoubleValue()); });
        deserializerMap.put("totalExits", (n) -> { this.setTotalExits(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the peakBucket property value. The peakBucket property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeakBucket() {
        return this.peakBucket;
    }
    /**
     * Gets the peakOccupancy property value. The peakOccupancy property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPeakOccupancy() {
        return this.peakOccupancy;
    }
    /**
     * Gets the totalEntries property value. The totalEntries property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalEntries() {
        return this.totalEntries;
    }
    /**
     * Gets the totalExits property value. The totalExits property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalExits() {
        return this.totalExits;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("currentInside", this.getCurrentInside());
        writer.writeStringValue("peakBucket", this.getPeakBucket());
        writer.writeDoubleValue("peakOccupancy", this.getPeakOccupancy());
        writer.writeDoubleValue("totalEntries", this.getTotalEntries());
        writer.writeDoubleValue("totalExits", this.getTotalExits());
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
     * Sets the currentInside property value. The currentInside property
     * @param value Value to set for the currentInside property.
     */
    public void setCurrentInside(@jakarta.annotation.Nullable final Double value) {
        this.currentInside = value;
    }
    /**
     * Sets the peakBucket property value. The peakBucket property
     * @param value Value to set for the peakBucket property.
     */
    public void setPeakBucket(@jakarta.annotation.Nullable final String value) {
        this.peakBucket = value;
    }
    /**
     * Sets the peakOccupancy property value. The peakOccupancy property
     * @param value Value to set for the peakOccupancy property.
     */
    public void setPeakOccupancy(@jakarta.annotation.Nullable final Double value) {
        this.peakOccupancy = value;
    }
    /**
     * Sets the totalEntries property value. The totalEntries property
     * @param value Value to set for the totalEntries property.
     */
    public void setTotalEntries(@jakarta.annotation.Nullable final Double value) {
        this.totalEntries = value;
    }
    /**
     * Sets the totalExits property value. The totalExits property
     * @param value Value to set for the totalExits property.
     */
    public void setTotalExits(@jakarta.annotation.Nullable final Double value) {
        this.totalExits = value;
    }
}
