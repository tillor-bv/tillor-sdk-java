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
public class NativeDeviceConfigHomeLayout implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The items property
     */
    private java.util.List<NativeDeviceConfigHomeLayoutItems> items;
    /**
     * The version property
     */
    private Double version;
    /**
     * Instantiates a new {@link NativeDeviceConfigHomeLayout} and sets the default values.
     */
    public NativeDeviceConfigHomeLayout() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link NativeDeviceConfigHomeLayout}
     */
    @jakarta.annotation.Nonnull
    public static NativeDeviceConfigHomeLayout createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new NativeDeviceConfigHomeLayout();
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
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(NativeDeviceConfigHomeLayoutItems::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the items property value. The items property
     * @return a {@link java.util.List<NativeDeviceConfigHomeLayoutItems>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<NativeDeviceConfigHomeLayoutItems> getItems() {
        return this.items;
    }
    /**
     * Gets the version property value. The version property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getVersion() {
        return this.version;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeDoubleValue("version", this.getVersion());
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
    public void setItems(@jakarta.annotation.Nullable final java.util.List<NativeDeviceConfigHomeLayoutItems> value) {
        this.items = value;
    }
    /**
     * Sets the version property value. The version property
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final Double value) {
        this.version = value;
    }
    /**
     * Composed type wrapper for classes {@link NativeDeviceConfigHomeLayoutItemsAction}, {@link NativeDeviceConfigHomeLayoutItemsLink}, {@link NativeDeviceConfigHomeLayoutItemsMember1}, {@link NativeDeviceConfigHomeLayoutItemsMember2}, {@link NativeDeviceConfigHomeLayoutItemsMember3}, {@link NativeDeviceConfigHomeLayoutItemsMember4}, {@link NativeDeviceConfigHomeLayoutItemsMember5}, {@link NativeDeviceConfigHomeLayoutItemsMember6}, {@link NativeDeviceConfigHomeLayoutItemsMenu}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class NativeDeviceConfigHomeLayoutItems implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsAction}
         */
        private NativeDeviceConfigHomeLayoutItemsAction nativeDeviceConfigHomeLayoutItemsAction;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsLink}
         */
        private NativeDeviceConfigHomeLayoutItemsLink nativeDeviceConfigHomeLayoutItemsLink;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember1}
         */
        private NativeDeviceConfigHomeLayoutItemsMember1 nativeDeviceConfigHomeLayoutItemsMember1;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember2}
         */
        private NativeDeviceConfigHomeLayoutItemsMember2 nativeDeviceConfigHomeLayoutItemsMember2;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember3}
         */
        private NativeDeviceConfigHomeLayoutItemsMember3 nativeDeviceConfigHomeLayoutItemsMember3;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember4}
         */
        private NativeDeviceConfigHomeLayoutItemsMember4 nativeDeviceConfigHomeLayoutItemsMember4;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember5}
         */
        private NativeDeviceConfigHomeLayoutItemsMember5 nativeDeviceConfigHomeLayoutItemsMember5;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember6}
         */
        private NativeDeviceConfigHomeLayoutItemsMember6 nativeDeviceConfigHomeLayoutItemsMember6;
        /**
         * Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenu}
         */
        private NativeDeviceConfigHomeLayoutItemsMenu nativeDeviceConfigHomeLayoutItemsMenu;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link NativeDeviceConfigHomeLayoutItems}
         */
        @jakarta.annotation.Nonnull
        public static NativeDeviceConfigHomeLayoutItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final NativeDeviceConfigHomeLayoutItems result = new NativeDeviceConfigHomeLayoutItems();
            result.setNativeDeviceConfigHomeLayoutItemsAction(new NativeDeviceConfigHomeLayoutItemsAction());
            result.setNativeDeviceConfigHomeLayoutItemsLink(new NativeDeviceConfigHomeLayoutItemsLink());
            result.setNativeDeviceConfigHomeLayoutItemsMember1(new NativeDeviceConfigHomeLayoutItemsMember1());
            result.setNativeDeviceConfigHomeLayoutItemsMember2(new NativeDeviceConfigHomeLayoutItemsMember2());
            result.setNativeDeviceConfigHomeLayoutItemsMember3(new NativeDeviceConfigHomeLayoutItemsMember3());
            result.setNativeDeviceConfigHomeLayoutItemsMember4(new NativeDeviceConfigHomeLayoutItemsMember4());
            result.setNativeDeviceConfigHomeLayoutItemsMember5(new NativeDeviceConfigHomeLayoutItemsMember5());
            result.setNativeDeviceConfigHomeLayoutItemsMember6(new NativeDeviceConfigHomeLayoutItemsMember6());
            result.setNativeDeviceConfigHomeLayoutItemsMenu(new NativeDeviceConfigHomeLayoutItemsMenu());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getNativeDeviceConfigHomeLayoutItemsAction() != null || this.getNativeDeviceConfigHomeLayoutItemsLink() != null || this.getNativeDeviceConfigHomeLayoutItemsMember1() != null || this.getNativeDeviceConfigHomeLayoutItemsMember2() != null || this.getNativeDeviceConfigHomeLayoutItemsMember3() != null || this.getNativeDeviceConfigHomeLayoutItemsMember4() != null || this.getNativeDeviceConfigHomeLayoutItemsMember5() != null || this.getNativeDeviceConfigHomeLayoutItemsMember6() != null || this.getNativeDeviceConfigHomeLayoutItemsMenu() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getNativeDeviceConfigHomeLayoutItemsAction(), this.getNativeDeviceConfigHomeLayoutItemsLink(), this.getNativeDeviceConfigHomeLayoutItemsMember1(), this.getNativeDeviceConfigHomeLayoutItemsMember2(), this.getNativeDeviceConfigHomeLayoutItemsMember3(), this.getNativeDeviceConfigHomeLayoutItemsMember4(), this.getNativeDeviceConfigHomeLayoutItemsMember5(), this.getNativeDeviceConfigHomeLayoutItemsMember6(), this.getNativeDeviceConfigHomeLayoutItemsMenu());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the NativeDeviceConfigHomeLayoutItemsAction property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsAction}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsAction}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsAction getNativeDeviceConfigHomeLayoutItemsAction() {
            return this.nativeDeviceConfigHomeLayoutItemsAction;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayoutItemsLink property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsLink}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsLink}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsLink getNativeDeviceConfigHomeLayoutItemsLink() {
            return this.nativeDeviceConfigHomeLayoutItemsLink;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayout_itemsMember1 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember1}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMember1}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMember1 getNativeDeviceConfigHomeLayoutItemsMember1() {
            return this.nativeDeviceConfigHomeLayoutItemsMember1;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayout_itemsMember2 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember2}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMember2}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMember2 getNativeDeviceConfigHomeLayoutItemsMember2() {
            return this.nativeDeviceConfigHomeLayoutItemsMember2;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayout_itemsMember3 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember3}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMember3}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMember3 getNativeDeviceConfigHomeLayoutItemsMember3() {
            return this.nativeDeviceConfigHomeLayoutItemsMember3;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayout_itemsMember4 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember4}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMember4}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMember4 getNativeDeviceConfigHomeLayoutItemsMember4() {
            return this.nativeDeviceConfigHomeLayoutItemsMember4;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayout_itemsMember5 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember5}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMember5}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMember5 getNativeDeviceConfigHomeLayoutItemsMember5() {
            return this.nativeDeviceConfigHomeLayoutItemsMember5;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayout_itemsMember6 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember6}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMember6}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMember6 getNativeDeviceConfigHomeLayoutItemsMember6() {
            return this.nativeDeviceConfigHomeLayoutItemsMember6;
        }
        /**
         * Gets the NativeDeviceConfigHomeLayoutItemsMenu property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenu}
         * @return a {@link NativeDeviceConfigHomeLayoutItemsMenu}
         */
        @jakarta.annotation.Nullable
        public NativeDeviceConfigHomeLayoutItemsMenu getNativeDeviceConfigHomeLayoutItemsMenu() {
            return this.nativeDeviceConfigHomeLayoutItemsMenu;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getNativeDeviceConfigHomeLayoutItemsAction(), this.getNativeDeviceConfigHomeLayoutItemsLink(), this.getNativeDeviceConfigHomeLayoutItemsMember1(), this.getNativeDeviceConfigHomeLayoutItemsMember2(), this.getNativeDeviceConfigHomeLayoutItemsMember3(), this.getNativeDeviceConfigHomeLayoutItemsMember4(), this.getNativeDeviceConfigHomeLayoutItemsMember5(), this.getNativeDeviceConfigHomeLayoutItemsMember6(), this.getNativeDeviceConfigHomeLayoutItemsMenu());
        }
        /**
         * Sets the NativeDeviceConfigHomeLayoutItemsAction property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsAction}
         * @param value Value to set for the NativeDeviceConfigHomeLayoutItemsAction property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsAction(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsAction value) {
            this.nativeDeviceConfigHomeLayoutItemsAction = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayoutItemsLink property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsLink}
         * @param value Value to set for the NativeDeviceConfigHomeLayoutItemsLink property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsLink(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsLink value) {
            this.nativeDeviceConfigHomeLayoutItemsLink = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayout_itemsMember1 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember1}
         * @param value Value to set for the NativeDeviceConfigHomeLayout_itemsMember1 property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMember1(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMember1 value) {
            this.nativeDeviceConfigHomeLayoutItemsMember1 = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayout_itemsMember2 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember2}
         * @param value Value to set for the NativeDeviceConfigHomeLayout_itemsMember2 property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMember2(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMember2 value) {
            this.nativeDeviceConfigHomeLayoutItemsMember2 = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayout_itemsMember3 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember3}
         * @param value Value to set for the NativeDeviceConfigHomeLayout_itemsMember3 property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMember3(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMember3 value) {
            this.nativeDeviceConfigHomeLayoutItemsMember3 = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayout_itemsMember4 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember4}
         * @param value Value to set for the NativeDeviceConfigHomeLayout_itemsMember4 property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMember4(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMember4 value) {
            this.nativeDeviceConfigHomeLayoutItemsMember4 = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayout_itemsMember5 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember5}
         * @param value Value to set for the NativeDeviceConfigHomeLayout_itemsMember5 property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMember5(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMember5 value) {
            this.nativeDeviceConfigHomeLayoutItemsMember5 = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayout_itemsMember6 property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMember6}
         * @param value Value to set for the NativeDeviceConfigHomeLayout_itemsMember6 property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMember6(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMember6 value) {
            this.nativeDeviceConfigHomeLayoutItemsMember6 = value;
        }
        /**
         * Sets the NativeDeviceConfigHomeLayoutItemsMenu property value. Composed type representation for type {@link NativeDeviceConfigHomeLayoutItemsMenu}
         * @param value Value to set for the NativeDeviceConfigHomeLayoutItemsMenu property.
         */
        public void setNativeDeviceConfigHomeLayoutItemsMenu(@jakarta.annotation.Nullable final NativeDeviceConfigHomeLayoutItemsMenu value) {
            this.nativeDeviceConfigHomeLayoutItemsMenu = value;
        }
    }
}
