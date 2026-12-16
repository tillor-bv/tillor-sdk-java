package eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.importescaped.preview;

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
public class PreviewPostRequestBodyRows implements AdditionalDataHolder, Parsable {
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
     * The customer property
     */
    private String customer;
    /**
     * The ledger property
     */
    private Integer ledger;
    /**
     * The note property
     */
    private PreviewPostRequestBodyRowsNote note;
    /**
     * The reference property
     */
    private String reference;
    /**
     * Instantiates a new {@link PreviewPostRequestBodyRows} and sets the default values.
     */
    public PreviewPostRequestBodyRows() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewPostRequestBodyRows}
     */
    @jakarta.annotation.Nonnull
    public static PreviewPostRequestBodyRows createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewPostRequestBodyRows();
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
     * Gets the customer property value. The customer property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomer() {
        return this.customer;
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
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getStringValue()); });
        deserializerMap.put("ledger", (n) -> { this.setLedger(n.getIntegerValue()); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getObjectValue(PreviewPostRequestBodyRowsNote::createFromDiscriminatorValue)); });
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
     * Gets the note property value. The note property
     * @return a {@link PreviewPostRequestBodyRowsNote}
     */
    @jakarta.annotation.Nullable
    public PreviewPostRequestBodyRowsNote getNote() {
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
        writer.writeStringValue("customer", this.getCustomer());
        writer.writeIntegerValue("ledger", this.getLedger());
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
     * Sets the customer property value. The customer property
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final String value) {
        this.customer = value;
    }
    /**
     * Sets the ledger property value. The ledger property
     * @param value Value to set for the ledger property.
     */
    public void setLedger(@jakarta.annotation.Nullable final Integer value) {
        this.ledger = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final PreviewPostRequestBodyRowsNote value) {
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
     * Composed type wrapper for classes {@link PreviewPostRequestBodyRowsNoteMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PreviewPostRequestBodyRowsNote implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PreviewPostRequestBodyRowsNoteMember1}
         */
        private PreviewPostRequestBodyRowsNoteMember1 previewPostRequestBodyRowsNoteMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PreviewPostRequestBodyRowsNote}
         */
        @jakarta.annotation.Nonnull
        public static PreviewPostRequestBodyRowsNote createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PreviewPostRequestBodyRowsNote result = new PreviewPostRequestBodyRowsNote();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPreviewPostRequestBodyRowsNoteMember1(new PreviewPostRequestBodyRowsNoteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPreviewPostRequestBodyRowsNoteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPreviewPostRequestBodyRowsNoteMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the previewPostRequestBody_rows_noteMember1 property value. Composed type representation for type {@link PreviewPostRequestBodyRowsNoteMember1}
         * @return a {@link PreviewPostRequestBodyRowsNoteMember1}
         */
        @jakarta.annotation.Nullable
        public PreviewPostRequestBodyRowsNoteMember1 getPreviewPostRequestBodyRowsNoteMember1() {
            return this.previewPostRequestBodyRowsNoteMember1;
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
                writer.writeObjectValue(null, this.getPreviewPostRequestBodyRowsNoteMember1());
            }
        }
        /**
         * Sets the previewPostRequestBody_rows_noteMember1 property value. Composed type representation for type {@link PreviewPostRequestBodyRowsNoteMember1}
         * @param value Value to set for the previewPostRequestBody_rows_noteMember1 property.
         */
        public void setPreviewPostRequestBodyRowsNoteMember1(@jakarta.annotation.Nullable final PreviewPostRequestBodyRowsNoteMember1 value) {
            this.previewPostRequestBodyRowsNoteMember1 = value;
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
