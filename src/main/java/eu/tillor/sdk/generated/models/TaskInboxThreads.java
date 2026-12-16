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
public class TaskInboxThreads implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The channel property
     */
    private TaskInboxThreadsChannel channel;
    /**
     * The contact property
     */
    private TaskInboxThreadsContact contact;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastMessageAt property
     */
    private OffsetDateTime lastMessageAt;
    /**
     * The lastMessagePreview property
     */
    private String lastMessagePreview;
    /**
     * The participantAvatarS3Key property
     */
    private String participantAvatarS3Key;
    /**
     * The participantDisplayName property
     */
    private String participantDisplayName;
    /**
     * The participantEmail property
     */
    private String participantEmail;
    /**
     * The participantExternalId property
     */
    private String participantExternalId;
    /**
     * The participantPhone property
     */
    private String participantPhone;
    /**
     * Instantiates a new {@link TaskInboxThreads} and sets the default values.
     */
    public TaskInboxThreads() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskInboxThreads}
     */
    @jakarta.annotation.Nonnull
    public static TaskInboxThreads createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskInboxThreads();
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
     * Gets the channel property value. The channel property
     * @return a {@link TaskInboxThreadsChannel}
     */
    @jakarta.annotation.Nullable
    public TaskInboxThreadsChannel getChannel() {
        return this.channel;
    }
    /**
     * Gets the contact property value. The contact property
     * @return a {@link TaskInboxThreadsContact}
     */
    @jakarta.annotation.Nullable
    public TaskInboxThreadsContact getContact() {
        return this.contact;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(TaskInboxThreadsChannel::forValue)); });
        deserializerMap.put("contact", (n) -> { this.setContact(n.getObjectValue(TaskInboxThreadsContact::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastMessageAt", (n) -> { this.setLastMessageAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastMessagePreview", (n) -> { this.setLastMessagePreview(n.getStringValue()); });
        deserializerMap.put("participantAvatarS3Key", (n) -> { this.setParticipantAvatarS3Key(n.getStringValue()); });
        deserializerMap.put("participantDisplayName", (n) -> { this.setParticipantDisplayName(n.getStringValue()); });
        deserializerMap.put("participantEmail", (n) -> { this.setParticipantEmail(n.getStringValue()); });
        deserializerMap.put("participantExternalId", (n) -> { this.setParticipantExternalId(n.getStringValue()); });
        deserializerMap.put("participantPhone", (n) -> { this.setParticipantPhone(n.getStringValue()); });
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
     * Gets the lastMessageAt property value. The lastMessageAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastMessageAt() {
        return this.lastMessageAt;
    }
    /**
     * Gets the lastMessagePreview property value. The lastMessagePreview property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastMessagePreview() {
        return this.lastMessagePreview;
    }
    /**
     * Gets the participantAvatarS3Key property value. The participantAvatarS3Key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParticipantAvatarS3Key() {
        return this.participantAvatarS3Key;
    }
    /**
     * Gets the participantDisplayName property value. The participantDisplayName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParticipantDisplayName() {
        return this.participantDisplayName;
    }
    /**
     * Gets the participantEmail property value. The participantEmail property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParticipantEmail() {
        return this.participantEmail;
    }
    /**
     * Gets the participantExternalId property value. The participantExternalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParticipantExternalId() {
        return this.participantExternalId;
    }
    /**
     * Gets the participantPhone property value. The participantPhone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParticipantPhone() {
        return this.participantPhone;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeObjectValue("contact", this.getContact());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("lastMessageAt", this.getLastMessageAt());
        writer.writeStringValue("lastMessagePreview", this.getLastMessagePreview());
        writer.writeStringValue("participantAvatarS3Key", this.getParticipantAvatarS3Key());
        writer.writeStringValue("participantDisplayName", this.getParticipantDisplayName());
        writer.writeStringValue("participantEmail", this.getParticipantEmail());
        writer.writeStringValue("participantExternalId", this.getParticipantExternalId());
        writer.writeStringValue("participantPhone", this.getParticipantPhone());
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
     * Sets the channel property value. The channel property
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final TaskInboxThreadsChannel value) {
        this.channel = value;
    }
    /**
     * Sets the contact property value. The contact property
     * @param value Value to set for the contact property.
     */
    public void setContact(@jakarta.annotation.Nullable final TaskInboxThreadsContact value) {
        this.contact = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastMessageAt property value. The lastMessageAt property
     * @param value Value to set for the lastMessageAt property.
     */
    public void setLastMessageAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastMessageAt = value;
    }
    /**
     * Sets the lastMessagePreview property value. The lastMessagePreview property
     * @param value Value to set for the lastMessagePreview property.
     */
    public void setLastMessagePreview(@jakarta.annotation.Nullable final String value) {
        this.lastMessagePreview = value;
    }
    /**
     * Sets the participantAvatarS3Key property value. The participantAvatarS3Key property
     * @param value Value to set for the participantAvatarS3Key property.
     */
    public void setParticipantAvatarS3Key(@jakarta.annotation.Nullable final String value) {
        this.participantAvatarS3Key = value;
    }
    /**
     * Sets the participantDisplayName property value. The participantDisplayName property
     * @param value Value to set for the participantDisplayName property.
     */
    public void setParticipantDisplayName(@jakarta.annotation.Nullable final String value) {
        this.participantDisplayName = value;
    }
    /**
     * Sets the participantEmail property value. The participantEmail property
     * @param value Value to set for the participantEmail property.
     */
    public void setParticipantEmail(@jakarta.annotation.Nullable final String value) {
        this.participantEmail = value;
    }
    /**
     * Sets the participantExternalId property value. The participantExternalId property
     * @param value Value to set for the participantExternalId property.
     */
    public void setParticipantExternalId(@jakarta.annotation.Nullable final String value) {
        this.participantExternalId = value;
    }
    /**
     * Sets the participantPhone property value. The participantPhone property
     * @param value Value to set for the participantPhone property.
     */
    public void setParticipantPhone(@jakarta.annotation.Nullable final String value) {
        this.participantPhone = value;
    }
}
