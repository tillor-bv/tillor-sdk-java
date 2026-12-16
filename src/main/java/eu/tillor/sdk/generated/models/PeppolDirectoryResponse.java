package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PeppolDirectoryResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The creationDt property
     */
    private String creationDt;
    /**
     * The firstResultIndex property
     */
    private Double firstResultIndex;
    /**
     * The lastResultIndex property
     */
    private Double lastResultIndex;
    /**
     * The matches property
     */
    private java.util.List<PeppolDirectoryMatch> matches;
    /**
     * The queryTerms property
     */
    private String queryTerms;
    /**
     * The resultPageCount property
     */
    private Double resultPageCount;
    /**
     * The resultPageIndex property
     */
    private Double resultPageIndex;
    /**
     * The totalResultCount property
     */
    private Double totalResultCount;
    /**
     * The usedResultCount property
     */
    private Double usedResultCount;
    /**
     * The version property
     */
    private String version;
    /**
     * Instantiates a new {@link PeppolDirectoryResponse} and sets the default values.
     */
    public PeppolDirectoryResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PeppolDirectoryResponse}
     */
    @jakarta.annotation.Nonnull
    public static PeppolDirectoryResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PeppolDirectoryResponse();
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
     * Gets the creation-dt property value. The creationDt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreationDt() {
        return this.creationDt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("creation-dt", (n) -> { this.setCreationDt(n.getStringValue()); });
        deserializerMap.put("first-result-index", (n) -> { this.setFirstResultIndex(n.getDoubleValue()); });
        deserializerMap.put("last-result-index", (n) -> { this.setLastResultIndex(n.getDoubleValue()); });
        deserializerMap.put("matches", (n) -> { this.setMatches(n.getCollectionOfObjectValues(PeppolDirectoryMatch::createFromDiscriminatorValue)); });
        deserializerMap.put("query-terms", (n) -> { this.setQueryTerms(n.getStringValue()); });
        deserializerMap.put("result-page-count", (n) -> { this.setResultPageCount(n.getDoubleValue()); });
        deserializerMap.put("result-page-index", (n) -> { this.setResultPageIndex(n.getDoubleValue()); });
        deserializerMap.put("total-result-count", (n) -> { this.setTotalResultCount(n.getDoubleValue()); });
        deserializerMap.put("used-result-count", (n) -> { this.setUsedResultCount(n.getDoubleValue()); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the first-result-index property value. The firstResultIndex property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFirstResultIndex() {
        return this.firstResultIndex;
    }
    /**
     * Gets the last-result-index property value. The lastResultIndex property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLastResultIndex() {
        return this.lastResultIndex;
    }
    /**
     * Gets the matches property value. The matches property
     * @return a {@link java.util.List<PeppolDirectoryMatch>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PeppolDirectoryMatch> getMatches() {
        return this.matches;
    }
    /**
     * Gets the query-terms property value. The queryTerms property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getQueryTerms() {
        return this.queryTerms;
    }
    /**
     * Gets the result-page-count property value. The resultPageCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getResultPageCount() {
        return this.resultPageCount;
    }
    /**
     * Gets the result-page-index property value. The resultPageIndex property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getResultPageIndex() {
        return this.resultPageIndex;
    }
    /**
     * Gets the total-result-count property value. The totalResultCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotalResultCount() {
        return this.totalResultCount;
    }
    /**
     * Gets the used-result-count property value. The usedResultCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUsedResultCount() {
        return this.usedResultCount;
    }
    /**
     * Gets the version property value. The version property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVersion() {
        return this.version;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("creation-dt", this.getCreationDt());
        writer.writeDoubleValue("first-result-index", this.getFirstResultIndex());
        writer.writeDoubleValue("last-result-index", this.getLastResultIndex());
        writer.writeCollectionOfObjectValues("matches", this.getMatches());
        writer.writeStringValue("query-terms", this.getQueryTerms());
        writer.writeDoubleValue("result-page-count", this.getResultPageCount());
        writer.writeDoubleValue("result-page-index", this.getResultPageIndex());
        writer.writeDoubleValue("total-result-count", this.getTotalResultCount());
        writer.writeDoubleValue("used-result-count", this.getUsedResultCount());
        writer.writeStringValue("version", this.getVersion());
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
     * Sets the creation-dt property value. The creationDt property
     * @param value Value to set for the creation-dt property.
     */
    public void setCreationDt(@jakarta.annotation.Nullable final String value) {
        this.creationDt = value;
    }
    /**
     * Sets the first-result-index property value. The firstResultIndex property
     * @param value Value to set for the first-result-index property.
     */
    public void setFirstResultIndex(@jakarta.annotation.Nullable final Double value) {
        this.firstResultIndex = value;
    }
    /**
     * Sets the last-result-index property value. The lastResultIndex property
     * @param value Value to set for the last-result-index property.
     */
    public void setLastResultIndex(@jakarta.annotation.Nullable final Double value) {
        this.lastResultIndex = value;
    }
    /**
     * Sets the matches property value. The matches property
     * @param value Value to set for the matches property.
     */
    public void setMatches(@jakarta.annotation.Nullable final java.util.List<PeppolDirectoryMatch> value) {
        this.matches = value;
    }
    /**
     * Sets the query-terms property value. The queryTerms property
     * @param value Value to set for the query-terms property.
     */
    public void setQueryTerms(@jakarta.annotation.Nullable final String value) {
        this.queryTerms = value;
    }
    /**
     * Sets the result-page-count property value. The resultPageCount property
     * @param value Value to set for the result-page-count property.
     */
    public void setResultPageCount(@jakarta.annotation.Nullable final Double value) {
        this.resultPageCount = value;
    }
    /**
     * Sets the result-page-index property value. The resultPageIndex property
     * @param value Value to set for the result-page-index property.
     */
    public void setResultPageIndex(@jakarta.annotation.Nullable final Double value) {
        this.resultPageIndex = value;
    }
    /**
     * Sets the total-result-count property value. The totalResultCount property
     * @param value Value to set for the total-result-count property.
     */
    public void setTotalResultCount(@jakarta.annotation.Nullable final Double value) {
        this.totalResultCount = value;
    }
    /**
     * Sets the used-result-count property value. The usedResultCount property
     * @param value Value to set for the used-result-count property.
     */
    public void setUsedResultCount(@jakarta.annotation.Nullable final Double value) {
        this.usedResultCount = value;
    }
    /**
     * Sets the version property value. The version property
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final String value) {
        this.version = value;
    }
}
