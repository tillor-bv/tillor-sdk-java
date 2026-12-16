package eu.tillor.sdk.generated.orgs.item.meters;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.AuditLog;
import eu.tillor.sdk.generated.models.Comment;
import eu.tillor.sdk.generated.models.EventLog;
import eu.tillor.sdk.generated.models.IntegrationAlarm;
import eu.tillor.sdk.generated.models.MeterAnomaly;
import eu.tillor.sdk.generated.models.MeterConsumptionBatch;
import eu.tillor.sdk.generated.models.MeterReading;
import eu.tillor.sdk.generated.models.Task;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MetersGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=alarms`.
     */
    private java.util.List<IntegrationAlarm> alarms;
    /**
     * Only in the response when the request has `include=anomalies`.
     */
    private java.util.List<MeterAnomaly> anomalies;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * Only in the response when the request has `include=comments`.
     */
    private java.util.List<Comment> comments;
    /**
     * Only in the response when the request has `include=consumptionBatches`.
     */
    private java.util.List<MeterConsumptionBatch> consumptionBatches;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private MetersGetResponseItemsCustomer customer;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * Only in the response when the request has `include=icyMetadata`.
     */
    private MetersGetResponseItemsIcyMetadata icyMetadata;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=lastReading`.
     */
    private MetersGetResponseItemsLastReading lastReading;
    /**
     * The lastReadingId property
     */
    private String lastReadingId;
    /**
     * The manualMetadata property
     */
    private Object manualMetadata;
    /**
     * Only in the response when the request has `include=meterCabinet`.
     */
    private MetersGetResponseItemsMeterCabinet meterCabinet;
    /**
     * The meterCabinetId property
     */
    private String meterCabinetId;
    /**
     * The name property
     */
    private String name;
    /**
     * Only in the response when the request has `include=occupation`.
     */
    private MetersGetResponseItemsOccupation occupation;
    /**
     * The provider property
     */
    private MetersGetResponseItemsProvider provider;
    /**
     * Only in the response when the request has `include=readings`.
     */
    private java.util.List<MeterReading> readings;
    /**
     * The serial property
     */
    private String serial;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<Task> tasks;
    /**
     * Only in the response when the request has `include=terrain`.
     */
    private MetersGetResponseItemsTerrain terrain;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * Only in the response when the request has `include=tillorEm300Metadata`.
     */
    private MetersGetResponseItemsTillorEm300Metadata tillorEm300Metadata;
    /**
     * Only in the response when the request has `include=tillorHydrodigitMetadata`.
     */
    private MetersGetResponseItemsTillorHydrodigitMetadata tillorHydrodigitMetadata;
    /**
     * The type property
     */
    private MetersGetResponseItemsType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link MetersGetResponseItems} and sets the default values.
     */
    public MetersGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MetersGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static MetersGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MetersGetResponseItems();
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
     * Gets the alarms property value. Only in the response when the request has `include=alarms`.
     * @return a {@link java.util.List<IntegrationAlarm>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<IntegrationAlarm> getAlarms() {
        return this.alarms;
    }
    /**
     * Gets the anomalies property value. Only in the response when the request has `include=anomalies`.
     * @return a {@link java.util.List<MeterAnomaly>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MeterAnomaly> getAnomalies() {
        return this.anomalies;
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
     * Gets the comments property value. Only in the response when the request has `include=comments`.
     * @return a {@link java.util.List<Comment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Comment> getComments() {
        return this.comments;
    }
    /**
     * Gets the consumptionBatches property value. Only in the response when the request has `include=consumptionBatches`.
     * @return a {@link java.util.List<MeterConsumptionBatch>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MeterConsumptionBatch> getConsumptionBatches() {
        return this.consumptionBatches;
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
     * @return a {@link MetersGetResponseItemsCustomer}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsCustomer getCustomer() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(28);
        deserializerMap.put("alarms", (n) -> { this.setAlarms(n.getCollectionOfObjectValues(IntegrationAlarm::createFromDiscriminatorValue)); });
        deserializerMap.put("anomalies", (n) -> { this.setAnomalies(n.getCollectionOfObjectValues(MeterAnomaly::createFromDiscriminatorValue)); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getCollectionOfObjectValues(Comment::createFromDiscriminatorValue)); });
        deserializerMap.put("consumptionBatches", (n) -> { this.setConsumptionBatches(n.getCollectionOfObjectValues(MeterConsumptionBatch::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(MetersGetResponseItemsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("icyMetadata", (n) -> { this.setIcyMetadata(n.getObjectValue(MetersGetResponseItemsIcyMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastReading", (n) -> { this.setLastReading(n.getObjectValue(MetersGetResponseItemsLastReading::createFromDiscriminatorValue)); });
        deserializerMap.put("lastReadingId", (n) -> { this.setLastReadingId(n.getStringValue()); });
        deserializerMap.put("manualMetadata", (n) -> { this.setManualMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meterCabinet", (n) -> { this.setMeterCabinet(n.getObjectValue(MetersGetResponseItemsMeterCabinet::createFromDiscriminatorValue)); });
        deserializerMap.put("meterCabinetId", (n) -> { this.setMeterCabinetId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("occupation", (n) -> { this.setOccupation(n.getObjectValue(MetersGetResponseItemsOccupation::createFromDiscriminatorValue)); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(MetersGetResponseItemsProvider::forValue)); });
        deserializerMap.put("readings", (n) -> { this.setReadings(n.getCollectionOfObjectValues(MeterReading::createFromDiscriminatorValue)); });
        deserializerMap.put("serial", (n) -> { this.setSerial(n.getStringValue()); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("terrain", (n) -> { this.setTerrain(n.getObjectValue(MetersGetResponseItemsTerrain::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        deserializerMap.put("tillorEm300Metadata", (n) -> { this.setTillorEm300Metadata(n.getObjectValue(MetersGetResponseItemsTillorEm300Metadata::createFromDiscriminatorValue)); });
        deserializerMap.put("tillorHydrodigitMetadata", (n) -> { this.setTillorHydrodigitMetadata(n.getObjectValue(MetersGetResponseItemsTillorHydrodigitMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(MetersGetResponseItemsType::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the icyMetadata property value. Only in the response when the request has `include=icyMetadata`.
     * @return a {@link MetersGetResponseItemsIcyMetadata}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsIcyMetadata getIcyMetadata() {
        return this.icyMetadata;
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
     * Gets the lastReading property value. Only in the response when the request has `include=lastReading`.
     * @return a {@link MetersGetResponseItemsLastReading}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsLastReading getLastReading() {
        return this.lastReading;
    }
    /**
     * Gets the lastReadingId property value. The lastReadingId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastReadingId() {
        return this.lastReadingId;
    }
    /**
     * Gets the manualMetadata property value. The manualMetadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getManualMetadata() {
        return this.manualMetadata;
    }
    /**
     * Gets the meterCabinet property value. Only in the response when the request has `include=meterCabinet`.
     * @return a {@link MetersGetResponseItemsMeterCabinet}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsMeterCabinet getMeterCabinet() {
        return this.meterCabinet;
    }
    /**
     * Gets the meterCabinetId property value. The meterCabinetId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterCabinetId() {
        return this.meterCabinetId;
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
     * @return a {@link MetersGetResponseItemsOccupation}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsOccupation getOccupation() {
        return this.occupation;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link MetersGetResponseItemsProvider}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsProvider getProvider() {
        return this.provider;
    }
    /**
     * Gets the readings property value. Only in the response when the request has `include=readings`.
     * @return a {@link java.util.List<MeterReading>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MeterReading> getReadings() {
        return this.readings;
    }
    /**
     * Gets the serial property value. The serial property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSerial() {
        return this.serial;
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
     * Gets the terrain property value. Only in the response when the request has `include=terrain`.
     * @return a {@link MetersGetResponseItemsTerrain}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsTerrain getTerrain() {
        return this.terrain;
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
     * Gets the tillorEm300Metadata property value. Only in the response when the request has `include=tillorEm300Metadata`.
     * @return a {@link MetersGetResponseItemsTillorEm300Metadata}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsTillorEm300Metadata getTillorEm300Metadata() {
        return this.tillorEm300Metadata;
    }
    /**
     * Gets the tillorHydrodigitMetadata property value. Only in the response when the request has `include=tillorHydrodigitMetadata`.
     * @return a {@link MetersGetResponseItemsTillorHydrodigitMetadata}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsTillorHydrodigitMetadata getTillorHydrodigitMetadata() {
        return this.tillorHydrodigitMetadata;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link MetersGetResponseItemsType}
     */
    @jakarta.annotation.Nullable
    public MetersGetResponseItemsType getType() {
        return this.type;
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
        writer.writeCollectionOfObjectValues("alarms", this.getAlarms());
        writer.writeCollectionOfObjectValues("anomalies", this.getAnomalies());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeCollectionOfObjectValues("comments", this.getComments());
        writer.writeCollectionOfObjectValues("consumptionBatches", this.getConsumptionBatches());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeObjectValue("icyMetadata", this.getIcyMetadata());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("lastReading", this.getLastReading());
        writer.writeStringValue("lastReadingId", this.getLastReadingId());
        writer.writeObjectValue("manualMetadata", eu.tillor.sdk.internal.Json.toNode(this.getManualMetadata()));
        writer.writeObjectValue("meterCabinet", this.getMeterCabinet());
        writer.writeStringValue("meterCabinetId", this.getMeterCabinetId());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("occupation", this.getOccupation());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeCollectionOfObjectValues("readings", this.getReadings());
        writer.writeStringValue("serial", this.getSerial());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeObjectValue("terrain", this.getTerrain());
        writer.writeStringValue("terrainId", this.getTerrainId());
        writer.writeObjectValue("tillorEm300Metadata", this.getTillorEm300Metadata());
        writer.writeObjectValue("tillorHydrodigitMetadata", this.getTillorHydrodigitMetadata());
        writer.writeEnumValue("type", this.getType());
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
     * Sets the alarms property value. Only in the response when the request has `include=alarms`.
     * @param value Value to set for the alarms property.
     */
    public void setAlarms(@jakarta.annotation.Nullable final java.util.List<IntegrationAlarm> value) {
        this.alarms = value;
    }
    /**
     * Sets the anomalies property value. Only in the response when the request has `include=anomalies`.
     * @param value Value to set for the anomalies property.
     */
    public void setAnomalies(@jakarta.annotation.Nullable final java.util.List<MeterAnomaly> value) {
        this.anomalies = value;
    }
    /**
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the comments property value. Only in the response when the request has `include=comments`.
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final java.util.List<Comment> value) {
        this.comments = value;
    }
    /**
     * Sets the consumptionBatches property value. Only in the response when the request has `include=consumptionBatches`.
     * @param value Value to set for the consumptionBatches property.
     */
    public void setConsumptionBatches(@jakarta.annotation.Nullable final java.util.List<MeterConsumptionBatch> value) {
        this.consumptionBatches = value;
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
    public void setCustomer(@jakarta.annotation.Nullable final MetersGetResponseItemsCustomer value) {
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
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the icyMetadata property value. Only in the response when the request has `include=icyMetadata`.
     * @param value Value to set for the icyMetadata property.
     */
    public void setIcyMetadata(@jakarta.annotation.Nullable final MetersGetResponseItemsIcyMetadata value) {
        this.icyMetadata = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastReading property value. Only in the response when the request has `include=lastReading`.
     * @param value Value to set for the lastReading property.
     */
    public void setLastReading(@jakarta.annotation.Nullable final MetersGetResponseItemsLastReading value) {
        this.lastReading = value;
    }
    /**
     * Sets the lastReadingId property value. The lastReadingId property
     * @param value Value to set for the lastReadingId property.
     */
    public void setLastReadingId(@jakarta.annotation.Nullable final String value) {
        this.lastReadingId = value;
    }
    /**
     * Sets the manualMetadata property value. The manualMetadata property
     * @param value Value to set for the manualMetadata property.
     */
    public void setManualMetadata(@jakarta.annotation.Nullable final Object value) {
        this.manualMetadata = value;
    }
    /**
     * Sets the meterCabinet property value. Only in the response when the request has `include=meterCabinet`.
     * @param value Value to set for the meterCabinet property.
     */
    public void setMeterCabinet(@jakarta.annotation.Nullable final MetersGetResponseItemsMeterCabinet value) {
        this.meterCabinet = value;
    }
    /**
     * Sets the meterCabinetId property value. The meterCabinetId property
     * @param value Value to set for the meterCabinetId property.
     */
    public void setMeterCabinetId(@jakarta.annotation.Nullable final String value) {
        this.meterCabinetId = value;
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
    public void setOccupation(@jakarta.annotation.Nullable final MetersGetResponseItemsOccupation value) {
        this.occupation = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final MetersGetResponseItemsProvider value) {
        this.provider = value;
    }
    /**
     * Sets the readings property value. Only in the response when the request has `include=readings`.
     * @param value Value to set for the readings property.
     */
    public void setReadings(@jakarta.annotation.Nullable final java.util.List<MeterReading> value) {
        this.readings = value;
    }
    /**
     * Sets the serial property value. The serial property
     * @param value Value to set for the serial property.
     */
    public void setSerial(@jakarta.annotation.Nullable final String value) {
        this.serial = value;
    }
    /**
     * Sets the tasks property value. Only in the response when the request has `include=tasks`.
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<Task> value) {
        this.tasks = value;
    }
    /**
     * Sets the terrain property value. Only in the response when the request has `include=terrain`.
     * @param value Value to set for the terrain property.
     */
    public void setTerrain(@jakarta.annotation.Nullable final MetersGetResponseItemsTerrain value) {
        this.terrain = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final String value) {
        this.terrainId = value;
    }
    /**
     * Sets the tillorEm300Metadata property value. Only in the response when the request has `include=tillorEm300Metadata`.
     * @param value Value to set for the tillorEm300Metadata property.
     */
    public void setTillorEm300Metadata(@jakarta.annotation.Nullable final MetersGetResponseItemsTillorEm300Metadata value) {
        this.tillorEm300Metadata = value;
    }
    /**
     * Sets the tillorHydrodigitMetadata property value. Only in the response when the request has `include=tillorHydrodigitMetadata`.
     * @param value Value to set for the tillorHydrodigitMetadata property.
     */
    public void setTillorHydrodigitMetadata(@jakarta.annotation.Nullable final MetersGetResponseItemsTillorHydrodigitMetadata value) {
        this.tillorHydrodigitMetadata = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final MetersGetResponseItemsType value) {
        this.type = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
