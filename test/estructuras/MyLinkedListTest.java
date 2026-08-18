package estructuras;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Unit tests for {@link MyLinkedList}, covering insertion, search,
 * deletion and empty-structure behaviour as required by Guide #2 (Session 3).
 */
class MyLinkedListTest {

    @Test
    @DisplayName("A new list starts empty")
    void newListIsEmpty() {
        MyLinkedList<String> list = new MyLinkedList<>();
        assertThat(list.isEmpty()).isTrue();
        assertThat(list.size()).isZero();
    }

    @Test
    @DisplayName("addFirst and addLast insert in the expected order")
    void insertionKeepsOrder() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addLast(2);
        list.addLast(3);
        list.addFirst(1);
        assertThat(list.size()).isEqualTo(3);
        assertThat(list.get(0)).isEqualTo(1);
        assertThat(list.get(1)).isEqualTo(2);
        assertThat(list.get(2)).isEqualTo(3);
    }

    @Test
    @DisplayName("contains finds an existing element and rejects a missing one")
    void containsWorks() {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("chat-1");
        list.addLast("chat-2");
        assertThat(list.contains("chat-2")).isTrue();
        assertThat(list.contains("chat-99")).isFalse();
    }

    @Test
    @DisplayName("remove deletes the first occurrence and updates size")
    void removeDeletesElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        boolean removed = list.remove(20);
        assertThat(removed).isTrue();
        assertThat(list.size()).isEqualTo(2);
        assertThat(list.contains(20)).isFalse();
        assertThat(list.get(1)).isEqualTo(30);
    }

    @Test
    @DisplayName("removeFirst on an empty list throws EmptyStructureException")
    void removeFirstOnEmptyThrows() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        assertThatThrownBy(list::removeFirst).isInstanceOf(EmptyStructureException.class);
    }

    @Test
    @DisplayName("tail pointer stays correct after removing the last element")
    void tailStaysConsistentAfterRemovingLast() {
        MyLinkedList<Integer> list = new MyLinkedList<>();
        list.addLast(1);
        list.remove(1);
        // if tail was left dangling, addLast would silently fail to link correctly
        list.addLast(99);
        assertThat(list.get(0)).isEqualTo(99);
        assertThat(list.size()).isEqualTo(1);
    }
}
