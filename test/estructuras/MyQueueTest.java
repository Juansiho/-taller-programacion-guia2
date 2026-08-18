package estructuras;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Unit tests for {@link MyQueue}, covering insertion (enqueue), search,
 * deletion (dequeue) and empty-structure behaviour as required by Guide #2 (Session 3).
 */
class MyQueueTest {

    @Test
    @DisplayName("A new queue starts empty")
    void newQueueIsEmpty() {
        MyQueue<String> queue = new MyQueue<>();
        assertThat(queue.isEmpty()).isTrue();
        assertThat(queue.size()).isZero();
    }

    @Test
    @DisplayName("enqueue followed by peek returns the first enqueued element (FIFO)")
    void enqueueAndPeekFollowFifoOrder() {
        MyQueue<String> queue = new MyQueue<>();
        queue.enqueue("cliente-1");
        queue.enqueue("cliente-2");
        assertThat(queue.peek()).isEqualTo("cliente-1");
        assertThat(queue.size()).isEqualTo(2);
    }

    @Test
    @DisplayName("dequeue removes elements in FIFO order and updates size")
    void dequeueRespectsFifoOrder() {
        MyQueue<Integer> queue = new MyQueue<>();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        assertThat(queue.dequeue()).isEqualTo(1);
        assertThat(queue.dequeue()).isEqualTo(2);
        assertThat(queue.size()).isEqualTo(1);
    }

    @Test
    @DisplayName("contains finds an existing element and rejects a missing one")
    void containsWorks() {
        MyQueue<String> queue = new MyQueue<>();
        queue.enqueue("A");
        queue.enqueue("B");
        assertThat(queue.contains("B")).isTrue();
        assertThat(queue.contains("Z")).isFalse();
    }

    @Test
    @DisplayName("dequeue on an empty queue throws EmptyStructureException")
    void dequeueOnEmptyThrows() {
        MyQueue<Integer> queue = new MyQueue<>();
        assertThatThrownBy(queue::dequeue).isInstanceOf(EmptyStructureException.class);
    }

    @Test
    @DisplayName("rear pointer stays correct after the queue empties and refills")
    void rearStaysConsistentAfterEmptying() {
        MyQueue<Integer> queue = new MyQueue<>();
        queue.enqueue(1);
        queue.dequeue();
        // if rear was left dangling, enqueue would silently fail to link correctly
        queue.enqueue(42);
        assertThat(queue.peek()).isEqualTo(42);
        assertThat(queue.size()).isEqualTo(1);
    }
}
