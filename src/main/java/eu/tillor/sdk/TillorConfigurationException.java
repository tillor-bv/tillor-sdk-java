package eu.tillor.sdk;

/** The SDK is used in a way it cannot serve, for example an organization call without an organization. */
public final class TillorConfigurationException extends TillorException {
    public TillorConfigurationException(String message) {
        super(message);
    }
}
