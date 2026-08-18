package benchmark;

import estructuras.MyBST;

/**
 * Small, readable demonstration for guiding question 1 (Session 3):
 * search trace on a balanced BST vs. a degenerate BST, both with the
 * same 15 elements, only inserted in a different order.
 */
public class Q1Demo {
    public static void main(String[] args) {
        int[] balancedOrder = {8, 4, 12, 2, 6, 10, 14, 1, 3, 5, 7, 9, 11, 13, 15}; // level-order -> balanced
        int[] sortedOrder =   {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}; // sorted -> degenerate

        MyBST<Integer> balanced = new MyBST<>();
        for (int v : balancedOrder) balanced.insert(v);

        MyBST<Integer> degenerate = new MyBST<>();
        for (int v : sortedOrder) degenerate.insert(v);

        System.out.println("n = 15 elements in both trees");
        System.out.println("Balanced tree height   = " + balanced.height() + " (theoretical floor(log2(15)) = 3)");
        System.out.println("Degenerate tree height  = " + degenerate.height() + " (n - 1 = 14, a disguised linked list)");

        System.out.println("\nSearching for 15 in the BALANCED tree:");
        balanced.searchWithTrace(15);

        System.out.println("\nSearching for 15 in the DEGENERATE tree:");
        degenerate.searchWithTrace(15);
    }
}
