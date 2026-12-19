package eu.tillor.sdk.generated.account.me;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MeGetResponseSession implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The expiresAt property
     */
    private OffsetDateTime expiresAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The impersonatedBy property
     */
    private String impersonatedBy;
    /**
     * The ipAddress property
     */
    private String ipAddress;
    /**
     * The oauthClientId property
     */
    private String oauthClientId;
    /**
     * The oauthOrganizationIds property
     */
    private java.util.List<String> oauthOrganizationIds;
    /**
     * The oauthScopes property
     */
    private java.util.List<String> oauthScopes;
    /**
     * The token property
     */
    private String token;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The userAgent property
     */
    private String userAgent;
    /**
     * The userId property
     */
    private String userId;
    /**
     * Instantiates a new {@link MeGetResponseSession} and sets the default values.
     */
    public MeGetResponseSession() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MeGetResponseSession}
     */
    @jakarta.annotation.Nonnull
    public static MeGetResponseSession createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MeGetResponseSession();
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
     * Gets the expiresAt property value. The expiresAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("impersonatedBy", (n) -> { this.setImpersonatedBy(n.getStringValue()); });
        deserializerMap.put("ipAddress", (n) -> { this.setIpAddress(n.getStringValue()); });
        deserializerMap.put("oauthClientId", (n) -> { this.setOauthClientId(n.getStringValue()); });
        deserializerMap.put("oauthOrganizationIds", (n) -> { this.setOauthOrganizationIds(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("oauthScopes", (n) -> { this.setOauthScopes(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("token", (n) -> { this.setToken(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("userAgent", (n) -> { this.setUserAgent(n.getStringValue()); });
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
     * Gets the impersonatedBy property value. The impersonatedBy property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getImpersonatedBy() {
        return this.impersonatedBy;
    }
    /**
     * Gets the ipAddress property value. The ipAddress property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIpAddress() {
        return this.ipAddress;
    }
    /**
     * Gets the oauthClientId property value. The oauthClientId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOauthClientId() {
        return this.oauthClientId;
    }
    /**
     * Gets the oauthOrganizationIds property value. The oauthOrganizationIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getOauthOrganizationIds() {
        return this.oauthOrganizationIds;
    }
    /**
     * Gets the oauthScopes property value. The oauthScopes property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getOauthScopes() {
        return this.oauthScopes;
    }
    /**
     * Gets the token property value. The token property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getToken() {
        return this.token;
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
     * Gets the userAgent property value. The userAgent property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUserAgent() {
        return this.userAgent;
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
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeOffsetDateTimeValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("impersonatedBy", this.getImpersonatedBy());
        writer.writeStringValue("ipAddress", this.getIpAddress());
        writer.writeStringValue("oauthClientId", this.getOauthClientId());
        writer.writeCollectionOfPrimitiveValues("oauthOrganizationIds", this.getOauthOrganizationIds());
        writer.writeCollectionOfPrimitiveValues("oauthScopes", this.getOauthScopes());
        writer.writeStringValue("token", this.getToken());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("userAgent", this.getUserAgent());
        writer.writeStringValue("userId", this.getUserId());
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
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiresAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the impersonatedBy property value. The impersonatedBy property
     * @param value Value to set for the impersonatedBy property.
     */
    public void setImpersonatedBy(@jakarta.annotation.Nullable final String value) {
        this.impersonatedBy = value;
    }
    /**
     * Sets the ipAddress property value. The ipAddress property
     * @param value Value to set for the ipAddress property.
     */
    public void setIpAddress(@jakarta.annotation.Nullable final String value) {
        this.ipAddress = value;
    }
    /**
     * Sets the oauthClientId property value. The oauthClientId property
     * @param value Value to set for the oauthClientId property.
     */
    public void setOauthClientId(@jakarta.annotation.Nullable final String value) {
        this.oauthClientId = value;
    }
    /**
     * Sets the oauthOrganizationIds property value. The oauthOrganizationIds property
     * @param value Value to set for the oauthOrganizationIds property.
     */
    public void setOauthOrganizationIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.oauthOrganizationIds = value;
    }
    /**
     * Sets the oauthScopes property value. The oauthScopes property
     * @param value Value to set for the oauthScopes property.
     */
    public void setOauthScopes(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.oauthScopes = value;
    }
    /**
     * Sets the token property value. The token property
     * @param value Value to set for the token property.
     */
    public void setToken(@jakarta.annotation.Nullable final String value) {
        this.token = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the userAgent property value. The userAgent property
     * @param value Value to set for the userAgent property.
     */
    public void setUserAgent(@jakarta.annotation.Nullable final String value) {
        this.userAgent = value;
    }
    /**
     * Sets the userId property value. The userId property
     * @param value Value to set for the userId property.
     */
    public void setUserId(@jakarta.annotation.Nullable final String value) {
        this.userId = value;
    }
}
