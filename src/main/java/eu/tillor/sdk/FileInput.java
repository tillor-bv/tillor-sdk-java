package eu.tillor.sdk;

/** A file to upload. */
public record FileInput(byte[] content, String fileName, String contentType) {
    public static FileInput of(byte[] content, String fileName, String contentType) {
        return new FileInput(content, fileName, contentType);
    }
}
