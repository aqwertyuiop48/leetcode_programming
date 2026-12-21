
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(i -> ++st[o[1 + 2 * i] + 1] > 0 && ++st[o[2 + 2 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj
                && IntStream.range(0, n - 1).allMatch(i -> (adj[pt[o[1 + 2 * i]]++] = o[2 + 2 * i]) > 0 && (adj[pt[o[2 + 2 * i]]++] = o[1 + 2 * i]) > 0)
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] ord && new int[2] instanceof int[] qc
                && ((IntPredicate) r -> IntStream.rangeClosed(0, n).allMatch(i -> (par[i] = 0) == 0) && (ord[0] = r) > 0 && (qc[0] = 1) > 0
                        && IntStream.range(0, n).allMatch(t -> (Integer) ord[t] instanceof Integer u
                                && IntStream.range(st[u], st[u + 1]).allMatch(e -> adj[e] == par[u] || (par[adj[e]] = u) > 0 && (ord[qc[0]++] = adj[e]) > 0))) instanceof IntPredicate bfs
                && bfs.test(1) && new int[n + 1] instanceof int[] sz && new int[n + 1] instanceof int[] mx
                && IntStream.rangeClosed(1, n).allMatch(v -> (sz[v] = 1) > 0)
                && IntStream.range(1, n).map(t -> n - t).allMatch(t -> (Integer) ord[t] instanceof Integer v && (sz[par[v]] += sz[v]) > 0 && (mx[par[v]] = Math.max(mx[par[v]], sz[v])) >= 0)
                && (Integer) IntStream.rangeClosed(1, n).filter(v -> Math.max(mx[v], n - sz[v]) * 2 <= n).findFirst().getAsInt() instanceof Integer root
                && bfs.test(root) && new int[n + 1] instanceof int[] sz2 && new int[n + 1] instanceof int[] top && new int[n + 1] instanceof int[] zz && new int[n + 1] instanceof int[] rt
                && IntStream.rangeClosed(1, n).allMatch(v -> (sz2[v] = 1) > 0)
                && IntStream.range(1, n).map(t -> n - t).allMatch(t -> (Integer) ord[t] instanceof Integer v && (sz2[par[v]] += sz2[v]) > 0)
                && ((IntPredicate) v -> v == root || par[v] == root && 2 * sz2[v] == n) instanceof IntPredicate cen
                && IntStream.range(1, n).allMatch(t -> (Integer) ord[t] instanceof Integer v && (Integer) par[v] instanceof Integer p
                        && (top[v] = cen.test(v) ? 0 : cen.test(p) ? v : top[p]) >= 0 && (zz[v] = cen.test(v) ? 0 : cen.test(p) ? p : zz[p]) >= 0)
                && new int[6 * n + 12] instanceof int[] res && new int[1] instanceof int[] rc
                && IntStream.range(1, n).map(t -> n - t).allMatch(t -> (Integer) ord[t] instanceof Integer v && (Integer) top[v] instanceof Integer a
                        && (a == 0 || v - a == 0 || par[v] - a == 0
                        || (Integer) (rt[a] == 0 ? a : rt[a]) instanceof Integer r
                        && (res[3 * rc[0]] = zz[v]) > 0 && (res[3 * rc[0] + 1] = r) > 0 && (res[3 * rc[0]++ + 2] = v) > 0
                        && (res[3 * rc[0]] = v) > 0 && (res[3 * rc[0] + 1] = par[v]) > 0 && (res[3 * rc[0]++ + 2] = a) > 0
                        && (rt[a] = v) > 0))
                && IntStream.range(1, n).allMatch(t -> (Integer) ord[t] instanceof Integer v
                        && (top[v] != v || rt[v] == 0 || (res[3 * rc[0]] = zz[v]) > 0 && (res[3 * rc[0] + 1] = rt[v]) > 0 && (res[3 * rc[0]++ + 2] = v) > 0))
                ? rc[0] + (rc[0] == 0 ? "" : "\n" + IntStream.range(0, rc[0]).mapToObj(i -> res[3 * i] + " " + res[3 * i + 1] + " " + res[3 * i + 2]).collect(Collectors.joining("\n"))) : "");
    }
}
