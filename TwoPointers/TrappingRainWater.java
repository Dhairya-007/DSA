import java.util.*;

/** Trapped rain water with two pointers. O(n) time, O(1) space. */
public class TrappingRainWater {
    static int trap(int[] h) {
        int l = 0, r = h.length - 1, lm = 0, rm = 0, sum = 0;
        while (l < r) {
            if (h[l] < h[r]) { lm = Math.max(lm, h[l]); sum += lm - h[l++]; }
            else { rm = Math.max(rm, h[r]); sum += rm - h[r--]; }
        }
        return sum;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(trap(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}), 6);
        System.out.println("TrappingRainWater: ok");
    }
}
