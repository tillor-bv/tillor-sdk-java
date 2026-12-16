package eu.tillor.sdk.generated.orgs.item.inbox.threads.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.InboxEventWithAiHandoff;
import eu.tillor.sdk.generated.models.TaskWithRelations;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The aiAssistantMode property
     */
    private GetResponseAiAssistantMode aiAssistantMode;
    /**
     * The aiAssistantPausedUntil property
     */
    private OffsetDateTime aiAssistantPausedUntil;
    /**
     * The channel property
     */
    private GetResponseChannel channel;
    /**
     * Only in the response when the request has `include=contact`.
     */
    private GetResponseContact contact;
    /**
     * The contactId property
     */
    private String contactId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * Only in the response when the request has `include=customer`.
     */
    private GetResponseCustomer customer;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * Only in the response when the request has `include=events`.
     */
    private java.util.List<InboxEventWithAiHandoff> events;
    /**
     * The externalThreadId property
     */
    private String externalThreadId;
    /**
     * The hasUnread property
     */
    private Boolean hasUnread;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastInboundMessageAt property
     */
    private OffsetDateTime lastInboundMessageAt;
    /**
     * The lastMessageAt property
     */
    private OffsetDateTime lastMessageAt;
    /**
     * The lastMessageDirection property
     */
    private GetResponseLastMessageDirection lastMessageDirection;
    /**
     * The lastMessagePreview property
     */
    private String lastMessagePreview;
    /**
     * The participantAvatarS3Folder property
     */
    private String participantAvatarS3Folder;
    /**
     * The participantAvatarS3Key property
     */
    private String participantAvatarS3Key;
    /**
     * The participantCurrentPageUrl property
     */
    private String participantCurrentPageUrl;
    /**
     * The participantCustomFields property
     */
    private Object participantCustomFields;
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
     * The participantIpAddress property
     */
    private String participantIpAddress;
    /**
     * The participantLastSeenAt property
     */
    private OffsetDateTime participantLastSeenAt;
    /**
     * The participantLocale property
     */
    private String participantLocale;
    /**
     * The participantPhone property
     */
    private String participantPhone;
    /**
     * The participantTracingData property
     */
    private Object participantTracingData;
    /**
     * The participantTypingExpiresAt property
     */
    private OffsetDateTime participantTypingExpiresAt;
    /**
     * The participantUnreadFollowupEmailSentAt property
     */
    private OffsetDateTime participantUnreadFollowupEmailSentAt;
    /**
     * The participantUserAgent property
     */
    private String participantUserAgent;
    /**
     * The pinnedAt property
     */
    private OffsetDateTime pinnedAt;
    /**
     * The staffTypingExpiresAt property
     */
    private OffsetDateTime staffTypingExpiresAt;
    /**
     * The status property
     */
    private GetResponseStatus status;
    /**
     * Only in the response when the request has `include=tags`.
     */
    private java.util.List<GetResponseTags> tags;
    /**
     * Only in the response when the request has `include=tasks`.
     */
    private java.util.List<TaskWithRelations> tasks;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The whatsAppCanSendPaidMessages property
     */
    private Boolean whatsAppCanSendPaidMessages;
    /**
     * The whatsAppOutOfWindowTemplateConfigured property
     */
    private Boolean whatsAppOutOfWindowTemplateConfigured;
    /**
     * The whatsAppOutOfWindowTemplateStatus property
     */
    private GetResponseWhatsAppOutOfWindowTemplateStatus whatsAppOutOfWindowTemplateStatus;
    /**
     * Instantiates a new {@link GetResponse} and sets the default values.
     */
    public GetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetResponse}
     */
    @jakarta.annotation.Nonnull
    public static GetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetResponse();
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
     * Gets the aiAssistantMode property value. The aiAssistantMode property
     * @return a {@link GetResponseAiAssistantMode}
     */
    @jakarta.annotation.Nullable
    public GetResponseAiAssistantMode getAiAssistantMode() {
        return this.aiAssistantMode;
    }
    /**
     * Gets the aiAssistantPausedUntil property value. The aiAssistantPausedUntil property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getAiAssistantPausedUntil() {
        return this.aiAssistantPausedUntil;
    }
    /**
     * Gets the channel property value. The channel property
     * @return a {@link GetResponseChannel}
     */
    @jakarta.annotation.Nullable
    public GetResponseChannel getChannel() {
        return this.channel;
    }
    /**
     * Gets the contact property value. Only in the response when the request has `include=contact`.
     * @return a {@link GetResponseContact}
     */
    @jakarta.annotation.Nullable
    public GetResponseContact getContact() {
        return this.contact;
    }
    /**
     * Gets the contactId property value. The contactId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getContactId() {
        return this.contactId;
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
     * Gets the customer property value. Only in the response when the request has `include=customer`.
     * @return a {@link GetResponseCustomer}
     */
    @jakarta.annotation.Nullable
    public GetResponseCustomer getCustomer() {
        return this.customer;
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
     * Gets the events property value. Only in the response when the request has `include=events`.
     * @return a {@link java.util.List<InboxEventWithAiHandoff>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<InboxEventWithAiHandoff> getEvents() {
        return this.events;
    }
    /**
     * Gets the externalThreadId property value. The externalThreadId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalThreadId() {
        return this.externalThreadId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(40);
        deserializerMap.put("aiAssistantMode", (n) -> { this.setAiAssistantMode(n.getEnumValue(GetResponseAiAssistantMode::forValue)); });
        deserializerMap.put("aiAssistantPausedUntil", (n) -> { this.setAiAssistantPausedUntil(n.getOffsetDateTimeValue()); });
        deserializerMap.put("channel", (n) -> { this.setChannel(n.getEnumValue(GetResponseChannel::forValue)); });
        deserializerMap.put("contact", (n) -> { this.setContact(n.getObjectValue(GetResponseContact::createFromDiscriminatorValue)); });
        deserializerMap.put("contactId", (n) -> { this.setContactId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getObjectValue(GetResponseCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("events", (n) -> { this.setEvents(n.getCollectionOfObjectValues(InboxEventWithAiHandoff::createFromDiscriminatorValue)); });
        deserializerMap.put("externalThreadId", (n) -> { this.setExternalThreadId(n.getStringValue()); });
        deserializerMap.put("hasUnread", (n) -> { this.setHasUnread(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastInboundMessageAt", (n) -> { this.setLastInboundMessageAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastMessageAt", (n) -> { this.setLastMessageAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastMessageDirection", (n) -> { this.setLastMessageDirection(n.getEnumValue(GetResponseLastMessageDirection::forValue)); });
        deserializerMap.put("lastMessagePreview", (n) -> { this.setLastMessagePreview(n.getStringValue()); });
        deserializerMap.put("participantAvatarS3Folder", (n) -> { this.setParticipantAvatarS3Folder(n.getStringValue()); });
        deserializerMap.put("participantAvatarS3Key", (n) -> { this.setParticipantAvatarS3Key(n.getStringValue()); });
        deserializerMap.put("participantCurrentPageUrl", (n) -> { this.setParticipantCurrentPageUrl(n.getStringValue()); });
        deserializerMap.put("participantCustomFields", (n) -> { this.setParticipantCustomFields(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("participantDisplayName", (n) -> { this.setParticipantDisplayName(n.getStringValue()); });
        deserializerMap.put("participantEmail", (n) -> { this.setParticipantEmail(n.getStringValue()); });
        deserializerMap.put("participantExternalId", (n) -> { this.setParticipantExternalId(n.getStringValue()); });
        deserializerMap.put("participantIpAddress", (n) -> { this.setParticipantIpAddress(n.getStringValue()); });
        deserializerMap.put("participantLastSeenAt", (n) -> { this.setParticipantLastSeenAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("participantLocale", (n) -> { this.setParticipantLocale(n.getStringValue()); });
        deserializerMap.put("participantPhone", (n) -> { this.setParticipantPhone(n.getStringValue()); });
        deserializerMap.put("participantTracingData", (n) -> { this.setParticipantTracingData(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("participantTypingExpiresAt", (n) -> { this.setParticipantTypingExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("participantUnreadFollowupEmailSentAt", (n) -> { this.setParticipantUnreadFollowupEmailSentAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("participantUserAgent", (n) -> { this.setParticipantUserAgent(n.getStringValue()); });
        deserializerMap.put("pinnedAt", (n) -> { this.setPinnedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("staffTypingExpiresAt", (n) -> { this.setStaffTypingExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(GetResponseStatus::forValue)); });
        deserializerMap.put("tags", (n) -> { this.setTags(n.getCollectionOfObjectValues(GetResponseTags::createFromDiscriminatorValue)); });
        deserializerMap.put("tasks", (n) -> { this.setTasks(n.getCollectionOfObjectValues(TaskWithRelations::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("whatsAppCanSendPaidMessages", (n) -> { this.setWhatsAppCanSendPaidMessages(n.getBooleanValue()); });
        deserializerMap.put("whatsAppOutOfWindowTemplateConfigured", (n) -> { this.setWhatsAppOutOfWindowTemplateConfigured(n.getBooleanValue()); });
        deserializerMap.put("whatsAppOutOfWindowTemplateStatus", (n) -> { this.setWhatsAppOutOfWindowTemplateStatus(n.getEnumValue(GetResponseWhatsAppOutOfWindowTemplateStatus::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the hasUnread property value. The hasUnread property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasUnread() {
        return this.hasUnread;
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
     * Gets the lastInboundMessageAt property value. The lastInboundMessageAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastInboundMessageAt() {
        return this.lastInboundMessageAt;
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
     * Gets the lastMessageDirection property value. The lastMessageDirection property
     * @return a {@link GetResponseLastMessageDirection}
     */
    @jakarta.annotation.Nullable
    public GetResponseLastMessageDirection getLastMessageDirection() {
        return this.lastMessageDirection;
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
     * Gets the participantAvatarS3Folder property value. The participantAvatarS3Folder property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParticipantAvatarS3Folder() {
        return this.participantAvatarS3Folder;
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
     * Gets the participantCurrentPageUrl property value. The participantCurrentPageUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParticipantCurrentPageUrl() {
        return this.participantCurrentPageUrl;
    }
    /**
     * Gets the participantCustomFields property value. The participantCustomFields property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getParticipantCustomFields() {
        return this.participantCustomFields;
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
     * Gets the participantIpAddress property value. The participantIpAddress property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParticipantIpAddress() {
        return this.participantIpAddress;
    }
    /**
     * Gets the participantLastSeenAt property value. The participantLastSeenAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getParticipantLastSeenAt() {
        return this.participantLastSeenAt;
    }
    /**
     * Gets the participantLocale property value. The participantLocale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParticipantLocale() {
        return this.participantLocale;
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
     * Gets the participantTracingData property value. The participantTracingData property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getParticipantTracingData() {
        return this.participantTracingData;
    }
    /**
     * Gets the participantTypingExpiresAt property value. The participantTypingExpiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getParticipantTypingExpiresAt() {
        return this.participantTypingExpiresAt;
    }
    /**
     * Gets the participantUnreadFollowupEmailSentAt property value. The participantUnreadFollowupEmailSentAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getParticipantUnreadFollowupEmailSentAt() {
        return this.participantUnreadFollowupEmailSentAt;
    }
    /**
     * Gets the participantUserAgent property value. The participantUserAgent property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParticipantUserAgent() {
        return this.participantUserAgent;
    }
    /**
     * Gets the pinnedAt property value. The pinnedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPinnedAt() {
        return this.pinnedAt;
    }
    /**
     * Gets the staffTypingExpiresAt property value. The staffTypingExpiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getStaffTypingExpiresAt() {
        return this.staffTypingExpiresAt;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link GetResponseStatus}
     */
    @jakarta.annotation.Nullable
    public GetResponseStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the tags property value. Only in the response when the request has `include=tags`.
     * @return a {@link java.util.List<GetResponseTags>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<GetResponseTags> getTags() {
        return this.tags;
    }
    /**
     * Gets the tasks property value. Only in the response when the request has `include=tasks`.
     * @return a {@link java.util.List<TaskWithRelations>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<TaskWithRelations> getTasks() {
        return this.tasks;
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
     * Gets the whatsAppCanSendPaidMessages property value. The whatsAppCanSendPaidMessages property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getWhatsAppCanSendPaidMessages() {
        return this.whatsAppCanSendPaidMessages;
    }
    /**
     * Gets the whatsAppOutOfWindowTemplateConfigured property value. The whatsAppOutOfWindowTemplateConfigured property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getWhatsAppOutOfWindowTemplateConfigured() {
        return this.whatsAppOutOfWindowTemplateConfigured;
    }
    /**
     * Gets the whatsAppOutOfWindowTemplateStatus property value. The whatsAppOutOfWindowTemplateStatus property
     * @return a {@link GetResponseWhatsAppOutOfWindowTemplateStatus}
     */
    @jakarta.annotation.Nullable
    public GetResponseWhatsAppOutOfWindowTemplateStatus getWhatsAppOutOfWindowTemplateStatus() {
        return this.whatsAppOutOfWindowTemplateStatus;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("aiAssistantMode", this.getAiAssistantMode());
        writer.writeOffsetDateTimeValue("aiAssistantPausedUntil", this.getAiAssistantPausedUntil());
        writer.writeEnumValue("channel", this.getChannel());
        writer.writeObjectValue("contact", this.getContact());
        writer.writeStringValue("contactId", this.getContactId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeObjectValue("customer", this.getCustomer());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeCollectionOfObjectValues("events", this.getEvents());
        writer.writeStringValue("externalThreadId", this.getExternalThreadId());
        writer.writeBooleanValue("hasUnread", this.getHasUnread());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("lastInboundMessageAt", this.getLastInboundMessageAt());
        writer.writeOffsetDateTimeValue("lastMessageAt", this.getLastMessageAt());
        writer.writeEnumValue("lastMessageDirection", this.getLastMessageDirection());
        writer.writeStringValue("lastMessagePreview", this.getLastMessagePreview());
        writer.writeStringValue("participantAvatarS3Folder", this.getParticipantAvatarS3Folder());
        writer.writeStringValue("participantAvatarS3Key", this.getParticipantAvatarS3Key());
        writer.writeStringValue("participantCurrentPageUrl", this.getParticipantCurrentPageUrl());
        writer.writeObjectValue("participantCustomFields", eu.tillor.sdk.internal.Json.toNode(this.getParticipantCustomFields()));
        writer.writeStringValue("participantDisplayName", this.getParticipantDisplayName());
        writer.writeStringValue("participantEmail", this.getParticipantEmail());
        writer.writeStringValue("participantExternalId", this.getParticipantExternalId());
        writer.writeStringValue("participantIpAddress", this.getParticipantIpAddress());
        writer.writeOffsetDateTimeValue("participantLastSeenAt", this.getParticipantLastSeenAt());
        writer.writeStringValue("participantLocale", this.getParticipantLocale());
        writer.writeStringValue("participantPhone", this.getParticipantPhone());
        writer.writeObjectValue("participantTracingData", eu.tillor.sdk.internal.Json.toNode(this.getParticipantTracingData()));
        writer.writeOffsetDateTimeValue("participantTypingExpiresAt", this.getParticipantTypingExpiresAt());
        writer.writeOffsetDateTimeValue("participantUnreadFollowupEmailSentAt", this.getParticipantUnreadFollowupEmailSentAt());
        writer.writeStringValue("participantUserAgent", this.getParticipantUserAgent());
        writer.writeOffsetDateTimeValue("pinnedAt", this.getPinnedAt());
        writer.writeOffsetDateTimeValue("staffTypingExpiresAt", this.getStaffTypingExpiresAt());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeCollectionOfObjectValues("tags", this.getTags());
        writer.writeCollectionOfObjectValues("tasks", this.getTasks());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeBooleanValue("whatsAppCanSendPaidMessages", this.getWhatsAppCanSendPaidMessages());
        writer.writeBooleanValue("whatsAppOutOfWindowTemplateConfigured", this.getWhatsAppOutOfWindowTemplateConfigured());
        writer.writeEnumValue("whatsAppOutOfWindowTemplateStatus", this.getWhatsAppOutOfWindowTemplateStatus());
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
     * Sets the aiAssistantMode property value. The aiAssistantMode property
     * @param value Value to set for the aiAssistantMode property.
     */
    public void setAiAssistantMode(@jakarta.annotation.Nullable final GetResponseAiAssistantMode value) {
        this.aiAssistantMode = value;
    }
    /**
     * Sets the aiAssistantPausedUntil property value. The aiAssistantPausedUntil property
     * @param value Value to set for the aiAssistantPausedUntil property.
     */
    public void setAiAssistantPausedUntil(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.aiAssistantPausedUntil = value;
    }
    /**
     * Sets the channel property value. The channel property
     * @param value Value to set for the channel property.
     */
    public void setChannel(@jakarta.annotation.Nullable final GetResponseChannel value) {
        this.channel = value;
    }
    /**
     * Sets the contact property value. Only in the response when the request has `include=contact`.
     * @param value Value to set for the contact property.
     */
    public void setContact(@jakarta.annotation.Nullable final GetResponseContact value) {
        this.contact = value;
    }
    /**
     * Sets the contactId property value. The contactId property
     * @param value Value to set for the contactId property.
     */
    public void setContactId(@jakarta.annotation.Nullable final String value) {
        this.contactId = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the customer property value. Only in the response when the request has `include=customer`.
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final GetResponseCustomer value) {
        this.customer = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the events property value. Only in the response when the request has `include=events`.
     * @param value Value to set for the events property.
     */
    public void setEvents(@jakarta.annotation.Nullable final java.util.List<InboxEventWithAiHandoff> value) {
        this.events = value;
    }
    /**
     * Sets the externalThreadId property value. The externalThreadId property
     * @param value Value to set for the externalThreadId property.
     */
    public void setExternalThreadId(@jakarta.annotation.Nullable final String value) {
        this.externalThreadId = value;
    }
    /**
     * Sets the hasUnread property value. The hasUnread property
     * @param value Value to set for the hasUnread property.
     */
    public void setHasUnread(@jakarta.annotation.Nullable final Boolean value) {
        this.hasUnread = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastInboundMessageAt property value. The lastInboundMessageAt property
     * @param value Value to set for the lastInboundMessageAt property.
     */
    public void setLastInboundMessageAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastInboundMessageAt = value;
    }
    /**
     * Sets the lastMessageAt property value. The lastMessageAt property
     * @param value Value to set for the lastMessageAt property.
     */
    public void setLastMessageAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastMessageAt = value;
    }
    /**
     * Sets the lastMessageDirection property value. The lastMessageDirection property
     * @param value Value to set for the lastMessageDirection property.
     */
    public void setLastMessageDirection(@jakarta.annotation.Nullable final GetResponseLastMessageDirection value) {
        this.lastMessageDirection = value;
    }
    /**
     * Sets the lastMessagePreview property value. The lastMessagePreview property
     * @param value Value to set for the lastMessagePreview property.
     */
    public void setLastMessagePreview(@jakarta.annotation.Nullable final String value) {
        this.lastMessagePreview = value;
    }
    /**
     * Sets the participantAvatarS3Folder property value. The participantAvatarS3Folder property
     * @param value Value to set for the participantAvatarS3Folder property.
     */
    public void setParticipantAvatarS3Folder(@jakarta.annotation.Nullable final String value) {
        this.participantAvatarS3Folder = value;
    }
    /**
     * Sets the participantAvatarS3Key property value. The participantAvatarS3Key property
     * @param value Value to set for the participantAvatarS3Key property.
     */
    public void setParticipantAvatarS3Key(@jakarta.annotation.Nullable final String value) {
        this.participantAvatarS3Key = value;
    }
    /**
     * Sets the participantCurrentPageUrl property value. The participantCurrentPageUrl property
     * @param value Value to set for the participantCurrentPageUrl property.
     */
    public void setParticipantCurrentPageUrl(@jakarta.annotation.Nullable final String value) {
        this.participantCurrentPageUrl = value;
    }
    /**
     * Sets the participantCustomFields property value. The participantCustomFields property
     * @param value Value to set for the participantCustomFields property.
     */
    public void setParticipantCustomFields(@jakarta.annotation.Nullable final Object value) {
        this.participantCustomFields = value;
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
     * Sets the participantIpAddress property value. The participantIpAddress property
     * @param value Value to set for the participantIpAddress property.
     */
    public void setParticipantIpAddress(@jakarta.annotation.Nullable final String value) {
        this.participantIpAddress = value;
    }
    /**
     * Sets the participantLastSeenAt property value. The participantLastSeenAt property
     * @param value Value to set for the participantLastSeenAt property.
     */
    public void setParticipantLastSeenAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.participantLastSeenAt = value;
    }
    /**
     * Sets the participantLocale property value. The participantLocale property
     * @param value Value to set for the participantLocale property.
     */
    public void setParticipantLocale(@jakarta.annotation.Nullable final String value) {
        this.participantLocale = value;
    }
    /**
     * Sets the participantPhone property value. The participantPhone property
     * @param value Value to set for the participantPhone property.
     */
    public void setParticipantPhone(@jakarta.annotation.Nullable final String value) {
        this.participantPhone = value;
    }
    /**
     * Sets the participantTracingData property value. The participantTracingData property
     * @param value Value to set for the participantTracingData property.
     */
    public void setParticipantTracingData(@jakarta.annotation.Nullable final Object value) {
        this.participantTracingData = value;
    }
    /**
     * Sets the participantTypingExpiresAt property value. The participantTypingExpiresAt property
     * @param value Value to set for the participantTypingExpiresAt property.
     */
    public void setParticipantTypingExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.participantTypingExpiresAt = value;
    }
    /**
     * Sets the participantUnreadFollowupEmailSentAt property value. The participantUnreadFollowupEmailSentAt property
     * @param value Value to set for the participantUnreadFollowupEmailSentAt property.
     */
    public void setParticipantUnreadFollowupEmailSentAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.participantUnreadFollowupEmailSentAt = value;
    }
    /**
     * Sets the participantUserAgent property value. The participantUserAgent property
     * @param value Value to set for the participantUserAgent property.
     */
    public void setParticipantUserAgent(@jakarta.annotation.Nullable final String value) {
        this.participantUserAgent = value;
    }
    /**
     * Sets the pinnedAt property value. The pinnedAt property
     * @param value Value to set for the pinnedAt property.
     */
    public void setPinnedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.pinnedAt = value;
    }
    /**
     * Sets the staffTypingExpiresAt property value. The staffTypingExpiresAt property
     * @param value Value to set for the staffTypingExpiresAt property.
     */
    public void setStaffTypingExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.staffTypingExpiresAt = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final GetResponseStatus value) {
        this.status = value;
    }
    /**
     * Sets the tags property value. Only in the response when the request has `include=tags`.
     * @param value Value to set for the tags property.
     */
    public void setTags(@jakarta.annotation.Nullable final java.util.List<GetResponseTags> value) {
        this.tags = value;
    }
    /**
     * Sets the tasks property value. Only in the response when the request has `include=tasks`.
     * @param value Value to set for the tasks property.
     */
    public void setTasks(@jakarta.annotation.Nullable final java.util.List<TaskWithRelations> value) {
        this.tasks = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the whatsAppCanSendPaidMessages property value. The whatsAppCanSendPaidMessages property
     * @param value Value to set for the whatsAppCanSendPaidMessages property.
     */
    public void setWhatsAppCanSendPaidMessages(@jakarta.annotation.Nullable final Boolean value) {
        this.whatsAppCanSendPaidMessages = value;
    }
    /**
     * Sets the whatsAppOutOfWindowTemplateConfigured property value. The whatsAppOutOfWindowTemplateConfigured property
     * @param value Value to set for the whatsAppOutOfWindowTemplateConfigured property.
     */
    public void setWhatsAppOutOfWindowTemplateConfigured(@jakarta.annotation.Nullable final Boolean value) {
        this.whatsAppOutOfWindowTemplateConfigured = value;
    }
    /**
     * Sets the whatsAppOutOfWindowTemplateStatus property value. The whatsAppOutOfWindowTemplateStatus property
     * @param value Value to set for the whatsAppOutOfWindowTemplateStatus property.
     */
    public void setWhatsAppOutOfWindowTemplateStatus(@jakarta.annotation.Nullable final GetResponseWhatsAppOutOfWindowTemplateStatus value) {
        this.whatsAppOutOfWindowTemplateStatus = value;
    }
}
