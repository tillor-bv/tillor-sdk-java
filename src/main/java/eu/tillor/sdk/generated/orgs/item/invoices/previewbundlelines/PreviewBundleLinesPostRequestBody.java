package eu.tillor.sdk.generated.orgs.item.invoices.previewbundlelines;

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
public class PreviewBundleLinesPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The anchorItemListIndex property
     */
    private Integer anchorItemListIndex;
    /**
     * The anchorLineQuantity property
     */
    private Double anchorLineQuantity;
    /**
     * The anchorProductId property
     */
    private String anchorProductId;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The existingAnchorSnapshots property
     */
    private java.util.List<PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots> existingAnchorSnapshots;
    /**
     * The invoiceBillingAnchorEndDateIso property
     */
    private PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIso invoiceBillingAnchorEndDateIso;
    /**
     * The invoiceItemsForBillOnceContext property
     */
    private java.util.List<PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext> invoiceItemsForBillOnceContext;
    /**
     * The terrainId property
     */
    private String terrainId;
    /**
     * Instantiates a new {@link PreviewBundleLinesPostRequestBody} and sets the default values.
     */
    public PreviewBundleLinesPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewBundleLinesPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PreviewBundleLinesPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewBundleLinesPostRequestBody();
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
     * Gets the anchorItemListIndex property value. The anchorItemListIndex property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAnchorItemListIndex() {
        return this.anchorItemListIndex;
    }
    /**
     * Gets the anchorLineQuantity property value. The anchorLineQuantity property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAnchorLineQuantity() {
        return this.anchorLineQuantity;
    }
    /**
     * Gets the anchorProductId property value. The anchorProductId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAnchorProductId() {
        return this.anchorProductId;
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
     * Gets the existingAnchorSnapshots property value. The existingAnchorSnapshots property
     * @return a {@link java.util.List<PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots> getExistingAnchorSnapshots() {
        return this.existingAnchorSnapshots;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("anchorItemListIndex", (n) -> { this.setAnchorItemListIndex(n.getIntegerValue()); });
        deserializerMap.put("anchorLineQuantity", (n) -> { this.setAnchorLineQuantity(n.getDoubleValue()); });
        deserializerMap.put("anchorProductId", (n) -> { this.setAnchorProductId(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("existingAnchorSnapshots", (n) -> { this.setExistingAnchorSnapshots(n.getCollectionOfObjectValues(PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceBillingAnchorEndDateIso", (n) -> { this.setInvoiceBillingAnchorEndDateIso(n.getObjectValue(PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIso::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceItemsForBillOnceContext", (n) -> { this.setInvoiceItemsForBillOnceContext(n.getCollectionOfObjectValues(PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext::createFromDiscriminatorValue)); });
        deserializerMap.put("terrainId", (n) -> { this.setTerrainId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceBillingAnchorEndDateIso property value. The invoiceBillingAnchorEndDateIso property
     * @return a {@link PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIso}
     */
    @jakarta.annotation.Nullable
    public PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIso getInvoiceBillingAnchorEndDateIso() {
        return this.invoiceBillingAnchorEndDateIso;
    }
    /**
     * Gets the invoiceItemsForBillOnceContext property value. The invoiceItemsForBillOnceContext property
     * @return a {@link java.util.List<PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext> getInvoiceItemsForBillOnceContext() {
        return this.invoiceItemsForBillOnceContext;
    }
    /**
     * Gets the terrainId property value. The terrainId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTerrainId() {
        return this.terrainId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("anchorItemListIndex", this.getAnchorItemListIndex());
        writer.writeDoubleValue("anchorLineQuantity", this.getAnchorLineQuantity());
        writer.writeStringValue("anchorProductId", this.getAnchorProductId());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeCollectionOfObjectValues("existingAnchorSnapshots", this.getExistingAnchorSnapshots());
        writer.writeObjectValue("invoiceBillingAnchorEndDateIso", this.getInvoiceBillingAnchorEndDateIso());
        writer.writeCollectionOfObjectValues("invoiceItemsForBillOnceContext", this.getInvoiceItemsForBillOnceContext());
        writer.writeStringValue("terrainId", this.getTerrainId());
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
     * Sets the anchorItemListIndex property value. The anchorItemListIndex property
     * @param value Value to set for the anchorItemListIndex property.
     */
    public void setAnchorItemListIndex(@jakarta.annotation.Nullable final Integer value) {
        this.anchorItemListIndex = value;
    }
    /**
     * Sets the anchorLineQuantity property value. The anchorLineQuantity property
     * @param value Value to set for the anchorLineQuantity property.
     */
    public void setAnchorLineQuantity(@jakarta.annotation.Nullable final Double value) {
        this.anchorLineQuantity = value;
    }
    /**
     * Sets the anchorProductId property value. The anchorProductId property
     * @param value Value to set for the anchorProductId property.
     */
    public void setAnchorProductId(@jakarta.annotation.Nullable final String value) {
        this.anchorProductId = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the existingAnchorSnapshots property value. The existingAnchorSnapshots property
     * @param value Value to set for the existingAnchorSnapshots property.
     */
    public void setExistingAnchorSnapshots(@jakarta.annotation.Nullable final java.util.List<PreviewBundleLinesPostRequestBodyExistingAnchorSnapshots> value) {
        this.existingAnchorSnapshots = value;
    }
    /**
     * Sets the invoiceBillingAnchorEndDateIso property value. The invoiceBillingAnchorEndDateIso property
     * @param value Value to set for the invoiceBillingAnchorEndDateIso property.
     */
    public void setInvoiceBillingAnchorEndDateIso(@jakarta.annotation.Nullable final PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIso value) {
        this.invoiceBillingAnchorEndDateIso = value;
    }
    /**
     * Sets the invoiceItemsForBillOnceContext property value. The invoiceItemsForBillOnceContext property
     * @param value Value to set for the invoiceItemsForBillOnceContext property.
     */
    public void setInvoiceItemsForBillOnceContext(@jakarta.annotation.Nullable final java.util.List<PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContext> value) {
        this.invoiceItemsForBillOnceContext = value;
    }
    /**
     * Sets the terrainId property value. The terrainId property
     * @param value Value to set for the terrainId property.
     */
    public void setTerrainId(@jakarta.annotation.Nullable final String value) {
        this.terrainId = value;
    }
    /**
     * Composed type wrapper for classes {@link PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIso implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1}
         */
        private PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1 previewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIso}
         */
        @jakarta.annotation.Nonnull
        public static PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIso createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIso result = new PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIso();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1(new PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the previewBundleLinesPostRequestBody_invoiceBillingAnchorEndDateIsoMember1 property value. Composed type representation for type {@link PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1}
         * @return a {@link PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1}
         */
        @jakarta.annotation.Nullable
        public PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1 getPreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1() {
            return this.previewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1;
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
                writer.writeObjectValue(null, this.getPreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1());
            }
        }
        /**
         * Sets the previewBundleLinesPostRequestBody_invoiceBillingAnchorEndDateIsoMember1 property value. Composed type representation for type {@link PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1}
         * @param value Value to set for the previewBundleLinesPostRequestBody_invoiceBillingAnchorEndDateIsoMember1 property.
         */
        public void setPreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1(@jakarta.annotation.Nullable final PreviewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1 value) {
            this.previewBundleLinesPostRequestBodyInvoiceBillingAnchorEndDateIsoMember1 = value;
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
