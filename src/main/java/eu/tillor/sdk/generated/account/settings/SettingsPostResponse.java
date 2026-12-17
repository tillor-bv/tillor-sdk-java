package eu.tillor.sdk.generated.account.settings;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SettingsPostResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The showLedgerInProductSelect property
     */
    private Boolean showLedgerInProductSelect;
    /**
     * The taskCardDensity property
     */
    private SettingsPostResponseTaskCardDensity taskCardDensity;
    /**
     * Instantiates a new {@link SettingsPostResponse} and sets the default values.
     */
    public SettingsPostResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SettingsPostResponse}
     */
    @jakarta.annotation.Nonnull
    public static SettingsPostResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SettingsPostResponse();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("showLedgerInProductSelect", (n) -> { this.setShowLedgerInProductSelect(n.getBooleanValue()); });
        deserializerMap.put("taskCardDensity", (n) -> { this.setTaskCardDensity(n.getEnumValue(SettingsPostResponseTaskCardDensity::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the showLedgerInProductSelect property value. The showLedgerInProductSelect property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowLedgerInProductSelect() {
        return this.showLedgerInProductSelect;
    }
    /**
     * Gets the taskCardDensity property value. The taskCardDensity property
     * @return a {@link SettingsPostResponseTaskCardDensity}
     */
    @jakarta.annotation.Nullable
    public SettingsPostResponseTaskCardDensity getTaskCardDensity() {
        return this.taskCardDensity;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("showLedgerInProductSelect", this.getShowLedgerInProductSelect());
        writer.writeEnumValue("taskCardDensity", this.getTaskCardDensity());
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
     * Sets the showLedgerInProductSelect property value. The showLedgerInProductSelect property
     * @param value Value to set for the showLedgerInProductSelect property.
     */
    public void setShowLedgerInProductSelect(@jakarta.annotation.Nullable final Boolean value) {
        this.showLedgerInProductSelect = value;
    }
    /**
     * Sets the taskCardDensity property value. The taskCardDensity property
     * @param value Value to set for the taskCardDensity property.
     */
    public void setTaskCardDensity(@jakarta.annotation.Nullable final SettingsPostResponseTaskCardDensity value) {
        this.taskCardDensity = value;
    }
}
