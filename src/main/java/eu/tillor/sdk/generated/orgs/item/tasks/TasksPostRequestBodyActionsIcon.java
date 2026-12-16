package eu.tillor.sdk.generated.orgs.item.tasks;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum TasksPostRequestBodyActionsIcon implements ValuedEnum {
    Check("check"),
    X("x"),
    ThumbsUp("thumbs-up"),
    ThumbsDown("thumbs-down"),
    Ban("ban"),
    Alert("alert"),
    Bell("bell"),
    BellOff("bell-off"),
    Send("send"),
    Mail("mail"),
    Phone("phone"),
    Message("message"),
    Calendar("calendar"),
    Clock("clock"),
    Undo("undo"),
    Wrench("wrench"),
    Trash("trash"),
    Archive("archive"),
    Flag("flag"),
    Star("star"),
    EyeOff("eye-off"),
    Euro("euro"),
    UserCheck("user-check"),
    FileCheck("file-check"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    TasksPostRequestBodyActionsIcon(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static TasksPostRequestBodyActionsIcon forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "check": return Check;
            case "x": return X;
            case "thumbs-up": return ThumbsUp;
            case "thumbs-down": return ThumbsDown;
            case "ban": return Ban;
            case "alert": return Alert;
            case "bell": return Bell;
            case "bell-off": return BellOff;
            case "send": return Send;
            case "mail": return Mail;
            case "phone": return Phone;
            case "message": return Message;
            case "calendar": return Calendar;
            case "clock": return Clock;
            case "undo": return Undo;
            case "wrench": return Wrench;
            case "trash": return Trash;
            case "archive": return Archive;
            case "flag": return Flag;
            case "star": return Star;
            case "eye-off": return EyeOff;
            case "euro": return Euro;
            case "user-check": return UserCheck;
            case "file-check": return FileCheck;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
