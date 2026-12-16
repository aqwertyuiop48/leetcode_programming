import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q
                && (Integer) (32 - Integer.numberOfLeadingZeros(Math.max(1, n - 1))) instanceof Integer D && (Integer) (1 << D) instanceof Integer sz
                && (Integer) (n * (D + 1) + 2) instanceof Integer NN && new int[NN] instanceof int[] lc && new int[NN] instanceof int[] rc && new int[NN] instanceof int[] cnt
                && new int[n + 1] instanceof int[] root && new int[4] instanceof int[] u
                && IntStream.range(0, n).allMatch(i -> (u[0] = root[i]) >= 0 && (u[1] = ++u[3]) > 0 && (root[i + 1] = u[1]) > 0 && IntStream.rangeClosed(0, D).allMatch(d -> (cnt[u[1]] = cnt[u[0]] + 1) > 0
                        && (d == D || (o[2 + i] - 1 >> (D - 1 - d) & 1) == 1
                                ? d == D || (lc[u[1]] = lc[u[0]]) >= 0 && (rc[u[1]] = ++u[3]) > 0 && (u[0] = rc[u[0]]) >= 0 && (u[1] = rc[u[1]]) > 0
                                : (rc[u[1]] = rc[u[0]]) >= 0 && (lc[u[1]] = ++u[3]) > 0 && (u[0] = lc[u[0]]) >= 0 && (u[1] = lc[u[1]]) > 0)))
                && new int[600] instanceof int[] sa && new int[600] instanceof int[] sb && new int[600] instanceof int[] sl && new int[600] instanceof int[] sn && new int[8] instanceof int[] h
                && new StringBuilder() instanceof StringBuilder out && (Integer) (2 + n) instanceof Integer QB
                && IntStream.range(0, q).allMatch(j -> (h[0] = 0) == 0 && (h[1] = -1) < 0 && (h[6] = (o[QB + 3 * j + 1] - o[QB + 3 * j] + 1) / o[QB + 3 * j + 2]) >= 0
                        && (cnt[root[o[QB + 3 * j + 1]]] - cnt[root[o[QB + 3 * j] - 1]] <= h[6] || (sa[h[0]] = root[o[QB + 3 * j + 1]]) > 0 && (sb[h[0]] = root[o[QB + 3 * j] - 1]) >= 0 && (sl[h[0]] = 0) == 0 && (sn[h[0]++] = sz) > 0)
                        && IntStream.range(0, 1000).anyMatch(z -> h[0] == 0 || (h[2] = sa[--h[0]]) >= 0 && (h[3] = sb[h[0]]) >= 0 && (h[4] = sl[h[0]]) >= 0 && (h[5] = sn[h[0]]) > 0
                                && (h[5] == 1 ? (h[1] = h[4] + 1) > 0
                                        : (cnt[rc[h[2]]] - cnt[rc[h[3]]] <= h[6] || (sa[h[0]] = rc[h[2]]) >= 0 && (sb[h[0]] = rc[h[3]]) >= 0 && (sl[h[0]] = h[4] + h[5] / 2) >= 0 && (sn[h[0]++] = h[5] / 2) > 0)
                                                && (cnt[lc[h[2]]] - cnt[lc[h[3]]] <= h[6] || (sa[h[0]] = lc[h[2]]) >= 0 && (sb[h[0]] = lc[h[3]]) >= 0 && (sl[h[0]] = h[4]) >= 0 && (sn[h[0]++] = h[5] / 2) > 0) && false))
                        && out.append(h[1]).append('\n') != null)
                ? out : "");
    }
}
