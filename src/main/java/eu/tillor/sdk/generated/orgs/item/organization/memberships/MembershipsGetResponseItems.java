package eu.tillor.sdk.generated.orgs.item.organization.memberships;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MembershipsGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The id property
     */
    private String id;
    /**
     * The notificationPreferences property
     */
    private Object notificationPreferences;
    /**
     * Only in the response when the request has `include=organization`.
     */
    private MembershipsGetResponseItemsOrganization organization;
    /**
     * The organizationId property
     */
    private String organizationId;
    /**
     * The permissions property
     */
    private java.util.List<String> permissions;
    /**
     * Only in the response when the request has `include=user`.
     */
    private MembershipsGetResponseItemsUser user;
    /**
     * The userId property
     */
    private String userId;
    /**
     * Instantiates a new {@link MembershipsGetResponseItems} and sets the default values.
     */
    public MembershipsGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MembershipsGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static MembershipsGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MembershipsGetResponseItems();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("notificationPreferences", (n) -> { this.setNotificationPreferences(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("organization", (n) -> { this.setOrganization(n.getObjectValue(MembershipsGetResponseItemsOrganization::createFromDiscriminatorValue)); });
        deserializerMap.put("organizationId", (n) -> { this.setOrganizationId(n.getStringValue()); });
        deserializerMap.put("permissions", (n) -> { this.setPermissions(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("user", (n) -> { this.setUser(n.getObjectValue(MembershipsGetResponseItemsUser::createFromDiscriminatorValue)); });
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
     * Gets the notificationPreferences property value. The notificationPreferences property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getNotificationPreferences() {
        return this.notificationPreferences;
    }
    /**
     * Gets the organization property value. Only in the response when the request has `include=organization`.
     * @return a {@link MembershipsGetResponseItemsOrganization}
     */
    @jakarta.annotation.Nullable
    public MembershipsGetResponseItemsOrganization getOrganization() {
        return this.organization;
    }
    /**
     * Gets the organizationId property value. The organizationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationId() {
        return this.organizationId;
    }
    /**
     * Gets the permissions property value. The permissions property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getPermissions() {
        return this.permissions;
    }
    /**
     * Gets the user property value. Only in the response when the request has `include=user`.
     * @return a {@link MembershipsGetResponseItemsUser}
     */
    @jakarta.annotation.Nullable
    public MembershipsGetResponseItemsUser getUser() {
        return this.user;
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
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("notificationPreferences", eu.tillor.sdk.internal.Json.toNode(this.getNotificationPreferences()));
        writer.writeObjectValue("organization", this.getOrganization());
        writer.writeStringValue("organizationId", this.getOrganizationId());
        writer.writeCollectionOfPrimitiveValues("permissions", this.getPermissions());
        writer.writeObjectValue("user", this.getUser());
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
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the notificationPreferences property value. The notificationPreferences property
     * @param value Value to set for the notificationPreferences property.
     */
    public void setNotificationPreferences(@jakarta.annotation.Nullable final Object value) {
        this.notificationPreferences = value;
    }
    /**
     * Sets the organization property value. Only in the response when the request has `include=organization`.
     * @param value Value to set for the organization property.
     */
    public void setOrganization(@jakarta.annotation.Nullable final MembershipsGetResponseItemsOrganization value) {
        this.organization = value;
    }
    /**
     * Sets the organizationId property value. The organizationId property
     * @param value Value to set for the organizationId property.
     */
    public void setOrganizationId(@jakarta.annotation.Nullable final String value) {
        this.organizationId = value;
    }
    /**
     * Sets the permissions property value. The permissions property
     * @param value Value to set for the permissions property.
     */
    public void setPermissions(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.permissions = value;
    }
    /**
     * Sets the user property value. Only in the response when the request has `include=user`.
     * @param value Value to set for the user property.
     */
    public void setUser(@jakarta.annotation.Nullable final MembershipsGetResponseItemsUser value) {
        this.user = value;
    }
    /**
     * Sets the userId property value. The userId property
     * @param value Value to set for the userId property.
     */
    public void setUserId(@jakarta.annotation.Nullable final String value) {
        this.userId = value;
    }
}
