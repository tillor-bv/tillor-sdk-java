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
/**
 * Only in the response when the request has `include=currentTranscription`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class VoipCallWithRelationsCurrentTranscription implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The currentSummaryId property
     */
    private String currentSummaryId;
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
    private VoipCallWithRelationsCurrentTranscriptionProvider provider;
    /**
     * The speech property
     */
    private Object speech;
    /**
     * The status property
     */
    private VoipCallWithRelationsCurrentTranscriptionStatus status;
    /**
     * The text property
     */
    private String text;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The voipCallId property
     */
    private String voipCallId;
    /**
     * Instantiates a new {@link VoipCallWithRelationsCurrentTranscription} and sets the default values.
     */
    public VoipCallWithRelationsCurrentTranscription() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link VoipCallWithRelationsCurrentTranscription}
     */
    @jakarta.annotation.Nonnull
    public static VoipCallWithRelationsCurrentTranscription createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new VoipCallWithRelationsCurrentTranscription();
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
     * Gets the currentSummaryId property value. The currentSummaryId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrentSummaryId() {
        return this.currentSummaryId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currentSummaryId", (n) -> { this.setCurrentSummaryId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("model", (n) -> { this.setModel(n.getStringValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(VoipCallWithRelationsCurrentTranscriptionProvider::forValue)); });
        deserializerMap.put("speech", (n) -> { this.setSpeech(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(VoipCallWithRelationsCurrentTranscriptionStatus::forValue)); });
        deserializerMap.put("text", (n) -> { this.setText(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("voipCallId", (n) -> { this.setVoipCallId(n.getStringValue()); });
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
     * @return a {@link VoipCallWithRelationsCurrentTranscriptionProvider}
     */
    @jakarta.annotation.Nullable
    public VoipCallWithRelationsCurrentTranscriptionProvider getProvider() {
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
     * @return a {@link VoipCallWithRelationsCurrentTranscriptionStatus}
     */
    @jakarta.annotation.Nullable
    public VoipCallWithRelationsCurrentTranscriptionStatus getStatus() {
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
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the voipCallId property value. The voipCallId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVoipCallId() {
        return this.voipCallId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currentSummaryId", this.getCurrentSummaryId());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("model", this.getModel());
        writer.writeEnumValue("provider", this.getProvider());
        writer.writeObjectValue("speech", eu.tillor.sdk.internal.Json.toNode(this.getSpeech()));
        writer.writeEnumValue("status", this.getStatus());
        writer.writeStringValue("text", this.getText());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("voipCallId", this.getVoipCallId());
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
     * Sets the currentSummaryId property value. The currentSummaryId property
     * @param value Value to set for the currentSummaryId property.
     */
    public void setCurrentSummaryId(@jakarta.annotation.Nullable final String value) {
        this.currentSummaryId = value;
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
    public void setProvider(@jakarta.annotation.Nullable final VoipCallWithRelationsCurrentTranscriptionProvider value) {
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
    public void setStatus(@jakarta.annotation.Nullable final VoipCallWithRelationsCurrentTranscriptionStatus value) {
        this.status = value;
    }
    /**
     * Sets the text property value. The text property
     * @param value Value to set for the text property.
     */
    public void setText(@jakarta.annotation.Nullable final String value) {
        this.text = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the voipCallId property value. The voipCallId property
     * @param value Value to set for the voipCallId property.
     */
    public void setVoipCallId(@jakarta.annotation.Nullable final String value) {
        this.voipCallId = value;
    }
}
