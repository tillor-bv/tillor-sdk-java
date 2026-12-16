package eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.importescaped.preview;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PreviewPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The rows property
     */
    private java.util.List<PreviewPostResponseRows> rows;
    /**
     * The totalsByLedger property
     */
    private java.util.List<PreviewPostResponseTotalsByLedger> totalsByLedger;
    /**
     * Instantiates a new {@link PreviewPostResponse} and sets the default values.
     */
    public PreviewPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PreviewPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static PreviewPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PreviewPostResponse();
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
        deserializerMap.put("rows", (n) -> { this.setRows(n.getCollectionOfObjectValues(PreviewPostResponseRows::createFromDiscriminatorValue)); });
        deserializerMap.put("totalsByLedger", (n) -> { this.setTotalsByLedger(n.getCollectionOfObjectValues(PreviewPostResponseTotalsByLedger::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the rows property value. The rows property
     * @return a {@link java.util.List<PreviewPostResponseRows>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PreviewPostResponseRows> getRows() {
        return this.rows;
    }
    /**
     * Gets the totalsByLedger property value. The totalsByLedger property
     * @return a {@link java.util.List<PreviewPostResponseTotalsByLedger>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PreviewPostResponseTotalsByLedger> getTotalsByLedger() {
        return this.totalsByLedger;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("rows", this.getRows());
        writer.writeCollectionOfObjectValues("totalsByLedger", this.getTotalsByLedger());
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
     * Sets the rows property value. The rows property
     * @param value Value to set for the rows property.
     */
    public void setRows(@jakarta.annotation.Nullable final java.util.List<PreviewPostResponseRows> value) {
        this.rows = value;
    }
    /**
     * Sets the totalsByLedger property value. The totalsByLedger property
     * @param value Value to set for the totalsByLedger property.
     */
    public void setTotalsByLedger(@jakarta.annotation.Nullable final java.util.List<PreviewPostResponseTotalsByLedger> value) {
        this.totalsByLedger = value;
    }
}
