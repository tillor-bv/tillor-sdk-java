package eu.tillor.sdk.generated.orgs.item.walletpass.nfctags.item.activity;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ActivityGetResponseGoogle implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The deleteCount property
     */
    private Integer deleteCount;
    /**
     * The lastDeletedAt property
     */
    private OffsetDateTime lastDeletedAt;
    /**
     * The lastSavedAt property
     */
    private OffsetDateTime lastSavedAt;
    /**
     * The saveCount property
     */
    private Integer saveCount;
    /**
     * The saved property
     */
    private Boolean saved;
    /**
     * Instantiates a new {@link ActivityGetResponseGoogle} and sets the default values.
     */
    public ActivityGetResponseGoogle() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ActivityGetResponseGoogle}
     */
    @jakarta.annotation.Nonnull
    public static ActivityGetResponseGoogle createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ActivityGetResponseGoogle();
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
     * Gets the deleteCount property value. The deleteCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getDeleteCount() {
        return this.deleteCount;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("deleteCount", (n) -> { this.setDeleteCount(n.getIntegerValue()); });
        deserializerMap.put("lastDeletedAt", (n) -> { this.setLastDeletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastSavedAt", (n) -> { this.setLastSavedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("saveCount", (n) -> { this.setSaveCount(n.getIntegerValue()); });
        deserializerMap.put("saved", (n) -> { this.setSaved(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lastDeletedAt property value. The lastDeletedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastDeletedAt() {
        return this.lastDeletedAt;
    }
    /**
     * Gets the lastSavedAt property value. The lastSavedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSavedAt() {
        return this.lastSavedAt;
    }
    /**
     * Gets the saveCount property value. The saveCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSaveCount() {
        return this.saveCount;
    }
    /**
     * Gets the saved property value. The saved property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSaved() {
        return this.saved;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("deleteCount", this.getDeleteCount());
        writer.writeOffsetDateTimeValue("lastDeletedAt", this.getLastDeletedAt());
        writer.writeOffsetDateTimeValue("lastSavedAt", this.getLastSavedAt());
        writer.writeIntegerValue("saveCount", this.getSaveCount());
        writer.writeBooleanValue("saved", this.getSaved());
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
     * Sets the deleteCount property value. The deleteCount property
     * @param value Value to set for the deleteCount property.
     */
    public void setDeleteCount(@jakarta.annotation.Nullable final Integer value) {
        this.deleteCount = value;
    }
    /**
     * Sets the lastDeletedAt property value. The lastDeletedAt property
     * @param value Value to set for the lastDeletedAt property.
     */
    public void setLastDeletedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastDeletedAt = value;
    }
    /**
     * Sets the lastSavedAt property value. The lastSavedAt property
     * @param value Value to set for the lastSavedAt property.
     */
    public void setLastSavedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSavedAt = value;
    }
    /**
     * Sets the saveCount property value. The saveCount property
     * @param value Value to set for the saveCount property.
     */
    public void setSaveCount(@jakarta.annotation.Nullable final Integer value) {
        this.saveCount = value;
    }
    /**
     * Sets the saved property value. The saved property
     * @param value Value to set for the saved property.
     */
    public void setSaved(@jakarta.annotation.Nullable final Boolean value) {
        this.saved = value;
    }
}
