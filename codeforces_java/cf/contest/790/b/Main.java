import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && new int[n + 1] instanceof int[] hd && new int[2 * n] instanceof int[] nx && new int[2 * n] instanceof int[] to
                && IntStream.rangeClosed(0, n).allMatch(i -> (hd[i] = -1) < 0)
                && IntStream.range(0, 2 * (n - 1)).allMatch(e -> (to[e] = o[2 + (e ^ 1)]) >= 0 && (nx[e] = hd[o[2 + e]]) > -2 && (hd[o[2 + e]] = e) >= 0)
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] dep && new int[n] instanceof int[] ord && new int[]{1} instanceof int[] sz && (ord[0] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> Stream.iterate(hd[ord[i]], e -> e >= 0, e -> nx[e]).allMatch(e -> to[e] == par[ord[i]] || (par[to[e]] = ord[i]) + (dep[to[e]] = dep[ord[i]] + 1) + (ord[sz[0]++] = to[e]) > 0))
                && new long[n + 1][k] instanceof long[][] dp && new long[n + 1] instanceof long[] size && new long[k + 1] instanceof long[] cnt
                && IntStream.rangeClosed(1, n).allMatch(v -> ++dp[v][dep[v] % k] + ++size[v] > 0)
                && IntStream.iterate(n - 1, i -> i >= 1, i -> i - 1).allMatch(i -> (Integer) ord[i] instanceof Integer c && (Integer) par[c] instanceof Integer v
                        && (cnt[k] += size[c] * (n - size[c])) >= 0 && IntStream.range(0, k * k).allMatch(z -> (cnt[((z / k + z % k - 2 * dep[v]) % k + 2 * k) % k] += dp[v][z / k] * dp[c][z % k]) >= 0)
                        && IntStream.range(0, k).allMatch(r -> (dp[v][r] += dp[c][r]) >= 0) && (size[v] += size[c]) > 0)
                ? (cnt[k] + IntStream.range(1, k).mapToLong(r -> cnt[r] * (k - r)).sum()) / k : "");
    }
}
