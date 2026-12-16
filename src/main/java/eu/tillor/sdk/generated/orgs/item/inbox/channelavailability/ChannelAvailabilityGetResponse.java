package eu.tillor.sdk.generated.orgs.item.inbox.channelavailability;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ChannelAvailabilityGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The INSTAGRAM property
     */
    private Boolean iNSTAGRAM;
    /**
     * The MESSENGER property
     */
    private Boolean mESSENGER;
    /**
     * The WEBSITE property
     */
    private Boolean wEBSITE;
    /**
     * The WHATSAPP property
     */
    private Boolean wHATSAPP;
    /**
     * Instantiates a new {@link ChannelAvailabilityGetResponse} and sets the default values.
     */
    public ChannelAvailabilityGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ChannelAvailabilityGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static ChannelAvailabilityGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ChannelAvailabilityGetResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("INSTAGRAM", (n) -> { this.setINSTAGRAM(n.getBooleanValue()); });
        deserializerMap.put("MESSENGER", (n) -> { this.setMESSENGER(n.getBooleanValue()); });
        deserializerMap.put("WEBSITE", (n) -> { this.setWEBSITE(n.getBooleanValue()); });
        deserializerMap.put("WHATSAPP", (n) -> { this.setWHATSAPP(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the INSTAGRAM property value. The INSTAGRAM property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getINSTAGRAM() {
        return this.iNSTAGRAM;
    }
    /**
     * Gets the MESSENGER property value. The MESSENGER property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMESSENGER() {
        return this.mESSENGER;
    }
    /**
     * Gets the WEBSITE property value. The WEBSITE property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getWEBSITE() {
        return this.wEBSITE;
    }
    /**
     * Gets the WHATSAPP property value. The WHATSAPP property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getWHATSAPP() {
        return this.wHATSAPP;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("INSTAGRAM", this.getINSTAGRAM());
        writer.writeBooleanValue("MESSENGER", this.getMESSENGER());
        writer.writeBooleanValue("WEBSITE", this.getWEBSITE());
        writer.writeBooleanValue("WHATSAPP", this.getWHATSAPP());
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
     * Sets the INSTAGRAM property value. The INSTAGRAM property
     * @param value Value to set for the INSTAGRAM property.
     */
    public void setINSTAGRAM(@jakarta.annotation.Nullable final Boolean value) {
        this.iNSTAGRAM = value;
    }
    /**
     * Sets the MESSENGER property value. The MESSENGER property
     * @param value Value to set for the MESSENGER property.
     */
    public void setMESSENGER(@jakarta.annotation.Nullable final Boolean value) {
        this.mESSENGER = value;
    }
    /**
     * Sets the WEBSITE property value. The WEBSITE property
     * @param value Value to set for the WEBSITE property.
     */
    public void setWEBSITE(@jakarta.annotation.Nullable final Boolean value) {
        this.wEBSITE = value;
    }
    /**
     * Sets the WHATSAPP property value. The WHATSAPP property
     * @param value Value to set for the WHATSAPP property.
     */
    public void setWHATSAPP(@jakarta.annotation.Nullable final Boolean value) {
        this.wHATSAPP = value;
    }
}
