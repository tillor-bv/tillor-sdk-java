package eu.tillor.sdk.generated.orgs.item.occupations.extenddraftinvoices;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ExtendDraftInvoicesPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The includeConsumption property
     */
    private Boolean includeConsumption;
    /**
     * The occupationIds property
     */
    private java.util.List<String> occupationIds;
    /**
     * Instantiates a new {@link ExtendDraftInvoicesPostRequestBody} and sets the default values.
     */
    public ExtendDraftInvoicesPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
        this.setIncludeConsumption(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ExtendDraftInvoicesPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static ExtendDraftInvoicesPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ExtendDraftInvoicesPostRequestBody();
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
        deserializerMap.put("includeConsumption", (n) -> { this.setIncludeConsumption(n.getBooleanValue()); });
        deserializerMap.put("occupationIds", (n) -> { this.setOccupationIds(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the includeConsumption property value. The includeConsumption property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIncludeConsumption() {
        return this.includeConsumption;
    }
    /**
     * Gets the occupationIds property value. The occupationIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getOccupationIds() {
        return this.occupationIds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("includeConsumption", this.getIncludeConsumption());
        writer.writeCollectionOfPrimitiveValues("occupationIds", this.getOccupationIds());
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
     * Sets the includeConsumption property value. The includeConsumption property
     * @param value Value to set for the includeConsumption property.
     */
    public void setIncludeConsumption(@jakarta.annotation.Nullable final Boolean value) {
        this.includeConsumption = value;
    }
    /**
     * Sets the occupationIds property value. The occupationIds property
     * @param value Value to set for the occupationIds property.
     */
    public void setOccupationIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.occupationIds = value;
    }
}
