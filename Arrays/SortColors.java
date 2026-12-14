import java.util.*;

/** Dutch national flag partition of 0s, 1s and 2s. O(n) time, one pass. */
public class SortColors {
    static int[] sort(int[] a) {
        int lo = 0, mid = 0, hi = a.length - 1;
        while (mid <= hi) {
            if (a[mid] == 0) swap(a, lo++, mid++);
            else if (a[mid] == 2) swap(a, mid, hi--);
            else mid++;
        }
        return a;
    }

    static void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(Arrays.toString(sort(new int[] {2, 0, 2, 1, 1, 0})), "[0, 0, 1, 1, 2, 2]");
        System.out.println("SortColors: ok");
    }
}
