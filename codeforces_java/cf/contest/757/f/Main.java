import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer s
                && new int[n + 1] instanceof int[] hd && new int[2 * m] instanceof int[] nx && new int[2 * m] instanceof int[] to && new int[2 * m] instanceof int[] wt
                && IntStream.rangeClosed(0, n).allMatch(i -> (hd[i] = -1) < 0)
                && IntStream.range(0, 2 * m).allMatch(e -> (Integer) o[3 + 3 * (e / 2) + (e & 1)] instanceof Integer a && (to[e] = o[3 + 3 * (e / 2) + 1 - (e & 1)]) > 0 && (wt[e] = o[5 + 3 * (e / 2)]) > 0 && (nx[e] = hd[a]) > -2 && (hd[a] = e) >= 0)
                && new long[n + 1] instanceof long[] dist && IntStream.rangeClosed(0, n).allMatch(i -> (dist[i] = Long.MAX_VALUE) > 0) && (dist[s] = 0) == 0
                && new PriorityQueue<long[]>((x, y) -> Long.compare(x[0], y[0])) instanceof PriorityQueue<long[]> pq && pq.add(new long[]{0, s})
                && new int[n] instanceof int[] ord && new int[1] instanceof int[] cnt
                && Stream.generate(pq::poll).takeWhile(Objects::nonNull).allMatch(c -> c[0] > dist[(int) c[1]] || (ord[cnt[0]++] = (int) c[1]) >= 0 && (dist[(int) c[1]] = -dist[(int) c[1]] - 1) < 0
                        && Stream.iterate(hd[(int) c[1]], e -> e >= 0, e -> nx[e]).allMatch(e -> dist[to[e]] < 0 || c[0] + wt[e] >= dist[to[e]] || (dist[to[e]] = c[0] + wt[e]) > 0 && pq.add(new long[]{c[0] + wt[e], to[e]})))
                && IntStream.rangeClosed(1, n).allMatch(i -> dist[i] == Long.MAX_VALUE || (dist[i] = -dist[i] - 1) >= 0)
                && new int[18][n + 1] instanceof int[][] up && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] sz
                && (IntBinaryOperator) ((a, b) -> new int[]{a, b} instanceof int[] ab && (dep[ab[0]] >= dep[ab[1]] || (ab[0] = b) + (ab[1] = a) > 0)
                        && IntStream.iterate(17, k -> k >= 0, k -> k - 1).allMatch(k -> dep[ab[0]] - (1 << k) < dep[ab[1]] || (ab[0] = up[k][ab[0]]) > 0)
                        && (ab[0] == ab[1] || IntStream.iterate(17, k -> k >= 0, k -> k - 1).allMatch(k -> up[k][ab[0]] == up[k][ab[1]] || (ab[0] = up[k][ab[0]]) + (ab[1] = up[k][ab[1]]) > 0) && (ab[0] = up[0][ab[0]]) > 0) ? ab[0] : 0) instanceof IntBinaryOperator lca
                && IntStream.range(0, 18).allMatch(k -> (up[k][s] = s) > 0)
                && IntStream.range(1, cnt[0]).allMatch(i -> (Integer) ord[i] instanceof Integer v
                        && (Integer) Stream.iterate(hd[v], e -> e >= 0, e -> nx[e]).filter(e -> dist[to[e]] != Long.MAX_VALUE && dist[to[e]] + wt[e] == dist[v]).map(e -> to[e]).reduce(-1, (x, y) -> x < 0 ? y : lca.applyAsInt(x, y)) instanceof Integer p
                        && (up[0][v] = p) > 0 && (dep[v] = dep[p] + 1) > 0 && IntStream.range(1, 18).allMatch(k -> (up[k][v] = up[k - 1][up[k - 1][v]]) > 0))
                && IntStream.iterate(cnt[0] - 1, i -> i >= 1, i -> i - 1).allMatch(i -> (sz[up[0][ord[i]]] += ++sz[ord[i]]) > 0)
                ? IntStream.range(1, cnt[0]).map(i -> sz[ord[i]]).max().orElse(0) : "");
    }
}
