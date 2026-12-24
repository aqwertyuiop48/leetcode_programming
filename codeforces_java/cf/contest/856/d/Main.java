import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && new int[n + 1] instanceof int[] head && new int[n + 1] instanceof int[] nxt && new int[n + 1] instanceof int[] ord && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] sz && new int[n + 1] instanceof int[] tin && new int[n + 1] instanceof int[] off && new int[]{1} instanceof int[] qe && new int[18][n + 1] instanceof int[][] up
                && new int[m + 1] instanceof int[] ehead0 && new int[n + 1] instanceof int[] ehead && new int[m + 1] instanceof int[] enext && new long[n + 2] instanceof long[] bit && new long[n + 1] instanceof long[] f && new long[n + 1] instanceof long[] g && new int[2] instanceof int[] sc
                && IntStream.rangeClosed(2, n).filter(v -> (up[0][v] = o[v]) + (nxt[v] = head[o[v]]) + (head[o[v]] = v) < 0).count() == 0 && (up[0][1] = 1) > 0 && (ord[0] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> (Integer) ord[i] instanceof Integer v && IntStream.iterate(head[v], c -> c != 0, c -> nxt[c]).filter(c -> (ord[qe[0]++] = c) + (dep[c] = dep[v] + 1) < 0).count() == 0)
                && IntStream.rangeClosed(1, 17).allMatch(k -> IntStream.rangeClosed(1, n).filter(v -> (up[k][v] = up[k - 1][up[k - 1][v]]) < 0).count() == 0)
                && IntStream.rangeClosed(1, n).filter(v -> (sz[v] = 1) < 0).count() == 0
                && IntStream.range(0, n - 1).filter(ii -> (Integer) ord[n - 1 - ii] instanceof Integer v && (sz[up[0][v]] += sz[v]) < 0).count() == 0
                && IntStream.range(0, n).filter(i -> (Integer) ord[i] instanceof Integer v && ((v == 1 ? (tin[v] = 0) : (tin[v] = off[up[0][v]]) + (off[up[0][v]] += sz[v])) + (off[v] = tin[v] + 1)) < 0).count() == 0
                && ((IntBinaryOperator) (a, b) -> (Integer) (dep[a] >= dep[b] ? a : b) instanceof Integer x && (Integer) (dep[a] >= dep[b] ? b : a) instanceof Integer y && (sc[0] = x) + (sc[1] = y) > 0
                        && IntStream.range(0, 18).filter(k -> (dep[x] - dep[y] >> k & 1) == 1 && (sc[0] = up[k][sc[0]]) < 0).count() == 0
                        ? (sc[0] == sc[1] ? sc[0] : IntStream.range(0, 18).filter(k -> up[17 - k][sc[0]] != up[17 - k][sc[1]] && ((sc[0] = up[17 - k][sc[0]]) + (sc[1] = up[17 - k][sc[1]])) < 0).count() == 0 ? up[0][sc[0]] : -1) : -1) instanceof IntBinaryOperator lca
                && IntStream.rangeClosed(1, m).filter(e -> (Integer) lca.applyAsInt(o[2 + n - 1 + 3 * e - 3], o[2 + n - 1 + 3 * e - 2]) instanceof Integer w && (enext[e] = ehead[w]) + (ehead[w] = e) < 0).count() == 0
                && ((IntToLongFunction) u -> IntStream.iterate(tin[u] + 1, i -> i > 0, i -> i & (i - 1)).mapToLong(i -> bit[i]).sum()) instanceof IntToLongFunction Q
                && IntStream.range(0, n).filter(ii -> (Integer) ord[n - 1 - ii] instanceof Integer w
                        && (f[w] = Math.max(g[w], IntStream.iterate(ehead[w], e -> e != 0, e -> enext[e]).mapToLong(e -> o[2 + n - 1 + 3 * e - 1] + Q.applyAsLong(o[2 + n - 1 + 3 * e - 3]) + Q.applyAsLong(o[2 + n - 1 + 3 * e - 2]) + g[w]).max().orElse(Long.MIN_VALUE))) >= 0
                        && (g[w] - f[w] == 0 ? 0L : IntStream.iterate(tin[w] + 1, i -> i <= n, i -> i + (i & -i)).filter(i -> (bit[i] += g[w] - f[w]) < 0).count() + IntStream.iterate(tin[w] + sz[w] + 1, i -> i <= n, i -> i + (i & -i)).filter(i -> (bit[i] -= g[w] - f[w]) < 0).count()) >= 0
                        && (g[up[0][w]] += w == 1 ? 0 : f[w]) < 0).count() == 0
                ? f[1] : "");
    }
}
