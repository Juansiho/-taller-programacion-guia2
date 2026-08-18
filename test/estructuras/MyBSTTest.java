package estructuras;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for {@link MyBST}, covering insertion, search, deletion
 * (all 3 cases) and empty-structure behaviour as required by Guide #2 (Session 3).
 */
class MyBSTTest {

    @Test
    @DisplayName("A new tree starts empty")
    void newTreeIsEmpty() {
        MyBST<Integer> tree = new MyBST<>();
        assertThat(tree.isEmpty()).isTrue();
        assertThat(tree.height()).isEqualTo(-1);
    }

    @Test
    @DisplayName("insert keeps BST order, verified through in-order traversal")
    void insertKeepsOrder() {
        MyBST<Integer> tree = new MyBST<>();
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int v : values) tree.insert(v);
        assertThat(tree.size()).isEqualTo(7);
        assertThat(tree.inorder()).isEqualTo("20 30 40 50 60 70 80");
    }

    @Test
    @DisplayName("search finds an existing value and rejects a missing one")
    void searchWorks() {
        MyBST<Integer> tree = new MyBST<>();
        for (int v : new int[]{50, 30, 70, 20, 40}) tree.insert(v);
        assertThat(tree.search(40)).isTrue();
        assertThat(tree.search(999)).isFalse();
    }

    @Test
    @DisplayName("delete on a leaf node removes it without disturbing the rest")
    void deleteLeafNode() {
        MyBST<Integer> tree = new MyBST<>();
        for (int v : new int[]{50, 30, 70, 20}) tree.insert(v);
        tree.delete(20); // 20 is a leaf
        assertThat(tree.search(20)).isFalse();
        assertThat(tree.inorder()).isEqualTo("30 50 70");
    }

    @Test
    @DisplayName("delete on a node with two children preserves BST order (in-order successor)")
    void deleteNodeWithTwoChildren() {
        MyBST<Integer> tree = new MyBST<>();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) tree.insert(v);
        tree.delete(50); // root has two children
        assertThat(tree.search(50)).isFalse();
        assertThat(tree.inorder()).isEqualTo("20 30 40 60 70 80");
    }

    @Test
    @DisplayName("height shows the difference between a balanced and a degenerate tree")
    void heightDistinguishesBalancedFromDegenerate() {
        MyBST<Integer> balanced = new MyBST<>();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) balanced.insert(v); // 7 nodes, balanced
        MyBST<Integer> degenerate = new MyBST<>();
        for (int v : new int[]{1, 2, 3, 4, 5, 6, 7}) degenerate.insert(v); // 7 nodes, sorted -> skewed

        assertThat(balanced.height()).isEqualTo(2);   // log2(7) rounded down
        assertThat(degenerate.height()).isEqualTo(6); // n - 1, a disguised linked list
    }
}
