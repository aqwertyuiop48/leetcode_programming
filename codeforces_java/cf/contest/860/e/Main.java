import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0 && (Integer) o[0] instanceof Integer n
                && new int[n + 2] instanceof int[] cnt && new int[n + 2] instanceof int[] cs && new int[n + 2] instanceof int[] fp
                && IntStream.rangeClosed(1, n).filter(v -> o[v] > 0 && ++cnt[o[v]] > 0).count() >= 0
                && IntStream.rangeClosed(1, n).filter(v -> (cs[v + 1] = cs[v] + cnt[v]) >= 0 && (fp[v] = cs[v]) >= 0).count() >= 0
                && new int[n] instanceof int[] chl
                && IntStream.rangeClosed(1, n).filter(u -> o[u] > 0 && (chl[fp[o[u]]++] = u) > 0).count() >= 0
                && (Integer) IntStream.rangeClosed(1, n).filter(v -> o[v] == 0).findFirst().getAsInt() instanceof Integer root
                && new int[n] instanceof int[] ord && new int[n + 1] instanceof int[] pos && new int[n] instanceof int[] ppos && new int[n] instanceof int[] dpos
                && (ord[0] = root) > 0 && (pos[root] = 0) == 0
                && new int[4] instanceof int[] st && (st[0] = 1) > 0
                && (IntStream.range(0, 2 * n + 5).anyMatch(z -> !(st[0] < n && (st[2] < cnt[ord[st[1]]]
                        ? (ord[st[0]] = chl[cs[ord[st[1]]] + st[2]]) > 0 && (pos[ord[st[0]]] = st[0]) >= 0 && (ppos[st[0]] = st[1]) >= 0
                                && (dpos[st[0]] = dpos[st[1]] + 1) > 0 && ++st[2] > 0 && ++st[0] > 0
                        : st[1]++ >= 0 && (st[2] = 0) == 0))) || true)
                && new int[n] instanceof int[] ls && new int[n] instanceof int[] le
                && IntStream.range(0, n).filter(k -> (ls[k] = k == 0 || dpos[k] != dpos[k - 1] ? k : ls[k - 1]) >= 0).count() >= 0
                && IntStream.range(0, n).filter(i -> (Integer) (n - 1 - i) instanceof Integer k && (le[k] = k == n - 1 || dpos[k] != dpos[k + 1] ? k : le[k + 1]) >= 0).count() >= 0
                && new int[n] instanceof int[] h && new int[n] instanceof int[] g
                && IntStream.range(0, n - 1).filter(k -> dpos[k] > 0 && dpos[k] == dpos[k + 1]
                        && (h[k] = ppos[k] == ppos[k + 1] ? dpos[k] - 1 : IntStream.range(ppos[k], ppos[k + 1]).map(x -> h[x]).min().getAsInt()) >= 0
                        && (g[k] = Math.min(h[k], dpos[k] - 2) + 1) >= 0).count() >= 0
                && new int[n] instanceof int[] nx && new long[n] instanceof long[] F && new int[n] instanceof int[] pv && new long[n] instanceof long[] E && new long[n] instanceof long[] A
                && IntStream.range(0, n).filter(i -> (Integer) (n - 1 - i) instanceof Integer k && dpos[k] > 0 && k < le[k]
                        && new int[]{k + 1} instanceof int[] j
                        && (j[0] < le[k] && g[j[0]] >= g[k] ? IntStream.range(0, n).anyMatch(z -> !(j[0] < le[k] && g[j[0]] >= g[k] && (j[0] = nx[j[0]]) >= 0)) : true)
                        && (nx[k] = j[0]) >= 0 && (F[k] = (long) g[k] * (j[0] - k) + (j[0] < le[k] ? F[j[0]] : 0)) >= 0).count() >= 0
                && IntStream.range(1, n).filter(k -> (k < le[k]
                        ? new int[]{k - 1} instanceof int[] j
                                && (j[0] >= ls[k] && g[j[0]] >= g[k] ? IntStream.range(0, n).anyMatch(z -> !(j[0] >= ls[k] && g[j[0]] >= g[k] && (j[0] = pv[j[0]]) >= -1)) : true)
                                && (pv[k] = j[0]) >= -1 && (E[k] = (long) g[k] * (k - j[0]) + (j[0] >= ls[k] ? E[j[0]] : 0)) >= 0
                        : true)
                        && (A[k] = A[ppos[k]] + cnt[ord[ppos[k]]] + (dpos[k] - 1) + (k > ls[k] ? E[k - 1] : 0) + (k < le[k] ? F[k] : 0)) >= 0).count() >= 0
                ? IntStream.rangeClosed(1, n).mapToObj(v -> String.valueOf(A[pos[v]])).collect(Collectors.joining(" ")) : "");
    }
}
