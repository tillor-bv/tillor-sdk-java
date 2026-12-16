package eu.tillor.sdk.generated.orgs.item.customers.item.keyinfo;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class KeyInfoGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The alarmedMeters property
     */
    private java.util.List<KeyInfoGetResponseAlarmedMeters> alarmedMeters;
    /**
     * The upcomingReservations property
     */
    private java.util.List<KeyInfoGetResponseUpcomingReservations> upcomingReservations;
    /**
     * Instantiates a new {@link KeyInfoGetResponse} and sets the default values.
     */
    public KeyInfoGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link KeyInfoGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static KeyInfoGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new KeyInfoGetResponse();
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
     * Gets the alarmedMeters property value. The alarmedMeters property
     * @return a {@link java.util.List<KeyInfoGetResponseAlarmedMeters>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<KeyInfoGetResponseAlarmedMeters> getAlarmedMeters() {
        return this.alarmedMeters;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("alarmedMeters", (n) -> { this.setAlarmedMeters(n.getCollectionOfObjectValues(KeyInfoGetResponseAlarmedMeters::createFromDiscriminatorValue)); });
        deserializerMap.put("upcomingReservations", (n) -> { this.setUpcomingReservations(n.getCollectionOfObjectValues(KeyInfoGetResponseUpcomingReservations::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the upcomingReservations property value. The upcomingReservations property
     * @return a {@link java.util.List<KeyInfoGetResponseUpcomingReservations>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<KeyInfoGetResponseUpcomingReservations> getUpcomingReservations() {
        return this.upcomingReservations;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("alarmedMeters", this.getAlarmedMeters());
        writer.writeCollectionOfObjectValues("upcomingReservations", this.getUpcomingReservations());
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
     * Sets the alarmedMeters property value. The alarmedMeters property
     * @param value Value to set for the alarmedMeters property.
     */
    public void setAlarmedMeters(@jakarta.annotation.Nullable final java.util.List<KeyInfoGetResponseAlarmedMeters> value) {
        this.alarmedMeters = value;
    }
    /**
     * Sets the upcomingReservations property value. The upcomingReservations property
     * @param value Value to set for the upcomingReservations property.
     */
    public void setUpcomingReservations(@jakarta.annotation.Nullable final java.util.List<KeyInfoGetResponseUpcomingReservations> value) {
        this.upcomingReservations = value;
    }
}
