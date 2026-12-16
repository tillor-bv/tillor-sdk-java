package eu.tillor.sdk.generated.orgs.item.products;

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
public class ProductsPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountPerUnit property
     */
    private Double amountPerUnit;
    /**
     * The configuredActions property
     */
    private java.util.List<ProductsPostRequestBodyConfiguredActions> configuredActions;
    /**
     * The customFields property
     */
    private ProductsPostRequestBodyCustomFields customFields;
    /**
     * The description property
     */
    private ProductsPostRequestBodyDescription description;
    /**
     * The disabled property
     */
    private Boolean disabled;
    /**
     * The guardAdditionalLedgers property
     */
    private java.util.List<Integer> guardAdditionalLedgers;
    /**
     * The guardCustomerLedgerBalance property
     */
    private Boolean guardCustomerLedgerBalance;
    /**
     * The ledger property
     */
    private ProductsPostRequestBodyLedger ledger;
    /**
     * The metadata property
     */
    private ProductsPostRequestBodyMetadata metadata;
    /**
     * The name property
     */
    private String name;
    /**
     * The taxPercentage property
     */
    private Double taxPercentage;
    /**
     * The taxRegime property
     */
    private ProductsPostRequestBodyTaxRegime taxRegime;
    /**
     * Instantiates a new {@link ProductsPostRequestBody} and sets the default values.
     */
    public ProductsPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setDisabled(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ProductsPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ProductsPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ProductsPostRequestBody();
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
     * Gets the amountPerUnit property value. The amountPerUnit property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmountPerUnit() {
        return this.amountPerUnit;
    }
    /**
     * Gets the configuredActions property value. The configuredActions property
     * @return a {@link java.util.List<ProductsPostRequestBodyConfiguredActions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ProductsPostRequestBodyConfiguredActions> getConfiguredActions() {
        return this.configuredActions;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link ProductsPostRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public ProductsPostRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link ProductsPostRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public ProductsPostRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * Gets the disabled property value. The disabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDisabled() {
        return this.disabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("amountPerUnit", (n) -> { this.setAmountPerUnit(n.getDoubleValue()); });
        deserializerMap.put("configuredActions", (n) -> { this.setConfiguredActions(n.getCollectionOfObjectValues(ProductsPostRequestBodyConfiguredActions::createFromDiscriminatorValue)); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(ProductsPostRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(ProductsPostRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("disabled", (n) -> { this.setDisabled(n.getBooleanValue()); });
        deserializerMap.put("guardAdditionalLedgers", (n) -> { this.setGuardAdditionalLedgers(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("guardCustomerLedgerBalance", (n) -> { this.setGuardCustomerLedgerBalance(n.getBooleanValue()); });
        deserializerMap.put("ledger", (n) -> { this.setLedger(n.getObjectValue(ProductsPostRequestBodyLedger::createFromDiscriminatorValue)); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(ProductsPostRequestBodyMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("taxRegime", (n) -> { this.setTaxRegime(n.getEnumValue(ProductsPostRequestBodyTaxRegime::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the guardAdditionalLedgers property value. The guardAdditionalLedgers property
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getGuardAdditionalLedgers() {
        return this.guardAdditionalLedgers;
    }
    /**
     * Gets the guardCustomerLedgerBalance property value. The guardCustomerLedgerBalance property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getGuardCustomerLedgerBalance() {
        return this.guardCustomerLedgerBalance;
    }
    /**
     * Gets the ledger property value. The ledger property
     * @return a {@link ProductsPostRequestBodyLedger}
     */
    @jakarta.annotation.Nullable
    public ProductsPostRequestBodyLedger getLedger() {
        return this.ledger;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link ProductsPostRequestBodyMetadata}
     */
    @jakarta.annotation.Nullable
    public ProductsPostRequestBodyMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the taxPercentage property value. The taxPercentage property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTaxPercentage() {
        return this.taxPercentage;
    }
    /**
     * Gets the taxRegime property value. The taxRegime property
     * @return a {@link ProductsPostRequestBodyTaxRegime}
     */
    @jakarta.annotation.Nullable
    public ProductsPostRequestBodyTaxRegime getTaxRegime() {
        return this.taxRegime;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amountPerUnit", this.getAmountPerUnit());
        writer.writeCollectionOfObjectValues("configuredActions", this.getConfiguredActions());
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeBooleanValue("disabled", this.getDisabled());
        writer.writeCollectionOfPrimitiveValues("guardAdditionalLedgers", this.getGuardAdditionalLedgers());
        writer.writeBooleanValue("guardCustomerLedgerBalance", this.getGuardCustomerLedgerBalance());
        writer.writeObjectValue("ledger", this.getLedger());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeEnumValue("taxRegime", this.getTaxRegime());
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
     * Sets the amountPerUnit property value. The amountPerUnit property
     * @param value Value to set for the amountPerUnit property.
     */
    public void setAmountPerUnit(@jakarta.annotation.Nullable final Double value) {
        this.amountPerUnit = value;
    }
    /**
     * Sets the configuredActions property value. The configuredActions property
     * @param value Value to set for the configuredActions property.
     */
    public void setConfiguredActions(@jakarta.annotation.Nullable final java.util.List<ProductsPostRequestBodyConfiguredActions> value) {
        this.configuredActions = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final ProductsPostRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final ProductsPostRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the disabled property value. The disabled property
     * @param value Value to set for the disabled property.
     */
    public void setDisabled(@jakarta.annotation.Nullable final Boolean value) {
        this.disabled = value;
    }
    /**
     * Sets the guardAdditionalLedgers property value. The guardAdditionalLedgers property
     * @param value Value to set for the guardAdditionalLedgers property.
     */
    public void setGuardAdditionalLedgers(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.guardAdditionalLedgers = value;
    }
    /**
     * Sets the guardCustomerLedgerBalance property value. The guardCustomerLedgerBalance property
     * @param value Value to set for the guardCustomerLedgerBalance property.
     */
    public void setGuardCustomerLedgerBalance(@jakarta.annotation.Nullable final Boolean value) {
        this.guardCustomerLedgerBalance = value;
    }
    /**
     * Sets the ledger property value. The ledger property
     * @param value Value to set for the ledger property.
     */
    public void setLedger(@jakarta.annotation.Nullable final ProductsPostRequestBodyLedger value) {
        this.ledger = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final ProductsPostRequestBodyMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the taxPercentage property value. The taxPercentage property
     * @param value Value to set for the taxPercentage property.
     */
    public void setTaxPercentage(@jakarta.annotation.Nullable final Double value) {
        this.taxPercentage = value;
    }
    /**
     * Sets the taxRegime property value. The taxRegime property
     * @param value Value to set for the taxRegime property.
     */
    public void setTaxRegime(@jakarta.annotation.Nullable final ProductsPostRequestBodyTaxRegime value) {
        this.taxRegime = value;
    }
    /**
     * Composed type wrapper for classes {@link ProductsPostRequestBodyDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProductsPostRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ProductsPostRequestBodyDescriptionMember1}
         */
        private ProductsPostRequestBodyDescriptionMember1 productsPostRequestBodyDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProductsPostRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static ProductsPostRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProductsPostRequestBodyDescription result = new ProductsPostRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setProductsPostRequestBodyDescriptionMember1(new ProductsPostRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProductsPostRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProductsPostRequestBodyDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the productsPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link ProductsPostRequestBodyDescriptionMember1}
         * @return a {@link ProductsPostRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public ProductsPostRequestBodyDescriptionMember1 getProductsPostRequestBodyDescriptionMember1() {
            return this.productsPostRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getProductsPostRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the productsPostRequestBody_descriptionMember1 property value. Composed type representation for type {@link ProductsPostRequestBodyDescriptionMember1}
         * @param value Value to set for the productsPostRequestBody_descriptionMember1 property.
         */
        public void setProductsPostRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final ProductsPostRequestBodyDescriptionMember1 value) {
            this.productsPostRequestBodyDescriptionMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link ProductsPostRequestBodyLedgerMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ProductsPostRequestBodyLedger implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link ProductsPostRequestBodyLedgerMember1}
         */
        private ProductsPostRequestBodyLedgerMember1 productsPostRequestBodyLedgerMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ProductsPostRequestBodyLedger}
         */
        @jakarta.annotation.Nonnull
        public static ProductsPostRequestBodyLedger createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ProductsPostRequestBodyLedger result = new ProductsPostRequestBodyLedger();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setProductsPostRequestBodyLedgerMember1(new ProductsPostRequestBodyLedgerMember1());
            }
            return result;
        }
        /**
         * Gets the double property value. Composed type representation for type {@link Double}
         * @return a {@link Double}
         */
        @jakarta.annotation.Nullable
        public Double getDouble() {
            return this.doubleEscaped;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getProductsPostRequestBodyLedgerMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getProductsPostRequestBodyLedgerMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the productsPostRequestBody_ledgerMember1 property value. Composed type representation for type {@link ProductsPostRequestBodyLedgerMember1}
         * @return a {@link ProductsPostRequestBodyLedgerMember1}
         */
        @jakarta.annotation.Nullable
        public ProductsPostRequestBodyLedgerMember1 getProductsPostRequestBodyLedgerMember1() {
            return this.productsPostRequestBodyLedgerMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDouble() != null) {
                writer.writeDoubleValue(null, this.getDouble());
            } else {
                writer.writeObjectValue(null, this.getProductsPostRequestBodyLedgerMember1());
            }
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
        /**
         * Sets the productsPostRequestBody_ledgerMember1 property value. Composed type representation for type {@link ProductsPostRequestBodyLedgerMember1}
         * @param value Value to set for the productsPostRequestBody_ledgerMember1 property.
         */
        public void setProductsPostRequestBodyLedgerMember1(@jakarta.annotation.Nullable final ProductsPostRequestBodyLedgerMember1 value) {
            this.productsPostRequestBodyLedgerMember1 = value;
        }
    }
}
