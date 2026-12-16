package eu.tillor.sdk.generated.orgs.item.products.item;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PutRequestBodyConfiguredActions implements AdditionalDataHolder, Parsable {
    /**
     * The actionType property
     */
    private PutRequestBodyConfiguredActionsActionType actionType;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The config property
     */
    private PutRequestBodyConfiguredActionsConfig config;
    /**
     * The id property
     */
    private String id;
    /**
     * The sortOrder property
     */
    private Integer sortOrder;
    /**
     * Instantiates a new {@link PutRequestBodyConfiguredActions} and sets the default values.
     */
    public PutRequestBodyConfiguredActions() {
        this.setAdditionalData(new HashMap<>());
        this.setSortOrder(0);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PutRequestBodyConfiguredActions}
     */
    @jakarta.annotation.Nonnull
    public static PutRequestBodyConfiguredActions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PutRequestBodyConfiguredActions();
    }
    /**
     * Gets the actionType property value. The actionType property
     * @return a {@link PutRequestBodyConfiguredActionsActionType}
     */
    @jakarta.annotation.Nullable
    public PutRequestBodyConfiguredActionsActionType getActionType() {
        return this.actionType;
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
     * Gets the config property value. The config property
     * @return a {@link PutRequestBodyConfiguredActionsConfig}
     */
    @jakarta.annotation.Nullable
    public PutRequestBodyConfiguredActionsConfig getConfig() {
        return this.config;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("actionType", (n) -> { this.setActionType(n.getEnumValue(PutRequestBodyConfiguredActionsActionType::forValue)); });
        deserializerMap.put("config", (n) -> { this.setConfig(n.getObjectValue(PutRequestBodyConfiguredActionsConfig::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("sortOrder", (n) -> { this.setSortOrder(n.getIntegerValue()); });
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
     * Gets the sortOrder property value. The sortOrder property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSortOrder() {
        return this.sortOrder;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("actionType", this.getActionType());
        writer.writeObjectValue("config", this.getConfig());
        writer.writeStringValue("id", this.getId());
        writer.writeIntegerValue("sortOrder", this.getSortOrder());
        writer.writeAdditionalData(eu.tillor.sdk.internal.Json.nodeValues(this.getAdditionalData()));
    }
    /**
     * Sets the actionType property value. The actionType property
     * @param value Value to set for the actionType property.
     */
    public void setActionType(@jakarta.annotation.Nullable final PutRequestBodyConfiguredActionsActionType value) {
        this.actionType = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the config property value. The config property
     * @param value Value to set for the config property.
     */
    public void setConfig(@jakarta.annotation.Nullable final PutRequestBodyConfiguredActionsConfig value) {
        this.config = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the sortOrder property value. The sortOrder property
     * @param value Value to set for the sortOrder property.
     */
    public void setSortOrder(@jakarta.annotation.Nullable final Integer value) {
        this.sortOrder = value;
    }
}
