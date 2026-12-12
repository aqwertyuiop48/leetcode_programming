import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && new int[n + 1] instanceof int[] hd && new int[2 * n] instanceof int[] nx && new int[2 * n] instanceof int[] to
                && IntStream.range(0, 2 * (n - 1)).allMatch(e -> (to[e + 1] = o[2 + 2 * (e / 2) - e % 2]) + (nx[e + 1] = hd[o[1 + 2 * (e / 2) + e % 2]]) + (hd[o[1 + 2 * (e / 2) + e % 2]] = e + 1) > 0)
                && new int[n + 1] instanceof int[] col && new int[n + 1] instanceof int[] par && new int[n] instanceof int[] q && new int[]{0, 1} instanceof int[] qp && (q[0] = 1) > 0 && (col[1] = 1) > 0
                && IntStream.iterate(0, z -> qp[0] < qp[1], z -> z).allMatch(z -> (Integer) q[qp[0]++] instanceof Integer u && new int[]{0} instanceof int[] cc
                        && IntStream.iterate(hd[u], e -> e != 0, e -> nx[e]).filter(e -> to[e] != par[u]).allMatch(e -> ++cc[0] > 0 && IntStream.range(0, 3).takeWhile(w -> cc[0] == col[u] || cc[0] == col[par[u]]).allMatch(w -> ++cc[0] > 0)
                                && (col[to[e]] = cc[0]) + (par[to[e]] = u) + (q[qp[1]++] = to[e]) > 0))
                ? Arrays.stream(col).max().getAsInt() + "\n" + Arrays.stream(col, 1, n + 1).mapToObj(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
