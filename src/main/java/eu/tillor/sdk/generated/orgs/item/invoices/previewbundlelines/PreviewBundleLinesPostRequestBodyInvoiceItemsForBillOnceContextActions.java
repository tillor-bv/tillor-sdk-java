package eu.tillor.sdk.generated.orgs.item.invoices.previewbundlelines;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions implements AdditionalDataHolder, Parsable {
    /**
     * The actionDetails property
     */
    private Object actionDetails;
    /**
     * The actionType property
     */
    private PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActionsActionType actionType;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The id property
     */
    private String id;
    /**
     * Instantiates a new {@link PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions} and sets the default values.
     */
    public PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions}
     */
    @jakarta.annotation.Nonnull
    public static PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActions();
    }
    /**
     * Gets the actionDetails property value. The actionDetails property
     * @return a {@link Object}: a Map, List, String, Number, Boolean or null
     */
    @jakarta.annotation.Nullable
    public Object getActionDetails() {
        return this.actionDetails;
    }
    /**
     * Gets the actionType property value. The actionType property
     * @return a {@link PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActionsActionType}
     */
    @jakarta.annotation.Nullable
    public PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActionsActionType getActionType() {
        return this.actionType;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("actionDetails", (n) -> { this.setActionDetails(eu.tillor.sdk.internal.Json.toNative(n.getObjectValue(UntypedNode::createFromDiscriminatorValue))); });
        deserializerMap.put("actionType", (n) -> { this.setActionType(n.getEnumValue(PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActionsActionType::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("actionDetails", eu.tillor.sdk.internal.Json.toNode(this.getActionDetails()));
        writer.writeEnumValue("actionType", this.getActionType());
        writer.writeStringValue("id", this.getId());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actionDetails property value. The actionDetails property
     * @param value Value to set for the actionDetails property.
     */
    public void setActionDetails(@jakarta.annotation.Nullable final Object value) {
        this.actionDetails = value;
    }
    /**
     * Sets the actionType property value. The actionType property
     * @param value Value to set for the actionType property.
     */
    public void setActionType(@jakarta.annotation.Nullable final PreviewBundleLinesPostRequestBodyInvoiceItemsForBillOnceContextActionsActionType value) {
        this.actionType = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
}
