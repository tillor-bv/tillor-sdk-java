package eu.tillor.sdk.generated.orgs.item.occupations.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=extendProduct`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsGetResponseExtendProduct implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amountPerUnit property
     */
    private Double amountPerUnit;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The customFields property
     */
    private Object customFields;
    /**
     * The description property
     */
    private String description;
    /**
     * The disabled property
     */
    private Boolean disabled;
    /**
     * The guardAdditionalLedgers property
     */
    private java.util.List<Double> guardAdditionalLedgers;
    /**
     * The guardCustomerLedgerBalance property
     */
    private Boolean guardCustomerLedgerBalance;
    /**
     * The id property
     */
    private String id;
    /**
     * The ledger property
     */
    private Double ledger;
    /**
     * The metadata property
     */
    private OccupationsGetResponseExtendProductMetadata metadata;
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
    private OccupationsGetResponseExtendProductTaxRegime taxRegime;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link OccupationsGetResponseExtendProduct} and sets the default values.
     */
    public OccupationsGetResponseExtendProduct() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseExtendProduct}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseExtendProduct createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseExtendProduct();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the customFields property value. The customFields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("amountPerUnit", (n) -> { this.setAmountPerUnit(n.getDoubleValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("disabled", (n) -> { this.setDisabled(n.getBooleanValue()); });
        deserializerMap.put("guardAdditionalLedgers", (n) -> { this.setGuardAdditionalLedgers(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("guardCustomerLedgerBalance", (n) -> { this.setGuardCustomerLedgerBalance(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("ledger", (n) -> { this.setLedger(n.getDoubleValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(OccupationsGetResponseExtendProductMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("taxPercentage", (n) -> { this.setTaxPercentage(n.getDoubleValue()); });
        deserializerMap.put("taxRegime", (n) -> { this.setTaxRegime(n.getEnumValue(OccupationsGetResponseExtendProductTaxRegime::forValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the guardAdditionalLedgers property value. The guardAdditionalLedgers property
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getGuardAdditionalLedgers() {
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
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the ledger property value. The ledger property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLedger() {
        return this.ledger;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link OccupationsGetResponseExtendProductMetadata}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseExtendProductMetadata getMetadata() {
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
     * @return a {@link OccupationsGetResponseExtendProductTaxRegime}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseExtendProductTaxRegime getTaxRegime() {
        return this.taxRegime;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amountPerUnit", this.getAmountPerUnit());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customFields", eu.tillor.sdk.internal.Json.toNode(this.getCustomFields()));
        writer.writeStringValue("description", this.getDescription());
        writer.writeBooleanValue("disabled", this.getDisabled());
        writer.writeCollectionOfPrimitiveValues("guardAdditionalLedgers", this.getGuardAdditionalLedgers());
        writer.writeBooleanValue("guardCustomerLedgerBalance", this.getGuardCustomerLedgerBalance());
        writer.writeStringValue("id", this.getId());
        writer.writeDoubleValue("ledger", this.getLedger());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("taxPercentage", this.getTaxPercentage());
        writer.writeEnumValue("taxRegime", this.getTaxRegime());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final Object value) {
        this.customFields = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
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
    public void setGuardAdditionalLedgers(@jakarta.annotation.Nullable final java.util.List<Double> value) {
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
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the ledger property value. The ledger property
     * @param value Value to set for the ledger property.
     */
    public void setLedger(@jakarta.annotation.Nullable final Double value) {
        this.ledger = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final OccupationsGetResponseExtendProductMetadata value) {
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
    public void setTaxRegime(@jakarta.annotation.Nullable final OccupationsGetResponseExtendProductTaxRegime value) {
        this.taxRegime = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link OccupationsGetResponseExtendProductMetadataMember1}, {@link OccupationsGetResponseExtendProductMetadataMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsGetResponseExtendProductMetadata implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsGetResponseExtendProductMetadataMember1}
         */
        private OccupationsGetResponseExtendProductMetadataMember1 occupationsGetResponseExtendProductMetadataMember1;
        /**
         * Composed type representation for type {@link OccupationsGetResponseExtendProductMetadataMember2}
         */
        private OccupationsGetResponseExtendProductMetadataMember2 occupationsGetResponseExtendProductMetadataMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsGetResponseExtendProductMetadata}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsGetResponseExtendProductMetadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsGetResponseExtendProductMetadata result = new OccupationsGetResponseExtendProductMetadata();
            result.setOccupationsGetResponseExtendProductMetadataMember1(new OccupationsGetResponseExtendProductMetadataMember1());
            result.setOccupationsGetResponseExtendProductMetadataMember2(new OccupationsGetResponseExtendProductMetadataMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsGetResponseExtendProductMetadataMember1() != null || this.getOccupationsGetResponseExtendProductMetadataMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsGetResponseExtendProductMetadataMember1(), this.getOccupationsGetResponseExtendProductMetadataMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the OccupationsGetResponse_extendProduct_metadataMember1 property value. Composed type representation for type {@link OccupationsGetResponseExtendProductMetadataMember1}
         * @return a {@link OccupationsGetResponseExtendProductMetadataMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseExtendProductMetadataMember1 getOccupationsGetResponseExtendProductMetadataMember1() {
            return this.occupationsGetResponseExtendProductMetadataMember1;
        }
        /**
         * Gets the OccupationsGetResponse_extendProduct_metadataMember2 property value. Composed type representation for type {@link OccupationsGetResponseExtendProductMetadataMember2}
         * @return a {@link OccupationsGetResponseExtendProductMetadataMember2}
         */
        @jakarta.annotation.Nullable
        public OccupationsGetResponseExtendProductMetadataMember2 getOccupationsGetResponseExtendProductMetadataMember2() {
            return this.occupationsGetResponseExtendProductMetadataMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getOccupationsGetResponseExtendProductMetadataMember1(), this.getOccupationsGetResponseExtendProductMetadataMember2());
        }
        /**
         * Sets the OccupationsGetResponse_extendProduct_metadataMember1 property value. Composed type representation for type {@link OccupationsGetResponseExtendProductMetadataMember1}
         * @param value Value to set for the OccupationsGetResponse_extendProduct_metadataMember1 property.
         */
        public void setOccupationsGetResponseExtendProductMetadataMember1(@jakarta.annotation.Nullable final OccupationsGetResponseExtendProductMetadataMember1 value) {
            this.occupationsGetResponseExtendProductMetadataMember1 = value;
        }
        /**
         * Sets the OccupationsGetResponse_extendProduct_metadataMember2 property value. Composed type representation for type {@link OccupationsGetResponseExtendProductMetadataMember2}
         * @param value Value to set for the OccupationsGetResponse_extendProduct_metadataMember2 property.
         */
        public void setOccupationsGetResponseExtendProductMetadataMember2(@jakarta.annotation.Nullable final OccupationsGetResponseExtendProductMetadataMember2 value) {
            this.occupationsGetResponseExtendProductMetadataMember2 = value;
        }
    }
}
