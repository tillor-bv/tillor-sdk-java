package eu.tillor.sdk.generated.orgs.item.invoices;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class InvoicesGetResponseItemsPaymentInfoAcceptsPayments implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The mandate property
     */
    private Boolean mandate;
    /**
     * The manual property
     */
    private Boolean manual;
    /**
     * The online property
     */
    private Boolean online;
    /**
     * The terminal property
     */
    private Boolean terminal;
    /**
     * Instantiates a new {@link InvoicesGetResponseItemsPaymentInfoAcceptsPayments} and sets the default values.
     */
    public InvoicesGetResponseItemsPaymentInfoAcceptsPayments() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link InvoicesGetResponseItemsPaymentInfoAcceptsPayments}
     */
    @jakarta.annotation.Nonnull
    public static InvoicesGetResponseItemsPaymentInfoAcceptsPayments createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new InvoicesGetResponseItemsPaymentInfoAcceptsPayments();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("mandate", (n) -> { this.setMandate(n.getBooleanValue()); });
        deserializerMap.put("manual", (n) -> { this.setManual(n.getBooleanValue()); });
        deserializerMap.put("online", (n) -> { this.setOnline(n.getBooleanValue()); });
        deserializerMap.put("terminal", (n) -> { this.setTerminal(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the mandate property value. The mandate property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMandate() {
        return this.mandate;
    }
    /**
     * Gets the manual property value. The manual property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getManual() {
        return this.manual;
    }
    /**
     * Gets the online property value. The online property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getOnline() {
        return this.online;
    }
    /**
     * Gets the terminal property value. The terminal property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getTerminal() {
        return this.terminal;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("mandate", this.getMandate());
        writer.writeBooleanValue("manual", this.getManual());
        writer.writeBooleanValue("online", this.getOnline());
        writer.writeBooleanValue("terminal", this.getTerminal());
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
     * Sets the mandate property value. The mandate property
     * @param value Value to set for the mandate property.
     */
    public void setMandate(@jakarta.annotation.Nullable final Boolean value) {
        this.mandate = value;
    }
    /**
     * Sets the manual property value. The manual property
     * @param value Value to set for the manual property.
     */
    public void setManual(@jakarta.annotation.Nullable final Boolean value) {
        this.manual = value;
    }
    /**
     * Sets the online property value. The online property
     * @param value Value to set for the online property.
     */
    public void setOnline(@jakarta.annotation.Nullable final Boolean value) {
        this.online = value;
    }
    /**
     * Sets the terminal property value. The terminal property
     * @param value Value to set for the terminal property.
     */
    public void setTerminal(@jakarta.annotation.Nullable final Boolean value) {
        this.terminal = value;
    }
}
