import java.util.*;

/** Search in a rotated sorted array. O(log n) time. */
public class SearchRotatedArray {
    static int search(int[] a, int t) {
        int l = 0, r = a.length - 1;
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (a[m] == t) return m;
            if (a[l] <= a[m]) { if (a[l] <= t && t < a[m]) r = m - 1; else l = m + 1; }
            else { if (a[m] < t && t <= a[r]) l = m + 1; else r = m - 1; }
        }
        return -1;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(search(new int[] {4, 5, 6, 7, 0, 1, 2}, 0), 4);
        check(search(new int[] {4, 5, 6, 7, 0, 1, 2}, 3), -1);
        System.out.println("SearchRotatedArray: ok");
    }
}
