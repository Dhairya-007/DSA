import java.util.*;

/** Maximum subarray sum with Kadane's algorithm. O(n) time, O(1) space. */
public class MaxSubarray {
    static int maxSubarray(int[] a) {
        int best = a[0], cur = a[0];
        for (int i = 1; i < a.length; i++) {
            cur = Math.max(a[i], cur + a[i]);
            best = Math.max(best, cur);
        }
        return best;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(maxSubarray(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}), 6);
        check(maxSubarray(new int[] {-3, -1, -2}), -1);
        System.out.println("MaxSubarray: ok");
    }
}
