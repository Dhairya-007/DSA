import java.util.*;

/** Largest container between two lines, moving the shorter side. O(n) time. */
public class ContainerWithMostWater {
    static int maxArea(int[] h) {
        int l = 0, r = h.length - 1, best = 0;
        while (l < r) {
            best = Math.max(best, Math.min(h[l], h[r]) * (r - l));
            if (h[l] < h[r]) l++; else r--;
        }
        return best;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(maxArea(new int[] {1, 8, 6, 2, 5, 4, 8, 3, 7}), 49);
        System.out.println("ContainerWithMostWater: ok");
    }
}
