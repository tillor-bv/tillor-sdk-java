package eu.tillor.sdk.generated.orgs.item.terrains;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.AuditLog;
import eu.tillor.sdk.generated.models.Comment;
import eu.tillor.sdk.generated.models.EventLog;
import eu.tillor.sdk.generated.models.MeterWithLastReading;
import eu.tillor.sdk.generated.models.OccupationWithCustomer;
import eu.tillor.sdk.generated.models.Reservation;
import eu.tillor.sdk.generated.models.Task;
import eu.tillor.sdk.generated.models.Thermostat;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TerrainsGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The bookable property
     */
    private Boolean bookable;
    /**
     * The calculatedTariff property
     */
    private Object calculatedTariff;
    /**
     * Only in the response when the request has `include=comments`.
     */
    private java.util.List<Comment> comments;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private TerrainsGetResponseItemsCustomer customer;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The geoJson property
     */
    private TerrainsGetResponseItemsGeoJson geoJson;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * Only in the response when the request has `include=meterCabinets`.
     */
    private java.util.List<TerrainsGetResponseItemsMeterCabinets> meterCabinets;
    /**
     * Only in the response when the request has `include=meters`.
     */
    private java.util.List<MeterWithLastReading> meters;
    /**
     * The name property
     */
    private String name;
    /**
     * Only in the response when the request has `include=occupation`.
     */
    private TerrainsGetResponseItemsOccupation occupation;
    /**
     * Only in the response when the request has `include=occupations`.
     */
    private java.util.List<OccupationWithCustomer> occupations;
    /**
     * Only in the response when the request has `include=reservations`.
     */
    private java.util.List<Reservation> reservations;
    /**
     * The surfaceArea property
     */
    private Double surfaceArea;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<Task> tasks;
    /**
     * Only in the response when the request has `include=terrainType`.
     */
    private TerrainsGetResponseItemsTerrainType terrainType;
    /**
     * The terrainTypeId property
     */
    private String terrainTypeId;
    /**
     * Only in the response when the request has `include=thermostats`.
     */
    private java.util.List<Thermostat> thermostats;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link TerrainsGetResponseItems} and sets the default values.
     */
    public TerrainsGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsGetResponseItems();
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
     * Gets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @return a {@link java.util.List<AuditLog>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AuditLog> getAuditLogs() {
        return this.auditLogs;
    }
    /**
     * Gets the bookable property value. The bookable property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBookable() {
        return this.bookable;
    }
    /**
     * Gets the calculatedTariff property value. The calculatedTariff property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCalculatedTariff() {
        return this.calculatedTariff;
    }
    /**
     * Gets the comments property value. Only in the response when the request has `include=comments`.
     * @return a {@link java.util.List<Comment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Comment> getComments() {
        return this.comments;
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
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link TerrainsGetResponseItemsCustomer}
     */
    @jakarta.annotation.Nullable
    public TerrainsGetResponseItemsCustomer getCustomer() {
        return this.customer;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCustomFields() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(24);
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("bookable", (n) -> { this.setBookable(n.getBooleanValue()); });
        deserializerMap.put("calculatedTariff", (n) -> { this.setCalculatedTariff(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getCollectionOfObjectValues(Comment::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(TerrainsGetResponseItemsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(TerrainsGetResponseItemsGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meterCabinets", (n) -> { this.setMeterCabinets(n.getCollectionOfObjectValues(TerrainsGetResponseItemsMeterCabinets::createFromDiscriminatorValue)); });
        deserializerMap.put("meters", (n) -> { this.setMeters(n.getCollectionOfObjectValues(MeterWithLastReading::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("occupation", (n) -> { this.setOccupation(n.getObjectValue(TerrainsGetResponseItemsOccupation::createFromDiscriminatorValue)); });
        deserializerMap.put("occupations", (n) -> { this.setOccupations(n.getCollectionOfObjectValues(OccupationWithCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("reservations", (n) -> { this.setReservations(n.getCollectionOfObjectValues(Reservation::createFromDiscriminatorValue)); });
        deserializerMap.put("surfaceArea", (n) -> { this.setSurfaceArea(n.getDoubleValue()); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainType", (n) -> { this.setTerrainType(n.getObjectValue(TerrainsGetResponseItemsTerrainType::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("thermostats", (n) -> { this.setThermostats(n.getCollectionOfObjectValues(Thermostat::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link TerrainsGetResponseItemsGeoJson}
     */
    @jakarta.annotation.Nullable
    public TerrainsGetResponseItemsGeoJson getGeoJson() {
        return this.geoJson;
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
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the meterCabinets property value. Only in the response when the request has `include=meterCabinets`.
     * @return a {@link java.util.List<TerrainsGetResponseItemsMeterCabinets>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainsGetResponseItemsMeterCabinets> getMeterCabinets() {
        return this.meterCabinets;
    }
    /**
     * Gets the meters property value. Only in the response when the request has `include=meters`.
     * @return a {@link java.util.List<MeterWithLastReading>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MeterWithLastReading> getMeters() {
        return this.meters;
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
     * Gets the occupation property value. Only in the response when the request has `include=occupation`.
     * @return a {@link TerrainsGetResponseItemsOccupation}
     */
    @jakarta.annotation.Nullable
    public TerrainsGetResponseItemsOccupation getOccupation() {
        return this.occupation;
    }
    /**
     * Gets the occupations property value. Only in the response when the request has `include=occupations`.
     * @return a {@link java.util.List<OccupationWithCustomer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OccupationWithCustomer> getOccupations() {
        return this.occupations;
    }
    /**
     * Gets the reservations property value. Only in the response when the request has `include=reservations`.
     * @return a {@link java.util.List<Reservation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Reservation> getReservations() {
        return this.reservations;
    }
    /**
     * Gets the surfaceArea property value. The surfaceArea property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSurfaceArea() {
        return this.surfaceArea;
    }
    /**
     * Gets the tasks property value. Only in the response when the request has `include=tasks`.
     * @return a {@link java.util.List<Task>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Task> getTasks() {
        return this.tasks;
    }
    /**
     * Gets the terrainType property value. Only in the response when the request has `include=terrainType`.
     * @return a {@link TerrainsGetResponseItemsTerrainType}
     */
    @jakarta.annotation.Nullable
    public TerrainsGetResponseItemsTerrainType getTerrainType() {
        return this.terrainType;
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
     * Gets the thermostats property value. Only in the response when the request has `include=thermostats`.
     * @return a {@link java.util.List<Thermostat>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Thermostat> getThermostats() {
        return this.thermostats;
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
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeBooleanValue("bookable", this.getBookable());
        writer.writeObjectValue("calculatedTariff", eu.tillor.sdk.internal.Json.toNode(this.getCalculatedTariff()));
        writer.writeCollectionOfObjectValues("comments", this.getComments());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeObjectValue("geoJson", this.getGeoJson());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeCollectionOfObjectValues("meterCabinets", this.getMeterCabinets());
        writer.writeCollectionOfObjectValues("meters", this.getMeters());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("occupation", this.getOccupation());
        writer.writeCollectionOfObjectValues("occupations", this.getOccupations());
        writer.writeCollectionOfObjectValues("reservations", this.getReservations());
        writer.writeDoubleValue("surfaceArea", this.getSurfaceArea());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeObjectValue("terrainType", this.getTerrainType());
        writer.writeStringValue("terrainTypeId", this.getTerrainTypeId());
        writer.writeCollectionOfObjectValues("thermostats", this.getThermostats());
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
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the bookable property value. The bookable property
     * @param value Value to set for the bookable property.
     */
    public void setBookable(@jakarta.annotation.Nullable final Boolean value) {
        this.bookable = value;
    }
    /**
     * Sets the calculatedTariff property value. The calculatedTariff property
     * @param value Value to set for the calculatedTariff property.
     */
    public void setCalculatedTariff(@jakarta.annotation.Nullable final Object value) {
        this.calculatedTariff = value;
    }
    /**
     * Sets the comments property value. Only in the response when the request has `include=comments`.
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final java.util.List<Comment> value) {
        this.comments = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final TerrainsGetResponseItemsCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final Object value) {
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
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the geoJson property value. The geoJson property
     * @param value Value to set for the geoJson property.
     */
    public void setGeoJson(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJson value) {
        this.geoJson = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the meterCabinets property value. Only in the response when the request has `include=meterCabinets`.
     * @param value Value to set for the meterCabinets property.
     */
    public void setMeterCabinets(@jakarta.annotation.Nullable final java.util.List<TerrainsGetResponseItemsMeterCabinets> value) {
        this.meterCabinets = value;
    }
    /**
     * Sets the meters property value. Only in the response when the request has `include=meters`.
     * @param value Value to set for the meters property.
     */
    public void setMeters(@jakarta.annotation.Nullable final java.util.List<MeterWithLastReading> value) {
        this.meters = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the occupation property value. Only in the response when the request has `include=occupation`.
     * @param value Value to set for the occupation property.
     */
    public void setOccupation(@jakarta.annotation.Nullable final TerrainsGetResponseItemsOccupation value) {
        this.occupation = value;
    }
    /**
     * Sets the occupations property value. Only in the response when the request has `include=occupations`.
     * @param value Value to set for the occupations property.
     */
    public void setOccupations(@jakarta.annotation.Nullable final java.util.List<OccupationWithCustomer> value) {
        this.occupations = value;
    }
    /**
     * Sets the reservations property value. Only in the response when the request has `include=reservations`.
     * @param value Value to set for the reservations property.
     */
    public void setReservations(@jakarta.annotation.Nullable final java.util.List<Reservation> value) {
        this.reservations = value;
    }
    /**
     * Sets the surfaceArea property value. The surfaceArea property
     * @param value Value to set for the surfaceArea property.
     */
    public void setSurfaceArea(@jakarta.annotation.Nullable final Double value) {
        this.surfaceArea = value;
    }
    /**
     * Sets the tasks property value. Only in the response when the request has `include=tasks`.
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<Task> value) {
        this.tasks = value;
    }
    /**
     * Sets the terrainType property value. Only in the response when the request has `include=terrainType`.
     * @param value Value to set for the terrainType property.
     */
    public void setTerrainType(@jakarta.annotation.Nullable final TerrainsGetResponseItemsTerrainType value) {
        this.terrainType = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final String value) {
        this.terrainTypeId = value;
    }
    /**
     * Sets the thermostats property value. Only in the response when the request has `include=thermostats`.
     * @param value Value to set for the thermostats property.
     */
    public void setThermostats(@jakarta.annotation.Nullable final java.util.List<Thermostat> value) {
        this.thermostats = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link TerrainsGetResponseItemsGeoJsonMember1}, {@link TerrainsGetResponseItemsGeoJsonMember2}, {@link TerrainsGetResponseItemsGeoJsonMember3}, {@link TerrainsGetResponseItemsGeoJsonMember4}, {@link TerrainsGetResponseItemsGeoJsonMember5}, {@link TerrainsGetResponseItemsGeoJsonMember6}, {@link TerrainsGetResponseItemsGeoJsonMember7}, {@link TerrainsGetResponseItemsGeoJsonMember8}, {@link TerrainsGetResponseItemsGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsGetResponseItemsGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1}
         */
        private TerrainsGetResponseItemsGeoJsonMember1 terrainsGetResponseItemsGeoJsonMember1;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember2}
         */
        private TerrainsGetResponseItemsGeoJsonMember2 terrainsGetResponseItemsGeoJsonMember2;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember3}
         */
        private TerrainsGetResponseItemsGeoJsonMember3 terrainsGetResponseItemsGeoJsonMember3;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember4}
         */
        private TerrainsGetResponseItemsGeoJsonMember4 terrainsGetResponseItemsGeoJsonMember4;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember5}
         */
        private TerrainsGetResponseItemsGeoJsonMember5 terrainsGetResponseItemsGeoJsonMember5;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember6}
         */
        private TerrainsGetResponseItemsGeoJsonMember6 terrainsGetResponseItemsGeoJsonMember6;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember7}
         */
        private TerrainsGetResponseItemsGeoJsonMember7 terrainsGetResponseItemsGeoJsonMember7;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember8}
         */
        private TerrainsGetResponseItemsGeoJsonMember8 terrainsGetResponseItemsGeoJsonMember8;
        /**
         * Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember9}
         */
        private TerrainsGetResponseItemsGeoJsonMember9 terrainsGetResponseItemsGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsGetResponseItemsGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsGetResponseItemsGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsGetResponseItemsGeoJson result = new TerrainsGetResponseItemsGeoJson();
            result.setTerrainsGetResponseItemsGeoJsonMember1(new TerrainsGetResponseItemsGeoJsonMember1());
            result.setTerrainsGetResponseItemsGeoJsonMember2(new TerrainsGetResponseItemsGeoJsonMember2());
            result.setTerrainsGetResponseItemsGeoJsonMember3(new TerrainsGetResponseItemsGeoJsonMember3());
            result.setTerrainsGetResponseItemsGeoJsonMember4(new TerrainsGetResponseItemsGeoJsonMember4());
            result.setTerrainsGetResponseItemsGeoJsonMember5(new TerrainsGetResponseItemsGeoJsonMember5());
            result.setTerrainsGetResponseItemsGeoJsonMember6(new TerrainsGetResponseItemsGeoJsonMember6());
            result.setTerrainsGetResponseItemsGeoJsonMember7(new TerrainsGetResponseItemsGeoJsonMember7());
            result.setTerrainsGetResponseItemsGeoJsonMember8(new TerrainsGetResponseItemsGeoJsonMember8());
            result.setTerrainsGetResponseItemsGeoJsonMember9(new TerrainsGetResponseItemsGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsGetResponseItemsGeoJsonMember1() != null || this.getTerrainsGetResponseItemsGeoJsonMember2() != null || this.getTerrainsGetResponseItemsGeoJsonMember3() != null || this.getTerrainsGetResponseItemsGeoJsonMember4() != null || this.getTerrainsGetResponseItemsGeoJsonMember5() != null || this.getTerrainsGetResponseItemsGeoJsonMember6() != null || this.getTerrainsGetResponseItemsGeoJsonMember7() != null || this.getTerrainsGetResponseItemsGeoJsonMember8() != null || this.getTerrainsGetResponseItemsGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsGetResponseItemsGeoJsonMember1(), this.getTerrainsGetResponseItemsGeoJsonMember2(), this.getTerrainsGetResponseItemsGeoJsonMember3(), this.getTerrainsGetResponseItemsGeoJsonMember4(), this.getTerrainsGetResponseItemsGeoJsonMember5(), this.getTerrainsGetResponseItemsGeoJsonMember6(), this.getTerrainsGetResponseItemsGeoJsonMember7(), this.getTerrainsGetResponseItemsGeoJsonMember8(), this.getTerrainsGetResponseItemsGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember1 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember1 getTerrainsGetResponseItemsGeoJsonMember1() {
            return this.terrainsGetResponseItemsGeoJsonMember1;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember2 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember2}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember2 getTerrainsGetResponseItemsGeoJsonMember2() {
            return this.terrainsGetResponseItemsGeoJsonMember2;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember3 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember3}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember3 getTerrainsGetResponseItemsGeoJsonMember3() {
            return this.terrainsGetResponseItemsGeoJsonMember3;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember4 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember4}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember4 getTerrainsGetResponseItemsGeoJsonMember4() {
            return this.terrainsGetResponseItemsGeoJsonMember4;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember5 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember5}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember5 getTerrainsGetResponseItemsGeoJsonMember5() {
            return this.terrainsGetResponseItemsGeoJsonMember5;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember6 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember6}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember6 getTerrainsGetResponseItemsGeoJsonMember6() {
            return this.terrainsGetResponseItemsGeoJsonMember6;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember7 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember7}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember7 getTerrainsGetResponseItemsGeoJsonMember7() {
            return this.terrainsGetResponseItemsGeoJsonMember7;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember8 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember8}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember8 getTerrainsGetResponseItemsGeoJsonMember8() {
            return this.terrainsGetResponseItemsGeoJsonMember8;
        }
        /**
         * Gets the terrainsGetResponse_items_geoJsonMember9 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember9}
         * @return a {@link TerrainsGetResponseItemsGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseItemsGeoJsonMember9 getTerrainsGetResponseItemsGeoJsonMember9() {
            return this.terrainsGetResponseItemsGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsGetResponseItemsGeoJsonMember1(), this.getTerrainsGetResponseItemsGeoJsonMember2(), this.getTerrainsGetResponseItemsGeoJsonMember3(), this.getTerrainsGetResponseItemsGeoJsonMember4(), this.getTerrainsGetResponseItemsGeoJsonMember5(), this.getTerrainsGetResponseItemsGeoJsonMember6(), this.getTerrainsGetResponseItemsGeoJsonMember7(), this.getTerrainsGetResponseItemsGeoJsonMember8(), this.getTerrainsGetResponseItemsGeoJsonMember9());
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember1 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember1}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember1 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember1(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember1 value) {
            this.terrainsGetResponseItemsGeoJsonMember1 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember2 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember2}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember2 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember2(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember2 value) {
            this.terrainsGetResponseItemsGeoJsonMember2 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember3 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember3}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember3 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember3(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember3 value) {
            this.terrainsGetResponseItemsGeoJsonMember3 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember4 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember4}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember4 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember4(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember4 value) {
            this.terrainsGetResponseItemsGeoJsonMember4 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember5 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember5}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember5 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember5(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember5 value) {
            this.terrainsGetResponseItemsGeoJsonMember5 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember6 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember6}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember6 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember6(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember6 value) {
            this.terrainsGetResponseItemsGeoJsonMember6 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember7 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember7}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember7 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember7(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember7 value) {
            this.terrainsGetResponseItemsGeoJsonMember7 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember8 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember8}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember8 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember8(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember8 value) {
            this.terrainsGetResponseItemsGeoJsonMember8 = value;
        }
        /**
         * Sets the terrainsGetResponse_items_geoJsonMember9 property value. Composed type representation for type {@link TerrainsGetResponseItemsGeoJsonMember9}
         * @param value Value to set for the terrainsGetResponse_items_geoJsonMember9 property.
         */
        public void setTerrainsGetResponseItemsGeoJsonMember9(@jakarta.annotation.Nullable final TerrainsGetResponseItemsGeoJsonMember9 value) {
            this.terrainsGetResponseItemsGeoJsonMember9 = value;
        }
    }
}
