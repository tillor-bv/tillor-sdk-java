package eu.tillor.sdk.generated.orgs.item.automations.testcontext;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class TestContextPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The eventKey property
     */
    private String eventKey;
    /**
     * The records property
     */
    private TestContextPostRequestBodyRecords records;
    /**
     * Instantiates a new {@link TestContextPostRequestBody} and sets the default values.
     */
    public TestContextPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link TestContextPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static TestContextPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new TestContextPostRequestBody();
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
     * Gets the eventKey property value. The eventKey property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEventKey() {
        return this.eventKey;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("eventKey", (n) -> { this.setEventKey(n.getStringValue()); });
        deserializerMap.put("records", (n) -> { this.setRecords(n.getObjectValue(TestContextPostRequestBodyRecords::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the records property value. The records property
     * @return a {@link TestContextPostRequestBodyRecords}
     */
    @jakarta.annotation.Nullable
    public TestContextPostRequestBodyRecords getRecords() {
        return this.records;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("eventKey", this.getEventKey());
        writer.writeObjectValue("records", this.getRecords());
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
     * Sets the eventKey property value. The eventKey property
     * @param value Value to set for the eventKey property.
     */
    public void setEventKey(@jakarta.annotation.Nullable final String value) {
        this.eventKey = value;
    }
    /**
     * Sets the records property value. The records property
     * @param value Value to set for the records property.
     */
    public void setRecords(@jakarta.annotation.Nullable final TestContextPostRequestBodyRecords value) {
        this.records = value;
    }
}
