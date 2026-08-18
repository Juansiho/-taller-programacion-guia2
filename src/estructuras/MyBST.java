package estructuras;

/**
 * A Binary Search Tree (BST) implemented from scratch with Java Generics.
 * Elements must implement {@link Comparable} so the tree can order them.
 * Does not use any class from java.util.*.
 *
 * IMPORTANT: this is a plain (unbalanced) BST. Its performance depends
 * entirely on insertion order - see {@link #height()} and the class
 * JavaDoc on each method for the balanced vs. degenerate discussion
 * required by Session 3, guiding question 1.
 *
 * @param <T> the type of elements stored in the tree, must be Comparable
 * @author Juan Camilo Ramirez Puerta
 */
public class MyBST<T extends Comparable<T>> {

    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;
        Node(T data) { this.data = data; }
    }

    private Node<T> root;
    private int size;

    /**
     * Inserts a value into the tree, keeping the BST ordering property
     * (left subtree &lt; node &lt; right subtree). Duplicates are ignored.
     * @param value value to insert
     * @complexity O(log n) average case on a balanced tree, O(n) worst case
     *             on a degenerate tree (e.g. inserting already-sorted data,
     *             which turns the tree into a linked list).
     */
    public void insert(T value) {
        if (root == null) {
            root = new Node<>(value);
            size++;
            return;
        }
        // Implemented iteratively (not recursively) on purpose: a recursive
        // version would recurse as deep as the tree's height, and on a
        // degenerate (sorted-input) tree that height equals n, which can
        // blow the call stack for large n. See guiding question 1.
        Node<T> current = root;
        while (true) {
            int cmp = value.compareTo(current.data);
            if (cmp == 0) {
                return; // duplicate, ignored
            } else if (cmp < 0) {
                if (current.left == null) {
                    current.left = new Node<>(value);
                    size++;
                    return;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node<>(value);
                    size++;
                    return;
                }
                current = current.right;
            }
        }
    }

    /**
     * Searches for a value in the tree.
     * @param value value to search
     * @return true if the value is present
     * @complexity O(log n) average case (height of a balanced tree),
     *             O(n) worst case on a degenerate tree.
     */
    public boolean search(T value) {
        Node<T> current = root;
        while (current != null) {
            int cmp = value.compareTo(current.data);
            if (cmp == 0) return true;
            current = cmp < 0 ? current.left : current.right;
        }
        return false;
    }

    /**
     * Same logic as {@link #search(Comparable)} but prints every node it
     * visits along the way. Used only for the balanced-vs-degenerate
     * analysis (Session 3, guiding question 1); not needed in production code.
     * @param value value to search
     * @return true if found
     * @complexity O(log n) average / O(n) worst case, same as search().
     */
    public boolean searchWithTrace(T value) {
        Node<T> current = root;
        int step = 0;
        while (current != null) {
            step++;
            int cmp = value.compareTo(current.data);
            String move = cmp == 0 ? "FOUND" : (cmp < 0 ? "go left" : "go right");
            System.out.println("  step " + step + ": visiting " + current.data + " -> " + move);
            if (cmp == 0) return true;
            current = cmp < 0 ? current.left : current.right;
        }
        System.out.println("  step " + (step + 1) + ": null reached -> NOT FOUND");
        return false;
    }

    /**
     * Deletes a value from the tree, handling the three classic cases:
     * leaf node, node with one child, and node with two children
     * (replaced by its in-order successor).
     * @param value value to delete
     * @complexity O(log n) average case, O(n) worst case on a degenerate tree.
     */
    public void delete(T value) {
        int before = size;
        root = deleteRec(root, value);
        if (size == before) {
            // value was not present, size unchanged - nothing else to do
        }
    }

    private Node<T> deleteRec(Node<T> node, T value) {
        if (node == null) return null;
        int cmp = value.compareTo(node.data);
        if (cmp < 0) {
            node.left = deleteRec(node.left, value);
        } else if (cmp > 0) {
            node.right = deleteRec(node.right, value);
        } else {
            // node found: the 3 classic BST deletion cases
            if (node.left == null && node.right == null) {          // case 1: leaf
                size--;
                return null;
            } else if (node.left == null) {                          // case 2: one child (right)
                size--;
                return node.right;
            } else if (node.right == null) {                         // case 2: one child (left)
                size--;
                return node.left;
            } else {                                                  // case 3: two children
                T successor = minValue(node.right);
                node.data = successor;
                node.right = deleteRec(node.right, successor); // does not double-decrement: value now differs
            }
        }
        return node;
    }

    private T minValue(Node<T> node) {
        while (node.left != null) node = node.left;
        return node.data;
    }

    /**
     * Height of the tree (number of edges on the longest root-to-leaf path).
     * An empty tree has height -1, a single node has height 0.
     * Used to compare a balanced tree (height near log2(n)) against a
     * degenerate one (height near n-1) - see guiding question 1.
     * @return the height of the tree
     * @complexity O(n) - every node must be visited once.
     */
    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node<T> node) {
        if (node == null) return -1;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    /**
     * In-order traversal (left, node, right), which visits elements in
     * ascending order for a valid BST. Useful to verify correctness.
     * @return a String with all elements in ascending order
     * @complexity O(n) - every node is visited exactly once.
     */
    public String inorder() {
        StringBuilder sb = new StringBuilder();
        inorderRec(root, sb);
        return sb.toString().trim();
    }

    private void inorderRec(Node<T> node, StringBuilder sb) {
        if (node == null) return;
        inorderRec(node.left, sb);
        sb.append(node.data).append(" ");
        inorderRec(node.right, sb);
    }

    /** @complexity O(1) */
    public boolean isEmpty() { return size == 0; }

    /** @complexity O(1) */
    public int size() { return size; }
}
