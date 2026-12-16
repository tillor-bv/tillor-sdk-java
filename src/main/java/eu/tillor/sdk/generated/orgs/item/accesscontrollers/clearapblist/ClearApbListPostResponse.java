package eu.tillor.sdk.generated.orgs.item.accesscontrollers.clearapblist;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ClearApbListPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * The accessMethodType property
     */
    private ClearApbListPostResponseAccessMethodType accessMethodType;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The controllerCount property
     */
    private Double controllerCount;
    /**
     * The enqueuedOperationCount property
     */
    private Double enqueuedOperationCount;
    /**
     * Instantiates a new {@link ClearApbListPostResponse} and sets the default values.
     */
    public ClearApbListPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ClearApbListPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static ClearApbListPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ClearApbListPostResponse();
    }
    /**
     * Gets the accessMethodType property value. The accessMethodType property
     * @return a {@link ClearApbListPostResponseAccessMethodType}
     */
    @jakarta.annotation.Nullable
    public ClearApbListPostResponseAccessMethodType getAccessMethodType() {
        return this.accessMethodType;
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
     * Gets the controllerCount property value. The controllerCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getControllerCount() {
        return this.controllerCount;
    }
    /**
     * Gets the enqueuedOperationCount property value. The enqueuedOperationCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getEnqueuedOperationCount() {
        return this.enqueuedOperationCount;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("accessMethodType", (n) -> { this.setAccessMethodType(n.getEnumValue(ClearApbListPostResponseAccessMethodType::forValue)); });
        deserializerMap.put("controllerCount", (n) -> { this.setControllerCount(n.getDoubleValue()); });
        deserializerMap.put("enqueuedOperationCount", (n) -> { this.setEnqueuedOperationCount(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("accessMethodType", this.getAccessMethodType());
        writer.writeDoubleValue("controllerCount", this.getControllerCount());
        writer.writeDoubleValue("enqueuedOperationCount", this.getEnqueuedOperationCount());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessMethodType property value. The accessMethodType property
     * @param value Value to set for the accessMethodType property.
     */
    public void setAccessMethodType(@jakarta.annotation.Nullable final ClearApbListPostResponseAccessMethodType value) {
        this.accessMethodType = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the controllerCount property value. The controllerCount property
     * @param value Value to set for the controllerCount property.
     */
    public void setControllerCount(@jakarta.annotation.Nullable final Double value) {
        this.controllerCount = value;
    }
    /**
     * Sets the enqueuedOperationCount property value. The enqueuedOperationCount property
     * @param value Value to set for the enqueuedOperationCount property.
     */
    public void setEnqueuedOperationCount(@jakarta.annotation.Nullable final Double value) {
        this.enqueuedOperationCount = value;
    }
}
