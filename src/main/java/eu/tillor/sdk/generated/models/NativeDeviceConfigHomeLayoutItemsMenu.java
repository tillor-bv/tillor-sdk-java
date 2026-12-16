package eu.tillor.sdk.generated.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class NativeDeviceConfigHomeLayoutItemsMenu implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The hideAfterSeconds property
     */
    private Double hideAfterSeconds;
    /**
     * The id property
     */
    private String id;
    /**
     * The items property
     */
    private java.util.List<NativeDeviceConfigHomeLayoutItemsMenuItems> items;
    /**
     * The label property
     */
    private String label;
    /**
     * The layout property
     */
    private NativeDeviceConfigHomeLayoutItemsMenuLayout layout;
    /**
     * The size property
     */
    private NativeDeviceConfigHomeLayoutItemsMenuSize size;
    /**
     * The type property
     */
    private String type;
    /**
     * The visibility property
     */
    private NativeDeviceConfigHomeLayoutItemsMenuVisibility visibility;
    /**
     * Instantiates a new {@link NativeDeviceConfigHomeLayoutItemsMenu} and sets the default values.
     */
    public NativeDeviceConfigHomeLayoutItemsMenu() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDeviceConfigHomeLayoutItemsMenu}
     */
    @jakarta.annotation.Nonnull
    public static NativeDeviceConfigHomeLayoutItemsMenu createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDeviceConfigHomeLayoutItemsMenu();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("hideAfterSeconds", (n) -> { this.setHideAfterSeconds(n.getDoubleValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(NativeDeviceConfigHomeLayoutItemsMenuItems::createFromDiscriminatorValue)); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("layout", (n) -> { this.setLayout(n.getEnumValue(NativeDeviceConfigHomeLayoutItemsMenuLayout::forValue)); });
        deserializerMap.put("size", (n) -> { this.setSize(n.getEnumValue(NativeDeviceConfigHomeLayoutItemsMenuSize::forValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("visibility", (n) -> { this.setVisibility(n.getEnumValue(NativeDeviceConfigHomeLayoutItemsMenuVisibility::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the hideAfterSeconds property value. The hideAfterSeconds property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getHideAfterSeconds() {
        return this.hideAfterSeconds;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the items property value. The items property
     * @return a {@link java.util.List<NativeDeviceConfigHomeLayoutItemsMenuItems>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NativeDeviceConfigHomeLayoutItemsMenuItems> getItems() {
        return this.items;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the layout property value. The layout property
     * @return a {@link NativeDeviceConfigHomeLayoutItemsMenuLayout}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigHomeLayoutItemsMenuLayout getLayout() {
        return this.layout;
    }
    /**
     * Gets the size property value. The size property
     * @return a {@link NativeDeviceConfigHomeLayoutItemsMenuSize}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigHomeLayoutItemsMenuSize getSize() {
        return this.size;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Gets the visibility property value. The visibility property
     * @return a {@link NativeDeviceConfigHomeLayoutItemsMenuVisibility}
     */
    @jakarta.annotation.Nullable
    public NativeDeviceConfigHomeLayoutItemsMenuVisibility getVisibility() {
        return this.visibility;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("hideAfterSeconds", this.getHideAfterSeconds());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeStringValue("label", this.getLabel());
        writer.writeEnumValue("layout", this.getLayout());
        writer.writeEnumValue("size", this.getSize());
        writer.writeStringValue("type", this.getType());
        writer.writeEnumValue("visibility", this.getVisibility());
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
     * Sets the hideAfterSeconds property value. The hideAfterSeconds property
     * @param value Value to set for the hideAfterSeconds property.
     */
    public void setHideAfterSeconds(@jakarta.annotation.Nullable final Double value) {
        this.hideAfterSeconds = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the items property value. The items property
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<NativeDeviceConfigHomeLayoutItemsMenuItems> value) {
        this.items = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the layout property value. The layout property
     * @param value Value to set for the layout property.
     */
    public void setLayout(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMenuLayout value) {
        this.layout = value;
    }
    /**
     * Sets the size property value. The size property
     * @param value Value to set for the size property.
     */
    public void setSize(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMenuSize value) {
        this.size = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Sets the visibility property value. The visibility property
     * @param value Value to set for the visibility property.
     */
    public void setVisibility(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMenuVisibility value) {
        this.visibility = value;
    }
    /**
     * Composed type wrapper for classes {@link NativeDeviceConfigHomeLayoutItemsItemsAction}, {@link NativeDeviceConfigHomeLayoutItemsItemsLink}, {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember1}, {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember2}, {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember3}, {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember4}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDeviceConfigHomeLayoutItemsMenuItems implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsItemsAction}
         */
        private NativeDeviceConfigHomeLayoutItemsItemsAction nativeDeviceConfigHomeLayoutItemsItemsAction;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsItemsLink}
         */
        private NativeDeviceConfigHomeLayoutItemsItemsLink nativeDeviceConfigHomeLayoutItemsItemsLink;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember1}
         */
        private NativeDeviceConfigHomeLayoutItemsMenuItemsMember1 nativeDeviceConfigHomeLayoutItemsMenuItemsMember1;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember2}
         */
        private NativeDeviceConfigHomeLayoutItemsMenuItemsMember2 nativeDeviceConfigHomeLayoutItemsMenuItemsMember2;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember3}
         */
        private NativeDeviceConfigHomeLayoutItemsMenuItemsMember3 nativeDeviceConfigHomeLayoutItemsMenuItemsMember3;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember4}
         */
        private NativeDeviceConfigHomeLayoutItemsMenuItemsMember4 nativeDeviceConfigHomeLayoutItemsMenuItemsMember4;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMenuItems}
         */
        @jakarta.annotation.Nonnull
        public static NativeDeviceConfigHomeLayoutItemsMenuItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDeviceConfigHomeLayoutItemsMenuItems result = new NativeDeviceConfigHomeLayoutItemsMenuItems();
            result.setNativeDeviceConfigHomeLayoutItemsItemsAction(new NativeDeviceConfigHomeLayoutItemsItemsAction());
            result.setNativeDeviceConfigHomeLayoutItemsItemsLink(new NativeDeviceConfigHomeLayoutItemsItemsLink());
            result.setNativeDeviceConfigHomeLayoutItemsMenuItemsMember1(new NativeDeviceConfigHomeLayoutItemsMenuItemsMember1());
            result.setNativeDeviceConfigHomeLayoutItemsMenuItemsMember2(new NativeDeviceConfigHomeLayoutItemsMenuItemsMember2());
            result.setNativeDeviceConfigHomeLayoutItemsMenuItemsMember3(new NativeDeviceConfigHomeLayoutItemsMenuItemsMember3());
            result.setNativeDeviceConfigHomeLayoutItemsMenuItemsMember4(new NativeDeviceConfigHomeLayoutItemsMenuItemsMember4());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDeviceConfigHomeLayoutItemsItemsAction() != null || this.getNativeDeviceConfigHomeLayoutItemsItemsLink() != null || this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember1() != null || this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember2() != null || this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember3() != null || this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember4() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDeviceConfigHomeLayoutItemsItemsAction(), this.getNativeDeviceConfigHomeLayoutItemsItemsLink(), this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember1(), this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember2(), this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember3(), this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember4());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDeviceConfigHomeLayoutItemsItemsAction property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsItemsAction}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsItemsAction}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsItemsAction getNativeDeviceConfigHomeLayoutItemsItemsAction() {
            return this.nativeDeviceConfigHomeLayoutItemsItemsAction;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayoutItemsItemsLink property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsItemsLink}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsItemsLink}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsItemsLink getNativeDeviceConfigHomeLayoutItemsItemsLink() {
            return this.nativeDeviceConfigHomeLayoutItemsItemsLink;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember1 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember1}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMenuItemsMember1 getNativeDeviceConfigHomeLayoutItemsMenuItemsMember1() {
            return this.nativeDeviceConfigHomeLayoutItemsMenuItemsMember1;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember2 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember2}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember2}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMenuItemsMember2 getNativeDeviceConfigHomeLayoutItemsMenuItemsMember2() {
            return this.nativeDeviceConfigHomeLayoutItemsMenuItemsMember2;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember3 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember3}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember3}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMenuItemsMember3 getNativeDeviceConfigHomeLayoutItemsMenuItemsMember3() {
            return this.nativeDeviceConfigHomeLayoutItemsMenuItemsMember3;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember4 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember4}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember4}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMenuItemsMember4 getNativeDeviceConfigHomeLayoutItemsMenuItemsMember4() {
            return this.nativeDeviceConfigHomeLayoutItemsMenuItemsMember4;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getNativeDeviceConfigHomeLayoutItemsItemsAction(), this.getNativeDeviceConfigHomeLayoutItemsItemsLink(), this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember1(), this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember2(), this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember3(), this.getNativeDeviceConfigHomeLayoutItemsMenuItemsMember4());
        }
        /**
         * Sets the NativeDeviceConfigHomeLayoutItemsItemsAction property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsItemsAction}
         * @param value Value to set for the NativeDeviceConfigHomeLayoutItemsItemsAction property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsItemsAction(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsItemsAction value) {
            this.nativeDeviceConfigHomeLayoutItemsItemsAction = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayoutItemsItemsLink property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsItemsLink}
         * @param value Value to set for the NativeDeviceConfigHomeLayoutItemsItemsLink property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsItemsLink(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsItemsLink value) {
            this.nativeDeviceConfigHomeLayoutItemsItemsLink = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember1 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember1}
         * @param value Value to set for the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember1 property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMenuItemsMember1(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMenuItemsMember1 value) {
            this.nativeDeviceConfigHomeLayoutItemsMenuItemsMember1 = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember2 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember2}
         * @param value Value to set for the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember2 property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMenuItemsMember2(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMenuItemsMember2 value) {
            this.nativeDeviceConfigHomeLayoutItemsMenuItemsMember2 = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember3 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember3}
         * @param value Value to set for the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember3 property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMenuItemsMember3(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMenuItemsMember3 value) {
            this.nativeDeviceConfigHomeLayoutItemsMenuItemsMember3 = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember4 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenuItemsMember4}
         * @param value Value to set for the NativeDeviceConfigHomeLayoutItemsMenu_itemsMember4 property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMenuItemsMember4(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMenuItemsMember4 value) {
            this.nativeDeviceConfigHomeLayoutItemsMenuItemsMember4 = value;
        }
    }
}
