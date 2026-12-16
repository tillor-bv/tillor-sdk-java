package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GetOrganizationSettingsInvoicePrintTimingByChannel implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The BANK_TRANSFER property
     */
    private GetOrganizationSettingsInvoicePrintTimingByChannelBANKTRANSFER bANKTRANSFER;
    /**
     * The MANDATE property
     */
    private GetOrganizationSettingsInvoicePrintTimingByChannelMANDATE mANDATE;
    /**
     * The MANUAL property
     */
    private GetOrganizationSettingsInvoicePrintTimingByChannelMANUAL mANUAL;
    /**
     * The ONLINE property
     */
    private GetOrganizationSettingsInvoicePrintTimingByChannelONLINE oNLINE;
    /**
     * The TERMINAL property
     */
    private GetOrganizationSettingsInvoicePrintTimingByChannelTERMINAL tERMINAL;
    /**
     * Instantiates a new {@link GetOrganizationSettingsInvoicePrintTimingByChannel} and sets the default values.
     */
    public GetOrganizationSettingsInvoicePrintTimingByChannel() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetOrganizationSettingsInvoicePrintTimingByChannel}
     */
    @jakarta.annotation.Nonnull
    public static GetOrganizationSettingsInvoicePrintTimingByChannel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetOrganizationSettingsInvoicePrintTimingByChannel();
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
     * @return a {@link GetOrganizationSettingsInvoicePrintTimingByChannelBANKTRANSFER}
     */
    @jakarta.annotation.Nullable
    public GetOrganizationSettingsInvoicePrintTimingByChannelBANKTRANSFER getBANKTRANSFER() {
        return this.bANKTRANSFER;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("BANK_TRANSFER", (n) -> { this.setBANKTRANSFER(n.getEnumValue(GetOrganizationSettingsInvoicePrintTimingByChannelBANKTRANSFER::forValue)); });
        deserializerMap.put("MANDATE", (n) -> { this.setMANDATE(n.getEnumValue(GetOrganizationSettingsInvoicePrintTimingByChannelMANDATE::forValue)); });
        deserializerMap.put("MANUAL", (n) -> { this.setMANUAL(n.getEnumValue(GetOrganizationSettingsInvoicePrintTimingByChannelMANUAL::forValue)); });
        deserializerMap.put("ONLINE", (n) -> { this.setONLINE(n.getEnumValue(GetOrganizationSettingsInvoicePrintTimingByChannelONLINE::forValue)); });
        deserializerMap.put("TERMINAL", (n) -> { this.setTERMINAL(n.getEnumValue(GetOrganizationSettingsInvoicePrintTimingByChannelTERMINAL::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the MANDATE property value. The MANDATE property
     * @return a {@link GetOrganizationSettingsInvoicePrintTimingByChannelMANDATE}
     */
    @jakarta.annotation.Nullable
    public GetOrganizationSettingsInvoicePrintTimingByChannelMANDATE getMANDATE() {
        return this.mANDATE;
    }
    /**
     * Gets the MANUAL property value. The MANUAL property
     * @return a {@link GetOrganizationSettingsInvoicePrintTimingByChannelMANUAL}
     */
    @jakarta.annotation.Nullable
    public GetOrganizationSettingsInvoicePrintTimingByChannelMANUAL getMANUAL() {
        return this.mANUAL;
    }
    /**
     * Gets the ONLINE property value. The ONLINE property
     * @return a {@link GetOrganizationSettingsInvoicePrintTimingByChannelONLINE}
     */
    @jakarta.annotation.Nullable
    public GetOrganizationSettingsInvoicePrintTimingByChannelONLINE getONLINE() {
        return this.oNLINE;
    }
    /**
     * Gets the TERMINAL property value. The TERMINAL property
     * @return a {@link GetOrganizationSettingsInvoicePrintTimingByChannelTERMINAL}
     */
    @jakarta.annotation.Nullable
    public GetOrganizationSettingsInvoicePrintTimingByChannelTERMINAL getTERMINAL() {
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
    public void setBANKTRANSFER(@jakarta.annotation.Nullable final GetOrganizationSettingsInvoicePrintTimingByChannelBANKTRANSFER value) {
        this.bANKTRANSFER = value;
    }
    /**
     * Sets the MANDATE property value. The MANDATE property
     * @param value Value to set for the MANDATE property.
     */
    public void setMANDATE(@jakarta.annotation.Nullable final GetOrganizationSettingsInvoicePrintTimingByChannelMANDATE value) {
        this.mANDATE = value;
    }
    /**
     * Sets the MANUAL property value. The MANUAL property
     * @param value Value to set for the MANUAL property.
     */
    public void setMANUAL(@jakarta.annotation.Nullable final GetOrganizationSettingsInvoicePrintTimingByChannelMANUAL value) {
        this.mANUAL = value;
    }
    /**
     * Sets the ONLINE property value. The ONLINE property
     * @param value Value to set for the ONLINE property.
     */
    public void setONLINE(@jakarta.annotation.Nullable final GetOrganizationSettingsInvoicePrintTimingByChannelONLINE value) {
        this.oNLINE = value;
    }
    /**
     * Sets the TERMINAL property value. The TERMINAL property
     * @param value Value to set for the TERMINAL property.
     */
    public void setTERMINAL(@jakarta.annotation.Nullable final GetOrganizationSettingsInvoicePrintTimingByChannelTERMINAL value) {
        this.tERMINAL = value;
    }
}
