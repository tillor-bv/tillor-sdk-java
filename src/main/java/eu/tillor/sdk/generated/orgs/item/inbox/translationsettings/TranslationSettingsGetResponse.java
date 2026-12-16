package eu.tillor.sdk.generated.orgs.item.inbox.translationsettings;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TranslationSettingsGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The languageDetectionAvailable property
     */
    private Boolean languageDetectionAvailable;
    /**
     * Instantiates a new {@link TranslationSettingsGetResponse} and sets the default values.
     */
    public TranslationSettingsGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TranslationSettingsGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static TranslationSettingsGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TranslationSettingsGetResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("languageDetectionAvailable", (n) -> { this.setLanguageDetectionAvailable(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the languageDetectionAvailable property value. The languageDetectionAvailable property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLanguageDetectionAvailable() {
        return this.languageDetectionAvailable;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("languageDetectionAvailable", this.getLanguageDetectionAvailable());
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
     * Sets the languageDetectionAvailable property value. The languageDetectionAvailable property
     * @param value Value to set for the languageDetectionAvailable property.
     */
    public void setLanguageDetectionAvailable(@jakarta.annotation.Nullable final Boolean value) {
        this.languageDetectionAvailable = value;
    }
}
