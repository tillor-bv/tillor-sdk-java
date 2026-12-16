package eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item.activity;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ActivityGetResponseApple implements AdditionalDataHolder, Parsable {
    /**
     * The activeDevices property
     */
    private Integer activeDevices;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The lastRegisteredAt property
     */
    private OffsetDateTime lastRegisteredAt;
    /**
     * The lastUnregisteredAt property
     */
    private OffsetDateTime lastUnregisteredAt;
    /**
     * Instantiates a new {@link ActivityGetResponseApple} and sets the default values.
     */
    public ActivityGetResponseApple() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ActivityGetResponseApple}
     */
    @jakarta.annotation.Nonnull
    public static ActivityGetResponseApple createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ActivityGetResponseApple();
    }
    /**
     * Gets the activeDevices property value. The activeDevices property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getActiveDevices() {
        return this.activeDevices;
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
        deserializerMap.put("activeDevices", (n) -> { this.setActiveDevices(n.getIntegerValue()); });
        deserializerMap.put("lastRegisteredAt", (n) -> { this.setLastRegisteredAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastUnregisteredAt", (n) -> { this.setLastUnregisteredAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lastRegisteredAt property value. The lastRegisteredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastRegisteredAt() {
        return this.lastRegisteredAt;
    }
    /**
     * Gets the lastUnregisteredAt property value. The lastUnregisteredAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastUnregisteredAt() {
        return this.lastUnregisteredAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("activeDevices", this.getActiveDevices());
        writer.writeOffsetDateTimeValue("lastRegisteredAt", this.getLastRegisteredAt());
        writer.writeOffsetDateTimeValue("lastUnregisteredAt", this.getLastUnregisteredAt());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the activeDevices property value. The activeDevices property
     * @param value Value to set for the activeDevices property.
     */
    public void setActiveDevices(@jakarta.annotation.Nullable final Integer value) {
        this.activeDevices = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the lastRegisteredAt property value. The lastRegisteredAt property
     * @param value Value to set for the lastRegisteredAt property.
     */
    public void setLastRegisteredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastRegisteredAt = value;
    }
    /**
     * Sets the lastUnregisteredAt property value. The lastUnregisteredAt property
     * @param value Value to set for the lastUnregisteredAt property.
     */
    public void setLastUnregisteredAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastUnregisteredAt = value;
    }
}
