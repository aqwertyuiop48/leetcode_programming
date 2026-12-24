import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Integer) (int) o[1] instanceof Integer m && (Integer) (int) o[2] instanceof Integer k
                && (Long) 4000000000000000000L instanceof Long INF && (Integer) 1000002 instanceof Integer D
                && IntStream.range(0, m).boxed().sorted(Comparator.comparingLong(i -> o[3 + 4 * i])).mapToInt(i -> i).toArray() instanceof int[] ord
                && new long[D + 2] instanceof long[] pre && new long[D + k + 3] instanceof long[] suf && IntStream.range(0, D + 2).allMatch(i -> (pre[i] = INF) > 0) && IntStream.range(0, D + k + 3).allMatch(i -> (suf[i] = INF) > 0)
                && new long[n + 1] instanceof long[] b1 && new long[n + 1] instanceof long[] b2 && new long[2] instanceof long[] s1 && new long[2] instanceof long[] s2
                && IntStream.range(0, m).allMatch(z -> (Integer) ord[z] instanceof Integer i && (Integer) (int) o[3 + 4 * i] instanceof Integer d && (Integer) (int) o[4 + 4 * i] instanceof Integer f && (Integer) (int) o[5 + 4 * i] instanceof Integer t && (Long) o[6 + 4 * i] instanceof Long c
                        && (t != 0 || (s1[1] += b1[f] == 0 ? c : Math.min(c, b1[f]) - b1[f]) + (s1[0] += b1[f] == 0 ? 1 : 0) + (b1[f] = b1[f] == 0 ? c : Math.min(b1[f], c)) + (pre[d] = s1[0] == n ? s1[1] : INF) > Long.MIN_VALUE))
                && IntStream.range(0, m).allMatch(z -> (Integer) ord[m - 1 - z] instanceof Integer i && (Integer) (int) o[3 + 4 * i] instanceof Integer d && (Integer) (int) o[4 + 4 * i] instanceof Integer f && (Integer) (int) o[5 + 4 * i] instanceof Integer t && (Long) o[6 + 4 * i] instanceof Long c
                        && (f != 0 || (s2[1] += b2[t] == 0 ? c : Math.min(c, b2[t]) - b2[t]) + (s2[0] += b2[t] == 0 ? 1 : 0) + (b2[t] = b2[t] == 0 ? c : Math.min(b2[t], c)) + (suf[d] = s2[0] == n ? s2[1] : INF) > Long.MIN_VALUE))
                && IntStream.range(1, D + 2).allMatch(d -> (pre[d] = Math.min(pre[d], pre[d - 1])) > 0) && IntStream.range(0, D + 1).map(d -> D - d).allMatch(d -> (suf[d] = Math.min(suf[d], suf[d + 1])) > 0)
                && (Long) IntStream.rangeClosed(1, D).mapToLong(d -> pre[d] >= INF || suf[d + k + 1] >= INF ? INF : pre[d] + suf[d + k + 1]).min().getAsLong() instanceof Long best
                ? (best >= INF ? -1 : best) : "");
    }
}
