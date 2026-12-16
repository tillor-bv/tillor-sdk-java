package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.quote;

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
public class QuoteGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * The accommodationName property
     */
    private QuoteGetResponseAccommodationName accommodationName;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The billing property
     */
    private QuoteGetResponseBilling billing;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The invoiceDisplayId property
     */
    private QuoteGetResponseInvoiceDisplayId invoiceDisplayId;
    /**
     * The invoiceId property
     */
    private QuoteGetResponseInvoiceId invoiceId;
    /**
     * The promoCode property
     */
    private QuoteGetResponsePromoCode promoCode;
    /**
     * The quote property
     */
    private QuoteGetResponseQuote quote;
    /**
     * The reservationId property
     */
    private String reservationId;
    /**
     * The terrainTypeId property
     */
    private QuoteGetResponseTerrainTypeId terrainTypeId;
    /**
     * Instantiates a new {@link QuoteGetResponse} and sets the default values.
     */
    public QuoteGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link QuoteGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static QuoteGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new QuoteGetResponse();
    }
    /**
     * Gets the accommodationName property value. The accommodationName property
     * @return a {@link QuoteGetResponseAccommodationName}
     */
    @jakarta.annotation.Nullable
    public QuoteGetResponseAccommodationName getAccommodationName() {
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
     * @return a {@link QuoteGetResponseBilling}
     */
    @jakarta.annotation.Nullable
    public QuoteGetResponseBilling getBilling() {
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
        deserializerMap.put("accommodationName", (n) -> { this.setAccommodationName(n.getObjectValue(QuoteGetResponseAccommodationName::createFromDiscriminatorValue)); });
        deserializerMap.put("billing", (n) -> { this.setBilling(n.getObjectValue(QuoteGetResponseBilling::createFromDiscriminatorValue)); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("invoiceDisplayId", (n) -> { this.setInvoiceDisplayId(n.getObjectValue(QuoteGetResponseInvoiceDisplayId::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceId", (n) -> { this.setInvoiceId(n.getObjectValue(QuoteGetResponseInvoiceId::createFromDiscriminatorValue)); });
        deserializerMap.put("promoCode", (n) -> { this.setPromoCode(n.getObjectValue(QuoteGetResponsePromoCode::createFromDiscriminatorValue)); });
        deserializerMap.put("quote", (n) -> { this.setQuote(n.getObjectValue(QuoteGetResponseQuote::createFromDiscriminatorValue)); });
        deserializerMap.put("reservationId", (n) -> { this.setReservationId(n.getStringValue()); });
        deserializerMap.put("terrainTypeId", (n) -> { this.setTerrainTypeId(n.getObjectValue(QuoteGetResponseTerrainTypeId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceDisplayId property value. The invoiceDisplayId property
     * @return a {@link QuoteGetResponseInvoiceDisplayId}
     */
    @jakarta.annotation.Nullable
    public QuoteGetResponseInvoiceDisplayId getInvoiceDisplayId() {
        return this.invoiceDisplayId;
    }
    /**
     * Gets the invoiceId property value. The invoiceId property
     * @return a {@link QuoteGetResponseInvoiceId}
     */
    @jakarta.annotation.Nullable
    public QuoteGetResponseInvoiceId getInvoiceId() {
        return this.invoiceId;
    }
    /**
     * Gets the promoCode property value. The promoCode property
     * @return a {@link QuoteGetResponsePromoCode}
     */
    @jakarta.annotation.Nullable
    public QuoteGetResponsePromoCode getPromoCode() {
        return this.promoCode;
    }
    /**
     * Gets the quote property value. The quote property
     * @return a {@link QuoteGetResponseQuote}
     */
    @jakarta.annotation.Nullable
    public QuoteGetResponseQuote getQuote() {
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
     * @return a {@link QuoteGetResponseTerrainTypeId}
     */
    @jakarta.annotation.Nullable
    public QuoteGetResponseTerrainTypeId getTerrainTypeId() {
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
    public void setAccommodationName(@jakarta.annotation.Nullable final QuoteGetResponseAccommodationName value) {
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
    public void setBilling(@jakarta.annotation.Nullable final QuoteGetResponseBilling value) {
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
    public void setInvoiceDisplayId(@jakarta.annotation.Nullable final QuoteGetResponseInvoiceDisplayId value) {
        this.invoiceDisplayId = value;
    }
    /**
     * Sets the invoiceId property value. The invoiceId property
     * @param value Value to set for the invoiceId property.
     */
    public void setInvoiceId(@jakarta.annotation.Nullable final QuoteGetResponseInvoiceId value) {
        this.invoiceId = value;
    }
    /**
     * Sets the promoCode property value. The promoCode property
     * @param value Value to set for the promoCode property.
     */
    public void setPromoCode(@jakarta.annotation.Nullable final QuoteGetResponsePromoCode value) {
        this.promoCode = value;
    }
    /**
     * Sets the quote property value. The quote property
     * @param value Value to set for the quote property.
     */
    public void setQuote(@jakarta.annotation.Nullable final QuoteGetResponseQuote value) {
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
    public void setTerrainTypeId(@jakarta.annotation.Nullable final QuoteGetResponseTerrainTypeId value) {
        this.terrainTypeId = value;
    }
    /**
     * Composed type wrapper for classes {@link QuoteGetResponseAccommodationNameMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class QuoteGetResponseAccommodationName implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link QuoteGetResponseAccommodationNameMember1}
         */
        private QuoteGetResponseAccommodationNameMember1 quoteGetResponseAccommodationNameMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link QuoteGetResponseAccommodationName}
         */
        @jakarta.annotation.Nonnull
        public static QuoteGetResponseAccommodationName createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final QuoteGetResponseAccommodationName result = new QuoteGetResponseAccommodationName();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setQuoteGetResponseAccommodationNameMember1(new QuoteGetResponseAccommodationNameMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getQuoteGetResponseAccommodationNameMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getQuoteGetResponseAccommodationNameMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the quoteGetResponse_accommodationNameMember1 property value. Composed type representation for type {@link QuoteGetResponseAccommodationNameMember1}
         * @return a {@link QuoteGetResponseAccommodationNameMember1}
         */
        @jakarta.annotation.Nullable
        public QuoteGetResponseAccommodationNameMember1 getQuoteGetResponseAccommodationNameMember1() {
            return this.quoteGetResponseAccommodationNameMember1;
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
                writer.writeObjectValue(null, this.getQuoteGetResponseAccommodationNameMember1());
            }
        }
        /**
         * Sets the quoteGetResponse_accommodationNameMember1 property value. Composed type representation for type {@link QuoteGetResponseAccommodationNameMember1}
         * @param value Value to set for the quoteGetResponse_accommodationNameMember1 property.
         */
        public void setQuoteGetResponseAccommodationNameMember1(@jakarta.annotation.Nullable final QuoteGetResponseAccommodationNameMember1 value) {
            this.quoteGetResponseAccommodationNameMember1 = value;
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
     * Composed type wrapper for classes {@link QuoteGetResponseBillingMember1}, {@link QuoteGetResponseBillingMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class QuoteGetResponseBilling implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link QuoteGetResponseBillingMember1}
         */
        private QuoteGetResponseBillingMember1 quoteGetResponseBillingMember1;
        /**
         * Composed type representation for type {@link QuoteGetResponseBillingMember2}
         */
        private QuoteGetResponseBillingMember2 quoteGetResponseBillingMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link QuoteGetResponseBilling}
         */
        @jakarta.annotation.Nonnull
        public static QuoteGetResponseBilling createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final QuoteGetResponseBilling result = new QuoteGetResponseBilling();
            result.setQuoteGetResponseBillingMember1(new QuoteGetResponseBillingMember1());
            result.setQuoteGetResponseBillingMember2(new QuoteGetResponseBillingMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getQuoteGetResponseBillingMember1() != null || this.getQuoteGetResponseBillingMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getQuoteGetResponseBillingMember1(), this.getQuoteGetResponseBillingMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the quoteGetResponse_billingMember1 property value. Composed type representation for type {@link QuoteGetResponseBillingMember1}
         * @return a {@link QuoteGetResponseBillingMember1}
         */
        @jakarta.annotation.Nullable
        public QuoteGetResponseBillingMember1 getQuoteGetResponseBillingMember1() {
            return this.quoteGetResponseBillingMember1;
        }
        /**
         * Gets the quoteGetResponse_billingMember2 property value. Composed type representation for type {@link QuoteGetResponseBillingMember2}
         * @return a {@link QuoteGetResponseBillingMember2}
         */
        @jakarta.annotation.Nullable
        public QuoteGetResponseBillingMember2 getQuoteGetResponseBillingMember2() {
            return this.quoteGetResponseBillingMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getQuoteGetResponseBillingMember1(), this.getQuoteGetResponseBillingMember2());
        }
        /**
         * Sets the quoteGetResponse_billingMember1 property value. Composed type representation for type {@link QuoteGetResponseBillingMember1}
         * @param value Value to set for the quoteGetResponse_billingMember1 property.
         */
        public void setQuoteGetResponseBillingMember1(@jakarta.annotation.Nullable final QuoteGetResponseBillingMember1 value) {
            this.quoteGetResponseBillingMember1 = value;
        }
        /**
         * Sets the quoteGetResponse_billingMember2 property value. Composed type representation for type {@link QuoteGetResponseBillingMember2}
         * @param value Value to set for the quoteGetResponse_billingMember2 property.
         */
        public void setQuoteGetResponseBillingMember2(@jakarta.annotation.Nullable final QuoteGetResponseBillingMember2 value) {
            this.quoteGetResponseBillingMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link QuoteGetResponseInvoiceDisplayIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class QuoteGetResponseInvoiceDisplayId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link QuoteGetResponseInvoiceDisplayIdMember1}
         */
        private QuoteGetResponseInvoiceDisplayIdMember1 quoteGetResponseInvoiceDisplayIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link QuoteGetResponseInvoiceDisplayId}
         */
        @jakarta.annotation.Nonnull
        public static QuoteGetResponseInvoiceDisplayId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final QuoteGetResponseInvoiceDisplayId result = new QuoteGetResponseInvoiceDisplayId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setQuoteGetResponseInvoiceDisplayIdMember1(new QuoteGetResponseInvoiceDisplayIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getQuoteGetResponseInvoiceDisplayIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getQuoteGetResponseInvoiceDisplayIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the quoteGetResponse_invoiceDisplayIdMember1 property value. Composed type representation for type {@link QuoteGetResponseInvoiceDisplayIdMember1}
         * @return a {@link QuoteGetResponseInvoiceDisplayIdMember1}
         */
        @jakarta.annotation.Nullable
        public QuoteGetResponseInvoiceDisplayIdMember1 getQuoteGetResponseInvoiceDisplayIdMember1() {
            return this.quoteGetResponseInvoiceDisplayIdMember1;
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
                writer.writeObjectValue(null, this.getQuoteGetResponseInvoiceDisplayIdMember1());
            }
        }
        /**
         * Sets the quoteGetResponse_invoiceDisplayIdMember1 property value. Composed type representation for type {@link QuoteGetResponseInvoiceDisplayIdMember1}
         * @param value Value to set for the quoteGetResponse_invoiceDisplayIdMember1 property.
         */
        public void setQuoteGetResponseInvoiceDisplayIdMember1(@jakarta.annotation.Nullable final QuoteGetResponseInvoiceDisplayIdMember1 value) {
            this.quoteGetResponseInvoiceDisplayIdMember1 = value;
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
     * Composed type wrapper for classes {@link QuoteGetResponseInvoiceIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class QuoteGetResponseInvoiceId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link QuoteGetResponseInvoiceIdMember1}
         */
        private QuoteGetResponseInvoiceIdMember1 quoteGetResponseInvoiceIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link QuoteGetResponseInvoiceId}
         */
        @jakarta.annotation.Nonnull
        public static QuoteGetResponseInvoiceId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final QuoteGetResponseInvoiceId result = new QuoteGetResponseInvoiceId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setQuoteGetResponseInvoiceIdMember1(new QuoteGetResponseInvoiceIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getQuoteGetResponseInvoiceIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getQuoteGetResponseInvoiceIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the quoteGetResponse_invoiceIdMember1 property value. Composed type representation for type {@link QuoteGetResponseInvoiceIdMember1}
         * @return a {@link QuoteGetResponseInvoiceIdMember1}
         */
        @jakarta.annotation.Nullable
        public QuoteGetResponseInvoiceIdMember1 getQuoteGetResponseInvoiceIdMember1() {
            return this.quoteGetResponseInvoiceIdMember1;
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
                writer.writeObjectValue(null, this.getQuoteGetResponseInvoiceIdMember1());
            }
        }
        /**
         * Sets the quoteGetResponse_invoiceIdMember1 property value. Composed type representation for type {@link QuoteGetResponseInvoiceIdMember1}
         * @param value Value to set for the quoteGetResponse_invoiceIdMember1 property.
         */
        public void setQuoteGetResponseInvoiceIdMember1(@jakarta.annotation.Nullable final QuoteGetResponseInvoiceIdMember1 value) {
            this.quoteGetResponseInvoiceIdMember1 = value;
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
     * Composed type wrapper for classes {@link QuoteGetResponsePromoCodeMember1}, {@link QuoteGetResponsePromoCodeMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class QuoteGetResponsePromoCode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link QuoteGetResponsePromoCodeMember1}
         */
        private QuoteGetResponsePromoCodeMember1 quoteGetResponsePromoCodeMember1;
        /**
         * Composed type representation for type {@link QuoteGetResponsePromoCodeMember2}
         */
        private QuoteGetResponsePromoCodeMember2 quoteGetResponsePromoCodeMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link QuoteGetResponsePromoCode}
         */
        @jakarta.annotation.Nonnull
        public static QuoteGetResponsePromoCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final QuoteGetResponsePromoCode result = new QuoteGetResponsePromoCode();
            result.setQuoteGetResponsePromoCodeMember1(new QuoteGetResponsePromoCodeMember1());
            result.setQuoteGetResponsePromoCodeMember2(new QuoteGetResponsePromoCodeMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getQuoteGetResponsePromoCodeMember1() != null || this.getQuoteGetResponsePromoCodeMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getQuoteGetResponsePromoCodeMember1(), this.getQuoteGetResponsePromoCodeMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the quoteGetResponse_promoCodeMember1 property value. Composed type representation for type {@link QuoteGetResponsePromoCodeMember1}
         * @return a {@link QuoteGetResponsePromoCodeMember1}
         */
        @jakarta.annotation.Nullable
        public QuoteGetResponsePromoCodeMember1 getQuoteGetResponsePromoCodeMember1() {
            return this.quoteGetResponsePromoCodeMember1;
        }
        /**
         * Gets the quoteGetResponse_promoCodeMember2 property value. Composed type representation for type {@link QuoteGetResponsePromoCodeMember2}
         * @return a {@link QuoteGetResponsePromoCodeMember2}
         */
        @jakarta.annotation.Nullable
        public QuoteGetResponsePromoCodeMember2 getQuoteGetResponsePromoCodeMember2() {
            return this.quoteGetResponsePromoCodeMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getQuoteGetResponsePromoCodeMember1(), this.getQuoteGetResponsePromoCodeMember2());
        }
        /**
         * Sets the quoteGetResponse_promoCodeMember1 property value. Composed type representation for type {@link QuoteGetResponsePromoCodeMember1}
         * @param value Value to set for the quoteGetResponse_promoCodeMember1 property.
         */
        public void setQuoteGetResponsePromoCodeMember1(@jakarta.annotation.Nullable final QuoteGetResponsePromoCodeMember1 value) {
            this.quoteGetResponsePromoCodeMember1 = value;
        }
        /**
         * Sets the quoteGetResponse_promoCodeMember2 property value. Composed type representation for type {@link QuoteGetResponsePromoCodeMember2}
         * @param value Value to set for the quoteGetResponse_promoCodeMember2 property.
         */
        public void setQuoteGetResponsePromoCodeMember2(@jakarta.annotation.Nullable final QuoteGetResponsePromoCodeMember2 value) {
            this.quoteGetResponsePromoCodeMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link QuoteGetResponseQuoteMember1}, {@link QuoteGetResponseQuoteMember2}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class QuoteGetResponseQuote implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link QuoteGetResponseQuoteMember1}
         */
        private QuoteGetResponseQuoteMember1 quoteGetResponseQuoteMember1;
        /**
         * Composed type representation for type {@link QuoteGetResponseQuoteMember2}
         */
        private QuoteGetResponseQuoteMember2 quoteGetResponseQuoteMember2;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link QuoteGetResponseQuote}
         */
        @jakarta.annotation.Nonnull
        public static QuoteGetResponseQuote createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final QuoteGetResponseQuote result = new QuoteGetResponseQuote();
            result.setQuoteGetResponseQuoteMember1(new QuoteGetResponseQuoteMember1());
            result.setQuoteGetResponseQuoteMember2(new QuoteGetResponseQuoteMember2());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getQuoteGetResponseQuoteMember1() != null || this.getQuoteGetResponseQuoteMember2() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getQuoteGetResponseQuoteMember1(), this.getQuoteGetResponseQuoteMember2());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the quoteGetResponse_quoteMember1 property value. Composed type representation for type {@link QuoteGetResponseQuoteMember1}
         * @return a {@link QuoteGetResponseQuoteMember1}
         */
        @jakarta.annotation.Nullable
        public QuoteGetResponseQuoteMember1 getQuoteGetResponseQuoteMember1() {
            return this.quoteGetResponseQuoteMember1;
        }
        /**
         * Gets the quoteGetResponse_quoteMember2 property value. Composed type representation for type {@link QuoteGetResponseQuoteMember2}
         * @return a {@link QuoteGetResponseQuoteMember2}
         */
        @jakarta.annotation.Nullable
        public QuoteGetResponseQuoteMember2 getQuoteGetResponseQuoteMember2() {
            return this.quoteGetResponseQuoteMember2;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getQuoteGetResponseQuoteMember1(), this.getQuoteGetResponseQuoteMember2());
        }
        /**
         * Sets the quoteGetResponse_quoteMember1 property value. Composed type representation for type {@link QuoteGetResponseQuoteMember1}
         * @param value Value to set for the quoteGetResponse_quoteMember1 property.
         */
        public void setQuoteGetResponseQuoteMember1(@jakarta.annotation.Nullable final QuoteGetResponseQuoteMember1 value) {
            this.quoteGetResponseQuoteMember1 = value;
        }
        /**
         * Sets the quoteGetResponse_quoteMember2 property value. Composed type representation for type {@link QuoteGetResponseQuoteMember2}
         * @param value Value to set for the quoteGetResponse_quoteMember2 property.
         */
        public void setQuoteGetResponseQuoteMember2(@jakarta.annotation.Nullable final QuoteGetResponseQuoteMember2 value) {
            this.quoteGetResponseQuoteMember2 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link QuoteGetResponseTerrainTypeIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class QuoteGetResponseTerrainTypeId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link QuoteGetResponseTerrainTypeIdMember1}
         */
        private QuoteGetResponseTerrainTypeIdMember1 quoteGetResponseTerrainTypeIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link QuoteGetResponseTerrainTypeId}
         */
        @jakarta.annotation.Nonnull
        public static QuoteGetResponseTerrainTypeId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final QuoteGetResponseTerrainTypeId result = new QuoteGetResponseTerrainTypeId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setQuoteGetResponseTerrainTypeIdMember1(new QuoteGetResponseTerrainTypeIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getQuoteGetResponseTerrainTypeIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getQuoteGetResponseTerrainTypeIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the quoteGetResponse_terrainTypeIdMember1 property value. Composed type representation for type {@link QuoteGetResponseTerrainTypeIdMember1}
         * @return a {@link QuoteGetResponseTerrainTypeIdMember1}
         */
        @jakarta.annotation.Nullable
        public QuoteGetResponseTerrainTypeIdMember1 getQuoteGetResponseTerrainTypeIdMember1() {
            return this.quoteGetResponseTerrainTypeIdMember1;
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
                writer.writeObjectValue(null, this.getQuoteGetResponseTerrainTypeIdMember1());
            }
        }
        /**
         * Sets the quoteGetResponse_terrainTypeIdMember1 property value. Composed type representation for type {@link QuoteGetResponseTerrainTypeIdMember1}
         * @param value Value to set for the quoteGetResponse_terrainTypeIdMember1 property.
         */
        public void setQuoteGetResponseTerrainTypeIdMember1(@jakarta.annotation.Nullable final QuoteGetResponseTerrainTypeIdMember1 value) {
            this.quoteGetResponseTerrainTypeIdMember1 = value;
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
