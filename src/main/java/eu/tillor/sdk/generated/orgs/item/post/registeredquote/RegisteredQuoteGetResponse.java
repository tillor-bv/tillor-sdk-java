package eu.tillor.sdk.generated.orgs.item.post.registeredquote;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RegisteredQuoteGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The country property
     */
    private String country;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The extraCost property
     */
    private Double extraCost;
    /**
     * The pingenExtraCost property
     */
    private Double pingenExtraCost;
    /**
     * The registeredPrice property
     */
    private Double registeredPrice;
    /**
     * The standardCost property
     */
    private Double standardCost;
    /**
     * The standardPrice property
     */
    private Double standardPrice;
    /**
     * The standardSupported property
     */
    private Boolean standardSupported;
    /**
     * The supported property
     */
    private Boolean supported;
    /**
     * Instantiates a new {@link RegisteredQuoteGetResponse} and sets the default values.
     */
    public RegisteredQuoteGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RegisteredQuoteGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static RegisteredQuoteGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RegisteredQuoteGetResponse();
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
     * Gets the country property value. The country property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCountry() {
        return this.country;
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
     * Gets the extraCost property value. The extraCost property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getExtraCost() {
        return this.extraCost;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("extraCost", (n) -> { this.setExtraCost(n.getDoubleValue()); });
        deserializerMap.put("pingenExtraCost", (n) -> { this.setPingenExtraCost(n.getDoubleValue()); });
        deserializerMap.put("registeredPrice", (n) -> { this.setRegisteredPrice(n.getDoubleValue()); });
        deserializerMap.put("standardCost", (n) -> { this.setStandardCost(n.getDoubleValue()); });
        deserializerMap.put("standardPrice", (n) -> { this.setStandardPrice(n.getDoubleValue()); });
        deserializerMap.put("standardSupported", (n) -> { this.setStandardSupported(n.getBooleanValue()); });
        deserializerMap.put("supported", (n) -> { this.setSupported(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the pingenExtraCost property value. The pingenExtraCost property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPingenExtraCost() {
        return this.pingenExtraCost;
    }
    /**
     * Gets the registeredPrice property value. The registeredPrice property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRegisteredPrice() {
        return this.registeredPrice;
    }
    /**
     * Gets the standardCost property value. The standardCost property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getStandardCost() {
        return this.standardCost;
    }
    /**
     * Gets the standardPrice property value. The standardPrice property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getStandardPrice() {
        return this.standardPrice;
    }
    /**
     * Gets the standardSupported property value. The standardSupported property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getStandardSupported() {
        return this.standardSupported;
    }
    /**
     * Gets the supported property value. The supported property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSupported() {
        return this.supported;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("country", this.getCountry());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeDoubleValue("extraCost", this.getExtraCost());
        writer.writeDoubleValue("pingenExtraCost", this.getPingenExtraCost());
        writer.writeDoubleValue("registeredPrice", this.getRegisteredPrice());
        writer.writeDoubleValue("standardCost", this.getStandardCost());
        writer.writeDoubleValue("standardPrice", this.getStandardPrice());
        writer.writeBooleanValue("standardSupported", this.getStandardSupported());
        writer.writeBooleanValue("supported", this.getSupported());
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
     * Sets the country property value. The country property
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final String value) {
        this.country = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the extraCost property value. The extraCost property
     * @param value Value to set for the extraCost property.
     */
    public void setExtraCost(@jakarta.annotation.Nullable final Double value) {
        this.extraCost = value;
    }
    /**
     * Sets the pingenExtraCost property value. The pingenExtraCost property
     * @param value Value to set for the pingenExtraCost property.
     */
    public void setPingenExtraCost(@jakarta.annotation.Nullable final Double value) {
        this.pingenExtraCost = value;
    }
    /**
     * Sets the registeredPrice property value. The registeredPrice property
     * @param value Value to set for the registeredPrice property.
     */
    public void setRegisteredPrice(@jakarta.annotation.Nullable final Double value) {
        this.registeredPrice = value;
    }
    /**
     * Sets the standardCost property value. The standardCost property
     * @param value Value to set for the standardCost property.
     */
    public void setStandardCost(@jakarta.annotation.Nullable final Double value) {
        this.standardCost = value;
    }
    /**
     * Sets the standardPrice property value. The standardPrice property
     * @param value Value to set for the standardPrice property.
     */
    public void setStandardPrice(@jakarta.annotation.Nullable final Double value) {
        this.standardPrice = value;
    }
    /**
     * Sets the standardSupported property value. The standardSupported property
     * @param value Value to set for the standardSupported property.
     */
    public void setStandardSupported(@jakarta.annotation.Nullable final Boolean value) {
        this.standardSupported = value;
    }
    /**
     * Sets the supported property value. The supported property
     * @param value Value to set for the supported property.
     */
    public void setSupported(@jakarta.annotation.Nullable final Boolean value) {
        this.supported = value;
    }
}
