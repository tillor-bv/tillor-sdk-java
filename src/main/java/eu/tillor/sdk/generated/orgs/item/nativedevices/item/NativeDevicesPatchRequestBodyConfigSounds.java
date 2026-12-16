package eu.tillor.sdk.generated.orgs.item.nativedevices.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDevicesPatchRequestBodyConfigSounds implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The batteryLow property
     */
    private String batteryLow;
    /**
     * The birthday property
     */
    private String birthday;
    /**
     * The invoicePaid property
     */
    private String invoicePaid;
    /**
     * The nfcFail property
     */
    private String nfcFail;
    /**
     * The nfcSuccess property
     */
    private String nfcSuccess;
    /**
     * The pdfReceived property
     */
    private String pdfReceived;
    /**
     * The updateComplete property
     */
    private String updateComplete;
    /**
     * Instantiates a new {@link NativeDevicesPatchRequestBodyConfigSounds} and sets the default values.
     */
    public NativeDevicesPatchRequestBodyConfigSounds() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDevicesPatchRequestBodyConfigSounds}
     */
    @jakarta.annotation.Nonnull
    public static NativeDevicesPatchRequestBodyConfigSounds createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDevicesPatchRequestBodyConfigSounds();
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
     * Gets the batteryLow property value. The batteryLow property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBatteryLow() {
        return this.batteryLow;
    }
    /**
     * Gets the birthday property value. The birthday property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBirthday() {
        return this.birthday;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("batteryLow", (n) -> { this.setBatteryLow(n.getStringValue()); });
        deserializerMap.put("birthday", (n) -> { this.setBirthday(n.getStringValue()); });
        deserializerMap.put("invoicePaid", (n) -> { this.setInvoicePaid(n.getStringValue()); });
        deserializerMap.put("nfcFail", (n) -> { this.setNfcFail(n.getStringValue()); });
        deserializerMap.put("nfcSuccess", (n) -> { this.setNfcSuccess(n.getStringValue()); });
        deserializerMap.put("pdfReceived", (n) -> { this.setPdfReceived(n.getStringValue()); });
        deserializerMap.put("updateComplete", (n) -> { this.setUpdateComplete(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the invoicePaid property value. The invoicePaid property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoicePaid() {
        return this.invoicePaid;
    }
    /**
     * Gets the nfcFail property value. The nfcFail property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNfcFail() {
        return this.nfcFail;
    }
    /**
     * Gets the nfcSuccess property value. The nfcSuccess property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNfcSuccess() {
        return this.nfcSuccess;
    }
    /**
     * Gets the pdfReceived property value. The pdfReceived property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPdfReceived() {
        return this.pdfReceived;
    }
    /**
     * Gets the updateComplete property value. The updateComplete property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUpdateComplete() {
        return this.updateComplete;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("batteryLow", this.getBatteryLow());
        writer.writeStringValue("birthday", this.getBirthday());
        writer.writeStringValue("invoicePaid", this.getInvoicePaid());
        writer.writeStringValue("nfcFail", this.getNfcFail());
        writer.writeStringValue("nfcSuccess", this.getNfcSuccess());
        writer.writeStringValue("pdfReceived", this.getPdfReceived());
        writer.writeStringValue("updateComplete", this.getUpdateComplete());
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
     * Sets the batteryLow property value. The batteryLow property
     * @param value Value to set for the batteryLow property.
     */
    public void setBatteryLow(@jakarta.annotation.Nullable final String value) {
        this.batteryLow = value;
    }
    /**
     * Sets the birthday property value. The birthday property
     * @param value Value to set for the birthday property.
     */
    public void setBirthday(@jakarta.annotation.Nullable final String value) {
        this.birthday = value;
    }
    /**
     * Sets the invoicePaid property value. The invoicePaid property
     * @param value Value to set for the invoicePaid property.
     */
    public void setInvoicePaid(@jakarta.annotation.Nullable final String value) {
        this.invoicePaid = value;
    }
    /**
     * Sets the nfcFail property value. The nfcFail property
     * @param value Value to set for the nfcFail property.
     */
    public void setNfcFail(@jakarta.annotation.Nullable final String value) {
        this.nfcFail = value;
    }
    /**
     * Sets the nfcSuccess property value. The nfcSuccess property
     * @param value Value to set for the nfcSuccess property.
     */
    public void setNfcSuccess(@jakarta.annotation.Nullable final String value) {
        this.nfcSuccess = value;
    }
    /**
     * Sets the pdfReceived property value. The pdfReceived property
     * @param value Value to set for the pdfReceived property.
     */
    public void setPdfReceived(@jakarta.annotation.Nullable final String value) {
        this.pdfReceived = value;
    }
    /**
     * Sets the updateComplete property value. The updateComplete property
     * @param value Value to set for the updateComplete property.
     */
    public void setUpdateComplete(@jakarta.annotation.Nullable final String value) {
        this.updateComplete = value;
    }
}
