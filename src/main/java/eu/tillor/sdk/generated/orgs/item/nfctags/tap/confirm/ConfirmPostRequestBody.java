package eu.tillor.sdk.generated.orgs.item.nfctags.tap.confirm;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConfirmPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The cardBalance property
     */
    private Double cardBalance;
    /**
     * The confirmedAt property
     */
    private OffsetDateTime confirmedAt;
    /**
     * The installationId property
     */
    private String installationId;
    /**
     * The success property
     */
    private Boolean success;
    /**
     * The tag property
     */
    private String tag;
    /**
     * The tapId property
     */
    private String tapId;
    /**
     * The transactionId property
     */
    private String transactionId;
    /**
     * The writeSuccess property
     */
    private Boolean writeSuccess;
    /**
     * The writtenBalance property
     */
    private Double writtenBalance;
    /**
     * Instantiates a new {@link ConfirmPostRequestBody} and sets the default values.
     */
    public ConfirmPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConfirmPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ConfirmPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConfirmPostRequestBody();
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
     * Gets the cardBalance property value. The cardBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCardBalance() {
        return this.cardBalance;
    }
    /**
     * Gets the confirmedAt property value. The confirmedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getConfirmedAt() {
        return this.confirmedAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("cardBalance", (n) -> { this.setCardBalance(n.getDoubleValue()); });
        deserializerMap.put("confirmedAt", (n) -> { this.setConfirmedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("installationId", (n) -> { this.setInstallationId(n.getStringValue()); });
        deserializerMap.put("success", (n) -> { this.setSuccess(n.getBooleanValue()); });
        deserializerMap.put("tag", (n) -> { this.setTag(n.getStringValue()); });
        deserializerMap.put("tapId", (n) -> { this.setTapId(n.getStringValue()); });
        deserializerMap.put("transactionId", (n) -> { this.setTransactionId(n.getStringValue()); });
        deserializerMap.put("writeSuccess", (n) -> { this.setWriteSuccess(n.getBooleanValue()); });
        deserializerMap.put("writtenBalance", (n) -> { this.setWrittenBalance(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the installationId property value. The installationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInstallationId() {
        return this.installationId;
    }
    /**
     * Gets the success property value. The success property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSuccess() {
        return this.success;
    }
    /**
     * Gets the tag property value. The tag property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTag() {
        return this.tag;
    }
    /**
     * Gets the tapId property value. The tapId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTapId() {
        return this.tapId;
    }
    /**
     * Gets the transactionId property value. The transactionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTransactionId() {
        return this.transactionId;
    }
    /**
     * Gets the writeSuccess property value. The writeSuccess property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getWriteSuccess() {
        return this.writeSuccess;
    }
    /**
     * Gets the writtenBalance property value. The writtenBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getWrittenBalance() {
        return this.writtenBalance;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("cardBalance", this.getCardBalance());
        writer.writeOffsetDateTimeValue("confirmedAt", this.getConfirmedAt());
        writer.writeStringValue("installationId", this.getInstallationId());
        writer.writeBooleanValue("success", this.getSuccess());
        writer.writeStringValue("tag", this.getTag());
        writer.writeStringValue("tapId", this.getTapId());
        writer.writeStringValue("transactionId", this.getTransactionId());
        writer.writeBooleanValue("writeSuccess", this.getWriteSuccess());
        writer.writeDoubleValue("writtenBalance", this.getWrittenBalance());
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
     * Sets the cardBalance property value. The cardBalance property
     * @param value Value to set for the cardBalance property.
     */
    public void setCardBalance(@jakarta.annotation.Nullable final Double value) {
        this.cardBalance = value;
    }
    /**
     * Sets the confirmedAt property value. The confirmedAt property
     * @param value Value to set for the confirmedAt property.
     */
    public void setConfirmedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.confirmedAt = value;
    }
    /**
     * Sets the installationId property value. The installationId property
     * @param value Value to set for the installationId property.
     */
    public void setInstallationId(@jakarta.annotation.Nullable final String value) {
        this.installationId = value;
    }
    /**
     * Sets the success property value. The success property
     * @param value Value to set for the success property.
     */
    public void setSuccess(@jakarta.annotation.Nullable final Boolean value) {
        this.success = value;
    }
    /**
     * Sets the tag property value. The tag property
     * @param value Value to set for the tag property.
     */
    public void setTag(@jakarta.annotation.Nullable final String value) {
        this.tag = value;
    }
    /**
     * Sets the tapId property value. The tapId property
     * @param value Value to set for the tapId property.
     */
    public void setTapId(@jakarta.annotation.Nullable final String value) {
        this.tapId = value;
    }
    /**
     * Sets the transactionId property value. The transactionId property
     * @param value Value to set for the transactionId property.
     */
    public void setTransactionId(@jakarta.annotation.Nullable final String value) {
        this.transactionId = value;
    }
    /**
     * Sets the writeSuccess property value. The writeSuccess property
     * @param value Value to set for the writeSuccess property.
     */
    public void setWriteSuccess(@jakarta.annotation.Nullable final Boolean value) {
        this.writeSuccess = value;
    }
    /**
     * Sets the writtenBalance property value. The writtenBalance property
     * @param value Value to set for the writtenBalance property.
     */
    public void setWrittenBalance(@jakarta.annotation.Nullable final Double value) {
        this.writtenBalance = value;
    }
}
