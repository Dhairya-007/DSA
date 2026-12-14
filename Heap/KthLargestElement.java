import java.util.*;

/** Kth largest element with a size-k min-heap. O(n log k) time. */
public class KthLargestElement {
    static int kth(int[] a, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : a) { pq.add(x); if (pq.size() > k) pq.poll(); }
        return pq.peek();
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(kth(new int[] {3, 2, 1, 5, 6, 4}, 2), 5);
        check(kth(new int[] {3, 2, 3, 1, 2, 4, 5, 5, 6}, 4), 4);
        System.out.println("KthLargestElement: ok");
    }
}
