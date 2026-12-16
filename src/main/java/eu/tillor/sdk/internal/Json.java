package eu.tillor.sdk.internal;

import com.microsoft.kiota.serialization.UntypedArray;
import com.microsoft.kiota.serialization.UntypedBoolean;
import com.microsoft.kiota.serialization.UntypedDecimal;
import com.microsoft.kiota.serialization.UntypedDouble;
import com.microsoft.kiota.serialization.UntypedFloat;
import com.microsoft.kiota.serialization.UntypedInteger;
import com.microsoft.kiota.serialization.UntypedLong;
import com.microsoft.kiota.serialization.UntypedNode;
import com.microsoft.kiota.serialization.UntypedNull;
import com.microsoft.kiota.serialization.UntypedObject;
import com.microsoft.kiota.serialization.UntypedString;
import com.microsoft.kiota.serialization.ValuedEnum;
import eu.tillor.sdk.TillorConfigurationException;
import java.math.BigDecimal;
import java.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Free-form JSON as plain Java values: objects as {@code Map<String, Object>}, arrays as {@code List<Object>},
 * strings, numbers ({@code Long} for whole numbers, else {@code Double}), booleans and {@code null}.
 */
public final class Json {
    private Json() {}

    /** Kiota's untyped JSON as plain values. */
    public static Object toNative(UntypedNode node) {
        if (node == null || node instanceof UntypedNull) return null;
        if (node instanceof UntypedObject o) {
            Map<String, Object> m = new LinkedHashMap<>();
            o.getValue().forEach((k, v) -> m.put(k, toNative(v)));
            return m;
        }
        if (node instanceof UntypedArray a) {
            List<Object> l = new ArrayList<>();
            a.getValue().forEach(v -> l.add(toNative(v)));
            return l;
        }
        if (node instanceof UntypedString s) return s.getValue();
        if (node instanceof UntypedBoolean b) return b.getValue();
        if (node instanceof UntypedInteger i) return i.getValue() == null ? null : i.getValue().longValue();
        if (node instanceof UntypedLong l) return l.getValue();
        if (node instanceof UntypedDouble d) return number(d.getValue());
        if (node instanceof UntypedFloat f) return f.getValue() == null ? null : number(f.getValue().doubleValue());
        if (node instanceof UntypedDecimal d) return d.getValue();
        return node.getValue();
    }

    private static Object number(Double d) {
        if (d == null) return null;
        if (d == Math.rint(d) && Math.abs(d) < 9.007199254740992E15) return d.longValue();
        return d;
    }

    /** Plain values as Kiota's untyped JSON, for writing a request body; {@code null} stays {@code null} (the field is left out). */
    public static UntypedNode toNode(Object value) {
        return value == null ? null : node(value);
    }

    private static UntypedNode node(Object v) {
        if (v == null) return new UntypedNull();
        if (v instanceof UntypedNode n) return n;
        if (v instanceof Map<?, ?> m) {
            Map<String, UntypedNode> out = new LinkedHashMap<>();
            m.forEach((k, x) -> out.put(String.valueOf(k), node(x)));
            return new UntypedObject(out);
        }
        if (v instanceof Iterable<?> it) {
            List<UntypedNode> out = new ArrayList<>();
            it.forEach(x -> out.add(node(x)));
            return new UntypedArray(out);
        }
        if (v instanceof Object[] arr) return node(List.of(arr));
        if (v instanceof String s) return new UntypedString(s);
        if (v instanceof Boolean b) return new UntypedBoolean(b);
        if (v instanceof Integer || v instanceof Short || v instanceof Byte) return new UntypedInteger(((Number) v).intValue());
        if (v instanceof Long l) return new UntypedLong(l);
        if (v instanceof Float f) return new UntypedFloat(f);
        if (v instanceof BigDecimal d) return new UntypedDecimal(d);
        if (v instanceof Number n) return new UntypedDouble(n.doubleValue());
        if (v instanceof ValuedEnum e) return new UntypedString(e.getValue());
        if (v instanceof Enum<?> e) return new UntypedString(e.name());
        if (v instanceof TemporalAccessor || v instanceof java.util.UUID) return new UntypedString(v.toString());
        throw new TillorConfigurationException("A " + v.getClass().getName() + " cannot be written as JSON; use maps, lists, strings, numbers and booleans");
    }

    /** Replaces untyped JSON values in a model's additional data with plain values, in place. */
    public static Map<String, Object> nativeValues(Map<String, Object> data) {
        if (data != null) {
            for (Map.Entry<String, Object> e : data.entrySet()) {
                if (e.getValue() instanceof UntypedNode n) e.setValue(toNative(n));
            }
        }
        return data;
    }

    /** A copy of a model's additional data with maps and lists turned back into untyped JSON for the writer. */
    public static Map<String, Object> nodeValues(Map<String, Object> data) {
        if (data == null) return null;
        Map<String, Object> out = new HashMap<>();
        data.forEach((k, v) -> out.put(k, v instanceof Map || v instanceof Iterable || v instanceof Object[] ? node(v) : v));
        return out;
    }
}
