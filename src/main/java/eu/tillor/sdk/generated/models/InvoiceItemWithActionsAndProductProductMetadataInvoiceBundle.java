package eu.tillor.sdk.generated.models;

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
public class InvoiceItemWithActionsAndProductProductMetadataInvoiceBundle implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The steps property
     */
    private java.util.List<InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleSteps> steps;
    /**
     * The version property
     */
    private Integer version;
    /**
     * Instantiates a new {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundle} and sets the default values.
     */
    public InvoiceItemWithActionsAndProductProductMetadataInvoiceBundle() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundle}
     */
    @jakarta.annotation.Nonnull
    public static InvoiceItemWithActionsAndProductProductMetadataInvoiceBundle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new InvoiceItemWithActionsAndProductProductMetadataInvoiceBundle();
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
        deserializerMap.put("steps", (n) -> { this.setSteps(n.getCollectionOfObjectValues(InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleSteps::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the steps property value. The steps property
     * @return a {@link java.util.List<InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleSteps>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleSteps> getSteps() {
        return this.steps;
    }
    /**
     * Gets the version property value. The version property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getVersion() {
        return this.version;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("steps", this.getSteps());
        writer.writeIntegerValue("version", this.getVersion());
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
     * Sets the steps property value. The steps property
     * @param value Value to set for the steps property.
     */
    public void setSteps(@jakarta.annotation.Nullable final java.util.List<InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleSteps> value) {
        this.steps = value;
    }
    /**
     * Sets the version property value. The version property
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final Integer value) {
        this.version = value;
    }
    /**
     * Composed type wrapper for classes {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1}, {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleSteps implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1}
         */
        private InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1 invoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1;
        /**
         * Composed type representation for type {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2}
         */
        private InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2 invoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleSteps}
         */
        @jakarta.annotation.Nonnull
        public static InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleSteps createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleSteps result = new InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleSteps();
            result.setInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1(new InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1());
            result.setInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2(new InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1() != null || this.getInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1(), this.getInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the InvoiceItemWithActionsAndProduct_product_metadata_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1}
         * @return a {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1}
         */
        @jakarta.annotation.Nullable
        public InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1 getInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1() {
            return this.invoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1;
        }
        /**
         * Gets the InvoiceItemWithActionsAndProduct_product_metadata_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2}
         * @return a {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2}
         */
        @jakarta.annotation.Nullable
        public InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2 getInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2() {
            return this.invoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1(), this.getInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2());
        }
        /**
         * Sets the InvoiceItemWithActionsAndProduct_product_metadata_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1}
         * @param value Value to set for the InvoiceItemWithActionsAndProduct_product_metadata_invoiceBundle_stepsMember1 property.
         */
        public void setInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1(@jakarta.annotation.Nullable final InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1 value) {
            this.invoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember1 = value;
        }
        /**
         * Sets the InvoiceItemWithActionsAndProduct_product_metadata_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2}
         * @param value Value to set for the InvoiceItemWithActionsAndProduct_product_metadata_invoiceBundle_stepsMember2 property.
         */
        public void setInvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2(@jakarta.annotation.Nullable final InvoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2 value) {
            this.invoiceItemWithActionsAndProductProductMetadataInvoiceBundleStepsMember2 = value;
        }
    }
}
