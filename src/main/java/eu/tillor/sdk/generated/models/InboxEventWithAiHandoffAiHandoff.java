package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class InboxEventWithAiHandoffAiHandoff implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The arrivalDate property
     */
    private OffsetDateTime arrivalDate;
    /**
     * The assistantName property
     */
    private String assistantName;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The inboxEventId property
     */
    private String inboxEventId;
    /**
     * The intent property
     */
    private InboxEventWithAiHandoffAiHandoffIntent intent;
    /**
     * The procedureId property
     */
    private String procedureId;
    /**
     * The summary property
     */
    private String summary;
    /**
     * The threadId property
     */
    private String threadId;
    /**
     * The urgency property
     */
    private InboxEventWithAiHandoffAiHandoffUrgency urgency;
    /**
     * Instantiates a new {@link InboxEventWithAiHandoffAiHandoff} and sets the default values.
     */
    public InboxEventWithAiHandoffAiHandoff() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link InboxEventWithAiHandoffAiHandoff}
     */
    @jakarta.annotation.Nonnull
    public static InboxEventWithAiHandoffAiHandoff createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new InboxEventWithAiHandoffAiHandoff();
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
     * Gets the arrivalDate property value. The arrivalDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getArrivalDate() {
        return this.arrivalDate;
    }
    /**
     * Gets the assistantName property value. The assistantName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAssistantName() {
        return this.assistantName;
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("arrivalDate", (n) -> { this.setArrivalDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("assistantName", (n) -> { this.setAssistantName(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("inboxEventId", (n) -> { this.setInboxEventId(n.getStringValue()); });
        deserializerMap.put("intent", (n) -> { this.setIntent(n.getEnumValue(InboxEventWithAiHandoffAiHandoffIntent::forValue)); });
        deserializerMap.put("procedureId", (n) -> { this.setProcedureId(n.getStringValue()); });
        deserializerMap.put("summary", (n) -> { this.setSummary(n.getStringValue()); });
        deserializerMap.put("threadId", (n) -> { this.setThreadId(n.getStringValue()); });
        deserializerMap.put("urgency", (n) -> { this.setUrgency(n.getEnumValue(InboxEventWithAiHandoffAiHandoffUrgency::forValue)); });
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
     * Gets the inboxEventId property value. The inboxEventId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInboxEventId() {
        return this.inboxEventId;
    }
    /**
     * Gets the intent property value. The intent property
     * @return a {@link InboxEventWithAiHandoffAiHandoffIntent}
     */
    @jakarta.annotation.Nullable
    public InboxEventWithAiHandoffAiHandoffIntent getIntent() {
        return this.intent;
    }
    /**
     * Gets the procedureId property value. The procedureId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProcedureId() {
        return this.procedureId;
    }
    /**
     * Gets the summary property value. The summary property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSummary() {
        return this.summary;
    }
    /**
     * Gets the threadId property value. The threadId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getThreadId() {
        return this.threadId;
    }
    /**
     * Gets the urgency property value. The urgency property
     * @return a {@link InboxEventWithAiHandoffAiHandoffUrgency}
     */
    @jakarta.annotation.Nullable
    public InboxEventWithAiHandoffAiHandoffUrgency getUrgency() {
        return this.urgency;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("arrivalDate", this.getArrivalDate());
        writer.writeStringValue("assistantName", this.getAssistantName());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("inboxEventId", this.getInboxEventId());
        writer.writeEnumValue("intent", this.getIntent());
        writer.writeStringValue("procedureId", this.getProcedureId());
        writer.writeStringValue("summary", this.getSummary());
        writer.writeStringValue("threadId", this.getThreadId());
        writer.writeEnumValue("urgency", this.getUrgency());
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
     * Sets the arrivalDate property value. The arrivalDate property
     * @param value Value to set for the arrivalDate property.
     */
    public void setArrivalDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.arrivalDate = value;
    }
    /**
     * Sets the assistantName property value. The assistantName property
     * @param value Value to set for the assistantName property.
     */
    public void setAssistantName(@jakarta.annotation.Nullable final String value) {
        this.assistantName = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the inboxEventId property value. The inboxEventId property
     * @param value Value to set for the inboxEventId property.
     */
    public void setInboxEventId(@jakarta.annotation.Nullable final String value) {
        this.inboxEventId = value;
    }
    /**
     * Sets the intent property value. The intent property
     * @param value Value to set for the intent property.
     */
    public void setIntent(@jakarta.annotation.Nullable final InboxEventWithAiHandoffAiHandoffIntent value) {
        this.intent = value;
    }
    /**
     * Sets the procedureId property value. The procedureId property
     * @param value Value to set for the procedureId property.
     */
    public void setProcedureId(@jakarta.annotation.Nullable final String value) {
        this.procedureId = value;
    }
    /**
     * Sets the summary property value. The summary property
     * @param value Value to set for the summary property.
     */
    public void setSummary(@jakarta.annotation.Nullable final String value) {
        this.summary = value;
    }
    /**
     * Sets the threadId property value. The threadId property
     * @param value Value to set for the threadId property.
     */
    public void setThreadId(@jakarta.annotation.Nullable final String value) {
        this.threadId = value;
    }
    /**
     * Sets the urgency property value. The urgency property
     * @param value Value to set for the urgency property.
     */
    public void setUrgency(@jakarta.annotation.Nullable final InboxEventWithAiHandoffAiHandoffUrgency value) {
        this.urgency = value;
    }
}
