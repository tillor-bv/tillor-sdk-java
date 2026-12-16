package eu.tillor.sdk.generated.orgs.item.booking.catalog;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CatalogGetResponseRates implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The arrivalDays property
     */
    private java.util.List<Integer> arrivalDays;
    /**
     * The id property
     */
    private String id;
    /**
     * The minNights property
     */
    private Integer minNights;
    /**
     * The name property
     */
    private String name;
    /**
     * The pricePerNight property
     */
    private Double pricePerNight;
    /**
     * The priority property
     */
    private Integer priority;
    /**
     * The terrainTypeId property
     */
    private String terrainTypeId;
    /**
     * The validFrom property
     */
    private String validFrom;
    /**
     * The validTo property
     */
    private String validTo;
    /**
     * Instantiates a new {@link CatalogGetResponseRates} and sets the default values.
     */
    public CatalogGetResponseRates() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CatalogGetResponseRates}
     */
    @jakarta.annotation.Nonnull
    public static CatalogGetResponseRates createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CatalogGetResponseRates();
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
     * Gets the arrivalDays property value. The arrivalDays property
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getArrivalDays() {
        return this.arrivalDays;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("arrivalDays", (n) -> { this.setArrivalDays(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("minNights", (n) -> { this.setMinNights(n.getIntegerValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("pricePerNight", (n) -> { this.setPricePerNight(n.getDoubleValue()); });
        deserializerMap.put("priority", (n) -> { this.setPriority(n.getIntegerValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("validFrom", (n) -> { this.setValidFrom(n.getStringValue()); });
        deserializerMap.put("validTo", (n) -> { this.setValidTo(n.getStringValue()); });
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
     * Gets the minNights property value. The minNights property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMinNights() {
        return this.minNights;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the pricePerNight property value. The pricePerNight property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPricePerNight() {
        return this.pricePerNight;
    }
    /**
     * Gets the priority property value. The priority property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPriority() {
        return this.priority;
    }
    /**
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainTypeId() {
        return this.terrainTypeId;
    }
    /**
     * Gets the validFrom property value. The validFrom property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValidFrom() {
        return this.validFrom;
    }
    /**
     * Gets the validTo property value. The validTo property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValidTo() {
        return this.validTo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("arrivalDays", this.getArrivalDays());
        writer.writeStringValue("id", this.getId());
        writer.writeIntegerValue("minNights", this.getMinNights());
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("pricePerNight", this.getPricePerNight());
        writer.writeIntegerValue("priority", this.getPriority());
        writer.writeStringValue("terrainTypeId", this.getTerrainTypeId());
        writer.writeStringValue("validFrom", this.getValidFrom());
        writer.writeStringValue("validTo", this.getValidTo());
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
     * Sets the arrivalDays property value. The arrivalDays property
     * @param value Value to set for the arrivalDays property.
     */
    public void setArrivalDays(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.arrivalDays = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the minNights property value. The minNights property
     * @param value Value to set for the minNights property.
     */
    public void setMinNights(@jakarta.annotation.Nullable final Integer value) {
        this.minNights = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the pricePerNight property value. The pricePerNight property
     * @param value Value to set for the pricePerNight property.
     */
    public void setPricePerNight(@jakarta.annotation.Nullable final Double value) {
        this.pricePerNight = value;
    }
    /**
     * Sets the priority property value. The priority property
     * @param value Value to set for the priority property.
     */
    public void setPriority(@jakarta.annotation.Nullable final Integer value) {
        this.priority = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final String value) {
        this.terrainTypeId = value;
    }
    /**
     * Sets the validFrom property value. The validFrom property
     * @param value Value to set for the validFrom property.
     */
    public void setValidFrom(@jakarta.annotation.Nullable final String value) {
        this.validFrom = value;
    }
    /**
     * Sets the validTo property value. The validTo property
     * @param value Value to set for the validTo property.
     */
    public void setValidTo(@jakarta.annotation.Nullable final String value) {
        this.validTo = value;
    }
}
