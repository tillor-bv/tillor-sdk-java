package eu.tillor.sdk.generated.orgs.item.thermostats.item.commands;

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
public class CommandsGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The attempts property
     */
    private Double attempts;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The createdById property
     */
    private String createdById;
    /**
     * The evidence property
     */
    private CommandsGetResponseItemsEvidence evidence;
    /**
     * The finishedAt property
     */
    private OffsetDateTime finishedAt;
    /**
     * The firstSentAt property
     */
    private OffsetDateTime firstSentAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The kind property
     */
    private CommandsGetResponseItemsKind kind;
    /**
     * The lastError property
     */
    private String lastError;
    /**
     * The lastSentAt property
     */
    private OffsetDateTime lastSentAt;
    /**
     * The nextAttemptAt property
     */
    private OffsetDateTime nextAttemptAt;
    /**
     * The parameters property
     */
    private Object parameters;
    /**
     * The payload property
     */
    private String payload;
    /**
     * The settingKey property
     */
    private String settingKey;
    /**
     * The status property
     */
    private CommandsGetResponseItemsStatus status;
    /**
     * Only in the response when the request has `include=thermostat`.
     */
    private CommandsGetResponseItemsThermostat thermostat;
    /**
     * The thermostatId property
     */
    private String thermostatId;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link CommandsGetResponseItems} and sets the default values.
     */
    public CommandsGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CommandsGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static CommandsGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CommandsGetResponseItems();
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
     * Gets the attempts property value. The attempts property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAttempts() {
        return this.attempts;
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
     * Gets the createdById property value. The createdById property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedById() {
        return this.createdById;
    }
    /**
     * Gets the evidence property value. The evidence property
     * @return a {@link CommandsGetResponseItemsEvidence}
     */
    @jakarta.annotation.Nullable
    public CommandsGetResponseItemsEvidence getEvidence() {
        return this.evidence;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("attempts", (n) -> { this.setAttempts(n.getDoubleValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("createdById", (n) -> { this.setCreatedById(n.getStringValue()); });
        deserializerMap.put("evidence", (n) -> { this.setEvidence(n.getEnumValue(CommandsGetResponseItemsEvidence::forValue)); });
        deserializerMap.put("finishedAt", (n) -> { this.setFinishedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("firstSentAt", (n) -> { this.setFirstSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(CommandsGetResponseItemsKind::forValue)); });
        deserializerMap.put("lastError", (n) -> { this.setLastError(n.getStringValue()); });
        deserializerMap.put("lastSentAt", (n) -> { this.setLastSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("nextAttemptAt", (n) -> { this.setNextAttemptAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("parameters", (n) -> { this.setParameters(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("payload", (n) -> { this.setPayload(n.getStringValue()); });
        deserializerMap.put("settingKey", (n) -> { this.setSettingKey(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(CommandsGetResponseItemsStatus::forValue)); });
        deserializerMap.put("thermostat", (n) -> { this.setThermostat(n.getObjectValue(CommandsGetResponseItemsThermostat::createFromDiscriminatorValue)); });
        deserializerMap.put("thermostatId", (n) -> { this.setThermostatId(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the finishedAt property value. The finishedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFinishedAt() {
        return this.finishedAt;
    }
    /**
     * Gets the firstSentAt property value. The firstSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getFirstSentAt() {
        return this.firstSentAt;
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
     * Gets the kind property value. The kind property
     * @return a {@link CommandsGetResponseItemsKind}
     */
    @jakarta.annotation.Nullable
    public CommandsGetResponseItemsKind getKind() {
        return this.kind;
    }
    /**
     * Gets the lastError property value. The lastError property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastError() {
        return this.lastError;
    }
    /**
     * Gets the lastSentAt property value. The lastSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSentAt() {
        return this.lastSentAt;
    }
    /**
     * Gets the nextAttemptAt property value. The nextAttemptAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getNextAttemptAt() {
        return this.nextAttemptAt;
    }
    /**
     * Gets the parameters property value. The parameters property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getParameters() {
        return this.parameters;
    }
    /**
     * Gets the payload property value. The payload property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPayload() {
        return this.payload;
    }
    /**
     * Gets the settingKey property value. The settingKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSettingKey() {
        return this.settingKey;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link CommandsGetResponseItemsStatus}
     */
    @jakarta.annotation.Nullable
    public CommandsGetResponseItemsStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the thermostat property value. Only in the response when the request has `include=thermostat`.
     * @return a {@link CommandsGetResponseItemsThermostat}
     */
    @jakarta.annotation.Nullable
    public CommandsGetResponseItemsThermostat getThermostat() {
        return this.thermostat;
    }
    /**
     * Gets the thermostatId property value. The thermostatId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getThermostatId() {
        return this.thermostatId;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("attempts", this.getAttempts());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("createdById", this.getCreatedById());
        writer.writeEnumValue("evidence", this.getEvidence());
        writer.writeOffsetDateTimeValue("finishedAt", this.getFinishedAt());
        writer.writeOffsetDateTimeValue("firstSentAt", this.getFirstSentAt());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("lastError", this.getLastError());
        writer.writeOffsetDateTimeValue("lastSentAt", this.getLastSentAt());
        writer.writeOffsetDateTimeValue("nextAttemptAt", this.getNextAttemptAt());
        writer.writeObjectValue("parameters", eu.tillor.sdk.internal.Json.toNode(this.getParameters()));
        writer.writeStringValue("payload", this.getPayload());
        writer.writeStringValue("settingKey", this.getSettingKey());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeObjectValue("thermostat", this.getThermostat());
        writer.writeStringValue("thermostatId", this.getThermostatId());
        writer.writeStringValue("type", this.getType());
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
     * Sets the attempts property value. The attempts property
     * @param value Value to set for the attempts property.
     */
    public void setAttempts(@jakarta.annotation.Nullable final Double value) {
        this.attempts = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the createdById property value. The createdById property
     * @param value Value to set for the createdById property.
     */
    public void setCreatedById(@jakarta.annotation.Nullable final String value) {
        this.createdById = value;
    }
    /**
     * Sets the evidence property value. The evidence property
     * @param value Value to set for the evidence property.
     */
    public void setEvidence(@jakarta.annotation.Nullable final CommandsGetResponseItemsEvidence value) {
        this.evidence = value;
    }
    /**
     * Sets the finishedAt property value. The finishedAt property
     * @param value Value to set for the finishedAt property.
     */
    public void setFinishedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.finishedAt = value;
    }
    /**
     * Sets the firstSentAt property value. The firstSentAt property
     * @param value Value to set for the firstSentAt property.
     */
    public void setFirstSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.firstSentAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final CommandsGetResponseItemsKind value) {
        this.kind = value;
    }
    /**
     * Sets the lastError property value. The lastError property
     * @param value Value to set for the lastError property.
     */
    public void setLastError(@jakarta.annotation.Nullable final String value) {
        this.lastError = value;
    }
    /**
     * Sets the lastSentAt property value. The lastSentAt property
     * @param value Value to set for the lastSentAt property.
     */
    public void setLastSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSentAt = value;
    }
    /**
     * Sets the nextAttemptAt property value. The nextAttemptAt property
     * @param value Value to set for the nextAttemptAt property.
     */
    public void setNextAttemptAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.nextAttemptAt = value;
    }
    /**
     * Sets the parameters property value. The parameters property
     * @param value Value to set for the parameters property.
     */
    public void setParameters(@jakarta.annotation.Nullable final Object value) {
        this.parameters = value;
    }
    /**
     * Sets the payload property value. The payload property
     * @param value Value to set for the payload property.
     */
    public void setPayload(@jakarta.annotation.Nullable final String value) {
        this.payload = value;
    }
    /**
     * Sets the settingKey property value. The settingKey property
     * @param value Value to set for the settingKey property.
     */
    public void setSettingKey(@jakarta.annotation.Nullable final String value) {
        this.settingKey = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final CommandsGetResponseItemsStatus value) {
        this.status = value;
    }
    /**
     * Sets the thermostat property value. Only in the response when the request has `include=thermostat`.
     * @param value Value to set for the thermostat property.
     */
    public void setThermostat(@jakarta.annotation.Nullable final CommandsGetResponseItemsThermostat value) {
        this.thermostat = value;
    }
    /**
     * Sets the thermostatId property value. The thermostatId property
     * @param value Value to set for the thermostatId property.
     */
    public void setThermostatId(@jakarta.annotation.Nullable final String value) {
        this.thermostatId = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
