package eu.tillor.sdk.generated.orgs.item.organizationsettings.openinghours.overview;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Yearly recurring range of a period; null for regular.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OverviewGetResponseSchedulesRange implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The fromDay property
     */
    private Integer fromDay;
    /**
     * The fromMonth property
     */
    private Integer fromMonth;
    /**
     * The untilDay property
     */
    private Integer untilDay;
    /**
     * The untilMonth property
     */
    private Integer untilMonth;
    /**
     * Instantiates a new {@link OverviewGetResponseSchedulesRange} and sets the default values.
     */
    public OverviewGetResponseSchedulesRange() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OverviewGetResponseSchedulesRange}
     */
    @jakarta.annotation.Nonnull
    public static OverviewGetResponseSchedulesRange createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OverviewGetResponseSchedulesRange();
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
        deserializerMap.put("fromDay", (n) -> { this.setFromDay(n.getIntegerValue()); });
        deserializerMap.put("fromMonth", (n) -> { this.setFromMonth(n.getIntegerValue()); });
        deserializerMap.put("untilDay", (n) -> { this.setUntilDay(n.getIntegerValue()); });
        deserializerMap.put("untilMonth", (n) -> { this.setUntilMonth(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fromDay property value. The fromDay property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getFromDay() {
        return this.fromDay;
    }
    /**
     * Gets the fromMonth property value. The fromMonth property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getFromMonth() {
        return this.fromMonth;
    }
    /**
     * Gets the untilDay property value. The untilDay property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUntilDay() {
        return this.untilDay;
    }
    /**
     * Gets the untilMonth property value. The untilMonth property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUntilMonth() {
        return this.untilMonth;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("fromDay", this.getFromDay());
        writer.writeIntegerValue("fromMonth", this.getFromMonth());
        writer.writeIntegerValue("untilDay", this.getUntilDay());
        writer.writeIntegerValue("untilMonth", this.getUntilMonth());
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
     * Sets the fromDay property value. The fromDay property
     * @param value Value to set for the fromDay property.
     */
    public void setFromDay(@jakarta.annotation.Nullable final Integer value) {
        this.fromDay = value;
    }
    /**
     * Sets the fromMonth property value. The fromMonth property
     * @param value Value to set for the fromMonth property.
     */
    public void setFromMonth(@jakarta.annotation.Nullable final Integer value) {
        this.fromMonth = value;
    }
    /**
     * Sets the untilDay property value. The untilDay property
     * @param value Value to set for the untilDay property.
     */
    public void setUntilDay(@jakarta.annotation.Nullable final Integer value) {
        this.untilDay = value;
    }
    /**
     * Sets the untilMonth property value. The untilMonth property
     * @param value Value to set for the untilMonth property.
     */
    public void setUntilMonth(@jakarta.annotation.Nullable final Integer value) {
        this.untilMonth = value;
    }
}
