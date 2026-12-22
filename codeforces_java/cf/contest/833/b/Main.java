import java.util.*;
import java.util.stream.*;
import java.util.function.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] w && (Integer) Integer.parseInt(w[0]) instanceof Integer n && (Integer) Integer.parseInt(w[1]) instanceof Integer k
                && IntStream.rangeClosed(0, n).map(i -> i == 0 ? 0 : Integer.parseInt(w[1 + i])).toArray() instanceof int[] a
                && new int[n + 2] instanceof int[] cnt && new int[n + 2] instanceof int[] pv
                && IntStream.rangeClosed(1, n).allMatch(i -> (pv[i] = cnt[a[i]]) >= 0 && (cnt[a[i]] = i) > 0)
                && new int[262144] instanceof int[] t
                && (IntPredicate) (u -> (t[2 * u] = t[4 * u] + t[4 * u + 2]) >= 0 && (t[2 * u + 1] = Math.max(t[4 * u + 1], t[4 * u] + t[4 * u + 3])) != Integer.MIN_VALUE) instanceof IntPredicate up
                && (IntPredicate) (v -> up.test(v >> 1) && up.test(v >> 2) && up.test(v >> 3) && up.test(v >> 4) && up.test(v >> 5) && up.test(v >> 6) && up.test(v >> 7) && up.test(v >> 8) && up.test(v >> 9) && up.test(v >> 10) && up.test(v >> 11) && up.test(v >> 12) && up.test(v >> 13) && up.test(v >> 14) && up.test(v >> 15) && up.test(v >> 16)) instanceof IntPredicate cl
                && new int[][]{IntStream.rangeClosed(0, n).map(i -> i == 0 ? 0 : -1000000000).toArray(), IntStream.rangeClosed(0, n).map(i -> -1000000000).toArray()} instanceof int[][] dp
                && IntStream.range(0, k).allMatch(j -> dp[j & 1] instanceof int[] pr && dp[1 - (j & 1)] instanceof int[] cu && (cu[0] = -1000000000) < 0
                        && IntStream.range(0, 65536).filter(u -> (t[2 * (65536 + u) + 1] = u < n ? pr[u] - u : -1000000000) > 0 || (t[2 * (65536 + u)] = 0) > 0).count() == 0
                        && IntStream.range(1, 65536).filter(u -> !up.test(65536 - u)).count() == 0
                        && IntStream.rangeClosed(1, n).filter(i -> !(++t[2 * (65536 + pv[i])] > 0 && ++t[2 * (65536 + pv[i]) + 1] != Integer.MIN_VALUE && cl.test(65536 + pv[i]) && (cu[i] = t[3]) != Integer.MIN_VALUE)).count() == 0)
                ? dp[k & 1][n] : "");
    }
}
