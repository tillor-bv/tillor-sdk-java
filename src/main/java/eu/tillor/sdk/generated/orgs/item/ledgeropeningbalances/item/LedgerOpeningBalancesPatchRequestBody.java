package eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.item;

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
public class LedgerOpeningBalancesPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The asOfDate property
     */
    private LocalDate asOfDate;
    /**
     * The ledger property
     */
    private Integer ledger;
    /**
     * The ledgerBalanceOverride property
     */
    private LedgerOpeningBalancesPatchRequestBodyLedgerBalanceOverride ledgerBalanceOverride;
    /**
     * The note property
     */
    private LedgerOpeningBalancesPatchRequestBodyNote note;
    /**
     * The reference property
     */
    private String reference;
    /**
     * Instantiates a new {@link LedgerOpeningBalancesPatchRequestBody} and sets the default values.
     */
    public LedgerOpeningBalancesPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LedgerOpeningBalancesPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static LedgerOpeningBalancesPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LedgerOpeningBalancesPatchRequestBody();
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
     * Gets the amount property value. The amount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmount() {
        return this.amount;
    }
    /**
     * Gets the asOfDate property value. The asOfDate property
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getAsOfDate() {
        return this.asOfDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("asOfDate", (n) -> { this.setAsOfDate(n.getLocalDateValue()); });
        deserializerMap.put("ledger", (n) -> { this.setLedger(n.getIntegerValue()); });
        deserializerMap.put("ledgerBalanceOverride", (n) -> { this.setLedgerBalanceOverride(n.getObjectValue(LedgerOpeningBalancesPatchRequestBodyLedgerBalanceOverride::createFromDiscriminatorValue)); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getObjectValue(LedgerOpeningBalancesPatchRequestBodyNote::createFromDiscriminatorValue)); });
        deserializerMap.put("reference", (n) -> { this.setReference(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the ledger property value. The ledger property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getLedger() {
        return this.ledger;
    }
    /**
     * Gets the ledgerBalanceOverride property value. The ledgerBalanceOverride property
     * @return a {@link LedgerOpeningBalancesPatchRequestBodyLedgerBalanceOverride}
     */
    @jakarta.annotation.Nullable
    public LedgerOpeningBalancesPatchRequestBodyLedgerBalanceOverride getLedgerBalanceOverride() {
        return this.ledgerBalanceOverride;
    }
    /**
     * Gets the note property value. The note property
     * @return a {@link LedgerOpeningBalancesPatchRequestBodyNote}
     */
    @jakarta.annotation.Nullable
    public LedgerOpeningBalancesPatchRequestBodyNote getNote() {
        return this.note;
    }
    /**
     * Gets the reference property value. The reference property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReference() {
        return this.reference;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeLocalDateValue("asOfDate", this.getAsOfDate());
        writer.writeIntegerValue("ledger", this.getLedger());
        writer.writeObjectValue("ledgerBalanceOverride", this.getLedgerBalanceOverride());
        writer.writeObjectValue("note", this.getNote());
        writer.writeStringValue("reference", this.getReference());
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Double value) {
        this.amount = value;
    }
    /**
     * Sets the asOfDate property value. The asOfDate property
     * @param value Value to set for the asOfDate property.
     */
    public void setAsOfDate(@jakarta.annotation.Nullable final LocalDate value) {
        this.asOfDate = value;
    }
    /**
     * Sets the ledger property value. The ledger property
     * @param value Value to set for the ledger property.
     */
    public void setLedger(@jakarta.annotation.Nullable final Integer value) {
        this.ledger = value;
    }
    /**
     * Sets the ledgerBalanceOverride property value. The ledgerBalanceOverride property
     * @param value Value to set for the ledgerBalanceOverride property.
     */
    public void setLedgerBalanceOverride(@jakarta.annotation.Nullable final LedgerOpeningBalancesPatchRequestBodyLedgerBalanceOverride value) {
        this.ledgerBalanceOverride = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final LedgerOpeningBalancesPatchRequestBodyNote value) {
        this.note = value;
    }
    /**
     * Sets the reference property value. The reference property
     * @param value Value to set for the reference property.
     */
    public void setReference(@jakarta.annotation.Nullable final String value) {
        this.reference = value;
    }
    /**
     * Composed type wrapper for classes {@link LedgerOpeningBalancesPatchRequestBodyNoteMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class LedgerOpeningBalancesPatchRequestBodyNote implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link LedgerOpeningBalancesPatchRequestBodyNoteMember1}
         */
        private LedgerOpeningBalancesPatchRequestBodyNoteMember1 ledgerOpeningBalancesPatchRequestBodyNoteMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link LedgerOpeningBalancesPatchRequestBodyNote}
         */
        @jakarta.annotation.Nonnull
        public static LedgerOpeningBalancesPatchRequestBodyNote createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final LedgerOpeningBalancesPatchRequestBodyNote result = new LedgerOpeningBalancesPatchRequestBodyNote();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setLedgerOpeningBalancesPatchRequestBodyNoteMember1(new LedgerOpeningBalancesPatchRequestBodyNoteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getLedgerOpeningBalancesPatchRequestBodyNoteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getLedgerOpeningBalancesPatchRequestBodyNoteMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the LedgerOpeningBalancesPatchRequestBody_noteMember1 property value. Composed type representation for type {@link LedgerOpeningBalancesPatchRequestBodyNoteMember1}
         * @return a {@link LedgerOpeningBalancesPatchRequestBodyNoteMember1}
         */
        @jakarta.annotation.Nullable
        public LedgerOpeningBalancesPatchRequestBodyNoteMember1 getLedgerOpeningBalancesPatchRequestBodyNoteMember1() {
            return this.ledgerOpeningBalancesPatchRequestBodyNoteMember1;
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
                writer.writeObjectValue(null, this.getLedgerOpeningBalancesPatchRequestBodyNoteMember1());
            }
        }
        /**
         * Sets the LedgerOpeningBalancesPatchRequestBody_noteMember1 property value. Composed type representation for type {@link LedgerOpeningBalancesPatchRequestBodyNoteMember1}
         * @param value Value to set for the LedgerOpeningBalancesPatchRequestBody_noteMember1 property.
         */
        public void setLedgerOpeningBalancesPatchRequestBodyNoteMember1(@jakarta.annotation.Nullable final LedgerOpeningBalancesPatchRequestBodyNoteMember1 value) {
            this.ledgerOpeningBalancesPatchRequestBodyNoteMember1 = value;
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
