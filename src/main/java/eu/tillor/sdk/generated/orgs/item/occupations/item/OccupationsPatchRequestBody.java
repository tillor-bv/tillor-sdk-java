package eu.tillor.sdk.generated.orgs.item.occupations.item;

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
public class OccupationsPatchRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The customFields property
     */
    private OccupationsPatchRequestBodyCustomFields customFields;
    /**
     * The description property
     */
    private OccupationsPatchRequestBodyDescription description;
    /**
     * The extendProductId property
     */
    private OccupationsPatchRequestBodyExtendProductId extendProductId;
    /**
     * The invoicedUntil property
     */
    private OccupationsPatchRequestBodyInvoicedUntil invoicedUntil;
    /**
     * The occupationType property
     */
    private OccupationsPatchRequestBodyOccupationType occupationType;
    /**
     * The paidUntil property
     */
    private OccupationsPatchRequestBodyPaidUntil paidUntil;
    /**
     * The price property
     */
    private OccupationsPatchRequestBodyPrice price;
    /**
     * The rentPeriod property
     */
    private OccupationsPatchRequestBodyRentPeriod rentPeriod;
    /**
     * Instantiates a new {@link OccupationsPatchRequestBody} and sets the default values.
     */
    public OccupationsPatchRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsPatchRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsPatchRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsPatchRequestBody();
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
     * Gets the customFields property value. The customFields property
     * @return a {@link OccupationsPatchRequestBodyCustomFields}
     */
    @jakarta.annotation.Nullable
    public OccupationsPatchRequestBodyCustomFields getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link OccupationsPatchRequestBodyDescription}
     */
    @jakarta.annotation.Nullable
    public OccupationsPatchRequestBodyDescription getDescription() {
        return this.description;
    }
    /**
     * Gets the extendProductId property value. The extendProductId property
     * @return a {@link OccupationsPatchRequestBodyExtendProductId}
     */
    @jakarta.annotation.Nullable
    public OccupationsPatchRequestBodyExtendProductId getExtendProductId() {
        return this.extendProductId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("customFields", (n) -> { this.setCustomFields(n.getObjectValue(OccupationsPatchRequestBodyCustomFields::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(OccupationsPatchRequestBodyDescription::createFromDiscriminatorValue)); });
        deserializerMap.put("extendProductId", (n) -> { this.setExtendProductId(n.getObjectValue(OccupationsPatchRequestBodyExtendProductId::createFromDiscriminatorValue)); });
        deserializerMap.put("invoicedUntil", (n) -> { this.setInvoicedUntil(n.getObjectValue(OccupationsPatchRequestBodyInvoicedUntil::createFromDiscriminatorValue)); });
        deserializerMap.put("occupationType", (n) -> { this.setOccupationType(n.getEnumValue(OccupationsPatchRequestBodyOccupationType::forValue)); });
        deserializerMap.put("paidUntil", (n) -> { this.setPaidUntil(n.getObjectValue(OccupationsPatchRequestBodyPaidUntil::createFromDiscriminatorValue)); });
        deserializerMap.put("price", (n) -> { this.setPrice(n.getObjectValue(OccupationsPatchRequestBodyPrice::createFromDiscriminatorValue)); });
        deserializerMap.put("rentPeriod", (n) -> { this.setRentPeriod(n.getObjectValue(OccupationsPatchRequestBodyRentPeriod::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoicedUntil property value. The invoicedUntil property
     * @return a {@link OccupationsPatchRequestBodyInvoicedUntil}
     */
    @jakarta.annotation.Nullable
    public OccupationsPatchRequestBodyInvoicedUntil getInvoicedUntil() {
        return this.invoicedUntil;
    }
    /**
     * Gets the occupationType property value. The occupationType property
     * @return a {@link OccupationsPatchRequestBodyOccupationType}
     */
    @jakarta.annotation.Nullable
    public OccupationsPatchRequestBodyOccupationType getOccupationType() {
        return this.occupationType;
    }
    /**
     * Gets the paidUntil property value. The paidUntil property
     * @return a {@link OccupationsPatchRequestBodyPaidUntil}
     */
    @jakarta.annotation.Nullable
    public OccupationsPatchRequestBodyPaidUntil getPaidUntil() {
        return this.paidUntil;
    }
    /**
     * Gets the price property value. The price property
     * @return a {@link OccupationsPatchRequestBodyPrice}
     */
    @jakarta.annotation.Nullable
    public OccupationsPatchRequestBodyPrice getPrice() {
        return this.price;
    }
    /**
     * Gets the rentPeriod property value. The rentPeriod property
     * @return a {@link OccupationsPatchRequestBodyRentPeriod}
     */
    @jakarta.annotation.Nullable
    public OccupationsPatchRequestBodyRentPeriod getRentPeriod() {
        return this.rentPeriod;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("customFields", this.getCustomFields());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeObjectValue("extendProductId", this.getExtendProductId());
        writer.writeObjectValue("invoicedUntil", this.getInvoicedUntil());
        writer.writeEnumValue("occupationType", this.getOccupationType());
        writer.writeObjectValue("paidUntil", this.getPaidUntil());
        writer.writeObjectValue("price", this.getPrice());
        writer.writeObjectValue("rentPeriod", this.getRentPeriod());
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
     * Sets the customFields property value. The customFields property
     * @param value Value to set for the customFields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyCustomFields value) {
        this.customFields = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyDescription value) {
        this.description = value;
    }
    /**
     * Sets the extendProductId property value. The extendProductId property
     * @param value Value to set for the extendProductId property.
     */
    public void setExtendProductId(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyExtendProductId value) {
        this.extendProductId = value;
    }
    /**
     * Sets the invoicedUntil property value. The invoicedUntil property
     * @param value Value to set for the invoicedUntil property.
     */
    public void setInvoicedUntil(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyInvoicedUntil value) {
        this.invoicedUntil = value;
    }
    /**
     * Sets the occupationType property value. The occupationType property
     * @param value Value to set for the occupationType property.
     */
    public void setOccupationType(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyOccupationType value) {
        this.occupationType = value;
    }
    /**
     * Sets the paidUntil property value. The paidUntil property
     * @param value Value to set for the paidUntil property.
     */
    public void setPaidUntil(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyPaidUntil value) {
        this.paidUntil = value;
    }
    /**
     * Sets the price property value. The price property
     * @param value Value to set for the price property.
     */
    public void setPrice(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyPrice value) {
        this.price = value;
    }
    /**
     * Sets the rentPeriod property value. The rentPeriod property
     * @param value Value to set for the rentPeriod property.
     */
    public void setRentPeriod(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyRentPeriod value) {
        this.rentPeriod = value;
    }
    /**
     * Composed type wrapper for classes {@link OccupationsPatchRequestBodyDescriptionMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsPatchRequestBodyDescription implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsPatchRequestBodyDescriptionMember1}
         */
        private OccupationsPatchRequestBodyDescriptionMember1 occupationsPatchRequestBodyDescriptionMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsPatchRequestBodyDescription}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsPatchRequestBodyDescription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsPatchRequestBodyDescription result = new OccupationsPatchRequestBodyDescription();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOccupationsPatchRequestBodyDescriptionMember1(new OccupationsPatchRequestBodyDescriptionMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsPatchRequestBodyDescriptionMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsPatchRequestBodyDescriptionMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the OccupationsPatchRequestBody_descriptionMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyDescriptionMember1}
         * @return a {@link OccupationsPatchRequestBodyDescriptionMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsPatchRequestBodyDescriptionMember1 getOccupationsPatchRequestBodyDescriptionMember1() {
            return this.occupationsPatchRequestBodyDescriptionMember1;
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
                writer.writeObjectValue(null, this.getOccupationsPatchRequestBodyDescriptionMember1());
            }
        }
        /**
         * Sets the OccupationsPatchRequestBody_descriptionMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyDescriptionMember1}
         * @param value Value to set for the OccupationsPatchRequestBody_descriptionMember1 property.
         */
        public void setOccupationsPatchRequestBodyDescriptionMember1(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyDescriptionMember1 value) {
            this.occupationsPatchRequestBodyDescriptionMember1 = value;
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
     * Composed type wrapper for classes {@link OccupationsPatchRequestBodyExtendProductIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsPatchRequestBodyExtendProductId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsPatchRequestBodyExtendProductIdMember1}
         */
        private OccupationsPatchRequestBodyExtendProductIdMember1 occupationsPatchRequestBodyExtendProductIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsPatchRequestBodyExtendProductId}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsPatchRequestBodyExtendProductId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsPatchRequestBodyExtendProductId result = new OccupationsPatchRequestBodyExtendProductId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOccupationsPatchRequestBodyExtendProductIdMember1(new OccupationsPatchRequestBodyExtendProductIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsPatchRequestBodyExtendProductIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsPatchRequestBodyExtendProductIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the OccupationsPatchRequestBody_extendProductIdMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyExtendProductIdMember1}
         * @return a {@link OccupationsPatchRequestBodyExtendProductIdMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsPatchRequestBodyExtendProductIdMember1 getOccupationsPatchRequestBodyExtendProductIdMember1() {
            return this.occupationsPatchRequestBodyExtendProductIdMember1;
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
                writer.writeObjectValue(null, this.getOccupationsPatchRequestBodyExtendProductIdMember1());
            }
        }
        /**
         * Sets the OccupationsPatchRequestBody_extendProductIdMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyExtendProductIdMember1}
         * @param value Value to set for the OccupationsPatchRequestBody_extendProductIdMember1 property.
         */
        public void setOccupationsPatchRequestBodyExtendProductIdMember1(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyExtendProductIdMember1 value) {
            this.occupationsPatchRequestBodyExtendProductIdMember1 = value;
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
     * Composed type wrapper for classes {@link OccupationsPatchRequestBodyInvoicedUntilMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsPatchRequestBodyInvoicedUntil implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link OccupationsPatchRequestBodyInvoicedUntilMember1}
         */
        private OccupationsPatchRequestBodyInvoicedUntilMember1 occupationsPatchRequestBodyInvoicedUntilMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsPatchRequestBodyInvoicedUntil}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsPatchRequestBodyInvoicedUntil createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsPatchRequestBodyInvoicedUntil result = new OccupationsPatchRequestBodyInvoicedUntil();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setOccupationsPatchRequestBodyInvoicedUntilMember1(new OccupationsPatchRequestBodyInvoicedUntilMember1());
            }
            return result;
        }
        /**
         * Gets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @return a {@link OffsetDateTime}
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime getDateTimeOffset() {
            return this.dateTimeOffset;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsPatchRequestBodyInvoicedUntilMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsPatchRequestBodyInvoicedUntilMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the OccupationsPatchRequestBody_invoicedUntilMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyInvoicedUntilMember1}
         * @return a {@link OccupationsPatchRequestBodyInvoicedUntilMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsPatchRequestBodyInvoicedUntilMember1 getOccupationsPatchRequestBodyInvoicedUntilMember1() {
            return this.occupationsPatchRequestBodyInvoicedUntilMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else {
                writer.writeObjectValue(null, this.getOccupationsPatchRequestBodyInvoicedUntilMember1());
            }
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
        /**
         * Sets the OccupationsPatchRequestBody_invoicedUntilMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyInvoicedUntilMember1}
         * @param value Value to set for the OccupationsPatchRequestBody_invoicedUntilMember1 property.
         */
        public void setOccupationsPatchRequestBodyInvoicedUntilMember1(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyInvoicedUntilMember1 value) {
            this.occupationsPatchRequestBodyInvoicedUntilMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link OccupationsPatchRequestBodyPaidUntilMember1}, {@link OffsetDateTime}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsPatchRequestBodyPaidUntil implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OffsetDateTime}
         */
        private OffsetDateTime dateTimeOffset;
        /**
         * Composed type representation for type {@link OccupationsPatchRequestBodyPaidUntilMember1}
         */
        private OccupationsPatchRequestBodyPaidUntilMember1 occupationsPatchRequestBodyPaidUntilMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsPatchRequestBodyPaidUntil}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsPatchRequestBodyPaidUntil createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsPatchRequestBodyPaidUntil result = new OccupationsPatchRequestBodyPaidUntil();
            if (parseNode.getOffsetDateTimeValue() != null) {
                result.setDateTimeOffset(parseNode.getOffsetDateTimeValue());
            } else {
                result.setOccupationsPatchRequestBodyPaidUntilMember1(new OccupationsPatchRequestBodyPaidUntilMember1());
            }
            return result;
        }
        /**
         * Gets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @return a {@link OffsetDateTime}
         */
        @jakarta.annotation.Nullable
        public OffsetDateTime getDateTimeOffset() {
            return this.dateTimeOffset;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsPatchRequestBodyPaidUntilMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsPatchRequestBodyPaidUntilMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the OccupationsPatchRequestBody_paidUntilMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyPaidUntilMember1}
         * @return a {@link OccupationsPatchRequestBodyPaidUntilMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsPatchRequestBodyPaidUntilMember1 getOccupationsPatchRequestBodyPaidUntilMember1() {
            return this.occupationsPatchRequestBodyPaidUntilMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateTimeOffset() != null) {
                writer.writeOffsetDateTimeValue(null, this.getDateTimeOffset());
            } else {
                writer.writeObjectValue(null, this.getOccupationsPatchRequestBodyPaidUntilMember1());
            }
        }
        /**
         * Sets the DateTimeOffset property value. Composed type representation for type {@link OffsetDateTime}
         * @param value Value to set for the DateTimeOffset property.
         */
        public void setDateTimeOffset(@jakarta.annotation.Nullable final OffsetDateTime value) {
            this.dateTimeOffset = value;
        }
        /**
         * Sets the OccupationsPatchRequestBody_paidUntilMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyPaidUntilMember1}
         * @param value Value to set for the OccupationsPatchRequestBody_paidUntilMember1 property.
         */
        public void setOccupationsPatchRequestBodyPaidUntilMember1(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyPaidUntilMember1 value) {
            this.occupationsPatchRequestBodyPaidUntilMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link OccupationsPatchRequestBodyPriceMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsPatchRequestBodyPrice implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link OccupationsPatchRequestBodyPriceMember1}
         */
        private OccupationsPatchRequestBodyPriceMember1 occupationsPatchRequestBodyPriceMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsPatchRequestBodyPrice}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsPatchRequestBodyPrice createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsPatchRequestBodyPrice result = new OccupationsPatchRequestBodyPrice();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setOccupationsPatchRequestBodyPriceMember1(new OccupationsPatchRequestBodyPriceMember1());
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
            if (this.getOccupationsPatchRequestBodyPriceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsPatchRequestBodyPriceMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the OccupationsPatchRequestBody_priceMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyPriceMember1}
         * @return a {@link OccupationsPatchRequestBodyPriceMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsPatchRequestBodyPriceMember1 getOccupationsPatchRequestBodyPriceMember1() {
            return this.occupationsPatchRequestBodyPriceMember1;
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
                writer.writeObjectValue(null, this.getOccupationsPatchRequestBodyPriceMember1());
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
         * Sets the OccupationsPatchRequestBody_priceMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyPriceMember1}
         * @param value Value to set for the OccupationsPatchRequestBody_priceMember1 property.
         */
        public void setOccupationsPatchRequestBodyPriceMember1(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyPriceMember1 value) {
            this.occupationsPatchRequestBodyPriceMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link OccupationsPatchRequestBodyRentPeriodMember1}, {@link OccupationsPatchRequestBodyRentPeriodMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OccupationsPatchRequestBodyRentPeriod implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OccupationsPatchRequestBodyRentPeriodMember1}
         */
        private OccupationsPatchRequestBodyRentPeriodMember1 occupationsPatchRequestBodyRentPeriodMember1;
        /**
         * Composed type representation for type {@link OccupationsPatchRequestBodyRentPeriodMember2}
         */
        private OccupationsPatchRequestBodyRentPeriodMember2 occupationsPatchRequestBodyRentPeriodMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OccupationsPatchRequestBodyRentPeriod}
         */
        @jakarta.annotation.Nonnull
        public static OccupationsPatchRequestBodyRentPeriod createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OccupationsPatchRequestBodyRentPeriod result = new OccupationsPatchRequestBodyRentPeriod();
            result.setOccupationsPatchRequestBodyRentPeriodMember1(new OccupationsPatchRequestBodyRentPeriodMember1());
            result.setOccupationsPatchRequestBodyRentPeriodMember2(new OccupationsPatchRequestBodyRentPeriodMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOccupationsPatchRequestBodyRentPeriodMember1() != null || this.getOccupationsPatchRequestBodyRentPeriodMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOccupationsPatchRequestBodyRentPeriodMember1(), this.getOccupationsPatchRequestBodyRentPeriodMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the OccupationsPatchRequestBody_rentPeriodMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyRentPeriodMember1}
         * @return a {@link OccupationsPatchRequestBodyRentPeriodMember1}
         */
        @jakarta.annotation.Nullable
        public OccupationsPatchRequestBodyRentPeriodMember1 getOccupationsPatchRequestBodyRentPeriodMember1() {
            return this.occupationsPatchRequestBodyRentPeriodMember1;
        }
        /**
         * Gets the OccupationsPatchRequestBody_rentPeriodMember2 property value. Composed type representation for type {@link OccupationsPatchRequestBodyRentPeriodMember2}
         * @return a {@link OccupationsPatchRequestBodyRentPeriodMember2}
         */
        @jakarta.annotation.Nullable
        public OccupationsPatchRequestBodyRentPeriodMember2 getOccupationsPatchRequestBodyRentPeriodMember2() {
            return this.occupationsPatchRequestBodyRentPeriodMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getOccupationsPatchRequestBodyRentPeriodMember1(), this.getOccupationsPatchRequestBodyRentPeriodMember2());
        }
        /**
         * Sets the OccupationsPatchRequestBody_rentPeriodMember1 property value. Composed type representation for type {@link OccupationsPatchRequestBodyRentPeriodMember1}
         * @param value Value to set for the OccupationsPatchRequestBody_rentPeriodMember1 property.
         */
        public void setOccupationsPatchRequestBodyRentPeriodMember1(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyRentPeriodMember1 value) {
            this.occupationsPatchRequestBodyRentPeriodMember1 = value;
        }
        /**
         * Sets the OccupationsPatchRequestBody_rentPeriodMember2 property value. Composed type representation for type {@link OccupationsPatchRequestBodyRentPeriodMember2}
         * @param value Value to set for the OccupationsPatchRequestBody_rentPeriodMember2 property.
         */
        public void setOccupationsPatchRequestBodyRentPeriodMember2(@jakarta.annotation.Nullable final OccupationsPatchRequestBodyRentPeriodMember2 value) {
            this.occupationsPatchRequestBodyRentPeriodMember2 = value;
        }
    }
}
