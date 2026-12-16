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
public class ProductWithRelationsMetadataInvoiceBundle implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The steps property
     */
    private java.util.List<ProductWithRelationsMetadataInvoiceBundleSteps> steps;
    /**
     * The version property
     */
    private Integer version;
    /**
     * Instantiates a new {@link ProductWithRelationsMetadataInvoiceBundle} and sets the default values.
     */
    public ProductWithRelationsMetadataInvoiceBundle() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ProductWithRelationsMetadataInvoiceBundle}
     */
    @jakarta.annotation.Nonnull
    public static ProductWithRelationsMetadataInvoiceBundle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ProductWithRelationsMetadataInvoiceBundle();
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
        deserializerMap.put("steps", (n) -> { this.setSteps(n.getCollectionOfObjectValues(ProductWithRelationsMetadataInvoiceBundleSteps::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the steps property value. The steps property
     * @return a {@link java.util.List<ProductWithRelationsMetadataInvoiceBundleSteps>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ProductWithRelationsMetadataInvoiceBundleSteps> getSteps() {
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
    public void setSteps(@jakarta.annotation.Nullable final java.util.List<ProductWithRelationsMetadataInvoiceBundleSteps> value) {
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
     * Composed type wrapper for classes {@link ProductWithRelationsMetadataInvoiceBundleStepsMember1}, {@link ProductWithRelationsMetadataInvoiceBundleStepsMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProductWithRelationsMetadataInvoiceBundleSteps implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProductWithRelationsMetadataInvoiceBundleStepsMember1}
         */
        private ProductWithRelationsMetadataInvoiceBundleStepsMember1 productWithRelationsMetadataInvoiceBundleStepsMember1;
        /**
         * Composed type representation for type {@link ProductWithRelationsMetadataInvoiceBundleStepsMember2}
         */
        private ProductWithRelationsMetadataInvoiceBundleStepsMember2 productWithRelationsMetadataInvoiceBundleStepsMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProductWithRelationsMetadataInvoiceBundleSteps}
         */
        @jakarta.annotation.Nonnull
        public static ProductWithRelationsMetadataInvoiceBundleSteps createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProductWithRelationsMetadataInvoiceBundleSteps result = new ProductWithRelationsMetadataInvoiceBundleSteps();
            result.setProductWithRelationsMetadataInvoiceBundleStepsMember1(new ProductWithRelationsMetadataInvoiceBundleStepsMember1());
            result.setProductWithRelationsMetadataInvoiceBundleStepsMember2(new ProductWithRelationsMetadataInvoiceBundleStepsMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProductWithRelationsMetadataInvoiceBundleStepsMember1() != null || this.getProductWithRelationsMetadataInvoiceBundleStepsMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProductWithRelationsMetadataInvoiceBundleStepsMember1(), this.getProductWithRelationsMetadataInvoiceBundleStepsMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the ProductWithRelations_metadata_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link ProductWithRelationsMetadataInvoiceBundleStepsMember1}
         * @return a {@link ProductWithRelationsMetadataInvoiceBundleStepsMember1}
         */
        @jakarta.annotation.Nullable
        public ProductWithRelationsMetadataInvoiceBundleStepsMember1 getProductWithRelationsMetadataInvoiceBundleStepsMember1() {
            return this.productWithRelationsMetadataInvoiceBundleStepsMember1;
        }
        /**
         * Gets the ProductWithRelations_metadata_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link ProductWithRelationsMetadataInvoiceBundleStepsMember2}
         * @return a {@link ProductWithRelationsMetadataInvoiceBundleStepsMember2}
         */
        @jakarta.annotation.Nullable
        public ProductWithRelationsMetadataInvoiceBundleStepsMember2 getProductWithRelationsMetadataInvoiceBundleStepsMember2() {
            return this.productWithRelationsMetadataInvoiceBundleStepsMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getProductWithRelationsMetadataInvoiceBundleStepsMember1(), this.getProductWithRelationsMetadataInvoiceBundleStepsMember2());
        }
        /**
         * Sets the ProductWithRelations_metadata_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link ProductWithRelationsMetadataInvoiceBundleStepsMember1}
         * @param value Value to set for the ProductWithRelations_metadata_invoiceBundle_stepsMember1 property.
         */
        public void setProductWithRelationsMetadataInvoiceBundleStepsMember1(@jakarta.annotation.Nullable final ProductWithRelationsMetadataInvoiceBundleStepsMember1 value) {
            this.productWithRelationsMetadataInvoiceBundleStepsMember1 = value;
        }
        /**
         * Sets the ProductWithRelations_metadata_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link ProductWithRelationsMetadataInvoiceBundleStepsMember2}
         * @param value Value to set for the ProductWithRelations_metadata_invoiceBundle_stepsMember2 property.
         */
        public void setProductWithRelationsMetadataInvoiceBundleStepsMember2(@jakarta.annotation.Nullable final ProductWithRelationsMetadataInvoiceBundleStepsMember2 value) {
            this.productWithRelationsMetadataInvoiceBundleStepsMember2 = value;
        }
    }
}
