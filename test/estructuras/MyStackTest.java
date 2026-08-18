package estructuras;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Unit tests for {@link MyStack}, covering insertion (push), search,
 * deletion (pop) and empty-structure behaviour as required by Guide #2 (Session 3).
 */
class MyStackTest {

    @Test
    @DisplayName("A new stack starts empty")
    void newStackIsEmpty() {
        MyStack<String> stack = new MyStack<>();
        assertThat(stack.isEmpty()).isTrue();
        assertThat(stack.size()).isZero();
    }

    @Test
    @DisplayName("push followed by peek returns the last pushed element (LIFO)")
    void pushAndPeekFollowLifoOrder() {
        MyStack<String> stack = new MyStack<>();
        stack.push("mensaje-1");
        stack.push("mensaje-2");
        assertThat(stack.peek()).isEqualTo("mensaje-2");
        assertThat(stack.size()).isEqualTo(2);
    }

    @Test
    @DisplayName("pop removes elements in LIFO order and updates size")
    void popRespectsLifoOrder() {
        MyStack<Integer> stack = new MyStack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        assertThat(stack.pop()).isEqualTo(3);
        assertThat(stack.pop()).isEqualTo(2);
        assertThat(stack.size()).isEqualTo(1);
    }

    @Test
    @DisplayName("contains finds an existing element and rejects a missing one")
    void containsWorks() {
        MyStack<String> stack = new MyStack<>();
        stack.push("A");
        stack.push("B");
        assertThat(stack.contains("A")).isTrue();
        assertThat(stack.contains("Z")).isFalse();
    }

    @Test
    @DisplayName("pop on an empty stack throws EmptyStructureException")
    void popOnEmptyThrows() {
        MyStack<Integer> stack = new MyStack<>();
        assertThatThrownBy(stack::pop).isInstanceOf(EmptyStructureException.class);
    }

    @Test
    @DisplayName("peek on an empty stack throws EmptyStructureException")
    void peekOnEmptyThrows() {
        MyStack<Integer> stack = new MyStack<>();
        assertThatThrownBy(stack::peek).isInstanceOf(EmptyStructureException.class);
    }
}
