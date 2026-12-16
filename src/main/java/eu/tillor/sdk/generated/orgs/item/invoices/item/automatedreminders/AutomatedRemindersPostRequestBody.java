package eu.tillor.sdk.generated.orgs.item.invoices.item.automatedreminders;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AutomatedRemindersPostRequestBody implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The excludeFromAutomatedReminders property
     */
    private Boolean excludeFromAutomatedReminders;
    /**
     * The excludeFromAutomatedRemindersUntil property
     */
    private AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntil excludeFromAutomatedRemindersUntil;
    /**
     * Instantiates a new {@link AutomatedRemindersPostRequestBody} and sets the default values.
     */
    public AutomatedRemindersPostRequestBody() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AutomatedRemindersPostRequestBody}
     */
    @jakarta.annotation.Nonnull
    public static AutomatedRemindersPostRequestBody createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AutomatedRemindersPostRequestBody();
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
     * Gets the excludeFromAutomatedReminders property value. The excludeFromAutomatedReminders property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getExcludeFromAutomatedReminders() {
        return this.excludeFromAutomatedReminders;
    }
    /**
     * Gets the excludeFromAutomatedRemindersUntil property value. The excludeFromAutomatedRemindersUntil property
     * @return a {@link AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntil}
     */
    @jakarta.annotation.Nullable
    public AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntil getExcludeFromAutomatedRemindersUntil() {
        return this.excludeFromAutomatedRemindersUntil;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("excludeFromAutomatedReminders", (n) -> { this.setExcludeFromAutomatedReminders(n.getBooleanValue()); });
        deserializerMap.put("excludeFromAutomatedRemindersUntil", (n) -> { this.setExcludeFromAutomatedRemindersUntil(n.getObjectValue(AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntil::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("excludeFromAutomatedReminders", this.getExcludeFromAutomatedReminders());
        writer.writeObjectValue("excludeFromAutomatedRemindersUntil", this.getExcludeFromAutomatedRemindersUntil());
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
     * Sets the excludeFromAutomatedReminders property value. The excludeFromAutomatedReminders property
     * @param value Value to set for the excludeFromAutomatedReminders property.
     */
    public void setExcludeFromAutomatedReminders(@jakarta.annotation.Nullable final Boolean value) {
        this.excludeFromAutomatedReminders = value;
    }
    /**
     * Sets the excludeFromAutomatedRemindersUntil property value. The excludeFromAutomatedRemindersUntil property
     * @param value Value to set for the excludeFromAutomatedRemindersUntil property.
     */
    public void setExcludeFromAutomatedRemindersUntil(@jakarta.annotation.Nullable final AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntil value) {
        this.excludeFromAutomatedRemindersUntil = value;
    }
    /**
     * Composed type wrapper for classes {@link AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1}, {@link LocalDate}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntil implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1}
         */
        private AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1 automatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1;
        /**
         * Composed type representation for type {@link LocalDate}
         */
        private LocalDate dateOnly;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntil}
         */
        @jakarta.annotation.Nonnull
        public static AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntil createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntil result = new AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntil();
            if (parseNode.getLocalDateValue() != null) {
                result.setDateOnly(parseNode.getLocalDateValue());
            } else {
                result.setAutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1(new AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1());
            }
            return result;
        }
        /**
         * Gets the automatedRemindersPostRequestBody_excludeFromAutomatedRemindersUntilMember1 property value. Composed type representation for type {@link AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1}
         * @return a {@link AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1}
         */
        @jakarta.annotation.Nullable
        public AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1 getAutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1() {
            return this.automatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1;
        }
        /**
         * Gets the DateOnly property value. Composed type representation for type {@link LocalDate}
         * @return a {@link LocalDate}
         */
        @jakarta.annotation.Nullable
        public LocalDate getDateOnly() {
            return this.dateOnly;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getAutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getAutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getDateOnly() != null) {
                writer.writeLocalDateValue(null, this.getDateOnly());
            } else {
                writer.writeObjectValue(null, this.getAutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1());
            }
        }
        /**
         * Sets the automatedRemindersPostRequestBody_excludeFromAutomatedRemindersUntilMember1 property value. Composed type representation for type {@link AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1}
         * @param value Value to set for the automatedRemindersPostRequestBody_excludeFromAutomatedRemindersUntilMember1 property.
         */
        public void setAutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1(@jakarta.annotation.Nullable final AutomatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1 value) {
            this.automatedRemindersPostRequestBodyExcludeFromAutomatedRemindersUntilMember1 = value;
        }
        /**
         * Sets the DateOnly property value. Composed type representation for type {@link LocalDate}
         * @param value Value to set for the DateOnly property.
         */
        public void setDateOnly(@jakarta.annotation.Nullable final LocalDate value) {
            this.dateOnly = value;
        }
    }
}
