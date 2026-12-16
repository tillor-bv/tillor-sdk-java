package eu.tillor.sdk.generated.orgs.item.invoices;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class InvoicesPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * Defaults to 7 days after the moment the request is handled.
     */
    private OffsetDateTime dueDate;
    /**
     * Defaults to the moment the request is handled.
     */
    private OffsetDateTime invoiceDate;
    /**
     * The mandateId property
     */
    private InvoicesPostRequestBodyMandateId mandateId;
    /**
     * Instantiates a new {@link InvoicesPostRequestBody} and sets the default values.
     */
    public InvoicesPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link InvoicesPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static InvoicesPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new InvoicesPostRequestBody();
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
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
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
     * Gets the dueDate property value. Defaults to 7 days after the moment the request is handled.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDueDate() {
        return this.dueDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("dueDate", (n) -> { this.setDueDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("invoiceDate", (n) -> { this.setInvoiceDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("mandateId", (n) -> { this.setMandateId(n.getObjectValue(InvoicesPostRequestBodyMandateId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceDate property value. Defaults to the moment the request is handled.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getInvoiceDate() {
        return this.invoiceDate;
    }
    /**
     * Gets the mandateId property value. The mandateId property
     * @return a {@link InvoicesPostRequestBodyMandateId}
     */
    @jakarta.annotation.Nullable
    public InvoicesPostRequestBodyMandateId getMandateId() {
        return this.mandateId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeOffsetDateTimeValue("dueDate", this.getDueDate());
        writer.writeOffsetDateTimeValue("invoiceDate", this.getInvoiceDate());
        writer.writeObjectValue("mandateId", this.getMandateId());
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
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the dueDate property value. Defaults to 7 days after the moment the request is handled.
     * @param value Value to set for the dueDate property.
     */
    public void setDueDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.dueDate = value;
    }
    /**
     * Sets the invoiceDate property value. Defaults to the moment the request is handled.
     * @param value Value to set for the invoiceDate property.
     */
    public void setInvoiceDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.invoiceDate = value;
    }
    /**
     * Sets the mandateId property value. The mandateId property
     * @param value Value to set for the mandateId property.
     */
    public void setMandateId(@jakarta.annotation.Nullable final InvoicesPostRequestBodyMandateId value) {
        this.mandateId = value;
    }
    /**
     * Composed type wrapper for classes {@link InvoicesPostRequestBodyMandateIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoicesPostRequestBodyMandateId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link InvoicesPostRequestBodyMandateIdMember1}
         */
        private InvoicesPostRequestBodyMandateIdMember1 invoicesPostRequestBodyMandateIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoicesPostRequestBodyMandateId}
         */
        @jakarta.annotation.Nonnull
        public static InvoicesPostRequestBodyMandateId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoicesPostRequestBodyMandateId result = new InvoicesPostRequestBodyMandateId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setInvoicesPostRequestBodyMandateIdMember1(new InvoicesPostRequestBodyMandateIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getInvoicesPostRequestBodyMandateIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoicesPostRequestBodyMandateIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the invoicesPostRequestBody_mandateIdMember1 property value. Composed type representation for type {@link InvoicesPostRequestBodyMandateIdMember1}
         * @return a {@link InvoicesPostRequestBodyMandateIdMember1}
         */
        @jakarta.annotation.Nullable
        public InvoicesPostRequestBodyMandateIdMember1 getInvoicesPostRequestBodyMandateIdMember1() {
            return this.invoicesPostRequestBodyMandateIdMember1;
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
                writer.writeObjectValue(null, this.getInvoicesPostRequestBodyMandateIdMember1());
            }
        }
        /**
         * Sets the invoicesPostRequestBody_mandateIdMember1 property value. Composed type representation for type {@link InvoicesPostRequestBodyMandateIdMember1}
         * @param value Value to set for the invoicesPostRequestBody_mandateIdMember1 property.
         */
        public void setInvoicesPostRequestBodyMandateIdMember1(@jakarta.annotation.Nullable final InvoicesPostRequestBodyMandateIdMember1 value) {
            this.invoicesPostRequestBodyMandateIdMember1 = value;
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
