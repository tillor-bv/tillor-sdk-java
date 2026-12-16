package eu.tillor.sdk.generated.orgs.item.booking.catalog;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CatalogGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * The accommodations property
     */
    private java.util.List<CatalogGetResponseAccommodations> accommodations;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The closures property
     */
    private java.util.List<CatalogGetResponseClosures> closures;
    /**
     * The extras property
     */
    private java.util.List<CatalogGetResponseExtras> extras;
    /**
     * The promoCodes property
     */
    private java.util.List<CatalogGetResponsePromoCodes> promoCodes;
    /**
     * The rates property
     */
    private java.util.List<CatalogGetResponseRates> rates;
    /**
     * Instantiates a new {@link CatalogGetResponse} and sets the default values.
     */
    public CatalogGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CatalogGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static CatalogGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CatalogGetResponse();
    }
    /**
     * Gets the accommodations property value. The accommodations property
     * @return a {@link java.util.List<CatalogGetResponseAccommodations>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CatalogGetResponseAccommodations> getAccommodations() {
        return this.accommodations;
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
     * Gets the closures property value. The closures property
     * @return a {@link java.util.List<CatalogGetResponseClosures>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CatalogGetResponseClosures> getClosures() {
        return this.closures;
    }
    /**
     * Gets the extras property value. The extras property
     * @return a {@link java.util.List<CatalogGetResponseExtras>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CatalogGetResponseExtras> getExtras() {
        return this.extras;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("accommodations", (n) -> { this.setAccommodations(n.getCollectionOfObjectValues(CatalogGetResponseAccommodations::createFromDiscriminatorValue)); });
        deserializerMap.put("closures", (n) -> { this.setClosures(n.getCollectionOfObjectValues(CatalogGetResponseClosures::createFromDiscriminatorValue)); });
        deserializerMap.put("extras", (n) -> { this.setExtras(n.getCollectionOfObjectValues(CatalogGetResponseExtras::createFromDiscriminatorValue)); });
        deserializerMap.put("promoCodes", (n) -> { this.setPromoCodes(n.getCollectionOfObjectValues(CatalogGetResponsePromoCodes::createFromDiscriminatorValue)); });
        deserializerMap.put("rates", (n) -> { this.setRates(n.getCollectionOfObjectValues(CatalogGetResponseRates::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the promoCodes property value. The promoCodes property
     * @return a {@link java.util.List<CatalogGetResponsePromoCodes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CatalogGetResponsePromoCodes> getPromoCodes() {
        return this.promoCodes;
    }
    /**
     * Gets the rates property value. The rates property
     * @return a {@link java.util.List<CatalogGetResponseRates>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CatalogGetResponseRates> getRates() {
        return this.rates;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("accommodations", this.getAccommodations());
        writer.writeCollectionOfObjectValues("closures", this.getClosures());
        writer.writeCollectionOfObjectValues("extras", this.getExtras());
        writer.writeCollectionOfObjectValues("promoCodes", this.getPromoCodes());
        writer.writeCollectionOfObjectValues("rates", this.getRates());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the accommodations property value. The accommodations property
     * @param value Value to set for the accommodations property.
     */
    public void setAccommodations(@jakarta.annotation.Nullable final java.util.List<CatalogGetResponseAccommodations> value) {
        this.accommodations = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the closures property value. The closures property
     * @param value Value to set for the closures property.
     */
    public void setClosures(@jakarta.annotation.Nullable final java.util.List<CatalogGetResponseClosures> value) {
        this.closures = value;
    }
    /**
     * Sets the extras property value. The extras property
     * @param value Value to set for the extras property.
     */
    public void setExtras(@jakarta.annotation.Nullable final java.util.List<CatalogGetResponseExtras> value) {
        this.extras = value;
    }
    /**
     * Sets the promoCodes property value. The promoCodes property
     * @param value Value to set for the promoCodes property.
     */
    public void setPromoCodes(@jakarta.annotation.Nullable final java.util.List<CatalogGetResponsePromoCodes> value) {
        this.promoCodes = value;
    }
    /**
     * Sets the rates property value. The rates property
     * @param value Value to set for the rates property.
     */
    public void setRates(@jakarta.annotation.Nullable final java.util.List<CatalogGetResponseRates> value) {
        this.rates = value;
    }
}
