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
public class InvoicesGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Day of the month (1-31) on which utility invoices will be automatically generated and sent. If 31 is chosen and the month is shorter, invoices are sent on the last day.
     */
    private InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonth autoGenerateUtilityInvoicesDayOfMonth;
    /**
     * Minimum outstanding utility amount required before an invoice is automatically generated. Leave empty to invoice any outstanding amount.
     */
    private InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmount autoGenerateUtilityInvoicesMinimumAmount;
    /**
     * When true, automations do not send overdue-invoice reminders to this customer. Manual reminders still work.
     */
    private Boolean excludeFromAutomatedReminders;
    /**
     * Last calendar day this customer stays out of automated reminders, in the organization timezone. Empty means the exclusion has no end date.
     */
    private InvoicesGetResponseExcludeFromAutomatedRemindersUntil excludeFromAutomatedRemindersUntil;
    /**
     * The peppolRecipientId property
     */
    private String peppolRecipientId;
    /**
     * The utilityBillMandateId property
     */
    private InvoicesGetResponseUtilityBillMandateId utilityBillMandateId;
    /**
     * Instantiates a new {@link InvoicesGetResponse} and sets the default values.
     */
    public InvoicesGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link InvoicesGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static InvoicesGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new InvoicesGetResponse();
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
     * @return a {@link InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonth}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonth getAutoGenerateUtilityInvoicesDayOfMonth() {
        return this.autoGenerateUtilityInvoicesDayOfMonth;
    }
    /**
     * Gets the autoGenerateUtilityInvoicesMinimumAmount property value. Minimum outstanding utility amount required before an invoice is automatically generated. Leave empty to invoice any outstanding amount.
     * @return a {@link InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmount}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmount getAutoGenerateUtilityInvoicesMinimumAmount() {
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
     * @return a {@link InvoicesGetResponseExcludeFromAutomatedRemindersUntil}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseExcludeFromAutomatedRemindersUntil getExcludeFromAutomatedRemindersUntil() {
        return this.excludeFromAutomatedRemindersUntil;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("autoGenerateUtilityInvoicesDayOfMonth", (n) -> { this.setAutoGenerateUtilityInvoicesDayOfMonth(n.getObjectValue(InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonth::createFromDiscriminatorValue)); });
        deserializerMap.put("autoGenerateUtilityInvoicesMinimumAmount", (n) -> { this.setAutoGenerateUtilityInvoicesMinimumAmount(n.getObjectValue(InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmount::createFromDiscriminatorValue)); });
        deserializerMap.put("excludeFromAutomatedReminders", (n) -> { this.setExcludeFromAutomatedReminders(n.getBooleanValue()); });
        deserializerMap.put("excludeFromAutomatedRemindersUntil", (n) -> { this.setExcludeFromAutomatedRemindersUntil(n.getObjectValue(InvoicesGetResponseExcludeFromAutomatedRemindersUntil::createFromDiscriminatorValue)); });
        deserializerMap.put("peppolRecipientId", (n) -> { this.setPeppolRecipientId(n.getStringValue()); });
        deserializerMap.put("utilityBillMandateId", (n) -> { this.setUtilityBillMandateId(n.getObjectValue(InvoicesGetResponseUtilityBillMandateId::createFromDiscriminatorValue)); });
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
     * @return a {@link InvoicesGetResponseUtilityBillMandateId}
     */
    @jakarta.annotation.Nullable
    public InvoicesGetResponseUtilityBillMandateId getUtilityBillMandateId() {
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
    public void setAutoGenerateUtilityInvoicesDayOfMonth(@jakarta.annotation.Nullable final InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonth value) {
        this.autoGenerateUtilityInvoicesDayOfMonth = value;
    }
    /**
     * Sets the autoGenerateUtilityInvoicesMinimumAmount property value. Minimum outstanding utility amount required before an invoice is automatically generated. Leave empty to invoice any outstanding amount.
     * @param value Value to set for the autoGenerateUtilityInvoicesMinimumAmount property.
     */
    public void setAutoGenerateUtilityInvoicesMinimumAmount(@jakarta.annotation.Nullable final InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmount value) {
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
    public void setExcludeFromAutomatedRemindersUntil(@jakarta.annotation.Nullable final InvoicesGetResponseExcludeFromAutomatedRemindersUntil value) {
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
    public void setUtilityBillMandateId(@jakarta.annotation.Nullable final InvoicesGetResponseUtilityBillMandateId value) {
        this.utilityBillMandateId = value;
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonth implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1}
         */
        private InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1 invoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonth}
         */
        @jakarta.annotation.Nonnull
        public static InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonth createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonth result = new InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonth();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setInvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1(new InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1());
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
            if (this.getInvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the invoicesGetResponse_autoGenerateUtilityInvoicesDayOfMonthMember1 property value. Composed type representation for type {@link InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1}
         * @return a {@link InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1}
         */
        @jakarta.annotation.Nullable
        public InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1 getInvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1() {
            return this.invoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1;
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
                writer.writeObjectValue(null, this.getInvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1());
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
         * Sets the invoicesGetResponse_autoGenerateUtilityInvoicesDayOfMonthMember1 property value. Composed type representation for type {@link InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1}
         * @param value Value to set for the invoicesGetResponse_autoGenerateUtilityInvoicesDayOfMonthMember1 property.
         */
        public void setInvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1(@jakarta.annotation.Nullable final InvoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1 value) {
            this.invoicesGetResponseAutoGenerateUtilityInvoicesDayOfMonthMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmount implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1}
         */
        private InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1 invoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmount}
         */
        @jakarta.annotation.Nonnull
        public static InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmount createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmount result = new InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmount();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setInvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1(new InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1());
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
            if (this.getInvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the invoicesGetResponse_autoGenerateUtilityInvoicesMinimumAmountMember1 property value. Composed type representation for type {@link InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1}
         * @return a {@link InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1}
         */
        @jakarta.annotation.Nullable
        public InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1 getInvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1() {
            return this.invoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1;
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
                writer.writeObjectValue(null, this.getInvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1());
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
         * Sets the invoicesGetResponse_autoGenerateUtilityInvoicesMinimumAmountMember1 property value. Composed type representation for type {@link InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1}
         * @param value Value to set for the invoicesGetResponse_autoGenerateUtilityInvoicesMinimumAmountMember1 property.
         */
        public void setInvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1(@jakarta.annotation.Nullable final InvoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1 value) {
            this.invoicesGetResponseAutoGenerateUtilityInvoicesMinimumAmountMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link InvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1}, {@link LocalDate}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoicesGetResponseExcludeFromAutomatedRemindersUntil implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link LocalDate}
         */
        private LocalDate dateOnly;
        /**
         * Composed type representation for type {@link InvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1}
         */
        private InvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1 invoicesGetResponseExcludeFromAutomatedRemindersUntilMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoicesGetResponseExcludeFromAutomatedRemindersUntil}
         */
        @jakarta.annotation.Nonnull
        public static InvoicesGetResponseExcludeFromAutomatedRemindersUntil createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoicesGetResponseExcludeFromAutomatedRemindersUntil result = new InvoicesGetResponseExcludeFromAutomatedRemindersUntil();
            if (parseNode.getLocalDateValue() != null) {
                result.setDateOnly(parseNode.getLocalDateValue());
            } else {
                result.setInvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1(new InvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1());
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
            if (this.getInvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the invoicesGetResponse_excludeFromAutomatedRemindersUntilMember1 property value. Composed type representation for type {@link InvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1}
         * @return a {@link InvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1}
         */
        @jakarta.annotation.Nullable
        public InvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1 getInvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1() {
            return this.invoicesGetResponseExcludeFromAutomatedRemindersUntilMember1;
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
                writer.writeObjectValue(null, this.getInvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1());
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
         * Sets the invoicesGetResponse_excludeFromAutomatedRemindersUntilMember1 property value. Composed type representation for type {@link InvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1}
         * @param value Value to set for the invoicesGetResponse_excludeFromAutomatedRemindersUntilMember1 property.
         */
        public void setInvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1(@jakarta.annotation.Nullable final InvoicesGetResponseExcludeFromAutomatedRemindersUntilMember1 value) {
            this.invoicesGetResponseExcludeFromAutomatedRemindersUntilMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link InvoicesGetResponseUtilityBillMandateIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoicesGetResponseUtilityBillMandateId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link InvoicesGetResponseUtilityBillMandateIdMember1}
         */
        private InvoicesGetResponseUtilityBillMandateIdMember1 invoicesGetResponseUtilityBillMandateIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoicesGetResponseUtilityBillMandateId}
         */
        @jakarta.annotation.Nonnull
        public static InvoicesGetResponseUtilityBillMandateId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoicesGetResponseUtilityBillMandateId result = new InvoicesGetResponseUtilityBillMandateId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setInvoicesGetResponseUtilityBillMandateIdMember1(new InvoicesGetResponseUtilityBillMandateIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getInvoicesGetResponseUtilityBillMandateIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoicesGetResponseUtilityBillMandateIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the invoicesGetResponse_utilityBillMandateIdMember1 property value. Composed type representation for type {@link InvoicesGetResponseUtilityBillMandateIdMember1}
         * @return a {@link InvoicesGetResponseUtilityBillMandateIdMember1}
         */
        @jakarta.annotation.Nullable
        public InvoicesGetResponseUtilityBillMandateIdMember1 getInvoicesGetResponseUtilityBillMandateIdMember1() {
            return this.invoicesGetResponseUtilityBillMandateIdMember1;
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
                writer.writeObjectValue(null, this.getInvoicesGetResponseUtilityBillMandateIdMember1());
            }
        }
        /**
         * Sets the invoicesGetResponse_utilityBillMandateIdMember1 property value. Composed type representation for type {@link InvoicesGetResponseUtilityBillMandateIdMember1}
         * @param value Value to set for the invoicesGetResponse_utilityBillMandateIdMember1 property.
         */
        public void setInvoicesGetResponseUtilityBillMandateIdMember1(@jakarta.annotation.Nullable final InvoicesGetResponseUtilityBillMandateIdMember1 value) {
            this.invoicesGetResponseUtilityBillMandateIdMember1 = value;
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
