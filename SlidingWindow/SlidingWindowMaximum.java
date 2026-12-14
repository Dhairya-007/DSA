import java.util.*;

/** Maximum of every window of size k with a monotonic deque. O(n) time. */
public class SlidingWindowMaximum {
    static int[] maxWindow(int[] a, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        int[] out = new int[a.length - k + 1];
        for (int i = 0; i < a.length; i++) {
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();
            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) dq.pollLast();
            dq.addLast(i);
            if (i >= k - 1) out[i - k + 1] = a[dq.peekFirst()];
        }
        return out;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(Arrays.toString(maxWindow(new int[] {1, 3, -1, -3, 5, 3, 6, 7}, 3)), "[3, 3, 5, 5, 6, 7]");
        System.out.println("SlidingWindowMaximum: ok");
    }
}
