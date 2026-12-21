
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && (Integer) ((m + 1) / 2) instanceof Integer base
                && new int[m + 2] instanceof int[] bv
                && IntStream.rangeClosed(1, m).allMatch(b -> (bv[b % 2 == 1 ? (b + 1) / 2 : base + b / 2] = b) > 0)
                && new int[4 * m + 8] instanceof int[] lo && new int[4 * m + 8] instanceof int[] hi && new int[4 * m + 8] instanceof int[] mn
                && new int[4 * m + 8] instanceof int[] cn && new long[4 * m + 8] instanceof long[] sm && new int[4 * m + 8] instanceof int[] lz
                && new int[8] instanceof int[] qa && new int[8] instanceof int[] tp && new long[4] instanceof long[] rs
                && new IntPredicate[1] instanceof IntPredicate[] BU && new IntPredicate[1] instanceof IntPredicate[] UP && new IntPredicate[1] instanceof IntPredicate[] QR
                && (lo[1] = 1) > 0 && (hi[1] = m) >= 0
                && ((IntPredicate) (nd -> (mn[nd] = Math.min(mn[2 * nd], mn[2 * nd + 1])) >= 0
                        && (cn[nd] = (mn[2 * nd] == mn[nd] ? cn[2 * nd] : 0) + (mn[2 * nd + 1] == mn[nd] ? cn[2 * nd + 1] : 0)) >= 0
                        && (sm[nd] = (mn[2 * nd] == mn[nd] ? sm[2 * nd] : 0) + (mn[2 * nd + 1] == mn[nd] ? sm[2 * nd + 1] : 0)) >= 0)) instanceof IntPredicate pl
                && ((IntPredicate) (nd -> lz[nd] == 0 || ((mn[2 * nd] += lz[nd]) >= 0 && (lz[2 * nd] += lz[nd]) >= 0
                        && (mn[2 * nd + 1] += lz[nd]) >= 0 && (lz[2 * nd + 1] += lz[nd]) >= 0 && (lz[nd] = 0) == 0))) instanceof IntPredicate psh
                && ((IntPredicate) (z -> (Integer) (tp[0] % 2 == tp[2] ? tp[0] : tp[0] + 1) instanceof Integer fb
                        && (Integer) (tp[1] % 2 == tp[2] ? tp[1] : tp[1] - 1) instanceof Integer lb
                        && fb <= lb && fb >= 1 && lb <= m
                        && (qa[tp[3]] = fb % 2 == 1 ? (fb + 1) / 2 : base + fb / 2) > 0
                        && (qa[tp[3] + 1] = lb % 2 == 1 ? (lb + 1) / 2 : base + lb / 2) > 0)) instanceof IntPredicate setr
                && (BU[0] = nd -> lo[nd] == hi[nd] ? (cn[nd] = 1) > 0 && (sm[nd] = bv[lo[nd]]) >= 0
                        : (lo[2 * nd] = lo[nd]) > 0 && (hi[2 * nd] = (lo[nd] + hi[nd]) / 2) > 0 && (lo[2 * nd + 1] = (lo[nd] + hi[nd]) / 2 + 1) > 0 && (hi[2 * nd + 1] = hi[nd]) > 0
                                && BU[0].test(2 * nd) && BU[0].test(2 * nd + 1) && pl.test(nd)) != null
                && BU[0].test(1)
                && (UP[0] = nd -> qa[0] > hi[nd] || qa[1] < lo[nd]
                        || (qa[0] <= lo[nd] && hi[nd] <= qa[1] ? (mn[nd] += 1) >= 0 && (lz[nd] += 1) >= 0
                                : psh.test(nd) && UP[0].test(2 * nd) && UP[0].test(2 * nd + 1) && pl.test(nd))) != null
                && (QR[0] = nd -> qa[2] > hi[nd] || qa[3] < lo[nd] || mn[nd] > 0
                        || (qa[2] <= lo[nd] && hi[nd] <= qa[3] ? (rs[0] += cn[nd]) >= 0 && (rs[1] += sm[nd]) >= 0
                                : psh.test(nd) && QR[0].test(2 * nd) && QR[0].test(2 * nd + 1))) != null
                && new int[m + 2] instanceof int[] hdl && new int[m + 2] instanceof int[] hdr && new int[n + 1] instanceof int[] nl && new int[n + 1] instanceof int[] nr
                && IntStream.of(0).peek(z -> Arrays.fill(hdl, -1)).sum() == 0 && IntStream.of(0).peek(z -> Arrays.fill(hdr, -1)).sum() == 0
                && IntStream.range(0, n).allMatch(i -> (nl[i] = hdl[o[2 + 2 * i]]) >= -1 && (hdl[o[2 + 2 * i]] = i) >= 0
                        && (nr[i] = hdr[o[3 + 2 * i]]) >= -1 && (hdr[o[3 + 2 * i]] = i) >= 0)
                && new TreeMap<Integer, Integer>() instanceof TreeMap<Integer, Integer> msE && new TreeMap<Integer, Integer>() instanceof TreeMap<Integer, Integer> msO
                && new long[]{0} instanceof long[] tot
                && IntStream.range(0, m).map(t -> m - t).allMatch(a ->
                        IntStream.iterate(hdr[a], i -> i >= 0, i -> nr[i]).filter(i -> o[2 + 2 * i] < a)
                                .allMatch(i -> (a % 2 == 0 ? msE : msO).merge(a, 1, Integer::sum) > 0)
                        && IntStream.iterate(hdl[a], i -> i >= 0, i -> nl[i]).allMatch(i -> (Integer) o[3 + 2 * i] instanceof Integer r
                                && (r == a || ((r % 2 == 0 ? msE : msO).merge(r, -1, Integer::sum) != 0
                                        || (r % 2 == 0 ? msE : msO).remove(r) != null))
                                && (r - 1 < a || (tp[0] = a) > 0 && (tp[1] = r - 1) > 0 && (tp[2] = 1 - a % 2) >= 0 && (tp[3] = 0) == 0
                                        && (!setr.test(0) || UP[0].test(1)))
                                && ((r - a + 1) % 2 == 1
                                        || (tp[0] = r) > 0 && (tp[1] = m) > 0 && (tp[2] = 0) == 0 && (tp[3] = 0) == 0 && (!setr.test(0) || UP[0].test(1))
                                                && (tp[2] = 1) > 0 && (!setr.test(0) || UP[0].test(1))))
                        && (Integer) (msE.isEmpty() && msO.isEmpty() ? a - 1
                                : Math.max(msE.isEmpty() ? 0 : msE.lastKey(), msO.isEmpty() ? 0 : msO.lastKey())) instanceof Integer maxRY
                        && (Integer) ((a % 2 == 0 ? msO : msE).isEmpty() ? m : (a % 2 == 0 ? msO : msE).firstKey() - 1) instanceof Integer lim
                        && (lim < a || ((rs[0] = 0) == 0 && (rs[1] = 0) == 0
                                && (Integer) Math.min(lim, maxRY - 1) instanceof Integer hi1
                                && (hi1 < a || (tp[0] = a) > 0 && (tp[1] = hi1) > 0 && (tp[2] = a % 2) >= 0 && (tp[3] = 2) > 0
                                        && (!setr.test(0) || QR[0].test(1)))
                                && (Integer) Math.max(a, maxRY) instanceof Integer lo2
                                && (lo2 > lim || (tp[0] = lo2) > 0 && (tp[1] = lim) > 0 && (tp[2] = 0) == 0 && (tp[3] = 2) > 0
                                        && (!setr.test(0) || QR[0].test(1))
                                        && (tp[2] = 1) > 0 && (!setr.test(0) || QR[0].test(1)))
                                && (tot[0] += rs[1] - (long) (a - 1) * rs[0]) >= Long.MIN_VALUE)))
                && new int[m + 3] instanceof int[] cov
                && IntStream.range(0, n).allMatch(i -> ++cov[o[2 + 2 * i]] > Integer.MIN_VALUE && --cov[o[3 + 2 * i] + 1] < Integer.MAX_VALUE)
                && new int[]{0, 0} instanceof int[] gg
                && IntStream.rangeClosed(1, m + 1).allMatch(b -> (b > m || (gg[0] += cov[b]) >= 0)
                        && (b <= m && gg[0] == 0 ? ++gg[1] > 0
                                : (tot[0] -= (long) gg[1] * (gg[1] + 1) * (gg[1] + 2) / 6) <= Long.MAX_VALUE && (gg[1] = 0) == 0))
                ? tot[0] : "");
    }
}
