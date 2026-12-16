package eu.tillor.sdk.generated.account.me;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class MeGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The session property
     */
    private MeGetResponseSession session;
    /**
     * The user property
     */
    private MeGetResponseUser user;
    /**
     * Instantiates a new {@link MeGetResponse} and sets the default values.
     */
    public MeGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link MeGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static MeGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new MeGetResponse();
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
        deserializerMap.put("session", (n) -> { this.setSession(n.getObjectValue(MeGetResponseSession::createFromDiscriminatorValue)); });
        deserializerMap.put("user", (n) -> { this.setUser(n.getObjectValue(MeGetResponseUser::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the session property value. The session property
     * @return a {@link MeGetResponseSession}
     */
    @jakarta.annotation.Nullable
    public MeGetResponseSession getSession() {
        return this.session;
    }
    /**
     * Gets the user property value. The user property
     * @return a {@link MeGetResponseUser}
     */
    @jakarta.annotation.Nullable
    public MeGetResponseUser getUser() {
        return this.user;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("session", this.getSession());
        writer.writeObjectValue("user", this.getUser());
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
     * Sets the session property value. The session property
     * @param value Value to set for the session property.
     */
    public void setSession(@jakarta.annotation.Nullable final MeGetResponseSession value) {
        this.session = value;
    }
    /**
     * Sets the user property value. The user property
     * @param value Value to set for the user property.
     */
    public void setUser(@jakarta.annotation.Nullable final MeGetResponseUser value) {
        this.user = value;
    }
}
