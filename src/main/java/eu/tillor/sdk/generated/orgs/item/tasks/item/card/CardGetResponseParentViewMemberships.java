package eu.tillor.sdk.generated.orgs.item.tasks.item.card;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CardGetResponseParentViewMemberships implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The view property
     */
    private CardGetResponseParentViewMembershipsView view;
    /**
     * The viewId property
     */
    private String viewId;
    /**
     * Instantiates a new {@link CardGetResponseParentViewMemberships} and sets the default values.
     */
    public CardGetResponseParentViewMemberships() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CardGetResponseParentViewMemberships}
     */
    @jakarta.annotation.Nonnull
    public static CardGetResponseParentViewMemberships createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CardGetResponseParentViewMemberships();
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
        deserializerMap.put("view", (n) -> { this.setView(n.getObjectValue(CardGetResponseParentViewMembershipsView::createFromDiscriminatorValue)); });
        deserializerMap.put("viewId", (n) -> { this.setViewId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the view property value. The view property
     * @return a {@link CardGetResponseParentViewMembershipsView}
     */
    @jakarta.annotation.Nullable
    public CardGetResponseParentViewMembershipsView getView() {
        return this.view;
    }
    /**
     * Gets the viewId property value. The viewId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getViewId() {
        return this.viewId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("view", this.getView());
        writer.writeStringValue("viewId", this.getViewId());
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
     * Sets the view property value. The view property
     * @param value Value to set for the view property.
     */
    public void setView(@jakarta.annotation.Nullable final CardGetResponseParentViewMembershipsView value) {
        this.view = value;
    }
    /**
     * Sets the viewId property value. The viewId property
     * @param value Value to set for the viewId property.
     */
    public void setViewId(@jakarta.annotation.Nullable final String value) {
        this.viewId = value;
    }
}
