package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=customerInvoicingSettings`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventLogWithRelationsCustomerInvoicingSettings implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The autoGenerateUtilityInvoicesDayOfMonth property
     */
    private Double autoGenerateUtilityInvoicesDayOfMonth;
    /**
     * The autoGenerateUtilityInvoicesMinimumAmount property
     */
    private Double autoGenerateUtilityInvoicesMinimumAmount;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The excludeFromAutomatedReminders property
     */
    private Boolean excludeFromAutomatedReminders;
    /**
     * The excludeFromAutomatedRemindersUntil property
     */
    private OffsetDateTime excludeFromAutomatedRemindersUntil;
    /**
     * The id property
     */
    private String id;
    /**
     * The peppolRecipientId property
     */
    private String peppolRecipientId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The utilityBillMandateId property
     */
    private String utilityBillMandateId;
    /**
     * Instantiates a new {@link EventLogWithRelationsCustomerInvoicingSettings} and sets the default values.
     */
    public EventLogWithRelationsCustomerInvoicingSettings() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsCustomerInvoicingSettings}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsCustomerInvoicingSettings createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsCustomerInvoicingSettings();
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
     * Gets the autoGenerateUtilityInvoicesDayOfMonth property value. The autoGenerateUtilityInvoicesDayOfMonth property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAutoGenerateUtilityInvoicesDayOfMonth() {
        return this.autoGenerateUtilityInvoicesDayOfMonth;
    }
    /**
     * Gets the autoGenerateUtilityInvoicesMinimumAmount property value. The autoGenerateUtilityInvoicesMinimumAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAutoGenerateUtilityInvoicesMinimumAmount() {
        return this.autoGenerateUtilityInvoicesMinimumAmount;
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
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * Gets the excludeFromAutomatedReminders property value. The excludeFromAutomatedReminders property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getExcludeFromAutomatedReminders() {
        return this.excludeFromAutomatedReminders;
    }
    /**
     * Gets the excludeFromAutomatedRemindersUntil property value. The excludeFromAutomatedRemindersUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExcludeFromAutomatedRemindersUntil() {
        return this.excludeFromAutomatedRemindersUntil;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("autoGenerateUtilityInvoicesDayOfMonth", (n) -> { this.setAutoGenerateUtilityInvoicesDayOfMonth(n.getDoubleValue()); });
        deserializerMap.put("autoGenerateUtilityInvoicesMinimumAmount", (n) -> { this.setAutoGenerateUtilityInvoicesMinimumAmount(n.getDoubleValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("excludeFromAutomatedReminders", (n) -> { this.setExcludeFromAutomatedReminders(n.getBooleanValue()); });
        deserializerMap.put("excludeFromAutomatedRemindersUntil", (n) -> { this.setExcludeFromAutomatedRemindersUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("peppolRecipientId", (n) -> { this.setPeppolRecipientId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("utilityBillMandateId", (n) -> { this.setUtilityBillMandateId(n.getStringValue()); });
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
     * Gets the peppolRecipientId property value. The peppolRecipientId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeppolRecipientId() {
        return this.peppolRecipientId;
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
     * Gets the utilityBillMandateId property value. The utilityBillMandateId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUtilityBillMandateId() {
        return this.utilityBillMandateId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("autoGenerateUtilityInvoicesDayOfMonth", this.getAutoGenerateUtilityInvoicesDayOfMonth());
        writer.writeDoubleValue("autoGenerateUtilityInvoicesMinimumAmount", this.getAutoGenerateUtilityInvoicesMinimumAmount());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeBooleanValue("excludeFromAutomatedReminders", this.getExcludeFromAutomatedReminders());
        writer.writeOffsetDateTimeValue("excludeFromAutomatedRemindersUntil", this.getExcludeFromAutomatedRemindersUntil());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("peppolRecipientId", this.getPeppolRecipientId());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("utilityBillMandateId", this.getUtilityBillMandateId());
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
     * Sets the autoGenerateUtilityInvoicesDayOfMonth property value. The autoGenerateUtilityInvoicesDayOfMonth property
     * @param value Value to set for the autoGenerateUtilityInvoicesDayOfMonth property.
     */
    public void setAutoGenerateUtilityInvoicesDayOfMonth(@jakarta.annotation.Nullable final Double value) {
        this.autoGenerateUtilityInvoicesDayOfMonth = value;
    }
    /**
     * Sets the autoGenerateUtilityInvoicesMinimumAmount property value. The autoGenerateUtilityInvoicesMinimumAmount property
     * @param value Value to set for the autoGenerateUtilityInvoicesMinimumAmount property.
     */
    public void setAutoGenerateUtilityInvoicesMinimumAmount(@jakarta.annotation.Nullable final Double value) {
        this.autoGenerateUtilityInvoicesMinimumAmount = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the excludeFromAutomatedReminders property value. The excludeFromAutomatedReminders property
     * @param value Value to set for the excludeFromAutomatedReminders property.
     */
    public void setExcludeFromAutomatedReminders(@jakarta.annotation.Nullable final Boolean value) {
        this.excludeFromAutomatedReminders = value;
    }
    /**
     * Sets the excludeFromAutomatedRemindersUntil property value. The excludeFromAutomatedRemindersUntil property
     * @param value Value to set for the excludeFromAutomatedRemindersUntil property.
     */
    public void setExcludeFromAutomatedRemindersUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.excludeFromAutomatedRemindersUntil = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the peppolRecipientId property value. The peppolRecipientId property
     * @param value Value to set for the peppolRecipientId property.
     */
    public void setPeppolRecipientId(@jakarta.annotation.Nullable final String value) {
        this.peppolRecipientId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the utilityBillMandateId property value. The utilityBillMandateId property
     * @param value Value to set for the utilityBillMandateId property.
     */
    public void setUtilityBillMandateId(@jakarta.annotation.Nullable final String value) {
        this.utilityBillMandateId = value;
    }
}
