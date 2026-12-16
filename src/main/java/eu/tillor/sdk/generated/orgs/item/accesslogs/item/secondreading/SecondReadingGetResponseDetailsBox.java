package eu.tillor.sdk.generated.orgs.item.accesslogs.item.secondreading;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SecondReadingGetResponseDetailsBox implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The x1 property
     */
    private Double x1;
    /**
     * The x2 property
     */
    private Double x2;
    /**
     * The y1 property
     */
    private Double y1;
    /**
     * The y2 property
     */
    private Double y2;
    /**
     * Instantiates a new {@link SecondReadingGetResponseDetailsBox} and sets the default values.
     */
    public SecondReadingGetResponseDetailsBox() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SecondReadingGetResponseDetailsBox}
     */
    @jakarta.annotation.Nonnull
    public static SecondReadingGetResponseDetailsBox createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SecondReadingGetResponseDetailsBox();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("x1", (n) -> { this.setX1(n.getDoubleValue()); });
        deserializerMap.put("x2", (n) -> { this.setX2(n.getDoubleValue()); });
        deserializerMap.put("y1", (n) -> { this.setY1(n.getDoubleValue()); });
        deserializerMap.put("y2", (n) -> { this.setY2(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the x1 property value. The x1 property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getX1() {
        return this.x1;
    }
    /**
     * Gets the x2 property value. The x2 property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getX2() {
        return this.x2;
    }
    /**
     * Gets the y1 property value. The y1 property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getY1() {
        return this.y1;
    }
    /**
     * Gets the y2 property value. The y2 property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getY2() {
        return this.y2;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("x1", this.getX1());
        writer.writeDoubleValue("x2", this.getX2());
        writer.writeDoubleValue("y1", this.getY1());
        writer.writeDoubleValue("y2", this.getY2());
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
     * Sets the x1 property value. The x1 property
     * @param value Value to set for the x1 property.
     */
    public void setX1(@jakarta.annotation.Nullable final Double value) {
        this.x1 = value;
    }
    /**
     * Sets the x2 property value. The x2 property
     * @param value Value to set for the x2 property.
     */
    public void setX2(@jakarta.annotation.Nullable final Double value) {
        this.x2 = value;
    }
    /**
     * Sets the y1 property value. The y1 property
     * @param value Value to set for the y1 property.
     */
    public void setY1(@jakarta.annotation.Nullable final Double value) {
        this.y1 = value;
    }
    /**
     * Sets the y2 property value. The y2 property
     * @param value Value to set for the y2 property.
     */
    public void setY2(@jakarta.annotation.Nullable final Double value) {
        this.y2 = value;
    }
}
