import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/**
 * Клас FlowerSet реалізує інтерфейс Set<Flower>
 * з внутрішньою структурою однозв’язного списку
 */

public class FlowerSet implements Set<Flower> {

    /**
     * Внутрішній клас Node - елемент однозв’язного списку.
     */
    private static class Node {
        Flower data;
        Node next;

        Node(Flower data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    /** Порожній конструктор */
    public FlowerSet() {
        head = null;
        size = 0;
    }

    /** Конструктор з одним об’єктом Flower */
    public FlowerSet(Flower flower) {
        this();
        add(flower);
    }

    /** Конструктор зі стандартною колекцією */
    public FlowerSet(Collection<Flower> flowers) {
        this();
        addAll(flowers);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(Object o) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(o)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public Iterator<Flower> iterator() {
        return new Iterator<Flower>() {
            private Node current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public Flower next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Flower data = current.data;
                current = current.next;
                return data;
            }
        };
    }

    @Override
    public Object[] toArray() {
        Object[] arr = new Object[size];
        int i = 0;
        for (Flower f : this) {
            arr[i++] = f;
        }
        return arr;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T[] toArray(T[] a) {
        if (a.length < size) {
            // створюємо новий масив
            a = (T[]) java.lang.reflect.Array.newInstance(
                    a.getClass().getComponentType(), size);
        }
        int i = 0;
        for (Flower f : this) {
            a[i++] = (T) f;
        }
        if (a.length > size) {
            a[size] = null;
        }
        return a;
    }

    @Override
    public boolean add(Flower flower) {
        if (contains(flower)) {
            return false;
        }
        Node newNode = new Node(flower);
        newNode.next = head;
        head = newNode;
        size++;
        return true;
    }

    @Override
    public boolean remove(Object o) {
        Node current = head;
        Node prev = null;
        while (current != null) {
            if (current.data.equals(o)) {
                if (prev == null) {
                    head = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object o : c) {
            if (!contains(o)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends Flower> c) {
        boolean modified = false;
        for (Flower f : c) {
            if (add(f)) {
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        Node current = head;
        Node prev = null;
        while (current != null) {
            if (!c.contains(current.data)) {
                if (prev == null) {
                    head = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                modified = true;
            } else {
                prev = current;
            }
            current = current.next;
        }
        return modified;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        for (Object o : c) {
            if (remove(o)) {
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public void clear() {
        head = null;
        size = 0;
    }
}
