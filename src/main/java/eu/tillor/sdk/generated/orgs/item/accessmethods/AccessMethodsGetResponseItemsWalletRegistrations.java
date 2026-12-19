package eu.tillor.sdk.generated.orgs.item.accessmethods;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AccessMethodsGetResponseItemsWalletRegistrations implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The deviceCount property
     */
    private Double deviceCount;
    /**
     * The devices property
     */
    private java.util.List<AccessMethodsGetResponseItemsWalletRegistrationsDevices> devices;
    /**
     * The issuedVia property
     */
    private AccessMethodsGetResponseItemsWalletRegistrationsIssuedVia issuedVia;
    /**
     * The lastAddedAt property
     */
    private OffsetDateTime lastAddedAt;
    /**
     * The lastSyncedAt property
     */
    private OffsetDateTime lastSyncedAt;
    /**
     * The lastUpdatedAt property
     */
    private OffsetDateTime lastUpdatedAt;
    /**
     * The provider property
     */
    private AccessMethodsGetResponseItemsWalletRegistrationsProvider provider;
    /**
     * Instantiates a new {@link AccessMethodsGetResponseItemsWalletRegistrations} and sets the default values.
     */
    public AccessMethodsGetResponseItemsWalletRegistrations() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AccessMethodsGetResponseItemsWalletRegistrations}
     */
    @jakarta.annotation.Nonnull
    public static AccessMethodsGetResponseItemsWalletRegistrations createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AccessMethodsGetResponseItemsWalletRegistrations();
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
     * Gets the deviceCount property value. The deviceCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDeviceCount() {
        return this.deviceCount;
    }
    /**
     * Gets the devices property value. The devices property
     * @return a {@link java.util.List<AccessMethodsGetResponseItemsWalletRegistrationsDevices>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AccessMethodsGetResponseItemsWalletRegistrationsDevices> getDevices() {
        return this.devices;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("deviceCount", (n) -> { this.setDeviceCount(n.getDoubleValue()); });
        deserializerMap.put("devices", (n) -> { this.setDevices(n.getCollectionOfObjectValues(AccessMethodsGetResponseItemsWalletRegistrationsDevices::createFromDiscriminatorValue)); });
        deserializerMap.put("issuedVia", (n) -> { this.setIssuedVia(n.getEnumValue(AccessMethodsGetResponseItemsWalletRegistrationsIssuedVia::forValue)); });
        deserializerMap.put("lastAddedAt", (n) -> { this.setLastAddedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastSyncedAt", (n) -> { this.setLastSyncedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("lastUpdatedAt", (n) -> { this.setLastUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getEnumValue(AccessMethodsGetResponseItemsWalletRegistrationsProvider::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the issuedVia property value. The issuedVia property
     * @return a {@link AccessMethodsGetResponseItemsWalletRegistrationsIssuedVia}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsWalletRegistrationsIssuedVia getIssuedVia() {
        return this.issuedVia;
    }
    /**
     * Gets the lastAddedAt property value. The lastAddedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastAddedAt() {
        return this.lastAddedAt;
    }
    /**
     * Gets the lastSyncedAt property value. The lastSyncedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastSyncedAt() {
        return this.lastSyncedAt;
    }
    /**
     * Gets the lastUpdatedAt property value. The lastUpdatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastUpdatedAt() {
        return this.lastUpdatedAt;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link AccessMethodsGetResponseItemsWalletRegistrationsProvider}
     */
    @jakarta.annotation.Nullable
    public AccessMethodsGetResponseItemsWalletRegistrationsProvider getProvider() {
        return this.provider;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("deviceCount", this.getDeviceCount());
        writer.writeCollectionOfObjectValues("devices", this.getDevices());
        writer.writeEnumValue("issuedVia", this.getIssuedVia());
        writer.writeOffsetDateTimeValue("lastAddedAt", this.getLastAddedAt());
        writer.writeOffsetDateTimeValue("lastSyncedAt", this.getLastSyncedAt());
        writer.writeOffsetDateTimeValue("lastUpdatedAt", this.getLastUpdatedAt());
        writer.writeEnumValue("provider", this.getProvider());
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
     * Sets the deviceCount property value. The deviceCount property
     * @param value Value to set for the deviceCount property.
     */
    public void setDeviceCount(@jakarta.annotation.Nullable final Double value) {
        this.deviceCount = value;
    }
    /**
     * Sets the devices property value. The devices property
     * @param value Value to set for the devices property.
     */
    public void setDevices(@jakarta.annotation.Nullable final java.util.List<AccessMethodsGetResponseItemsWalletRegistrationsDevices> value) {
        this.devices = value;
    }
    /**
     * Sets the issuedVia property value. The issuedVia property
     * @param value Value to set for the issuedVia property.
     */
    public void setIssuedVia(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsWalletRegistrationsIssuedVia value) {
        this.issuedVia = value;
    }
    /**
     * Sets the lastAddedAt property value. The lastAddedAt property
     * @param value Value to set for the lastAddedAt property.
     */
    public void setLastAddedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastAddedAt = value;
    }
    /**
     * Sets the lastSyncedAt property value. The lastSyncedAt property
     * @param value Value to set for the lastSyncedAt property.
     */
    public void setLastSyncedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastSyncedAt = value;
    }
    /**
     * Sets the lastUpdatedAt property value. The lastUpdatedAt property
     * @param value Value to set for the lastUpdatedAt property.
     */
    public void setLastUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastUpdatedAt = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final AccessMethodsGetResponseItemsWalletRegistrationsProvider value) {
        this.provider = value;
    }
}
