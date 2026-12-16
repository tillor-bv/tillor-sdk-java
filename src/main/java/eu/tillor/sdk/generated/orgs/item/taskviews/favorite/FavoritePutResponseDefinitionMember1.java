package eu.tillor.sdk.generated.orgs.item.taskviews.favorite;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FavoritePutResponseDefinitionMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The columns property
     */
    private java.util.List<FavoritePutResponseDefinitionMember1Columns> columns;
    /**
     * The filter property
     */
    private FavoritePutResponseDefinitionMember1Filter filter;
    /**
     * The groupBy property
     */
    private FavoritePutResponseDefinitionMember1GroupBy groupBy;
    /**
     * The lanes property
     */
    private java.util.List<FavoritePutResponseDefinitionMember1Lanes> lanes;
    /**
     * The layout property
     */
    private FavoritePutResponseDefinitionMember1Layout layout;
    /**
     * The showCompleted property
     */
    private FavoritePutResponseDefinitionMember1ShowCompleted showCompleted;
    /**
     * The showUnassigned property
     */
    private Boolean showUnassigned;
    /**
     * The sortBy property
     */
    private FavoritePutResponseDefinitionMember1SortBy sortBy;
    /**
     * The sortDir property
     */
    private FavoritePutResponseDefinitionMember1SortDir sortDir;
    /**
     * The version property
     */
    private Integer version;
    /**
     * Instantiates a new {@link FavoritePutResponseDefinitionMember1} and sets the default values.
     */
    public FavoritePutResponseDefinitionMember1() {
        this.setAdditionalData(new HashMap<>());
        this.setGroupBy(FavoritePutResponseDefinitionMember1GroupBy.forValue("NONE"));
        this.setLayout(FavoritePutResponseDefinitionMember1Layout.forValue("TABLE"));
        this.setShowCompleted(FavoritePutResponseDefinitionMember1ShowCompleted.forValue("all"));
        this.setShowUnassigned(false);
        this.setSortBy(FavoritePutResponseDefinitionMember1SortBy.forValue("MANUAL"));
        this.setSortDir(FavoritePutResponseDefinitionMember1SortDir.forValue("asc"));
        this.setVersion(1);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FavoritePutResponseDefinitionMember1}
     */
    @jakarta.annotation.Nonnull
    public static FavoritePutResponseDefinitionMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FavoritePutResponseDefinitionMember1();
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
     * Gets the columns property value. The columns property
     * @return a {@link java.util.List<FavoritePutResponseDefinitionMember1Columns>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<FavoritePutResponseDefinitionMember1Columns> getColumns() {
        return this.columns;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("columns", (n) -> { this.setColumns(n.getCollectionOfEnumValues(FavoritePutResponseDefinitionMember1Columns::forValue)); });
        deserializerMap.put("filter", (n) -> { this.setFilter(n.getObjectValue(FavoritePutResponseDefinitionMember1Filter::createFromDiscriminatorValue)); });
        deserializerMap.put("groupBy", (n) -> { this.setGroupBy(n.getEnumValue(FavoritePutResponseDefinitionMember1GroupBy::forValue)); });
        deserializerMap.put("lanes", (n) -> { this.setLanes(n.getCollectionOfObjectValues(FavoritePutResponseDefinitionMember1Lanes::createFromDiscriminatorValue)); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getEnumValue(FavoritePutResponseDefinitionMember1Layout::forValue)); });
        deserializerMap.put("showCompleted", (n) -> { this.setShowCompleted(n.getEnumValue(FavoritePutResponseDefinitionMember1ShowCompleted::forValue)); });
        deserializerMap.put("showUnassigned", (n) -> { this.setShowUnassigned(n.getBooleanValue()); });
        deserializerMap.put("sortBy", (n) -> { this.setSortBy(n.getEnumValue(FavoritePutResponseDefinitionMember1SortBy::forValue)); });
        deserializerMap.put("sortDir", (n) -> { this.setSortDir(n.getEnumValue(FavoritePutResponseDefinitionMember1SortDir::forValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the filter property value. The filter property
     * @return a {@link FavoritePutResponseDefinitionMember1Filter}
     */
    @jakarta.annotation.Nullable
    public FavoritePutResponseDefinitionMember1Filter getFilter() {
        return this.filter;
    }
    /**
     * Gets the groupBy property value. The groupBy property
     * @return a {@link FavoritePutResponseDefinitionMember1GroupBy}
     */
    @jakarta.annotation.Nullable
    public FavoritePutResponseDefinitionMember1GroupBy getGroupBy() {
        return this.groupBy;
    }
    /**
     * Gets the lanes property value. The lanes property
     * @return a {@link java.util.List<FavoritePutResponseDefinitionMember1Lanes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<FavoritePutResponseDefinitionMember1Lanes> getLanes() {
        return this.lanes;
    }
    /**
     * Gets the layout property value. The layout property
     * @return a {@link FavoritePutResponseDefinitionMember1Layout}
     */
    @jakarta.annotation.Nullable
    public FavoritePutResponseDefinitionMember1Layout getLayout() {
        return this.layout;
    }
    /**
     * Gets the showCompleted property value. The showCompleted property
     * @return a {@link FavoritePutResponseDefinitionMember1ShowCompleted}
     */
    @jakarta.annotation.Nullable
    public FavoritePutResponseDefinitionMember1ShowCompleted getShowCompleted() {
        return this.showCompleted;
    }
    /**
     * Gets the showUnassigned property value. The showUnassigned property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getShowUnassigned() {
        return this.showUnassigned;
    }
    /**
     * Gets the sortBy property value. The sortBy property
     * @return a {@link FavoritePutResponseDefinitionMember1SortBy}
     */
    @jakarta.annotation.Nullable
    public FavoritePutResponseDefinitionMember1SortBy getSortBy() {
        return this.sortBy;
    }
    /**
     * Gets the sortDir property value. The sortDir property
     * @return a {@link FavoritePutResponseDefinitionMember1SortDir}
     */
    @jakarta.annotation.Nullable
    public FavoritePutResponseDefinitionMember1SortDir getSortDir() {
        return this.sortDir;
    }
    /**
     * Gets the version property value. The version property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getVersion() {
        return this.version;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfEnumValues("columns", this.getColumns());
        writer.writeObjectValue("filter", this.getFilter());
        writer.writeEnumValue("groupBy", this.getGroupBy());
        writer.writeCollectionOfObjectValues("lanes", this.getLanes());
        writer.writeEnumValue("layout", this.getLayout());
        writer.writeEnumValue("showCompleted", this.getShowCompleted());
        writer.writeBooleanValue("showUnassigned", this.getShowUnassigned());
        writer.writeEnumValue("sortBy", this.getSortBy());
        writer.writeEnumValue("sortDir", this.getSortDir());
        writer.writeIntegerValue("version", this.getVersion());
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
     * Sets the columns property value. The columns property
     * @param value Value to set for the columns property.
     */
    public void setColumns(@jakarta.annotation.Nullable final java.util.List<FavoritePutResponseDefinitionMember1Columns> value) {
        this.columns = value;
    }
    /**
     * Sets the filter property value. The filter property
     * @param value Value to set for the filter property.
     */
    public void setFilter(@jakarta.annotation.Nullable final FavoritePutResponseDefinitionMember1Filter value) {
        this.filter = value;
    }
    /**
     * Sets the groupBy property value. The groupBy property
     * @param value Value to set for the groupBy property.
     */
    public void setGroupBy(@jakarta.annotation.Nullable final FavoritePutResponseDefinitionMember1GroupBy value) {
        this.groupBy = value;
    }
    /**
     * Sets the lanes property value. The lanes property
     * @param value Value to set for the lanes property.
     */
    public void setLanes(@jakarta.annotation.Nullable final java.util.List<FavoritePutResponseDefinitionMember1Lanes> value) {
        this.lanes = value;
    }
    /**
     * Sets the layout property value. The layout property
     * @param value Value to set for the layout property.
     */
    public void setLayout(@jakarta.annotation.Nullable final FavoritePutResponseDefinitionMember1Layout value) {
        this.layout = value;
    }
    /**
     * Sets the showCompleted property value. The showCompleted property
     * @param value Value to set for the showCompleted property.
     */
    public void setShowCompleted(@jakarta.annotation.Nullable final FavoritePutResponseDefinitionMember1ShowCompleted value) {
        this.showCompleted = value;
    }
    /**
     * Sets the showUnassigned property value. The showUnassigned property
     * @param value Value to set for the showUnassigned property.
     */
    public void setShowUnassigned(@jakarta.annotation.Nullable final Boolean value) {
        this.showUnassigned = value;
    }
    /**
     * Sets the sortBy property value. The sortBy property
     * @param value Value to set for the sortBy property.
     */
    public void setSortBy(@jakarta.annotation.Nullable final FavoritePutResponseDefinitionMember1SortBy value) {
        this.sortBy = value;
    }
    /**
     * Sets the sortDir property value. The sortDir property
     * @param value Value to set for the sortDir property.
     */
    public void setSortDir(@jakarta.annotation.Nullable final FavoritePutResponseDefinitionMember1SortDir value) {
        this.sortDir = value;
    }
    /**
     * Sets the version property value. The version property
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final Integer value) {
        this.version = value;
    }
}
