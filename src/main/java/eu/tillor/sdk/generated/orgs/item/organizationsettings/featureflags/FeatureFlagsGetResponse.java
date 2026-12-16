package eu.tillor.sdk.generated.orgs.item.organizationsettings.featureflags;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FeatureFlagsGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The lprAccessMethods property
     */
    private Boolean lprAccessMethods;
    /**
     * The nfcAccessMethods property
     */
    private Boolean nfcAccessMethods;
    /**
     * The pinCodeAccessMethods property
     */
    private Boolean pinCodeAccessMethods;
    /**
     * The qrCodeAccessMethods property
     */
    private Boolean qrCodeAccessMethods;
    /**
     * The sendRealEmailsOutsideProduction property
     */
    private Boolean sendRealEmailsOutsideProduction;
    /**
     * Instantiates a new {@link FeatureFlagsGetResponse} and sets the default values.
     */
    public FeatureFlagsGetResponse() {
        this.setAdditionalData(new HashMap<>());
        this.setLprAccessMethods(false);
        this.setNfcAccessMethods(false);
        this.setPinCodeAccessMethods(false);
        this.setQrCodeAccessMethods(false);
        this.setSendRealEmailsOutsideProduction(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FeatureFlagsGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static FeatureFlagsGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FeatureFlagsGetResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("lprAccessMethods", (n) -> { this.setLprAccessMethods(n.getBooleanValue()); });
        deserializerMap.put("nfcAccessMethods", (n) -> { this.setNfcAccessMethods(n.getBooleanValue()); });
        deserializerMap.put("pinCodeAccessMethods", (n) -> { this.setPinCodeAccessMethods(n.getBooleanValue()); });
        deserializerMap.put("qrCodeAccessMethods", (n) -> { this.setQrCodeAccessMethods(n.getBooleanValue()); });
        deserializerMap.put("sendRealEmailsOutsideProduction", (n) -> { this.setSendRealEmailsOutsideProduction(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the lprAccessMethods property value. The lprAccessMethods property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLprAccessMethods() {
        return this.lprAccessMethods;
    }
    /**
     * Gets the nfcAccessMethods property value. The nfcAccessMethods property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNfcAccessMethods() {
        return this.nfcAccessMethods;
    }
    /**
     * Gets the pinCodeAccessMethods property value. The pinCodeAccessMethods property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPinCodeAccessMethods() {
        return this.pinCodeAccessMethods;
    }
    /**
     * Gets the qrCodeAccessMethods property value. The qrCodeAccessMethods property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getQrCodeAccessMethods() {
        return this.qrCodeAccessMethods;
    }
    /**
     * Gets the sendRealEmailsOutsideProduction property value. The sendRealEmailsOutsideProduction property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSendRealEmailsOutsideProduction() {
        return this.sendRealEmailsOutsideProduction;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("lprAccessMethods", this.getLprAccessMethods());
        writer.writeBooleanValue("nfcAccessMethods", this.getNfcAccessMethods());
        writer.writeBooleanValue("pinCodeAccessMethods", this.getPinCodeAccessMethods());
        writer.writeBooleanValue("qrCodeAccessMethods", this.getQrCodeAccessMethods());
        writer.writeBooleanValue("sendRealEmailsOutsideProduction", this.getSendRealEmailsOutsideProduction());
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
     * Sets the lprAccessMethods property value. The lprAccessMethods property
     * @param value Value to set for the lprAccessMethods property.
     */
    public void setLprAccessMethods(@jakarta.annotation.Nullable final Boolean value) {
        this.lprAccessMethods = value;
    }
    /**
     * Sets the nfcAccessMethods property value. The nfcAccessMethods property
     * @param value Value to set for the nfcAccessMethods property.
     */
    public void setNfcAccessMethods(@jakarta.annotation.Nullable final Boolean value) {
        this.nfcAccessMethods = value;
    }
    /**
     * Sets the pinCodeAccessMethods property value. The pinCodeAccessMethods property
     * @param value Value to set for the pinCodeAccessMethods property.
     */
    public void setPinCodeAccessMethods(@jakarta.annotation.Nullable final Boolean value) {
        this.pinCodeAccessMethods = value;
    }
    /**
     * Sets the qrCodeAccessMethods property value. The qrCodeAccessMethods property
     * @param value Value to set for the qrCodeAccessMethods property.
     */
    public void setQrCodeAccessMethods(@jakarta.annotation.Nullable final Boolean value) {
        this.qrCodeAccessMethods = value;
    }
    /**
     * Sets the sendRealEmailsOutsideProduction property value. The sendRealEmailsOutsideProduction property
     * @param value Value to set for the sendRealEmailsOutsideProduction property.
     */
    public void setSendRealEmailsOutsideProduction(@jakarta.annotation.Nullable final Boolean value) {
        this.sendRealEmailsOutsideProduction = value;
    }
}
