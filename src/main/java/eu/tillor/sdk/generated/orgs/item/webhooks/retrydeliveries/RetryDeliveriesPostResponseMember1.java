package eu.tillor.sdk.generated.orgs.item.webhooks.retrydeliveries;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RetryDeliveriesPostResponseMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The attemptedCount property
     */
    private Integer attemptedCount;
    /**
     * The mode property
     */
    private String mode;
    /**
     * The resetCount property
     */
    private Integer resetCount;
    /**
     * Instantiates a new {@link RetryDeliveriesPostResponseMember1} and sets the default values.
     */
    public RetryDeliveriesPostResponseMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RetryDeliveriesPostResponseMember1}
     */
    @jakarta.annotation.Nonnull
    public static RetryDeliveriesPostResponseMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RetryDeliveriesPostResponseMember1();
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
     * Gets the attemptedCount property value. The attemptedCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAttemptedCount() {
        return this.attemptedCount;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("attemptedCount", (n) -> { this.setAttemptedCount(n.getIntegerValue()); });
        deserializerMap.put("mode", (n) -> { this.setMode(n.getStringValue()); });
        deserializerMap.put("resetCount", (n) -> { this.setResetCount(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the mode property value. The mode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMode() {
        return this.mode;
    }
    /**
     * Gets the resetCount property value. The resetCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getResetCount() {
        return this.resetCount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("attemptedCount", this.getAttemptedCount());
        writer.writeStringValue("mode", this.getMode());
        writer.writeIntegerValue("resetCount", this.getResetCount());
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
     * Sets the attemptedCount property value. The attemptedCount property
     * @param value Value to set for the attemptedCount property.
     */
    public void setAttemptedCount(@jakarta.annotation.Nullable final Integer value) {
        this.attemptedCount = value;
    }
    /**
     * Sets the mode property value. The mode property
     * @param value Value to set for the mode property.
     */
    public void setMode(@jakarta.annotation.Nullable final String value) {
        this.mode = value;
    }
    /**
     * Sets the resetCount property value. The resetCount property
     * @param value Value to set for the resetCount property.
     */
    public void setResetCount(@jakarta.annotation.Nullable final Integer value) {
        this.resetCount = value;
    }
}
