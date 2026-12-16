package eu.tillor.sdk.generated.orgs.item.terraintypes.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.AuditLog;
import eu.tillor.sdk.generated.models.EventLog;
import eu.tillor.sdk.generated.models.Terrain;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TerrainTypesGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amenities property
     */
    private java.util.List<String> amenities;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The basePricePerNight property
     */
    private Double basePricePerNight;
    /**
     * The bookableOnline property
     */
    private Boolean bookableOnline;
    /**
     * Only in the response when the request has `include=bookingClosures`.
     */
    private java.util.List<TerrainTypesGetResponseBookingClosures> bookingClosures;
    /**
     * Only in the response when the request has `include=bookingExtras`.
     */
    private java.util.List<TerrainTypesGetResponseBookingExtras> bookingExtras;
    /**
     * Only in the response when the request has `include=bookingPromoCodes`.
     */
    private java.util.List<TerrainTypesGetResponseBookingPromoCodes> bookingPromoCodes;
    /**
     * Only in the response when the request has `include=bookingRates`.
     */
    private java.util.List<TerrainTypesGetResponseBookingRates> bookingRates;
    /**
     * The color property
     */
    private String color;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The description property
     */
    private String description;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The id property
     */
    private String id;
    /**
     * The imageUrls property
     */
    private java.util.List<String> imageUrls;
    /**
     * The includedPersons property
     */
    private Double includedPersons;
    /**
     * The maxNights property
     */
    private Double maxNights;
    /**
     * The maxPersons property
     */
    private Double maxPersons;
    /**
     * The minNights property
     */
    private Double minNights;
    /**
     * The name property
     */
    private String name;
    /**
     * The pricePerAdultPerNight property
     */
    private Double pricePerAdultPerNight;
    /**
     * The pricePerAnimalPerNight property
     */
    private Double pricePerAnimalPerNight;
    /**
     * The pricePerChildPerNight property
     */
    private Double pricePerChildPerNight;
    /**
     * The publicDescription property
     */
    private String publicDescription;
    /**
     * The sortOrder property
     */
    private Double sortOrder;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * Only in the response when the request has `include=terrains`.
     */
    private java.util.List<Terrain> terrains;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link TerrainTypesGetResponse} and sets the default values.
     */
    public TerrainTypesGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainTypesGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static TerrainTypesGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainTypesGetResponse();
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
     * Gets the amenities property value. The amenities property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getAmenities() {
        return this.amenities;
    }
    /**
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
    }
    /**
     * Gets the basePricePerNight property value. The basePricePerNight property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBasePricePerNight() {
        return this.basePricePerNight;
    }
    /**
     * Gets the bookableOnline property value. The bookableOnline property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBookableOnline() {
        return this.bookableOnline;
    }
    /**
     * Gets the bookingClosures property value. Only in the response when the request has `include=bookingClosures`.
     * @return a {@link java.util.List<TerrainTypesGetResponseBookingClosures>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainTypesGetResponseBookingClosures> getBookingClosures() {
        return this.bookingClosures;
    }
    /**
     * Gets the bookingExtras property value. Only in the response when the request has `include=bookingExtras`.
     * @return a {@link java.util.List<TerrainTypesGetResponseBookingExtras>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainTypesGetResponseBookingExtras> getBookingExtras() {
        return this.bookingExtras;
    }
    /**
     * Gets the bookingPromoCodes property value. Only in the response when the request has `include=bookingPromoCodes`.
     * @return a {@link java.util.List<TerrainTypesGetResponseBookingPromoCodes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainTypesGetResponseBookingPromoCodes> getBookingPromoCodes() {
        return this.bookingPromoCodes;
    }
    /**
     * Gets the bookingRates property value. Only in the response when the request has `include=bookingRates`.
     * @return a {@link java.util.List<TerrainTypesGetResponseBookingRates>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainTypesGetResponseBookingRates> getBookingRates() {
        return this.bookingRates;
    }
    /**
     * Gets the color property value. The color property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getColor() {
        return this.color;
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
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @return a {@link java.util.List<EventLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EventLog> getEventLogs() {
        return this.eventLogs;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(27);
        deserializerMap.put("amenities", (n) -> { this.setAmenities(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("basePricePerNight", (n) -> { this.setBasePricePerNight(n.getDoubleValue()); });
        deserializerMap.put("bookableOnline", (n) -> { this.setBookableOnline(n.getBooleanValue()); });
        deserializerMap.put("bookingClosures", (n) -> { this.setBookingClosures(n.getCollectionOfObjectValues(TerrainTypesGetResponseBookingClosures::createFromDiscriminatorValue)); });
        deserializerMap.put("bookingExtras", (n) -> { this.setBookingExtras(n.getCollectionOfObjectValues(TerrainTypesGetResponseBookingExtras::createFromDiscriminatorValue)); });
        deserializerMap.put("bookingPromoCodes", (n) -> { this.setBookingPromoCodes(n.getCollectionOfObjectValues(TerrainTypesGetResponseBookingPromoCodes::createFromDiscriminatorValue)); });
        deserializerMap.put("bookingRates", (n) -> { this.setBookingRates(n.getCollectionOfObjectValues(TerrainTypesGetResponseBookingRates::createFromDiscriminatorValue)); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("imageUrls", (n) -> { this.setImageUrls(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("includedPersons", (n) -> { this.setIncludedPersons(n.getDoubleValue()); });
        deserializerMap.put("maxNights", (n) -> { this.setMaxNights(n.getDoubleValue()); });
        deserializerMap.put("maxPersons", (n) -> { this.setMaxPersons(n.getDoubleValue()); });
        deserializerMap.put("minNights", (n) -> { this.setMinNights(n.getDoubleValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("pricePerAdultPerNight", (n) -> { this.setPricePerAdultPerNight(n.getDoubleValue()); });
        deserializerMap.put("pricePerAnimalPerNight", (n) -> { this.setPricePerAnimalPerNight(n.getDoubleValue()); });
        deserializerMap.put("pricePerChildPerNight", (n) -> { this.setPricePerChildPerNight(n.getDoubleValue()); });
        deserializerMap.put("publicDescription", (n) -> { this.setPublicDescription(n.getStringValue()); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getDoubleValue()); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("terrains", (n) -> { this.setTerrains(n.getCollectionOfObjectValues(Terrain::createFromDiscriminatorValue)); });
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
     * Gets the imageUrls property value. The imageUrls property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getImageUrls() {
        return this.imageUrls;
    }
    /**
     * Gets the includedPersons property value. The includedPersons property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getIncludedPersons() {
        return this.includedPersons;
    }
    /**
     * Gets the maxNights property value. The maxNights property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaxNights() {
        return this.maxNights;
    }
    /**
     * Gets the maxPersons property value. The maxPersons property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaxPersons() {
        return this.maxPersons;
    }
    /**
     * Gets the minNights property value. The minNights property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMinNights() {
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
     * Gets the pricePerAdultPerNight property value. The pricePerAdultPerNight property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPricePerAdultPerNight() {
        return this.pricePerAdultPerNight;
    }
    /**
     * Gets the pricePerAnimalPerNight property value. The pricePerAnimalPerNight property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPricePerAnimalPerNight() {
        return this.pricePerAnimalPerNight;
    }
    /**
     * Gets the pricePerChildPerNight property value. The pricePerChildPerNight property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPricePerChildPerNight() {
        return this.pricePerChildPerNight;
    }
    /**
     * Gets the publicDescription property value. The publicDescription property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPublicDescription() {
        return this.publicDescription;
    }
    /**
     * Gets the sortOrder property value. The sortOrder property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSortOrder() {
        return this.sortOrder;
    }
    /**
     * Gets the taxPercentage property value. The taxPercentage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTaxPercentage() {
        return this.taxPercentage;
    }
    /**
     * Gets the terrains property value. Only in the response when the request has `include=terrains`.
     * @return a {@link java.util.List<Terrain>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Terrain> getTerrains() {
        return this.terrains;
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
        writer.writeCollectionOfPrimitiveValues("amenities", this.getAmenities());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeDoubleValue("basePricePerNight", this.getBasePricePerNight());
        writer.writeBooleanValue("bookableOnline", this.getBookableOnline());
        writer.writeCollectionOfObjectValues("bookingClosures", this.getBookingClosures());
        writer.writeCollectionOfObjectValues("bookingExtras", this.getBookingExtras());
        writer.writeCollectionOfObjectValues("bookingPromoCodes", this.getBookingPromoCodes());
        writer.writeCollectionOfObjectValues("bookingRates", this.getBookingRates());
        writer.writeStringValue("color", this.getColor());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfPrimitiveValues("imageUrls", this.getImageUrls());
        writer.writeDoubleValue("includedPersons", this.getIncludedPersons());
        writer.writeDoubleValue("maxNights", this.getMaxNights());
        writer.writeDoubleValue("maxPersons", this.getMaxPersons());
        writer.writeDoubleValue("minNights", this.getMinNights());
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("pricePerAdultPerNight", this.getPricePerAdultPerNight());
        writer.writeDoubleValue("pricePerAnimalPerNight", this.getPricePerAnimalPerNight());
        writer.writeDoubleValue("pricePerChildPerNight", this.getPricePerChildPerNight());
        writer.writeStringValue("publicDescription", this.getPublicDescription());
        writer.writeDoubleValue("sortOrder", this.getSortOrder());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeCollectionOfObjectValues("terrains", this.getTerrains());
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
     * Sets the amenities property value. The amenities property
     * @param value Value to set for the amenities property.
     */
    public void setAmenities(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.amenities = value;
    }
    /**
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the basePricePerNight property value. The basePricePerNight property
     * @param value Value to set for the basePricePerNight property.
     */
    public void setBasePricePerNight(@jakarta.annotation.Nullable final Double value) {
        this.basePricePerNight = value;
    }
    /**
     * Sets the bookableOnline property value. The bookableOnline property
     * @param value Value to set for the bookableOnline property.
     */
    public void setBookableOnline(@jakarta.annotation.Nullable final Boolean value) {
        this.bookableOnline = value;
    }
    /**
     * Sets the bookingClosures property value. Only in the response when the request has `include=bookingClosures`.
     * @param value Value to set for the bookingClosures property.
     */
    public void setBookingClosures(@jakarta.annotation.Nullable final java.util.List<TerrainTypesGetResponseBookingClosures> value) {
        this.bookingClosures = value;
    }
    /**
     * Sets the bookingExtras property value. Only in the response when the request has `include=bookingExtras`.
     * @param value Value to set for the bookingExtras property.
     */
    public void setBookingExtras(@jakarta.annotation.Nullable final java.util.List<TerrainTypesGetResponseBookingExtras> value) {
        this.bookingExtras = value;
    }
    /**
     * Sets the bookingPromoCodes property value. Only in the response when the request has `include=bookingPromoCodes`.
     * @param value Value to set for the bookingPromoCodes property.
     */
    public void setBookingPromoCodes(@jakarta.annotation.Nullable final java.util.List<TerrainTypesGetResponseBookingPromoCodes> value) {
        this.bookingPromoCodes = value;
    }
    /**
     * Sets the bookingRates property value. Only in the response when the request has `include=bookingRates`.
     * @param value Value to set for the bookingRates property.
     */
    public void setBookingRates(@jakarta.annotation.Nullable final java.util.List<TerrainTypesGetResponseBookingRates> value) {
        this.bookingRates = value;
    }
    /**
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final String value) {
        this.color = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the imageUrls property value. The imageUrls property
     * @param value Value to set for the imageUrls property.
     */
    public void setImageUrls(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.imageUrls = value;
    }
    /**
     * Sets the includedPersons property value. The includedPersons property
     * @param value Value to set for the includedPersons property.
     */
    public void setIncludedPersons(@jakarta.annotation.Nullable final Double value) {
        this.includedPersons = value;
    }
    /**
     * Sets the maxNights property value. The maxNights property
     * @param value Value to set for the maxNights property.
     */
    public void setMaxNights(@jakarta.annotation.Nullable final Double value) {
        this.maxNights = value;
    }
    /**
     * Sets the maxPersons property value. The maxPersons property
     * @param value Value to set for the maxPersons property.
     */
    public void setMaxPersons(@jakarta.annotation.Nullable final Double value) {
        this.maxPersons = value;
    }
    /**
     * Sets the minNights property value. The minNights property
     * @param value Value to set for the minNights property.
     */
    public void setMinNights(@jakarta.annotation.Nullable final Double value) {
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
     * Sets the pricePerAdultPerNight property value. The pricePerAdultPerNight property
     * @param value Value to set for the pricePerAdultPerNight property.
     */
    public void setPricePerAdultPerNight(@jakarta.annotation.Nullable final Double value) {
        this.pricePerAdultPerNight = value;
    }
    /**
     * Sets the pricePerAnimalPerNight property value. The pricePerAnimalPerNight property
     * @param value Value to set for the pricePerAnimalPerNight property.
     */
    public void setPricePerAnimalPerNight(@jakarta.annotation.Nullable final Double value) {
        this.pricePerAnimalPerNight = value;
    }
    /**
     * Sets the pricePerChildPerNight property value. The pricePerChildPerNight property
     * @param value Value to set for the pricePerChildPerNight property.
     */
    public void setPricePerChildPerNight(@jakarta.annotation.Nullable final Double value) {
        this.pricePerChildPerNight = value;
    }
    /**
     * Sets the publicDescription property value. The publicDescription property
     * @param value Value to set for the publicDescription property.
     */
    public void setPublicDescription(@jakarta.annotation.Nullable final String value) {
        this.publicDescription = value;
    }
    /**
     * Sets the sortOrder property value. The sortOrder property
     * @param value Value to set for the sortOrder property.
     */
    public void setSortOrder(@jakarta.annotation.Nullable final Double value) {
        this.sortOrder = value;
    }
    /**
     * Sets the taxPercentage property value. The taxPercentage property
     * @param value Value to set for the taxPercentage property.
     */
    public void setTaxPercentage(@jakarta.annotation.Nullable final Double value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the terrains property value. Only in the response when the request has `include=terrains`.
     * @param value Value to set for the terrains property.
     */
    public void setTerrains(@jakarta.annotation.Nullable final java.util.List<Terrain> value) {
        this.terrains = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
