package eu.tillor.sdk.generated.orgs.item.occupations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsGetResponseItemsExtendProductMetadata implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The invoiceBundle property
     */
    private OccupationsGetResponseItemsExtendProductMetadataInvoiceBundle invoiceBundle;
    /**
     * Instantiates a new {@link OccupationsGetResponseItemsExtendProductMetadata} and sets the default values.
     */
    public OccupationsGetResponseItemsExtendProductMetadata() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseItemsExtendProductMetadata}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseItemsExtendProductMetadata createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseItemsExtendProductMetadata();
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
        deserializerMap.put("invoiceBundle", (n) -> { this.setInvoiceBundle(n.getObjectValue(OccupationsGetResponseItemsExtendProductMetadataInvoiceBundle::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceBundle property value. The invoiceBundle property
     * @return a {@link OccupationsGetResponseItemsExtendProductMetadataInvoiceBundle}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsExtendProductMetadataInvoiceBundle getInvoiceBundle() {
        return this.invoiceBundle;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("invoiceBundle", this.getInvoiceBundle());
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
     * Sets the invoiceBundle property value. The invoiceBundle property
     * @param value Value to set for the invoiceBundle property.
     */
    public void setInvoiceBundle(@jakarta.annotation.Nullable final OccupationsGetResponseItemsExtendProductMetadataInvoiceBundle value) {
        this.invoiceBundle = value;
    }
}
