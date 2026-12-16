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
public class SignatureField implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private OffsetDateTime createdAt;
    /**
     * The height property
     */
    private Double height;
    /**
     * The id property
     */
    private String id;
    /**
     * The kind property
     */
    private SignatureFieldKind kind;
    /**
     * The label property
     */
    private String label;
    /**
     * The page property
     */
    private Double page;
    /**
     * The pageHeightPt property
     */
    private Double pageHeightPt;
    /**
     * The pageWidthPt property
     */
    private Double pageWidthPt;
    /**
     * The requestId property
     */
    private String requestId;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * The signerId property
     */
    private String signerId;
    /**
     * The updatedAt property
     */
    private OffsetDateTime updatedAt;
    /**
     * The value property
     */
    private String value;
    /**
     * The width property
     */
    private Double width;
    /**
     * The x property
     */
    private Double x;
    /**
     * The y property
     */
    private Double y;
    /**
     * Instantiates a new {@link SignatureField} and sets the default values.
     */
    public SignatureField() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SignatureField}
     */
    @jakarta.annotation.Nonnull
    public static SignatureField createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SignatureField();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(16);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("height", (n) -> { this.setHeight(n.getDoubleValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("kind", (n) -> { this.setKind(n.getEnumValue(SignatureFieldKind::forValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("page", (n) -> { this.setPage(n.getDoubleValue()); });
        deserializerMap.put("pageHeightPt", (n) -> { this.setPageHeightPt(n.getDoubleValue()); });
        deserializerMap.put("pageWidthPt", (n) -> { this.setPageWidthPt(n.getDoubleValue()); });
        deserializerMap.put("requestId", (n) -> { this.setRequestId(n.getStringValue()); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("signerId", (n) -> { this.setSignerId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getStringValue()); });
        deserializerMap.put("width", (n) -> { this.setWidth(n.getDoubleValue()); });
        deserializerMap.put("x", (n) -> { this.setX(n.getDoubleValue()); });
        deserializerMap.put("y", (n) -> { this.setY(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the height property value. The height property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHeight() {
        return this.height;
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
     * Gets the kind property value. The kind property
     * @return a {@link SignatureFieldKind}
     */
    @jakarta.annotation.Nullable
    public SignatureFieldKind getKind() {
        return this.kind;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the page property value. The page property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPage() {
        return this.page;
    }
    /**
     * Gets the pageHeightPt property value. The pageHeightPt property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPageHeightPt() {
        return this.pageHeightPt;
    }
    /**
     * Gets the pageWidthPt property value. The pageWidthPt property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPageWidthPt() {
        return this.pageWidthPt;
    }
    /**
     * Gets the requestId property value. The requestId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRequestId() {
        return this.requestId;
    }
    /**
     * Gets the required property value. The required property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequired() {
        return this.required;
    }
    /**
     * Gets the signerId property value. The signerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignerId() {
        return this.signerId;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Gets the value property value. The value property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValue() {
        return this.value;
    }
    /**
     * Gets the width property value. The width property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getWidth() {
        return this.width;
    }
    /**
     * Gets the x property value. The x property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getX() {
        return this.x;
    }
    /**
     * Gets the y property value. The y property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getY() {
        return this.y;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("createdAt", this.getCreatedAt());
        writer.writeDoubleValue("height", this.getHeight());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("kind", this.getKind());
        writer.writeStringValue("label", this.getLabel());
        writer.writeDoubleValue("page", this.getPage());
        writer.writeDoubleValue("pageHeightPt", this.getPageHeightPt());
        writer.writeDoubleValue("pageWidthPt", this.getPageWidthPt());
        writer.writeStringValue("requestId", this.getRequestId());
        writer.writeBooleanValue("required", this.getRequired());
        writer.writeStringValue("signerId", this.getSignerId());
        writer.writeOffsetDateTimeValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("value", this.getValue());
        writer.writeDoubleValue("width", this.getWidth());
        writer.writeDoubleValue("x", this.getX());
        writer.writeDoubleValue("y", this.getY());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.createdAt = value;
    }
    /**
     * Sets the height property value. The height property
     * @param value Value to set for the height property.
     */
    public void setHeight(@jakarta.annotation.Nullable final Double value) {
        this.height = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the kind property value. The kind property
     * @param value Value to set for the kind property.
     */
    public void setKind(@jakarta.annotation.Nullable final SignatureFieldKind value) {
        this.kind = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the page property value. The page property
     * @param value Value to set for the page property.
     */
    public void setPage(@jakarta.annotation.Nullable final Double value) {
        this.page = value;
    }
    /**
     * Sets the pageHeightPt property value. The pageHeightPt property
     * @param value Value to set for the pageHeightPt property.
     */
    public void setPageHeightPt(@jakarta.annotation.Nullable final Double value) {
        this.pageHeightPt = value;
    }
    /**
     * Sets the pageWidthPt property value. The pageWidthPt property
     * @param value Value to set for the pageWidthPt property.
     */
    public void setPageWidthPt(@jakarta.annotation.Nullable final Double value) {
        this.pageWidthPt = value;
    }
    /**
     * Sets the requestId property value. The requestId property
     * @param value Value to set for the requestId property.
     */
    public void setRequestId(@jakarta.annotation.Nullable final String value) {
        this.requestId = value;
    }
    /**
     * Sets the required property value. The required property
     * @param value Value to set for the required property.
     */
    public void setRequired(@jakarta.annotation.Nullable final Boolean value) {
        this.required = value;
    }
    /**
     * Sets the signerId property value. The signerId property
     * @param value Value to set for the signerId property.
     */
    public void setSignerId(@jakarta.annotation.Nullable final String value) {
        this.signerId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.updatedAt = value;
    }
    /**
     * Sets the value property value. The value property
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final String value) {
        this.value = value;
    }
    /**
     * Sets the width property value. The width property
     * @param value Value to set for the width property.
     */
    public void setWidth(@jakarta.annotation.Nullable final Double value) {
        this.width = value;
    }
    /**
     * Sets the x property value. The x property
     * @param value Value to set for the x property.
     */
    public void setX(@jakarta.annotation.Nullable final Double value) {
        this.x = value;
    }
    /**
     * Sets the y property value. The y property
     * @param value Value to set for the y property.
     */
    public void setY(@jakarta.annotation.Nullable final Double value) {
        this.y = value;
    }
}
