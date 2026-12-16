package eu.tillor.sdk.generated.orgs.item.printer.printpdf;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PrintPdfPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The borderless property
     */
    private Boolean borderless;
    /**
     * The colorMode property
     */
    private PrintPdfPostRequestBodyColorMode colorMode;
    /**
     * The copies property
     */
    private Integer copies;
    /**
     * The doubleSided property
     */
    private Boolean doubleSided;
    /**
     * The paperRotation property
     */
    private PrintPdfPostRequestBodyPaperRotation paperRotation;
    /**
     * The paperSize property
     */
    private PrintPdfPostRequestBodyPaperSize paperSize;
    /**
     * The pdfUrl property
     */
    private String pdfUrl;
    /**
     * The printQuality property
     */
    private PrintPdfPostRequestBodyPrintQuality printQuality;
    /**
     * Instantiates a new {@link PrintPdfPostRequestBody} and sets the default values.
     */
    public PrintPdfPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setBorderless(true);
        this.setColorMode(PrintPdfPostRequestBodyColorMode.forValue("color"));
        this.setCopies(1);
        this.setDoubleSided(true);
        this.setPaperRotation(PrintPdfPostRequestBodyPaperRotation.forValue("portrait"));
        this.setPaperSize(PrintPdfPostRequestBodyPaperSize.forValue("a4"));
        this.setPrintQuality(PrintPdfPostRequestBodyPrintQuality.forValue("fastest"));
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PrintPdfPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PrintPdfPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PrintPdfPostRequestBody();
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
     * Gets the borderless property value. The borderless property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getBorderless() {
        return this.borderless;
    }
    /**
     * Gets the colorMode property value. The colorMode property
     * @return a {@link PrintPdfPostRequestBodyColorMode}
     */
    @jakarta.annotation.Nullable
    public PrintPdfPostRequestBodyColorMode getColorMode() {
        return this.colorMode;
    }
    /**
     * Gets the copies property value. The copies property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getCopies() {
        return this.copies;
    }
    /**
     * Gets the doubleSided property value. The doubleSided property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDoubleSided() {
        return this.doubleSided;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("borderless", (n) -> { this.setBorderless(n.getBooleanValue()); });
        deserializerMap.put("colorMode", (n) -> { this.setColorMode(n.getEnumValue(PrintPdfPostRequestBodyColorMode::forValue)); });
        deserializerMap.put("copies", (n) -> { this.setCopies(n.getIntegerValue()); });
        deserializerMap.put("doubleSided", (n) -> { this.setDoubleSided(n.getBooleanValue()); });
        deserializerMap.put("paperRotation", (n) -> { this.setPaperRotation(n.getEnumValue(PrintPdfPostRequestBodyPaperRotation::forValue)); });
        deserializerMap.put("paperSize", (n) -> { this.setPaperSize(n.getEnumValue(PrintPdfPostRequestBodyPaperSize::forValue)); });
        deserializerMap.put("pdfUrl", (n) -> { this.setPdfUrl(n.getStringValue()); });
        deserializerMap.put("printQuality", (n) -> { this.setPrintQuality(n.getEnumValue(PrintPdfPostRequestBodyPrintQuality::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the paperRotation property value. The paperRotation property
     * @return a {@link PrintPdfPostRequestBodyPaperRotation}
     */
    @jakarta.annotation.Nullable
    public PrintPdfPostRequestBodyPaperRotation getPaperRotation() {
        return this.paperRotation;
    }
    /**
     * Gets the paperSize property value. The paperSize property
     * @return a {@link PrintPdfPostRequestBodyPaperSize}
     */
    @jakarta.annotation.Nullable
    public PrintPdfPostRequestBodyPaperSize getPaperSize() {
        return this.paperSize;
    }
    /**
     * Gets the pdfUrl property value. The pdfUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPdfUrl() {
        return this.pdfUrl;
    }
    /**
     * Gets the printQuality property value. The printQuality property
     * @return a {@link PrintPdfPostRequestBodyPrintQuality}
     */
    @jakarta.annotation.Nullable
    public PrintPdfPostRequestBodyPrintQuality getPrintQuality() {
        return this.printQuality;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("borderless", this.getBorderless());
        writer.writeEnumValue("colorMode", this.getColorMode());
        writer.writeIntegerValue("copies", this.getCopies());
        writer.writeBooleanValue("doubleSided", this.getDoubleSided());
        writer.writeEnumValue("paperRotation", this.getPaperRotation());
        writer.writeEnumValue("paperSize", this.getPaperSize());
        writer.writeStringValue("pdfUrl", this.getPdfUrl());
        writer.writeEnumValue("printQuality", this.getPrintQuality());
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
     * Sets the borderless property value. The borderless property
     * @param value Value to set for the borderless property.
     */
    public void setBorderless(@jakarta.annotation.Nullable final Boolean value) {
        this.borderless = value;
    }
    /**
     * Sets the colorMode property value. The colorMode property
     * @param value Value to set for the colorMode property.
     */
    public void setColorMode(@jakarta.annotation.Nullable final PrintPdfPostRequestBodyColorMode value) {
        this.colorMode = value;
    }
    /**
     * Sets the copies property value. The copies property
     * @param value Value to set for the copies property.
     */
    public void setCopies(@jakarta.annotation.Nullable final Integer value) {
        this.copies = value;
    }
    /**
     * Sets the doubleSided property value. The doubleSided property
     * @param value Value to set for the doubleSided property.
     */
    public void setDoubleSided(@jakarta.annotation.Nullable final Boolean value) {
        this.doubleSided = value;
    }
    /**
     * Sets the paperRotation property value. The paperRotation property
     * @param value Value to set for the paperRotation property.
     */
    public void setPaperRotation(@jakarta.annotation.Nullable final PrintPdfPostRequestBodyPaperRotation value) {
        this.paperRotation = value;
    }
    /**
     * Sets the paperSize property value. The paperSize property
     * @param value Value to set for the paperSize property.
     */
    public void setPaperSize(@jakarta.annotation.Nullable final PrintPdfPostRequestBodyPaperSize value) {
        this.paperSize = value;
    }
    /**
     * Sets the pdfUrl property value. The pdfUrl property
     * @param value Value to set for the pdfUrl property.
     */
    public void setPdfUrl(@jakarta.annotation.Nullable final String value) {
        this.pdfUrl = value;
    }
    /**
     * Sets the printQuality property value. The printQuality property
     * @param value Value to set for the printQuality property.
     */
    public void setPrintQuality(@jakarta.annotation.Nullable final PrintPdfPostRequestBodyPrintQuality value) {
        this.printQuality = value;
    }
}
