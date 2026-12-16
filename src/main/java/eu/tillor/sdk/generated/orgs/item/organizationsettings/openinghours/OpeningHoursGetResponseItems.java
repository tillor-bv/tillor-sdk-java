package eu.tillor.sdk.generated.orgs.item.organizationsettings.openinghours;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OpeningHoursGetResponseItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The blocks property
     */
    private java.util.List<OpeningHoursGetResponseItemsBlocks> blocks;
    /**
     * The closed property
     */
    private Boolean closed;
    /**
     * The date property
     */
    private String date;
    /**
     * The holiday property
     */
    private OpeningHoursGetResponseItemsHoliday holiday;
    /**
     * True when a website should call this date out next to the weekly schedule: an exception that changes the hours the period or regular week would give, or a public holiday on which the park is open.
     */
    private Boolean notice;
    /**
     * The periodLabel property
     */
    private String periodLabel;
    /**
     * The source property
     */
    private OpeningHoursGetResponseItemsSource source;
    /**
     * The weekday property
     */
    private OpeningHoursGetResponseItemsWeekday weekday;
    /**
     * Instantiates a new {@link OpeningHoursGetResponseItems} and sets the default values.
     */
    public OpeningHoursGetResponseItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OpeningHoursGetResponseItems}
     */
    @jakarta.annotation.Nonnull
    public static OpeningHoursGetResponseItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OpeningHoursGetResponseItems();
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
     * Gets the blocks property value. The blocks property
     * @return a {@link java.util.List<OpeningHoursGetResponseItemsBlocks>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpeningHoursGetResponseItemsBlocks> getBlocks() {
        return this.blocks;
    }
    /**
     * Gets the closed property value. The closed property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getClosed() {
        return this.closed;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("blocks", (n) -> { this.setBlocks(n.getCollectionOfObjectValues(OpeningHoursGetResponseItemsBlocks::createFromDiscriminatorValue)); });
        deserializerMap.put("closed", (n) -> { this.setClosed(n.getBooleanValue()); });
        deserializerMap.put("date", (n) -> { this.setDate(n.getStringValue()); });
        deserializerMap.put("holiday", (n) -> { this.setHoliday(n.getObjectValue(OpeningHoursGetResponseItemsHoliday::createFromDiscriminatorValue)); });
        deserializerMap.put("notice", (n) -> { this.setNotice(n.getBooleanValue()); });
        deserializerMap.put("periodLabel", (n) -> { this.setPeriodLabel(n.getStringValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getEnumValue(OpeningHoursGetResponseItemsSource::forValue)); });
        deserializerMap.put("weekday", (n) -> { this.setWeekday(n.getEnumValue(OpeningHoursGetResponseItemsWeekday::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the holiday property value. The holiday property
     * @return a {@link OpeningHoursGetResponseItemsHoliday}
     */
    @jakarta.annotation.Nullable
    public OpeningHoursGetResponseItemsHoliday getHoliday() {
        return this.holiday;
    }
    /**
     * Gets the notice property value. True when a website should call this date out next to the weekly schedule: an exception that changes the hours the period or regular week would give, or a public holiday on which the park is open.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getNotice() {
        return this.notice;
    }
    /**
     * Gets the periodLabel property value. The periodLabel property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPeriodLabel() {
        return this.periodLabel;
    }
    /**
     * Gets the source property value. The source property
     * @return a {@link OpeningHoursGetResponseItemsSource}
     */
    @jakarta.annotation.Nullable
    public OpeningHoursGetResponseItemsSource getSource() {
        return this.source;
    }
    /**
     * Gets the weekday property value. The weekday property
     * @return a {@link OpeningHoursGetResponseItemsWeekday}
     */
    @jakarta.annotation.Nullable
    public OpeningHoursGetResponseItemsWeekday getWeekday() {
        return this.weekday;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("blocks", this.getBlocks());
        writer.writeBooleanValue("closed", this.getClosed());
        writer.writeStringValue("date", this.getDate());
        writer.writeObjectValue("holiday", this.getHoliday());
        writer.writeBooleanValue("notice", this.getNotice());
        writer.writeStringValue("periodLabel", this.getPeriodLabel());
        writer.writeEnumValue("source", this.getSource());
        writer.writeEnumValue("weekday", this.getWeekday());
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
     * Sets the blocks property value. The blocks property
     * @param value Value to set for the blocks property.
     */
    public void setBlocks(@jakarta.annotation.Nullable final java.util.List<OpeningHoursGetResponseItemsBlocks> value) {
        this.blocks = value;
    }
    /**
     * Sets the closed property value. The closed property
     * @param value Value to set for the closed property.
     */
    public void setClosed(@jakarta.annotation.Nullable final Boolean value) {
        this.closed = value;
    }
    /**
     * Sets the date property value. The date property
     * @param value Value to set for the date property.
     */
    public void setDate(@jakarta.annotation.Nullable final String value) {
        this.date = value;
    }
    /**
     * Sets the holiday property value. The holiday property
     * @param value Value to set for the holiday property.
     */
    public void setHoliday(@jakarta.annotation.Nullable final OpeningHoursGetResponseItemsHoliday value) {
        this.holiday = value;
    }
    /**
     * Sets the notice property value. True when a website should call this date out next to the weekly schedule: an exception that changes the hours the period or regular week would give, or a public holiday on which the park is open.
     * @param value Value to set for the notice property.
     */
    public void setNotice(@jakarta.annotation.Nullable final Boolean value) {
        this.notice = value;
    }
    /**
     * Sets the periodLabel property value. The periodLabel property
     * @param value Value to set for the periodLabel property.
     */
    public void setPeriodLabel(@jakarta.annotation.Nullable final String value) {
        this.periodLabel = value;
    }
    /**
     * Sets the source property value. The source property
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final OpeningHoursGetResponseItemsSource value) {
        this.source = value;
    }
    /**
     * Sets the weekday property value. The weekday property
     * @param value Value to set for the weekday property.
     */
    public void setWeekday(@jakarta.annotation.Nullable final OpeningHoursGetResponseItemsWeekday value) {
        this.weekday = value;
    }
}
