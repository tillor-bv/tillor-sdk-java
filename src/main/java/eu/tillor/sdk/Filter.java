package eu.tillor.sdk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * A value for a query parameter that takes more than one shape, such as {@code status}
 * ({@code "OPEN" | ["OPEN", "PAID"] | {in, notIn}}), {@code createdAt} ({@code {from, to} | null}) or
 * {@code amount} ({@code number | {min, max, eq} | {or: [...]}}). Each field's documentation lists the
 * shapes it accepts.
 *
 * <pre>{@code
 * q.status = Filter.in(ListQuery.Status.OPEN, ListQuery.Status.ASSIGNED);
 * q.createdAt = Filter.range(OffsetDateTime.parse("2026-01-01T00:00:00Z"), null);
 * q.name = Filter.contains("Peeters").with("mode", "insensitive");
 * q.invoiceId = Filter.isNull();
 * }</pre>
 */
public final class Filter {
    /** Sent as the literal {@code null}: the field is empty (IS NULL). */
    static final Object NULL = new Object() {
        @Override
        public String toString() {
            return "null";
        }
    };

    private final Object value;

    private Filter(Object value) {
        this.value = value;
    }

    /** One value ({@code status=OPEN}) or several ({@code status=OPEN&status=PAID}). */
    public static Filter of(Object... values) {
        if (values == null || values.length == 0) throw new TillorConfigurationException("Filter.of needs at least one value");
        return new Filter(values.length == 1 ? values[0] : List.of(values));
    }

    /** {@code {in: [...]}}: any of these values. */
    public static Filter in(Object... values) {
        return new Filter(object("in", list("Filter.in", values)));
    }

    /** {@code {notIn: [...]}}: none of these values. */
    public static Filter notIn(Object... values) {
        return new Filter(object("notIn", list("Filter.notIn", values)));
    }

    /** {@code {from, to}}: a date range; either end may be {@code null} for an open range. */
    public static Filter range(Object from, Object to) {
        if (from == null && to == null) throw new TillorConfigurationException("Filter.range needs from, to or both");
        Map<String, Object> m = new LinkedHashMap<>();
        if (from != null) m.put("from", from);
        if (to != null) m.put("to", to);
        return new Filter(m);
    }

    /** {@code {min, max}}: a number range; either end may be {@code null}. */
    public static Filter between(Number min, Number max) {
        if (min == null && max == null) throw new TillorConfigurationException("Filter.between needs min, max or both");
        Map<String, Object> m = new LinkedHashMap<>();
        if (min != null) m.put("min", min);
        if (max != null) m.put("max", max);
        return new Filter(m);
    }

    /** {@code {contains: text}}. */
    public static Filter contains(String text) {
        return new Filter(object("contains", text));
    }

    /** {@code {startsWith: text}}. */
    public static Filter startsWith(String text) {
        return new Filter(object("startsWith", text));
    }

    /** {@code {endsWith: text}}. */
    public static Filter endsWith(String text) {
        return new Filter(object("endsWith", text));
    }

    /** The field is empty: sent as {@code name=null}. */
    public static Filter isNull() {
        return new Filter(NULL);
    }

    /** Any other shape the field accepts, as plain values: maps, lists, strings, numbers, booleans, dates. */
    public static Filter raw(Object value) {
        if (value == null) throw new TillorConfigurationException("Filter.raw needs a value; use Filter.isNull() for an empty field");
        return new Filter(value);
    }

    /** Adds a key to the object form, e.g. {@code Filter.in(a, b).with("notIn", List.of(c))} or {@code .with("mode", "insensitive")}. */
    public Filter with(String key, Object value) {
        if (!(this.value instanceof Map<?, ?> current)) throw new TillorConfigurationException("Filter.with only extends the object form ({in}, {from, to}, {contains}, ...)");
        Map<String, Object> m = new LinkedHashMap<>();
        current.forEach((k, v) -> m.put(String.valueOf(k), v));
        m.put(key, value);
        return new Filter(m);
    }

    /** Whether this is {@link #isNull()}. */
    public boolean isNullCheck() {
        return value == NULL;
    }

    /** The value tree that is sent. */
    public Object value() {
        return value;
    }

    @Override
    public String toString() {
        return "Filter" + value;
    }

    private static Map<String, Object> object(String key, Object value) {
        if (value == null) throw new TillorConfigurationException("Filter." + key + " needs a value");
        Map<String, Object> m = new LinkedHashMap<>();
        m.put(key, value);
        return m;
    }

    private static List<Object> list(String what, Object[] values) {
        if (values == null || values.length == 0) throw new TillorConfigurationException(what + " needs at least one value");
        return new ArrayList<>(Arrays.asList(values));
    }
}
