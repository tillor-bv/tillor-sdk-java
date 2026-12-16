package eu.tillor.sdk.generated.orgs.item.tasks.timetracker;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TimeTrackerDeleteResponse implements AdditionalDataHolder, Parsable {
    /**
     * The accumulatedMs property
     */
    private Double accumulatedMs;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The id property
     */
    private String id;
    /**
     * The note property
     */
    private String note;
    /**
     * The runningSince property
     */
    private OffsetDateTime runningSince;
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
    private TimeTrackerDeleteResponseUser user;
    /**
     * The userId property
     */
    private String userId;
    /**
     * Instantiates a new {@link TimeTrackerDeleteResponse} and sets the default values.
     */
    public TimeTrackerDeleteResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TimeTrackerDeleteResponse}
     */
    @jakarta.annotation.Nonnull
    public static TimeTrackerDeleteResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TimeTrackerDeleteResponse();
    }
    /**
     * Gets the accumulatedMs property value. The accumulatedMs property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAccumulatedMs() {
        return this.accumulatedMs;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("accumulatedMs", (n) -> { this.setAccumulatedMs(n.getDoubleValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("runningSince", (n) -> { this.setRunningSince(n.getOffsetDateTimeValue()); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("user", (n) -> { this.setUser(n.getObjectValue(TimeTrackerDeleteResponseUser::createFromDiscriminatorValue)); });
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
     * Gets the note property value. The note property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNote() {
        return this.note;
    }
    /**
     * Gets the runningSince property value. The runningSince property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getRunningSince() {
        return this.runningSince;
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
     * @return a {@link TimeTrackerDeleteResponseUser}
     */
    @jakarta.annotation.Nullable
    public TimeTrackerDeleteResponseUser getUser() {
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
        writer.writeDoubleValue("accumulatedMs", this.getAccumulatedMs());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("note", this.getNote());
        writer.writeOffsetDateTimeValue("runningSince", this.getRunningSince());
        writer.writeStringValue("taskId", this.getTaskId());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeObjectValue("user", this.getUser());
        writer.writeStringValue("userId", this.getUserId());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accumulatedMs property value. The accumulatedMs property
     * @param value Value to set for the accumulatedMs property.
     */
    public void setAccumulatedMs(@jakarta.annotation.Nullable final Double value) {
        this.accumulatedMs = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final String value) {
        this.note = value;
    }
    /**
     * Sets the runningSince property value. The runningSince property
     * @param value Value to set for the runningSince property.
     */
    public void setRunningSince(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.runningSince = value;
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
    public void setUser(@jakarta.annotation.Nullable final TimeTrackerDeleteResponseUser value) {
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
