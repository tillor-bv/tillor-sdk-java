package eu.tillor.sdk.generated.orgs.item.invoices.item.restoreversion;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RestoreVersionPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The eventLogId property
     */
    private String eventLogId;
    /**
     * The force property
     */
    private Boolean force;
    /**
     * Instantiates a new {@link RestoreVersionPostRequestBody} and sets the default values.
     */
    public RestoreVersionPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RestoreVersionPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static RestoreVersionPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RestoreVersionPostRequestBody();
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
     * Gets the eventLogId property value. The eventLogId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEventLogId() {
        return this.eventLogId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("eventLogId", (n) -> { this.setEventLogId(n.getStringValue()); });
        deserializerMap.put("force", (n) -> { this.setForce(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the force property value. The force property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getForce() {
        return this.force;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("eventLogId", this.getEventLogId());
        writer.writeBooleanValue("force", this.getForce());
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
     * Sets the eventLogId property value. The eventLogId property
     * @param value Value to set for the eventLogId property.
     */
    public void setEventLogId(@jakarta.annotation.Nullable final String value) {
        this.eventLogId = value;
    }
    /**
     * Sets the force property value. The force property
     * @param value Value to set for the force property.
     */
    public void setForce(@jakarta.annotation.Nullable final Boolean value) {
        this.force = value;
    }
}
