package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device.checkout;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CheckoutPostResponseQrCode implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The height property
     */
    private Double height;
    /**
     * The src property
     */
    private String src;
    /**
     * The width property
     */
    private Double width;
    /**
     * Instantiates a new {@link CheckoutPostResponseQrCode} and sets the default values.
     */
    public CheckoutPostResponseQrCode() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CheckoutPostResponseQrCode}
     */
    @jakarta.annotation.Nonnull
    public static CheckoutPostResponseQrCode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CheckoutPostResponseQrCode();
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
        deserializerMap.put("height", (n) -> { this.setHeight(n.getDoubleValue()); });
        deserializerMap.put("src", (n) -> { this.setSrc(n.getStringValue()); });
        deserializerMap.put("width", (n) -> { this.setWidth(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the height property value. The height property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHeight() {
        return this.height;
    }
    /**
     * Gets the src property value. The src property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSrc() {
        return this.src;
    }
    /**
     * Gets the width property value. The width property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getWidth() {
        return this.width;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("height", this.getHeight());
        writer.writeStringValue("src", this.getSrc());
        writer.writeDoubleValue("width", this.getWidth());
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
     * Sets the height property value. The height property
     * @param value Value to set for the height property.
     */
    public void setHeight(@jakarta.annotation.Nullable final Double value) {
        this.height = value;
    }
    /**
     * Sets the src property value. The src property
     * @param value Value to set for the src property.
     */
    public void setSrc(@jakarta.annotation.Nullable final String value) {
        this.src = value;
    }
    /**
     * Sets the width property value. The width property
     * @param value Value to set for the width property.
     */
    public void setWidth(@jakarta.annotation.Nullable final Double value) {
        this.width = value;
    }
}
