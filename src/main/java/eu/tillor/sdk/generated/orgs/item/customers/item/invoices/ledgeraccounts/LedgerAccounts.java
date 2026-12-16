package eu.tillor.sdk.generated.orgs.item.customers.item.invoices.ledgeraccounts;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LedgerAccounts implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The balance property
     */
    private Double balance;
    /**
     * The guardPool property
     */
    private LedgerAccountsGuardPool guardPool;
    /**
     * The isGuarded property
     */
    private Boolean isGuarded;
    /**
     * The ledger property
     */
    private Double ledger;
    /**
     * The openingBalance property
     */
    private Double openingBalance;
    /**
     * The productNames property
     */
    private java.util.List<String> productNames;
    /**
     * The productOptions property
     */
    private java.util.List<String> productOptions;
    /**
     * Instantiates a new {@link LedgerAccounts} and sets the default values.
     */
    public LedgerAccounts() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LedgerAccounts}
     */
    @jakarta.annotation.Nonnull
    public static LedgerAccounts createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LedgerAccounts();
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
     * Gets the balance property value. The balance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBalance() {
        return this.balance;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getDoubleValue()); });
        deserializerMap.put("guardPool", (n) -> { this.setGuardPool(n.getObjectValue(LedgerAccountsGuardPool::createFromDiscriminatorValue)); });
        deserializerMap.put("isGuarded", (n) -> { this.setIsGuarded(n.getBooleanValue()); });
        deserializerMap.put("ledger", (n) -> { this.setLedger(n.getDoubleValue()); });
        deserializerMap.put("openingBalance", (n) -> { this.setOpeningBalance(n.getDoubleValue()); });
        deserializerMap.put("productNames", (n) -> { this.setProductNames(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("productOptions", (n) -> { this.setProductOptions(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the guardPool property value. The guardPool property
     * @return a {@link LedgerAccountsGuardPool}
     */
    @jakarta.annotation.Nullable
    public LedgerAccountsGuardPool getGuardPool() {
        return this.guardPool;
    }
    /**
     * Gets the isGuarded property value. The isGuarded property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsGuarded() {
        return this.isGuarded;
    }
    /**
     * Gets the ledger property value. The ledger property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLedger() {
        return this.ledger;
    }
    /**
     * Gets the openingBalance property value. The openingBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOpeningBalance() {
        return this.openingBalance;
    }
    /**
     * Gets the productNames property value. The productNames property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getProductNames() {
        return this.productNames;
    }
    /**
     * Gets the productOptions property value. The productOptions property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getProductOptions() {
        return this.productOptions;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("balance", this.getBalance());
        writer.writeObjectValue("guardPool", this.getGuardPool());
        writer.writeBooleanValue("isGuarded", this.getIsGuarded());
        writer.writeDoubleValue("ledger", this.getLedger());
        writer.writeDoubleValue("openingBalance", this.getOpeningBalance());
        writer.writeCollectionOfPrimitiveValues("productNames", this.getProductNames());
        writer.writeCollectionOfPrimitiveValues("productOptions", this.getProductOptions());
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
     * Sets the balance property value. The balance property
     * @param value Value to set for the balance property.
     */
    public void setBalance(@jakarta.annotation.Nullable final Double value) {
        this.balance = value;
    }
    /**
     * Sets the guardPool property value. The guardPool property
     * @param value Value to set for the guardPool property.
     */
    public void setGuardPool(@jakarta.annotation.Nullable final LedgerAccountsGuardPool value) {
        this.guardPool = value;
    }
    /**
     * Sets the isGuarded property value. The isGuarded property
     * @param value Value to set for the isGuarded property.
     */
    public void setIsGuarded(@jakarta.annotation.Nullable final Boolean value) {
        this.isGuarded = value;
    }
    /**
     * Sets the ledger property value. The ledger property
     * @param value Value to set for the ledger property.
     */
    public void setLedger(@jakarta.annotation.Nullable final Double value) {
        this.ledger = value;
    }
    /**
     * Sets the openingBalance property value. The openingBalance property
     * @param value Value to set for the openingBalance property.
     */
    public void setOpeningBalance(@jakarta.annotation.Nullable final Double value) {
        this.openingBalance = value;
    }
    /**
     * Sets the productNames property value. The productNames property
     * @param value Value to set for the productNames property.
     */
    public void setProductNames(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.productNames = value;
    }
    /**
     * Sets the productOptions property value. The productOptions property
     * @param value Value to set for the productOptions property.
     */
    public void setProductOptions(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.productOptions = value;
    }
}
