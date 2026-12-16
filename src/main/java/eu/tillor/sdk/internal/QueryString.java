package eu.tillor.sdk.internal;

import com.microsoft.kiota.serialization.ValuedEnum;
import eu.tillor.sdk.Filter;
import eu.tillor.sdk.TillorConfigurationException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * Writes query parameters the way the Tillor API reads them (bracket notation): {@code a=1},
 * {@code tags=x&tags=y}, {@code metadata[shiftId]=s1}, {@code status[in][0]=A&status[in][1]=B}. A value that
 * cannot be written fails with a {@link TillorConfigurationException}; nothing is dropped.
 */
public final class QueryString {
    private QueryString() {}

    // Lists that choose what the response contains rather than which rows match: an empty one asks for nothing
    // extra, so it is left out. An empty filter list still throws, because leaving a filter out widens the result.
    private static final java.util.Set<String> OMIT_WHEN_EMPTY = java.util.Set.of("include", "fields");

    /** The encoded query string (without {@code ?}), or {@code null} when nothing is set. */
    public static String encode(String operation, Map<String, Object> params) {
        StringBuilder out = new StringBuilder();
        params.forEach((name, value) -> {
            if (value == null) return;
            List<Object> list = OMIT_WHEN_EMPTY.contains(name) ? asList(value) : null;
            if (list != null && list.isEmpty()) return;
            write(operation, out, encodeKey(operation, name, name), value, true);
        });
        return out.length() == 0 ? null : out.toString();
    }

    private static void write(String op, StringBuilder out, String key, Object value, boolean top) {
        if (value instanceof Filter f) value = f.isNullCheck() ? null : f.value();
        if (value == null) {
            add(out, key, "null");
            return;
        }
        if (value instanceof Map<?, ?> map) {
            for (Map.Entry<?, ?> e : map.entrySet()) {
                String k = String.valueOf(e.getKey());
                write(op, out, key + "[" + encodeKey(op, key, k) + "]", e.getValue(), false);
            }
            return;
        }
        List<Object> list = asList(value);
        if (list != null) {
            if (list.isEmpty()) throw new TillorConfigurationException(op + ": query parameter " + decoded(key) + " is an empty list, which a query string cannot express");
            boolean scalars = list.stream().allMatch(v -> v != null && !(v instanceof Map) && asList(v) == null && !(v instanceof Filter));
            for (int i = 0; i < list.size(); i++) {
                if (top && scalars) write(op, out, key, list.get(i), false);
                else write(op, out, key + "[" + i + "]", list.get(i), false);
            }
            return;
        }
        add(out, key, scalar(op, key, value));
    }

    private static String scalar(String op, String key, Object v) {
        if (v instanceof String s) return s;
        if (v instanceof Boolean b) return b ? "true" : "false";
        if (v instanceof ValuedEnum e) return e.getValue();
        if (v instanceof Enum<?> e) return e.name();
        if (v instanceof Double || v instanceof Float) {
            double d = ((Number) v).doubleValue();
            if (!Double.isFinite(d)) throw new TillorConfigurationException(op + ": query parameter " + decoded(key) + " is " + d + ", which is not a finite number");
            return BigDecimal.valueOf(d).stripTrailingZeros().toPlainString();
        }
        if (v instanceof BigDecimal b) return b.stripTrailingZeros().toPlainString();
        if (v instanceof Integer || v instanceof Long || v instanceof Short || v instanceof Byte || v instanceof BigInteger) return v.toString();
        if (v instanceof OffsetDateTime t) return t.toInstant().toString();
        if (v instanceof ZonedDateTime t) return t.toInstant().toString();
        if (v instanceof Instant t) return t.toString();
        if (v instanceof Date t) return t.toInstant().toString();
        if (v instanceof LocalDate t) return t.toString();
        if (v instanceof java.util.UUID u) return u.toString();
        throw new TillorConfigurationException(op + ": query parameter " + decoded(key) + " has a " + v.getClass().getName() + ", which cannot be sent in a query string");
    }

    private static List<Object> asList(Object v) {
        if (v instanceof Iterable<?> it) {
            List<Object> l = new ArrayList<>();
            it.forEach(l::add);
            return l;
        }
        if (v instanceof Object[] arr) return Arrays.asList(arr);
        if (v != null && v.getClass().isArray()) {
            int n = java.lang.reflect.Array.getLength(v);
            List<Object> l = new ArrayList<>(n);
            for (int i = 0; i < n; i++) l.add(java.lang.reflect.Array.get(v, i));
            return l;
        }
        return null;
    }

    private static void add(StringBuilder out, String key, String value) {
        if (out.length() > 0) out.append('&');
        out.append(key).append('=').append(encode(value));
    }

    private static String encodeKey(String op, String parent, String key) {
        if (key.indexOf('[') >= 0 || key.indexOf(']') >= 0) {
            throw new TillorConfigurationException(op + ": query parameter " + decoded(parent) + " has the key \"" + key + "\"; keys cannot contain [ or ]");
        }
        return encode(key);
    }

    private static String decoded(String key) {
        return java.net.URLDecoder.decode(key.replace("+", "%2B"), StandardCharsets.UTF_8);
    }

    /** Percent-encodes like JavaScript's encodeURIComponent. */
    static String encode(String s) {
        StringBuilder b = new StringBuilder();
        for (byte x : s.getBytes(StandardCharsets.UTF_8)) {
            int c = x & 0xff;
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9') || "-_.!~*'()".indexOf(c) >= 0) b.append((char) c);
            else b.append('%').append(Character.toUpperCase(Character.forDigit(c >> 4, 16))).append(Character.toUpperCase(Character.forDigit(c & 15, 16)));
        }
        return b.toString();
    }
}
