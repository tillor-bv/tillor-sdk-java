package eu.tillor.sdk.generated.orgs.item.customers.item.invoices.ledgeraccounts.item.entries;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EntriesGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The entries property
     */
    private java.util.List<EntriesGetResponseEntries> entries;
    /**
     * The openingEntries property
     */
    private java.util.List<EntriesGetResponseOpeningEntries> openingEntries;
    /**
     * The total property
     */
    private Double total;
    /**
     * Instantiates a new {@link EntriesGetResponse} and sets the default values.
     */
    public EntriesGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EntriesGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static EntriesGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EntriesGetResponse();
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
     * Gets the entries property value. The entries property
     * @return a {@link java.util.List<EntriesGetResponseEntries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EntriesGetResponseEntries> getEntries() {
        return this.entries;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("entries", (n) -> { this.setEntries(n.getCollectionOfObjectValues(EntriesGetResponseEntries::createFromDiscriminatorValue)); });
        deserializerMap.put("openingEntries", (n) -> { this.setOpeningEntries(n.getCollectionOfObjectValues(EntriesGetResponseOpeningEntries::createFromDiscriminatorValue)); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the openingEntries property value. The openingEntries property
     * @return a {@link java.util.List<EntriesGetResponseOpeningEntries>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EntriesGetResponseOpeningEntries> getOpeningEntries() {
        return this.openingEntries;
    }
    /**
     * Gets the total property value. The total property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotal() {
        return this.total;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("entries", this.getEntries());
        writer.writeCollectionOfObjectValues("openingEntries", this.getOpeningEntries());
        writer.writeDoubleValue("total", this.getTotal());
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
     * Sets the entries property value. The entries property
     * @param value Value to set for the entries property.
     */
    public void setEntries(@jakarta.annotation.Nullable final java.util.List<EntriesGetResponseEntries> value) {
        this.entries = value;
    }
    /**
     * Sets the openingEntries property value. The openingEntries property
     * @param value Value to set for the openingEntries property.
     */
    public void setOpeningEntries(@jakarta.annotation.Nullable final java.util.List<EntriesGetResponseOpeningEntries> value) {
        this.openingEntries = value;
    }
    /**
     * Sets the total property value. The total property
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
}
