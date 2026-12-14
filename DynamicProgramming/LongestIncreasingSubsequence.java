import java.util.*;

/** Longest increasing subsequence with patience sorting. O(n log n) time. */
public class LongestIncreasingSubsequence {
    static int lis(int[] a) {
        int[] tails = new int[a.length];
        int n = 0;
        for (int x : a) {
            int i = Arrays.binarySearch(tails, 0, n, x);
            if (i < 0) i = -i - 1;
            tails[i] = x;
            if (i == n) n++;
        }
        return n;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(lis(new int[] {10, 9, 2, 5, 3, 7, 101, 18}), 4);
        check(lis(new int[] {7, 7, 7}), 1);
        System.out.println("LongestIncreasingSubsequence: ok");
    }
}
