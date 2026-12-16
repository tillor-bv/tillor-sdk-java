package eu.tillor.sdk.generated.orgs.item.terrains.item;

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
import eu.tillor.sdk.generated.models.Occupation;
import eu.tillor.sdk.generated.models.Reservation;
import eu.tillor.sdk.generated.models.Task;
import eu.tillor.sdk.generated.models.Thermostat;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TerrainsGetResponse implements AdditionalDataHolder, Parsable {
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
    private TerrainsGetResponseCustomer customer;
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
    private TerrainsGetResponseGeoJson geoJson;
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
    private java.util.List<TerrainsGetResponseMeterCabinets> meterCabinets;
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
    private TerrainsGetResponseOccupation occupation;
    /**
     * Only in the response when the request has `include=occupations`.
     */
    private java.util.List<Occupation> occupations;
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
    private TerrainsGetResponseTerrainType terrainType;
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
     * Instantiates a new {@link TerrainsGetResponse} and sets the default values.
     */
    public TerrainsGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TerrainsGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static TerrainsGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TerrainsGetResponse();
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
     * @return a {@link TerrainsGetResponseCustomer}
     */
    @jakarta.annotation.Nullable
    public TerrainsGetResponseCustomer getCustomer() {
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
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(TerrainsGetResponseCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("geoJson", (n) -> { this.setGeoJson(n.getObjectValue(TerrainsGetResponseGeoJson::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meterCabinets", (n) -> { this.setMeterCabinets(n.getCollectionOfObjectValues(TerrainsGetResponseMeterCabinets::createFromDiscriminatorValue)); });
        deserializerMap.put("meters", (n) -> { this.setMeters(n.getCollectionOfObjectValues(MeterWithLastReading::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("occupation", (n) -> { this.setOccupation(n.getObjectValue(TerrainsGetResponseOccupation::createFromDiscriminatorValue)); });
        deserializerMap.put("occupations", (n) -> { this.setOccupations(n.getCollectionOfObjectValues(Occupation::createFromDiscriminatorValue)); });
        deserializerMap.put("reservations", (n) -> { this.setReservations(n.getCollectionOfObjectValues(Reservation::createFromDiscriminatorValue)); });
        deserializerMap.put("surfaceArea", (n) -> { this.setSurfaceArea(n.getDoubleValue()); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainType", (n) -> { this.setTerrainType(n.getObjectValue(TerrainsGetResponseTerrainType::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getStringValue()); });
        deserializerMap.put("thermostats", (n) -> { this.setThermostats(n.getCollectionOfObjectValues(Thermostat::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the geoJson property value. The geoJson property
     * @return a {@link TerrainsGetResponseGeoJson}
     */
    @jakarta.annotation.Nullable
    public TerrainsGetResponseGeoJson getGeoJson() {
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
     * @return a {@link java.util.List<TerrainsGetResponseMeterCabinets>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TerrainsGetResponseMeterCabinets> getMeterCabinets() {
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
     * @return a {@link TerrainsGetResponseOccupation}
     */
    @jakarta.annotation.Nullable
    public TerrainsGetResponseOccupation getOccupation() {
        return this.occupation;
    }
    /**
     * Gets the occupations property value. Only in the response when the request has `include=occupations`.
     * @return a {@link java.util.List<Occupation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Occupation> getOccupations() {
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
     * @return a {@link TerrainsGetResponseTerrainType}
     */
    @jakarta.annotation.Nullable
    public TerrainsGetResponseTerrainType getTerrainType() {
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
    public void setCustomer(@jakarta.annotation.Nullable final TerrainsGetResponseCustomer value) {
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
    public void setGeoJson(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJson value) {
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
    public void setMeterCabinets(@jakarta.annotation.Nullable final java.util.List<TerrainsGetResponseMeterCabinets> value) {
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
    public void setOccupation(@jakarta.annotation.Nullable final TerrainsGetResponseOccupation value) {
        this.occupation = value;
    }
    /**
     * Sets the occupations property value. Only in the response when the request has `include=occupations`.
     * @param value Value to set for the occupations property.
     */
    public void setOccupations(@jakarta.annotation.Nullable final java.util.List<Occupation> value) {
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
    public void setTerrainType(@jakarta.annotation.Nullable final TerrainsGetResponseTerrainType value) {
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
     * Composed type wrapper for classes {@link TerrainsGetResponseGeoJsonMember1}, {@link TerrainsGetResponseGeoJsonMember2}, {@link TerrainsGetResponseGeoJsonMember3}, {@link TerrainsGetResponseGeoJsonMember4}, {@link TerrainsGetResponseGeoJsonMember5}, {@link TerrainsGetResponseGeoJsonMember6}, {@link TerrainsGetResponseGeoJsonMember7}, {@link TerrainsGetResponseGeoJsonMember8}, {@link TerrainsGetResponseGeoJsonMember9}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TerrainsGetResponseGeoJson implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1}
         */
        private TerrainsGetResponseGeoJsonMember1 terrainsGetResponseGeoJsonMember1;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember2}
         */
        private TerrainsGetResponseGeoJsonMember2 terrainsGetResponseGeoJsonMember2;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember3}
         */
        private TerrainsGetResponseGeoJsonMember3 terrainsGetResponseGeoJsonMember3;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember4}
         */
        private TerrainsGetResponseGeoJsonMember4 terrainsGetResponseGeoJsonMember4;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember5}
         */
        private TerrainsGetResponseGeoJsonMember5 terrainsGetResponseGeoJsonMember5;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember6}
         */
        private TerrainsGetResponseGeoJsonMember6 terrainsGetResponseGeoJsonMember6;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember7}
         */
        private TerrainsGetResponseGeoJsonMember7 terrainsGetResponseGeoJsonMember7;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8}
         */
        private TerrainsGetResponseGeoJsonMember8 terrainsGetResponseGeoJsonMember8;
        /**
         * Composed type representation for type {@link TerrainsGetResponseGeoJsonMember9}
         */
        private TerrainsGetResponseGeoJsonMember9 terrainsGetResponseGeoJsonMember9;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TerrainsGetResponseGeoJson}
         */
        @jakarta.annotation.Nonnull
        public static TerrainsGetResponseGeoJson createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TerrainsGetResponseGeoJson result = new TerrainsGetResponseGeoJson();
            result.setTerrainsGetResponseGeoJsonMember1(new TerrainsGetResponseGeoJsonMember1());
            result.setTerrainsGetResponseGeoJsonMember2(new TerrainsGetResponseGeoJsonMember2());
            result.setTerrainsGetResponseGeoJsonMember3(new TerrainsGetResponseGeoJsonMember3());
            result.setTerrainsGetResponseGeoJsonMember4(new TerrainsGetResponseGeoJsonMember4());
            result.setTerrainsGetResponseGeoJsonMember5(new TerrainsGetResponseGeoJsonMember5());
            result.setTerrainsGetResponseGeoJsonMember6(new TerrainsGetResponseGeoJsonMember6());
            result.setTerrainsGetResponseGeoJsonMember7(new TerrainsGetResponseGeoJsonMember7());
            result.setTerrainsGetResponseGeoJsonMember8(new TerrainsGetResponseGeoJsonMember8());
            result.setTerrainsGetResponseGeoJsonMember9(new TerrainsGetResponseGeoJsonMember9());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTerrainsGetResponseGeoJsonMember1() != null || this.getTerrainsGetResponseGeoJsonMember2() != null || this.getTerrainsGetResponseGeoJsonMember3() != null || this.getTerrainsGetResponseGeoJsonMember4() != null || this.getTerrainsGetResponseGeoJsonMember5() != null || this.getTerrainsGetResponseGeoJsonMember6() != null || this.getTerrainsGetResponseGeoJsonMember7() != null || this.getTerrainsGetResponseGeoJsonMember8() != null || this.getTerrainsGetResponseGeoJsonMember9() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTerrainsGetResponseGeoJsonMember1(), this.getTerrainsGetResponseGeoJsonMember2(), this.getTerrainsGetResponseGeoJsonMember3(), this.getTerrainsGetResponseGeoJsonMember4(), this.getTerrainsGetResponseGeoJsonMember5(), this.getTerrainsGetResponseGeoJsonMember6(), this.getTerrainsGetResponseGeoJsonMember7(), this.getTerrainsGetResponseGeoJsonMember8(), this.getTerrainsGetResponseGeoJsonMember9());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember1 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1}
         * @return a {@link TerrainsGetResponseGeoJsonMember1}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember1 getTerrainsGetResponseGeoJsonMember1() {
            return this.terrainsGetResponseGeoJsonMember1;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember2 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember2}
         * @return a {@link TerrainsGetResponseGeoJsonMember2}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember2 getTerrainsGetResponseGeoJsonMember2() {
            return this.terrainsGetResponseGeoJsonMember2;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember3 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember3}
         * @return a {@link TerrainsGetResponseGeoJsonMember3}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember3 getTerrainsGetResponseGeoJsonMember3() {
            return this.terrainsGetResponseGeoJsonMember3;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember4 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember4}
         * @return a {@link TerrainsGetResponseGeoJsonMember4}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember4 getTerrainsGetResponseGeoJsonMember4() {
            return this.terrainsGetResponseGeoJsonMember4;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember5 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember5}
         * @return a {@link TerrainsGetResponseGeoJsonMember5}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember5 getTerrainsGetResponseGeoJsonMember5() {
            return this.terrainsGetResponseGeoJsonMember5;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember6 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember6}
         * @return a {@link TerrainsGetResponseGeoJsonMember6}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember6 getTerrainsGetResponseGeoJsonMember6() {
            return this.terrainsGetResponseGeoJsonMember6;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember7 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember7}
         * @return a {@link TerrainsGetResponseGeoJsonMember7}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember7 getTerrainsGetResponseGeoJsonMember7() {
            return this.terrainsGetResponseGeoJsonMember7;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember8 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8}
         * @return a {@link TerrainsGetResponseGeoJsonMember8}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember8 getTerrainsGetResponseGeoJsonMember8() {
            return this.terrainsGetResponseGeoJsonMember8;
        }
        /**
         * Gets the TerrainsGetResponse_geoJsonMember9 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember9}
         * @return a {@link TerrainsGetResponseGeoJsonMember9}
         */
        @jakarta.annotation.Nullable
        public TerrainsGetResponseGeoJsonMember9 getTerrainsGetResponseGeoJsonMember9() {
            return this.terrainsGetResponseGeoJsonMember9;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getTerrainsGetResponseGeoJsonMember1(), this.getTerrainsGetResponseGeoJsonMember2(), this.getTerrainsGetResponseGeoJsonMember3(), this.getTerrainsGetResponseGeoJsonMember4(), this.getTerrainsGetResponseGeoJsonMember5(), this.getTerrainsGetResponseGeoJsonMember6(), this.getTerrainsGetResponseGeoJsonMember7(), this.getTerrainsGetResponseGeoJsonMember8(), this.getTerrainsGetResponseGeoJsonMember9());
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember1 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember1}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember1 property.
         */
        public void setTerrainsGetResponseGeoJsonMember1(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember1 value) {
            this.terrainsGetResponseGeoJsonMember1 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember2 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember2}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember2 property.
         */
        public void setTerrainsGetResponseGeoJsonMember2(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember2 value) {
            this.terrainsGetResponseGeoJsonMember2 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember3 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember3}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember3 property.
         */
        public void setTerrainsGetResponseGeoJsonMember3(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember3 value) {
            this.terrainsGetResponseGeoJsonMember3 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember4 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember4}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember4 property.
         */
        public void setTerrainsGetResponseGeoJsonMember4(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember4 value) {
            this.terrainsGetResponseGeoJsonMember4 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember5 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember5}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember5 property.
         */
        public void setTerrainsGetResponseGeoJsonMember5(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember5 value) {
            this.terrainsGetResponseGeoJsonMember5 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember6 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember6}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember6 property.
         */
        public void setTerrainsGetResponseGeoJsonMember6(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember6 value) {
            this.terrainsGetResponseGeoJsonMember6 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember7 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember7}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember7 property.
         */
        public void setTerrainsGetResponseGeoJsonMember7(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember7 value) {
            this.terrainsGetResponseGeoJsonMember7 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember8 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember8}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember8 property.
         */
        public void setTerrainsGetResponseGeoJsonMember8(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember8 value) {
            this.terrainsGetResponseGeoJsonMember8 = value;
        }
        /**
         * Sets the TerrainsGetResponse_geoJsonMember9 property value. Composed type representation for type {@link TerrainsGetResponseGeoJsonMember9}
         * @param value Value to set for the TerrainsGetResponse_geoJsonMember9 property.
         */
        public void setTerrainsGetResponseGeoJsonMember9(@jakarta.annotation.Nullable final TerrainsGetResponseGeoJsonMember9 value) {
            this.terrainsGetResponseGeoJsonMember9 = value;
        }
    }
}
