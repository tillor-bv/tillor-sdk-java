package eu.tillor.sdk.generated.orgs.item.occupations;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The daysAfterPeriodEnd property
     */
    private Integer daysAfterPeriodEnd;
    /**
     * Instantiates a new {@link OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod} and sets the default values.
     */
    public OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod}
     */
    @jakarta.annotation.Nonnull
    public static OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OccupationsGetResponseItemsExtendProductMetadataMember1InvoiceBundleStepsMember2ExtendAccessMethod();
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
     * Gets the daysAfterPeriodEnd property value. The daysAfterPeriodEnd property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getDaysAfterPeriodEnd() {
        return this.daysAfterPeriodEnd;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("daysAfterPeriodEnd", (n) -> { this.setDaysAfterPeriodEnd(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("daysAfterPeriodEnd", this.getDaysAfterPeriodEnd());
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
     * Sets the daysAfterPeriodEnd property value. The daysAfterPeriodEnd property
     * @param value Value to set for the daysAfterPeriodEnd property.
     */
    public void setDaysAfterPeriodEnd(@jakarta.annotation.Nullable final Integer value) {
        this.daysAfterPeriodEnd = value;
    }
}
