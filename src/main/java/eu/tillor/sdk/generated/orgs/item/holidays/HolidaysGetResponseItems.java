package eu.tillor.sdk.generated.orgs.item.holidays;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class HolidaysGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The endDate property
     */
    private String endDate;
    /**
     * The groupCodes property
     */
    private java.util.List<String> groupCodes;
    /**
     * The id property
     */
    private UUID id;
    /**
     * The name property
     */
    private String name;
    /**
     * The nationwide property
     */
    private Boolean nationwide;
    /**
     * The startDate property
     */
    private String startDate;
    /**
     * The subdivisionCodes property
     */
    private java.util.List<String> subdivisionCodes;
    /**
     * The type property
     */
    private HolidaysGetResponseItemsType type;
    /**
     * Instantiates a new {@link HolidaysGetResponseItems} and sets the default values.
     */
    public HolidaysGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link HolidaysGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static HolidaysGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new HolidaysGetResponseItems();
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
     * Gets the endDate property value. The endDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEndDate() {
        return this.endDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("endDate", (n) -> { this.setEndDate(n.getStringValue()); });
        deserializerMap.put("groupCodes", (n) -> { this.setGroupCodes(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getUUIDValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("nationwide", (n) -> { this.setNationwide(n.getBooleanValue()); });
        deserializerMap.put("startDate", (n) -> { this.setStartDate(n.getStringValue()); });
        deserializerMap.put("subdivisionCodes", (n) -> { this.setSubdivisionCodes(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(HolidaysGetResponseItemsType::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the groupCodes property value. The groupCodes property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getGroupCodes() {
        return this.groupCodes;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link UUID}
     */
    @jakarta.annotation.Nullable
    public UUID getId() {
        return this.id;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the nationwide property value. The nationwide property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNationwide() {
        return this.nationwide;
    }
    /**
     * Gets the startDate property value. The startDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStartDate() {
        return this.startDate;
    }
    /**
     * Gets the subdivisionCodes property value. The subdivisionCodes property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getSubdivisionCodes() {
        return this.subdivisionCodes;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link HolidaysGetResponseItemsType}
     */
    @jakarta.annotation.Nullable
    public HolidaysGetResponseItemsType getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("endDate", this.getEndDate());
        writer.writeCollectionOfPrimitiveValues("groupCodes", this.getGroupCodes());
        writer.writeUUIDValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
        writer.writeBooleanValue("nationwide", this.getNationwide());
        writer.writeStringValue("startDate", this.getStartDate());
        writer.writeCollectionOfPrimitiveValues("subdivisionCodes", this.getSubdivisionCodes());
        writer.writeEnumValue("type", this.getType());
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
     * Sets the endDate property value. The endDate property
     * @param value Value to set for the endDate property.
     */
    public void setEndDate(@jakarta.annotation.Nullable final String value) {
        this.endDate = value;
    }
    /**
     * Sets the groupCodes property value. The groupCodes property
     * @param value Value to set for the groupCodes property.
     */
    public void setGroupCodes(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.groupCodes = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final UUID value) {
        this.id = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the nationwide property value. The nationwide property
     * @param value Value to set for the nationwide property.
     */
    public void setNationwide(@jakarta.annotation.Nullable final Boolean value) {
        this.nationwide = value;
    }
    /**
     * Sets the startDate property value. The startDate property
     * @param value Value to set for the startDate property.
     */
    public void setStartDate(@jakarta.annotation.Nullable final String value) {
        this.startDate = value;
    }
    /**
     * Sets the subdivisionCodes property value. The subdivisionCodes property
     * @param value Value to set for the subdivisionCodes property.
     */
    public void setSubdivisionCodes(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.subdivisionCodes = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final HolidaysGetResponseItemsType value) {
        this.type = value;
    }
}
