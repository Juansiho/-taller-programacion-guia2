package estructuras;

/**
 * A FIFO (first-in, first-out) queue implemented from scratch with a singly
 * linked structure that keeps both head (front) and tail (rear) pointers.
 * Does not use any class from java.util.*.
 *
 * @param <T> the type of elements stored in the queue
 * @author Juan Camilo Ramirez Puerta
 */
public class MyQueue<T> {

    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    /**
     * Adds an element to the rear of the queue.
     * @param value element to insert
     * @complexity O(1) - thanks to the rear pointer, no traversal is needed.
     */
    public void enqueue(T value) {
        Node<T> node = new Node<>(value);
        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
        size++;
    }

    /**
     * Removes and returns the element at the front of the queue.
     * @return the removed element
     * @complexity O(1) - only the front pointer is moved.
     */
    public T dequeue() {
        if (front == null) throw new EmptyStructureException("MyQueue");
        T data = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return data;
    }

    /**
     * Returns the element at the front without removing it.
     * @return the front element
     * @complexity O(1)
     */
    public T peek() {
        if (front == null) throw new EmptyStructureException("MyQueue");
        return front.data;
    }

    /**
     * Checks whether a value exists anywhere in the queue.
     * @param value value to search
     * @return true if present
     * @complexity O(n) - every element may need to be visited, since only
     *             the front is directly accessible.
     */
    public boolean contains(T value) {
        Node<T> current = front;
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
        StringBuilder sb = new StringBuilder("[front -> ");
        Node<T> current = front;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(", ");
            current = current.next;
        }
        return sb.append("]").toString();
    }
}
