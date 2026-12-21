
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 8] instanceof long[] o && new long[3] instanceof long[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? (ps[1] = ps[1] * 10 + x - 48) < 0 || (ps[2] = 1) < 0
                        : ps[2] == 1 && ((o[(int) ps[0]++] = ps[1]) < 0 || (ps[1] = 0) < 0 || (ps[2] = 0) < 0)).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n
                && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(i -> ++st[(int) o[1 + 3 * i] + 1] > 0 && ++st[(int) o[2 + 3 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj && new long[2 * n] instanceof long[] aw
                && IntStream.range(0, n - 1).allMatch(i -> (Integer) (int) o[1 + 3 * i] instanceof Integer a && (Integer) (int) o[2 + 3 * i] instanceof Integer b
                        && (adj[pt[a]] = b) > 0 && (aw[pt[a]++] = o[3 + 3 * i]) > 0 && (adj[pt[b]] = a) > 0 && (aw[pt[b]++] = o[3 + 3 * i]) > 0)
                && new long[3][n + 1] instanceof long[][] D && new int[n] instanceof int[] qq && new int[4] instanceof int[] bq
                && ((IntPredicate) (k -> IntStream.rangeClosed(0, n).allMatch(v -> (D[k][v] = -1) < 0) && (D[k][bq[0]] = 0) == 0
                        && (qq[0] = bq[0]) > 0 && (bq[1] = 1) > 0
                        && IntStream.range(0, n).allMatch(h -> (Integer) qq[h] instanceof Integer u
                                && IntStream.range(st[u], st[u + 1]).allMatch(e -> D[k][adj[e]] >= 0
                                        || (D[k][adj[e]] = D[k][u] + aw[e]) >= 0 && (qq[bq[1]++] = adj[e]) > 0)))) instanceof IntPredicate bfs
                && (bq[0] = 1) > 0 && bfs.test(0)
                && (bq[0] = IntStream.rangeClosed(1, n).reduce((a, b) -> D[0][a] >= D[0][b] ? a : b).getAsInt()) > 0 && bfs.test(1)
                && (bq[0] = IntStream.rangeClosed(1, n).reduce((a, b) -> D[1][a] >= D[1][b] ? a : b).getAsInt()) > 0 && bfs.test(2)
                && LongStream.rangeClosed(1, n).map(v -> Math.max(D[1][(int) v], D[2][(int) v]) << 17 | v).sorted().toArray() instanceof long[] sk
                && IntStream.range(0, n).map(i -> (int) (sk[n - 1 - i] & 131071)).toArray() instanceof int[] ord
                && LongStream.range(0, n).map(i -> sk[n - 1 - (int) i] >> 17).toArray() instanceof long[] dd
                && new int[n + 1] instanceof int[] nid && IntStream.range(0, n).allMatch(i -> (nid[ord[i]] = i) >= 0)
                && new int[n] instanceof int[] f && new int[n] instanceof int[] sz && new int[n] instanceof int[] cnt
                && new int[n] instanceof int[] mb && new int[n] instanceof int[] ms && new int[n + 1] instanceof int[] mst && new int[n] instanceof int[] rt
                && new int[12] instanceof int[] s && new long[1] instanceof long[] lh
                && ((IntPredicate) (zz -> f[s[0]] == s[0] || f[f[s[0]]] == f[s[0]] ? (s[0] = f[s[0]]) >= 0
                        : IntStream.range(0, 40).anyMatch(z -> f[s[0]] == s[0] || (f[s[0]] = f[f[s[0]]]) < 0 || (s[0] = f[s[0]]) < 0))) instanceof IntPredicate fd
                && IntStream.range(0, n).allMatch(v -> (f[v] = v) >= 0 && (sz[v] = 1) > 0)
                && IntStream.range(0, n).allMatch(t -> (mst[t] = s[9]) >= 0
                        && IntStream.range(st[ord[t]], st[ord[t] + 1]).allMatch(e -> nid[adj[e]] > t
                                || (s[0] = t) >= 0 && fd.test(0) && (s[1] = s[0]) >= 0 && (s[0] = nid[adj[e]]) >= 0 && fd.test(0) && (s[2] = s[0]) >= 0
                                && (s[1] == s[2]
                                        || (sz[s[1]] >= sz[s[2]] || (s[5] = s[1]) >= 0 && (s[1] = s[2]) >= 0 && (s[2] = s[5]) >= 0)
                                        && (f[s[2]] = s[1]) >= 0 && (sz[s[1]] += sz[s[2]]) > 0 && (mb[s[9]] = s[1]) >= 0 && (ms[s[9]++] = s[2]) >= 0))
                        && (s[0] = t) >= 0 && fd.test(0) && (rt[t] = s[0]) >= 0)
                && (mst[n] = s[9]) >= 0
                && (Integer) (int) o[1 + 3 * (n - 1)] instanceof Integer q
                && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, q).allMatch(qi -> (lh[0] = o[2 + 3 * (n - 1) + qi]) > 0
                        && IntStream.range(0, n).allMatch(v -> (f[v] = v) >= 0 && (cnt[v] = 1) > 0)
                        && (s[3] = 0) == 0 && (s[4] = 0) == 0 && (s[6] = 0) == 0 && (s[8] = 0) == 0
                        && IntStream.range(0, 3 * n + 8).anyMatch(z -> s[6] >= n || !(s[8] < mst[s[6] + 1]
                                ? (f[ms[s[8]]] = mb[s[8]]) >= 0 && (cnt[mb[s[8]]] += cnt[ms[s[8]++]]) > Integer.MIN_VALUE
                                : dd[s[3]] > dd[s[6]] + lh[0]
                                        ? (s[0] = s[3]++) >= 0 && fd.test(0) && --cnt[s[0]] > Integer.MIN_VALUE
                                        : (s[4] = Math.max(s[4], cnt[rt[s[6]++]])) > 0))
                        && sb.append(s[4]).append('\n') != null)
                ? sb.toString() : "");
    }
}
