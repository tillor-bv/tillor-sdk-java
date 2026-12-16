package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ImportMetersErrors implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The error property
     */
    private String error;
    /**
     * The row property
     */
    private Double row;
    /**
     * The rowData property
     */
    private ImportMetersErrorsRowData rowData;
    /**
     * Instantiates a new {@link ImportMetersErrors} and sets the default values.
     */
    public ImportMetersErrors() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ImportMetersErrors}
     */
    @jakarta.annotation.Nonnull
    public static ImportMetersErrors createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ImportMetersErrors();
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
        deserializerMap.put("error", (n) -> { this.setError(n.getStringValue()); });
        deserializerMap.put("row", (n) -> { this.setRow(n.getDoubleValue()); });
        deserializerMap.put("rowData", (n) -> { this.setRowData(n.getObjectValue(ImportMetersErrorsRowData::createFromDiscriminatorValue)); });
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
     * Gets the rowData property value. The rowData property
     * @return a {@link ImportMetersErrorsRowData}
     */
    @jakarta.annotation.Nullable
    public ImportMetersErrorsRowData getRowData() {
        return this.rowData;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("error", this.getError());
        writer.writeDoubleValue("row", this.getRow());
        writer.writeObjectValue("rowData", this.getRowData());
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
    /**
     * Sets the rowData property value. The rowData property
     * @param value Value to set for the rowData property.
     */
    public void setRowData(@jakarta.annotation.Nullable final ImportMetersErrorsRowData value) {
        this.rowData = value;
    }
}
