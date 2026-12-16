package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PeppolDirectoryMatch implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The docTypes property
     */
    private java.util.List<PeppolDirectoryMatchDocTypes> docTypes;
    /**
     * The entities property
     */
    private java.util.List<PeppolDirectoryEntity> entities;
    /**
     * The participantID property
     */
    private PeppolDirectoryMatchParticipantID participantID;
    /**
     * Instantiates a new {@link PeppolDirectoryMatch} and sets the default values.
     */
    public PeppolDirectoryMatch() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PeppolDirectoryMatch}
     */
    @jakarta.annotation.Nonnull
    public static PeppolDirectoryMatch createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PeppolDirectoryMatch();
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
     * Gets the docTypes property value. The docTypes property
     * @return a {@link java.util.List<PeppolDirectoryMatchDocTypes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PeppolDirectoryMatchDocTypes> getDocTypes() {
        return this.docTypes;
    }
    /**
     * Gets the entities property value. The entities property
     * @return a {@link java.util.List<PeppolDirectoryEntity>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PeppolDirectoryEntity> getEntities() {
        return this.entities;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("docTypes", (n) -> { this.setDocTypes(n.getCollectionOfObjectValues(PeppolDirectoryMatchDocTypes::createFromDiscriminatorValue)); });
        deserializerMap.put("entities", (n) -> { this.setEntities(n.getCollectionOfObjectValues(PeppolDirectoryEntity::createFromDiscriminatorValue)); });
        deserializerMap.put("participantID", (n) -> { this.setParticipantID(n.getObjectValue(PeppolDirectoryMatchParticipantID::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the participantID property value. The participantID property
     * @return a {@link PeppolDirectoryMatchParticipantID}
     */
    @jakarta.annotation.Nullable
    public PeppolDirectoryMatchParticipantID getParticipantID() {
        return this.participantID;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("docTypes", this.getDocTypes());
        writer.writeCollectionOfObjectValues("entities", this.getEntities());
        writer.writeObjectValue("participantID", this.getParticipantID());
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
     * Sets the docTypes property value. The docTypes property
     * @param value Value to set for the docTypes property.
     */
    public void setDocTypes(@jakarta.annotation.Nullable final java.util.List<PeppolDirectoryMatchDocTypes> value) {
        this.docTypes = value;
    }
    /**
     * Sets the entities property value. The entities property
     * @param value Value to set for the entities property.
     */
    public void setEntities(@jakarta.annotation.Nullable final java.util.List<PeppolDirectoryEntity> value) {
        this.entities = value;
    }
    /**
     * Sets the participantID property value. The participantID property
     * @param value Value to set for the participantID property.
     */
    public void setParticipantID(@jakarta.annotation.Nullable final PeppolDirectoryMatchParticipantID value) {
        this.participantID = value;
    }
}
