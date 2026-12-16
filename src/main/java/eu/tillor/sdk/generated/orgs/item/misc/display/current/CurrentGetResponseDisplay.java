package eu.tillor.sdk.generated.orgs.item.misc.display.current;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CurrentGetResponseDisplay implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The kind property
     */
    private CurrentGetResponseDisplayKind kind;
    /**
     * The metadata property
     */
    private CurrentGetResponseDisplayMetadata metadata;
    /**
     * The sentAt property
     */
    private Double sentAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link CurrentGetResponseDisplay} and sets the default values.
     */
    public CurrentGetResponseDisplay() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CurrentGetResponseDisplay}
     */
    @jakarta.annotation.Nonnull
    public static CurrentGetResponseDisplay createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CurrentGetResponseDisplay();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(CurrentGetResponseDisplayKind::forValue)); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(CurrentGetResponseDisplayMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("sentAt", (n) -> { this.setSentAt(n.getDoubleValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the kind property value. The kind property
     * @return a {@link CurrentGetResponseDisplayKind}
     */
    @jakarta.annotation.Nullable
    public CurrentGetResponseDisplayKind getKind() {
        return this.kind;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link CurrentGetResponseDisplayMetadata}
     */
    @jakarta.annotation.Nullable
    public CurrentGetResponseDisplayMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the sentAt property value. The sentAt property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSentAt() {
        return this.sentAt;
    }
    /**
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("kind", this.getKind());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeDoubleValue("sentAt", this.getSentAt());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final CurrentGetResponseDisplayKind value) {
        this.kind = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final CurrentGetResponseDisplayMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the sentAt property value. The sentAt property
     * @param value Value to set for the sentAt property.
     */
    public void setSentAt(@jakarta.annotation.Nullable final Double value) {
        this.sentAt = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
}
