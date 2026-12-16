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
public class Create implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The expires property
     */
    private OffsetDateTime expires;
    /**
     * The id property
     */
    private String id;
    /**
     * The key property
     */
    private String key;
    /**
     * The keyDisplay property
     */
    private String keyDisplay;
    /**
     * The lastUsedAt property
     */
    private OffsetDateTime lastUsedAt;
    /**
     * The metadata property
     */
    private ApiKeyMetadata metadata;
    /**
     * The rateLimit property
     */
    private CreateRateLimit rateLimit;
    /**
     * The requestCount property
     */
    private Double requestCount;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link Create} and sets the default values.
     */
    public Create() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Create}
     */
    @jakarta.annotation.Nonnull
    public static Create createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Create();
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
     * Gets the expires property value. The expires property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpires() {
        return this.expires;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("expires", (n) -> { this.setExpires(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("keyDisplay", (n) -> { this.setKeyDisplay(n.getStringValue()); });
        deserializerMap.put("lastUsedAt", (n) -> { this.setLastUsedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(ApiKeyMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("rateLimit", (n) -> { this.setRateLimit(n.getObjectValue(CreateRateLimit::createFromDiscriminatorValue)); });
        deserializerMap.put("requestCount", (n) -> { this.setRequestCount(n.getDoubleValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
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
     * Gets the key property value. The key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKey() {
        return this.key;
    }
    /**
     * Gets the keyDisplay property value. The keyDisplay property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKeyDisplay() {
        return this.keyDisplay;
    }
    /**
     * Gets the lastUsedAt property value. The lastUsedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastUsedAt() {
        return this.lastUsedAt;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link ApiKeyMetadata}
     */
    @jakarta.annotation.Nullable
    public ApiKeyMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the rateLimit property value. The rateLimit property
     * @return a {@link CreateRateLimit}
     */
    @jakarta.annotation.Nullable
    public CreateRateLimit getRateLimit() {
        return this.rateLimit;
    }
    /**
     * Gets the requestCount property value. The requestCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRequestCount() {
        return this.requestCount;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("expires", this.getExpires());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("key", this.getKey());
        writer.writeStringValue("keyDisplay", this.getKeyDisplay());
        writer.writeOffsetDateTimeValue("lastUsedAt", this.getLastUsedAt());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeObjectValue("rateLimit", this.getRateLimit());
        writer.writeDoubleValue("requestCount", this.getRequestCount());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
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
     * Sets the expires property value. The expires property
     * @param value Value to set for the expires property.
     */
    public void setExpires(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expires = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the key property value. The key property
     * @param value Value to set for the key property.
     */
    public void setKey(@jakarta.annotation.Nullable final String value) {
        this.key = value;
    }
    /**
     * Sets the keyDisplay property value. The keyDisplay property
     * @param value Value to set for the keyDisplay property.
     */
    public void setKeyDisplay(@jakarta.annotation.Nullable final String value) {
        this.keyDisplay = value;
    }
    /**
     * Sets the lastUsedAt property value. The lastUsedAt property
     * @param value Value to set for the lastUsedAt property.
     */
    public void setLastUsedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastUsedAt = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final ApiKeyMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the rateLimit property value. The rateLimit property
     * @param value Value to set for the rateLimit property.
     */
    public void setRateLimit(@jakarta.annotation.Nullable final CreateRateLimit value) {
        this.rateLimit = value;
    }
    /**
     * Sets the requestCount property value. The requestCount property
     * @param value Value to set for the requestCount property.
     */
    public void setRequestCount(@jakarta.annotation.Nullable final Double value) {
        this.requestCount = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
