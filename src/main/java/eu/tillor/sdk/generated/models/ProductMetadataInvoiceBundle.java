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
public class ProductMetadataInvoiceBundle implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The steps property
     */
    private java.util.List<ProductMetadataInvoiceBundleSteps> steps;
    /**
     * The version property
     */
    private Integer version;
    /**
     * Instantiates a new {@link ProductMetadataInvoiceBundle} and sets the default values.
     */
    public ProductMetadataInvoiceBundle() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ProductMetadataInvoiceBundle}
     */
    @jakarta.annotation.Nonnull
    public static ProductMetadataInvoiceBundle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ProductMetadataInvoiceBundle();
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
        deserializerMap.put("steps", (n) -> { this.setSteps(n.getCollectionOfObjectValues(ProductMetadataInvoiceBundleSteps::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the steps property value. The steps property
     * @return a {@link java.util.List<ProductMetadataInvoiceBundleSteps>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ProductMetadataInvoiceBundleSteps> getSteps() {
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
    public void setSteps(@jakarta.annotation.Nullable final java.util.List<ProductMetadataInvoiceBundleSteps> value) {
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
     * Composed type wrapper for classes {@link ProductMetadataInvoiceBundleStepsMember1}, {@link ProductMetadataInvoiceBundleStepsMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProductMetadataInvoiceBundleSteps implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProductMetadataInvoiceBundleStepsMember1}
         */
        private ProductMetadataInvoiceBundleStepsMember1 productMetadataInvoiceBundleStepsMember1;
        /**
         * Composed type representation for type {@link ProductMetadataInvoiceBundleStepsMember2}
         */
        private ProductMetadataInvoiceBundleStepsMember2 productMetadataInvoiceBundleStepsMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProductMetadataInvoiceBundleSteps}
         */
        @jakarta.annotation.Nonnull
        public static ProductMetadataInvoiceBundleSteps createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProductMetadataInvoiceBundleSteps result = new ProductMetadataInvoiceBundleSteps();
            result.setProductMetadataInvoiceBundleStepsMember1(new ProductMetadataInvoiceBundleStepsMember1());
            result.setProductMetadataInvoiceBundleStepsMember2(new ProductMetadataInvoiceBundleStepsMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProductMetadataInvoiceBundleStepsMember1() != null || this.getProductMetadataInvoiceBundleStepsMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProductMetadataInvoiceBundleStepsMember1(), this.getProductMetadataInvoiceBundleStepsMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the Product_metadata_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link ProductMetadataInvoiceBundleStepsMember1}
         * @return a {@link ProductMetadataInvoiceBundleStepsMember1}
         */
        @jakarta.annotation.Nullable
        public ProductMetadataInvoiceBundleStepsMember1 getProductMetadataInvoiceBundleStepsMember1() {
            return this.productMetadataInvoiceBundleStepsMember1;
        }
        /**
         * Gets the Product_metadata_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link ProductMetadataInvoiceBundleStepsMember2}
         * @return a {@link ProductMetadataInvoiceBundleStepsMember2}
         */
        @jakarta.annotation.Nullable
        public ProductMetadataInvoiceBundleStepsMember2 getProductMetadataInvoiceBundleStepsMember2() {
            return this.productMetadataInvoiceBundleStepsMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getProductMetadataInvoiceBundleStepsMember1(), this.getProductMetadataInvoiceBundleStepsMember2());
        }
        /**
         * Sets the Product_metadata_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link ProductMetadataInvoiceBundleStepsMember1}
         * @param value Value to set for the Product_metadata_invoiceBundle_stepsMember1 property.
         */
        public void setProductMetadataInvoiceBundleStepsMember1(@jakarta.annotation.Nullable final ProductMetadataInvoiceBundleStepsMember1 value) {
            this.productMetadataInvoiceBundleStepsMember1 = value;
        }
        /**
         * Sets the Product_metadata_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link ProductMetadataInvoiceBundleStepsMember2}
         * @param value Value to set for the Product_metadata_invoiceBundle_stepsMember2 property.
         */
        public void setProductMetadataInvoiceBundleStepsMember2(@jakarta.annotation.Nullable final ProductMetadataInvoiceBundleStepsMember2 value) {
            this.productMetadataInvoiceBundleStepsMember2 = value;
        }
    }
}
