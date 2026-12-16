package eu.tillor.sdk.generated.orgs.item.automationhooks.item.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WithTokenPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * The accepted property
     */
    private Boolean accepted;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The duplicate property
     */
    private Boolean duplicate;
    /**
     * Instantiates a new {@link WithTokenPostResponse} and sets the default values.
     */
    public WithTokenPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WithTokenPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static WithTokenPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WithTokenPostResponse();
    }
    /**
     * Gets the accepted property value. The accepted property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAccepted() {
        return this.accepted;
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
     * Gets the duplicate property value. The duplicate property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDuplicate() {
        return this.duplicate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("accepted", (n) -> { this.setAccepted(n.getBooleanValue()); });
        deserializerMap.put("duplicate", (n) -> { this.setDuplicate(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("accepted", this.getAccepted());
        writer.writeBooleanValue("duplicate", this.getDuplicate());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accepted property value. The accepted property
     * @param value Value to set for the accepted property.
     */
    public void setAccepted(@jakarta.annotation.Nullable final Boolean value) {
        this.accepted = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the duplicate property value. The duplicate property
     * @param value Value to set for the duplicate property.
     */
    public void setDuplicate(@jakarta.annotation.Nullable final Boolean value) {
        this.duplicate = value;
    }
}
