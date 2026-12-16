package eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LedgerOpeningBalancesDeleteRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The ledgerBalanceOverride property
     */
    private LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride ledgerBalanceOverride;
    /**
     * Instantiates a new {@link LedgerOpeningBalancesDeleteRequestBody} and sets the default values.
     */
    public LedgerOpeningBalancesDeleteRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LedgerOpeningBalancesDeleteRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static LedgerOpeningBalancesDeleteRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LedgerOpeningBalancesDeleteRequestBody();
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
        deserializerMap.put("ledgerBalanceOverride", (n) -> { this.setLedgerBalanceOverride(n.getObjectValue(LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the ledgerBalanceOverride property value. The ledgerBalanceOverride property
     * @return a {@link LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride}
     */
    @jakarta.annotation.Nullable
    public LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride getLedgerBalanceOverride() {
        return this.ledgerBalanceOverride;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("ledgerBalanceOverride", this.getLedgerBalanceOverride());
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
    public void setLedgerBalanceOverride(@jakarta.annotation.Nullable final LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride value) {
        this.ledgerBalanceOverride = value;
    }
}
