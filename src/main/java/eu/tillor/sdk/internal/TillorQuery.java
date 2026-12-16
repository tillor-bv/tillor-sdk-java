package eu.tillor.sdk.internal;

import java.util.LinkedHashMap;

/** The query parameters of one operation, by their name on the wire; the generated query classes implement it. */
public interface TillorQuery {
    /** Every field by its wire name, unset ones as {@code null}, in the order the spec lists them. */
    LinkedHashMap<String, Object> toQueryMap();
}
