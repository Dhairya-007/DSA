import java.util.*;

/** Largest rectangle in a histogram with a monotonic stack. O(n) time. */
public class LargestRectangleHistogram {
    static int largest(int[] h) {
        Deque<Integer> st = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i <= h.length; i++) {
            int cur = i == h.length ? 0 : h[i];
            while (!st.isEmpty() && h[st.peek()] >= cur) {
                int height = h[st.pop()];
                int left = st.isEmpty() ? -1 : st.peek();
                best = Math.max(best, height * (i - left - 1));
            }
            st.push(i);
        }
        return best;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(largest(new int[] {2, 1, 5, 6, 2, 3}), 10);
        check(largest(new int[] {4}), 4);
        System.out.println("LargestRectangleHistogram: ok");
    }
}
