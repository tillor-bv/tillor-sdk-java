package eu.tillor.sdk.generated.orgs.item.customers.item.invoices;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class InvoicesPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Day of the month (1-31) on which utility invoices will be automatically generated and sent. If 31 is chosen and the month is shorter, invoices are sent on the last day.
     */
    private Double autoGenerateUtilityInvoicesDayOfMonth;
    /**
     * Minimum outstanding utility amount required before an invoice is automatically generated. Leave empty to invoice any outstanding amount.
     */
    private Double autoGenerateUtilityInvoicesMinimumAmount;
    /**
     * When true, automations do not send overdue-invoice reminders to this customer. Manual reminders still work.
     */
    private Boolean excludeFromAutomatedReminders;
    /**
     * Last calendar day this customer stays out of automated reminders, in the organization timezone. Empty means the exclusion has no end date.
     */
    private LocalDate excludeFromAutomatedRemindersUntil;
    /**
     * The peppolRecipientId property
     */
    private String peppolRecipientId;
    /**
     * The utilityBillMandateId property
     */
    private String utilityBillMandateId;
    /**
     * Instantiates a new {@link InvoicesPatchRequestBody} and sets the default values.
     */
    public InvoicesPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link InvoicesPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static InvoicesPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new InvoicesPatchRequestBody();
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
     * Gets the autoGenerateUtilityInvoicesDayOfMonth property value. Day of the month (1-31) on which utility invoices will be automatically generated and sent. If 31 is chosen and the month is shorter, invoices are sent on the last day.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAutoGenerateUtilityInvoicesDayOfMonth() {
        return this.autoGenerateUtilityInvoicesDayOfMonth;
    }
    /**
     * Gets the autoGenerateUtilityInvoicesMinimumAmount property value. Minimum outstanding utility amount required before an invoice is automatically generated. Leave empty to invoice any outstanding amount.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAutoGenerateUtilityInvoicesMinimumAmount() {
        return this.autoGenerateUtilityInvoicesMinimumAmount;
    }
    /**
     * Gets the excludeFromAutomatedReminders property value. When true, automations do not send overdue-invoice reminders to this customer. Manual reminders still work.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getExcludeFromAutomatedReminders() {
        return this.excludeFromAutomatedReminders;
    }
    /**
     * Gets the excludeFromAutomatedRemindersUntil property value. Last calendar day this customer stays out of automated reminders, in the organization timezone. Empty means the exclusion has no end date.
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getExcludeFromAutomatedRemindersUntil() {
        return this.excludeFromAutomatedRemindersUntil;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("autoGenerateUtilityInvoicesDayOfMonth", (n) -> { this.setAutoGenerateUtilityInvoicesDayOfMonth(n.getDoubleValue()); });
        deserializerMap.put("autoGenerateUtilityInvoicesMinimumAmount", (n) -> { this.setAutoGenerateUtilityInvoicesMinimumAmount(n.getDoubleValue()); });
        deserializerMap.put("excludeFromAutomatedReminders", (n) -> { this.setExcludeFromAutomatedReminders(n.getBooleanValue()); });
        deserializerMap.put("excludeFromAutomatedRemindersUntil", (n) -> { this.setExcludeFromAutomatedRemindersUntil(n.getLocalDateValue()); });
        deserializerMap.put("peppolRecipientId", (n) -> { this.setPeppolRecipientId(n.getStringValue()); });
        deserializerMap.put("utilityBillMandateId", (n) -> { this.setUtilityBillMandateId(n.getStringValue()); });
        return deserializerMap;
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
        writer.writeBooleanValue("excludeFromAutomatedReminders", this.getExcludeFromAutomatedReminders());
        writer.writeLocalDateValue("excludeFromAutomatedRemindersUntil", this.getExcludeFromAutomatedRemindersUntil());
        writer.writeStringValue("peppolRecipientId", this.getPeppolRecipientId());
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
     * Sets the autoGenerateUtilityInvoicesDayOfMonth property value. Day of the month (1-31) on which utility invoices will be automatically generated and sent. If 31 is chosen and the month is shorter, invoices are sent on the last day.
     * @param value Value to set for the autoGenerateUtilityInvoicesDayOfMonth property.
     */
    public void setAutoGenerateUtilityInvoicesDayOfMonth(@jakarta.annotation.Nullable final Double value) {
        this.autoGenerateUtilityInvoicesDayOfMonth = value;
    }
    /**
     * Sets the autoGenerateUtilityInvoicesMinimumAmount property value. Minimum outstanding utility amount required before an invoice is automatically generated. Leave empty to invoice any outstanding amount.
     * @param value Value to set for the autoGenerateUtilityInvoicesMinimumAmount property.
     */
    public void setAutoGenerateUtilityInvoicesMinimumAmount(@jakarta.annotation.Nullable final Double value) {
        this.autoGenerateUtilityInvoicesMinimumAmount = value;
    }
    /**
     * Sets the excludeFromAutomatedReminders property value. When true, automations do not send overdue-invoice reminders to this customer. Manual reminders still work.
     * @param value Value to set for the excludeFromAutomatedReminders property.
     */
    public void setExcludeFromAutomatedReminders(@jakarta.annotation.Nullable final Boolean value) {
        this.excludeFromAutomatedReminders = value;
    }
    /**
     * Sets the excludeFromAutomatedRemindersUntil property value. Last calendar day this customer stays out of automated reminders, in the organization timezone. Empty means the exclusion has no end date.
     * @param value Value to set for the excludeFromAutomatedRemindersUntil property.
     */
    public void setExcludeFromAutomatedRemindersUntil(@jakarta.annotation.Nullable final LocalDate value) {
        this.excludeFromAutomatedRemindersUntil = value;
    }
    /**
     * Sets the peppolRecipientId property value. The peppolRecipientId property
     * @param value Value to set for the peppolRecipientId property.
     */
    public void setPeppolRecipientId(@jakarta.annotation.Nullable final String value) {
        this.peppolRecipientId = value;
    }
    /**
     * Sets the utilityBillMandateId property value. The utilityBillMandateId property
     * @param value Value to set for the utilityBillMandateId property.
     */
    public void setUtilityBillMandateId(@jakarta.annotation.Nullable final String value) {
        this.utilityBillMandateId = value;
    }
}
