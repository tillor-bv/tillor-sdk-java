package eu.tillor.sdk.generated.orgs.item.organizationsettings;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannel implements Parsable {
    /**
     * The BANK_TRANSFER property
     */
    private OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelBANKTRANSFER bANKTRANSFER;
    /**
     * The MANDATE property
     */
    private OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelMANDATE mANDATE;
    /**
     * The MANUAL property
     */
    private OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelMANUAL mANUAL;
    /**
     * The ONLINE property
     */
    private OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelONLINE oNLINE;
    /**
     * The TERMINAL property
     */
    private OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelTERMINAL tERMINAL;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannel}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannel();
    }
    /**
     * Gets the BANK_TRANSFER property value. The BANK_TRANSFER property
     * @return a {@link OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelBANKTRANSFER}
     */
    @jakarta.annotation.Nullable
    public OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelBANKTRANSFER getBANKTRANSFER() {
        return this.bANKTRANSFER;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("BANK_TRANSFER", (n) -> { this.setBANKTRANSFER(n.getEnumValue(OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelBANKTRANSFER::forValue)); });
        deserializerMap.put("MANDATE", (n) -> { this.setMANDATE(n.getEnumValue(OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelMANDATE::forValue)); });
        deserializerMap.put("MANUAL", (n) -> { this.setMANUAL(n.getEnumValue(OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelMANUAL::forValue)); });
        deserializerMap.put("ONLINE", (n) -> { this.setONLINE(n.getEnumValue(OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelONLINE::forValue)); });
        deserializerMap.put("TERMINAL", (n) -> { this.setTERMINAL(n.getEnumValue(OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelTERMINAL::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the MANDATE property value. The MANDATE property
     * @return a {@link OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelMANDATE}
     */
    @jakarta.annotation.Nullable
    public OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelMANDATE getMANDATE() {
        return this.mANDATE;
    }
    /**
     * Gets the MANUAL property value. The MANUAL property
     * @return a {@link OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelMANUAL}
     */
    @jakarta.annotation.Nullable
    public OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelMANUAL getMANUAL() {
        return this.mANUAL;
    }
    /**
     * Gets the ONLINE property value. The ONLINE property
     * @return a {@link OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelONLINE}
     */
    @jakarta.annotation.Nullable
    public OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelONLINE getONLINE() {
        return this.oNLINE;
    }
    /**
     * Gets the TERMINAL property value. The TERMINAL property
     * @return a {@link OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelTERMINAL}
     */
    @jakarta.annotation.Nullable
    public OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelTERMINAL getTERMINAL() {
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
    }
    /**
     * Sets the BANK_TRANSFER property value. The BANK_TRANSFER property
     * @param value Value to set for the BANK_TRANSFER property.
     */
    public void setBANKTRANSFER(@jakarta.annotation.Nullable final OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelBANKTRANSFER value) {
        this.bANKTRANSFER = value;
    }
    /**
     * Sets the MANDATE property value. The MANDATE property
     * @param value Value to set for the MANDATE property.
     */
    public void setMANDATE(@jakarta.annotation.Nullable final OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelMANDATE value) {
        this.mANDATE = value;
    }
    /**
     * Sets the MANUAL property value. The MANUAL property
     * @param value Value to set for the MANUAL property.
     */
    public void setMANUAL(@jakarta.annotation.Nullable final OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelMANUAL value) {
        this.mANUAL = value;
    }
    /**
     * Sets the ONLINE property value. The ONLINE property
     * @param value Value to set for the ONLINE property.
     */
    public void setONLINE(@jakarta.annotation.Nullable final OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelONLINE value) {
        this.oNLINE = value;
    }
    /**
     * Sets the TERMINAL property value. The TERMINAL property
     * @param value Value to set for the TERMINAL property.
     */
    public void setTERMINAL(@jakarta.annotation.Nullable final OrganizationSettingsPatchRequestBodyInvoicePrintTimingByChannelTERMINAL value) {
        this.tERMINAL = value;
    }
}
