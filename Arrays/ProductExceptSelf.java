import java.util.*;

/** Product of array except self without division. O(n) time. */
public class ProductExceptSelf {
    static int[] product(int[] a) {
        int[] out = new int[a.length];
        int left = 1, right = 1;
        for (int i = 0; i < a.length; i++) { out[i] = left; left *= a[i]; }
        for (int i = a.length - 1; i >= 0; i--) { out[i] *= right; right *= a[i]; }
        return out;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(Arrays.toString(product(new int[] {1, 2, 3, 4})), "[24, 12, 8, 6]");
        check(Arrays.toString(product(new int[] {0, 4})), "[4, 0]");
        System.out.println("ProductExceptSelf: ok");
    }
}
