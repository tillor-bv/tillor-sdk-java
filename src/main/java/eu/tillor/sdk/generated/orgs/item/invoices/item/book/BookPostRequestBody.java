package eu.tillor.sdk.generated.orgs.item.invoices.item.book;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BookPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The dueDateDays property
     */
    private Integer dueDateDays;
    /**
     * The force property
     */
    private Boolean force;
    /**
     * The ledgerBalanceOverride property
     */
    private BookPostRequestBodyLedgerBalanceOverride ledgerBalanceOverride;
    /**
     * Instantiates a new {@link BookPostRequestBody} and sets the default values.
     */
    public BookPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BookPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static BookPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BookPostRequestBody();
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
     * Gets the dueDateDays property value. The dueDateDays property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getDueDateDays() {
        return this.dueDateDays;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("dueDateDays", (n) -> { this.setDueDateDays(n.getIntegerValue()); });
        deserializerMap.put("force", (n) -> { this.setForce(n.getBooleanValue()); });
        deserializerMap.put("ledgerBalanceOverride", (n) -> { this.setLedgerBalanceOverride(n.getObjectValue(BookPostRequestBodyLedgerBalanceOverride::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the force property value. The force property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getForce() {
        return this.force;
    }
    /**
     * Gets the ledgerBalanceOverride property value. The ledgerBalanceOverride property
     * @return a {@link BookPostRequestBodyLedgerBalanceOverride}
     */
    @jakarta.annotation.Nullable
    public BookPostRequestBodyLedgerBalanceOverride getLedgerBalanceOverride() {
        return this.ledgerBalanceOverride;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("dueDateDays", this.getDueDateDays());
        writer.writeBooleanValue("force", this.getForce());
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
     * Sets the dueDateDays property value. The dueDateDays property
     * @param value Value to set for the dueDateDays property.
     */
    public void setDueDateDays(@jakarta.annotation.Nullable final Integer value) {
        this.dueDateDays = value;
    }
    /**
     * Sets the force property value. The force property
     * @param value Value to set for the force property.
     */
    public void setForce(@jakarta.annotation.Nullable final Boolean value) {
        this.force = value;
    }
    /**
     * Sets the ledgerBalanceOverride property value. The ledgerBalanceOverride property
     * @param value Value to set for the ledgerBalanceOverride property.
     */
    public void setLedgerBalanceOverride(@jakarta.annotation.Nullable final BookPostRequestBodyLedgerBalanceOverride value) {
        this.ledgerBalanceOverride = value;
    }
}
