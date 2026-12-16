import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Integer) sc.nextInt() instanceof Integer k
                && IntStream.range(0, k).map(i -> sc.nextInt()).toArray() instanceof int[] a
                && (Long) IntStream.of(a).mapToLong(x -> x / 4).sum() instanceof Long chunks && (Long) Math.min(chunks, n) instanceof Long t && (Long) (n - t) instanceof Long M
                && (Long) (chunks - t) instanceof Long e
                && new long[4] instanceof long[] c && IntStream.of(a).allMatch(x -> ++c[x % 4] > 0)
                ? ((M == 0 ? 2 * e + IntStream.of(a).map(x -> (x % 4 + 1) / 2).sum() <= 2 * n
                        : new long[]{2L * n + M, M} instanceof long[] s && (Long) Math.min(c[3], s[1]) instanceof Long u && (s[1] -= u) >= 0 && (s[0] -= u + 2 * (c[3] - u)) > -1000000000000L && s[0] >= 0
                                && (Long) Math.min(c[2], s[0]) instanceof Long v && (s[0] -= v) >= 0 && (s[1] -= 2 * (c[2] - v)) > -1000000000000L && s[1] >= 0
                                && (Long) Math.min(c[1], s[1]) instanceof Long w && (s[1] -= w) >= 0 && (s[0] -= c[1] - w) > -1000000000000L && s[0] >= 0) ? "YES" : "NO") : "");
    }
}
