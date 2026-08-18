package estructuras;

/**
 * Thrown when an operation that requires at least one element
 * (peek, pop, dequeue, removeFirst, etc.) is called on an empty structure.
 *
 * We define our own exception instead of using java.util.NoSuchElementException
 * because the assignment forbids using classes from java.util.* (Guide #2, Session 3).
 */
public class EmptyStructureException extends RuntimeException {
    public EmptyStructureException(String structureName) {
        super(structureName + " is empty: operation not allowed.");
    }
}
