package eu.tillor.sdk;

/** Base class of every exception the SDK throws. */
public class TillorException extends RuntimeException {
    public TillorException(String message) {
        super(message);
    }

    public TillorException(String message, Throwable cause) {
        super(message, cause);
    }
}
