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
public class PromoCodeDeleteResponseQuoteMember1NightPrices implements AdditionalDataHolder, Parsable {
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
    private PromoCodeDeleteResponseQuoteMember1NightPricesPrice price;
    /**
     * The rateId property
     */
    private PromoCodeDeleteResponseQuoteMember1NightPricesRateId rateId;
    /**
     * Instantiates a new {@link PromoCodeDeleteResponseQuoteMember1NightPrices} and sets the default values.
     */
    public PromoCodeDeleteResponseQuoteMember1NightPrices() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodeDeleteResponseQuoteMember1NightPrices}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodeDeleteResponseQuoteMember1NightPrices createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodeDeleteResponseQuoteMember1NightPrices();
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
        deserializerMap.put("price", (n) -> { this.setPrice(n.getObjectValue(PromoCodeDeleteResponseQuoteMember1NightPricesPrice::createFromDiscriminatorValue)); });
        deserializerMap.put("rateId", (n) -> { this.setRateId(n.getObjectValue(PromoCodeDeleteResponseQuoteMember1NightPricesRateId::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the price property value. The price property
     * @return a {@link PromoCodeDeleteResponseQuoteMember1NightPricesPrice}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuoteMember1NightPricesPrice getPrice() {
        return this.price;
    }
    /**
     * Gets the rateId property value. The rateId property
     * @return a {@link PromoCodeDeleteResponseQuoteMember1NightPricesRateId}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuoteMember1NightPricesRateId getRateId() {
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
    public void setPrice(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1NightPricesPrice value) {
        this.price = value;
    }
    /**
     * Sets the rateId property value. The rateId property
     * @param value Value to set for the rateId property.
     */
    public void setRateId(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1NightPricesRateId value) {
        this.rateId = value;
    }
    /**
     * Composed type wrapper for classes {@link Double}, {@link PromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseQuoteMember1NightPricesPrice implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1}
         */
        private PromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1 promoCodeDeleteResponseQuoteMember1NightPricesPriceMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseQuoteMember1NightPricesPrice}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseQuoteMember1NightPricesPrice createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseQuoteMember1NightPricesPrice result = new PromoCodeDeleteResponseQuoteMember1NightPricesPrice();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setPromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1(new PromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1());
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
            if (this.getPromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember1_nightPrices_priceMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1}
         * @return a {@link PromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1 getPromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1() {
            return this.promoCodeDeleteResponseQuoteMember1NightPricesPriceMember1;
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
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1());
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
         * Sets the promoCodeDeleteResponse_quoteMember1_nightPrices_priceMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember1_nightPrices_priceMember1 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1NightPricesPriceMember1 value) {
            this.promoCodeDeleteResponseQuoteMember1NightPricesPriceMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link PromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PromoCodeDeleteResponseQuoteMember1NightPricesRateId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1}
         */
        private PromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1 promoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PromoCodeDeleteResponseQuoteMember1NightPricesRateId}
         */
        @jakarta.annotation.Nonnull
        public static PromoCodeDeleteResponseQuoteMember1NightPricesRateId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PromoCodeDeleteResponseQuoteMember1NightPricesRateId result = new PromoCodeDeleteResponseQuoteMember1NightPricesRateId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1(new PromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the promoCodeDeleteResponse_quoteMember1_nightPrices_rateIdMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1}
         * @return a {@link PromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1}
         */
        @jakarta.annotation.Nullable
        public PromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1 getPromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1() {
            return this.promoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1;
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
                writer.writeObjectValue(null, this.getPromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1());
            }
        }
        /**
         * Sets the promoCodeDeleteResponse_quoteMember1_nightPrices_rateIdMember1 property value. Composed type representation for type {@link PromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1}
         * @param value Value to set for the promoCodeDeleteResponse_quoteMember1_nightPrices_rateIdMember1 property.
         */
        public void setPromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1 value) {
            this.promoCodeDeleteResponseQuoteMember1NightPricesRateIdMember1 = value;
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
