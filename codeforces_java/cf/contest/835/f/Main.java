import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Long) (-1000000000000000000L) instanceof Long NEG
                && new int[n + 2] instanceof int[] st && IntStream.range(0, n).allMatch(i -> ++st[o[1 + 3 * i] + 1] > 0 && ++st[o[2 + 3 * i] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj && new long[2 * n] instanceof long[] aw
                && IntStream.range(0, n).allMatch(i -> (adj[pt[o[1 + 3 * i]]] = o[2 + 3 * i]) > 0 && (aw[pt[o[1 + 3 * i]]++] = o[3 + 3 * i]) > 0 && (adj[pt[o[2 + 3 * i]]] = o[1 + 3 * i]) > 0 && (aw[pt[o[2 + 3 * i]]++] = o[3 + 3 * i]) > 0)
                && new int[n + 2] instanceof int[] deg && IntStream.rangeClosed(1, n).allMatch(v -> (deg[v] = st[v + 1] - st[v]) > 0)
                && new int[n + 2] instanceof int[] qu && new int[1] instanceof int[] qe && IntStream.rangeClosed(1, n).filter(v -> deg[v] == 1).allMatch(v -> (qu[qe[0]++] = v) > 0)
                && new boolean[n + 2] instanceof boolean[] rem && new long[n + 2] instanceof long[] hh && new long[2] instanceof long[] d0
                && IntStream.range(0, n).allMatch(t -> t >= qe[0] || (Integer) qu[t] instanceof Integer v && (rem[v] = true)
                        && IntStream.range(st[v], st[v + 1]).allMatch(e -> rem[adj[e]] || (d0[0] = Math.max(d0[0], hh[adj[e]] + hh[v] + aw[e])) >= 0 && (hh[adj[e]] = Math.max(hh[adj[e]], hh[v] + aw[e])) >= 0
                                && --deg[adj[e]] >= 0 && (deg[adj[e]] != 1 || (qu[qe[0]++] = adj[e]) > 0)))
                && (Integer) (n - qe[0]) instanceof Integer k
                && (Integer) IntStream.rangeClosed(1, n).filter(v -> !rem[v]).findFirst().getAsInt() instanceof Integer s
                && new int[k + 2] instanceof int[] cy && new long[k + 2] instanceof long[] w && (cy[0] = s) > 0
                && IntStream.range(0, k).allMatch(t -> IntStream.range(st[cy[t]], st[cy[t] + 1]).filter(e -> !rem[adj[e]] && (t == 0 || adj[e] != cy[t - 1])).limit(1).allMatch(e -> (cy[t + 1] = adj[e]) > 0 && (w[t] = aw[e]) > 0))
                && new long[k + 2] instanceof long[] x && IntStream.range(1, k).allMatch(j -> (x[j] = x[j - 1] + w[j - 1]) > 0)
                && (Long) (x[k - 1] + w[k - 1]) instanceof Long L
                && new long[k + 2] instanceof long[] pa && new long[k + 2] instanceof long[] pb && new long[k + 2] instanceof long[] sa && new long[k + 2] instanceof long[] sb
                && new long[k + 2] instanceof long[] pd && new long[k + 2] instanceof long[] sd
                && (pa[0] = hh[cy[0]] + x[0]) == pa[0] && (pb[0] = hh[cy[0]] - x[0]) == pb[0] && (pd[0] = NEG) == NEG
                && IntStream.range(1, k).allMatch(i -> (pa[i] = Math.max(pa[i - 1], hh[cy[i]] + x[i])) > NEG && (pb[i] = Math.max(pb[i - 1], hh[cy[i]] - x[i])) > NEG && (pd[i] = Math.max(pd[i - 1], hh[cy[i]] + x[i] + pb[i - 1])) > NEG)
                && (sa[k - 1] = hh[cy[k - 1]] + x[k - 1]) == sa[k - 1] && (sb[k - 1] = hh[cy[k - 1]] - x[k - 1]) == sb[k - 1] && (sd[k - 1] = NEG) == NEG && (sa[k] = NEG) == NEG && (sb[k] = NEG) == NEG && (sd[k] = NEG) == NEG
                && IntStream.range(1, k).allMatch(t -> (Integer) (k - 1 - t) instanceof Integer i && (sa[i] = Math.max(sa[i + 1], hh[cy[i]] + x[i])) > NEG && (sb[i] = Math.max(sb[i + 1], hh[cy[i]] - x[i])) > NEG
                        && (sd[i] = Math.max(sd[i + 1], hh[cy[i]] - x[i] + sa[i + 1])) > NEG)
                ? IntStream.range(0, k).mapToLong(i -> i == k - 1 ? Math.max(d0[0], pd[k - 1]) : Math.max(Math.max(d0[0], pd[i]), Math.max(sd[i + 1], pa[i] + sb[i + 1] + L))).min().getAsLong() : "");
    }
}
