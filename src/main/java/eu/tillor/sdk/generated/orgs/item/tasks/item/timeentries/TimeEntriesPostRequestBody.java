package eu.tillor.sdk.generated.orgs.item.tasks.item.timeentries;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TimeEntriesPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The minutes property
     */
    private Integer minutes;
    /**
     * The note property
     */
    private String note;
    /**
     * The seconds property
     */
    private Integer seconds;
    /**
     * The spentOn property
     */
    private LocalDate spentOn;
    /**
     * Instantiates a new {@link TimeEntriesPostRequestBody} and sets the default values.
     */
    public TimeEntriesPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setSeconds(0);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TimeEntriesPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TimeEntriesPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TimeEntriesPostRequestBody();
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
        deserializerMap.put("minutes", (n) -> { this.setMinutes(n.getIntegerValue()); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getStringValue()); });
        deserializerMap.put("seconds", (n) -> { this.setSeconds(n.getIntegerValue()); });
        deserializerMap.put("spentOn", (n) -> { this.setSpentOn(n.getLocalDateValue()); });
        return deserializerMap;
    }
    /**
     * Gets the minutes property value. The minutes property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMinutes() {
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
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSeconds() {
        return this.seconds;
    }
    /**
     * Gets the spentOn property value. The spentOn property
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getSpentOn() {
        return this.spentOn;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("minutes", this.getMinutes());
        writer.writeStringValue("note", this.getNote());
        writer.writeIntegerValue("seconds", this.getSeconds());
        writer.writeLocalDateValue("spentOn", this.getSpentOn());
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
     * Sets the minutes property value. The minutes property
     * @param value Value to set for the minutes property.
     */
    public void setMinutes(@jakarta.annotation.Nullable final Integer value) {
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
    public void setSeconds(@jakarta.annotation.Nullable final Integer value) {
        this.seconds = value;
    }
    /**
     * Sets the spentOn property value. The spentOn property
     * @param value Value to set for the spentOn property.
     */
    public void setSpentOn(@jakarta.annotation.Nullable final LocalDate value) {
        this.spentOn = value;
    }
}
