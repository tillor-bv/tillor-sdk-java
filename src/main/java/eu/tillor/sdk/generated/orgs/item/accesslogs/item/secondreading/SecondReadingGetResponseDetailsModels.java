package eu.tillor.sdk.generated.orgs.item.accesslogs.item.secondreading;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SecondReadingGetResponseDetailsModels implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The detector property
     */
    private String detector;
    /**
     * The ocr property
     */
    private String ocr;
    /**
     * The reader property
     */
    private String reader;
    /**
     * Instantiates a new {@link SecondReadingGetResponseDetailsModels} and sets the default values.
     */
    public SecondReadingGetResponseDetailsModels() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SecondReadingGetResponseDetailsModels}
     */
    @jakarta.annotation.Nonnull
    public static SecondReadingGetResponseDetailsModels createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SecondReadingGetResponseDetailsModels();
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
     * Gets the detector property value. The detector property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDetector() {
        return this.detector;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("detector", (n) -> { this.setDetector(n.getStringValue()); });
        deserializerMap.put("ocr", (n) -> { this.setOcr(n.getStringValue()); });
        deserializerMap.put("reader", (n) -> { this.setReader(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the ocr property value. The ocr property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOcr() {
        return this.ocr;
    }
    /**
     * Gets the reader property value. The reader property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReader() {
        return this.reader;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("detector", this.getDetector());
        writer.writeStringValue("ocr", this.getOcr());
        writer.writeStringValue("reader", this.getReader());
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
     * Sets the detector property value. The detector property
     * @param value Value to set for the detector property.
     */
    public void setDetector(@jakarta.annotation.Nullable final String value) {
        this.detector = value;
    }
    /**
     * Sets the ocr property value. The ocr property
     * @param value Value to set for the ocr property.
     */
    public void setOcr(@jakarta.annotation.Nullable final String value) {
        this.ocr = value;
    }
    /**
     * Sets the reader property value. The reader property
     * @param value Value to set for the reader property.
     */
    public void setReader(@jakarta.annotation.Nullable final String value) {
        this.reader = value;
    }
}
