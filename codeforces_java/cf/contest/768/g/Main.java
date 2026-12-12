import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n
                && new int[n + 2] instanceof int[] par && new int[n + 2] instanceof int[] deg && new int[]{0} instanceof int[] rt
                && IntStream.range(0, n).allMatch(i -> (par[o[2 + 2 * i]] = o[1 + 2 * i]) >= 0
                        && (o[1 + 2 * i] != 0 || (rt[0] = o[2 + 2 * i]) > 0) && (o[1 + 2 * i] == 0 || ++deg[o[1 + 2 * i]] > 0))
                && new int[n + 2] instanceof int[] st && new int[n + 2] instanceof int[] ch
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v] = st[v - 1] + deg[v - 1]) >= 0)
                && new int[n + 2] instanceof int[] fp && IntStream.rangeClosed(1, n).allMatch(v -> (fp[v] = st[v]) >= 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> par[v] == 0 || (ch[fp[par[v]]++] = v) > 0)
                && new int[n + 2] instanceof int[] ord && new int[n + 2] instanceof int[] sz && new int[n + 2] instanceof int[] tin && new int[n + 2] instanceof int[] tout
                && new int[n + 2] instanceof int[] stk && new int[]{0, 0} instanceof int[] sp
                && (stk[sp[0]++] = rt[0]) > 0
                && IntStream.range(0, n).allMatch(t -> (Integer) stk[--sp[0]] instanceof Integer v
                        && (ord[++sp[1]] = v) > 0 && (tin[v] = sp[1]) > 0
                        && IntStream.range(st[v], st[v] + deg[v]).allMatch(e -> (stk[sp[0]++] = ch[e]) > 0))
                && IntStream.range(0, n).map(t -> n - t).allMatch(t -> (Integer) ord[t] instanceof Integer v
                        && (sz[v] = 1 + IntStream.range(st[v], st[v] + deg[v]).map(e -> sz[ch[e]]).sum()) > 0
                        && (tout[v] = tin[v] + sz[v] - 1) > 0)
                && new int[(n + 2) * 20] instanceof int[] lc && new int[(n + 2) * 20] instanceof int[] rc && new int[(n + 2) * 20] instanceof int[] cnt
                && new int[n + 2] instanceof int[] R && new int[4] instanceof int[] nc && new int[8] instanceof int[] qd && new int[8] instanceof int[] bs
                && IntStream.rangeClosed(1, n).allMatch(i -> (Integer) sz[ord[i]] instanceof Integer x
                        && (Integer) (R[i] = ++nc[0]) > 0 && (lc[nc[0]] = lc[R[i - 1]]) >= 0 && (rc[nc[0]] = rc[R[i - 1]]) >= 0 && (cnt[nc[0]] = cnt[R[i - 1]] + 1) > 0
                        && (qd[0] = nc[0]) > 0 && (qd[1] = R[i - 1]) >= 0 && (qd[6] = 1) > 0 && (qd[7] = n) > 0
                        && IntStream.range(0, 20).allMatch(z -> qd[6] >= qd[7]
                                || (Integer) ((qd[6] + qd[7]) / 2) instanceof Integer mid
                                        && (x <= mid
                                                ? (lc[qd[0]] = ++nc[0]) > 0 && (lc[nc[0]] = lc[lc[qd[1]]]) >= 0 && (rc[nc[0]] = rc[lc[qd[1]]]) >= 0 && (cnt[nc[0]] = cnt[lc[qd[1]]] + 1) > 0
                                                        && (qd[1] = lc[qd[1]]) >= 0 && (qd[0] = nc[0]) > 0 && (qd[7] = mid) > 0
                                                : (rc[qd[0]] = ++nc[0]) > 0 && (lc[nc[0]] = lc[rc[qd[1]]]) >= 0 && (rc[nc[0]] = rc[rc[qd[1]]]) >= 0 && (cnt[nc[0]] = cnt[rc[qd[1]]] + 1) > 0
                                                        && (qd[1] = rc[qd[1]]) >= 0 && (qd[0] = nc[0]) > 0 && (qd[6] = mid + 1) > 0)))
                && new int[4 * n + 8] instanceof int[] pc
                && ((IntPredicate) (x -> (qd[3] = 1) > 0 && (qd[6] = 1) > 0 && (qd[7] = n) > 0 && (pc[1] += bs[4]) >= 0
                        && IntStream.range(0, 20).allMatch(z -> qd[6] >= qd[7]
                                || (Integer) ((qd[6] + qd[7]) / 2) instanceof Integer mid
                                        && (x <= mid ? (qd[3] = 2 * qd[3]) > 0 && (qd[7] = mid) > 0 : (qd[3] = 2 * qd[3] + 1) > 0 && (qd[6] = mid + 1) > 0)
                                        && (pc[qd[3]] += bs[4]) >= 0))) instanceof IntPredicate padd
                && ((IntUnaryOperator) (X -> (qd[0] = bs[0]) >= 0 && (qd[1] = bs[1]) >= 0 && (qd[2] = bs[2]) >= 0 && (qd[3] = 1) > 0
                        && (qd[4] = 0) == 0 && (qd[6] = 1) > 0 && (qd[7] = n) > 0
                        && IntStream.range(0, 20).allMatch(z -> qd[6] >= qd[7]
                                || (Integer) ((qd[6] + qd[7]) / 2) instanceof Integer mid
                                        && (X <= mid
                                                ? (qd[0] = lc[qd[0]]) >= 0 && (qd[1] = lc[qd[1]]) >= 0 && (qd[2] = lc[qd[2]]) >= 0 && (qd[3] = 2 * qd[3]) > 0 && (qd[7] = mid) > 0
                                                : (qd[4] += cnt[lc[qd[0]]] - cnt[lc[qd[1]]] + cnt[lc[qd[2]]] - (bs[3] == 1 ? pc[2 * qd[3]] : 0)) >= Integer.MIN_VALUE
                                                        && (qd[0] = rc[qd[0]]) >= 0 && (qd[1] = rc[qd[1]]) >= 0 && (qd[2] = rc[qd[2]]) >= 0 && (qd[3] = 2 * qd[3] + 1) > 0 && (qd[6] = mid + 1) > 0))
                        && (qd[6] > X || (qd[4] += cnt[qd[0]] - cnt[qd[1]] + cnt[qd[2]] - (bs[3] == 1 ? pc[qd[3]] : 0)) >= Integer.MIN_VALUE)
                        ? qd[4] : qd[4])) instanceof IntUnaryOperator cle
                && ((IntUnaryOperator) (K0 -> (qd[0] = bs[0]) >= 0 && (qd[1] = bs[1]) >= 0 && (qd[2] = bs[2]) >= 0 && (qd[3] = 1) > 0
                        && (qd[5] = K0) > 0 && (qd[6] = 1) > 0 && (qd[7] = n) > 0
                        && IntStream.range(0, 20).allMatch(z -> qd[6] >= qd[7]
                                || (Integer) ((qd[6] + qd[7]) / 2) instanceof Integer mid
                                        && (Integer) (cnt[lc[qd[0]]] - cnt[lc[qd[1]]] + cnt[lc[qd[2]]] - (bs[3] == 1 ? pc[2 * qd[3]] : 0)) instanceof Integer L
                                        && (qd[5] <= L
                                                ? (qd[0] = lc[qd[0]]) >= 0 && (qd[1] = lc[qd[1]]) >= 0 && (qd[2] = lc[qd[2]]) >= 0 && (qd[3] = 2 * qd[3]) > 0 && (qd[7] = mid) > 0
                                                : (qd[5] -= L) > 0 && (qd[0] = rc[qd[0]]) >= 0 && (qd[1] = rc[qd[1]]) >= 0 && (qd[2] = rc[qd[2]]) >= 0 && (qd[3] = 2 * qd[3] + 1) > 0 && (qd[6] = mid + 1) > 0))
                        ? qd[6] : qd[6])) instanceof IntUnaryOperator kth
                && new TreeMap<Integer, Integer>() instanceof TreeMap<Integer, Integer> anc
                && new int[n + 2] instanceof int[] ans && new int[n + 2] instanceof int[] pstk && new int[]{0} instanceof int[] pn
                && new int[8] instanceof int[] cm && new int[4] instanceof int[] cand
                && IntStream.rangeClosed(1, n).allMatch(t -> (Integer) ord[t] instanceof Integer v
                        && (IntStream.range(0, n + 1).anyMatch(z -> !(pn[0] > 0 && tout[pstk[pn[0] - 1]] < tin[v]
                                && (Integer) pstk[--pn[0]] instanceof Integer w
                                && (bs[4] = -1) < 0 && padd.test(sz[w])
                                && (w == rt[0] || (anc.merge(sz[w], -1, Integer::sum) != 0 || anc.remove(sz[w]) != null)))) || true)
                        && (cm[0] = 0) == 0 && (cm[1] = 0) == 0 && (cm[2] = Integer.MAX_VALUE) > 0 && (cm[3] = -1) < 0 && (cm[4] = 0) == 0
                        && IntStream.range(st[v], st[v] + deg[v]).allMatch(e -> (Integer) sz[ch[e]] instanceof Integer s2
                                && ++cm[4] > 0 && (s2 <= cm[0] ? (cm[1] = Math.max(cm[1], s2)) >= 0
                                        : (cm[1] = cm[0]) >= 0 && (cm[0] = s2) > 0 && (cm[3] = ch[e]) > 0)
                                && (cm[2] = Math.min(cm[2], s2)) > 0)
                        && (v == rt[0] || (Integer) (n - sz[v]) instanceof Integer up && ++cm[4] > 0
                                && (up <= cm[0] ? (cm[1] = Math.max(cm[1], up)) >= 0
                                        : (cm[1] = cm[0]) >= 0 && (cm[0] = up) > 0 && (cm[3] = 0) == 0)
                                && (cm[2] = Math.min(cm[2], up)) > 0)
                        && (cm[4] == 0 ? (ans[v] = 0) == 0
                                : cm[4] == 1 ? (ans[v] = cm[0]) > 0
                                : (ans[v] = cm[0]) > 0 && (Integer) ((cm[0] - cm[2]) / 2) instanceof Integer tg
                                        && (cm[3] > 0
                                                ? (bs[0] = R[tout[cm[3]]]) >= 0 && (bs[1] = R[tin[cm[3]] - 1]) >= 0 && (bs[2] = 0) == 0 && (bs[3] = 0) == 0
                                                : (bs[0] = R[n]) > 0 && (bs[1] = R[tout[v]]) >= 0 && (bs[2] = R[tin[v] - 1]) >= 0 && (bs[3] = 1) > 0)
                                        && (Integer) cle.applyAsInt(tg) instanceof Integer k1
                                        && (Integer) cle.applyAsInt(n) instanceof Integer k2
                                        && (cand[0] = k1 > 0 ? kth.applyAsInt(k1) : -1) >= -1
                                        && (cand[1] = k2 > k1 ? kth.applyAsInt(k1 + 1) : -1) >= -1
                                        && (cand[2] = -1) < 0 && (cand[3] = -1) < 0
                                        && (cm[3] > 0 || anc.isEmpty()
                                                || (Integer) (tg + sz[v]) instanceof Integer tg2
                                                        && (cand[2] = anc.floorKey(tg2) == null ? -1 : anc.floorKey(tg2) - sz[v]) >= -1
                                                        && (cand[3] = anc.ceilingKey(tg2) == null ? -1 : anc.ceilingKey(tg2) - sz[v]) >= -1)
                                        && IntStream.range(0, 4).allMatch(ci -> cand[ci] < 1 || cand[ci] > cm[0] - 1
                                                || (ans[v] = Math.min(ans[v], Math.max(cm[1], Math.max(cm[0] - cand[ci], cm[2] + cand[ci])))) > 0))
                        && (bs[4] = 1) > 0 && padd.test(sz[v])
                        && (v == rt[0] || anc.merge(sz[v], 1, Integer::sum) > 0)
                        && (pstk[pn[0]++] = v) > 0)
                ? IntStream.rangeClosed(1, n).mapToObj(v -> String.valueOf(ans[v])).collect(Collectors.joining("\n")) + "\n" : "");
    }
}
