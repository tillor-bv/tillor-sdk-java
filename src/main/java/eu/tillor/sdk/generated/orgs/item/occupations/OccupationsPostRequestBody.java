package eu.tillor.sdk.generated.orgs.item.occupations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The customFields property
     */
    private OccupationsPostRequestBodyCustomFields customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * The extendProductId property
     */
    private String extendProductId;
    /**
     * The invoicedUntil property
     */
    private OffsetDateTime invoicedUntil;
    /**
     * The occupationType property
     */
    private OccupationsPostRequestBodyOccupationType occupationType;
    /**
     * The paidUntil property
     */
    private OffsetDateTime paidUntil;
    /**
     * The price property
     */
    private Double price;
    /**
     * The rentPeriod property
     */
    private OccupationsPostRequestBodyRentPeriod rentPeriod;
    /**
     * The startReadings property
     */
    private java.util.List<OccupationsPostRequestBodyStartReadings> startReadings;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * Instantiates a new {@link OccupationsPostRequestBody} and sets the default values.
     */
    public OccupationsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsPostRequestBody();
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
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link OccupationsPostRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public OccupationsPostRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the extendProductId property value. The extendProductId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExtendProductId() {
        return this.extendProductId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(OccupationsPostRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("extendProductId", (n) -> { this.setExtendProductId(n.getStringValue()); });
        deserializerMap.put("invoicedUntil", (n) -> { this.setInvoicedUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("occupationType", (n) -> { this.setOccupationType(n.getEnumValue(OccupationsPostRequestBodyOccupationType::forValue)); });
        deserializerMap.put("paidUntil", (n) -> { this.setPaidUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("price", (n) -> { this.setPrice(n.getDoubleValue()); });
        deserializerMap.put("rentPeriod", (n) -> { this.setRentPeriod(n.getObjectValue(OccupationsPostRequestBodyRentPeriod::createFromDiscriminatorValue)); });
        deserializerMap.put("startReadings", (n) -> { this.setStartReadings(n.getCollectionOfObjectValues(OccupationsPostRequestBodyStartReadings::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the invoicedUntil property value. The invoicedUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getInvoicedUntil() {
        return this.invoicedUntil;
    }
    /**
     * Gets the occupationType property value. The occupationType property
     * @return a {@link OccupationsPostRequestBodyOccupationType}
     */
    @jakarta.annotation.Nullable
    public OccupationsPostRequestBodyOccupationType getOccupationType() {
        return this.occupationType;
    }
    /**
     * Gets the paidUntil property value. The paidUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPaidUntil() {
        return this.paidUntil;
    }
    /**
     * Gets the price property value. The price property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPrice() {
        return this.price;
    }
    /**
     * Gets the rentPeriod property value. The rentPeriod property
     * @return a {@link OccupationsPostRequestBodyRentPeriod}
     */
    @jakarta.annotation.Nullable
    public OccupationsPostRequestBodyRentPeriod getRentPeriod() {
        return this.rentPeriod;
    }
    /**
     * Gets the startReadings property value. The startReadings property
     * @return a {@link java.util.List<OccupationsPostRequestBodyStartReadings>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OccupationsPostRequestBodyStartReadings> getStartReadings() {
        return this.startReadings;
    }
    /**
     * Gets the terrainId property value. The terrainId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainId() {
        return this.terrainId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("extendProductId", this.getExtendProductId());
        writer.writeOffsetDateTimeValue("invoicedUntil", this.getInvoicedUntil());
        writer.writeEnumValue("occupationType", this.getOccupationType());
        writer.writeOffsetDateTimeValue("paidUntil", this.getPaidUntil());
        writer.writeDoubleValue("price", this.getPrice());
        writer.writeObjectValue("rentPeriod", this.getRentPeriod());
        writer.writeCollectionOfObjectValues("startReadings", this.getStartReadings());
        writer.writeStringValue("terrainId", this.getTerrainId());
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
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final OccupationsPostRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the extendProductId property value. The extendProductId property
     * @param value Value to set for the extendProductId property.
     */
    public void setExtendProductId(@jakarta.annotation.Nullable final String value) {
        this.extendProductId = value;
    }
    /**
     * Sets the invoicedUntil property value. The invoicedUntil property
     * @param value Value to set for the invoicedUntil property.
     */
    public void setInvoicedUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.invoicedUntil = value;
    }
    /**
     * Sets the occupationType property value. The occupationType property
     * @param value Value to set for the occupationType property.
     */
    public void setOccupationType(@jakarta.annotation.Nullable final OccupationsPostRequestBodyOccupationType value) {
        this.occupationType = value;
    }
    /**
     * Sets the paidUntil property value. The paidUntil property
     * @param value Value to set for the paidUntil property.
     */
    public void setPaidUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.paidUntil = value;
    }
    /**
     * Sets the price property value. The price property
     * @param value Value to set for the price property.
     */
    public void setPrice(@jakarta.annotation.Nullable final Double value) {
        this.price = value;
    }
    /**
     * Sets the rentPeriod property value. The rentPeriod property
     * @param value Value to set for the rentPeriod property.
     */
    public void setRentPeriod(@jakarta.annotation.Nullable final OccupationsPostRequestBodyRentPeriod value) {
        this.rentPeriod = value;
    }
    /**
     * Sets the startReadings property value. The startReadings property
     * @param value Value to set for the startReadings property.
     */
    public void setStartReadings(@jakarta.annotation.Nullable final java.util.List<OccupationsPostRequestBodyStartReadings> value) {
        this.startReadings = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final String value) {
        this.terrainId = value;
    }
}
