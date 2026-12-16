package eu.tillor.sdk.generated.orgs.item.weather;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WeatherGetResponseItemsMetadata implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The api property
     */
    private WeatherGetResponseItemsMetadataApi api;
    /**
     * The provider property
     */
    private String provider;
    /**
     * The sourceType property
     */
    private WeatherGetResponseItemsMetadataSourceType sourceType;
    /**
     * Instantiates a new {@link WeatherGetResponseItemsMetadata} and sets the default values.
     */
    public WeatherGetResponseItemsMetadata() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WeatherGetResponseItemsMetadata}
     */
    @jakarta.annotation.Nonnull
    public static WeatherGetResponseItemsMetadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WeatherGetResponseItemsMetadata();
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
     * Gets the api property value. The api property
     * @return a {@link WeatherGetResponseItemsMetadataApi}
     */
    @jakarta.annotation.Nullable
    public WeatherGetResponseItemsMetadataApi getApi() {
        return this.api;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("api", (n) -> { this.setApi(n.getEnumValue(WeatherGetResponseItemsMetadataApi::forValue)); });
        deserializerMap.put("provider", (n) -> { this.setProvider(n.getStringValue()); });
        deserializerMap.put("sourceType", (n) -> { this.setSourceType(n.getEnumValue(WeatherGetResponseItemsMetadataSourceType::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the provider property value. The provider property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProvider() {
        return this.provider;
    }
    /**
     * Gets the sourceType property value. The sourceType property
     * @return a {@link WeatherGetResponseItemsMetadataSourceType}
     */
    @jakarta.annotation.Nullable
    public WeatherGetResponseItemsMetadataSourceType getSourceType() {
        return this.sourceType;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("api", this.getApi());
        writer.writeStringValue("provider", this.getProvider());
        writer.writeEnumValue("sourceType", this.getSourceType());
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
     * Sets the api property value. The api property
     * @param value Value to set for the api property.
     */
    public void setApi(@jakarta.annotation.Nullable final WeatherGetResponseItemsMetadataApi value) {
        this.api = value;
    }
    /**
     * Sets the provider property value. The provider property
     * @param value Value to set for the provider property.
     */
    public void setProvider(@jakarta.annotation.Nullable final String value) {
        this.provider = value;
    }
    /**
     * Sets the sourceType property value. The sourceType property
     * @param value Value to set for the sourceType property.
     */
    public void setSourceType(@jakarta.annotation.Nullable final WeatherGetResponseItemsMetadataSourceType value) {
        this.sourceType = value;
    }
}
