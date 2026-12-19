package eu.tillor.sdk.generated.orgs.item.accessmethods;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.AccessLogEntry;
import eu.tillor.sdk.generated.models.AccessMethodOperation;
import eu.tillor.sdk.generated.models.AuditLog;
import eu.tillor.sdk.generated.models.EventLog;
import eu.tillor.sdk.generated.models.PrintQueueJob;
import eu.tillor.sdk.generated.models.VehiclePresence;
import eu.tillor.sdk.generated.models.WalletPass;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessMethodsGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Only in the response when the request has `include=accessLogEntries`.
     */
    private java.util.List<AccessLogEntry> accessLogEntries;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The autoConvertToLpr property
     */
    private Boolean autoConvertToLpr;
    /**
     * The brand property
     */
    private String brand;
    /**
     * Only in the response when the request has `include=cardLabel`.
     */
    private String cardLabel;
    /**
     * The color property
     */
    private String color;
    /**
     * The comments property
     */
    private String comments;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private AccessMethodsGetResponseItemsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The doNotAutoExtend property
     */
    private Boolean doNotAutoExtend;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastAccessLogAt property
     */
    private OffsetDateTime lastAccessLogAt;
    /**
     * Only in the response when the request has `include=lastAccessLogEntry`.
     */
    private AccessMethodsGetResponseItemsLastAccessLogEntry lastAccessLogEntry;
    /**
     * The lastAccessLogEntryId property
     */
    private String lastAccessLogEntryId;
    /**
     * The lastSyncedAt property
     */
    private OffsetDateTime lastSyncedAt;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * The model property
     */
    private String model;
    /**
     * Only in the response when the request has `include=operations`.
     */
    private java.util.List<AccessMethodOperation> operations;
    /**
     * The periodFrom property
     */
    private OffsetDateTime periodFrom;
    /**
     * The periodTo property
     */
    private OffsetDateTime periodTo;
    /**
     * Only in the response when the request has `include=printQueueJobs`.
     */
    private java.util.List<PrintQueueJob> printQueueJobs;
    /**
     * Only in the response when the request has `include=reservation`.
     */
    private AccessMethodsGetResponseItemsReservation reservation;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The status property
     */
    private AccessMethodsGetResponseItemsStatus status;
    /**
     * The type property
     */
    private AccessMethodsGetResponseItemsType type;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The value property
     */
    private String value;
    /**
     * Only in the response when the request has `include=vehiclePresences`.
     */
    private java.util.List<VehiclePresence> vehiclePresences;
    /**
     * Only in the response when the request has `include=walletPasses`.
     */
    private java.util.List<WalletPass> walletPasses;
    /**
     * The walletRegistrations property
     */
    private java.util.List<AccessMethodsGetResponseItemsWalletRegistrations> walletRegistrations;
    /**
     * Instantiates a new {@link AccessMethodsGetResponseItems} and sets the default values.
     */
    public AccessMethodsGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessMethodsGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static AccessMethodsGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessMethodsGetResponseItems();
    }
    /**
     * Gets the accessLogEntries property value. Only in the response when the request has `include=accessLogEntries`.
     * @return a {@link java.util.List<AccessLogEntry>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessLogEntry> getAccessLogEntries() {
        return this.accessLogEntries;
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
     * Gets the autoConvertToLpr property value. The autoConvertToLpr property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoConvertToLpr() {
        return this.autoConvertToLpr;
    }
    /**
     * Gets the brand property value. The brand property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBrand() {
        return this.brand;
    }
    /**
     * Gets the cardLabel property value. Only in the response when the request has `include=cardLabel`.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCardLabel() {
        return this.cardLabel;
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
     * Gets the comments property value. The comments property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getComments() {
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
     * @return a {@link AccessMethodsGetResponseItemsCustomer}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsCustomer getCustomer() {
        return this.customer;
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
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the doNotAutoExtend property value. The doNotAutoExtend property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDoNotAutoExtend() {
        return this.doNotAutoExtend;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(33);
        deserializerMap.put("accessLogEntries", (n) -> { this.setAccessLogEntries(n.getCollectionOfObjectValues(AccessLogEntry::createFromDiscriminatorValue)); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("autoConvertToLpr", (n) -> { this.setAutoConvertToLpr(n.getBooleanValue()); });
        deserializerMap.put("brand", (n) -> { this.setBrand(n.getStringValue()); });
        deserializerMap.put("cardLabel", (n) -> { this.setCardLabel(n.getStringValue()); });
        deserializerMap.put("color", (n) -> { this.setColor(n.getStringValue()); });
        deserializerMap.put("comments", (n) -> { this.setComments(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(AccessMethodsGetResponseItemsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("doNotAutoExtend", (n) -> { this.setDoNotAutoExtend(n.getBooleanValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastAccessLogAt", (n) -> { this.setLastAccessLogAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastAccessLogEntry", (n) -> { this.setLastAccessLogEntry(n.getObjectValue(AccessMethodsGetResponseItemsLastAccessLogEntry::createFromDiscriminatorValue)); });
        deserializerMap.put("lastAccessLogEntryId", (n) -> { this.setLastAccessLogEntryId(n.getStringValue()); });
        deserializerMap.put("lastSyncedAt", (n) -> { this.setLastSyncedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("model", (n) -> { this.setModel(n.getStringValue()); });
        deserializerMap.put("operations", (n) -> { this.setOperations(n.getCollectionOfObjectValues(AccessMethodOperation::createFromDiscriminatorValue)); });
        deserializerMap.put("periodFrom", (n) -> { this.setPeriodFrom(n.getOffsetDateTimeValue()); });
        deserializerMap.put("periodTo", (n) -> { this.setPeriodTo(n.getOffsetDateTimeValue()); });
        deserializerMap.put("printQueueJobs", (n) -> { this.setPrintQueueJobs(n.getCollectionOfObjectValues(PrintQueueJob::createFromDiscriminatorValue)); });
        deserializerMap.put("reservation", (n) -> { this.setReservation(n.getObjectValue(AccessMethodsGetResponseItemsReservation::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(AccessMethodsGetResponseItemsStatus::forValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(AccessMethodsGetResponseItemsType::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getStringValue()); });
        deserializerMap.put("vehiclePresences", (n) -> { this.setVehiclePresences(n.getCollectionOfObjectValues(VehiclePresence::createFromDiscriminatorValue)); });
        deserializerMap.put("walletPasses", (n) -> { this.setWalletPasses(n.getCollectionOfObjectValues(WalletPass::createFromDiscriminatorValue)); });
        deserializerMap.put("walletRegistrations", (n) -> { this.setWalletRegistrations(n.getCollectionOfObjectValues(AccessMethodsGetResponseItemsWalletRegistrations::createFromDiscriminatorValue)); });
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
     * Gets the lastAccessLogAt property value. The lastAccessLogAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastAccessLogAt() {
        return this.lastAccessLogAt;
    }
    /**
     * Gets the lastAccessLogEntry property value. Only in the response when the request has `include=lastAccessLogEntry`.
     * @return a {@link AccessMethodsGetResponseItemsLastAccessLogEntry}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsLastAccessLogEntry getLastAccessLogEntry() {
        return this.lastAccessLogEntry;
    }
    /**
     * Gets the lastAccessLogEntryId property value. The lastAccessLogEntryId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastAccessLogEntryId() {
        return this.lastAccessLogEntryId;
    }
    /**
     * Gets the lastSyncedAt property value. The lastSyncedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSyncedAt() {
        return this.lastSyncedAt;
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
     * Gets the model property value. The model property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getModel() {
        return this.model;
    }
    /**
     * Gets the operations property value. Only in the response when the request has `include=operations`.
     * @return a {@link java.util.List<AccessMethodOperation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessMethodOperation> getOperations() {
        return this.operations;
    }
    /**
     * Gets the periodFrom property value. The periodFrom property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPeriodFrom() {
        return this.periodFrom;
    }
    /**
     * Gets the periodTo property value. The periodTo property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPeriodTo() {
        return this.periodTo;
    }
    /**
     * Gets the printQueueJobs property value. Only in the response when the request has `include=printQueueJobs`.
     * @return a {@link java.util.List<PrintQueueJob>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PrintQueueJob> getPrintQueueJobs() {
        return this.printQueueJobs;
    }
    /**
     * Gets the reservation property value. Only in the response when the request has `include=reservation`.
     * @return a {@link AccessMethodsGetResponseItemsReservation}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsReservation getReservation() {
        return this.reservation;
    }
    /**
     * Gets the reservationId property value. The reservationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReservationId() {
        return this.reservationId;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link AccessMethodsGetResponseItemsStatus}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link AccessMethodsGetResponseItemsType}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsType getType() {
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
     * Gets the value property value. The value property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValue() {
        return this.value;
    }
    /**
     * Gets the vehiclePresences property value. Only in the response when the request has `include=vehiclePresences`.
     * @return a {@link java.util.List<VehiclePresence>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<VehiclePresence> getVehiclePresences() {
        return this.vehiclePresences;
    }
    /**
     * Gets the walletPasses property value. Only in the response when the request has `include=walletPasses`.
     * @return a {@link java.util.List<WalletPass>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WalletPass> getWalletPasses() {
        return this.walletPasses;
    }
    /**
     * Gets the walletRegistrations property value. The walletRegistrations property
     * @return a {@link java.util.List<AccessMethodsGetResponseItemsWalletRegistrations>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessMethodsGetResponseItemsWalletRegistrations> getWalletRegistrations() {
        return this.walletRegistrations;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("accessLogEntries", this.getAccessLogEntries());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeBooleanValue("autoConvertToLpr", this.getAutoConvertToLpr());
        writer.writeStringValue("brand", this.getBrand());
        writer.writeStringValue("cardLabel", this.getCardLabel());
        writer.writeStringValue("color", this.getColor());
        writer.writeStringValue("comments", this.getComments());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeBooleanValue("doNotAutoExtend", this.getDoNotAutoExtend());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("lastAccessLogAt", this.getLastAccessLogAt());
        writer.writeObjectValue("lastAccessLogEntry", this.getLastAccessLogEntry());
        writer.writeStringValue("lastAccessLogEntryId", this.getLastAccessLogEntryId());
        writer.writeOffsetDateTimeValue("lastSyncedAt", this.getLastSyncedAt());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeStringValue("model", this.getModel());
        writer.writeCollectionOfObjectValues("operations", this.getOperations());
        writer.writeOffsetDateTimeValue("periodFrom", this.getPeriodFrom());
        writer.writeOffsetDateTimeValue("periodTo", this.getPeriodTo());
        writer.writeCollectionOfObjectValues("printQueueJobs", this.getPrintQueueJobs());
        writer.writeObjectValue("reservation", this.getReservation());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeEnumValue("type", this.getType());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("value", this.getValue());
        writer.writeCollectionOfObjectValues("vehiclePresences", this.getVehiclePresences());
        writer.writeCollectionOfObjectValues("walletPasses", this.getWalletPasses());
        writer.writeCollectionOfObjectValues("walletRegistrations", this.getWalletRegistrations());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessLogEntries property value. Only in the response when the request has `include=accessLogEntries`.
     * @param value Value to set for the accessLogEntries property.
     */
    public void setAccessLogEntries(@jakarta.annotation.Nullable final java.util.List<AccessLogEntry> value) {
        this.accessLogEntries = value;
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
     * Sets the autoConvertToLpr property value. The autoConvertToLpr property
     * @param value Value to set for the autoConvertToLpr property.
     */
    public void setAutoConvertToLpr(@jakarta.annotation.Nullable final Boolean value) {
        this.autoConvertToLpr = value;
    }
    /**
     * Sets the brand property value. The brand property
     * @param value Value to set for the brand property.
     */
    public void setBrand(@jakarta.annotation.Nullable final String value) {
        this.brand = value;
    }
    /**
     * Sets the cardLabel property value. Only in the response when the request has `include=cardLabel`.
     * @param value Value to set for the cardLabel property.
     */
    public void setCardLabel(@jakarta.annotation.Nullable final String value) {
        this.cardLabel = value;
    }
    /**
     * Sets the color property value. The color property
     * @param value Value to set for the color property.
     */
    public void setColor(@jakarta.annotation.Nullable final String value) {
        this.color = value;
    }
    /**
     * Sets the comments property value. The comments property
     * @param value Value to set for the comments property.
     */
    public void setComments(@jakarta.annotation.Nullable final String value) {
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
    public void setCustomer(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsCustomer value) {
        this.customer = value;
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
    public void setCustomFields(@jakarta.annotation.Nullable final Object value) {
        this.customFields = value;
    }
    /**
     * Sets the doNotAutoExtend property value. The doNotAutoExtend property
     * @param value Value to set for the doNotAutoExtend property.
     */
    public void setDoNotAutoExtend(@jakarta.annotation.Nullable final Boolean value) {
        this.doNotAutoExtend = value;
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
     * Sets the lastAccessLogAt property value. The lastAccessLogAt property
     * @param value Value to set for the lastAccessLogAt property.
     */
    public void setLastAccessLogAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastAccessLogAt = value;
    }
    /**
     * Sets the lastAccessLogEntry property value. Only in the response when the request has `include=lastAccessLogEntry`.
     * @param value Value to set for the lastAccessLogEntry property.
     */
    public void setLastAccessLogEntry(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsLastAccessLogEntry value) {
        this.lastAccessLogEntry = value;
    }
    /**
     * Sets the lastAccessLogEntryId property value. The lastAccessLogEntryId property
     * @param value Value to set for the lastAccessLogEntryId property.
     */
    public void setLastAccessLogEntryId(@jakarta.annotation.Nullable final String value) {
        this.lastAccessLogEntryId = value;
    }
    /**
     * Sets the lastSyncedAt property value. The lastSyncedAt property
     * @param value Value to set for the lastSyncedAt property.
     */
    public void setLastSyncedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSyncedAt = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the model property value. The model property
     * @param value Value to set for the model property.
     */
    public void setModel(@jakarta.annotation.Nullable final String value) {
        this.model = value;
    }
    /**
     * Sets the operations property value. Only in the response when the request has `include=operations`.
     * @param value Value to set for the operations property.
     */
    public void setOperations(@jakarta.annotation.Nullable final java.util.List<AccessMethodOperation> value) {
        this.operations = value;
    }
    /**
     * Sets the periodFrom property value. The periodFrom property
     * @param value Value to set for the periodFrom property.
     */
    public void setPeriodFrom(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.periodFrom = value;
    }
    /**
     * Sets the periodTo property value. The periodTo property
     * @param value Value to set for the periodTo property.
     */
    public void setPeriodTo(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.periodTo = value;
    }
    /**
     * Sets the printQueueJobs property value. Only in the response when the request has `include=printQueueJobs`.
     * @param value Value to set for the printQueueJobs property.
     */
    public void setPrintQueueJobs(@jakarta.annotation.Nullable final java.util.List<PrintQueueJob> value) {
        this.printQueueJobs = value;
    }
    /**
     * Sets the reservation property value. Only in the response when the request has `include=reservation`.
     * @param value Value to set for the reservation property.
     */
    public void setReservation(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsReservation value) {
        this.reservation = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsStatus value) {
        this.status = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsType value) {
        this.type = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the value property value. The value property
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final String value) {
        this.value = value;
    }
    /**
     * Sets the vehiclePresences property value. Only in the response when the request has `include=vehiclePresences`.
     * @param value Value to set for the vehiclePresences property.
     */
    public void setVehiclePresences(@jakarta.annotation.Nullable final java.util.List<VehiclePresence> value) {
        this.vehiclePresences = value;
    }
    /**
     * Sets the walletPasses property value. Only in the response when the request has `include=walletPasses`.
     * @param value Value to set for the walletPasses property.
     */
    public void setWalletPasses(@jakarta.annotation.Nullable final java.util.List<WalletPass> value) {
        this.walletPasses = value;
    }
    /**
     * Sets the walletRegistrations property value. The walletRegistrations property
     * @param value Value to set for the walletRegistrations property.
     */
    public void setWalletRegistrations(@jakarta.annotation.Nullable final java.util.List<AccessMethodsGetResponseItemsWalletRegistrations> value) {
        this.walletRegistrations = value;
    }
}
