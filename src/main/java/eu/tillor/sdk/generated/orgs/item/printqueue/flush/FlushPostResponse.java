package eu.tillor.sdk.generated.orgs.item.printqueue.flush;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FlushPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The promoted property
     */
    private Double promoted;
    /**
     * The scheduled property
     */
    private Boolean scheduled;
    /**
     * Instantiates a new {@link FlushPostResponse} and sets the default values.
     */
    public FlushPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FlushPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static FlushPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FlushPostResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("promoted", (n) -> { this.setPromoted(n.getDoubleValue()); });
        deserializerMap.put("scheduled", (n) -> { this.setScheduled(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the promoted property value. The promoted property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPromoted() {
        return this.promoted;
    }
    /**
     * Gets the scheduled property value. The scheduled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getScheduled() {
        return this.scheduled;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("promoted", this.getPromoted());
        writer.writeBooleanValue("scheduled", this.getScheduled());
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
     * Sets the promoted property value. The promoted property
     * @param value Value to set for the promoted property.
     */
    public void setPromoted(@jakarta.annotation.Nullable final Double value) {
        this.promoted = value;
    }
    /**
     * Sets the scheduled property value. The scheduled property
     * @param value Value to set for the scheduled property.
     */
    public void setScheduled(@jakarta.annotation.Nullable final Boolean value) {
        this.scheduled = value;
    }
}
