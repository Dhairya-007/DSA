import java.util.*;

/** Unique triplets that sum to zero, sorting plus two pointers. O(n^2) time. */
public class ThreeSum {
    static List<List<Integer>> threeSum(int[] a) {
        Arrays.sort(a);
        List<List<Integer>> out = new ArrayList<>();
        for (int i = 0; i + 2 < a.length; i++) {
            if (i > 0 && a[i] == a[i - 1]) continue;
            int l = i + 1, r = a.length - 1;
            while (l < r) {
                int s = a[i] + a[l] + a[r];
                if (s < 0) l++;
                else if (s > 0) r--;
                else {
                    out.add(List.of(a[i], a[l], a[r]));
                    l++;
                    while (l < r && a[l] == a[l - 1]) l++;
                }
            }
        }
        return out;
    }

    static void check(Object got, Object want) {
        if (!got.equals(want)) throw new AssertionError(got + " != " + want);
    }

    public static void main(String[] args) {
        check(threeSum(new int[] {-1, 0, 1, 2, -1, -4}).toString(), "[[-1, -1, 2], [-1, 0, 1]]");
        System.out.println("ThreeSum: ok");
    }
}
