package eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.importescaped.preview;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PreviewPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The ledgerBalanceOverride property
     */
    private PreviewPostRequestBodyLedgerBalanceOverride ledgerBalanceOverride;
    /**
     * The rows property
     */
    private java.util.List<PreviewPostRequestBodyRows> rows;
    /**
     * Instantiates a new {@link PreviewPostRequestBody} and sets the default values.
     */
    public PreviewPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PreviewPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewPostRequestBody();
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
        deserializerMap.put("ledgerBalanceOverride", (n) -> { this.setLedgerBalanceOverride(n.getObjectValue(PreviewPostRequestBodyLedgerBalanceOverride::createFromDiscriminatorValue)); });
        deserializerMap.put("rows", (n) -> { this.setRows(n.getCollectionOfObjectValues(PreviewPostRequestBodyRows::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the ledgerBalanceOverride property value. The ledgerBalanceOverride property
     * @return a {@link PreviewPostRequestBodyLedgerBalanceOverride}
     */
    @jakarta.annotation.Nullable
    public PreviewPostRequestBodyLedgerBalanceOverride getLedgerBalanceOverride() {
        return this.ledgerBalanceOverride;
    }
    /**
     * Gets the rows property value. The rows property
     * @return a {@link java.util.List<PreviewPostRequestBodyRows>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PreviewPostRequestBodyRows> getRows() {
        return this.rows;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("ledgerBalanceOverride", this.getLedgerBalanceOverride());
        writer.writeCollectionOfObjectValues("rows", this.getRows());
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
     * Sets the ledgerBalanceOverride property value. The ledgerBalanceOverride property
     * @param value Value to set for the ledgerBalanceOverride property.
     */
    public void setLedgerBalanceOverride(@jakarta.annotation.Nullable final PreviewPostRequestBodyLedgerBalanceOverride value) {
        this.ledgerBalanceOverride = value;
    }
    /**
     * Sets the rows property value. The rows property
     * @param value Value to set for the rows property.
     */
    public void setRows(@jakarta.annotation.Nullable final java.util.List<PreviewPostRequestBodyRows> value) {
        this.rows = value;
    }
}
