package eu.tillor.sdk.generated.orgs.item.invoices.item;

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
public class PutRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The confirmLineRemoval property
     */
    private Boolean confirmLineRemoval;
    /**
     * The items property
     */
    private java.util.List<PutRequestBodyItems> items;
    /**
     * The note property
     */
    private PutRequestBodyNote note;
    /**
     * Instantiates a new {@link PutRequestBody} and sets the default values.
     */
    public PutRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PutRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static PutRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PutRequestBody();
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
     * Gets the confirmLineRemoval property value. The confirmLineRemoval property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConfirmLineRemoval() {
        return this.confirmLineRemoval;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("confirmLineRemoval", (n) -> { this.setConfirmLineRemoval(n.getBooleanValue()); });
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(PutRequestBodyItems::createFromDiscriminatorValue)); });
        deserializerMap.put("note", (n) -> { this.setNote(n.getObjectValue(PutRequestBodyNote::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the items property value. The items property
     * @return a {@link java.util.List<PutRequestBodyItems>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PutRequestBodyItems> getItems() {
        return this.items;
    }
    /**
     * Gets the note property value. The note property
     * @return a {@link PutRequestBodyNote}
     */
    @jakarta.annotation.Nullable
    public PutRequestBodyNote getNote() {
        return this.note;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("confirmLineRemoval", this.getConfirmLineRemoval());
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeObjectValue("note", this.getNote());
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
     * Sets the confirmLineRemoval property value. The confirmLineRemoval property
     * @param value Value to set for the confirmLineRemoval property.
     */
    public void setConfirmLineRemoval(@jakarta.annotation.Nullable final Boolean value) {
        this.confirmLineRemoval = value;
    }
    /**
     * Sets the items property value. The items property
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<PutRequestBodyItems> value) {
        this.items = value;
    }
    /**
     * Sets the note property value. The note property
     * @param value Value to set for the note property.
     */
    public void setNote(@jakarta.annotation.Nullable final PutRequestBodyNote value) {
        this.note = value;
    }
    /**
     * Composed type wrapper for classes {@link PutRequestBodyNoteMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PutRequestBodyNote implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PutRequestBodyNoteMember1}
         */
        private PutRequestBodyNoteMember1 putRequestBodyNoteMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PutRequestBodyNote}
         */
        @jakarta.annotation.Nonnull
        public static PutRequestBodyNote createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PutRequestBodyNote result = new PutRequestBodyNote();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPutRequestBodyNoteMember1(new PutRequestBodyNoteMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPutRequestBodyNoteMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPutRequestBodyNoteMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the PutRequestBody_noteMember1 property value. Composed type representation for type {@link PutRequestBodyNoteMember1}
         * @return a {@link PutRequestBodyNoteMember1}
         */
        @jakarta.annotation.Nullable
        public PutRequestBodyNoteMember1 getPutRequestBodyNoteMember1() {
            return this.putRequestBodyNoteMember1;
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getPutRequestBodyNoteMember1());
            }
        }
        /**
         * Sets the PutRequestBody_noteMember1 property value. Composed type representation for type {@link PutRequestBodyNoteMember1}
         * @param value Value to set for the PutRequestBody_noteMember1 property.
         */
        public void setPutRequestBodyNoteMember1(@jakarta.annotation.Nullable final PutRequestBodyNoteMember1 value) {
            this.putRequestBodyNoteMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
