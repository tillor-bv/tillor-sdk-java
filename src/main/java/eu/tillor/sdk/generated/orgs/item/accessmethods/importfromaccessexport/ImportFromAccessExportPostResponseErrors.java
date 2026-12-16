package eu.tillor.sdk.generated.orgs.item.accessmethods.importfromaccessexport;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ImportFromAccessExportPostResponseErrors implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The data property
     */
    private ImportFromAccessExportPostResponseErrorsData data;
    /**
     * The error property
     */
    private String error;
    /**
     * The row property
     */
    private Double row;
    /**
     * Instantiates a new {@link ImportFromAccessExportPostResponseErrors} and sets the default values.
     */
    public ImportFromAccessExportPostResponseErrors() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ImportFromAccessExportPostResponseErrors}
     */
    @jakarta.annotation.Nonnull
    public static ImportFromAccessExportPostResponseErrors createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ImportFromAccessExportPostResponseErrors();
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
     * Gets the data property value. The data property
     * @return a {@link ImportFromAccessExportPostResponseErrorsData}
     */
    @jakarta.annotation.Nullable
    public ImportFromAccessExportPostResponseErrorsData getData() {
        return this.data;
    }
    /**
     * Gets the error property value. The error property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getError() {
        return this.error;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("data", (n) -> { this.setData(n.getObjectValue(ImportFromAccessExportPostResponseErrorsData::createFromDiscriminatorValue)); });
        deserializerMap.put("error", (n) -> { this.setError(n.getStringValue()); });
        deserializerMap.put("row", (n) -> { this.setRow(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the row property value. The row property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRow() {
        return this.row;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("data", this.getData());
        writer.writeStringValue("error", this.getError());
        writer.writeDoubleValue("row", this.getRow());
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
     * Sets the data property value. The data property
     * @param value Value to set for the data property.
     */
    public void setData(@jakarta.annotation.Nullable final ImportFromAccessExportPostResponseErrorsData value) {
        this.data = value;
    }
    /**
     * Sets the error property value. The error property
     * @param value Value to set for the error property.
     */
    public void setError(@jakarta.annotation.Nullable final String value) {
        this.error = value;
    }
    /**
     * Sets the row property value. The row property
     * @param value Value to set for the row property.
     */
    public void setRow(@jakarta.annotation.Nullable final Double value) {
        this.row = value;
    }
}
