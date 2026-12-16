package eu.tillor.sdk;

import java.util.Iterator;
import java.util.List;
import java.util.function.IntFunction;

/** One page of a list. Iterate it for its items; {@link #nextPage()} loads the next one. */
public final class Page<T> implements Iterable<T> {
    private final List<T> items;
    private final PaginationInfo meta;
    private final IntFunction<Page<T>> load;

    /** Internal: built by the SDK. */
    public Page(List<T> items, PaginationInfo meta, IntFunction<Page<T>> load) {
        this.items = items == null ? List.of() : List.copyOf(items);
        this.meta = meta;
        this.load = load;
    }

    public List<T> getItems() { return items; }
    public PaginationInfo getMeta() { return meta; }

    public boolean hasNextPage() {
        if (meta.hasNextPage() != null) return meta.hasNextPage();
        return meta.page() != null && meta.pageCount() != null && meta.page() < meta.pageCount();
    }

    public boolean hasPreviousPage() {
        if (meta.hasPreviousPage() != null) return meta.hasPreviousPage();
        return meta.page() != null && meta.page() > 1;
    }

    /** The next page, or null on the last one. */
    public Page<T> nextPage() {
        if (!hasNextPage()) return null;
        return load.apply(meta.nextPage() != null ? meta.nextPage() : (meta.page() == null ? 1 : meta.page()) + 1);
    }

    /** The previous page, or null on the first one. */
    public Page<T> previousPage() {
        if (!hasPreviousPage()) return null;
        return load.apply(meta.previousPage() != null ? meta.previousPage() : (meta.page() == null ? 2 : meta.page()) - 1);
    }

    @Override
    public Iterator<T> iterator() {
        return items.iterator();
    }
}
