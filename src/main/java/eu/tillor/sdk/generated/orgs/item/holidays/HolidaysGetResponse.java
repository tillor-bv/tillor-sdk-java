package eu.tillor.sdk.generated.orgs.item.holidays;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class HolidaysGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The countryIsoCode property
     */
    private String countryIsoCode;
    /**
     * The items property
     */
    private java.util.List<HolidaysGetResponseItems> items;
    /**
     * The languageIsoCode property
     */
    private String languageIsoCode;
    /**
     * Instantiates a new {@link HolidaysGetResponse} and sets the default values.
     */
    public HolidaysGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link HolidaysGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static HolidaysGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new HolidaysGetResponse();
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
     * Gets the countryIsoCode property value. The countryIsoCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCountryIsoCode() {
        return this.countryIsoCode;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("countryIsoCode", (n) -> { this.setCountryIsoCode(n.getStringValue()); });
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(HolidaysGetResponseItems::createFromDiscriminatorValue)); });
        deserializerMap.put("languageIsoCode", (n) -> { this.setLanguageIsoCode(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the items property value. The items property
     * @return a {@link java.util.List<HolidaysGetResponseItems>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<HolidaysGetResponseItems> getItems() {
        return this.items;
    }
    /**
     * Gets the languageIsoCode property value. The languageIsoCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLanguageIsoCode() {
        return this.languageIsoCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("countryIsoCode", this.getCountryIsoCode());
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeStringValue("languageIsoCode", this.getLanguageIsoCode());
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
     * Sets the countryIsoCode property value. The countryIsoCode property
     * @param value Value to set for the countryIsoCode property.
     */
    public void setCountryIsoCode(@jakarta.annotation.Nullable final String value) {
        this.countryIsoCode = value;
    }
    /**
     * Sets the items property value. The items property
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<HolidaysGetResponseItems> value) {
        this.items = value;
    }
    /**
     * Sets the languageIsoCode property value. The languageIsoCode property
     * @param value Value to set for the languageIsoCode property.
     */
    public void setLanguageIsoCode(@jakarta.annotation.Nullable final String value) {
        this.languageIsoCode = value;
    }
}
