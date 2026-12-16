package eu.tillor.sdk.generated.orgs.item.products.item;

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
public class PutRequestBodyMetadataInvoiceBundle implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The steps property
     */
    private java.util.List<PutRequestBodyMetadataInvoiceBundleSteps> steps;
    /**
     * The version property
     */
    private Integer version;
    /**
     * Instantiates a new {@link PutRequestBodyMetadataInvoiceBundle} and sets the default values.
     */
    public PutRequestBodyMetadataInvoiceBundle() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PutRequestBodyMetadataInvoiceBundle}
     */
    @jakarta.annotation.Nonnull
    public static PutRequestBodyMetadataInvoiceBundle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PutRequestBodyMetadataInvoiceBundle();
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
        deserializerMap.put("steps", (n) -> { this.setSteps(n.getCollectionOfObjectValues(PutRequestBodyMetadataInvoiceBundleSteps::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the steps property value. The steps property
     * @return a {@link java.util.List<PutRequestBodyMetadataInvoiceBundleSteps>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PutRequestBodyMetadataInvoiceBundleSteps> getSteps() {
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
    public void setSteps(@jakarta.annotation.Nullable final java.util.List<PutRequestBodyMetadataInvoiceBundleSteps> value) {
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
     * Composed type wrapper for classes {@link PutRequestBodyMetadataInvoiceBundleStepsMember1}, {@link PutRequestBodyMetadataInvoiceBundleStepsMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PutRequestBodyMetadataInvoiceBundleSteps implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PutRequestBodyMetadataInvoiceBundleStepsMember1}
         */
        private PutRequestBodyMetadataInvoiceBundleStepsMember1 putRequestBodyMetadataInvoiceBundleStepsMember1;
        /**
         * Composed type representation for type {@link PutRequestBodyMetadataInvoiceBundleStepsMember2}
         */
        private PutRequestBodyMetadataInvoiceBundleStepsMember2 putRequestBodyMetadataInvoiceBundleStepsMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PutRequestBodyMetadataInvoiceBundleSteps}
         */
        @jakarta.annotation.Nonnull
        public static PutRequestBodyMetadataInvoiceBundleSteps createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PutRequestBodyMetadataInvoiceBundleSteps result = new PutRequestBodyMetadataInvoiceBundleSteps();
            result.setPutRequestBodyMetadataInvoiceBundleStepsMember1(new PutRequestBodyMetadataInvoiceBundleStepsMember1());
            result.setPutRequestBodyMetadataInvoiceBundleStepsMember2(new PutRequestBodyMetadataInvoiceBundleStepsMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPutRequestBodyMetadataInvoiceBundleStepsMember1() != null || this.getPutRequestBodyMetadataInvoiceBundleStepsMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPutRequestBodyMetadataInvoiceBundleStepsMember1(), this.getPutRequestBodyMetadataInvoiceBundleStepsMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PutRequestBody_metadata_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link PutRequestBodyMetadataInvoiceBundleStepsMember1}
         * @return a {@link PutRequestBodyMetadataInvoiceBundleStepsMember1}
         */
        @jakarta.annotation.Nullable
        public PutRequestBodyMetadataInvoiceBundleStepsMember1 getPutRequestBodyMetadataInvoiceBundleStepsMember1() {
            return this.putRequestBodyMetadataInvoiceBundleStepsMember1;
        }
        /**
         * Gets the PutRequestBody_metadata_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link PutRequestBodyMetadataInvoiceBundleStepsMember2}
         * @return a {@link PutRequestBodyMetadataInvoiceBundleStepsMember2}
         */
        @jakarta.annotation.Nullable
        public PutRequestBodyMetadataInvoiceBundleStepsMember2 getPutRequestBodyMetadataInvoiceBundleStepsMember2() {
            return this.putRequestBodyMetadataInvoiceBundleStepsMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getPutRequestBodyMetadataInvoiceBundleStepsMember1(), this.getPutRequestBodyMetadataInvoiceBundleStepsMember2());
        }
        /**
         * Sets the PutRequestBody_metadata_invoiceBundle_stepsMember1 property value. Composed type representation for type {@link PutRequestBodyMetadataInvoiceBundleStepsMember1}
         * @param value Value to set for the PutRequestBody_metadata_invoiceBundle_stepsMember1 property.
         */
        public void setPutRequestBodyMetadataInvoiceBundleStepsMember1(@jakarta.annotation.Nullable final PutRequestBodyMetadataInvoiceBundleStepsMember1 value) {
            this.putRequestBodyMetadataInvoiceBundleStepsMember1 = value;
        }
        /**
         * Sets the PutRequestBody_metadata_invoiceBundle_stepsMember2 property value. Composed type representation for type {@link PutRequestBodyMetadataInvoiceBundleStepsMember2}
         * @param value Value to set for the PutRequestBody_metadata_invoiceBundle_stepsMember2 property.
         */
        public void setPutRequestBodyMetadataInvoiceBundleStepsMember2(@jakarta.annotation.Nullable final PutRequestBodyMetadataInvoiceBundleStepsMember2 value) {
            this.putRequestBodyMetadataInvoiceBundleStepsMember2 = value;
        }
    }
}
