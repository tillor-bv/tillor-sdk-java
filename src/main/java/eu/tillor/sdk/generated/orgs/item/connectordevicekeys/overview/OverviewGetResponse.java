package eu.tillor.sdk.generated.orgs.item.connectordevicekeys.overview;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OverviewGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The checkedAt property
     */
    private OffsetDateTime checkedAt;
    /**
     * The deviceKeys property
     */
    private java.util.List<OverviewGetResponseDeviceKeys> deviceKeys;
    /**
     * The requests property
     */
    private java.util.List<OverviewGetResponseRequests> requests;
    /**
     * The staleAfterMs property
     */
    private Integer staleAfterMs;
    /**
     * Instantiates a new {@link OverviewGetResponse} and sets the default values.
     */
    public OverviewGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OverviewGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static OverviewGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OverviewGetResponse();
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
     * Gets the checkedAt property value. The checkedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCheckedAt() {
        return this.checkedAt;
    }
    /**
     * Gets the deviceKeys property value. The deviceKeys property
     * @return a {@link java.util.List<OverviewGetResponseDeviceKeys>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseDeviceKeys> getDeviceKeys() {
        return this.deviceKeys;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("checkedAt", (n) -> { this.setCheckedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("deviceKeys", (n) -> { this.setDeviceKeys(n.getCollectionOfObjectValues(OverviewGetResponseDeviceKeys::createFromDiscriminatorValue)); });
        deserializerMap.put("requests", (n) -> { this.setRequests(n.getCollectionOfObjectValues(OverviewGetResponseRequests::createFromDiscriminatorValue)); });
        deserializerMap.put("staleAfterMs", (n) -> { this.setStaleAfterMs(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the requests property value. The requests property
     * @return a {@link java.util.List<OverviewGetResponseRequests>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OverviewGetResponseRequests> getRequests() {
        return this.requests;
    }
    /**
     * Gets the staleAfterMs property value. The staleAfterMs property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getStaleAfterMs() {
        return this.staleAfterMs;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("checkedAt", this.getCheckedAt());
        writer.writeCollectionOfObjectValues("deviceKeys", this.getDeviceKeys());
        writer.writeCollectionOfObjectValues("requests", this.getRequests());
        writer.writeIntegerValue("staleAfterMs", this.getStaleAfterMs());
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
     * Sets the checkedAt property value. The checkedAt property
     * @param value Value to set for the checkedAt property.
     */
    public void setCheckedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.checkedAt = value;
    }
    /**
     * Sets the deviceKeys property value. The deviceKeys property
     * @param value Value to set for the deviceKeys property.
     */
    public void setDeviceKeys(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseDeviceKeys> value) {
        this.deviceKeys = value;
    }
    /**
     * Sets the requests property value. The requests property
     * @param value Value to set for the requests property.
     */
    public void setRequests(@jakarta.annotation.Nullable final java.util.List<OverviewGetResponseRequests> value) {
        this.requests = value;
    }
    /**
     * Sets the staleAfterMs property value. The staleAfterMs property
     * @param value Value to set for the staleAfterMs property.
     */
    public void setStaleAfterMs(@jakarta.annotation.Nullable final Integer value) {
        this.staleAfterMs = value;
    }
}
