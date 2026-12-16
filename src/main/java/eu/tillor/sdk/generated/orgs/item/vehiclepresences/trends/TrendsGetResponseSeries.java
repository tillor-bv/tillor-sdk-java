package eu.tillor.sdk.generated.orgs.item.vehiclepresences.trends;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TrendsGetResponseSeries implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The bucket property
     */
    private String bucket;
    /**
     * The entries property
     */
    private Double entries;
    /**
     * The exits property
     */
    private Double exits;
    /**
     * The occupancy property
     */
    private Double occupancy;
    /**
     * Instantiates a new {@link TrendsGetResponseSeries} and sets the default values.
     */
    public TrendsGetResponseSeries() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TrendsGetResponseSeries}
     */
    @jakarta.annotation.Nonnull
    public static TrendsGetResponseSeries createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TrendsGetResponseSeries();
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
     * Gets the bucket property value. The bucket property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBucket() {
        return this.bucket;
    }
    /**
     * Gets the entries property value. The entries property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getEntries() {
        return this.entries;
    }
    /**
     * Gets the exits property value. The exits property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getExits() {
        return this.exits;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("bucket", (n) -> { this.setBucket(n.getStringValue()); });
        deserializerMap.put("entries", (n) -> { this.setEntries(n.getDoubleValue()); });
        deserializerMap.put("exits", (n) -> { this.setExits(n.getDoubleValue()); });
        deserializerMap.put("occupancy", (n) -> { this.setOccupancy(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the occupancy property value. The occupancy property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOccupancy() {
        return this.occupancy;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("bucket", this.getBucket());
        writer.writeDoubleValue("entries", this.getEntries());
        writer.writeDoubleValue("exits", this.getExits());
        writer.writeDoubleValue("occupancy", this.getOccupancy());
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
     * Sets the bucket property value. The bucket property
     * @param value Value to set for the bucket property.
     */
    public void setBucket(@jakarta.annotation.Nullable final String value) {
        this.bucket = value;
    }
    /**
     * Sets the entries property value. The entries property
     * @param value Value to set for the entries property.
     */
    public void setEntries(@jakarta.annotation.Nullable final Double value) {
        this.entries = value;
    }
    /**
     * Sets the exits property value. The exits property
     * @param value Value to set for the exits property.
     */
    public void setExits(@jakarta.annotation.Nullable final Double value) {
        this.exits = value;
    }
    /**
     * Sets the occupancy property value. The occupancy property
     * @param value Value to set for the occupancy property.
     */
    public void setOccupancy(@jakarta.annotation.Nullable final Double value) {
        this.occupancy = value;
    }
}
