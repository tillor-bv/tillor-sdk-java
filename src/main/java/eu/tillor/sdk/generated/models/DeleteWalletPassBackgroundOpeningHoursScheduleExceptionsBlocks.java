package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DeleteWalletPassBackgroundOpeningHoursScheduleExceptionsBlocks implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The endMinutes property
     */
    private Double endMinutes;
    /**
     * The startMinutes property
     */
    private Double startMinutes;
    /**
     * Instantiates a new {@link DeleteWalletPassBackgroundOpeningHoursScheduleExceptionsBlocks} and sets the default values.
     */
    public DeleteWalletPassBackgroundOpeningHoursScheduleExceptionsBlocks() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DeleteWalletPassBackgroundOpeningHoursScheduleExceptionsBlocks}
     */
    @jakarta.annotation.Nonnull
    public static DeleteWalletPassBackgroundOpeningHoursScheduleExceptionsBlocks createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DeleteWalletPassBackgroundOpeningHoursScheduleExceptionsBlocks();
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
     * Gets the endMinutes property value. The endMinutes property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getEndMinutes() {
        return this.endMinutes;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("endMinutes", (n) -> { this.setEndMinutes(n.getDoubleValue()); });
        deserializerMap.put("startMinutes", (n) -> { this.setStartMinutes(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the startMinutes property value. The startMinutes property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getStartMinutes() {
        return this.startMinutes;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("endMinutes", this.getEndMinutes());
        writer.writeDoubleValue("startMinutes", this.getStartMinutes());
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
     * Sets the endMinutes property value. The endMinutes property
     * @param value Value to set for the endMinutes property.
     */
    public void setEndMinutes(@jakarta.annotation.Nullable final Double value) {
        this.endMinutes = value;
    }
    /**
     * Sets the startMinutes property value. The startMinutes property
     * @param value Value to set for the startMinutes property.
     */
    public void setStartMinutes(@jakarta.annotation.Nullable final Double value) {
        this.startMinutes = value;
    }
}
