package eu.tillor.sdk.generated.orgs.item.nfctags.item.selfservice.blocked;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BlockedPutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Also takes 1/0, yes/no, on/off, or the bare flag (`?name`) for true.
     */
    private Boolean blocked;
    /**
     * The verificationCode property
     */
    private String verificationCode;
    /**
     * Instantiates a new {@link BlockedPutRequestBody} and sets the default values.
     */
    public BlockedPutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BlockedPutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static BlockedPutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BlockedPutRequestBody();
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
     * Gets the blocked property value. Also takes 1/0, yes/no, on/off, or the bare flag (`?name`) for true.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBlocked() {
        return this.blocked;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("blocked", (n) -> { this.setBlocked(n.getBooleanValue()); });
        deserializerMap.put("verificationCode", (n) -> { this.setVerificationCode(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the verificationCode property value. The verificationCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVerificationCode() {
        return this.verificationCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("blocked", this.getBlocked());
        writer.writeStringValue("verificationCode", this.getVerificationCode());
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
     * Sets the blocked property value. Also takes 1/0, yes/no, on/off, or the bare flag (`?name`) for true.
     * @param value Value to set for the blocked property.
     */
    public void setBlocked(@jakarta.annotation.Nullable final Boolean value) {
        this.blocked = value;
    }
    /**
     * Sets the verificationCode property value. The verificationCode property
     * @param value Value to set for the verificationCode property.
     */
    public void setVerificationCode(@jakarta.annotation.Nullable final String value) {
        this.verificationCode = value;
    }
}
