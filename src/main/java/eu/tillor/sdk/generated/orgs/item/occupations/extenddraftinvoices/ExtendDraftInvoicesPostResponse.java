package eu.tillor.sdk.generated.orgs.item.occupations.extenddraftinvoices;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExtendDraftInvoicesPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The consumptionLinesAdded property
     */
    private Boolean consumptionLinesAdded;
    /**
     * The extendInvoiceId property
     */
    private String extendInvoiceId;
    /**
     * The includeConsumptionRequested property
     */
    private Boolean includeConsumptionRequested;
    /**
     * The invoice property
     */
    private Object invoice;
    /**
     * Instantiates a new {@link ExtendDraftInvoicesPostResponse} and sets the default values.
     */
    public ExtendDraftInvoicesPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExtendDraftInvoicesPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static ExtendDraftInvoicesPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExtendDraftInvoicesPostResponse();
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
     * Gets the consumptionLinesAdded property value. The consumptionLinesAdded property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConsumptionLinesAdded() {
        return this.consumptionLinesAdded;
    }
    /**
     * Gets the extendInvoiceId property value. The extendInvoiceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExtendInvoiceId() {
        return this.extendInvoiceId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("consumptionLinesAdded", (n) -> { this.setConsumptionLinesAdded(n.getBooleanValue()); });
        deserializerMap.put("extendInvoiceId", (n) -> { this.setExtendInvoiceId(n.getStringValue()); });
        deserializerMap.put("includeConsumptionRequested", (n) -> { this.setIncludeConsumptionRequested(n.getBooleanValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        return deserializerMap;
    }
    /**
     * Gets the includeConsumptionRequested property value. The includeConsumptionRequested property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIncludeConsumptionRequested() {
        return this.includeConsumptionRequested;
    }
    /**
     * Gets the invoice property value. The invoice property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getInvoice() {
        return this.invoice;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("consumptionLinesAdded", this.getConsumptionLinesAdded());
        writer.writeStringValue("extendInvoiceId", this.getExtendInvoiceId());
        writer.writeBooleanValue("includeConsumptionRequested", this.getIncludeConsumptionRequested());
        writer.writeObjectValue("invoice", eu.tillor.sdk.internal.Json.toNode(this.getInvoice()));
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
     * Sets the consumptionLinesAdded property value. The consumptionLinesAdded property
     * @param value Value to set for the consumptionLinesAdded property.
     */
    public void setConsumptionLinesAdded(@jakarta.annotation.Nullable final Boolean value) {
        this.consumptionLinesAdded = value;
    }
    /**
     * Sets the extendInvoiceId property value. The extendInvoiceId property
     * @param value Value to set for the extendInvoiceId property.
     */
    public void setExtendInvoiceId(@jakarta.annotation.Nullable final String value) {
        this.extendInvoiceId = value;
    }
    /**
     * Sets the includeConsumptionRequested property value. The includeConsumptionRequested property
     * @param value Value to set for the includeConsumptionRequested property.
     */
    public void setIncludeConsumptionRequested(@jakarta.annotation.Nullable final Boolean value) {
        this.includeConsumptionRequested = value;
    }
    /**
     * Sets the invoice property value. The invoice property
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final Object value) {
        this.invoice = value;
    }
}
