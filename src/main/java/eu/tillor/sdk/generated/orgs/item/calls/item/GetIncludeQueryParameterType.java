package eu.tillor.sdk.generated.orgs.item.calls.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncludeQueryParameterType implements ValuedEnum {
    Customer("customer"),
    Contact("contact"),
    Logs("logs"),
    Tasks("tasks"),
    CurrentTranscription("currentTranscription"),
    Transcriptions("transcriptions");
    public final String value;
    GetIncludeQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIncludeQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "customer": return Customer;
            case "contact": return Contact;
            case "logs": return Logs;
            case "tasks": return Tasks;
            case "currentTranscription": return CurrentTranscription;
            case "transcriptions": return Transcriptions;
            default: return null;
        }
    }
}
