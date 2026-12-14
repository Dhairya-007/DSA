import java.util.*;

/** First and last index of a value in a sorted array. O(log n) time. */
public class FirstAndLastPosition {
    static int lowerBound(int[] a, int t) {
        int l = 0, r = a.length;
        while (l < r) { int m = (l + r) >>> 1; if (a[m] < t) l = m + 1; else r = m; }
        return l;
    }

    static int[] range(int[] a, int t) {
        int first = lowerBound(a, t);
        if (first == a.length || a[first] != t) return new int[] {-1, -1};
        return new int[] {first, lowerBound(a, t + 1) - 1};
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(Arrays.toString(range(new int[] {5, 7, 7, 8, 8, 10}, 8)), "[3, 4]");
        check(Arrays.toString(range(new int[] {5, 7}, 6)), "[-1, -1]");
        System.out.println("FirstAndLastPosition: ok");
    }
}
