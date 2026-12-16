package eu.tillor.sdk;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/** Every item of a list, loaded page by page while you iterate. Use {@code stream()} for filter/limit/map. */
public final class PageIterable<T> implements Iterable<T> {
    private final Supplier<Page<T>> first;

    /** Internal: built by the SDK. */
    public PageIterable(Supplier<Page<T>> first) {
        this.first = first;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Page<T> page;
            private Iterator<T> current;
            private boolean started;

            @Override
            public boolean hasNext() {
                if (!started) {
                    started = true;
                    page = first.get();
                    current = page.iterator();
                }
                while (!current.hasNext() && page != null) {
                    page = page.nextPage();
                    current = page == null ? java.util.Collections.emptyIterator() : page.iterator();
                }
                return current.hasNext();
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                return current.next();
            }
        };
    }

    /** A lazy stream: {@code limit(n)} stops loading pages once it has n items. */
    public Stream<T> stream() {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(iterator(), Spliterator.ORDERED), false);
    }
}
