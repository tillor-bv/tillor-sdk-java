package eu.tillor.sdk.generated.orgs.item.inbox.threads.item.previewoutboundtranslation;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PreviewOutboundTranslationPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The needed property
     */
    private Boolean needed;
    /**
     * The sameLanguage property
     */
    private Boolean sameLanguage;
    /**
     * The sourceLanguageName property
     */
    private String sourceLanguageName;
    /**
     * The sourceLocale property
     */
    private String sourceLocale;
    /**
     * The targetLanguageName property
     */
    private String targetLanguageName;
    /**
     * The targetLocale property
     */
    private String targetLocale;
    /**
     * The translatedBody property
     */
    private String translatedBody;
    /**
     * Instantiates a new {@link PreviewOutboundTranslationPostResponse} and sets the default values.
     */
    public PreviewOutboundTranslationPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewOutboundTranslationPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static PreviewOutboundTranslationPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewOutboundTranslationPostResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("needed", (n) -> { this.setNeeded(n.getBooleanValue()); });
        deserializerMap.put("sameLanguage", (n) -> { this.setSameLanguage(n.getBooleanValue()); });
        deserializerMap.put("sourceLanguageName", (n) -> { this.setSourceLanguageName(n.getStringValue()); });
        deserializerMap.put("sourceLocale", (n) -> { this.setSourceLocale(n.getStringValue()); });
        deserializerMap.put("targetLanguageName", (n) -> { this.setTargetLanguageName(n.getStringValue()); });
        deserializerMap.put("targetLocale", (n) -> { this.setTargetLocale(n.getStringValue()); });
        deserializerMap.put("translatedBody", (n) -> { this.setTranslatedBody(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the needed property value. The needed property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNeeded() {
        return this.needed;
    }
    /**
     * Gets the sameLanguage property value. The sameLanguage property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSameLanguage() {
        return this.sameLanguage;
    }
    /**
     * Gets the sourceLanguageName property value. The sourceLanguageName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceLanguageName() {
        return this.sourceLanguageName;
    }
    /**
     * Gets the sourceLocale property value. The sourceLocale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSourceLocale() {
        return this.sourceLocale;
    }
    /**
     * Gets the targetLanguageName property value. The targetLanguageName property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTargetLanguageName() {
        return this.targetLanguageName;
    }
    /**
     * Gets the targetLocale property value. The targetLocale property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTargetLocale() {
        return this.targetLocale;
    }
    /**
     * Gets the translatedBody property value. The translatedBody property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTranslatedBody() {
        return this.translatedBody;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("needed", this.getNeeded());
        writer.writeBooleanValue("sameLanguage", this.getSameLanguage());
        writer.writeStringValue("sourceLanguageName", this.getSourceLanguageName());
        writer.writeStringValue("sourceLocale", this.getSourceLocale());
        writer.writeStringValue("targetLanguageName", this.getTargetLanguageName());
        writer.writeStringValue("targetLocale", this.getTargetLocale());
        writer.writeStringValue("translatedBody", this.getTranslatedBody());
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
     * Sets the needed property value. The needed property
     * @param value Value to set for the needed property.
     */
    public void setNeeded(@jakarta.annotation.Nullable final Boolean value) {
        this.needed = value;
    }
    /**
     * Sets the sameLanguage property value. The sameLanguage property
     * @param value Value to set for the sameLanguage property.
     */
    public void setSameLanguage(@jakarta.annotation.Nullable final Boolean value) {
        this.sameLanguage = value;
    }
    /**
     * Sets the sourceLanguageName property value. The sourceLanguageName property
     * @param value Value to set for the sourceLanguageName property.
     */
    public void setSourceLanguageName(@jakarta.annotation.Nullable final String value) {
        this.sourceLanguageName = value;
    }
    /**
     * Sets the sourceLocale property value. The sourceLocale property
     * @param value Value to set for the sourceLocale property.
     */
    public void setSourceLocale(@jakarta.annotation.Nullable final String value) {
        this.sourceLocale = value;
    }
    /**
     * Sets the targetLanguageName property value. The targetLanguageName property
     * @param value Value to set for the targetLanguageName property.
     */
    public void setTargetLanguageName(@jakarta.annotation.Nullable final String value) {
        this.targetLanguageName = value;
    }
    /**
     * Sets the targetLocale property value. The targetLocale property
     * @param value Value to set for the targetLocale property.
     */
    public void setTargetLocale(@jakarta.annotation.Nullable final String value) {
        this.targetLocale = value;
    }
    /**
     * Sets the translatedBody property value. The translatedBody property
     * @param value Value to set for the translatedBody property.
     */
    public void setTranslatedBody(@jakarta.annotation.Nullable final String value) {
        this.translatedBody = value;
    }
}
