import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] w && (Integer) Integer.parseInt(w[0]) instanceof Integer n && (Integer) Integer.parseInt(w[1]) instanceof Integer m
                && IntStream.range(0, m).map(i -> Integer.parseInt(w[2 + 3 * i])).toArray() instanceof int[] U && IntStream.range(0, m).map(i -> Integer.parseInt(w[3 + 3 * i])).toArray() instanceof int[] V
                && IntStream.range(0, m).map(i -> Integer.parseInt(w[4 + 3 * i])).toArray() instanceof int[] Wt
                && IntStream.range(0, m).mapToLong(i -> ((long) Wt[i] << 20) | i).sorted().toArray() instanceof long[] keys
                && IntStream.rangeClosed(0, n).toArray() instanceof int[] par && new int[n + 1] instanceof int[] sz && new int[m] instanceof int[] inT
                && new int[n + 1] instanceof int[] head && new int[2 * n] instanceof int[] nxt && new int[2 * n] instanceof int[] to && new int[2 * n] instanceof int[] ew && new int[1] instanceof int[] ec
                && IntStream.rangeClosed(0, n).allMatch(i -> (head[i] = -1) < 0 & (sz[i] = 1) > 0)
                && ((IntUnaryOperator) x -> par[IntStream.iterate(x, y -> par[y] != y, y -> par[y]).reduce(x, (a, b) -> b)]) instanceof IntUnaryOperator find
                && Arrays.stream(keys).allMatch(key -> (Integer) (int) (key & 1048575) instanceof Integer i && (Integer) find.applyAsInt(U[i]) instanceof Integer ru && (Integer) find.applyAsInt(V[i]) instanceof Integer rv
                        && (ru - rv == 0 || ((par[sz[ru] < sz[rv] ? ru : rv] = sz[ru] < sz[rv] ? rv : ru) > 0 & (sz[sz[ru] < sz[rv] ? rv : ru] += sz[sz[ru] < sz[rv] ? ru : rv]) > 0 & (inT[i] = 1) > 0
                        & (to[ec[0]] = V[i]) >= 0 & (ew[ec[0]] = Wt[i]) >= 0 & (nxt[ec[0]] = head[U[i]]) > -2 & (head[U[i]] = ec[0]++) >= 0
                        & (to[ec[0]] = U[i]) >= 0 & (ew[ec[0]] = Wt[i]) >= 0 & (nxt[ec[0]] = head[V[i]]) > -2 & (head[V[i]] = ec[0]++) >= 0)))
                && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] q && new int[]{1} instanceof int[] tail && (q[1] = 1) > 0 && (q[0] = 1) > 0 && new int[18][n + 1] instanceof int[][] up && new int[18][n + 1] instanceof int[][] mx
                && (up[0][1] = 1) > 0
                && IntStream.range(0, n).allMatch(qi -> (Integer) q[qi] instanceof Integer u && IntStream.iterate(head[u], e -> e >= 0, e -> nxt[e]).allMatch(e -> to[e] == up[0][u] || ((up[0][to[e]] = u) > 0 & (dep[to[e]] = dep[u] + 1) > 0 & (mx[0][to[e]] = ew[e]) > 0 & (q[tail[0]++] = to[e]) > 0)))
                && IntStream.range(1, 18).allMatch(k -> IntStream.rangeClosed(1, n).allMatch(v -> (up[k][v] = up[k - 1][up[k - 1][v]]) > 0 & (mx[k][v] = Math.max(mx[k - 1][v], mx[k - 1][up[k - 1][v]])) >= 0))
                && ((IntBinaryOperator) (u, v) -> new int[]{dep[u] >= dep[v] ? u : v, dep[u] >= dep[v] ? v : u} instanceof int[] h && (Integer) Math.abs(dep[u] - dep[v]) instanceof Integer df
                        && IntStream.range(0, 18).allMatch(k -> ((df >> k) & 1) == 0 || (h[0] = up[k][h[0]]) > 0)
                        && IntStream.range(0, 18).allMatch(j -> up[17 - j][h[0]] == up[17 - j][h[1]] || ((h[0] = up[17 - j][h[0]]) > 0 & (h[1] = up[17 - j][h[1]]) > 0))
                        ? (h[0] == h[1] ? h[0] : up[0][h[0]]) : 0) instanceof IntBinaryOperator lca
                && ((IntBinaryOperator) (u, d) -> new int[]{u, 0} instanceof int[] h && (Integer) (dep[u] - d) instanceof Integer df
                        && IntStream.range(0, 18).allMatch(k -> ((df >> k) & 1) == 0 || ((h[1] = Math.max(h[1], mx[k][h[0]])) >= 0 & (h[0] = up[k][h[0]]) > 0)) ? h[1] : 0) instanceof IntBinaryOperator climb
                && IntStream.rangeClosed(0, n).toArray() instanceof int[] f2 && IntStream.rangeClosed(0, n).map(i -> Integer.MAX_VALUE).toArray() instanceof int[] cover && new int[m] instanceof int[] ans && new int[1] instanceof int[] hh
                && ((IntUnaryOperator) x -> f2[IntStream.iterate(x, y -> f2[y] != y, y -> f2[y] = f2[f2[y]]).reduce(x, (a, b) -> b)]) instanceof IntUnaryOperator find2
                && Arrays.stream(keys).allMatch(key -> (Integer) (int) (key & 1048575) instanceof Integer i && (inT[i] == 1 || ((Integer) lca.applyAsInt(U[i], V[i]) instanceof Integer l
                        && (ans[i] = Math.max(climb.applyAsInt(U[i], dep[l]), climb.applyAsInt(V[i], dep[l])) - 1) > -5
                        && IntStream.range(0, 2).allMatch(sd -> (hh[0] = find2.applyAsInt(sd == 0 ? U[i] : V[i])) > 0
                                && IntStream.range(0, n + 1).anyMatch(z -> !(dep[hh[0]] > dep[l] && (cover[hh[0]] = Wt[i]) >= 0 && (f2[hh[0]] = up[0][hh[0]]) > 0 && (hh[0] = find2.applyAsInt(hh[0])) > 0)) || true))))
                ? IntStream.range(0, m).mapToObj(i -> inT[i] == 1 ? (cover[dep[U[i]] > dep[V[i]] ? U[i] : V[i]] == Integer.MAX_VALUE ? -1 : cover[dep[U[i]] > dep[V[i]] ? U[i] : V[i]] - 1) : ans[i]).map(String::valueOf).collect(Collectors.joining(" ")) : "");
    }
}
