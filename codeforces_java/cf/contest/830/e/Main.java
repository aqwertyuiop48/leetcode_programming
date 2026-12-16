import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[2] instanceof int[] ps && new int[1] instanceof int[] v
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((v[0] = v[0] * 10 + x - 48) | (ps[1] = 1)) < 0 : ps[1] == 1 && ((o[ps[0]++] = v[0]) | (v[0] = 0) | (ps[1] = 0)) < 0).count() >= 0
                && new int[]{1} instanceof int[] p && (Integer) o[0] instanceof Integer t && new StringBuilder() instanceof StringBuilder sb
                && new int[][][]{{{2, 1}, {2, 1}, {2, 1}}, {{2}, {3, 2, 1}, {3, 2, 1}}, {{3}, {4, 2}, {5, 4, 3, 2, 1}}} instanceof int[][][] T && new int[]{3, 4, 6} instanceof int[] CEN
                && IntStream.range(0, t).allMatch(tc -> (Integer) o[p[0]] instanceof Integer n && (Integer) o[p[0] + 1] instanceof Integer m && (Integer) (p[0] + 2) instanceof Integer b && (p[0] = b + 2 * m) > 0
                        && new int[n + 2] instanceof int[] deg && new int[n + 2] instanceof int[] st && new int[2 * m + 1] instanceof int[] adj && new int[n + 2] instanceof int[] res
                        && new int[n + 2] instanceof int[] rem && new int[n + 2] instanceof int[] vis && new int[n + 2] instanceof int[] par && new int[n + 2] instanceof int[] q
                        && IntStream.range(0, m).allMatch(e -> deg[o[b + 2 * e]]++ >= 0 && deg[o[b + 2 * e + 1]]++ >= 0)
                        && IntStream.rangeClosed(1, n).allMatch(x -> (st[x + 1] = st[x] + deg[x]) >= 0)
                        && st.clone() instanceof int[] pos
                        && IntStream.range(0, m).allMatch(e -> (adj[pos[o[b + 2 * e]]++] = o[b + 2 * e + 1]) >= 0 && (adj[pos[o[b + 2 * e + 1]]++] = o[b + 2 * e]) >= 0)
                        && deg.clone() instanceof int[] d && new int[2] instanceof int[] qs
                        && IntStream.rangeClosed(1, n).allMatch(x -> d[x] > 1 || (q[qs[1]++] = x) > 0)
                        && (IntStream.range(0, n).anyMatch(z -> !(qs[0] < qs[1] && (Integer) q[qs[0]++] instanceof Integer w && (rem[w] = 1) == 1
                                && IntStream.range(st[w], st[w + 1]).allMatch(e -> rem[adj[e]] == 1 || --d[adj[e]] != 1 || (q[qs[1]++] = adj[e]) > 0))) || true)
                        && (Integer) IntStream.rangeClosed(1, n).filter(x -> rem[x] == 0).map(x -> res[x] = 1).sum() instanceof Integer cc
                        && (Integer) IntStream.rangeClosed(1, n).filter(x -> deg[x] >= 4).findFirst().orElse(0) instanceof Integer c4
                        && new int[4] instanceof int[] bs && new int[4] instanceof int[] ws && new int[1] instanceof int[] org && new int[1][] instanceof int[][] pt && (pt[0] = new int[0]) != null
                        && ((IntUnaryOperator) x0 -> (ws[0] = x0) > 0 && (ws[1] = org[0]) > 0 && (ws[2] = 0) == 0
                                && (IntStream.range(0, n).anyMatch(z2 -> !(++ws[2] > 0 && (ws[2] > pt[0].length || (res[ws[0]] = pt[0][ws[2] - 1]) >= 0) && deg[ws[0]] == 2
                                        && (ws[3] = adj[st[ws[0]]] == ws[1] ? adj[st[ws[0]] + 1] : adj[st[ws[0]]]) > 0 && (ws[1] = ws[0]) > 0 && (ws[0] = ws[3]) > 0)) || true) ? ws[2] : 0) instanceof IntUnaryOperator walk
                        && ((cc > 0 || (c4 > 0
                                ? (res[c4] = 2) > 0 && IntStream.range(st[c4], st[c4] + 4).allMatch(e -> (res[adj[e]] = 1) > 0)
                                : IntStream.rangeClosed(1, n).anyMatch(u -> deg[u] == 3 && vis[u] == 0 && (vis[u] = 1) == 1 && (q[0] = u) == u && (bs[0] = 0) == 0 && (bs[1] = 1) == 1 && (bs[2] = 0) == 0 && (par[u] = 0) == 0
                                        && (IntStream.range(0, n).anyMatch(z -> !(bs[0] < bs[1] && (Integer) q[bs[0]++] instanceof Integer w
                                                && IntStream.range(st[w], st[w + 1]).allMatch(e -> vis[adj[e]] == 1 || (vis[adj[e]] = 1) == 1 && (par[adj[e]] = w) >= 0 && (q[bs[1]++] = adj[e]) >= 0
                                                        && (deg[adj[e]] != 3 || bs[2] != 0 || (bs[2] = adj[e]) > 0)))) || true)
                                        && (bs[2] > 0
                                                ? (bs[3] = bs[2]) > 0 && (IntStream.range(0, n).anyMatch(z -> (res[bs[3]] = 2) > 0 && (bs[3] == u || (bs[3] = par[bs[3]]) < 0)) || true)
                                                        && IntStream.of(u, bs[2]).allMatch(x -> IntStream.range(st[x], st[x + 1]).allMatch(e -> res[adj[e]] != 0 || (res[adj[e]] = 1) > 0))
                                                : (org[0] = u) > 0 && (Integer) walk.applyAsInt(adj[st[u]]) instanceof Integer l0 && (Integer) walk.applyAsInt(adj[st[u] + 1]) instanceof Integer l1
                                                        && (Integer) walk.applyAsInt(adj[st[u] + 2]) instanceof Integer l2
                                                        && IntStream.of(l0 * 4, l1 * 4 + 1, l2 * 4 + 2).sorted().toArray() instanceof int[] od
                                                        && (Integer) (od[0] >> 2 >= 2 ? 0 : od[0] >> 2 == 1 && od[1] >> 2 >= 3 ? 1 : od[0] >> 2 == 1 && od[1] >> 2 == 2 && od[2] >> 2 >= 5 ? 2 : -1) instanceof Integer ty
                                                        && ty >= 0 && (res[u] = CEN[ty]) > 0
                                                        && IntStream.range(0, 3).allMatch(k -> (pt[0] = T[ty][k]) != null && walk.applyAsInt(adj[st[u] + (od[k] & 3)]) > 0)))))
                                ? sb.append("YES\n") != null && IntStream.rangeClosed(1, n).allMatch(i -> sb.append(res[i]).append(i < n ? ' ' : '\n') != null)
                                : sb.append("NO\n") != null))
                ? sb : "");
    }
}
