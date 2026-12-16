package eu.tillor.sdk.generated.orgs.item.controllertariffplans;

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
public class ControllerTariffPlansPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The name property
     */
    private String name;
    /**
     * The pricePerSecond property
     */
    private ControllerTariffPlansPostRequestBodyPricePerSecond pricePerSecond;
    /**
     * The startPrice property
     */
    private Double startPrice;
    /**
     * Instantiates a new {@link ControllerTariffPlansPostRequestBody} and sets the default values.
     */
    public ControllerTariffPlansPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ControllerTariffPlansPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ControllerTariffPlansPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ControllerTariffPlansPostRequestBody();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("pricePerSecond", (n) -> { this.setPricePerSecond(n.getObjectValue(ControllerTariffPlansPostRequestBodyPricePerSecond::createFromDiscriminatorValue)); });
        deserializerMap.put("startPrice", (n) -> { this.setStartPrice(n.getDoubleValue()); });
        return deserializerMap;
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
     * Gets the pricePerSecond property value. The pricePerSecond property
     * @return a {@link ControllerTariffPlansPostRequestBodyPricePerSecond}
     */
    @jakarta.annotation.Nullable
    public ControllerTariffPlansPostRequestBodyPricePerSecond getPricePerSecond() {
        return this.pricePerSecond;
    }
    /**
     * Gets the startPrice property value. The startPrice property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getStartPrice() {
        return this.startPrice;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("pricePerSecond", this.getPricePerSecond());
        writer.writeDoubleValue("startPrice", this.getStartPrice());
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
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the pricePerSecond property value. The pricePerSecond property
     * @param value Value to set for the pricePerSecond property.
     */
    public void setPricePerSecond(@jakarta.annotation.Nullable final ControllerTariffPlansPostRequestBodyPricePerSecond value) {
        this.pricePerSecond = value;
    }
    /**
     * Sets the startPrice property value. The startPrice property
     * @param value Value to set for the startPrice property.
     */
    public void setStartPrice(@jakarta.annotation.Nullable final Double value) {
        this.startPrice = value;
    }
    /**
     * Composed type wrapper for classes {@link ControllerTariffPlansPostRequestBodyPricePerSecondMember1}, {@link Double}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ControllerTariffPlansPostRequestBodyPricePerSecond implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ControllerTariffPlansPostRequestBodyPricePerSecondMember1}
         */
        private ControllerTariffPlansPostRequestBodyPricePerSecondMember1 controllerTariffPlansPostRequestBodyPricePerSecondMember1;
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ControllerTariffPlansPostRequestBodyPricePerSecond}
         */
        @jakarta.annotation.Nonnull
        public static ControllerTariffPlansPostRequestBodyPricePerSecond createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ControllerTariffPlansPostRequestBodyPricePerSecond result = new ControllerTariffPlansPostRequestBodyPricePerSecond();
            if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else {
                result.setControllerTariffPlansPostRequestBodyPricePerSecondMember1(new ControllerTariffPlansPostRequestBodyPricePerSecondMember1());
            }
            return result;
        }
        /**
         * Gets the controllerTariffPlansPostRequestBody_pricePerSecondMember1 property value. Composed type representation for type {@link ControllerTariffPlansPostRequestBodyPricePerSecondMember1}
         * @return a {@link ControllerTariffPlansPostRequestBodyPricePerSecondMember1}
         */
        @jakarta.annotation.Nullable
        public ControllerTariffPlansPostRequestBodyPricePerSecondMember1 getControllerTariffPlansPostRequestBodyPricePerSecondMember1() {
            return this.controllerTariffPlansPostRequestBodyPricePerSecondMember1;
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
            if (this.getControllerTariffPlansPostRequestBodyPricePerSecondMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getControllerTariffPlansPostRequestBodyPricePerSecondMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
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
                writer.writeObjectValue(null, this.getControllerTariffPlansPostRequestBodyPricePerSecondMember1());
            }
        }
        /**
         * Sets the controllerTariffPlansPostRequestBody_pricePerSecondMember1 property value. Composed type representation for type {@link ControllerTariffPlansPostRequestBodyPricePerSecondMember1}
         * @param value Value to set for the controllerTariffPlansPostRequestBody_pricePerSecondMember1 property.
         */
        public void setControllerTariffPlansPostRequestBodyPricePerSecondMember1(@jakarta.annotation.Nullable final ControllerTariffPlansPostRequestBodyPricePerSecondMember1 value) {
            this.controllerTariffPlansPostRequestBodyPricePerSecondMember1 = value;
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
    }
}
