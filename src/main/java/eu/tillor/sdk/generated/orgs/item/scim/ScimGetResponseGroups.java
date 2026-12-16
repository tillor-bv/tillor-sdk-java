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
public class ScimGetResponseGroups implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The deletedAt property
     */
    private OffsetDateTime deletedAt;
    /**
     * The description property
     */
    private String description;
    /**
     * The displayName property
     */
    private String displayName;
    /**
     * The dynamic property
     */
    private Boolean dynamic;
    /**
     * The externalId property
     */
    private String externalId;
    /**
     * The hasTeam property
     */
    private Boolean hasTeam;
    /**
     * The hybrid property
     */
    private Boolean hybrid;
    /**
     * The id property
     */
    private String id;
    /**
     * The kind property
     */
    private ScimGetResponseGroupsKind kind;
    /**
     * The mail property
     */
    private String mail;
    /**
     * The staffGroupId property
     */
    private String staffGroupId;
    /**
     * Instantiates a new {@link ScimGetResponseGroups} and sets the default values.
     */
    public ScimGetResponseGroups() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ScimGetResponseGroups}
     */
    @jakarta.annotation.Nonnull
    public static ScimGetResponseGroups createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ScimGetResponseGroups();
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
     * Gets the deletedAt property value. The deletedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDeletedAt() {
        return this.deletedAt;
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
     * Gets the displayName property value. The displayName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisplayName() {
        return this.displayName;
    }
    /**
     * Gets the dynamic property value. The dynamic property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDynamic() {
        return this.dynamic;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("deletedAt", (n) -> { this.setDeletedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("displayName", (n) -> { this.setDisplayName(n.getStringValue()); });
        deserializerMap.put("dynamic", (n) -> { this.setDynamic(n.getBooleanValue()); });
        deserializerMap.put("externalId", (n) -> { this.setExternalId(n.getStringValue()); });
        deserializerMap.put("hasTeam", (n) -> { this.setHasTeam(n.getBooleanValue()); });
        deserializerMap.put("hybrid", (n) -> { this.setHybrid(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(ScimGetResponseGroupsKind::forValue)); });
        deserializerMap.put("mail", (n) -> { this.setMail(n.getStringValue()); });
        deserializerMap.put("staffGroupId", (n) -> { this.setStaffGroupId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hasTeam property value. The hasTeam property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasTeam() {
        return this.hasTeam;
    }
    /**
     * Gets the hybrid property value. The hybrid property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHybrid() {
        return this.hybrid;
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
     * Gets the kind property value. The kind property
     * @return a {@link ScimGetResponseGroupsKind}
     */
    @jakarta.annotation.Nullable
    public ScimGetResponseGroupsKind getKind() {
        return this.kind;
    }
    /**
     * Gets the mail property value. The mail property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMail() {
        return this.mail;
    }
    /**
     * Gets the staffGroupId property value. The staffGroupId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStaffGroupId() {
        return this.staffGroupId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("deletedAt", this.getDeletedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeStringValue("displayName", this.getDisplayName());
        writer.writeBooleanValue("dynamic", this.getDynamic());
        writer.writeStringValue("externalId", this.getExternalId());
        writer.writeBooleanValue("hasTeam", this.getHasTeam());
        writer.writeBooleanValue("hybrid", this.getHybrid());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("mail", this.getMail());
        writer.writeStringValue("staffGroupId", this.getStaffGroupId());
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
     * Sets the deletedAt property value. The deletedAt property
     * @param value Value to set for the deletedAt property.
     */
    public void setDeletedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.deletedAt = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the displayName property value. The displayName property
     * @param value Value to set for the displayName property.
     */
    public void setDisplayName(@jakarta.annotation.Nullable final String value) {
        this.displayName = value;
    }
    /**
     * Sets the dynamic property value. The dynamic property
     * @param value Value to set for the dynamic property.
     */
    public void setDynamic(@jakarta.annotation.Nullable final Boolean value) {
        this.dynamic = value;
    }
    /**
     * Sets the externalId property value. The externalId property
     * @param value Value to set for the externalId property.
     */
    public void setExternalId(@jakarta.annotation.Nullable final String value) {
        this.externalId = value;
    }
    /**
     * Sets the hasTeam property value. The hasTeam property
     * @param value Value to set for the hasTeam property.
     */
    public void setHasTeam(@jakarta.annotation.Nullable final Boolean value) {
        this.hasTeam = value;
    }
    /**
     * Sets the hybrid property value. The hybrid property
     * @param value Value to set for the hybrid property.
     */
    public void setHybrid(@jakarta.annotation.Nullable final Boolean value) {
        this.hybrid = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final ScimGetResponseGroupsKind value) {
        this.kind = value;
    }
    /**
     * Sets the mail property value. The mail property
     * @param value Value to set for the mail property.
     */
    public void setMail(@jakarta.annotation.Nullable final String value) {
        this.mail = value;
    }
    /**
     * Sets the staffGroupId property value. The staffGroupId property
     * @param value Value to set for the staffGroupId property.
     */
    public void setStaffGroupId(@jakarta.annotation.Nullable final String value) {
        this.staffGroupId = value;
    }
}
