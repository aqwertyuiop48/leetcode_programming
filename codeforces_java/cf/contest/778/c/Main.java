import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] t && (Integer) Integer.parseInt(t[0]) instanceof Integer n
                && new int[n + 1] instanceof int[] hd && new int[2 * n] instanceof int[] nx && new int[2 * n] instanceof int[] to && new int[2 * n] instanceof int[] lt
                && IntStream.range(0, 2 * (n - 1)).allMatch(e -> (Integer) Integer.parseInt(t[1 + 3 * (e / 2) + (e % 2)]) instanceof Integer a && (Integer) Integer.parseInt(t[2 - (e % 2) + 3 * (e / 2)]) instanceof Integer b
                        && (to[e + 1] = b) + (lt[e + 1] = t[3 + 3 * (e / 2)].charAt(0) - 'a') + (nx[e + 1] = hd[a]) + (hd[a] = e + 1) > 0)
                && new int[n + 1] instanceof int[] ord && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] let && new int[(n + 1) * 26] instanceof int[] ch
                && new int[n + 1] instanceof int[] kh && new int[n + 1] instanceof int[] kn && new int[]{0, 1} instanceof int[] qp && (ord[0] = 1) > 0 && (par[1] = -1) < 0
                && IntStream.iterate(0, z -> qp[0] < qp[1], z -> z).allMatch(z -> (Integer) ord[qp[0]++] instanceof Integer u
                        && IntStream.iterate(hd[u], e -> e != 0, e -> nx[e]).filter(e -> to[e] != par[u]).allMatch(e -> (par[to[e]] = u) + (dep[to[e]] = dep[u] + 1) + (let[to[e]] = lt[e]) + (ch[u * 26 + lt[e]] = to[e]) + (kn[to[e]] = kh[u]) + (kh[u] = to[e]) + (ord[qp[1]++] = to[e]) > 0))
                && new int[n + 1] instanceof int[] sz && IntStream.iterate(n - 1, i -> i >= 0, i -> i - 1).allMatch(i -> (sz[ord[i]] += 1) > 0 && (par[ord[i]] < 0 || (sz[par[ord[i]]] += sz[ord[i]]) > 0))
                && new long[n + 2] instanceof long[] red && new int[n + 1] instanceof int[] lg && new int[2 * n + 4] instanceof int[] stk && new int[3] instanceof int[] s
                && IntStream.rangeClosed(1, n).filter(v -> kh[v] != 0).allMatch(v -> (Integer) IntStream.iterate(kh[v], c -> c != 0, c -> kn[c]).reduce(kh[v], (x, y) -> sz[y] > sz[x] ? y : x) instanceof Integer big
                        && (s[0] = sz[big] - 1) >= 0 && (s[1] = 0) == 0
                        && IntStream.iterate(kh[v], c -> c != 0, c -> kn[c]).allMatch(c -> (red[dep[v] + 1] += sz[c]) > 0 && (c - big == 0 || ((stk[0] = big) + (stk[1] = c) + (s[2] = 2) > 0
                                && IntStream.iterate(0, z -> s[2] > 0, z -> z).allMatch(z -> (Integer) stk[--s[2]] instanceof Integer y && (Integer) stk[--s[2]] instanceof Integer x
                                        && IntStream.iterate(kh[y], d -> d != 0, d -> kn[d]).allMatch(d -> ch[x * 26 + let[d]] > 0 ? (stk[s[2]++] = ch[x * 26 + let[d]]) + (stk[s[2]++] = d) > 0
                                                : (ch[x * 26 + let[d]] = d) + (lg[s[1]++] = x * 26 + let[d]) + (s[0] += sz[d]) > 0)))))
                        && (red[dep[v] + 1] -= s[0]) > -1L << 62 && IntStream.range(0, s[1]).allMatch(k -> (ch[lg[k]] = 0) == 0))
                && (Integer) Arrays.stream(dep).max().getAsInt() instanceof Integer md && (Integer) IntStream.rangeClosed(1, md).reduce(1, (x, y) -> red[y] > red[x] ? y : x) instanceof Integer bp
                ? (n - red[bp]) + "\n" + bp : "");
    }
}
