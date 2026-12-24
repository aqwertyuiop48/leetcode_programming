import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) 131072 instanceof Integer SZ && (Integer) Integer.MAX_VALUE instanceof Integer INF
                && new int[4 * SZ] instanceof int[] mx && new int[4 * SZ] instanceof int[] se && new int[4 * SZ] instanceof int[] cn && new long[4 * SZ] instanceof long[] sm && new int[2 * SZ] instanceof int[] LO && new int[2 * SZ] instanceof int[] HI && new int[4] instanceof int[] g && new int[]{1} instanceof int[] p
                && IntStream.range(0, 4 * SZ).filter(i -> (mx[i] = INF) + (se[i] = -1) < 0).count() == 0
                && IntStream.range(1, 2 * SZ).filter(nd -> (Integer) (SZ >> (31 - Integer.numberOfLeadingZeros(nd))) instanceof Integer len && (HI[nd] = (LO[nd] = (nd - Integer.highestOneBit(nd)) * len) + len) < 0).count() == 0
                && ((IntBinaryOperator) (c, vv) -> ((sm[g[0] + c] -= (long) (mx[g[0] + c] - vv) * cn[g[0] + c]) + (mx[g[0] + c] = vv)) < 0 ? 1 : 0) instanceof IntBinaryOperator ap
                && ((IntUnaryOperator) nd -> (mx[g[0] + 2 * nd] > mx[g[0] + nd] ? ap.applyAsInt(2 * nd, mx[g[0] + nd]) : 0) + (mx[g[0] + 2 * nd + 1] > mx[g[0] + nd] ? ap.applyAsInt(2 * nd + 1, mx[g[0] + nd]) : 0)) instanceof IntUnaryOperator push
                && ((IntUnaryOperator) nd -> (mx[g[0] + nd] = Math.max(mx[g[0] + 2 * nd], mx[g[0] + 2 * nd + 1])) > 0
                        && (cn[g[0] + nd] = (mx[g[0] + 2 * nd] == mx[g[0] + nd] ? cn[g[0] + 2 * nd] : 0) + (mx[g[0] + 2 * nd + 1] == mx[g[0] + nd] ? cn[g[0] + 2 * nd + 1] : 0)) >= 0
                        && (se[g[0] + nd] = Math.max(mx[g[0] + 2 * nd] == mx[g[0] + nd] ? se[g[0] + 2 * nd] : mx[g[0] + 2 * nd], mx[g[0] + 2 * nd + 1] == mx[g[0] + nd] ? se[g[0] + 2 * nd + 1] : mx[g[0] + 2 * nd + 1])) >= -1
                        && (sm[g[0] + nd] = sm[g[0] + 2 * nd] + sm[g[0] + 2 * nd + 1]) >= 0 ? 0 : 1) instanceof IntUnaryOperator pull
                && new IntUnaryOperator[2] instanceof IntUnaryOperator[] R && new IntToLongFunction[1] instanceof IntToLongFunction[] Q
                && (R[0] = nd -> mx[g[0] + nd] <= g[3] || HI[nd] <= g[1] || LO[nd] >= g[2] ? 0
                        : g[1] <= LO[nd] && HI[nd] <= g[2] && se[g[0] + nd] < g[3] ? ap.applyAsInt(nd, g[3])
                        : push.applyAsInt(nd) + R[0].applyAsInt(2 * nd) + R[0].applyAsInt(2 * nd + 1) + pull.applyAsInt(nd)) != null
                && (R[1] = nd -> nd >= SZ ? ((cn[g[0] + nd] = 1) + (sm[g[0] + nd] = mx[g[0] + nd]) > 0 ? 0 : 1)
                        : push.applyAsInt(nd) + R[1].applyAsInt(g[1] < (LO[nd] + HI[nd]) / 2 ? 2 * nd : 2 * nd + 1) + pull.applyAsInt(nd)) != null
                && (Q[0] = nd -> HI[nd] <= g[1] || LO[nd] >= g[2] ? 0L
                        : g[1] <= LO[nd] && HI[nd] <= g[2] ? sm[g[0] + nd]
                        : push.applyAsInt(nd) * 0L + Q[0].applyAsLong(2 * nd) + Q[0].applyAsLong(2 * nd + 1)) != null
                && IntStream.range(1, SZ).boxed().collect(Collectors.toCollection(TreeSet::new)) instanceof TreeSet<Integer> NU
                && IntStream.range(1, SZ).boxed().collect(Collectors.toCollection(TreeSet::new)) instanceof TreeSet<Integer> ND
                && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, n).filter(i -> !((Integer) o[p[0]] instanceof Integer ty && (Integer) o[p[0] + 1] instanceof Integer l && (Integer) o[p[0] + 2] instanceof Integer r
                        && (ty == 1 ? (Integer) o[p[0] + 3] instanceof Integer k && (p[0] += 4) > 0 && (Integer) (k > 0 ? 0 : 1) instanceof Integer t && (g[0] = t * 2 * SZ) + (g[1] = l) + (g[2] = r) + (g[3] = Math.abs(k)) > 0 && R[0].applyAsInt(1) == 0
                                && (t == 0 ? NU : ND) instanceof TreeSet<Integer> cs && (t == 0 ? ND : NU) instanceof TreeSet<Integer> ot
                                && Stream.generate(() -> cs.ceiling(l)).takeWhile(x -> x != null && x < r).filter(x -> cs.remove(x) && !ot.contains(x) && (g[1] = x) + (g[0] = 0) + R[1].applyAsInt(1) + (g[0] = 2 * SZ) + R[1].applyAsInt(1) < 0).count() == 0
                            : (p[0] += 3) > 0 && (g[0] = 0) + (g[1] = l) + (g[2] = r) == l + r && (Long) Q[0].applyAsLong(1) instanceof Long a && (g[0] = 2 * SZ) > 0 && sb.append(a + Q[0].applyAsLong(1)).append('\n') != null))).count() == 0
                ? sb : "");
    }
}
