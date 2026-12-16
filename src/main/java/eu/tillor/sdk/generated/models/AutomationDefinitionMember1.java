package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomationDefinitionMember1 implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The edges property
     */
    private java.util.List<AutomationDefinitionMember1Edges> edges;
    /**
     * The nodes property
     */
    private java.util.List<AutomationDefinitionMember1Nodes> nodes;
    /**
     * The notes property
     */
    private java.util.List<AutomationDefinitionMember1Notes> notes;
    /**
     * Instantiates a new {@link AutomationDefinitionMember1} and sets the default values.
     */
    public AutomationDefinitionMember1() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomationDefinitionMember1}
     */
    @jakarta.annotation.Nonnull
    public static AutomationDefinitionMember1 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomationDefinitionMember1();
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
     * Gets the edges property value. The edges property
     * @return a {@link java.util.List<AutomationDefinitionMember1Edges>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationDefinitionMember1Edges> getEdges() {
        return this.edges;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("edges", (n) -> { this.setEdges(n.getCollectionOfObjectValues(AutomationDefinitionMember1Edges::createFromDiscriminatorValue)); });
        deserializerMap.put("nodes", (n) -> { this.setNodes(n.getCollectionOfObjectValues(AutomationDefinitionMember1Nodes::createFromDiscriminatorValue)); });
        deserializerMap.put("notes", (n) -> { this.setNotes(n.getCollectionOfObjectValues(AutomationDefinitionMember1Notes::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the nodes property value. The nodes property
     * @return a {@link java.util.List<AutomationDefinitionMember1Nodes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationDefinitionMember1Nodes> getNodes() {
        return this.nodes;
    }
    /**
     * Gets the notes property value. The notes property
     * @return a {@link java.util.List<AutomationDefinitionMember1Notes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<AutomationDefinitionMember1Notes> getNotes() {
        return this.notes;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("edges", this.getEdges());
        writer.writeCollectionOfObjectValues("nodes", this.getNodes());
        writer.writeCollectionOfObjectValues("notes", this.getNotes());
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
     * Sets the edges property value. The edges property
     * @param value Value to set for the edges property.
     */
    public void setEdges(@jakarta.annotation.Nullable final java.util.List<AutomationDefinitionMember1Edges> value) {
        this.edges = value;
    }
    /**
     * Sets the nodes property value. The nodes property
     * @param value Value to set for the nodes property.
     */
    public void setNodes(@jakarta.annotation.Nullable final java.util.List<AutomationDefinitionMember1Nodes> value) {
        this.nodes = value;
    }
    /**
     * Sets the notes property value. The notes property
     * @param value Value to set for the notes property.
     */
    public void setNotes(@jakarta.annotation.Nullable final java.util.List<AutomationDefinitionMember1Notes> value) {
        this.notes = value;
    }
}
