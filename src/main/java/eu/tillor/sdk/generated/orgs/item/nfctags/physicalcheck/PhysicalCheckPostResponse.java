package eu.tillor.sdk.generated.orgs.item.nfctags.physicalcheck;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PhysicalCheckPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The balance property
     */
    private Double balance;
    /**
     * The personalUrl property
     */
    private String personalUrl;
    /**
     * The physicalBalance property
     */
    private Double physicalBalance;
    /**
     * The physicalCheckedAt property
     */
    private OffsetDateTime physicalCheckedAt;
    /**
     * Instantiates a new {@link PhysicalCheckPostResponse} and sets the default values.
     */
    public PhysicalCheckPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PhysicalCheckPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static PhysicalCheckPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PhysicalCheckPostResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("balance", (n) -> { this.setBalance(n.getDoubleValue()); });
        deserializerMap.put("personalUrl", (n) -> { this.setPersonalUrl(n.getStringValue()); });
        deserializerMap.put("physicalBalance", (n) -> { this.setPhysicalBalance(n.getDoubleValue()); });
        deserializerMap.put("physicalCheckedAt", (n) -> { this.setPhysicalCheckedAt(n.getOffsetDateTimeValue()); });
        return deserializerMap;
    }
    /**
     * Gets the personalUrl property value. The personalUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPersonalUrl() {
        return this.personalUrl;
    }
    /**
     * Gets the physicalBalance property value. The physicalBalance property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPhysicalBalance() {
        return this.physicalBalance;
    }
    /**
     * Gets the physicalCheckedAt property value. The physicalCheckedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getPhysicalCheckedAt() {
        return this.physicalCheckedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("balance", this.getBalance());
        writer.writeStringValue("personalUrl", this.getPersonalUrl());
        writer.writeDoubleValue("physicalBalance", this.getPhysicalBalance());
        writer.writeOffsetDateTimeValue("physicalCheckedAt", this.getPhysicalCheckedAt());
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
     * Sets the personalUrl property value. The personalUrl property
     * @param value Value to set for the personalUrl property.
     */
    public void setPersonalUrl(@jakarta.annotation.Nullable final String value) {
        this.personalUrl = value;
    }
    /**
     * Sets the physicalBalance property value. The physicalBalance property
     * @param value Value to set for the physicalBalance property.
     */
    public void setPhysicalBalance(@jakarta.annotation.Nullable final Double value) {
        this.physicalBalance = value;
    }
    /**
     * Sets the physicalCheckedAt property value. The physicalCheckedAt property
     * @param value Value to set for the physicalCheckedAt property.
     */
    public void setPhysicalCheckedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.physicalCheckedAt = value;
    }
}
