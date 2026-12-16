package eu.tillor.sdk.generated.orgs.item.ledgeropeningbalances.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The motivation property
     */
    private String motivation;
    /**
     * Instantiates a new {@link LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride} and sets the default values.
     */
    public LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride}
     */
    @jakarta.annotation.Nonnull
    public static LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LedgerOpeningBalancesDeleteRequestBodyLedgerBalanceOverride();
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
        deserializerMap.put("motivation", (n) -> { this.setMotivation(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the motivation property value. The motivation property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMotivation() {
        return this.motivation;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("motivation", this.getMotivation());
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
     * Sets the motivation property value. The motivation property
     * @param value Value to set for the motivation property.
     */
    public void setMotivation(@jakarta.annotation.Nullable final String value) {
        this.motivation = value;
    }
}
