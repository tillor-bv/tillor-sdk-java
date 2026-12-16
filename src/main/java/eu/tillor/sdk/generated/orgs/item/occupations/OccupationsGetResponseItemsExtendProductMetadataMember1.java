package eu.tillor.sdk.generated.orgs.item.occupations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsGetResponseItemsExtendProductMetadataMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The invoiceBundle property
     */
    private OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundle invoiceBundle;
    /**
     * Instantiates a new {@link OccupationsGetResponseItemsExtendProductMetadataMember1} and sets the default values.
     */
    public OccupationsGetResponseItemsExtendProductMetadataMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseItemsExtendProductMetadataMember1}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseItemsExtendProductMetadataMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseItemsExtendProductMetadataMember1();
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
        deserializerMap.put("invoiceBundle", (n) -> { this.setInvoiceBundle(n.getObjectValue(OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundle::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceBundle property value. The invoiceBundle property
     * @return a {@link OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundle}
     */
    @jakarta.annotation.Nullable
    public OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundle getInvoiceBundle() {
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
    public void setInvoiceBundle(@jakarta.annotation.Nullable final OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundle value) {
        this.invoiceBundle = value;
    }
}
