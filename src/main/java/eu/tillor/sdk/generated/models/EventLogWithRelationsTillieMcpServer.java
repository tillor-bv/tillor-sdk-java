package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Only in the response when the request has `include=tillieMcpServer`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EventLogWithRelationsTillieMcpServer implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The enabled property
     */
    private Boolean enabled;
    /**
     * The enableNewTools property
     */
    private Boolean enableNewTools;
    /**
     * The headerName property
     */
    private String headerName;
    /**
     * The headerValue property
     */
    private String headerValue;
    /**
     * The id property
     */
    private String id;
    /**
     * The knownTools property
     */
    private Object knownTools;
    /**
     * The lastTestedAt property
     */
    private OffsetDateTime lastTestedAt;
    /**
     * The lastTestError property
     */
    private String lastTestError;
    /**
     * The name property
     */
    private String name;
    /**
     * The toolOverrides property
     */
    private Object toolOverrides;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link EventLogWithRelationsTillieMcpServer} and sets the default values.
     */
    public EventLogWithRelationsTillieMcpServer() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EventLogWithRelationsTillieMcpServer}
     */
    @jakarta.annotation.Nonnull
    public static EventLogWithRelationsTillieMcpServer createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EventLogWithRelationsTillieMcpServer();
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
     * Gets the enabled property value. The enabled property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * Gets the enableNewTools property value. The enableNewTools property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnableNewTools() {
        return this.enableNewTools;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("enableNewTools", (n) -> { this.setEnableNewTools(n.getBooleanValue()); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("headerName", (n) -> { this.setHeaderName(n.getStringValue()); });
        deserializerMap.put("headerValue", (n) -> { this.setHeaderValue(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("knownTools", (n) -> { this.setKnownTools(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("lastTestError", (n) -> { this.setLastTestError(n.getStringValue()); });
        deserializerMap.put("lastTestedAt", (n) -> { this.setLastTestedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("toolOverrides", (n) -> { this.setToolOverrides(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the headerName property value. The headerName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHeaderName() {
        return this.headerName;
    }
    /**
     * Gets the headerValue property value. The headerValue property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHeaderValue() {
        return this.headerValue;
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
     * Gets the knownTools property value. The knownTools property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getKnownTools() {
        return this.knownTools;
    }
    /**
     * Gets the lastTestedAt property value. The lastTestedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastTestedAt() {
        return this.lastTestedAt;
    }
    /**
     * Gets the lastTestError property value. The lastTestError property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLastTestError() {
        return this.lastTestError;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the toolOverrides property value. The toolOverrides property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getToolOverrides() {
        return this.toolOverrides;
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
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeBooleanValue("enableNewTools", this.getEnableNewTools());
        writer.writeStringValue("headerName", this.getHeaderName());
        writer.writeStringValue("headerValue", this.getHeaderValue());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("knownTools", eu.tillor.sdk.internal.Json.toNode(this.getKnownTools()));
        writer.writeOffsetDateTimeValue("lastTestedAt", this.getLastTestedAt());
        writer.writeStringValue("lastTestError", this.getLastTestError());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("toolOverrides", eu.tillor.sdk.internal.Json.toNode(this.getToolOverrides()));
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the enabled property value. The enabled property
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the enableNewTools property value. The enableNewTools property
     * @param value Value to set for the enableNewTools property.
     */
    public void setEnableNewTools(@jakarta.annotation.Nullable final Boolean value) {
        this.enableNewTools = value;
    }
    /**
     * Sets the headerName property value. The headerName property
     * @param value Value to set for the headerName property.
     */
    public void setHeaderName(@jakarta.annotation.Nullable final String value) {
        this.headerName = value;
    }
    /**
     * Sets the headerValue property value. The headerValue property
     * @param value Value to set for the headerValue property.
     */
    public void setHeaderValue(@jakarta.annotation.Nullable final String value) {
        this.headerValue = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the knownTools property value. The knownTools property
     * @param value Value to set for the knownTools property.
     */
    public void setKnownTools(@jakarta.annotation.Nullable final Object value) {
        this.knownTools = value;
    }
    /**
     * Sets the lastTestedAt property value. The lastTestedAt property
     * @param value Value to set for the lastTestedAt property.
     */
    public void setLastTestedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastTestedAt = value;
    }
    /**
     * Sets the lastTestError property value. The lastTestError property
     * @param value Value to set for the lastTestError property.
     */
    public void setLastTestError(@jakarta.annotation.Nullable final String value) {
        this.lastTestError = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the toolOverrides property value. The toolOverrides property
     * @param value Value to set for the toolOverrides property.
     */
    public void setToolOverrides(@jakarta.annotation.Nullable final Object value) {
        this.toolOverrides = value;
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
