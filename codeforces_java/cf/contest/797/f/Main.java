
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 4] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n0 && (Integer) o[1] instanceof Integer m
                && new int[]{n0, 0} instanceof int[] nn
                && Arrays.copyOfRange(o, 2, 2 + nn[0]) instanceof int[] mice && IntStream.of(0).peek(z -> Arrays.sort(mice)).sum() == 0
                && IntStream.range(0, m).boxed().sorted(Comparator.comparingInt((Integer j) -> o[2 + nn[0] + 2 * j])).mapToInt(Integer::intValue).toArray() instanceof int[] ord
                && new long[2][nn[0] + 1] instanceof long[][] dp && IntStream.rangeClosed(1, nn[0]).allMatch(i -> (dp[0][i] = 100000000000000000L) > 0)
                && new long[nn[0] + 1] instanceof long[] S && new long[nn[0] + 1] instanceof long[] vv
                && new long[nn[0] + 1] instanceof long[] pre && new long[nn[0] + 1] instanceof long[] suf
                && new int[4] instanceof int[] par && new int[2] instanceof int[] rc
                && IntStream.range(0, m).allMatch(jj -> (Integer) ord[jj] instanceof Integer j
                        && (Integer) o[2 + nn[0] + 2 * j] instanceof Integer pp0 && (Integer) Math.min(o[3 + nn[0] + 2 * j], nn[0]) instanceof Integer cc0
                        && new int[]{pp0, cc0, cc0 + 1, nn[0]} instanceof int[] hv
                        && dp[par[0]] instanceof long[] od && dp[1 - par[0]] instanceof long[] nd
                        && IntStream.rangeClosed(0, hv[3]).reduce(0, (q, i) -> (S[i] = i == 0 ? 0 : S[i - 1] + Math.abs((long) mice[i - 1] - hv[0])) >= 0
                                && (vv[i] = od[i] >= 100000000000000000L ? 100000000000000000L : od[i] - S[i]) <= 100000000000000000L
                                && (pre[i] = (rc[0] = i == 0 ? 0 : rc[0] + 1 == hv[2] ? 0 : rc[0] + 1) == 0 ? vv[i] : Math.min(pre[i - 1], vv[i])) <= 100000000000000000L
                                && (i >= hv[1] || (nd[i] = Math.min(100000000000000000L, S[i] + pre[i])) >= 0) ? 0 : 1) == 0
                        && (rc[1] = hv[3] % hv[2]) >= 0
                        && IntStream.rangeClosed(0, hv[3]).reduce(0, (q, t) -> (t == 0 || (rc[1] = rc[1] == 0 ? hv[2] - 1 : rc[1] - 1) >= 0)
                                && (vv[hv[3] - t] = t == 0 || rc[1] == hv[2] - 1 ? vv[hv[3] - t] : Math.min(vv[hv[3] - t + 1], vv[hv[3] - t])) <= 100000000000000000L
                                && (hv[3] - t + hv[1] > hv[3] || (nd[hv[3] - t + hv[1]] = Math.min(100000000000000000L, S[hv[3] - t + hv[1]] + Math.min(vv[hv[3] - t], pre[hv[3] - t + hv[1]]))) >= 0) ? 0 : 1) == 0
                        && (par[0] ^= 1) >= 0)
                ? (dp[par[0]][nn[0]] >= 100000000000000000L ? -1L : dp[par[0]][nn[0]]) : "");
    }
}
