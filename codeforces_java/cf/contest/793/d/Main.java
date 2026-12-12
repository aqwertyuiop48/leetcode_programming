import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) o[2] instanceof Integer m
                && new int[n + 2] instanceof int[] hd && new int[m + 1] instanceof int[] nx && new int[m + 1] instanceof int[] to && new int[m + 1] instanceof int[] wt
                && IntStream.of(0).peek(z -> Arrays.fill(hd, -1)).sum() == 0
                && IntStream.range(0, m).allMatch(e -> (to[e] = o[4 + 3 * e]) > 0 && (wt[e] = o[5 + 3 * e]) > 0 && (nx[e] = hd[o[3 + 3 * e]]) >= -1 && (hd[o[3 + 3 * e]] = e) >= 0)
                && (Integer) (n + 2) instanceof Integer W && new int[Math.max(1, k) * W * W * 2] instanceof int[] dp
                && IntStream.rangeClosed(1, k - 1).allMatch(cnt -> IntStream.rangeClosed(1, n + 1).allMatch(l -> IntStream.iterate(n, r -> r >= l - 1, r -> r - 1).allMatch(r -> IntStream.range(0, 2).allMatch(side ->
                        (Integer) (side == 0 ? l - 1 : r + 1) instanceof Integer cur
                                && (dp[((cnt * W + l) * W + r) * 2 + side] = cur < 1 || cur > n || l > r ? 1000000000
                                        : IntStream.iterate(hd[cur], e -> e != -1, e -> nx[e]).filter(e -> to[e] >= l && to[e] <= r)
                                                .map(e -> wt[e] + Math.min(dp[(((cnt - 1) * W + l) * W + to[e] - 1) * 2 + 1], dp[(((cnt - 1) * W + to[e] + 1) * W + r) * 2])).min().orElse(1000000000)) >= 0))))
                && (Integer) IntStream.rangeClosed(1, n).map(s -> Math.min(dp[(((k - 1) * W + 1) * W + s - 1) * 2 + 1], dp[(((k - 1) * W + s + 1) * W + n) * 2])).min().orElse(1000000000) instanceof Integer ans
                ? (ans >= 1000000000 ? -1 : ans) : "");
    }
}
