package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeleteWalletPassBackgroundInvoicePrintTimingByChannel implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The BANK_TRANSFER property
     */
    private DeleteWalletPassBackgroundInvoicePrintTimingByChannelBANKTRANSFER bANKTRANSFER;
    /**
     * The MANDATE property
     */
    private DeleteWalletPassBackgroundInvoicePrintTimingByChannelMANDATE mANDATE;
    /**
     * The MANUAL property
     */
    private DeleteWalletPassBackgroundInvoicePrintTimingByChannelMANUAL mANUAL;
    /**
     * The ONLINE property
     */
    private DeleteWalletPassBackgroundInvoicePrintTimingByChannelONLINE oNLINE;
    /**
     * The TERMINAL property
     */
    private DeleteWalletPassBackgroundInvoicePrintTimingByChannelTERMINAL tERMINAL;
    /**
     * Instantiates a new {@link DeleteWalletPassBackgroundInvoicePrintTimingByChannel} and sets the default values.
     */
    public DeleteWalletPassBackgroundInvoicePrintTimingByChannel() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeleteWalletPassBackgroundInvoicePrintTimingByChannel}
     */
    @jakarta.annotation.Nonnull
    public static DeleteWalletPassBackgroundInvoicePrintTimingByChannel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeleteWalletPassBackgroundInvoicePrintTimingByChannel();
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
     * Gets the BANK_TRANSFER property value. The BANK_TRANSFER property
     * @return a {@link DeleteWalletPassBackgroundInvoicePrintTimingByChannelBANKTRANSFER}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundInvoicePrintTimingByChannelBANKTRANSFER getBANKTRANSFER() {
        return this.bANKTRANSFER;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("BANK_TRANSFER", (n) -> { this.setBANKTRANSFER(n.getEnumValue(DeleteWalletPassBackgroundInvoicePrintTimingByChannelBANKTRANSFER::forValue)); });
        deserializerMap.put("MANDATE", (n) -> { this.setMANDATE(n.getEnumValue(DeleteWalletPassBackgroundInvoicePrintTimingByChannelMANDATE::forValue)); });
        deserializerMap.put("MANUAL", (n) -> { this.setMANUAL(n.getEnumValue(DeleteWalletPassBackgroundInvoicePrintTimingByChannelMANUAL::forValue)); });
        deserializerMap.put("ONLINE", (n) -> { this.setONLINE(n.getEnumValue(DeleteWalletPassBackgroundInvoicePrintTimingByChannelONLINE::forValue)); });
        deserializerMap.put("TERMINAL", (n) -> { this.setTERMINAL(n.getEnumValue(DeleteWalletPassBackgroundInvoicePrintTimingByChannelTERMINAL::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the MANDATE property value. The MANDATE property
     * @return a {@link DeleteWalletPassBackgroundInvoicePrintTimingByChannelMANDATE}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundInvoicePrintTimingByChannelMANDATE getMANDATE() {
        return this.mANDATE;
    }
    /**
     * Gets the MANUAL property value. The MANUAL property
     * @return a {@link DeleteWalletPassBackgroundInvoicePrintTimingByChannelMANUAL}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundInvoicePrintTimingByChannelMANUAL getMANUAL() {
        return this.mANUAL;
    }
    /**
     * Gets the ONLINE property value. The ONLINE property
     * @return a {@link DeleteWalletPassBackgroundInvoicePrintTimingByChannelONLINE}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundInvoicePrintTimingByChannelONLINE getONLINE() {
        return this.oNLINE;
    }
    /**
     * Gets the TERMINAL property value. The TERMINAL property
     * @return a {@link DeleteWalletPassBackgroundInvoicePrintTimingByChannelTERMINAL}
     */
    @jakarta.annotation.Nullable
    public DeleteWalletPassBackgroundInvoicePrintTimingByChannelTERMINAL getTERMINAL() {
        return this.tERMINAL;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("BANK_TRANSFER", this.getBANKTRANSFER());
        writer.writeEnumValue("MANDATE", this.getMANDATE());
        writer.writeEnumValue("MANUAL", this.getMANUAL());
        writer.writeEnumValue("ONLINE", this.getONLINE());
        writer.writeEnumValue("TERMINAL", this.getTERMINAL());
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
     * Sets the BANK_TRANSFER property value. The BANK_TRANSFER property
     * @param value Value to set for the BANK_TRANSFER property.
     */
    public void setBANKTRANSFER(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundInvoicePrintTimingByChannelBANKTRANSFER value) {
        this.bANKTRANSFER = value;
    }
    /**
     * Sets the MANDATE property value. The MANDATE property
     * @param value Value to set for the MANDATE property.
     */
    public void setMANDATE(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundInvoicePrintTimingByChannelMANDATE value) {
        this.mANDATE = value;
    }
    /**
     * Sets the MANUAL property value. The MANUAL property
     * @param value Value to set for the MANUAL property.
     */
    public void setMANUAL(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundInvoicePrintTimingByChannelMANUAL value) {
        this.mANUAL = value;
    }
    /**
     * Sets the ONLINE property value. The ONLINE property
     * @param value Value to set for the ONLINE property.
     */
    public void setONLINE(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundInvoicePrintTimingByChannelONLINE value) {
        this.oNLINE = value;
    }
    /**
     * Sets the TERMINAL property value. The TERMINAL property
     * @param value Value to set for the TERMINAL property.
     */
    public void setTERMINAL(@jakarta.annotation.Nullable final DeleteWalletPassBackgroundInvoicePrintTimingByChannelTERMINAL value) {
        this.tERMINAL = value;
    }
}
