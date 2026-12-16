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
public class PromoCodePostResponse implements AdditionalDataHolder, Parsable {
    /**
     * The accommodationName property
     */
    private PromoCodePostResponseAccommodationName accommodationName;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The billing property
     */
    private PromoCodePostResponseBilling billing;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The invoiceDisplayId property
     */
    private PromoCodePostResponseInvoiceDisplayId invoiceDisplayId;
    /**
     * The invoiceId property
     */
    private PromoCodePostResponseInvoiceId invoiceId;
    /**
     * The promoCode property
     */
    private PromoCodePostResponsePromoCode promoCode;
    /**
     * The quote property
     */
    private PromoCodePostResponseQuote quote;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The terrainTypeId property
     */
    private PromoCodePostResponseTerrainTypeId terrainTypeId;
    /**
     * Instantiates a new {@link PromoCodePostResponse} and sets the default values.
     */
    public PromoCodePostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodePostResponse}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodePostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodePostResponse();
    }
    /**
     * Gets the accommodationName property value. The accommodationName property
     * @return a {@link PromoCodePostResponseAccommodationName}
     */
    @jakarta.annotation.Nullable
    public PromoCodePostResponseAccommodationName getAccommodationName() {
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
     * @return a {@link PromoCodePostResponseBilling}
     */
    @jakarta.annotation.Nullable
    public PromoCodePostResponseBilling getBilling() {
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
        deserializerMap.put("accommodationName", (n) -> { this.setAccommodationName(n.getObjectValue(PromoCodePostResponseAccommodationName::createFromDiscriminatorValue)); });
        deserializerMap.put("billing", (n) -> { this.setBilling(n.getObjectValue(PromoCodePostResponseBilling::createFromDiscriminatorValue)); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("invoiceDisplayId", (n) -> { this.setInvoiceDisplayId(n.getObjectValue(PromoCodePostResponseInvoiceDisplayId::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getObjectValue(PromoCodePostResponseInvoiceId::createFromDiscriminatorValue)); });
        deserializerMap.put("promoCode", (n) -> { this.setPromoCode(n.getObjectValue(PromoCodePostResponsePromoCode::createFromDiscriminatorValue)); });
        deserializerMap.put("quote", (n) -> { this.setQuote(n.getObjectValue(PromoCodePostResponseQuote::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getObjectValue(PromoCodePostResponseTerrainTypeId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceDisplayId property value. The invoiceDisplayId property
     * @return a {@link PromoCodePostResponseInvoiceDisplayId}
     */
    @jakarta.annotation.Nullable
    public PromoCodePostResponseInvoiceDisplayId getInvoiceDisplayId() {
        return this.invoiceDisplayId;
    }
    /**
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link PromoCodePostResponseInvoiceId}
     */
    @jakarta.annotation.Nullable
    public PromoCodePostResponseInvoiceId getInvoiceId() {
        return this.invoiceId;
    }
    /**
     * Gets the promoCode property value. The promoCode property
     * @return a {@link PromoCodePostResponsePromoCode}
     */
    @jakarta.annotation.Nullable
    public PromoCodePostResponsePromoCode getPromoCode() {
        return this.promoCode;
    }
    /**
     * Gets the quote property value. The quote property
     * @return a {@link PromoCodePostResponseQuote}
     */
    @jakarta.annotation.Nullable
    public PromoCodePostResponseQuote getQuote() {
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
     * @return a {@link PromoCodePostResponseTerrainTypeId}
     */
    @jakarta.annotation.Nullable
    public PromoCodePostResponseTerrainTypeId getTerrainTypeId() {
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
    public void setAccommodationName(@jakarta.annotation.Nullable final PromoCodePostResponseAccommodationName value) {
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
    public void setBilling(@jakarta.annotation.Nullable final PromoCodePostResponseBilling value) {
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
    public void setInvoiceDisplayId(@jakarta.annotation.Nullable final PromoCodePostResponseInvoiceDisplayId value) {
        this.invoiceDisplayId = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final PromoCodePostResponseInvoiceId value) {
        this.invoiceId = value;
    }
    /**
     * Sets the promoCode property value. The promoCode property
     * @param value Value to set for the promoCode property.
     */
    public void setPromoCode(@jakarta.annotation.Nullable final PromoCodePostResponsePromoCode value) {
        this.promoCode = value;
    }
    /**
     * Sets the quote property value. The quote property
     * @param value Value to set for the quote property.
     */
    public void setQuote(@jakarta.annotation.Nullable final PromoCodePostResponseQuote value) {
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
    public void setTerrainTypeId(@jakarta.annotation.Nullable final PromoCodePostResponseTerrainTypeId value) {
        this.terrainTypeId = value;
    }
    /**
     * Composed type wrapper for classes {@link PromoCodePostResponseAccommodationNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodePostResponseAccommodationName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodePostResponseAccommodationNameMember1}
         */
        private PromoCodePostResponseAccommodationNameMember1 promoCodePostResponseAccommodationNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodePostResponseAccommodationName}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodePostResponseAccommodationName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodePostResponseAccommodationName result = new PromoCodePostResponseAccommodationName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodePostResponseAccommodationNameMember1(new PromoCodePostResponseAccommodationNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodePostResponseAccommodationNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodePostResponseAccommodationNameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodePostResponse_accommodationNameMember1 property value. Composed type representation for type {@link PromoCodePostResponseAccommodationNameMember1}
         * @return a {@link PromoCodePostResponseAccommodationNameMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponseAccommodationNameMember1 getPromoCodePostResponseAccommodationNameMember1() {
            return this.promoCodePostResponseAccommodationNameMember1;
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
                writer.writeObjectValue(null, this.getPromoCodePostResponseAccommodationNameMember1());
            }
        }
        /**
         * Sets the promoCodePostResponse_accommodationNameMember1 property value. Composed type representation for type {@link PromoCodePostResponseAccommodationNameMember1}
         * @param value Value to set for the promoCodePostResponse_accommodationNameMember1 property.
         */
        public void setPromoCodePostResponseAccommodationNameMember1(@jakarta.annotation.Nullable final PromoCodePostResponseAccommodationNameMember1 value) {
            this.promoCodePostResponseAccommodationNameMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodePostResponseBillingMember1}, {@link PromoCodePostResponseBillingMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodePostResponseBilling implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodePostResponseBillingMember1}
         */
        private PromoCodePostResponseBillingMember1 promoCodePostResponseBillingMember1;
        /**
         * Composed type representation for type {@link PromoCodePostResponseBillingMember2}
         */
        private PromoCodePostResponseBillingMember2 promoCodePostResponseBillingMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodePostResponseBilling}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodePostResponseBilling createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodePostResponseBilling result = new PromoCodePostResponseBilling();
            result.setPromoCodePostResponseBillingMember1(new PromoCodePostResponseBillingMember1());
            result.setPromoCodePostResponseBillingMember2(new PromoCodePostResponseBillingMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodePostResponseBillingMember1() != null || this.getPromoCodePostResponseBillingMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodePostResponseBillingMember1(), this.getPromoCodePostResponseBillingMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodePostResponse_billingMember1 property value. Composed type representation for type {@link PromoCodePostResponseBillingMember1}
         * @return a {@link PromoCodePostResponseBillingMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponseBillingMember1 getPromoCodePostResponseBillingMember1() {
            return this.promoCodePostResponseBillingMember1;
        }
        /**
         * Gets the promoCodePostResponse_billingMember2 property value. Composed type representation for type {@link PromoCodePostResponseBillingMember2}
         * @return a {@link PromoCodePostResponseBillingMember2}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponseBillingMember2 getPromoCodePostResponseBillingMember2() {
            return this.promoCodePostResponseBillingMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getPromoCodePostResponseBillingMember1(), this.getPromoCodePostResponseBillingMember2());
        }
        /**
         * Sets the promoCodePostResponse_billingMember1 property value. Composed type representation for type {@link PromoCodePostResponseBillingMember1}
         * @param value Value to set for the promoCodePostResponse_billingMember1 property.
         */
        public void setPromoCodePostResponseBillingMember1(@jakarta.annotation.Nullable final PromoCodePostResponseBillingMember1 value) {
            this.promoCodePostResponseBillingMember1 = value;
        }
        /**
         * Sets the promoCodePostResponse_billingMember2 property value. Composed type representation for type {@link PromoCodePostResponseBillingMember2}
         * @param value Value to set for the promoCodePostResponse_billingMember2 property.
         */
        public void setPromoCodePostResponseBillingMember2(@jakarta.annotation.Nullable final PromoCodePostResponseBillingMember2 value) {
            this.promoCodePostResponseBillingMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodePostResponseInvoiceDisplayIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodePostResponseInvoiceDisplayId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodePostResponseInvoiceDisplayIdMember1}
         */
        private PromoCodePostResponseInvoiceDisplayIdMember1 promoCodePostResponseInvoiceDisplayIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodePostResponseInvoiceDisplayId}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodePostResponseInvoiceDisplayId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodePostResponseInvoiceDisplayId result = new PromoCodePostResponseInvoiceDisplayId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodePostResponseInvoiceDisplayIdMember1(new PromoCodePostResponseInvoiceDisplayIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodePostResponseInvoiceDisplayIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodePostResponseInvoiceDisplayIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodePostResponse_invoiceDisplayIdMember1 property value. Composed type representation for type {@link PromoCodePostResponseInvoiceDisplayIdMember1}
         * @return a {@link PromoCodePostResponseInvoiceDisplayIdMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponseInvoiceDisplayIdMember1 getPromoCodePostResponseInvoiceDisplayIdMember1() {
            return this.promoCodePostResponseInvoiceDisplayIdMember1;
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
                writer.writeObjectValue(null, this.getPromoCodePostResponseInvoiceDisplayIdMember1());
            }
        }
        /**
         * Sets the promoCodePostResponse_invoiceDisplayIdMember1 property value. Composed type representation for type {@link PromoCodePostResponseInvoiceDisplayIdMember1}
         * @param value Value to set for the promoCodePostResponse_invoiceDisplayIdMember1 property.
         */
        public void setPromoCodePostResponseInvoiceDisplayIdMember1(@jakarta.annotation.Nullable final PromoCodePostResponseInvoiceDisplayIdMember1 value) {
            this.promoCodePostResponseInvoiceDisplayIdMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodePostResponseInvoiceIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodePostResponseInvoiceId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodePostResponseInvoiceIdMember1}
         */
        private PromoCodePostResponseInvoiceIdMember1 promoCodePostResponseInvoiceIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodePostResponseInvoiceId}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodePostResponseInvoiceId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodePostResponseInvoiceId result = new PromoCodePostResponseInvoiceId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodePostResponseInvoiceIdMember1(new PromoCodePostResponseInvoiceIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodePostResponseInvoiceIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodePostResponseInvoiceIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodePostResponse_invoiceIdMember1 property value. Composed type representation for type {@link PromoCodePostResponseInvoiceIdMember1}
         * @return a {@link PromoCodePostResponseInvoiceIdMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponseInvoiceIdMember1 getPromoCodePostResponseInvoiceIdMember1() {
            return this.promoCodePostResponseInvoiceIdMember1;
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
                writer.writeObjectValue(null, this.getPromoCodePostResponseInvoiceIdMember1());
            }
        }
        /**
         * Sets the promoCodePostResponse_invoiceIdMember1 property value. Composed type representation for type {@link PromoCodePostResponseInvoiceIdMember1}
         * @param value Value to set for the promoCodePostResponse_invoiceIdMember1 property.
         */
        public void setPromoCodePostResponseInvoiceIdMember1(@jakarta.annotation.Nullable final PromoCodePostResponseInvoiceIdMember1 value) {
            this.promoCodePostResponseInvoiceIdMember1 = value;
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
     * Composed type wrapper for classes {@link PromoCodePostResponsePromoCodeMember1}, {@link PromoCodePostResponsePromoCodeMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodePostResponsePromoCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodePostResponsePromoCodeMember1}
         */
        private PromoCodePostResponsePromoCodeMember1 promoCodePostResponsePromoCodeMember1;
        /**
         * Composed type representation for type {@link PromoCodePostResponsePromoCodeMember2}
         */
        private PromoCodePostResponsePromoCodeMember2 promoCodePostResponsePromoCodeMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodePostResponsePromoCode}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodePostResponsePromoCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodePostResponsePromoCode result = new PromoCodePostResponsePromoCode();
            result.setPromoCodePostResponsePromoCodeMember1(new PromoCodePostResponsePromoCodeMember1());
            result.setPromoCodePostResponsePromoCodeMember2(new PromoCodePostResponsePromoCodeMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodePostResponsePromoCodeMember1() != null || this.getPromoCodePostResponsePromoCodeMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodePostResponsePromoCodeMember1(), this.getPromoCodePostResponsePromoCodeMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodePostResponse_promoCodeMember1 property value. Composed type representation for type {@link PromoCodePostResponsePromoCodeMember1}
         * @return a {@link PromoCodePostResponsePromoCodeMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponsePromoCodeMember1 getPromoCodePostResponsePromoCodeMember1() {
            return this.promoCodePostResponsePromoCodeMember1;
        }
        /**
         * Gets the promoCodePostResponse_promoCodeMember2 property value. Composed type representation for type {@link PromoCodePostResponsePromoCodeMember2}
         * @return a {@link PromoCodePostResponsePromoCodeMember2}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponsePromoCodeMember2 getPromoCodePostResponsePromoCodeMember2() {
            return this.promoCodePostResponsePromoCodeMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getPromoCodePostResponsePromoCodeMember1(), this.getPromoCodePostResponsePromoCodeMember2());
        }
        /**
         * Sets the promoCodePostResponse_promoCodeMember1 property value. Composed type representation for type {@link PromoCodePostResponsePromoCodeMember1}
         * @param value Value to set for the promoCodePostResponse_promoCodeMember1 property.
         */
        public void setPromoCodePostResponsePromoCodeMember1(@jakarta.annotation.Nullable final PromoCodePostResponsePromoCodeMember1 value) {
            this.promoCodePostResponsePromoCodeMember1 = value;
        }
        /**
         * Sets the promoCodePostResponse_promoCodeMember2 property value. Composed type representation for type {@link PromoCodePostResponsePromoCodeMember2}
         * @param value Value to set for the promoCodePostResponse_promoCodeMember2 property.
         */
        public void setPromoCodePostResponsePromoCodeMember2(@jakarta.annotation.Nullable final PromoCodePostResponsePromoCodeMember2 value) {
            this.promoCodePostResponsePromoCodeMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodePostResponseQuoteMember1}, {@link PromoCodePostResponseQuoteMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodePostResponseQuote implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodePostResponseQuoteMember1}
         */
        private PromoCodePostResponseQuoteMember1 promoCodePostResponseQuoteMember1;
        /**
         * Composed type representation for type {@link PromoCodePostResponseQuoteMember2}
         */
        private PromoCodePostResponseQuoteMember2 promoCodePostResponseQuoteMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodePostResponseQuote}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodePostResponseQuote createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodePostResponseQuote result = new PromoCodePostResponseQuote();
            result.setPromoCodePostResponseQuoteMember1(new PromoCodePostResponseQuoteMember1());
            result.setPromoCodePostResponseQuoteMember2(new PromoCodePostResponseQuoteMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodePostResponseQuoteMember1() != null || this.getPromoCodePostResponseQuoteMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodePostResponseQuoteMember1(), this.getPromoCodePostResponseQuoteMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodePostResponse_quoteMember1 property value. Composed type representation for type {@link PromoCodePostResponseQuoteMember1}
         * @return a {@link PromoCodePostResponseQuoteMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponseQuoteMember1 getPromoCodePostResponseQuoteMember1() {
            return this.promoCodePostResponseQuoteMember1;
        }
        /**
         * Gets the promoCodePostResponse_quoteMember2 property value. Composed type representation for type {@link PromoCodePostResponseQuoteMember2}
         * @return a {@link PromoCodePostResponseQuoteMember2}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponseQuoteMember2 getPromoCodePostResponseQuoteMember2() {
            return this.promoCodePostResponseQuoteMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getPromoCodePostResponseQuoteMember1(), this.getPromoCodePostResponseQuoteMember2());
        }
        /**
         * Sets the promoCodePostResponse_quoteMember1 property value. Composed type representation for type {@link PromoCodePostResponseQuoteMember1}
         * @param value Value to set for the promoCodePostResponse_quoteMember1 property.
         */
        public void setPromoCodePostResponseQuoteMember1(@jakarta.annotation.Nullable final PromoCodePostResponseQuoteMember1 value) {
            this.promoCodePostResponseQuoteMember1 = value;
        }
        /**
         * Sets the promoCodePostResponse_quoteMember2 property value. Composed type representation for type {@link PromoCodePostResponseQuoteMember2}
         * @param value Value to set for the promoCodePostResponse_quoteMember2 property.
         */
        public void setPromoCodePostResponseQuoteMember2(@jakarta.annotation.Nullable final PromoCodePostResponseQuoteMember2 value) {
            this.promoCodePostResponseQuoteMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodePostResponseTerrainTypeIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodePostResponseTerrainTypeId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodePostResponseTerrainTypeIdMember1}
         */
        private PromoCodePostResponseTerrainTypeIdMember1 promoCodePostResponseTerrainTypeIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodePostResponseTerrainTypeId}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodePostResponseTerrainTypeId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodePostResponseTerrainTypeId result = new PromoCodePostResponseTerrainTypeId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodePostResponseTerrainTypeIdMember1(new PromoCodePostResponseTerrainTypeIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodePostResponseTerrainTypeIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodePostResponseTerrainTypeIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodePostResponse_terrainTypeIdMember1 property value. Composed type representation for type {@link PromoCodePostResponseTerrainTypeIdMember1}
         * @return a {@link PromoCodePostResponseTerrainTypeIdMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponseTerrainTypeIdMember1 getPromoCodePostResponseTerrainTypeIdMember1() {
            return this.promoCodePostResponseTerrainTypeIdMember1;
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
                writer.writeObjectValue(null, this.getPromoCodePostResponseTerrainTypeIdMember1());
            }
        }
        /**
         * Sets the promoCodePostResponse_terrainTypeIdMember1 property value. Composed type representation for type {@link PromoCodePostResponseTerrainTypeIdMember1}
         * @param value Value to set for the promoCodePostResponse_terrainTypeIdMember1 property.
         */
        public void setPromoCodePostResponseTerrainTypeIdMember1(@jakarta.annotation.Nullable final PromoCodePostResponseTerrainTypeIdMember1 value) {
            this.promoCodePostResponseTerrainTypeIdMember1 = value;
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
