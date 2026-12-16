package eu.tillor.sdk.generated.orgs.item.tasks.timetracker;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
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
    private TimeTrackerPutRequestBodyNote note;
    /**
     * The runningSince property
     */
    private TimeTrackerPutRequestBodyRunningSince runningSince;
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
        deserializerMap.put("note", (n) -> { this.setNote(n.getObjectValue(TimeTrackerPutRequestBodyNote::createFromDiscriminatorValue)); });
        deserializerMap.put("runningSince", (n) -> { this.setRunningSince(n.getObjectValue(TimeTrackerPutRequestBodyRunningSince::createFromDiscriminatorValue)); });
        deserializerMap.put("taskId", (n) -> { this.setTaskId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the note property value. The note property
     * @return a {@link TimeTrackerPutRequestBodyNote}
     */
    @jakarta.annotation.Nullable
    public TimeTrackerPutRequestBodyNote getNote() {
        return this.note;
    }
    /**
     * Gets the runningSince property value. The runningSince property
     * @return a {@link TimeTrackerPutRequestBodyRunningSince}
     */
    @jakarta.annotation.Nullable
    public TimeTrackerPutRequestBodyRunningSince getRunningSince() {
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
        writer.writeObjectValue("note", this.getNote());
        writer.writeObjectValue("runningSince", this.getRunningSince());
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
    public void setNote(@jakarta.annotation.Nullable final TimeTrackerPutRequestBodyNote value) {
        this.note = value;
    }
    /**
     * Sets the runningSince property value. The runningSince property
     * @param value Value to set for the runningSince property.
     */
    public void setRunningSince(@jakarta.annotation.Nullable final TimeTrackerPutRequestBodyRunningSince value) {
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
     * Composed type wrapper for classes {@link String}, {@link TimeTrackerPutRequestBodyNoteMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TimeTrackerPutRequestBodyNote implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link TimeTrackerPutRequestBodyNoteMember1}
         */
        private TimeTrackerPutRequestBodyNoteMember1 timeTrackerPutRequestBodyNoteMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TimeTrackerPutRequestBodyNote}
         */
        @jakarta.annotation.Nonnull
        public static TimeTrackerPutRequestBodyNote createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TimeTrackerPutRequestBodyNote result = new TimeTrackerPutRequestBodyNote();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setTimeTrackerPutRequestBodyNoteMember1(new TimeTrackerPutRequestBodyNoteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTimeTrackerPutRequestBodyNoteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTimeTrackerPutRequestBodyNoteMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the timeTrackerPutRequestBody_noteMember1 property value. Composed type representation for type {@link TimeTrackerPutRequestBodyNoteMember1}
         * @return a {@link TimeTrackerPutRequestBodyNoteMember1}
         */
        @jakarta.annotation.Nullable
        public TimeTrackerPutRequestBodyNoteMember1 getTimeTrackerPutRequestBodyNoteMember1() {
            return this.timeTrackerPutRequestBodyNoteMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getTimeTrackerPutRequestBodyNoteMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the timeTrackerPutRequestBody_noteMember1 property value. Composed type representation for type {@link TimeTrackerPutRequestBodyNoteMember1}
         * @param value Value to set for the timeTrackerPutRequestBody_noteMember1 property.
         */
        public void setTimeTrackerPutRequestBodyNoteMember1(@jakarta.annotation.Nullable final TimeTrackerPutRequestBodyNoteMember1 value) {
            this.timeTrackerPutRequestBodyNoteMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Integer}, {@link TimeTrackerPutRequestBodyRunningSinceMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class TimeTrackerPutRequestBodyRunningSince implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link TimeTrackerPutRequestBodyRunningSinceMember1}
         */
        private TimeTrackerPutRequestBodyRunningSinceMember1 timeTrackerPutRequestBodyRunningSinceMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link TimeTrackerPutRequestBodyRunningSince}
         */
        @jakarta.annotation.Nonnull
        public static TimeTrackerPutRequestBodyRunningSince createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final TimeTrackerPutRequestBodyRunningSince result = new TimeTrackerPutRequestBodyRunningSince();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setTimeTrackerPutRequestBodyRunningSinceMember1(new TimeTrackerPutRequestBodyRunningSinceMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getTimeTrackerPutRequestBodyRunningSinceMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getTimeTrackerPutRequestBodyRunningSinceMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.integer;
        }
        /**
         * Gets the timeTrackerPutRequestBody_runningSinceMember1 property value. Composed type representation for type {@link TimeTrackerPutRequestBodyRunningSinceMember1}
         * @return a {@link TimeTrackerPutRequestBodyRunningSinceMember1}
         */
        @jakarta.annotation.Nullable
        public TimeTrackerPutRequestBodyRunningSinceMember1 getTimeTrackerPutRequestBodyRunningSinceMember1() {
            return this.timeTrackerPutRequestBodyRunningSinceMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getTimeTrackerPutRequestBodyRunningSinceMember1());
            }
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
        /**
         * Sets the timeTrackerPutRequestBody_runningSinceMember1 property value. Composed type representation for type {@link TimeTrackerPutRequestBodyRunningSinceMember1}
         * @param value Value to set for the timeTrackerPutRequestBody_runningSinceMember1 property.
         */
        public void setTimeTrackerPutRequestBodyRunningSinceMember1(@jakarta.annotation.Nullable final TimeTrackerPutRequestBodyRunningSinceMember1 value) {
            this.timeTrackerPutRequestBodyRunningSinceMember1 = value;
        }
    }
}
