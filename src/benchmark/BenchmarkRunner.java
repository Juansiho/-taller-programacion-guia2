package benchmark;

import estructuras.MyLinkedList;
import estructuras.MyStack;
import estructuras.MyQueue;
import estructuras.MyBST;

/**
 * Benchmarks the four data structures required by Guide #2 (Session 3)
 * at 1,000 / 10,000 / 100,000 elements, timing insert, search and delete,
 * and compares them against the theoretical Big-O from the guide's table.
 *
 * No java.util.* collections are used, only a hand-rolled Fisher-Yates
 * shuffle (int[] based) to generate non-repeating pseudo-random input,
 * so search/delete always target a real, existing element.
 */
public class BenchmarkRunner {

    public static void main(String[] args) {
        int[] sizes = {1_000, 10_000, 100_000};

        System.out.println("Estructura      | N        | Insertar (ms) | Buscar (ms) | Eliminar (ms)");
        System.out.println("-----------------------------------------------------------------------");
        for (int n : sizes) {
            benchmarkLinkedList(n);
            benchmarkStack(n);
            benchmarkQueue(n);
            benchmarkBST(n);
        }

        System.out.println();
        System.out.println("=== BST: arbol balanceado (orden aleatorio) vs degenerado (orden ordenado) ===");
        bstBalancedVsDegenerate(2_000);
    }

    // Simple linear congruential generator so the benchmark itself doesn't
    // depend on java.util.* either (keeps the whole exercise dependency-free).
    private static long seed = 88172645463325252L;

    private static long nextRandom() {
        seed ^= (seed << 13);
        seed ^= (seed >>> 7);
        seed ^= (seed << 17);
        return seed;
    }

    private static int[] shuffledRange(int n) {
        int[] values = new int[n];
        for (int i = 0; i < n; i++) values[i] = i;
        for (int i = n - 1; i > 0; i--) {
            int j = (int) (Math.floorMod(nextRandom(), (long) (i + 1)));
            int tmp = values[i]; values[i] = values[j]; values[j] = tmp;
        }
        return values;
    }

    private static void benchmarkLinkedList(int n) {
        int[] data = shuffledRange(n);
        MyLinkedList<Integer> list = new MyLinkedList<>();

        long t0 = System.nanoTime();
        for (int v : data) list.addLast(v);
        long tInsert = System.nanoTime() - t0;

        int target = data[n / 2];
        long t1 = System.nanoTime();
        list.contains(target);
        long tSearch = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        list.remove(target);
        long tDelete = System.nanoTime() - t2;

        printRow("LinkedList", n, tInsert, tSearch, tDelete);
    }

    private static void benchmarkStack(int n) {
        int[] data = shuffledRange(n);
        MyStack<Integer> stack = new MyStack<>();

        long t0 = System.nanoTime();
        for (int v : data) stack.push(v);
        long tInsert = System.nanoTime() - t0;

        int target = data[n / 2];
        long t1 = System.nanoTime();
        stack.contains(target);
        long tSearch = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        stack.pop(); // deletion for a stack always happens at the top -> O(1)
        long tDelete = System.nanoTime() - t2;

        printRow("Stack", n, tInsert, tSearch, tDelete);
    }

    private static void benchmarkQueue(int n) {
        int[] data = shuffledRange(n);
        MyQueue<Integer> queue = new MyQueue<>();

        long t0 = System.nanoTime();
        for (int v : data) queue.enqueue(v);
        long tInsert = System.nanoTime() - t0;

        int target = data[n / 2];
        long t1 = System.nanoTime();
        queue.contains(target);
        long tSearch = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        queue.dequeue(); // deletion for a queue always happens at the front -> O(1)
        long tDelete = System.nanoTime() - t2;

        printRow("Queue", n, tInsert, tSearch, tDelete);
    }

    private static void benchmarkBST(int n) {
        int[] data = shuffledRange(n); // random insertion order -> tree stays reasonably balanced
        MyBST<Integer> tree = new MyBST<>();

        long t0 = System.nanoTime();
        for (int v : data) tree.insert(v);
        long tInsert = System.nanoTime() - t0;

        int target = data[n / 2];
        long t1 = System.nanoTime();
        tree.search(target);
        long tSearch = System.nanoTime() - t1;

        long t2 = System.nanoTime();
        tree.delete(target);
        long tDelete = System.nanoTime() - t2;

        printRow("BST (random)", n, tInsert, tSearch, tDelete);
        System.out.printf("   -> height with n=%,d random inserts: %d (theoretical ~log2(n) = %.1f)%n",
                n, tree.height(), Math.log(n) / Math.log(2));
    }

    /** Guiding question 1: balanced (random order) vs degenerate (sorted order) BST. */
    private static void bstBalancedVsDegenerate(int n) {
        MyBST<Integer> balanced = new MyBST<>();
        for (int v : shuffledRange(n)) balanced.insert(v);

        MyBST<Integer> degenerate = new MyBST<>();
        for (int i = 0; i < n; i++) degenerate.insert(i); // already sorted -> worst case

        int target = n - 1; // deepest possible element in the degenerate tree

        long t0 = System.nanoTime();
        balanced.search(target);
        long tBalanced = System.nanoTime() - t0;

        long t1 = System.nanoTime();
        degenerate.search(target);
        long tDegenerate = System.nanoTime() - t1;

        System.out.printf("n = %,d%n", n);
        System.out.printf("  Balanced  tree height = %-6d search(%d) = %.3f ms%n",
                balanced.height(), target, tBalanced / 1_000_000.0);
        System.out.printf("  Degenerate tree height = %-6d search(%d) = %.3f ms%n",
                degenerate.height(), target, tDegenerate / 1_000_000.0);
        System.out.printf("  Degenerate height equals n-1 (%d) -> the tree behaves like a linked list.%n", n - 1);
    }

    private static void printRow(String name, int n, long insertNs, long searchNs, long deleteNs) {
        System.out.printf("%-16s | %-8d | %-13.3f | %-11.3f | %-13.3f%n",
                name, n, insertNs / 1_000_000.0, searchNs / 1_000_000.0, deleteNs / 1_000_000.0);
    }
}
