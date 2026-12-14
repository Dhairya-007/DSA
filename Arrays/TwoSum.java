import java.util.*;

/** Two Sum with a hash map. O(n) time, O(n) space. */
public class TwoSum {
    static int[] twoSum(int[] a, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            Integer j = seen.get(target - a[i]);
            if (j != null) return new int[] {j, i};
            seen.put(a[i], i);
        }
        return new int[0];
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(Arrays.toString(twoSum(new int[] {2, 7, 11, 15}, 9)), "[0, 1]");
        check(twoSum(new int[] {1, 2}, 9).length, 0);
        System.out.println("TwoSum: ok");
    }
}
