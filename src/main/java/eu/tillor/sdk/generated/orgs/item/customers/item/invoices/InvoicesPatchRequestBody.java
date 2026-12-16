package eu.tillor.sdk.generated.orgs.item.customers.item.invoices;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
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
    private InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonth autoGenerateUtilityInvoicesDayOfMonth;
    /**
     * Minimum outstanding utility amount required before an invoice is automatically generated. Leave empty to invoice any outstanding amount.
     */
    private InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmount autoGenerateUtilityInvoicesMinimumAmount;
    /**
     * When true, automations do not send overdue-invoice reminders to this customer. Manual reminders still work.
     */
    private Boolean excludeFromAutomatedReminders;
    /**
     * Last calendar day this customer stays out of automated reminders, in the organization timezone. Empty means the exclusion has no end date.
     */
    private InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntil excludeFromAutomatedRemindersUntil;
    /**
     * The peppolRecipientId property
     */
    private String peppolRecipientId;
    /**
     * The utilityBillMandateId property
     */
    private InvoicesPatchRequestBodyUtilityBillMandateId utilityBillMandateId;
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
     * @return a {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonth}
     */
    @jakarta.annotation.Nullable
    public InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonth getAutoGenerateUtilityInvoicesDayOfMonth() {
        return this.autoGenerateUtilityInvoicesDayOfMonth;
    }
    /**
     * Gets the autoGenerateUtilityInvoicesMinimumAmount property value. Minimum outstanding utility amount required before an invoice is automatically generated. Leave empty to invoice any outstanding amount.
     * @return a {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmount}
     */
    @jakarta.annotation.Nullable
    public InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmount getAutoGenerateUtilityInvoicesMinimumAmount() {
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
     * @return a {@link InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntil}
     */
    @jakarta.annotation.Nullable
    public InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntil getExcludeFromAutomatedRemindersUntil() {
        return this.excludeFromAutomatedRemindersUntil;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("autoGenerateUtilityInvoicesDayOfMonth", (n) -> { this.setAutoGenerateUtilityInvoicesDayOfMonth(n.getObjectValue(InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonth::createFromDiscriminatorValue)); });
        deserializerMap.put("autoGenerateUtilityInvoicesMinimumAmount", (n) -> { this.setAutoGenerateUtilityInvoicesMinimumAmount(n.getObjectValue(InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmount::createFromDiscriminatorValue)); });
        deserializerMap.put("excludeFromAutomatedReminders", (n) -> { this.setExcludeFromAutomatedReminders(n.getBooleanValue()); });
        deserializerMap.put("excludeFromAutomatedRemindersUntil", (n) -> { this.setExcludeFromAutomatedRemindersUntil(n.getObjectValue(InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntil::createFromDiscriminatorValue)); });
        deserializerMap.put("peppolRecipientId", (n) -> { this.setPeppolRecipientId(n.getStringValue()); });
        deserializerMap.put("utilityBillMandateId", (n) -> { this.setUtilityBillMandateId(n.getObjectValue(InvoicesPatchRequestBodyUtilityBillMandateId::createFromDiscriminatorValue)); });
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
     * @return a {@link InvoicesPatchRequestBodyUtilityBillMandateId}
     */
    @jakarta.annotation.Nullable
    public InvoicesPatchRequestBodyUtilityBillMandateId getUtilityBillMandateId() {
        return this.utilityBillMandateId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("autoGenerateUtilityInvoicesDayOfMonth", this.getAutoGenerateUtilityInvoicesDayOfMonth());
        writer.writeObjectValue("autoGenerateUtilityInvoicesMinimumAmount", this.getAutoGenerateUtilityInvoicesMinimumAmount());
        writer.writeBooleanValue("excludeFromAutomatedReminders", this.getExcludeFromAutomatedReminders());
        writer.writeObjectValue("excludeFromAutomatedRemindersUntil", this.getExcludeFromAutomatedRemindersUntil());
        writer.writeStringValue("peppolRecipientId", this.getPeppolRecipientId());
        writer.writeObjectValue("utilityBillMandateId", this.getUtilityBillMandateId());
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
    public void setAutoGenerateUtilityInvoicesDayOfMonth(@jakarta.annotation.Nullable final InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonth value) {
        this.autoGenerateUtilityInvoicesDayOfMonth = value;
    }
    /**
     * Sets the autoGenerateUtilityInvoicesMinimumAmount property value. Minimum outstanding utility amount required before an invoice is automatically generated. Leave empty to invoice any outstanding amount.
     * @param value Value to set for the autoGenerateUtilityInvoicesMinimumAmount property.
     */
    public void setAutoGenerateUtilityInvoicesMinimumAmount(@jakarta.annotation.Nullable final InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmount value) {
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
    public void setExcludeFromAutomatedRemindersUntil(@jakarta.annotation.Nullable final InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntil value) {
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
    public void setUtilityBillMandateId(@jakarta.annotation.Nullable final InvoicesPatchRequestBodyUtilityBillMandateId value) {
        this.utilityBillMandateId = value;
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonth implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1}
         */
        private InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1 invoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonth}
         */
        @jakarta.annotation.Nonnull
        public static InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonth createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonth result = new InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonth();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1(new InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1());
            }
            return result;
        }
        /**
         * Gets the double property value. Composed type representation for type {@link Double}
         * @return a {@link Double}
         */
        @jakarta.annotation.Nullable
        public Double getDouble() {
            return this.doubleEscaped;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the invoicesPatchRequestBody_autoGenerateUtilityInvoicesDayOfMonthMember1 property value. Composed type representation for type {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1}
         * @return a {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1}
         */
        @jakarta.annotation.Nullable
        public InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1 getInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1() {
            return this.invoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDouble() != null) {
                writer.writeDoubleValue(null, this.getDouble());
            } else {
                writer.writeObjectValue(null, this.getInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1());
            }
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
        /**
         * Sets the invoicesPatchRequestBody_autoGenerateUtilityInvoicesDayOfMonthMember1 property value. Composed type representation for type {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1}
         * @param value Value to set for the invoicesPatchRequestBody_autoGenerateUtilityInvoicesDayOfMonthMember1 property.
         */
        public void setInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1(@jakarta.annotation.Nullable final InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1 value) {
            this.invoicesPatchRequestBodyAutoGenerateUtilityInvoicesDayOfMonthMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmount implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1}
         */
        private InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1 invoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmount}
         */
        @jakarta.annotation.Nonnull
        public static InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmount createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmount result = new InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmount();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1(new InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1());
            }
            return result;
        }
        /**
         * Gets the double property value. Composed type representation for type {@link Double}
         * @return a {@link Double}
         */
        @jakarta.annotation.Nullable
        public Double getDouble() {
            return this.doubleEscaped;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the invoicesPatchRequestBody_autoGenerateUtilityInvoicesMinimumAmountMember1 property value. Composed type representation for type {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1}
         * @return a {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1}
         */
        @jakarta.annotation.Nullable
        public InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1 getInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1() {
            return this.invoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDouble() != null) {
                writer.writeDoubleValue(null, this.getDouble());
            } else {
                writer.writeObjectValue(null, this.getInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1());
            }
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
        /**
         * Sets the invoicesPatchRequestBody_autoGenerateUtilityInvoicesMinimumAmountMember1 property value. Composed type representation for type {@link InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1}
         * @param value Value to set for the invoicesPatchRequestBody_autoGenerateUtilityInvoicesMinimumAmountMember1 property.
         */
        public void setInvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1(@jakarta.annotation.Nullable final InvoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1 value) {
            this.invoicesPatchRequestBodyAutoGenerateUtilityInvoicesMinimumAmountMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1}, {@link LocalDate}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntil implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link LocalDate}
         */
        private LocalDate dateOnly;
        /**
         * Composed type representation for type {@link InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1}
         */
        private InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1 invoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntil}
         */
        @jakarta.annotation.Nonnull
        public static InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntil createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntil result = new InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntil();
            if (parseNode.getLocalDateValue() != null) {
                result.setDateOnly(parseNode.getLocalDateValue());
            } else {
                result.setInvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1(new InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1());
            }
            return result;
        }
        /**
         * Gets the DateOnly property value. Composed type representation for type {@link LocalDate}
         * @return a {@link LocalDate}
         */
        @jakarta.annotation.Nullable
        public LocalDate getDateOnly() {
            return this.dateOnly;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getInvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the invoicesPatchRequestBody_excludeFromAutomatedRemindersUntilMember1 property value. Composed type representation for type {@link InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1}
         * @return a {@link InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1}
         */
        @jakarta.annotation.Nullable
        public InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1 getInvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1() {
            return this.invoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateOnly() != null) {
                writer.writeLocalDateValue(null, this.getDateOnly());
            } else {
                writer.writeObjectValue(null, this.getInvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1());
            }
        }
        /**
         * Sets the DateOnly property value. Composed type representation for type {@link LocalDate}
         * @param value Value to set for the DateOnly property.
         */
        public void setDateOnly(@jakarta.annotation.Nullable final LocalDate value) {
            this.dateOnly = value;
        }
        /**
         * Sets the invoicesPatchRequestBody_excludeFromAutomatedRemindersUntilMember1 property value. Composed type representation for type {@link InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1}
         * @param value Value to set for the invoicesPatchRequestBody_excludeFromAutomatedRemindersUntilMember1 property.
         */
        public void setInvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1(@jakarta.annotation.Nullable final InvoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1 value) {
            this.invoicesPatchRequestBodyExcludeFromAutomatedRemindersUntilMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link InvoicesPatchRequestBodyUtilityBillMandateIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoicesPatchRequestBodyUtilityBillMandateId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link InvoicesPatchRequestBodyUtilityBillMandateIdMember1}
         */
        private InvoicesPatchRequestBodyUtilityBillMandateIdMember1 invoicesPatchRequestBodyUtilityBillMandateIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoicesPatchRequestBodyUtilityBillMandateId}
         */
        @jakarta.annotation.Nonnull
        public static InvoicesPatchRequestBodyUtilityBillMandateId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoicesPatchRequestBodyUtilityBillMandateId result = new InvoicesPatchRequestBodyUtilityBillMandateId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setInvoicesPatchRequestBodyUtilityBillMandateIdMember1(new InvoicesPatchRequestBodyUtilityBillMandateIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getInvoicesPatchRequestBodyUtilityBillMandateIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoicesPatchRequestBodyUtilityBillMandateIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the invoicesPatchRequestBody_utilityBillMandateIdMember1 property value. Composed type representation for type {@link InvoicesPatchRequestBodyUtilityBillMandateIdMember1}
         * @return a {@link InvoicesPatchRequestBodyUtilityBillMandateIdMember1}
         */
        @jakarta.annotation.Nullable
        public InvoicesPatchRequestBodyUtilityBillMandateIdMember1 getInvoicesPatchRequestBodyUtilityBillMandateIdMember1() {
            return this.invoicesPatchRequestBodyUtilityBillMandateIdMember1;
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getInvoicesPatchRequestBodyUtilityBillMandateIdMember1());
            }
        }
        /**
         * Sets the invoicesPatchRequestBody_utilityBillMandateIdMember1 property value. Composed type representation for type {@link InvoicesPatchRequestBodyUtilityBillMandateIdMember1}
         * @param value Value to set for the invoicesPatchRequestBody_utilityBillMandateIdMember1 property.
         */
        public void setInvoicesPatchRequestBodyUtilityBillMandateIdMember1(@jakarta.annotation.Nullable final InvoicesPatchRequestBodyUtilityBillMandateIdMember1 value) {
            this.invoicesPatchRequestBodyUtilityBillMandateIdMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
