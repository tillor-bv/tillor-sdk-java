package eu.tillor.sdk.generated.orgs.item.payments.item.invoice;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class InvoicePatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The force property
     */
    private Boolean force;
    /**
     * The invoiceId property
     */
    private InvoicePatchRequestBodyInvoiceId invoiceId;
    /**
     * Instantiates a new {@link InvoicePatchRequestBody} and sets the default values.
     */
    public InvoicePatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link InvoicePatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static InvoicePatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new InvoicePatchRequestBody();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("force", (n) -> { this.setForce(n.getBooleanValue()); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getObjectValue(InvoicePatchRequestBodyInvoiceId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the force property value. The force property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getForce() {
        return this.force;
    }
    /**
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link InvoicePatchRequestBodyInvoiceId}
     */
    @jakarta.annotation.Nullable
    public InvoicePatchRequestBodyInvoiceId getInvoiceId() {
        return this.invoiceId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("force", this.getForce());
        writer.writeObjectValue("invoiceId", this.getInvoiceId());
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
     * Sets the force property value. The force property
     * @param value Value to set for the force property.
     */
    public void setForce(@jakarta.annotation.Nullable final Boolean value) {
        this.force = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final InvoicePatchRequestBodyInvoiceId value) {
        this.invoiceId = value;
    }
    /**
     * Composed type wrapper for classes {@link InvoicePatchRequestBodyInvoiceIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoicePatchRequestBodyInvoiceId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link InvoicePatchRequestBodyInvoiceIdMember1}
         */
        private InvoicePatchRequestBodyInvoiceIdMember1 invoicePatchRequestBodyInvoiceIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoicePatchRequestBodyInvoiceId}
         */
        @jakarta.annotation.Nonnull
        public static InvoicePatchRequestBodyInvoiceId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoicePatchRequestBodyInvoiceId result = new InvoicePatchRequestBodyInvoiceId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setInvoicePatchRequestBodyInvoiceIdMember1(new InvoicePatchRequestBodyInvoiceIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getInvoicePatchRequestBodyInvoiceIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoicePatchRequestBodyInvoiceIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the invoicePatchRequestBody_invoiceIdMember1 property value. Composed type representation for type {@link InvoicePatchRequestBodyInvoiceIdMember1}
         * @return a {@link InvoicePatchRequestBodyInvoiceIdMember1}
         */
        @jakarta.annotation.Nullable
        public InvoicePatchRequestBodyInvoiceIdMember1 getInvoicePatchRequestBodyInvoiceIdMember1() {
            return this.invoicePatchRequestBodyInvoiceIdMember1;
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
                writer.writeObjectValue(null, this.getInvoicePatchRequestBodyInvoiceIdMember1());
            }
        }
        /**
         * Sets the invoicePatchRequestBody_invoiceIdMember1 property value. Composed type representation for type {@link InvoicePatchRequestBodyInvoiceIdMember1}
         * @param value Value to set for the invoicePatchRequestBody_invoiceIdMember1 property.
         */
        public void setInvoicePatchRequestBodyInvoiceIdMember1(@jakarta.annotation.Nullable final InvoicePatchRequestBodyInvoiceIdMember1 value) {
            this.invoicePatchRequestBodyInvoiceIdMember1 = value;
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
