package eu.tillor.sdk.generated.orgs.item.connectordevicekeys;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConnectorDeviceKeysPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The enrollmentProof property
     */
    private String enrollmentProof;
    /**
     * The fingerprint property
     */
    private String fingerprint;
    /**
     * The name property
     */
    private String name;
    /**
     * The publicKey property
     */
    private String publicKey;
    /**
     * Instantiates a new {@link ConnectorDeviceKeysPostRequestBody} and sets the default values.
     */
    public ConnectorDeviceKeysPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConnectorDeviceKeysPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ConnectorDeviceKeysPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConnectorDeviceKeysPostRequestBody();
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
     * Gets the enrollmentProof property value. The enrollmentProof property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEnrollmentProof() {
        return this.enrollmentProof;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("enrollmentProof", (n) -> { this.setEnrollmentProof(n.getStringValue()); });
        deserializerMap.put("fingerprint", (n) -> { this.setFingerprint(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("publicKey", (n) -> { this.setPublicKey(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fingerprint property value. The fingerprint property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFingerprint() {
        return this.fingerprint;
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
     * Gets the publicKey property value. The publicKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPublicKey() {
        return this.publicKey;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("enrollmentProof", this.getEnrollmentProof());
        writer.writeStringValue("fingerprint", this.getFingerprint());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("publicKey", this.getPublicKey());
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
     * Sets the enrollmentProof property value. The enrollmentProof property
     * @param value Value to set for the enrollmentProof property.
     */
    public void setEnrollmentProof(@jakarta.annotation.Nullable final String value) {
        this.enrollmentProof = value;
    }
    /**
     * Sets the fingerprint property value. The fingerprint property
     * @param value Value to set for the fingerprint property.
     */
    public void setFingerprint(@jakarta.annotation.Nullable final String value) {
        this.fingerprint = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the publicKey property value. The publicKey property
     * @param value Value to set for the publicKey property.
     */
    public void setPublicKey(@jakarta.annotation.Nullable final String value) {
        this.publicKey = value;
    }
}
