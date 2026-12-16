package eu.tillor.sdk.generated.orgs.item.booking.reservations.item.promocode;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PromoCodeDeleteResponseQuoteMember1Issues implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The code property
     */
    private PromoCodeDeleteResponseQuoteMember1IssuesCode code;
    /**
     * The date property
     */
    private String date;
    /**
     * The value property
     */
    private Double value;
    /**
     * Instantiates a new {@link PromoCodeDeleteResponseQuoteMember1Issues} and sets the default values.
     */
    public PromoCodeDeleteResponseQuoteMember1Issues() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PromoCodeDeleteResponseQuoteMember1Issues}
     */
    @jakarta.annotation.Nonnull
    public static PromoCodeDeleteResponseQuoteMember1Issues createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PromoCodeDeleteResponseQuoteMember1Issues();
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
     * Gets the code property value. The code property
     * @return a {@link PromoCodeDeleteResponseQuoteMember1IssuesCode}
     */
    @jakarta.annotation.Nullable
    public PromoCodeDeleteResponseQuoteMember1IssuesCode getCode() {
        return this.code;
    }
    /**
     * Gets the date property value. The date property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDate() {
        return this.date;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("code", (n) -> { this.setCode(n.getEnumValue(PromoCodeDeleteResponseQuoteMember1IssuesCode::forValue)); });
        deserializerMap.put("date", (n) -> { this.setDate(n.getStringValue()); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the value property value. The value property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getValue() {
        return this.value;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("code", this.getCode());
        writer.writeStringValue("date", this.getDate());
        writer.writeDoubleValue("value", this.getValue());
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
     * Sets the code property value. The code property
     * @param value Value to set for the code property.
     */
    public void setCode(@jakarta.annotation.Nullable final PromoCodeDeleteResponseQuoteMember1IssuesCode value) {
        this.code = value;
    }
    /**
     * Sets the date property value. The date property
     * @param value Value to set for the date property.
     */
    public void setDate(@jakarta.annotation.Nullable final String value) {
        this.date = value;
    }
    /**
     * Sets the value property value. The value property
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final Double value) {
        this.value = value;
    }
}
