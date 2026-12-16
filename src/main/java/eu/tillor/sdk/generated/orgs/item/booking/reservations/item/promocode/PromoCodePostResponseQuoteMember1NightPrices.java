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
public class PromoCodePostResponseQuoteMember1NightPrices implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The date property
     */
    private String date;
    /**
     * The price property
     */
    private PromoCodePostResponseQuoteMember1NightPricesPrice price;
    /**
     * The rateId property
     */
    private PromoCodePostResponseQuoteMember1NightPricesRateId rateId;
    /**
     * Instantiates a new {@link PromoCodePostResponseQuoteMember1NightPrices} and sets the default values.
     */
    public PromoCodePostResponseQuoteMember1NightPrices() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodePostResponseQuoteMember1NightPrices}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodePostResponseQuoteMember1NightPrices createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodePostResponseQuoteMember1NightPrices();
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
     * Gets the date property value. The date property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDate() {
        return this.date;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("date", (n) -> { this.setDate(n.getStringValue()); });
        deserializerMap.put("price", (n) -> { this.setPrice(n.getObjectValue(PromoCodePostResponseQuoteMember1NightPricesPrice::createFromDiscriminatorValue)); });
        deserializerMap.put("rateId", (n) -> { this.setRateId(n.getObjectValue(PromoCodePostResponseQuoteMember1NightPricesRateId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the price property value. The price property
     * @return a {@link PromoCodePostResponseQuoteMember1NightPricesPrice}
     */
    @jakarta.annotation.Nullable
    public PromoCodePostResponseQuoteMember1NightPricesPrice getPrice() {
        return this.price;
    }
    /**
     * Gets the rateId property value. The rateId property
     * @return a {@link PromoCodePostResponseQuoteMember1NightPricesRateId}
     */
    @jakarta.annotation.Nullable
    public PromoCodePostResponseQuoteMember1NightPricesRateId getRateId() {
        return this.rateId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("date", this.getDate());
        writer.writeObjectValue("price", this.getPrice());
        writer.writeObjectValue("rateId", this.getRateId());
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
     * Sets the date property value. The date property
     * @param value Value to set for the date property.
     */
    public void setDate(@jakarta.annotation.Nullable final String value) {
        this.date = value;
    }
    /**
     * Sets the price property value. The price property
     * @param value Value to set for the price property.
     */
    public void setPrice(@jakarta.annotation.Nullable final PromoCodePostResponseQuoteMember1NightPricesPrice value) {
        this.price = value;
    }
    /**
     * Sets the rateId property value. The rateId property
     * @param value Value to set for the rateId property.
     */
    public void setRateId(@jakarta.annotation.Nullable final PromoCodePostResponseQuoteMember1NightPricesRateId value) {
        this.rateId = value;
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link PromoCodePostResponseQuoteMember1NightPricesPriceMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodePostResponseQuoteMember1NightPricesPrice implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link PromoCodePostResponseQuoteMember1NightPricesPriceMember1}
         */
        private PromoCodePostResponseQuoteMember1NightPricesPriceMember1 promoCodePostResponseQuoteMember1NightPricesPriceMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodePostResponseQuoteMember1NightPricesPrice}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodePostResponseQuoteMember1NightPricesPrice createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodePostResponseQuoteMember1NightPricesPrice result = new PromoCodePostResponseQuoteMember1NightPricesPrice();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setPromoCodePostResponseQuoteMember1NightPricesPriceMember1(new PromoCodePostResponseQuoteMember1NightPricesPriceMember1());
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
            if (this.getPromoCodePostResponseQuoteMember1NightPricesPriceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodePostResponseQuoteMember1NightPricesPriceMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodePostResponse_quoteMember1_nightPrices_priceMember1 property value. Composed type representation for type {@link PromoCodePostResponseQuoteMember1NightPricesPriceMember1}
         * @return a {@link PromoCodePostResponseQuoteMember1NightPricesPriceMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponseQuoteMember1NightPricesPriceMember1 getPromoCodePostResponseQuoteMember1NightPricesPriceMember1() {
            return this.promoCodePostResponseQuoteMember1NightPricesPriceMember1;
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
                writer.writeObjectValue(null, this.getPromoCodePostResponseQuoteMember1NightPricesPriceMember1());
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
         * Sets the promoCodePostResponse_quoteMember1_nightPrices_priceMember1 property value. Composed type representation for type {@link PromoCodePostResponseQuoteMember1NightPricesPriceMember1}
         * @param value Value to set for the promoCodePostResponse_quoteMember1_nightPrices_priceMember1 property.
         */
        public void setPromoCodePostResponseQuoteMember1NightPricesPriceMember1(@jakarta.annotation.Nullable final PromoCodePostResponseQuoteMember1NightPricesPriceMember1 value) {
            this.promoCodePostResponseQuoteMember1NightPricesPriceMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodePostResponseQuoteMember1NightPricesRateIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodePostResponseQuoteMember1NightPricesRateId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodePostResponseQuoteMember1NightPricesRateIdMember1}
         */
        private PromoCodePostResponseQuoteMember1NightPricesRateIdMember1 promoCodePostResponseQuoteMember1NightPricesRateIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodePostResponseQuoteMember1NightPricesRateId}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodePostResponseQuoteMember1NightPricesRateId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodePostResponseQuoteMember1NightPricesRateId result = new PromoCodePostResponseQuoteMember1NightPricesRateId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodePostResponseQuoteMember1NightPricesRateIdMember1(new PromoCodePostResponseQuoteMember1NightPricesRateIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodePostResponseQuoteMember1NightPricesRateIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodePostResponseQuoteMember1NightPricesRateIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodePostResponse_quoteMember1_nightPrices_rateIdMember1 property value. Composed type representation for type {@link PromoCodePostResponseQuoteMember1NightPricesRateIdMember1}
         * @return a {@link PromoCodePostResponseQuoteMember1NightPricesRateIdMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodePostResponseQuoteMember1NightPricesRateIdMember1 getPromoCodePostResponseQuoteMember1NightPricesRateIdMember1() {
            return this.promoCodePostResponseQuoteMember1NightPricesRateIdMember1;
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
                writer.writeObjectValue(null, this.getPromoCodePostResponseQuoteMember1NightPricesRateIdMember1());
            }
        }
        /**
         * Sets the promoCodePostResponse_quoteMember1_nightPrices_rateIdMember1 property value. Composed type representation for type {@link PromoCodePostResponseQuoteMember1NightPricesRateIdMember1}
         * @param value Value to set for the promoCodePostResponse_quoteMember1_nightPrices_rateIdMember1 property.
         */
        public void setPromoCodePostResponseQuoteMember1NightPricesRateIdMember1(@jakarta.annotation.Nullable final PromoCodePostResponseQuoteMember1NightPricesRateIdMember1 value) {
            this.promoCodePostResponseQuoteMember1NightPricesRateIdMember1 = value;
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
