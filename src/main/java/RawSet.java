import util.Set;

import java.util.Iterator;

public class RawSet<E> implements Iterable<E> {

    public Set<E> content;

    public RawSet() {
        content = new Set<>();
    }

    @Override
    public Iterator<E> iterator() {
        return content.iterator();
    }

    public void add(E e) {
        content.add(e);
    }

    public void remove(E e) {
        content.remove(e);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof RawSet)) return false;
        RawSet<?> other = (RawSet<?>) obj;
        return content.equals(other.content);
    }
}
