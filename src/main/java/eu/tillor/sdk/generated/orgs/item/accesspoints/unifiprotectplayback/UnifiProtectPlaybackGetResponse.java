package eu.tillor.sdk.generated.orgs.item.accesspoints.unifiprotectplayback;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UnifiProtectPlaybackGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * The accessPointCameras property
     */
    private UnifiProtectPlaybackGetResponseAccessPointCameras accessPointCameras;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The consoleId property
     */
    private String consoleId;
    /**
     * Instantiates a new {@link UnifiProtectPlaybackGetResponse} and sets the default values.
     */
    public UnifiProtectPlaybackGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UnifiProtectPlaybackGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static UnifiProtectPlaybackGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UnifiProtectPlaybackGetResponse();
    }
    /**
     * Gets the accessPointCameras property value. The accessPointCameras property
     * @return a {@link UnifiProtectPlaybackGetResponseAccessPointCameras}
     */
    @jakarta.annotation.Nullable
    public UnifiProtectPlaybackGetResponseAccessPointCameras getAccessPointCameras() {
        return this.accessPointCameras;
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
     * Gets the consoleId property value. The consoleId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConsoleId() {
        return this.consoleId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("accessPointCameras", (n) -> { this.setAccessPointCameras(n.getObjectValue(UnifiProtectPlaybackGetResponseAccessPointCameras::createFromDiscriminatorValue)); });
        deserializerMap.put("consoleId", (n) -> { this.setConsoleId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("accessPointCameras", this.getAccessPointCameras());
        writer.writeStringValue("consoleId", this.getConsoleId());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accessPointCameras property value. The accessPointCameras property
     * @param value Value to set for the accessPointCameras property.
     */
    public void setAccessPointCameras(@jakarta.annotation.Nullable final UnifiProtectPlaybackGetResponseAccessPointCameras value) {
        this.accessPointCameras = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the consoleId property value. The consoleId property
     * @param value Value to set for the consoleId property.
     */
    public void setConsoleId(@jakarta.annotation.Nullable final String value) {
        this.consoleId = value;
    }
}
