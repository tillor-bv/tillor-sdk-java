package eu.tillor.sdk.generated.orgs.item.mandateagreements.item.device;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeviceGetResponseCreditor implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The creditorAddress property
     */
    private String creditorAddress;
    /**
     * The creditorId property
     */
    private String creditorId;
    /**
     * The creditorName property
     */
    private String creditorName;
    /**
     * The organizationAddress property
     */
    private DeviceGetResponseCreditorOrganizationAddress organizationAddress;
    /**
     * The organizationName property
     */
    private String organizationName;
    /**
     * Instantiates a new {@link DeviceGetResponseCreditor} and sets the default values.
     */
    public DeviceGetResponseCreditor() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeviceGetResponseCreditor}
     */
    @jakarta.annotation.Nonnull
    public static DeviceGetResponseCreditor createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeviceGetResponseCreditor();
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
     * Gets the creditorAddress property value. The creditorAddress property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreditorAddress() {
        return this.creditorAddress;
    }
    /**
     * Gets the creditorId property value. The creditorId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreditorId() {
        return this.creditorId;
    }
    /**
     * Gets the creditorName property value. The creditorName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreditorName() {
        return this.creditorName;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("creditorAddress", (n) -> { this.setCreditorAddress(n.getStringValue()); });
        deserializerMap.put("creditorId", (n) -> { this.setCreditorId(n.getStringValue()); });
        deserializerMap.put("creditorName", (n) -> { this.setCreditorName(n.getStringValue()); });
        deserializerMap.put("organizationAddress", (n) -> { this.setOrganizationAddress(n.getObjectValue(DeviceGetResponseCreditorOrganizationAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("organizationName", (n) -> { this.setOrganizationName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the organizationAddress property value. The organizationAddress property
     * @return a {@link DeviceGetResponseCreditorOrganizationAddress}
     */
    @jakarta.annotation.Nullable
    public DeviceGetResponseCreditorOrganizationAddress getOrganizationAddress() {
        return this.organizationAddress;
    }
    /**
     * Gets the organizationName property value. The organizationName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganizationName() {
        return this.organizationName;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("creditorAddress", this.getCreditorAddress());
        writer.writeStringValue("creditorId", this.getCreditorId());
        writer.writeStringValue("creditorName", this.getCreditorName());
        writer.writeObjectValue("organizationAddress", this.getOrganizationAddress());
        writer.writeStringValue("organizationName", this.getOrganizationName());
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
     * Sets the creditorAddress property value. The creditorAddress property
     * @param value Value to set for the creditorAddress property.
     */
    public void setCreditorAddress(@jakarta.annotation.Nullable final String value) {
        this.creditorAddress = value;
    }
    /**
     * Sets the creditorId property value. The creditorId property
     * @param value Value to set for the creditorId property.
     */
    public void setCreditorId(@jakarta.annotation.Nullable final String value) {
        this.creditorId = value;
    }
    /**
     * Sets the creditorName property value. The creditorName property
     * @param value Value to set for the creditorName property.
     */
    public void setCreditorName(@jakarta.annotation.Nullable final String value) {
        this.creditorName = value;
    }
    /**
     * Sets the organizationAddress property value. The organizationAddress property
     * @param value Value to set for the organizationAddress property.
     */
    public void setOrganizationAddress(@jakarta.annotation.Nullable final DeviceGetResponseCreditorOrganizationAddress value) {
        this.organizationAddress = value;
    }
    /**
     * Sets the organizationName property value. The organizationName property
     * @param value Value to set for the organizationName property.
     */
    public void setOrganizationName(@jakarta.annotation.Nullable final String value) {
        this.organizationName = value;
    }
}
