package eu.tillor.sdk.generated.orgs.item.terminals.payments.item.followups;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FollowUpsPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The printA4 property
     */
    private Boolean printA4;
    /**
     * The sendEmail property
     */
    private Boolean sendEmail;
    /**
     * Instantiates a new {@link FollowUpsPutRequestBody} and sets the default values.
     */
    public FollowUpsPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FollowUpsPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static FollowUpsPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FollowUpsPutRequestBody();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("printA4", (n) -> { this.setPrintA4(n.getBooleanValue()); });
        deserializerMap.put("sendEmail", (n) -> { this.setSendEmail(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the printA4 property value. The printA4 property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPrintA4() {
        return this.printA4;
    }
    /**
     * Gets the sendEmail property value. The sendEmail property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSendEmail() {
        return this.sendEmail;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("printA4", this.getPrintA4());
        writer.writeBooleanValue("sendEmail", this.getSendEmail());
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
     * Sets the printA4 property value. The printA4 property
     * @param value Value to set for the printA4 property.
     */
    public void setPrintA4(@jakarta.annotation.Nullable final Boolean value) {
        this.printA4 = value;
    }
    /**
     * Sets the sendEmail property value. The sendEmail property
     * @param value Value to set for the sendEmail property.
     */
    public void setSendEmail(@jakarta.annotation.Nullable final Boolean value) {
        this.sendEmail = value;
    }
}
