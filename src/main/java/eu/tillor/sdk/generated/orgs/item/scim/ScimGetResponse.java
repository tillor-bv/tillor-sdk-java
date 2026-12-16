package eu.tillor.sdk.generated.orgs.item.scim;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ScimGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The configured property
     */
    private Boolean configured;
    /**
     * The groups property
     */
    private java.util.List<ScimGetResponseGroups> groups;
    /**
     * The lastSyncAt property
     */
    private OffsetDateTime lastSyncAt;
    /**
     * The tenantUrl property
     */
    private String tenantUrl;
    /**
     * Instantiates a new {@link ScimGetResponse} and sets the default values.
     */
    public ScimGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ScimGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static ScimGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ScimGetResponse();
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
     * Gets the configured property value. The configured property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConfigured() {
        return this.configured;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("configured", (n) -> { this.setConfigured(n.getBooleanValue()); });
        deserializerMap.put("groups", (n) -> { this.setGroups(n.getCollectionOfObjectValues(ScimGetResponseGroups::createFromDiscriminatorValue)); });
        deserializerMap.put("lastSyncAt", (n) -> { this.setLastSyncAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("tenantUrl", (n) -> { this.setTenantUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the groups property value. The groups property
     * @return a {@link java.util.List<ScimGetResponseGroups>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ScimGetResponseGroups> getGroups() {
        return this.groups;
    }
    /**
     * Gets the lastSyncAt property value. The lastSyncAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSyncAt() {
        return this.lastSyncAt;
    }
    /**
     * Gets the tenantUrl property value. The tenantUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTenantUrl() {
        return this.tenantUrl;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("configured", this.getConfigured());
        writer.writeCollectionOfObjectValues("groups", this.getGroups());
        writer.writeOffsetDateTimeValue("lastSyncAt", this.getLastSyncAt());
        writer.writeStringValue("tenantUrl", this.getTenantUrl());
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
     * Sets the configured property value. The configured property
     * @param value Value to set for the configured property.
     */
    public void setConfigured(@jakarta.annotation.Nullable final Boolean value) {
        this.configured = value;
    }
    /**
     * Sets the groups property value. The groups property
     * @param value Value to set for the groups property.
     */
    public void setGroups(@jakarta.annotation.Nullable final java.util.List<ScimGetResponseGroups> value) {
        this.groups = value;
    }
    /**
     * Sets the lastSyncAt property value. The lastSyncAt property
     * @param value Value to set for the lastSyncAt property.
     */
    public void setLastSyncAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSyncAt = value;
    }
    /**
     * Sets the tenantUrl property value. The tenantUrl property
     * @param value Value to set for the tenantUrl property.
     */
    public void setTenantUrl(@jakarta.annotation.Nullable final String value) {
        this.tenantUrl = value;
    }
}
