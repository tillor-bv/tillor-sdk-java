package eu.tillor.sdk.generated.orgs.item.bankaccounts;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BankAccountsBalance implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Double amount;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The fetchedAt property
     */
    private String fetchedAt;
    /**
     * The referenceDate property
     */
    private String referenceDate;
    /**
     * Instantiates a new {@link BankAccountsBalance} and sets the default values.
     */
    public BankAccountsBalance() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BankAccountsBalance}
     */
    @jakarta.annotation.Nonnull
    public static BankAccountsBalance createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BankAccountsBalance();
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
     * Gets the amount property value. The amount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmount() {
        return this.amount;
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
     * Gets the fetchedAt property value. The fetchedAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFetchedAt() {
        return this.fetchedAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getDoubleValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("fetchedAt", (n) -> { this.setFetchedAt(n.getStringValue()); });
        deserializerMap.put("referenceDate", (n) -> { this.setReferenceDate(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the referenceDate property value. The referenceDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReferenceDate() {
        return this.referenceDate;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amount", this.getAmount());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("fetchedAt", this.getFetchedAt());
        writer.writeStringValue("referenceDate", this.getReferenceDate());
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Double value) {
        this.amount = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the fetchedAt property value. The fetchedAt property
     * @param value Value to set for the fetchedAt property.
     */
    public void setFetchedAt(@jakarta.annotation.Nullable final String value) {
        this.fetchedAt = value;
    }
    /**
     * Sets the referenceDate property value. The referenceDate property
     * @param value Value to set for the referenceDate property.
     */
    public void setReferenceDate(@jakarta.annotation.Nullable final String value) {
        this.referenceDate = value;
    }
}
