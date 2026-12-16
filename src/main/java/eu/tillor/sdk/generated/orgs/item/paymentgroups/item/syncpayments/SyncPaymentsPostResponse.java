package eu.tillor.sdk.generated.orgs.item.paymentgroups.item.syncpayments;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SyncPaymentsPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The failed property
     */
    private java.util.List<SyncPaymentsPostResponseFailed> failed;
    /**
     * The skipped property
     */
    private Integer skipped;
    /**
     * The synced property
     */
    private Integer synced;
    /**
     * Instantiates a new {@link SyncPaymentsPostResponse} and sets the default values.
     */
    public SyncPaymentsPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SyncPaymentsPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static SyncPaymentsPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SyncPaymentsPostResponse();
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
     * Gets the failed property value. The failed property
     * @return a {@link java.util.List<SyncPaymentsPostResponseFailed>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SyncPaymentsPostResponseFailed> getFailed() {
        return this.failed;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("failed", (n) -> { this.setFailed(n.getCollectionOfObjectValues(SyncPaymentsPostResponseFailed::createFromDiscriminatorValue)); });
        deserializerMap.put("skipped", (n) -> { this.setSkipped(n.getIntegerValue()); });
        deserializerMap.put("synced", (n) -> { this.setSynced(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the skipped property value. The skipped property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSkipped() {
        return this.skipped;
    }
    /**
     * Gets the synced property value. The synced property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSynced() {
        return this.synced;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("failed", this.getFailed());
        writer.writeIntegerValue("skipped", this.getSkipped());
        writer.writeIntegerValue("synced", this.getSynced());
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
     * Sets the failed property value. The failed property
     * @param value Value to set for the failed property.
     */
    public void setFailed(@jakarta.annotation.Nullable final java.util.List<SyncPaymentsPostResponseFailed> value) {
        this.failed = value;
    }
    /**
     * Sets the skipped property value. The skipped property
     * @param value Value to set for the skipped property.
     */
    public void setSkipped(@jakarta.annotation.Nullable final Integer value) {
        this.skipped = value;
    }
    /**
     * Sets the synced property value. The synced property
     * @param value Value to set for the synced property.
     */
    public void setSynced(@jakarta.annotation.Nullable final Integer value) {
        this.synced = value;
    }
}
