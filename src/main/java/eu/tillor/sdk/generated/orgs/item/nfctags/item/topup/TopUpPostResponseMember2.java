package eu.tillor.sdk.generated.orgs.item.nfctags.item.topup;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.InvoiceWithItems;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TopUpPostResponseMember2 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The invoice property
     */
    private InvoiceWithItems invoice;
    /**
     * The paymentLink property
     */
    private String paymentLink;
    /**
     * Instantiates a new {@link TopUpPostResponseMember2} and sets the default values.
     */
    public TopUpPostResponseMember2() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TopUpPostResponseMember2}
     */
    @jakarta.annotation.Nonnull
    public static TopUpPostResponseMember2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TopUpPostResponseMember2();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getObjectValue(InvoiceWithItems::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentLink", (n) -> { this.setPaymentLink(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the invoice property value. The invoice property
     * @return a {@link InvoiceWithItems}
     */
    @jakarta.annotation.Nullable
    public InvoiceWithItems getInvoice() {
        return this.invoice;
    }
    /**
     * Gets the paymentLink property value. The paymentLink property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPaymentLink() {
        return this.paymentLink;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("invoice", this.getInvoice());
        writer.writeStringValue("paymentLink", this.getPaymentLink());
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
     * Sets the invoice property value. The invoice property
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final InvoiceWithItems value) {
        this.invoice = value;
    }
    /**
     * Sets the paymentLink property value. The paymentLink property
     * @param value Value to set for the paymentLink property.
     */
    public void setPaymentLink(@jakarta.annotation.Nullable final String value) {
        this.paymentLink = value;
    }
}
