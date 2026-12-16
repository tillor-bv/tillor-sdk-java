package eu.tillor.sdk.generated.orgs.item.webhooks.retrydeliveries;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RetryDeliveriesPostResponseMember2 implements AdditionalDataHolder, Parsable {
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
     * The pendingRetry property
     */
    private Integer pendingRetry;
    /**
     * The permanentlyFailed property
     */
    private Integer permanentlyFailed;
    /**
     * The started property
     */
    private Boolean started;
    /**
     * Instantiates a new {@link RetryDeliveriesPostResponseMember2} and sets the default values.
     */
    public RetryDeliveriesPostResponseMember2() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RetryDeliveriesPostResponseMember2}
     */
    @jakarta.annotation.Nonnull
    public static RetryDeliveriesPostResponseMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RetryDeliveriesPostResponseMember2();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("attemptedCount", (n) -> { this.setAttemptedCount(n.getIntegerValue()); });
        deserializerMap.put("mode", (n) -> { this.setMode(n.getStringValue()); });
        deserializerMap.put("pendingRetry", (n) -> { this.setPendingRetry(n.getIntegerValue()); });
        deserializerMap.put("permanentlyFailed", (n) -> { this.setPermanentlyFailed(n.getIntegerValue()); });
        deserializerMap.put("started", (n) -> { this.setStarted(n.getBooleanValue()); });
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
     * Gets the pendingRetry property value. The pendingRetry property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPendingRetry() {
        return this.pendingRetry;
    }
    /**
     * Gets the permanentlyFailed property value. The permanentlyFailed property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPermanentlyFailed() {
        return this.permanentlyFailed;
    }
    /**
     * Gets the started property value. The started property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getStarted() {
        return this.started;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("attemptedCount", this.getAttemptedCount());
        writer.writeStringValue("mode", this.getMode());
        writer.writeIntegerValue("pendingRetry", this.getPendingRetry());
        writer.writeIntegerValue("permanentlyFailed", this.getPermanentlyFailed());
        writer.writeBooleanValue("started", this.getStarted());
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
     * Sets the pendingRetry property value. The pendingRetry property
     * @param value Value to set for the pendingRetry property.
     */
    public void setPendingRetry(@jakarta.annotation.Nullable final Integer value) {
        this.pendingRetry = value;
    }
    /**
     * Sets the permanentlyFailed property value. The permanentlyFailed property
     * @param value Value to set for the permanentlyFailed property.
     */
    public void setPermanentlyFailed(@jakarta.annotation.Nullable final Integer value) {
        this.permanentlyFailed = value;
    }
    /**
     * Sets the started property value. The started property
     * @param value Value to set for the started property.
     */
    public void setStarted(@jakarta.annotation.Nullable final Boolean value) {
        this.started = value;
    }
}
