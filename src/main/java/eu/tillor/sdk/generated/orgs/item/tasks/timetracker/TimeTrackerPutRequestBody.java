package eu.tillor.sdk.generated.orgs.item.tasks.timetracker;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TimeTrackerPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * The accumulatedMs property
     */
    private Integer accumulatedMs;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The note property
     */
    private String note;
    /**
     * The runningSince property
     */
    private Integer runningSince;
    /**
     * The taskId property
     */
    private String taskId;
    /**
     * Instantiates a new {@link TimeTrackerPutRequestBody} and sets the default values.
     */
    public TimeTrackerPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TimeTrackerPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TimeTrackerPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TimeTrackerPutRequestBody();
    }
    /**
     * Gets the accumulatedMs property value. The accumulatedMs property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAccumulatedMs() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("accumulatedMs", (n) -> { this.setAccumulatedMs(n.getIntegerValue()); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("runningSince", (n) -> { this.setRunningSince(n.getIntegerValue()); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        return deserializerMap;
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
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getRunningSince() {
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("accumulatedMs", this.getAccumulatedMs());
        writer.writeStringValue("note", this.getNote());
        writer.writeIntegerValue("runningSince", this.getRunningSince());
        writer.writeStringValue("taskId", this.getTaskId());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accumulatedMs property value. The accumulatedMs property
     * @param value Value to set for the accumulatedMs property.
     */
    public void setAccumulatedMs(@jakarta.annotation.Nullable final Integer value) {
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
    public void setRunningSince(@jakarta.annotation.Nullable final Integer value) {
        this.runningSince = value;
    }
    /**
     * Sets the taskId property value. The taskId property
     * @param value Value to set for the taskId property.
     */
    public void setTaskId(@jakarta.annotation.Nullable final String value) {
        this.taskId = value;
    }
}
