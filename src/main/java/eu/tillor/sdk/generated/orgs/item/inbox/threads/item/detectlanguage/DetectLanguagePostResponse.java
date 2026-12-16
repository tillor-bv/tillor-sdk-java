package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.detectlanguage;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DetectLanguagePostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The detectedLocales property
     */
    private java.util.List<String> detectedLocales;
    /**
     * The translatedCount property
     */
    private Integer translatedCount;
    /**
     * Instantiates a new {@link DetectLanguagePostResponse} and sets the default values.
     */
    public DetectLanguagePostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DetectLanguagePostResponse}
     */
    @jakarta.annotation.Nonnull
    public static DetectLanguagePostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DetectLanguagePostResponse();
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
     * Gets the detectedLocales property value. The detectedLocales property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getDetectedLocales() {
        return this.detectedLocales;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("detectedLocales", (n) -> { this.setDetectedLocales(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("translatedCount", (n) -> { this.setTranslatedCount(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the translatedCount property value. The translatedCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTranslatedCount() {
        return this.translatedCount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("detectedLocales", this.getDetectedLocales());
        writer.writeIntegerValue("translatedCount", this.getTranslatedCount());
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
     * Sets the detectedLocales property value. The detectedLocales property
     * @param value Value to set for the detectedLocales property.
     */
    public void setDetectedLocales(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.detectedLocales = value;
    }
    /**
     * Sets the translatedCount property value. The translatedCount property
     * @param value Value to set for the translatedCount property.
     */
    public void setTranslatedCount(@jakarta.annotation.Nullable final Integer value) {
        this.translatedCount = value;
    }
}
