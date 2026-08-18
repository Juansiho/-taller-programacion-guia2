package estructuras;

/**
 * A LIFO (last-in, first-out) stack implemented from scratch with a singly
 * linked structure. Does not use any class from java.util.*.
 *
 * @param <T> the type of elements stored in the stack
 * @author Juan Camilo Ramirez Puerta
 */
public class MyStack<T> {

    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> top;
    private int size;

    /**
     * Pushes an element onto the top of the stack.
     * @param value element to push
     * @complexity O(1) - a new node is linked directly as the new top.
     */
    public void push(T value) {
        Node<T> node = new Node<>(value);
        node.next = top;
        top = node;
        size++;
    }

    /**
     * Removes and returns the element on top of the stack.
     * @return the removed element
     * @complexity O(1) - only the top pointer is moved.
     */
    public T pop() {
        if (top == null) throw new EmptyStructureException("MyStack");
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }

    /**
     * Returns the top element without removing it.
     * @return the top element
     * @complexity O(1)
     */
    public T peek() {
        if (top == null) throw new EmptyStructureException("MyStack");
        return top.data;
    }

    /**
     * Checks whether a value exists anywhere in the stack.
     * @param value value to search
     * @return true if present
     * @complexity O(n) - in the worst case every element must be visited,
     *             since only the top is directly accessible.
     */
    public boolean contains(T value) {
        Node<T> current = top;
        while (current != null) {
            if (equalsValue(current.data, value)) return true;
            current = current.next;
        }
        return false;
    }

    /** @complexity O(1) */
    public boolean isEmpty() { return size == 0; }

    /** @complexity O(1) */
    public int size() { return size; }

    private boolean equalsValue(T a, T b) {
        return a == null ? b == null : a.equals(b);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[top -> ");
        Node<T> current = top;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        return sb.append("]").toString();
    }
}
