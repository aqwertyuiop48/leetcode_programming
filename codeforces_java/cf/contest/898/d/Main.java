import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Integer.valueOf(v[0]) instanceof Integer n
            && Integer.valueOf(v[1]) instanceof Integer m
            && Integer.valueOf(v[2]) instanceof Integer k
            && IntStream.range(0, n).map(i -> v[3 + i]).sorted().toArray() instanceof int[] a
            && new int[n] instanceof int[] kept
            && new int[]{0} instanceof int[] tl
            && IntStream.range(0, n).filter(i ->
                Integer.valueOf(Arrays.binarySearch(kept, 0, tl[0], a[i] - m + 1)) instanceof Integer r
                && tl[0] - (r >= 0 ? r : -r - 1) < k - 1
                && (kept[tl[0]++] = a[i]) >= 0).count() >= 0
            ? n - tl[0] : "");
    }
}
