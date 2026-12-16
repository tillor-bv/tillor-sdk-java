package eu.tillor.sdk.generated.orgs.item.whatsappnotificationdeliveries;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import eu.tillor.sdk.generated.models.PaginationMeta;
import eu.tillor.sdk.generated.models.WhatsAppNotificationDeliveryWithNotificationDelivery;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhatsappNotificationDeliveriesGetResponse implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The items property
     */
    private java.util.List<WhatsAppNotificationDeliveryWithNotificationDelivery> items;
    /**
     * The meta property
     */
    private PaginationMeta meta;
    /**
     * Instantiates a new {@link WhatsappNotificationDeliveriesGetResponse} and sets the default values.
     */
    public WhatsappNotificationDeliveriesGetResponse() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhatsappNotificationDeliveriesGetResponse}
     */
    @jakarta.annotation.Nonnull
    public static WhatsappNotificationDeliveriesGetResponse createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhatsappNotificationDeliveriesGetResponse();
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
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(WhatsAppNotificationDeliveryWithNotificationDelivery::createFromDiscriminatorValue)); });
        deserializerMap.put("meta", (n) -> { this.setMeta(n.getObjectValue(PaginationMeta::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the items property value. The items property
     * @return a {@link java.util.List<WhatsAppNotificationDeliveryWithNotificationDelivery>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<WhatsAppNotificationDeliveryWithNotificationDelivery> getItems() {
        return this.items;
    }
    /**
     * Gets the meta property value. The meta property
     * @return a {@link PaginationMeta}
     */
    @jakarta.annotation.Nullable
    public PaginationMeta getMeta() {
        return this.meta;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeObjectValue("meta", this.getMeta());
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
     * Sets the items property value. The items property
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<WhatsAppNotificationDeliveryWithNotificationDelivery> value) {
        this.items = value;
    }
    /**
     * Sets the meta property value. The meta property
     * @param value Value to set for the meta property.
     */
    public void setMeta(@jakarta.annotation.Nullable final PaginationMeta value) {
        this.meta = value;
    }
}
