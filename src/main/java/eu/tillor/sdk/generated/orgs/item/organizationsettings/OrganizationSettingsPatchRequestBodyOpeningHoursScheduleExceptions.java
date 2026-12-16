package eu.tillor.sdk.generated.orgs.item.organizationsettings;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptions implements Parsable {
    /**
     * The blocks property
     */
    private java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptionsBlocks> blocks;
    /**
     * The from property
     */
    private String from;
    /**
     * The until property
     */
    private String until;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptions}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptions();
    }
    /**
     * Gets the blocks property value. The blocks property
     * @return a {@link java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptionsBlocks>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptionsBlocks> getBlocks() {
        return this.blocks;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("blocks", (n) -> { this.setBlocks(n.getCollectionOfObjectValues(OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptionsBlocks::createFromDiscriminatorValue)); });
        deserializerMap.put("from", (n) -> { this.setFrom(n.getStringValue()); });
        deserializerMap.put("until", (n) -> { this.setUntil(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the from property value. The from property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFrom() {
        return this.from;
    }
    /**
     * Gets the until property value. The until property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUntil() {
        return this.until;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("blocks", this.getBlocks());
        writer.writeStringValue("from", this.getFrom());
        writer.writeStringValue("until", this.getUntil());
    }
    /**
     * Sets the blocks property value. The blocks property
     * @param value Value to set for the blocks property.
     */
    public void setBlocks(@jakarta.annotation.Nullable final java.util.List<OrganizationSettingsPatchRequestBodyOpeningHoursScheduleExceptionsBlocks> value) {
        this.blocks = value;
    }
    /**
     * Sets the from property value. The from property
     * @param value Value to set for the from property.
     */
    public void setFrom(@jakarta.annotation.Nullable final String value) {
        this.from = value;
    }
    /**
     * Sets the until property value. The until property
     * @param value Value to set for the until property.
     */
    public void setUntil(@jakarta.annotation.Nullable final String value) {
        this.until = value;
    }
}
