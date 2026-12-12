import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && new boolean[n + 1] instanceof boolean[] vis && new int[n + 1] instanceof int[] cnt
                && IntStream.rangeClosed(1, n).filter(i -> !vis[i]).allMatch(i -> ++cnt[(int) Stream.iterate(i, j -> !vis[j], j -> o[1 + j]).filter(j -> vis[j] = true).count()] > 0)
                && (Integer) IntStream.rangeClosed(1, n).map(l -> cnt[l] * (l / 2)).sum() instanceof Integer half
                && (Integer) (k / 64 + 1) instanceof Integer W && new long[W] instanceof long[] dp && (dp[0] = 1) > 0
                && IntStream.rangeClosed(1, k).filter(l -> cnt[l] > 0).flatMap(l -> IntStream.concat(IntStream.iterate(1, q -> q * 2).takeWhile(q -> q <= cnt[l] - q + 1), IntStream.of(cnt[l] - (Integer.highestOneBit(cnt[l] + 1) - 1))).filter(q -> q > 0).mapToLong(q -> (long) q * l).filter(w -> w <= k).mapToInt(w -> (int) w))
                        .allMatch(w -> (Integer) (w >> 6) instanceof Integer q && (Integer) (w & 63) instanceof Integer r
                            && IntStream.iterate(W - 1, i -> i >= q, i -> i - 1).allMatch(i -> (dp[i] |= (dp[i - q] << r) | (i - q - 1 >= 0 ? dp[i - q - 1] >>> 1 >>> (63 - r) : 0)) != 0 || true))
                ? ((dp[k >> 6] >>> (k & 63) & 1) == 1 ? k : k + 1) + " " + Math.min(n, k + Math.min(k, half)) : "");
    }
}
