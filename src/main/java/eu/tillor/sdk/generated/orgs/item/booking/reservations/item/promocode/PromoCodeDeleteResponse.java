package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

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
public class PromoCodeDeleteResponse implements AdditionalDataHolder, Parsable {
    /**
     * The accommodationName property
     */
    private PromoCodeDeleteResponseAccommodationName accommodationName;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The billing property
     */
    private PromoCodeDeleteResponseBilling billing;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The invoiceDisplayId property
     */
    private PromoCodeDeleteResponseInvoiceDisplayId invoiceDisplayId;
    /**
     * The invoiceId property
     */
    private PromoCodeDeleteResponseInvoiceId invoiceId;
    /**
     * The promoCode property
     */
    private PromoCodeDeleteResponsePromoCode promoCode;
    /**
     * The quote property
     */
    private PromoCodeDeleteResponseQuote quote;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The terrainTypeId property
     */
    private PromoCodeDeleteResponseTerrainTypeId terrainTypeId;
    /**
     * Instantiates a new {@link PromoCodeDeleteResponse} and sets the default values.
     */
    public PromoCodeDeleteResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodeDeleteResponse}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodeDeleteResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodeDeleteResponse();
    }
    /**
     * Gets the accommodationName property value. The accommodationName property
     * @return a {@link PromoCodeDeleteResponseAccommodationName}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseAccommodationName getAccommodationName() {
        return this.accommodationName;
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
     * Gets the billing property value. The billing property
     * @return a {@link PromoCodeDeleteResponseBilling}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseBilling getBilling() {
        return this.billing;
    }
    /**
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("accommodationName", (n) -> { this.setAccommodationName(n.getObjectValue(PromoCodeDeleteResponseAccommodationName::createFromDiscriminatorValue)); });
        deserializerMap.put("billing", (n) -> { this.setBilling(n.getObjectValue(PromoCodeDeleteResponseBilling::createFromDiscriminatorValue)); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("invoiceDisplayId", (n) -> { this.setInvoiceDisplayId(n.getObjectValue(PromoCodeDeleteResponseInvoiceDisplayId::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getObjectValue(PromoCodeDeleteResponseInvoiceId::createFromDiscriminatorValue)); });
        deserializerMap.put("promoCode", (n) -> { this.setPromoCode(n.getObjectValue(PromoCodeDeleteResponsePromoCode::createFromDiscriminatorValue)); });
        deserializerMap.put("quote", (n) -> { this.setQuote(n.getObjectValue(PromoCodeDeleteResponseQuote::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getObjectValue(PromoCodeDeleteResponseTerrainTypeId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceDisplayId property value. The invoiceDisplayId property
     * @return a {@link PromoCodeDeleteResponseInvoiceDisplayId}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseInvoiceDisplayId getInvoiceDisplayId() {
        return this.invoiceDisplayId;
    }
    /**
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link PromoCodeDeleteResponseInvoiceId}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseInvoiceId getInvoiceId() {
        return this.invoiceId;
    }
    /**
     * Gets the promoCode property value. The promoCode property
     * @return a {@link PromoCodeDeleteResponsePromoCode}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponsePromoCode getPromoCode() {
        return this.promoCode;
    }
    /**
     * Gets the quote property value. The quote property
     * @return a {@link PromoCodeDeleteResponseQuote}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuote getQuote() {
        return this.quote;
    }
    /**
     * Gets the reservationId property value. The reservationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReservationId() {
        return this.reservationId;
    }
    /**
     * Gets the terrainTypeId property value. The terrainTypeId property
     * @return a {@link PromoCodeDeleteResponseTerrainTypeId}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseTerrainTypeId getTerrainTypeId() {
        return this.terrainTypeId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accommodationName", this.getAccommodationName());
        writer.writeObjectValue("billing", this.getBilling());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeObjectValue("invoiceDisplayId", this.getInvoiceDisplayId());
        writer.writeObjectValue("invoiceId", this.getInvoiceId());
        writer.writeObjectValue("promoCode", this.getPromoCode());
        writer.writeObjectValue("quote", this.getQuote());
        writer.writeStringValue("reservationId", this.getReservationId());
        writer.writeObjectValue("terrainTypeId", this.getTerrainTypeId());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accommodationName property value. The accommodationName property
     * @param value Value to set for the accommodationName property.
     */
    public void setAccommodationName(@jakarta.annotation.Nullable final PromoCodeDeleteResponseAccommodationName value) {
        this.accommodationName = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the billing property value. The billing property
     * @param value Value to set for the billing property.
     */
    public void setBilling(@jakarta.annotation.Nullable final PromoCodeDeleteResponseBilling value) {
        this.billing = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the invoiceDisplayId property value. The invoiceDisplayId property
     * @param value Value to set for the invoiceDisplayId property.
     */
    public void setInvoiceDisplayId(@jakarta.annotation.Nullable final PromoCodeDeleteResponseInvoiceDisplayId value) {
        this.invoiceDisplayId = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final PromoCodeDeleteResponseInvoiceId value) {
        this.invoiceId = value;
    }
    /**
     * Sets the promoCode property value. The promoCode property
     * @param value Value to set for the promoCode property.
     */
    public void setPromoCode(@jakarta.annotation.Nullable final PromoCodeDeleteResponsePromoCode value) {
        this.promoCode = value;
    }
    /**
     * Sets the quote property value. The quote property
     * @param value Value to set for the quote property.
     */
    public void setQuote(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuote value) {
        this.quote = value;
    }
    /**
     * Sets the reservationId property value. The reservationId property
     * @param value Value to set for the reservationId property.
     */
    public void setReservationId(@jakarta.annotation.Nullable final String value) {
        this.reservationId = value;
    }
    /**
     * Sets the terrainTypeId property value. The terrainTypeId property
     * @param value Value to set for the terrainTypeId property.
     */
    public void setTerrainTypeId(@jakarta.annotation.Nullable final PromoCodeDeleteResponseTerrainTypeId value) {
        this.terrainTypeId = value;
    }
    /**
     * Composed type wrapper for classes {@link PromoCodeDeleteResponseAccommodationNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseAccommodationName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseAccommodationNameMember1}
         */
        private PromoCodeDeleteResponseAccommodationNameMember1 promoCodeDeleteResponseAccommodationNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseAccommodationName}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseAccommodationName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseAccommodationName result = new PromoCodeDeleteResponseAccommodationName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodeDeleteResponseAccommodationNameMember1(new PromoCodeDeleteResponseAccommodationNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseAccommodationNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseAccommodationNameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_accommodationNameMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseAccommodationNameMember1}
         * @return a {@link PromoCodeDeleteResponseAccommodationNameMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseAccommodationNameMember1 getPromoCodeDeleteResponseAccommodationNameMember1() {
            return this.promoCodeDeleteResponseAccommodationNameMember1;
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
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseAccommodationNameMember1());
            }
        }
        /**
         * Sets the promoCodeDeleteResponse_accommodationNameMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseAccommodationNameMember1}
         * @param value Value to set for the promoCodeDeleteResponse_accommodationNameMember1 property.
         */
        public void setPromoCodeDeleteResponseAccommodationNameMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseAccommodationNameMember1 value) {
            this.promoCodeDeleteResponseAccommodationNameMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodeDeleteResponseBillingMember1}, {@link PromoCodeDeleteResponseBillingMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseBilling implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseBillingMember1}
         */
        private PromoCodeDeleteResponseBillingMember1 promoCodeDeleteResponseBillingMember1;
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseBillingMember2}
         */
        private PromoCodeDeleteResponseBillingMember2 promoCodeDeleteResponseBillingMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseBilling}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseBilling createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseBilling result = new PromoCodeDeleteResponseBilling();
            result.setPromoCodeDeleteResponseBillingMember1(new PromoCodeDeleteResponseBillingMember1());
            result.setPromoCodeDeleteResponseBillingMember2(new PromoCodeDeleteResponseBillingMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseBillingMember1() != null || this.getPromoCodeDeleteResponseBillingMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseBillingMember1(), this.getPromoCodeDeleteResponseBillingMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_billingMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseBillingMember1}
         * @return a {@link PromoCodeDeleteResponseBillingMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseBillingMember1 getPromoCodeDeleteResponseBillingMember1() {
            return this.promoCodeDeleteResponseBillingMember1;
        }
        /**
         * Gets the promoCodeDeleteResponse_billingMember2 property value. Composed type representation for type {@link PromoCodeDeleteResponseBillingMember2}
         * @return a {@link PromoCodeDeleteResponseBillingMember2}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseBillingMember2 getPromoCodeDeleteResponseBillingMember2() {
            return this.promoCodeDeleteResponseBillingMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getPromoCodeDeleteResponseBillingMember1(), this.getPromoCodeDeleteResponseBillingMember2());
        }
        /**
         * Sets the promoCodeDeleteResponse_billingMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseBillingMember1}
         * @param value Value to set for the promoCodeDeleteResponse_billingMember1 property.
         */
        public void setPromoCodeDeleteResponseBillingMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseBillingMember1 value) {
            this.promoCodeDeleteResponseBillingMember1 = value;
        }
        /**
         * Sets the promoCodeDeleteResponse_billingMember2 property value. Composed type representation for type {@link PromoCodeDeleteResponseBillingMember2}
         * @param value Value to set for the promoCodeDeleteResponse_billingMember2 property.
         */
        public void setPromoCodeDeleteResponseBillingMember2(@jakarta.annotation.Nullable final PromoCodeDeleteResponseBillingMember2 value) {
            this.promoCodeDeleteResponseBillingMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodeDeleteResponseInvoiceDisplayIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseInvoiceDisplayId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseInvoiceDisplayIdMember1}
         */
        private PromoCodeDeleteResponseInvoiceDisplayIdMember1 promoCodeDeleteResponseInvoiceDisplayIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseInvoiceDisplayId}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseInvoiceDisplayId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseInvoiceDisplayId result = new PromoCodeDeleteResponseInvoiceDisplayId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodeDeleteResponseInvoiceDisplayIdMember1(new PromoCodeDeleteResponseInvoiceDisplayIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseInvoiceDisplayIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseInvoiceDisplayIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_invoiceDisplayIdMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseInvoiceDisplayIdMember1}
         * @return a {@link PromoCodeDeleteResponseInvoiceDisplayIdMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseInvoiceDisplayIdMember1 getPromoCodeDeleteResponseInvoiceDisplayIdMember1() {
            return this.promoCodeDeleteResponseInvoiceDisplayIdMember1;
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
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseInvoiceDisplayIdMember1());
            }
        }
        /**
         * Sets the promoCodeDeleteResponse_invoiceDisplayIdMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseInvoiceDisplayIdMember1}
         * @param value Value to set for the promoCodeDeleteResponse_invoiceDisplayIdMember1 property.
         */
        public void setPromoCodeDeleteResponseInvoiceDisplayIdMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseInvoiceDisplayIdMember1 value) {
            this.promoCodeDeleteResponseInvoiceDisplayIdMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodeDeleteResponseInvoiceIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseInvoiceId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseInvoiceIdMember1}
         */
        private PromoCodeDeleteResponseInvoiceIdMember1 promoCodeDeleteResponseInvoiceIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseInvoiceId}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseInvoiceId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseInvoiceId result = new PromoCodeDeleteResponseInvoiceId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodeDeleteResponseInvoiceIdMember1(new PromoCodeDeleteResponseInvoiceIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseInvoiceIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseInvoiceIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_invoiceIdMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseInvoiceIdMember1}
         * @return a {@link PromoCodeDeleteResponseInvoiceIdMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseInvoiceIdMember1 getPromoCodeDeleteResponseInvoiceIdMember1() {
            return this.promoCodeDeleteResponseInvoiceIdMember1;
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
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseInvoiceIdMember1());
            }
        }
        /**
         * Sets the promoCodeDeleteResponse_invoiceIdMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseInvoiceIdMember1}
         * @param value Value to set for the promoCodeDeleteResponse_invoiceIdMember1 property.
         */
        public void setPromoCodeDeleteResponseInvoiceIdMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseInvoiceIdMember1 value) {
            this.promoCodeDeleteResponseInvoiceIdMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodeDeleteResponsePromoCodeMember1}, {@link PromoCodeDeleteResponsePromoCodeMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponsePromoCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponsePromoCodeMember1}
         */
        private PromoCodeDeleteResponsePromoCodeMember1 promoCodeDeleteResponsePromoCodeMember1;
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponsePromoCodeMember2}
         */
        private PromoCodeDeleteResponsePromoCodeMember2 promoCodeDeleteResponsePromoCodeMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponsePromoCode}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponsePromoCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponsePromoCode result = new PromoCodeDeleteResponsePromoCode();
            result.setPromoCodeDeleteResponsePromoCodeMember1(new PromoCodeDeleteResponsePromoCodeMember1());
            result.setPromoCodeDeleteResponsePromoCodeMember2(new PromoCodeDeleteResponsePromoCodeMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponsePromoCodeMember1() != null || this.getPromoCodeDeleteResponsePromoCodeMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponsePromoCodeMember1(), this.getPromoCodeDeleteResponsePromoCodeMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_promoCodeMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponsePromoCodeMember1}
         * @return a {@link PromoCodeDeleteResponsePromoCodeMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponsePromoCodeMember1 getPromoCodeDeleteResponsePromoCodeMember1() {
            return this.promoCodeDeleteResponsePromoCodeMember1;
        }
        /**
         * Gets the promoCodeDeleteResponse_promoCodeMember2 property value. Composed type representation for type {@link PromoCodeDeleteResponsePromoCodeMember2}
         * @return a {@link PromoCodeDeleteResponsePromoCodeMember2}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponsePromoCodeMember2 getPromoCodeDeleteResponsePromoCodeMember2() {
            return this.promoCodeDeleteResponsePromoCodeMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getPromoCodeDeleteResponsePromoCodeMember1(), this.getPromoCodeDeleteResponsePromoCodeMember2());
        }
        /**
         * Sets the promoCodeDeleteResponse_promoCodeMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponsePromoCodeMember1}
         * @param value Value to set for the promoCodeDeleteResponse_promoCodeMember1 property.
         */
        public void setPromoCodeDeleteResponsePromoCodeMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponsePromoCodeMember1 value) {
            this.promoCodeDeleteResponsePromoCodeMember1 = value;
        }
        /**
         * Sets the promoCodeDeleteResponse_promoCodeMember2 property value. Composed type representation for type {@link PromoCodeDeleteResponsePromoCodeMember2}
         * @param value Value to set for the promoCodeDeleteResponse_promoCodeMember2 property.
         */
        public void setPromoCodeDeleteResponsePromoCodeMember2(@jakarta.annotation.Nullable final PromoCodeDeleteResponsePromoCodeMember2 value) {
            this.promoCodeDeleteResponsePromoCodeMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodeDeleteResponseQuoteMember1}, {@link PromoCodeDeleteResponseQuoteMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseQuote implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1}
         */
        private PromoCodeDeleteResponseQuoteMember1 promoCodeDeleteResponseQuoteMember1;
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember2}
         */
        private PromoCodeDeleteResponseQuoteMember2 promoCodeDeleteResponseQuoteMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseQuote}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseQuote createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseQuote result = new PromoCodeDeleteResponseQuote();
            result.setPromoCodeDeleteResponseQuoteMember1(new PromoCodeDeleteResponseQuoteMember1());
            result.setPromoCodeDeleteResponseQuoteMember2(new PromoCodeDeleteResponseQuoteMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseQuoteMember1() != null || this.getPromoCodeDeleteResponseQuoteMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseQuoteMember1(), this.getPromoCodeDeleteResponseQuoteMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1}
         * @return a {@link PromoCodeDeleteResponseQuoteMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember1 getPromoCodeDeleteResponseQuoteMember1() {
            return this.promoCodeDeleteResponseQuoteMember1;
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember2 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember2}
         * @return a {@link PromoCodeDeleteResponseQuoteMember2}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember2 getPromoCodeDeleteResponseQuoteMember2() {
            return this.promoCodeDeleteResponseQuoteMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getPromoCodeDeleteResponseQuoteMember1(), this.getPromoCodeDeleteResponseQuoteMember2());
        }
        /**
         * Sets the promoCodeDeleteResponse_quoteMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember1 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1 value) {
            this.promoCodeDeleteResponseQuoteMember1 = value;
        }
        /**
         * Sets the promoCodeDeleteResponse_quoteMember2 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember2}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember2 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember2(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember2 value) {
            this.promoCodeDeleteResponseQuoteMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodeDeleteResponseTerrainTypeIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseTerrainTypeId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseTerrainTypeIdMember1}
         */
        private PromoCodeDeleteResponseTerrainTypeIdMember1 promoCodeDeleteResponseTerrainTypeIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseTerrainTypeId}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseTerrainTypeId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseTerrainTypeId result = new PromoCodeDeleteResponseTerrainTypeId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodeDeleteResponseTerrainTypeIdMember1(new PromoCodeDeleteResponseTerrainTypeIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseTerrainTypeIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseTerrainTypeIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_terrainTypeIdMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseTerrainTypeIdMember1}
         * @return a {@link PromoCodeDeleteResponseTerrainTypeIdMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseTerrainTypeIdMember1 getPromoCodeDeleteResponseTerrainTypeIdMember1() {
            return this.promoCodeDeleteResponseTerrainTypeIdMember1;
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
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseTerrainTypeIdMember1());
            }
        }
        /**
         * Sets the promoCodeDeleteResponse_terrainTypeIdMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseTerrainTypeIdMember1}
         * @param value Value to set for the promoCodeDeleteResponse_terrainTypeIdMember1 property.
         */
        public void setPromoCodeDeleteResponseTerrainTypeIdMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseTerrainTypeIdMember1 value) {
            this.promoCodeDeleteResponseTerrainTypeIdMember1 = value;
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
