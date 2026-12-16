package eu.tillor.sdk.generated.orgs.item.organizationsettings;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OrganizationSettingsPatchRequestBodyPrintCutoffSchedule implements Parsable {
    /**
     * The friday property
     */
    private java.util.List<Integer> friday;
    /**
     * The monday property
     */
    private java.util.List<Integer> monday;
    /**
     * The saturday property
     */
    private java.util.List<Integer> saturday;
    /**
     * The sunday property
     */
    private java.util.List<Integer> sunday;
    /**
     * The thursday property
     */
    private java.util.List<Integer> thursday;
    /**
     * The tuesday property
     */
    private java.util.List<Integer> tuesday;
    /**
     * The wednesday property
     */
    private java.util.List<Integer> wednesday;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OrganizationSettingsPatchRequestBodyPrintCutoffSchedule}
     */
    @jakarta.annotation.Nonnull
    public static OrganizationSettingsPatchRequestBodyPrintCutoffSchedule createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OrganizationSettingsPatchRequestBodyPrintCutoffSchedule();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("friday", (n) -> { this.setFriday(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("monday", (n) -> { this.setMonday(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("saturday", (n) -> { this.setSaturday(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("sunday", (n) -> { this.setSunday(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("thursday", (n) -> { this.setThursday(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("tuesday", (n) -> { this.setTuesday(n.getCollectionOfPrimitiveValues(Integer.class)); });
        deserializerMap.put("wednesday", (n) -> { this.setWednesday(n.getCollectionOfPrimitiveValues(Integer.class)); });
        return deserializerMap;
    }
    /**
     * Gets the friday property value. The friday property
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getFriday() {
        return this.friday;
    }
    /**
     * Gets the monday property value. The monday property
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getMonday() {
        return this.monday;
    }
    /**
     * Gets the saturday property value. The saturday property
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getSaturday() {
        return this.saturday;
    }
    /**
     * Gets the sunday property value. The sunday property
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getSunday() {
        return this.sunday;
    }
    /**
     * Gets the thursday property value. The thursday property
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getThursday() {
        return this.thursday;
    }
    /**
     * Gets the tuesday property value. The tuesday property
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getTuesday() {
        return this.tuesday;
    }
    /**
     * Gets the wednesday property value. The wednesday property
     * @return a {@link java.util.List<Integer>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Integer> getWednesday() {
        return this.wednesday;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("friday", this.getFriday());
        writer.writeCollectionOfPrimitiveValues("monday", this.getMonday());
        writer.writeCollectionOfPrimitiveValues("saturday", this.getSaturday());
        writer.writeCollectionOfPrimitiveValues("sunday", this.getSunday());
        writer.writeCollectionOfPrimitiveValues("thursday", this.getThursday());
        writer.writeCollectionOfPrimitiveValues("tuesday", this.getTuesday());
        writer.writeCollectionOfPrimitiveValues("wednesday", this.getWednesday());
    }
    /**
     * Sets the friday property value. The friday property
     * @param value Value to set for the friday property.
     */
    public void setFriday(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.friday = value;
    }
    /**
     * Sets the monday property value. The monday property
     * @param value Value to set for the monday property.
     */
    public void setMonday(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.monday = value;
    }
    /**
     * Sets the saturday property value. The saturday property
     * @param value Value to set for the saturday property.
     */
    public void setSaturday(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.saturday = value;
    }
    /**
     * Sets the sunday property value. The sunday property
     * @param value Value to set for the sunday property.
     */
    public void setSunday(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.sunday = value;
    }
    /**
     * Sets the thursday property value. The thursday property
     * @param value Value to set for the thursday property.
     */
    public void setThursday(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.thursday = value;
    }
    /**
     * Sets the tuesday property value. The tuesday property
     * @param value Value to set for the tuesday property.
     */
    public void setTuesday(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.tuesday = value;
    }
    /**
     * Sets the wednesday property value. The wednesday property
     * @param value Value to set for the wednesday property.
     */
    public void setWednesday(@jakarta.annotation.Nullable final java.util.List<Integer> value) {
        this.wednesday = value;
    }
}
