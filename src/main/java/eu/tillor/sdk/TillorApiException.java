package eu.tillor.sdk;

import com.microsoft.kiota.ApiException;
import com.microsoft.kiota.serialization.UntypedNode;
import eu.tillor.sdk.generated.models.TillorError;
import eu.tillor.sdk.generated.models.TillorErrorData;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * The API answered with an error status. Match on {@link #getDomainCode()} for a specific error and on
 * {@link #getStatusCode()} for a class of errors; quote {@link #getTraceId()} when you contact Tillor support.
 */
public final class TillorApiException extends TillorException {
    private final int statusCode;
    private final String code;
    private final String title;
    private final Map<String, Object> data;
    private final String organizationId;
    private final Map<String, Set<String>> headers;

    TillorApiException(int statusCode, String code, String title, Map<String, Object> data, String organizationId, Map<String, Set<String>> headers, Throwable cause) {
        super(statusCode + " " + (data.get("domainCode") instanceof String d ? d : code) + ": " + title, cause);
        this.statusCode = statusCode;
        this.code = code;
        this.title = title;
        this.data = Collections.unmodifiableMap(data);
        this.organizationId = organizationId;
        this.headers = headers;
    }

    /** HTTP status, e.g. 404. */
    public int getStatusCode() { return statusCode; }
    /** Error code that follows the status, e.g. {@code NOT_FOUND}. */
    public String getCode() { return code; }
    /** Human-readable message from the API. */
    public String getTitle() { return title; }
    /** The specific error, stable across messages (4xx only). */
    public String getDomainCode() { return data.get("domainCode") instanceof String s ? s : null; }
    /** Trace id to quote to Tillor support. */
    public String getTraceId() { return data.get("traceId") instanceof String s ? s : null; }
    /** Span id of the failing request. */
    public String getSpanId() { return data.get("spanId") instanceof String s ? s : null; }
    /** What was wrong with the input (400 only), as plain lists and maps. */
    public Object getIssues() { return data.get("issues"); }
    /** The organization the request was for, when it was scoped to one. */
    public String getOrganizationId() { return organizationId; }
    /** The {@code data} object of the error body as plain values, including error-specific fields. */
    public Map<String, Object> getData() { return data; }
    /** Response headers. */
    public Map<String, Set<String>> getHeaders() { return headers; }

    /** The first field the API complained about, when the issues name one. */
    public String getField() {
        if (getIssues() instanceof List<?> list && !list.isEmpty() && list.get(0) instanceof Map<?, ?> first
                && first.get("path") instanceof List<?> path && !path.isEmpty()) {
            return path.stream().map(String::valueOf).collect(Collectors.joining("."));
        }
        return null;
    }

    /** How long the API asked to wait (429 / 503), or null. */
    public Duration getRetryAfter() {
        for (var e : headers.entrySet()) {
            if (e.getKey().equalsIgnoreCase("retry-after") && !e.getValue().isEmpty()) {
                return eu.tillor.sdk.internal.RetryAfter.parse(e.getValue().iterator().next());
            }
        }
        return null;
    }

    /** Internal: turns what Kiota throws into a TillorApiException. */
    public static RuntimeException from(RuntimeException error, String organizationId) {
        if (!(error instanceof ApiException api)) return error;
        Map<String, Set<String>> headers = new LinkedHashMap<>();
        if (api.getResponseHeaders() != null) headers.putAll(api.getResponseHeaders());
        if (api instanceof TillorError te) {
            Map<String, Object> data = new LinkedHashMap<>();
            TillorErrorData d = te.getData();
            if (d != null) {
                if (d.getAdditionalData() != null) d.getAdditionalData().forEach((k, v) -> data.put(k, plain(v)));
                if (d.getDomainCode() != null) data.put("domainCode", d.getDomainCode());
                if (d.getTraceId() != null) data.put("traceId", d.getTraceId());
                if (d.getSpanId() != null) data.put("spanId", d.getSpanId());
                if (d.getIssues() != null) data.put("issues", plain(d.getIssues()));
            }
            String title = te.getMessageEscaped() != null ? te.getMessageEscaped() : "HTTP " + api.getResponseStatusCode();
            return new TillorApiException(api.getResponseStatusCode(), te.getCode(), title, data, organizationId, headers, error);
        }
        return new TillorApiException(api.getResponseStatusCode(), null, "HTTP " + api.getResponseStatusCode(), new LinkedHashMap<>(), organizationId, headers, error);
    }

    /** Kiota keeps schema-less JSON as UntypedNode trees; turn them into plain lists, maps and values. */
    static Object plain(Object value) {
        if (value instanceof UntypedNode node) return plain(node.getValue());
        if (value instanceof Map<?, ?> map) {
            Map<String, Object> out = new LinkedHashMap<>();
            map.forEach((k, v) -> out.put(String.valueOf(k), plain(v)));
            return out;
        }
        if (value instanceof Collection<?> c) {
            List<Object> out = new ArrayList<>();
            c.forEach(v -> out.add(plain(v)));
            return out;
        }
        return value;
    }
}
