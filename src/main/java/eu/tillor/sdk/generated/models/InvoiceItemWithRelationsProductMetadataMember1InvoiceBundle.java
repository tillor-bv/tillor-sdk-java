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
public class InvoiceItemWithRelationsProductMetadataMember1InvoiceBundle implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The steps property
     */
    private java.util.List<InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleSteps> steps;
    /**
     * The version property
     */
    private Integer version;
    /**
     * Instantiates a new {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundle} and sets the default values.
     */
    public InvoiceItemWithRelationsProductMetadataMember1InvoiceBundle() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundle}
     */
    @jakarta.annotation.Nonnull
    public static InvoiceItemWithRelationsProductMetadataMember1InvoiceBundle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new InvoiceItemWithRelationsProductMetadataMember1InvoiceBundle();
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
        deserializerMap.put("steps", (n) -> { this.setSteps(n.getCollectionOfObjectValues(InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleSteps::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the steps property value. The steps property
     * @return a {@link java.util.List<InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleSteps>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleSteps> getSteps() {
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
    public void setSteps(@jakarta.annotation.Nullable final java.util.List<InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleSteps> value) {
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
     * Composed type wrapper for classes {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1}, {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleSteps implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1}
         */
        private InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1 invoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1;
        /**
         * Composed type representation for type {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2}
         */
        private InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2 invoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleSteps}
         */
        @jakarta.annotation.Nonnull
        public static InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleSteps createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleSteps result = new InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleSteps();
            result.setInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1(new InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1());
            result.setInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2(new InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1() != null || this.getInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1(), this.getInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the InvoiceItemWithRelations_product_metadataMember1_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1}
         * @return a {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1}
         */
        @jakarta.annotation.Nullable
        public InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1 getInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1() {
            return this.invoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1;
        }
        /**
         * Gets the InvoiceItemWithRelations_product_metadataMember1_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2}
         * @return a {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2}
         */
        @jakarta.annotation.Nullable
        public InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2 getInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2() {
            return this.invoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1(), this.getInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2());
        }
        /**
         * Sets the InvoiceItemWithRelations_product_metadataMember1_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1}
         * @param value Value to set for the InvoiceItemWithRelations_product_metadataMember1_invoiceBundle_stepsMember1 property.
         */
        public void setInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1(@jakarta.annotation.Nullable final InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1 value) {
            this.invoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember1 = value;
        }
        /**
         * Sets the InvoiceItemWithRelations_product_metadataMember1_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2}
         * @param value Value to set for the InvoiceItemWithRelations_product_metadataMember1_invoiceBundle_stepsMember2 property.
         */
        public void setInvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2(@jakarta.annotation.Nullable final InvoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2 value) {
            this.invoiceItemWithRelationsProductMetadataMember1InvoiceBundleStepsMember2 = value;
        }
    }
}
