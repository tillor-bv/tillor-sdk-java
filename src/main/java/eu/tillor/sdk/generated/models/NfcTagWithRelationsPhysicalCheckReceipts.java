package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NfcTagWithRelationsPhysicalCheckReceipts implements AdditionalDataHolder, Parsable {
    /**
     * The actorId property
     */
    private String actorId;
    /**
     * The actorType property
     */
    private NfcTagWithRelationsPhysicalCheckReceiptsActorType actorType;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The checkId property
     */
    private String checkId;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The nfcTagId property
     */
    private String nfcTagId;
    /**
     * Instantiates a new {@link NfcTagWithRelationsPhysicalCheckReceipts} and sets the default values.
     */
    public NfcTagWithRelationsPhysicalCheckReceipts() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NfcTagWithRelationsPhysicalCheckReceipts}
     */
    @jakarta.annotation.Nonnull
    public static NfcTagWithRelationsPhysicalCheckReceipts createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NfcTagWithRelationsPhysicalCheckReceipts();
    }
    /**
     * Gets the actorId property value. The actorId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getActorId() {
        return this.actorId;
    }
    /**
     * Gets the actorType property value. The actorType property
     * @return a {@link NfcTagWithRelationsPhysicalCheckReceiptsActorType}
     */
    @jakarta.annotation.Nullable
    public NfcTagWithRelationsPhysicalCheckReceiptsActorType getActorType() {
        return this.actorType;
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
     * Gets the checkId property value. The checkId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCheckId() {
        return this.checkId;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("actorId", (n) -> { this.setActorId(n.getStringValue()); });
        deserializerMap.put("actorType", (n) -> { this.setActorType(n.getEnumValue(NfcTagWithRelationsPhysicalCheckReceiptsActorType::forValue)); });
        deserializerMap.put("checkId", (n) -> { this.setCheckId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("nfcTagId", (n) -> { this.setNfcTagId(n.getStringValue()); });
        return deserializerMap;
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
     * Gets the nfcTagId property value. The nfcTagId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNfcTagId() {
        return this.nfcTagId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("actorId", this.getActorId());
        writer.writeEnumValue("actorType", this.getActorType());
        writer.writeStringValue("checkId", this.getCheckId());
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("nfcTagId", this.getNfcTagId());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actorId property value. The actorId property
     * @param value Value to set for the actorId property.
     */
    public void setActorId(@jakarta.annotation.Nullable final String value) {
        this.actorId = value;
    }
    /**
     * Sets the actorType property value. The actorType property
     * @param value Value to set for the actorType property.
     */
    public void setActorType(@jakarta.annotation.Nullable final NfcTagWithRelationsPhysicalCheckReceiptsActorType value) {
        this.actorType = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the checkId property value. The checkId property
     * @param value Value to set for the checkId property.
     */
    public void setCheckId(@jakarta.annotation.Nullable final String value) {
        this.checkId = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the nfcTagId property value. The nfcTagId property
     * @param value Value to set for the nfcTagId property.
     */
    public void setNfcTagId(@jakarta.annotation.Nullable final String value) {
        this.nfcTagId = value;
    }
}
