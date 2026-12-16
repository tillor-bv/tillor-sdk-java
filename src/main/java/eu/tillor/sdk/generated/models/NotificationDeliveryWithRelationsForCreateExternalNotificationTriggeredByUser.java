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
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The banExpires property
     */
    private OffsetDateTime banExpires;
    /**
     * The banned property
     */
    private Boolean banned;
    /**
     * The banReason property
     */
    private String banReason;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The email property
     */
    private String email;
    /**
     * The emailVerified property
     */
    private Boolean emailVerified;
    /**
     * The id property
     */
    private String id;
    /**
     * The image property
     */
    private String image;
    /**
     * The locale property
     */
    private String locale;
    /**
     * The name property
     */
    private String name;
    /**
     * The notificationSettings property
     */
    private Object notificationSettings;
    /**
     * The phone property
     */
    private String phone;
    /**
     * The role property
     */
    private String role;
    /**
     * The settings property
     */
    private Object settings;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * Instantiates a new {@link NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser} and sets the default values.
     */
    public NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser}
     */
    @jakarta.annotation.Nonnull
    public static NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NotificationDeliveryWithRelationsForCreateExternalNotificationTriggeredByUser();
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
     * Gets the banExpires property value. The banExpires property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getBanExpires() {
        return this.banExpires;
    }
    /**
     * Gets the banned property value. The banned property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBanned() {
        return this.banned;
    }
    /**
     * Gets the banReason property value. The banReason property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBanReason() {
        return this.banReason;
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
     * Gets the email property value. The email property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.email;
    }
    /**
     * Gets the emailVerified property value. The emailVerified property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEmailVerified() {
        return this.emailVerified;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(15);
        deserializerMap.put("banExpires", (n) -> { this.setBanExpires(n.getOffsetDateTimeValue()); });
        deserializerMap.put("banReason", (n) -> { this.setBanReason(n.getStringValue()); });
        deserializerMap.put("banned", (n) -> { this.setBanned(n.getBooleanValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("emailVerified", (n) -> { this.setEmailVerified(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("image", (n) -> { this.setImage(n.getStringValue()); });
        deserializerMap.put("locale", (n) -> { this.setLocale(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("notificationSettings", (n) -> { this.setNotificationSettings(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("phone", (n) -> { this.setPhone(n.getStringValue()); });
        deserializerMap.put("role", (n) -> { this.setRole(n.getStringValue()); });
        deserializerMap.put("settings", (n) -> { this.setSettings(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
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
     * Gets the image property value. The image property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getImage() {
        return this.image;
    }
    /**
     * Gets the locale property value. The locale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLocale() {
        return this.locale;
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
     * Gets the notificationSettings property value. The notificationSettings property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getNotificationSettings() {
        return this.notificationSettings;
    }
    /**
     * Gets the phone property value. The phone property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPhone() {
        return this.phone;
    }
    /**
     * Gets the role property value. The role property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRole() {
        return this.role;
    }
    /**
     * Gets the settings property value. The settings property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getSettings() {
        return this.settings;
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
        writer.writeOffsetDateTimeValue("banExpires", this.getBanExpires());
        writer.writeBooleanValue("banned", this.getBanned());
        writer.writeStringValue("banReason", this.getBanReason());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("email", this.getEmail());
        writer.writeBooleanValue("emailVerified", this.getEmailVerified());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("image", this.getImage());
        writer.writeStringValue("locale", this.getLocale());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("notificationSettings", eu.tillor.sdk.internal.Json.toNode(this.getNotificationSettings()));
        writer.writeStringValue("phone", this.getPhone());
        writer.writeStringValue("role", this.getRole());
        writer.writeObjectValue("settings", eu.tillor.sdk.internal.Json.toNode(this.getSettings()));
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
     * Sets the banExpires property value. The banExpires property
     * @param value Value to set for the banExpires property.
     */
    public void setBanExpires(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.banExpires = value;
    }
    /**
     * Sets the banned property value. The banned property
     * @param value Value to set for the banned property.
     */
    public void setBanned(@jakarta.annotation.Nullable final Boolean value) {
        this.banned = value;
    }
    /**
     * Sets the banReason property value. The banReason property
     * @param value Value to set for the banReason property.
     */
    public void setBanReason(@jakarta.annotation.Nullable final String value) {
        this.banReason = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.email = value;
    }
    /**
     * Sets the emailVerified property value. The emailVerified property
     * @param value Value to set for the emailVerified property.
     */
    public void setEmailVerified(@jakarta.annotation.Nullable final Boolean value) {
        this.emailVerified = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the image property value. The image property
     * @param value Value to set for the image property.
     */
    public void setImage(@jakarta.annotation.Nullable final String value) {
        this.image = value;
    }
    /**
     * Sets the locale property value. The locale property
     * @param value Value to set for the locale property.
     */
    public void setLocale(@jakarta.annotation.Nullable final String value) {
        this.locale = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the notificationSettings property value. The notificationSettings property
     * @param value Value to set for the notificationSettings property.
     */
    public void setNotificationSettings(@jakarta.annotation.Nullable final Object value) {
        this.notificationSettings = value;
    }
    /**
     * Sets the phone property value. The phone property
     * @param value Value to set for the phone property.
     */
    public void setPhone(@jakarta.annotation.Nullable final String value) {
        this.phone = value;
    }
    /**
     * Sets the role property value. The role property
     * @param value Value to set for the role property.
     */
    public void setRole(@jakarta.annotation.Nullable final String value) {
        this.role = value;
    }
    /**
     * Sets the settings property value. The settings property
     * @param value Value to set for the settings property.
     */
    public void setSettings(@jakarta.annotation.Nullable final Object value) {
        this.settings = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
}
