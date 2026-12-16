package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ConflictErrorData extends TillorErrorData implements Parsable {
    /**
     * The conflictingCustomer property
     */
    private ConflictErrorDataConflictingCustomer conflictingCustomer;
    /**
     * The violations property
     */
    private java.util.List<ConflictErrorDataViolations> violations;
    /**
     * Instantiates a new {@link ConflictErrorData} and sets the default values.
     */
    public ConflictErrorData() {
        super();
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ConflictErrorData}
     */
    @jakarta.annotation.Nonnull
    public static ConflictErrorData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ConflictErrorData();
    }
    /**
     * Gets the conflictingCustomer property value. The conflictingCustomer property
     * @return a {@link ConflictErrorDataConflictingCustomer}
     */
    @jakarta.annotation.Nullable
    public ConflictErrorDataConflictingCustomer getConflictingCustomer() {
        return this.conflictingCustomer;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(super.getFieldDeserializers());
        deserializerMap.put("conflictingCustomer", (n) -> { this.setConflictingCustomer(n.getObjectValue(ConflictErrorDataConflictingCustomer::createFromDiscriminatorValue)); });
        deserializerMap.put("violations", (n) -> { this.setViolations(n.getCollectionOfObjectValues(ConflictErrorDataViolations::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the violations property value. The violations property
     * @return a {@link java.util.List<ConflictErrorDataViolations>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ConflictErrorDataViolations> getViolations() {
        return this.violations;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        super.serialize(writer);
        writer.writeObjectValue("conflictingCustomer", this.getConflictingCustomer());
        writer.writeCollectionOfObjectValues("violations", this.getViolations());
    }
    /**
     * Sets the conflictingCustomer property value. The conflictingCustomer property
     * @param value Value to set for the conflictingCustomer property.
     */
    public void setConflictingCustomer(@jakarta.annotation.Nullable final ConflictErrorDataConflictingCustomer value) {
        this.conflictingCustomer = value;
    }
    /**
     * Sets the violations property value. The violations property
     * @param value Value to set for the violations property.
     */
    public void setViolations(@jakarta.annotation.Nullable final java.util.List<ConflictErrorDataViolations> value) {
        this.violations = value;
    }
}
