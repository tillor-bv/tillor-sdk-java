package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ProductWithRelations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountPerUnit property
     */
    private Double amountPerUnit;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * Only in the response when the request has `include=configuredActions`.
     */
    private java.util.List<ProductConfiguredAction> configuredActions;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * The disabled property
     */
    private Boolean disabled;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * Only in the response when the request has `include=extendOccupations`.
     */
    private java.util.List<Occupation> extendOccupations;
    /**
     * The guardAdditionalLedgers property
     */
    private java.util.List<Double> guardAdditionalLedgers;
    /**
     * The guardCustomerLedgerBalance property
     */
    private Boolean guardCustomerLedgerBalance;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=items`.
     */
    private java.util.List<InvoiceItem> items;
    /**
     * The ledger property
     */
    private Double ledger;
    /**
     * The metadata property
     */
    private ProductWithRelationsMetadata metadata;
    /**
     * The name property
     */
    private String name;
    /**
     * Only in the response when the request has `include=priceChanges`.
     */
    private java.util.List<ProductPriceChange> priceChanges;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<Task> tasks;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The taxRegime property
     */
    private ProductWithRelationsTaxRegime taxRegime;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link ProductWithRelations} and sets the default values.
     */
    public ProductWithRelations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ProductWithRelations}
     */
    @jakarta.annotation.Nonnull
    public static ProductWithRelations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ProductWithRelations();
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
     * Gets the amountPerUnit property value. The amountPerUnit property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountPerUnit() {
        return this.amountPerUnit;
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
     * Gets the configuredActions property value. Only in the response when the request has `include=configuredActions`.
     * @return a {@link java.util.List<ProductConfiguredAction>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ProductConfiguredAction> getConfiguredActions() {
        return this.configuredActions;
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
     * Gets the disabled property value. The disabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDisabled() {
        return this.disabled;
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
     * Gets the extendOccupations property value. Only in the response when the request has `include=extendOccupations`.
     * @return a {@link java.util.List<Occupation>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Occupation> getExtendOccupations() {
        return this.extendOccupations;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(21);
        deserializerMap.put("amountPerUnit", (n) -> { this.setAmountPerUnit(n.getDoubleValue()); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("configuredActions", (n) -> { this.setConfiguredActions(n.getCollectionOfObjectValues(ProductConfiguredAction::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("disabled", (n) -> { this.setDisabled(n.getBooleanValue()); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("extendOccupations", (n) -> { this.setExtendOccupations(n.getCollectionOfObjectValues(Occupation::createFromDiscriminatorValue)); });
        deserializerMap.put("guardAdditionalLedgers", (n) -> { this.setGuardAdditionalLedgers(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("guardCustomerLedgerBalance", (n) -> { this.setGuardCustomerLedgerBalance(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(InvoiceItem::createFromDiscriminatorValue)); });
        deserializerMap.put("ledger", (n) -> { this.setLedger(n.getDoubleValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(ProductWithRelationsMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("priceChanges", (n) -> { this.setPriceChanges(n.getCollectionOfObjectValues(ProductPriceChange::createFromDiscriminatorValue)); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(Task::createFromDiscriminatorValue)); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("taxRegime", (n) -> { this.setTaxRegime(n.getEnumValue(ProductWithRelationsTaxRegime::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the guardAdditionalLedgers property value. The guardAdditionalLedgers property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getGuardAdditionalLedgers() {
        return this.guardAdditionalLedgers;
    }
    /**
     * Gets the guardCustomerLedgerBalance property value. The guardCustomerLedgerBalance property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getGuardCustomerLedgerBalance() {
        return this.guardCustomerLedgerBalance;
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
     * Gets the items property value. Only in the response when the request has `include=items`.
     * @return a {@link java.util.List<InvoiceItem>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<InvoiceItem> getItems() {
        return this.items;
    }
    /**
     * Gets the ledger property value. The ledger property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLedger() {
        return this.ledger;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link ProductWithRelationsMetadata}
     */
    @jakarta.annotation.Nullable
    public ProductWithRelationsMetadata getMetadata() {
        return this.metadata;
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
     * Gets the priceChanges property value. Only in the response when the request has `include=priceChanges`.
     * @return a {@link java.util.List<ProductPriceChange>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ProductPriceChange> getPriceChanges() {
        return this.priceChanges;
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
     * Gets the taxPercentage property value. The taxPercentage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTaxPercentage() {
        return this.taxPercentage;
    }
    /**
     * Gets the taxRegime property value. The taxRegime property
     * @return a {@link ProductWithRelationsTaxRegime}
     */
    @jakarta.annotation.Nullable
    public ProductWithRelationsTaxRegime getTaxRegime() {
        return this.taxRegime;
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
        writer.writeDoubleValue("amountPerUnit", this.getAmountPerUnit());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeCollectionOfObjectValues("configuredActions", this.getConfiguredActions());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeBooleanValue("disabled", this.getDisabled());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeCollectionOfObjectValues("extendOccupations", this.getExtendOccupations());
        writer.writeCollectionOfPrimitiveValues("guardAdditionalLedgers", this.getGuardAdditionalLedgers());
        writer.writeBooleanValue("guardCustomerLedgerBalance", this.getGuardCustomerLedgerBalance());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeDoubleValue("ledger", this.getLedger());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("name", this.getName());
        writer.writeCollectionOfObjectValues("priceChanges", this.getPriceChanges());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeEnumValue("taxRegime", this.getTaxRegime());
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
     * Sets the amountPerUnit property value. The amountPerUnit property
     * @param value Value to set for the amountPerUnit property.
     */
    public void setAmountPerUnit(@jakarta.annotation.Nullable final Double value) {
        this.amountPerUnit = value;
    }
    /**
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the configuredActions property value. Only in the response when the request has `include=configuredActions`.
     * @param value Value to set for the configuredActions property.
     */
    public void setConfiguredActions(@jakarta.annotation.Nullable final java.util.List<ProductConfiguredAction> value) {
        this.configuredActions = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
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
     * Sets the disabled property value. The disabled property
     * @param value Value to set for the disabled property.
     */
    public void setDisabled(@jakarta.annotation.Nullable final Boolean value) {
        this.disabled = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the extendOccupations property value. Only in the response when the request has `include=extendOccupations`.
     * @param value Value to set for the extendOccupations property.
     */
    public void setExtendOccupations(@jakarta.annotation.Nullable final java.util.List<Occupation> value) {
        this.extendOccupations = value;
    }
    /**
     * Sets the guardAdditionalLedgers property value. The guardAdditionalLedgers property
     * @param value Value to set for the guardAdditionalLedgers property.
     */
    public void setGuardAdditionalLedgers(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.guardAdditionalLedgers = value;
    }
    /**
     * Sets the guardCustomerLedgerBalance property value. The guardCustomerLedgerBalance property
     * @param value Value to set for the guardCustomerLedgerBalance property.
     */
    public void setGuardCustomerLedgerBalance(@jakarta.annotation.Nullable final Boolean value) {
        this.guardCustomerLedgerBalance = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the items property value. Only in the response when the request has `include=items`.
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<InvoiceItem> value) {
        this.items = value;
    }
    /**
     * Sets the ledger property value. The ledger property
     * @param value Value to set for the ledger property.
     */
    public void setLedger(@jakarta.annotation.Nullable final Double value) {
        this.ledger = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final ProductWithRelationsMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the priceChanges property value. Only in the response when the request has `include=priceChanges`.
     * @param value Value to set for the priceChanges property.
     */
    public void setPriceChanges(@jakarta.annotation.Nullable final java.util.List<ProductPriceChange> value) {
        this.priceChanges = value;
    }
    /**
     * Sets the tasks property value. Only in the response when the request has `include=tasks`.
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<Task> value) {
        this.tasks = value;
    }
    /**
     * Sets the taxPercentage property value. The taxPercentage property
     * @param value Value to set for the taxPercentage property.
     */
    public void setTaxPercentage(@jakarta.annotation.Nullable final Double value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the taxRegime property value. The taxRegime property
     * @param value Value to set for the taxRegime property.
     */
    public void setTaxRegime(@jakarta.annotation.Nullable final ProductWithRelationsTaxRegime value) {
        this.taxRegime = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link ProductWithRelationsMetadataMember1}, {@link ProductWithRelationsMetadataMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProductWithRelationsMetadata implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProductWithRelationsMetadataMember1}
         */
        private ProductWithRelationsMetadataMember1 productWithRelationsMetadataMember1;
        /**
         * Composed type representation for type {@link ProductWithRelationsMetadataMember2}
         */
        private ProductWithRelationsMetadataMember2 productWithRelationsMetadataMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProductWithRelationsMetadata}
         */
        @jakarta.annotation.Nonnull
        public static ProductWithRelationsMetadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProductWithRelationsMetadata result = new ProductWithRelationsMetadata();
            result.setProductWithRelationsMetadataMember1(new ProductWithRelationsMetadataMember1());
            result.setProductWithRelationsMetadataMember2(new ProductWithRelationsMetadataMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProductWithRelationsMetadataMember1() != null || this.getProductWithRelationsMetadataMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProductWithRelationsMetadataMember1(), this.getProductWithRelationsMetadataMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the ProductWithRelations_metadataMember1 property value. Composed type representation for type {@link ProductWithRelationsMetadataMember1}
         * @return a {@link ProductWithRelationsMetadataMember1}
         */
        @jakarta.annotation.Nullable
        public ProductWithRelationsMetadataMember1 getProductWithRelationsMetadataMember1() {
            return this.productWithRelationsMetadataMember1;
        }
        /**
         * Gets the ProductWithRelations_metadataMember2 property value. Composed type representation for type {@link ProductWithRelationsMetadataMember2}
         * @return a {@link ProductWithRelationsMetadataMember2}
         */
        @jakarta.annotation.Nullable
        public ProductWithRelationsMetadataMember2 getProductWithRelationsMetadataMember2() {
            return this.productWithRelationsMetadataMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getProductWithRelationsMetadataMember1(), this.getProductWithRelationsMetadataMember2());
        }
        /**
         * Sets the ProductWithRelations_metadataMember1 property value. Composed type representation for type {@link ProductWithRelationsMetadataMember1}
         * @param value Value to set for the ProductWithRelations_metadataMember1 property.
         */
        public void setProductWithRelationsMetadataMember1(@jakarta.annotation.Nullable final ProductWithRelationsMetadataMember1 value) {
            this.productWithRelationsMetadataMember1 = value;
        }
        /**
         * Sets the ProductWithRelations_metadataMember2 property value. Composed type representation for type {@link ProductWithRelationsMetadataMember2}
         * @param value Value to set for the ProductWithRelations_metadataMember2 property.
         */
        public void setProductWithRelationsMetadataMember2(@jakarta.annotation.Nullable final ProductWithRelationsMetadataMember2 value) {
            this.productWithRelationsMetadataMember2 = value;
        }
    }
}
