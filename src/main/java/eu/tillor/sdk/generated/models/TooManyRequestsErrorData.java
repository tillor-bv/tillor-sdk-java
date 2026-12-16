package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TooManyRequestsErrorData extends TillorErrorData implements Parsable {
    /**
     * The reason property
     */
    private String reason;
    /**
     * The retryAfterSeconds property
     */
    private Double retryAfterSeconds;
    /**
     * Instantiates a new {@link TooManyRequestsErrorData} and sets the default values.
     */
    public TooManyRequestsErrorData() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TooManyRequestsErrorData}
     */
    @jakarta.annotation.Nonnull
    public static TooManyRequestsErrorData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TooManyRequestsErrorData();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("reason", (n) -> { this.setReason(n.getStringValue()); });
        deserializerMap.put("retryAfterSeconds", (n) -> { this.setRetryAfterSeconds(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the reason property value. The reason property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReason() {
        return this.reason;
    }
    /**
     * Gets the retryAfterSeconds property value. The retryAfterSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRetryAfterSeconds() {
        return this.retryAfterSeconds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeStringValue("reason", this.getReason());
        writer.writeDoubleValue("retryAfterSeconds", this.getRetryAfterSeconds());
    }
    /**
     * Sets the reason property value. The reason property
     * @param value Value to set for the reason property.
     */
    public void setReason(@jakarta.annotation.Nullable final String value) {
        this.reason = value;
    }
    /**
     * Sets the retryAfterSeconds property value. The retryAfterSeconds property
     * @param value Value to set for the retryAfterSeconds property.
     */
    public void setRetryAfterSeconds(@jakarta.annotation.Nullable final Double value) {
        this.retryAfterSeconds = value;
    }
}
