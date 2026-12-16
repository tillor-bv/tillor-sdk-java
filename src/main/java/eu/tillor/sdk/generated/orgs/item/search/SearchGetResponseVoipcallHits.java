package eu.tillor.sdk.generated.orgs.item.search;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SearchGetResponseVoipcallHits implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The contactId property
     */
    private String contactId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The currentTranscriptionId property
     */
    private String currentTranscriptionId;
    /**
     * The customerId property
     */
    private String customerId;
    /**
     * The description property
     */
    private String description;
    /**
     * The direction property
     */
    private SearchGetResponseVoipcallHitsDirection direction;
    /**
     * The duration property
     */
    private Double duration;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * The from property
     */
    private String from;
    /**
     * The id property
     */
    private String id;
    /**
     * The maybeCallerName property
     */
    private String maybeCallerName;
    /**
     * The recordingS3Path property
     */
    private String recordingS3Path;
    /**
     * The recordingStatus property
     */
    private SearchGetResponseVoipcallHitsRecordingStatus recordingStatus;
    /**
     * The score property
     */
    private Double score;
    /**
     * The state property
     */
    private SearchGetResponseVoipcallHitsState state;
    /**
     * The title property
     */
    private String title;
    /**
     * The to property
     */
    private String to;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link SearchGetResponseVoipcallHits} and sets the default values.
     */
    public SearchGetResponseVoipcallHits() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SearchGetResponseVoipcallHits}
     */
    @jakarta.annotation.Nonnull
    public static SearchGetResponseVoipcallHits createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SearchGetResponseVoipcallHits();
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
     * Gets the currentTranscriptionId property value. The currentTranscriptionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrentTranscriptionId() {
        return this.currentTranscriptionId;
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
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the direction property value. The direction property
     * @return a {@link SearchGetResponseVoipcallHitsDirection}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseVoipcallHitsDirection getDirection() {
        return this.direction;
    }
    /**
     * Gets the duration property value. The duration property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDuration() {
        return this.duration;
    }
    /**
     * Gets the externalId property value. The externalId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExternalId() {
        return this.externalId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(19);
        deserializerMap.put("contactId", (n) -> { this.setContactId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currentTranscriptionId", (n) -> { this.setCurrentTranscriptionId(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("direction", (n) -> { this.setDirection(n.getEnumValue(SearchGetResponseVoipcallHitsDirection::forValue)); });
        deserializerMap.put("duration", (n) -> { this.setDuration(n.getDoubleValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("from", (n) -> { this.setFrom(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("maybeCallerName", (n) -> { this.setMaybeCallerName(n.getStringValue()); });
        deserializerMap.put("recordingS3Path", (n) -> { this.setRecordingS3Path(n.getStringValue()); });
        deserializerMap.put("recordingStatus", (n) -> { this.setRecordingStatus(n.getEnumValue(SearchGetResponseVoipcallHitsRecordingStatus::forValue)); });
        deserializerMap.put("score", (n) -> { this.setScore(n.getDoubleValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getEnumValue(SearchGetResponseVoipcallHitsState::forValue)); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("to", (n) -> { this.setTo(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the from property value. The from property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFrom() {
        return this.from;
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
     * Gets the maybeCallerName property value. The maybeCallerName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMaybeCallerName() {
        return this.maybeCallerName;
    }
    /**
     * Gets the recordingS3Path property value. The recordingS3Path property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRecordingS3Path() {
        return this.recordingS3Path;
    }
    /**
     * Gets the recordingStatus property value. The recordingStatus property
     * @return a {@link SearchGetResponseVoipcallHitsRecordingStatus}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseVoipcallHitsRecordingStatus getRecordingStatus() {
        return this.recordingStatus;
    }
    /**
     * Gets the score property value. The score property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScore() {
        return this.score;
    }
    /**
     * Gets the state property value. The state property
     * @return a {@link SearchGetResponseVoipcallHitsState}
     */
    @jakarta.annotation.Nullable
    public SearchGetResponseVoipcallHitsState getState() {
        return this.state;
    }
    /**
     * Gets the title property value. The title property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Gets the to property value. The to property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTo() {
        return this.to;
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
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("contactId", this.getContactId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currentTranscriptionId", this.getCurrentTranscriptionId());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("description", this.getDescription());
        writer.writeEnumValue("direction", this.getDirection());
        writer.writeDoubleValue("duration", this.getDuration());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeStringValue("from", this.getFrom());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("maybeCallerName", this.getMaybeCallerName());
        writer.writeStringValue("recordingS3Path", this.getRecordingS3Path());
        writer.writeEnumValue("recordingStatus", this.getRecordingStatus());
        writer.writeDoubleValue("score", this.getScore());
        writer.writeEnumValue("state", this.getState());
        writer.writeStringValue("title", this.getTitle());
        writer.writeStringValue("to", this.getTo());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the currentTranscriptionId property value. The currentTranscriptionId property
     * @param value Value to set for the currentTranscriptionId property.
     */
    public void setCurrentTranscriptionId(@jakarta.annotation.Nullable final String value) {
        this.currentTranscriptionId = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the direction property value. The direction property
     * @param value Value to set for the direction property.
     */
    public void setDirection(@jakarta.annotation.Nullable final SearchGetResponseVoipcallHitsDirection value) {
        this.direction = value;
    }
    /**
     * Sets the duration property value. The duration property
     * @param value Value to set for the duration property.
     */
    public void setDuration(@jakarta.annotation.Nullable final Double value) {
        this.duration = value;
    }
    /**
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the from property value. The from property
     * @param value Value to set for the from property.
     */
    public void setFrom(@jakarta.annotation.Nullable final String value) {
        this.from = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the maybeCallerName property value. The maybeCallerName property
     * @param value Value to set for the maybeCallerName property.
     */
    public void setMaybeCallerName(@jakarta.annotation.Nullable final String value) {
        this.maybeCallerName = value;
    }
    /**
     * Sets the recordingS3Path property value. The recordingS3Path property
     * @param value Value to set for the recordingS3Path property.
     */
    public void setRecordingS3Path(@jakarta.annotation.Nullable final String value) {
        this.recordingS3Path = value;
    }
    /**
     * Sets the recordingStatus property value. The recordingStatus property
     * @param value Value to set for the recordingStatus property.
     */
    public void setRecordingStatus(@jakarta.annotation.Nullable final SearchGetResponseVoipcallHitsRecordingStatus value) {
        this.recordingStatus = value;
    }
    /**
     * Sets the score property value. The score property
     * @param value Value to set for the score property.
     */
    public void setScore(@jakarta.annotation.Nullable final Double value) {
        this.score = value;
    }
    /**
     * Sets the state property value. The state property
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final SearchGetResponseVoipcallHitsState value) {
        this.state = value;
    }
    /**
     * Sets the title property value. The title property
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the to property value. The to property
     * @param value Value to set for the to property.
     */
    public void setTo(@jakarta.annotation.Nullable final String value) {
        this.to = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
}
