package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class IntegrationAlarmWithIcyControllerAndMeter implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * Only in the response when the request has `include=icyController`.
     */
    private IntegrationAlarmWithIcyControllerAndMeterIcyController icyController;
    /**
     * The icyControllerId property
     */
    private String icyControllerId;
    /**
     * The id property
     */
    private String id;
    /**
     * The message property
     */
    private String message;
    /**
     * The metadata property
     */
    private Object metadata;
    /**
     * Only in the response when the request has `include=meter`.
     */
    private IntegrationAlarmWithIcyControllerAndMeterMeter meter;
    /**
     * The meterId property
     */
    private String meterId;
    /**
     * The resolvedAt property
     */
    private OffsetDateTime resolvedAt;
    /**
     * The startedAt property
     */
    private OffsetDateTime startedAt;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link IntegrationAlarmWithIcyControllerAndMeter} and sets the default values.
     */
    public IntegrationAlarmWithIcyControllerAndMeter() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link IntegrationAlarmWithIcyControllerAndMeter}
     */
    @jakarta.annotation.Nonnull
    public static IntegrationAlarmWithIcyControllerAndMeter createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new IntegrationAlarmWithIcyControllerAndMeter();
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
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * Gets the externalId property value. The externalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("icyController", (n) -> { this.setIcyController(n.getObjectValue(IntegrationAlarmWithIcyControllerAndMeterIcyController::createFromDiscriminatorValue)); });
        deserializerMap.put("icyControllerId", (n) -> { this.setIcyControllerId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("message", (n) -> { this.setMessage(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("meter", (n) -> { this.setMeter(n.getObjectValue(IntegrationAlarmWithIcyControllerAndMeterMeter::createFromDiscriminatorValue)); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("resolvedAt", (n) -> { this.setResolvedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("startedAt", (n) -> { this.setStartedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the icyController property value. Only in the response when the request has `include=icyController`.
     * @return a {@link IntegrationAlarmWithIcyControllerAndMeterIcyController}
     */
    @jakarta.annotation.Nullable
    public IntegrationAlarmWithIcyControllerAndMeterIcyController getIcyController() {
        return this.icyController;
    }
    /**
     * Gets the icyControllerId property value. The icyControllerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIcyControllerId() {
        return this.icyControllerId;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the message property value. The message property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMessage() {
        return this.message;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the meter property value. Only in the response when the request has `include=meter`.
     * @return a {@link IntegrationAlarmWithIcyControllerAndMeterMeter}
     */
    @jakarta.annotation.Nullable
    public IntegrationAlarmWithIcyControllerAndMeterMeter getMeter() {
        return this.meter;
    }
    /**
     * Gets the meterId property value. The meterId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterId() {
        return this.meterId;
    }
    /**
     * Gets the resolvedAt property value. The resolvedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getResolvedAt() {
        return this.resolvedAt;
    }
    /**
     * Gets the startedAt property value. The startedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStartedAt() {
        return this.startedAt;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeObjectValue("icyController", this.getIcyController());
        writer.writeStringValue("icyControllerId", this.getIcyControllerId());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("message", this.getMessage());
        writer.writeObjectValue("metadata", eu.tillor.sdk.internal.Json.toNode(this.getMetadata()));
        writer.writeObjectValue("meter", this.getMeter());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeOffsetDateTimeValue("resolvedAt", this.getResolvedAt());
        writer.writeOffsetDateTimeValue("startedAt", this.getStartedAt());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the icyController property value. Only in the response when the request has `include=icyController`.
     * @param value Value to set for the icyController property.
     */
    public void setIcyController(@jakarta.annotation.Nullable final IntegrationAlarmWithIcyControllerAndMeterIcyController value) {
        this.icyController = value;
    }
    /**
     * Sets the icyControllerId property value. The icyControllerId property
     * @param value Value to set for the icyControllerId property.
     */
    public void setIcyControllerId(@jakarta.annotation.Nullable final String value) {
        this.icyControllerId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the message property value. The message property
     * @param value Value to set for the message property.
     */
    public void setMessage(@jakarta.annotation.Nullable final String value) {
        this.message = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Object value) {
        this.metadata = value;
    }
    /**
     * Sets the meter property value. Only in the response when the request has `include=meter`.
     * @param value Value to set for the meter property.
     */
    public void setMeter(@jakarta.annotation.Nullable final IntegrationAlarmWithIcyControllerAndMeterMeter value) {
        this.meter = value;
    }
    /**
     * Sets the meterId property value. The meterId property
     * @param value Value to set for the meterId property.
     */
    public void setMeterId(@jakarta.annotation.Nullable final String value) {
        this.meterId = value;
    }
    /**
     * Sets the resolvedAt property value. The resolvedAt property
     * @param value Value to set for the resolvedAt property.
     */
    public void setResolvedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.resolvedAt = value;
    }
    /**
     * Sets the startedAt property value. The startedAt property
     * @param value Value to set for the startedAt property.
     */
    public void setStartedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.startedAt = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
