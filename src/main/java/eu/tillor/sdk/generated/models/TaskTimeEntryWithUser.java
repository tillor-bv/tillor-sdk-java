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
public class TaskTimeEntryWithUser implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The minutes property
     */
    private Double minutes;
    /**
     * The note property
     */
    private String note;
    /**
     * The seconds property
     */
    private Double seconds;
    /**
     * The spentOn property
     */
    private OffsetDateTime spentOn;
    /**
     * The taskId property
     */
    private String taskId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The user property
     */
    private TaskTimeEntryWithUserUser user;
    /**
     * The userId property
     */
    private String userId;
    /**
     * Instantiates a new {@link TaskTimeEntryWithUser} and sets the default values.
     */
    public TaskTimeEntryWithUser() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TaskTimeEntryWithUser}
     */
    @jakarta.annotation.Nonnull
    public static TaskTimeEntryWithUser createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TaskTimeEntryWithUser();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("minutes", (n) -> { this.setMinutes(n.getDoubleValue()); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("seconds", (n) -> { this.setSeconds(n.getDoubleValue()); });
        deserializerMap.put("spentOn", (n) -> { this.setSpentOn(n.getOffsetDateTimeValue()); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("user", (n) -> { this.setUser(n.getObjectValue(TaskTimeEntryWithUserUser::createFromDiscriminatorValue)); });
        deserializerMap.put("userId", (n) -> { this.setUserId(n.getStringValue()); });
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
     * Gets the minutes property value. The minutes property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMinutes() {
        return this.minutes;
    }
    /**
     * Gets the note property value. The note property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNote() {
        return this.note;
    }
    /**
     * Gets the seconds property value. The seconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSeconds() {
        return this.seconds;
    }
    /**
     * Gets the spentOn property value. The spentOn property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getSpentOn() {
        return this.spentOn;
    }
    /**
     * Gets the taskId property value. The taskId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTaskId() {
        return this.taskId;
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
     * Gets the user property value. The user property
     * @return a {@link TaskTimeEntryWithUserUser}
     */
    @jakarta.annotation.Nullable
    public TaskTimeEntryWithUserUser getUser() {
        return this.user;
    }
    /**
     * Gets the userId property value. The userId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUserId() {
        return this.userId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeDoubleValue("minutes", this.getMinutes());
        writer.writeStringValue("note", this.getNote());
        writer.writeDoubleValue("seconds", this.getSeconds());
        writer.writeOffsetDateTimeValue("spentOn", this.getSpentOn());
        writer.writeStringValue("taskId", this.getTaskId());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeObjectValue("user", this.getUser());
        writer.writeStringValue("userId", this.getUserId());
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
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the minutes property value. The minutes property
     * @param value Value to set for the minutes property.
     */
    public void setMinutes(@jakarta.annotation.Nullable final Double value) {
        this.minutes = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final String value) {
        this.note = value;
    }
    /**
     * Sets the seconds property value. The seconds property
     * @param value Value to set for the seconds property.
     */
    public void setSeconds(@jakarta.annotation.Nullable final Double value) {
        this.seconds = value;
    }
    /**
     * Sets the spentOn property value. The spentOn property
     * @param value Value to set for the spentOn property.
     */
    public void setSpentOn(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.spentOn = value;
    }
    /**
     * Sets the taskId property value. The taskId property
     * @param value Value to set for the taskId property.
     */
    public void setTaskId(@jakarta.annotation.Nullable final String value) {
        this.taskId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the user property value. The user property
     * @param value Value to set for the user property.
     */
    public void setUser(@jakarta.annotation.Nullable final TaskTimeEntryWithUserUser value) {
        this.user = value;
    }
    /**
     * Sets the userId property value. The userId property
     * @param value Value to set for the userId property.
     */
    public void setUserId(@jakarta.annotation.Nullable final String value) {
        this.userId = value;
    }
}
