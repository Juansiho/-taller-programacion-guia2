package estructuras;

/**
 * A singly linked list implemented from scratch with Java Generics.
 * Keeps a reference to both head and tail so that insertion at either
 * end is O(1). Does not use any class from java.util.*.
 *
 * @param <T> the type of elements stored in the list
 * @author Juan Camilo Ramirez Puerta
 */
public class MyLinkedList<T> {

    /** Internal node of the list. */
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /**
     * Inserts an element at the beginning of the list.
     * @param value element to insert
     * @complexity O(1) - only re-links the head pointer, independent of list size.
     */
    public void addFirst(T value) {
        Node<T> node = new Node<>(value);
        node.next = head;
        head = node;
        if (tail == null) {
            tail = node;
        }
        size++;
    }

    /**
     * Inserts an element at the end of the list.
     * @param value element to insert
     * @complexity O(1) amortized - thanks to keeping a tail reference we avoid
     *             traversing the whole list. Without a tail pointer this would be O(n).
     */
    public void addLast(T value) {
        Node<T> node = new Node<>(value);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    /**
     * Returns the element stored at the given index (0-based).
     * @param index position to read
     * @return the element at that position
     * @complexity O(n) - in the worst case we must walk from the head to the index.
     */
    public T get(int index) {
        checkIndex(index);
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    /**
     * Checks whether a value exists in the list (linear search, uses equals()).
     * @param value value to search
     * @return true if present
     * @complexity O(n) - every element may need to be visited in the worst case.
     */
    public boolean contains(T value) {
        Node<T> current = head;
        while (current != null) {
            if (equalsValue(current.data, value)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Removes the first occurrence of a value.
     * @param value value to remove
     * @return true if an element was removed
     * @complexity O(n) - the node must first be located (O(n)); the unlink itself is O(1).
     */
    public boolean remove(T value) {
        Node<T> current = head;
        Node<T> previous = null;
        while (current != null) {
            if (equalsValue(current.data, value)) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                if (current == tail) {
                    tail = previous;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    /**
     * Removes and returns the first element of the list.
     * @return the removed element
     * @complexity O(1) - only the head pointer is moved.
     */
    public T removeFirst() {
        if (head == null) throw new EmptyStructureException("MyLinkedList");
        T data = head.data;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return data;
    }

    /** @complexity O(1) */
    public boolean isEmpty() { return size == 0; }

    /** @complexity O(1) - size is tracked incrementally, not recomputed. */
    public int size() { return size; }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    private boolean equalsValue(T a, T b) {
        return a == null ? b == null : a.equals(b);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        return sb.append("]").toString();
    }
}
