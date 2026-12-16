package eu.tillor.sdk.generated.orgs.item.bankaccounts;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BankAccounts implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The balance property
     */
    private BankAccountsBalance balance;
    /**
     * The bank property
     */
    private BankAccountsBank bank;
    /**
     * The connection property
     */
    private BankAccountsConnection connection;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The iban property
     */
    private String iban;
    /**
     * The id property
     */
    private String id;
    /**
     * The lastImportedAt property
     */
    private OffsetDateTime lastImportedAt;
    /**
     * The latestValueDate property
     */
    private OffsetDateTime latestValueDate;
    /**
     * The name property
     */
    private String name;
    /**
     * The transactionCount property
     */
    private Double transactionCount;
    /**
     * Instantiates a new {@link BankAccounts} and sets the default values.
     */
    public BankAccounts() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BankAccounts}
     */
    @jakarta.annotation.Nonnull
    public static BankAccounts createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BankAccounts();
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
     * @return a {@link BankAccountsBalance}
     */
    @jakarta.annotation.Nullable
    public BankAccountsBalance getBalance() {
        return this.balance;
    }
    /**
     * Gets the bank property value. The bank property
     * @return a {@link BankAccountsBank}
     */
    @jakarta.annotation.Nullable
    public BankAccountsBank getBank() {
        return this.bank;
    }
    /**
     * Gets the connection property value. The connection property
     * @return a {@link BankAccountsConnection}
     */
    @jakarta.annotation.Nullable
    public BankAccountsConnection getConnection() {
        return this.connection;
    }
    /**
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getObjectValue(BankAccountsBalance::createFromDiscriminatorValue)); });
        deserializerMap.put("bank", (n) -> { this.setBank(n.getObjectValue(BankAccountsBank::createFromDiscriminatorValue)); });
        deserializerMap.put("connection", (n) -> { this.setConnection(n.getObjectValue(BankAccountsConnection::createFromDiscriminatorValue)); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("iban", (n) -> { this.setIban(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lastImportedAt", (n) -> { this.setLastImportedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("latestValueDate", (n) -> { this.setLatestValueDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("transactionCount", (n) -> { this.setTransactionCount(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the iban property value. The iban property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIban() {
        return this.iban;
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
     * Gets the lastImportedAt property value. The lastImportedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLastImportedAt() {
        return this.lastImportedAt;
    }
    /**
     * Gets the latestValueDate property value. The latestValueDate property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLatestValueDate() {
        return this.latestValueDate;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the transactionCount property value. The transactionCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTransactionCount() {
        return this.transactionCount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("balance", this.getBalance());
        writer.writeObjectValue("bank", this.getBank());
        writer.writeObjectValue("connection", this.getConnection());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("iban", this.getIban());
        writer.writeStringValue("id", this.getId());
        writer.writeOffsetDateTimeValue("lastImportedAt", this.getLastImportedAt());
        writer.writeOffsetDateTimeValue("latestValueDate", this.getLatestValueDate());
        writer.writeStringValue("name", this.getName());
        writer.writeDoubleValue("transactionCount", this.getTransactionCount());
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
    public void setBalance(@jakarta.annotation.Nullable final BankAccountsBalance value) {
        this.balance = value;
    }
    /**
     * Sets the bank property value. The bank property
     * @param value Value to set for the bank property.
     */
    public void setBank(@jakarta.annotation.Nullable final BankAccountsBank value) {
        this.bank = value;
    }
    /**
     * Sets the connection property value. The connection property
     * @param value Value to set for the connection property.
     */
    public void setConnection(@jakarta.annotation.Nullable final BankAccountsConnection value) {
        this.connection = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the iban property value. The iban property
     * @param value Value to set for the iban property.
     */
    public void setIban(@jakarta.annotation.Nullable final String value) {
        this.iban = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lastImportedAt property value. The lastImportedAt property
     * @param value Value to set for the lastImportedAt property.
     */
    public void setLastImportedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.lastImportedAt = value;
    }
    /**
     * Sets the latestValueDate property value. The latestValueDate property
     * @param value Value to set for the latestValueDate property.
     */
    public void setLatestValueDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.latestValueDate = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the transactionCount property value. The transactionCount property
     * @param value Value to set for the transactionCount property.
     */
    public void setTransactionCount(@jakarta.annotation.Nullable final Double value) {
        this.transactionCount = value;
    }
}
