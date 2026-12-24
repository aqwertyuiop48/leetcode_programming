import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && new long[raw.length / 2 + 4] instanceof long[] tk
            && new long[3] instanceof long[] ps
            && IntStream.range(0, raw.length).filter(i -> raw[i] == 45 ? (ps[1] = 1) < 0
                : raw[i] < 48 ? false
                : (tk[(int) ps[2]] = ps[1] == 1 ? -(ps[0] = ps[0] * 10 + raw[i] - 48) : (ps[0] = ps[0] * 10 + raw[i] - 48))
                    + 0L * (i + 1 == raw.length || raw[i + 1] < 48 ? (ps[0] = 0) + (ps[1] = 0) + (ps[2]++) : 0L) == Long.MIN_VALUE).count() >= 0
            && Long.valueOf(tk[0]) instanceof Long r
            && Integer.valueOf((int) tk[1]) instanceof Integer n
            && new int[n] instanceof int[] os
            && new long[n + 1] instanceof long[] X
            && new long[n + 1] instanceof long[] Y
            && new long[]{2, 0, 0, 0} instanceof long[] hs
            && IntStream.range(0, n).filter(q -> (hs[3] = (os[q] = (int) hs[0]) * 0L
                + (tk[(int) hs[0]] == 1 ? (X[(int) hs[1]] = tk[(int) hs[0] + 1]) * 0L + (Y[(int) hs[1]] = tk[(int) hs[0] + 2]) * 0L + (hs[1]++) * 0L : 0L)
                + (hs[0] += tk[(int) hs[0]] == 2 ? 2 : 3) * 0L) < -5).count() >= 0
            && Integer.valueOf((int) hs[1]) instanceof Integer m
            && (IntBinaryOperator) ((k, l) -> Long.compare(Y[k] * (X[l] + r), (X[k] + r) * Y[l])) instanceof IntBinaryOperator ca
            && (IntBinaryOperator) ((k, l) -> Long.compare(Y[k] * (r - X[l]), (r - X[k]) * Y[l])) instanceof IntBinaryOperator cb
            && (LongBinaryOperator) ((u, y) -> u >= 0 ? Double.doubleToLongBits((double) y / (u + y)) >>> 19 : (1L << 44) - (Double.doubleToLongBits((double) y / (y - u)) >>> 19)) instanceof LongBinaryOperator kf
            && IntStream.range(0, m).mapToLong(k -> (kf.applyAsLong(X[k] + r, Y[k]) << 19) | k).sorted().mapToInt(v -> (int) (v & 524287L)).toArray() instanceof int[] oa
            && IntStream.range(0, m).mapToLong(k -> (kf.applyAsLong(r - X[k], Y[k]) << 19) | k).sorted().mapToInt(v -> (int) (v & 524287L)).toArray() instanceof int[] ob
            && (ToIntBiFunction<int[], IntBinaryOperator>) ((arr, cm) -> (int) IntStream.range(0, m - 1).filter(p -> cm.applyAsInt(arr[p], arr[p + 1]) > 0
                && (arr[p] ^= arr[p + 1]) + (arr[p + 1] ^= arr[p]) + (arr[p] ^= arr[p + 1]) >= 0).count()) instanceof ToIntBiFunction<int[], IntBinaryOperator> fix
            && (IntStream.range(0, 1000000).anyMatch(z -> fix.applyAsInt(oa, ca) == 0) || true)
            && (IntStream.range(0, 1000000).anyMatch(z -> fix.applyAsInt(ob, cb) == 0) || true)
            && new int[m] instanceof int[] gs
            && new int[m] instanceof int[] pa
            && new int[m] instanceof int[] rb
            && IntStream.range(0, m).filter(p -> (pa[oa[p]] = p) + (gs[oa[p]] = (p > 0 && ca.applyAsInt(oa[p - 1], oa[p]) == 0) ? gs[oa[p - 1]] : p) < -5).count() >= 0
            && IntStream.range(0, m).filter(p -> (rb[ob[p]] = p == 0 ? 0 : rb[ob[p - 1]] + (cb.applyAsInt(ob[p - 1], ob[p]) != 0 ? 1 : 0)) < -5).count() >= 0
            && Integer.valueOf(Integer.highestOneBit(Math.max(1, m - 1)) * 2) instanceof Integer sz
            && Integer.valueOf(Integer.numberOfTrailingZeros(sz)) instanceof Integer lg
            && new int[2 * sz] instanceof int[] t
            && IntStream.range(0, 2 * sz).filter(q -> (t[q] = -1) < -5).count() >= 0
            && (IntBinaryOperator) ((pos, val) -> (int) IntStream.rangeClosed(0, lg).filter(h -> (t[(pos + sz) >> h] = h == 0 ? val : Math.max(t[((pos + sz) >> h) * 2], t[((pos + sz) >> h) * 2 + 1])) < -5).count()) instanceof IntBinaryOperator upd
            && (IntUnaryOperator) (l0 -> Math.max(t[l0 + sz], IntStream.range(0, lg).map(h -> (((l0 + sz) >> h) & 1) == 0 ? t[((l0 + sz) >> h) + 1] : -1).max().orElse(-1))) instanceof IntUnaryOperator sfx
            && new int[]{0} instanceof int[] cnt
            && new StringBuilder() instanceof StringBuilder sb
            && IntStream.range(0, n).filter(q -> Integer.valueOf((int) tk[os[q]]) instanceof Integer ty
                && (ty == 1
                    ? upd.applyAsInt(pa[cnt[0]], rb[cnt[0]++]) != 0
                    : ty == 2
                        ? upd.applyAsInt(pa[(int) tk[os[q] + 1] - 1], -1) != 0
                        : Integer.valueOf((int) tk[os[q] + 1] - 1) instanceof Integer i
                            && Integer.valueOf((int) tk[os[q] + 2] - 1) instanceof Integer j
                            && Boolean.valueOf((gs[i] <= gs[j] ? i : j) instanceof Integer i1
                                && (rb[i] <= rb[j] ? i : j) instanceof Integer i2
                                && Y[i1] * Y[i2] >= (X[i1] + r) * (r - X[i2])
                                && upd.applyAsInt(pa[i], -1) == 0
                                && upd.applyAsInt(pa[j], -1) == 0
                                && sfx.applyAsInt(Math.min(gs[i], gs[j])) < Math.min(rb[i], rb[j])) instanceof Boolean res
                            && upd.applyAsInt(pa[i], rb[i]) == 0
                            && upd.applyAsInt(pa[j], rb[j]) == 0
                            && sb.append(res ? "YES\n" : "NO\n").length() < 0)).count() >= 0
            ? sb : "");
    }
}
