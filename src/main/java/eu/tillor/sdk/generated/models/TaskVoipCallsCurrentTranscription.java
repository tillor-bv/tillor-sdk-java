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
public class TaskVoipCallsCurrentTranscription implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The currentSummary property
     */
    private TaskVoipCallsCurrentTranscriptionCurrentSummary currentSummary;
    /**
     * The id property
     */
    private String id;
    /**
     * The model property
     */
    private String model;
    /**
     * The provider property
     */
    private TaskVoipCallsCurrentTranscriptionProvider provider;
    /**
     * The speech property
     */
    private Object speech;
    /**
     * The status property
     */
    private TaskVoipCallsCurrentTranscriptionStatus status;
    /**
     * The text property
     */
    private String text;
    /**
     * Instantiates a new {@link TaskVoipCallsCurrentTranscription} and sets the default values.
     */
    public TaskVoipCallsCurrentTranscription() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskVoipCallsCurrentTranscription}
     */
    @jakarta.annotation.Nonnull
    public static TaskVoipCallsCurrentTranscription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskVoipCallsCurrentTranscription();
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
     * Gets the currentSummary property value. The currentSummary property
     * @return a {@link TaskVoipCallsCurrentTranscriptionCurrentSummary}
     */
    @jakarta.annotation.Nullable
    public TaskVoipCallsCurrentTranscriptionCurrentSummary getCurrentSummary() {
        return this.currentSummary;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currentSummary", (n) -> { this.setCurrentSummary(n.getObjectValue(TaskVoipCallsCurrentTranscriptionCurrentSummary::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("model", (n) -> { this.setModel(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(TaskVoipCallsCurrentTranscriptionProvider::forValue)); });
        deserializerMap.put("speech", (n) -> { this.setSpeech(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(TaskVoipCallsCurrentTranscriptionStatus::forValue)); });
        deserializerMap.put("text", (n) -> { this.setText(n.getStringValue()); });
        return deserializerMap;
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
     * Gets the model property value. The model property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getModel() {
        return this.model;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link TaskVoipCallsCurrentTranscriptionProvider}
     */
    @jakarta.annotation.Nullable
    public TaskVoipCallsCurrentTranscriptionProvider getProvider() {
        return this.provider;
    }
    /**
     * Gets the speech property value. The speech property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getSpeech() {
        return this.speech;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link TaskVoipCallsCurrentTranscriptionStatus}
     */
    @jakarta.annotation.Nullable
    public TaskVoipCallsCurrentTranscriptionStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the text property value. The text property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getText() {
        return this.text;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("currentSummary", this.getCurrentSummary());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("model", this.getModel());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeObjectValue("speech", eu.tillor.sdk.internal.Json.toNode(this.getSpeech()));
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("text", this.getText());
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
     * Sets the currentSummary property value. The currentSummary property
     * @param value Value to set for the currentSummary property.
     */
    public void setCurrentSummary(@jakarta.annotation.Nullable final TaskVoipCallsCurrentTranscriptionCurrentSummary value) {
        this.currentSummary = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the model property value. The model property
     * @param value Value to set for the model property.
     */
    public void setModel(@jakarta.annotation.Nullable final String value) {
        this.model = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final TaskVoipCallsCurrentTranscriptionProvider value) {
        this.provider = value;
    }
    /**
     * Sets the speech property value. The speech property
     * @param value Value to set for the speech property.
     */
    public void setSpeech(@jakarta.annotation.Nullable final Object value) {
        this.speech = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final TaskVoipCallsCurrentTranscriptionStatus value) {
        this.status = value;
    }
    /**
     * Sets the text property value. The text property
     * @param value Value to set for the text property.
     */
    public void setText(@jakarta.annotation.Nullable final String value) {
        this.text = value;
    }
}
