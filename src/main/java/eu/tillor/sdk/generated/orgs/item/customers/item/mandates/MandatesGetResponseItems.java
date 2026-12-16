package eu.tillor.sdk.generated.orgs.item.customers.item.mandates;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.AuditLog;
import eu.tillor.sdk.generated.models.EventLog;
import eu.tillor.sdk.generated.models.Invoice;
import eu.tillor.sdk.generated.models.Payment;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MandatesGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Only in the response when the request has `include=agreement`.
     */
    private MandatesGetResponseItemsAgreement agreement;
    /**
     * Only in the response when the request has `include=auditLogs`.
     */
    private java.util.List<AuditLog> auditLogs;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The currency property
     */
    private String currency;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private MandatesGetResponseItemsCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * Only in the response when the request has `include=customerInvoicingSettings`.
     */
    private java.util.List<MandatesGetResponseItemsCustomerInvoicingSettings> customerInvoicingSettings;
    /**
     * Only in the response when the request has `include=eventLogs`.
     */
    private java.util.List<EventLog> eventLogs;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The id property
     */
    private String id;
    /**
     * Only in the response when the request has `include=invoices`.
     */
    private java.util.List<Invoice> invoices;
    /**
     * The lastUsedAt property
     */
    private OffsetDateTime lastUsedAt;
    /**
     * The mandateId property
     */
    private String mandateId;
    /**
     * The maximumAmount property
     */
    private Double maximumAmount;
    /**
     * The paymentMethod property
     */
    private MandatesGetResponseItemsPaymentMethod paymentMethod;
    /**
     * Only in the response when the request has `include=payments`.
     */
    private java.util.List<Payment> payments;
    /**
     * The provider property
     */
    private MandatesGetResponseItemsProvider provider;
    /**
     * The providerInfo property
     */
    private Object providerInfo;
    /**
     * Only in the response when the request has `include=setupPayment`.
     */
    private MandatesGetResponseItemsSetupPayment setupPayment;
    /**
     * The setupPaymentId property
     */
    private String setupPaymentId;
    /**
     * The status property
     */
    private MandatesGetResponseItemsStatus status;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link MandatesGetResponseItems} and sets the default values.
     */
    public MandatesGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MandatesGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static MandatesGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MandatesGetResponseItems();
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
     * Gets the agreement property value. Only in the response when the request has `include=agreement`.
     * @return a {@link MandatesGetResponseItemsAgreement}
     */
    @jakarta.annotation.Nullable
    public MandatesGetResponseItemsAgreement getAgreement() {
        return this.agreement;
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link MandatesGetResponseItemsCustomer}
     */
    @jakarta.annotation.Nullable
    public MandatesGetResponseItemsCustomer getCustomer() {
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
     * Gets the customerInvoicingSettings property value. Only in the response when the request has `include=customerInvoicingSettings`.
     * @return a {@link java.util.List<MandatesGetResponseItemsCustomerInvoicingSettings>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<MandatesGetResponseItemsCustomerInvoicingSettings> getCustomerInvoicingSettings() {
        return this.customerInvoicingSettings;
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
     * Gets the expiresAt property value. The expiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(22);
        deserializerMap.put("agreement", (n) -> { this.setAgreement(n.getObjectValue(MandatesGetResponseItemsAgreement::createFromDiscriminatorValue)); });
        deserializerMap.put("auditLogs", (n) -> { this.setAuditLogs(n.getCollectionOfObjectValues(AuditLog::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(MandatesGetResponseItemsCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("customerInvoicingSettings", (n) -> { this.setCustomerInvoicingSettings(n.getCollectionOfObjectValues(MandatesGetResponseItemsCustomerInvoicingSettings::createFromDiscriminatorValue)); });
        deserializerMap.put("eventLogs", (n) -> { this.setEventLogs(n.getCollectionOfObjectValues(EventLog::createFromDiscriminatorValue)); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoices", (n) -> { this.setInvoices(n.getCollectionOfObjectValues(Invoice::createFromDiscriminatorValue)); });
        deserializerMap.put("lastUsedAt", (n) -> { this.setLastUsedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getStringValue()); });
        deserializerMap.put("maximumAmount", (n) -> { this.setMaximumAmount(n.getDoubleValue()); });
        deserializerMap.put("paymentMethod", (n) -> { this.setPaymentMethod(n.getEnumValue(MandatesGetResponseItemsPaymentMethod::forValue)); });
        deserializerMap.put("payments", (n) -> { this.setPayments(n.getCollectionOfObjectValues(Payment::createFromDiscriminatorValue)); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(MandatesGetResponseItemsProvider::forValue)); });
        deserializerMap.put("providerInfo", (n) -> { this.setProviderInfo(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("setupPayment", (n) -> { this.setSetupPayment(n.getObjectValue(MandatesGetResponseItemsSetupPayment::createFromDiscriminatorValue)); });
        deserializerMap.put("setupPaymentId", (n) -> { this.setSetupPaymentId(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(MandatesGetResponseItemsStatus::forValue)); });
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
     * Gets the invoices property value. Only in the response when the request has `include=invoices`.
     * @return a {@link java.util.List<Invoice>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Invoice> getInvoices() {
        return this.invoices;
    }
    /**
     * Gets the lastUsedAt property value. The lastUsedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastUsedAt() {
        return this.lastUsedAt;
    }
    /**
     * Gets the mandateId property value. The mandateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMandateId() {
        return this.mandateId;
    }
    /**
     * Gets the maximumAmount property value. The maximumAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaximumAmount() {
        return this.maximumAmount;
    }
    /**
     * Gets the paymentMethod property value. The paymentMethod property
     * @return a {@link MandatesGetResponseItemsPaymentMethod}
     */
    @jakarta.annotation.Nullable
    public MandatesGetResponseItemsPaymentMethod getPaymentMethod() {
        return this.paymentMethod;
    }
    /**
     * Gets the payments property value. Only in the response when the request has `include=payments`.
     * @return a {@link java.util.List<Payment>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Payment> getPayments() {
        return this.payments;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link MandatesGetResponseItemsProvider}
     */
    @jakarta.annotation.Nullable
    public MandatesGetResponseItemsProvider getProvider() {
        return this.provider;
    }
    /**
     * Gets the providerInfo property value. The providerInfo property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getProviderInfo() {
        return this.providerInfo;
    }
    /**
     * Gets the setupPayment property value. Only in the response when the request has `include=setupPayment`.
     * @return a {@link MandatesGetResponseItemsSetupPayment}
     */
    @jakarta.annotation.Nullable
    public MandatesGetResponseItemsSetupPayment getSetupPayment() {
        return this.setupPayment;
    }
    /**
     * Gets the setupPaymentId property value. The setupPaymentId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSetupPaymentId() {
        return this.setupPaymentId;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link MandatesGetResponseItemsStatus}
     */
    @jakarta.annotation.Nullable
    public MandatesGetResponseItemsStatus getStatus() {
        return this.status;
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
        writer.writeObjectValue("agreement", this.getAgreement());
        writer.writeCollectionOfObjectValues("auditLogs", this.getAuditLogs());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeCollectionOfObjectValues("customerInvoicingSettings", this.getCustomerInvoicingSettings());
        writer.writeCollectionOfObjectValues("eventLogs", this.getEventLogs());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("invoices", this.getInvoices());
        writer.writeOffsetDateTimeValue("lastUsedAt", this.getLastUsedAt());
        writer.writeStringValue("mandateId", this.getMandateId());
        writer.writeDoubleValue("maximumAmount", this.getMaximumAmount());
        writer.writeEnumValue("paymentMethod", this.getPaymentMethod());
        writer.writeCollectionOfObjectValues("payments", this.getPayments());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeObjectValue("providerInfo", eu.tillor.sdk.internal.Json.toNode(this.getProviderInfo()));
        writer.writeObjectValue("setupPayment", this.getSetupPayment());
        writer.writeStringValue("setupPaymentId", this.getSetupPaymentId());
        writer.writeEnumValue("status", this.getStatus());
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
     * Sets the agreement property value. Only in the response when the request has `include=agreement`.
     * @param value Value to set for the agreement property.
     */
    public void setAgreement(@jakarta.annotation.Nullable final MandatesGetResponseItemsAgreement value) {
        this.agreement = value;
    }
    /**
     * Sets the auditLogs property value. Only in the response when the request has `include=auditLogs`.
     * @param value Value to set for the auditLogs property.
     */
    public void setAuditLogs(@jakarta.annotation.Nullable final java.util.List<AuditLog> value) {
        this.auditLogs = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final MandatesGetResponseItemsCustomer value) {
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
     * Sets the customerInvoicingSettings property value. Only in the response when the request has `include=customerInvoicingSettings`.
     * @param value Value to set for the customerInvoicingSettings property.
     */
    public void setCustomerInvoicingSettings(@jakarta.annotation.Nullable final java.util.List<MandatesGetResponseItemsCustomerInvoicingSettings> value) {
        this.customerInvoicingSettings = value;
    }
    /**
     * Sets the eventLogs property value. Only in the response when the request has `include=eventLogs`.
     * @param value Value to set for the eventLogs property.
     */
    public void setEventLogs(@jakarta.annotation.Nullable final java.util.List<EventLog> value) {
        this.eventLogs = value;
    }
    /**
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoices property value. Only in the response when the request has `include=invoices`.
     * @param value Value to set for the invoices property.
     */
    public void setInvoices(@jakarta.annotation.Nullable final java.util.List<Invoice> value) {
        this.invoices = value;
    }
    /**
     * Sets the lastUsedAt property value. The lastUsedAt property
     * @param value Value to set for the lastUsedAt property.
     */
    public void setLastUsedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastUsedAt = value;
    }
    /**
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final String value) {
        this.mandateId = value;
    }
    /**
     * Sets the maximumAmount property value. The maximumAmount property
     * @param value Value to set for the maximumAmount property.
     */
    public void setMaximumAmount(@jakarta.annotation.Nullable final Double value) {
        this.maximumAmount = value;
    }
    /**
     * Sets the paymentMethod property value. The paymentMethod property
     * @param value Value to set for the paymentMethod property.
     */
    public void setPaymentMethod(@jakarta.annotation.Nullable final MandatesGetResponseItemsPaymentMethod value) {
        this.paymentMethod = value;
    }
    /**
     * Sets the payments property value. Only in the response when the request has `include=payments`.
     * @param value Value to set for the payments property.
     */
    public void setPayments(@jakarta.annotation.Nullable final java.util.List<Payment> value) {
        this.payments = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final MandatesGetResponseItemsProvider value) {
        this.provider = value;
    }
    /**
     * Sets the providerInfo property value. The providerInfo property
     * @param value Value to set for the providerInfo property.
     */
    public void setProviderInfo(@jakarta.annotation.Nullable final Object value) {
        this.providerInfo = value;
    }
    /**
     * Sets the setupPayment property value. Only in the response when the request has `include=setupPayment`.
     * @param value Value to set for the setupPayment property.
     */
    public void setSetupPayment(@jakarta.annotation.Nullable final MandatesGetResponseItemsSetupPayment value) {
        this.setupPayment = value;
    }
    /**
     * Sets the setupPaymentId property value. The setupPaymentId property
     * @param value Value to set for the setupPaymentId property.
     */
    public void setSetupPaymentId(@jakarta.annotation.Nullable final String value) {
        this.setupPaymentId = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final MandatesGetResponseItemsStatus value) {
        this.status = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
