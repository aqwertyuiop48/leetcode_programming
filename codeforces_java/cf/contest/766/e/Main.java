import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 1] instanceof int[] hd && new int[2 * n] instanceof int[] nx && new int[2 * n] instanceof int[] to
                && IntStream.rangeClosed(0, n).allMatch(i -> (hd[i] = -1) < 0)
                && IntStream.range(0, 2 * (n - 1)).allMatch(e -> (to[e] = o[1 + n + (e ^ 1)]) >= 0 && (nx[e] = hd[o[1 + n + e]]) > -2 && (hd[o[1 + n + e]] = e) >= 0)
                && new int[n + 1] instanceof int[] par && new int[n] instanceof int[] ord && new int[]{1} instanceof int[] sz && (ord[0] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> Stream.iterate(hd[ord[i]], e -> e >= 0, e -> nx[e]).allMatch(e -> to[e] == par[ord[i]] || (par[to[e]] = ord[i]) + (ord[sz[0]++] = to[e]) > 0))
                && new long[n + 1] instanceof long[] d0 && new long[n + 1] instanceof long[] d1
                ? IntStream.range(0, 20).mapToLong(b -> new long[1] instanceof long[] odd && IntStream.rangeClosed(1, n).allMatch(v -> (d0[v] = 1 - (o[v] >> b & 1)) + (d1[v] = o[v] >> b & 1) + (odd[0] += o[v] >> b & 1) > 0)
                        && IntStream.iterate(n - 1, i -> i >= 1, i -> i - 1).allMatch(i -> (Integer) ord[i] instanceof Integer v && (Integer) par[v] instanceof Integer p && (odd[0] += d0[p] * d1[v] + d1[p] * d0[v]) >= 0
                            && ((o[p] >> b & 1) == 1 ? (d0[p] += d1[v]) + (d1[p] += d0[v]) : (d0[p] += d0[v]) + (d1[p] += d1[v])) > 0) ? odd[0] << b : 0).sum() : "");
    }
}
