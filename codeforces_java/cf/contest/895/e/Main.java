import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw
            && Long.valueOf(IntStream.range(0, raw.length).filter(i -> raw[i] > 44 && (i == 0 || raw[i - 1] < 45)).count() + 1) instanceof Long tc
            && new long[tc.intValue() + 1] instanceof long[] t && new long[4] instanceof long[] st
            && IntStream.range(0, raw.length + 1).filter(i -> Integer.valueOf(i < raw.length ? raw[i] : 32) instanceof Integer c
                && (c > 47 ? (st[0] = st[0] * 10 + c - 48) + (st[1] = 1) : c == 45 ? (st[2] = 1) : st[1] == 1 ? (t[(int) st[3]++] = st[2] == 1 ? -st[0] : st[0]) + (st[0] = 0) + (st[1] = 0) + (st[2] = 0) : 0) < 0).count() >= 0
            && Integer.valueOf((int) t[0]) instanceof Integer n && Integer.valueOf((int) t[1]) instanceof Integer q
            && Integer.valueOf(Integer.highestOneBit(Math.max(1, n - 1)) << 1) instanceof Integer N
            && new double[2 * N] instanceof double[] sum && new double[2 * N] instanceof double[] mul && new double[2 * N] instanceof double[] add && new double[2 * N] instanceof double[] wd && new int[2 * N] instanceof int[] lo && new int[2 * N] instanceof int[] hi
            && new double[5] instanceof double[] pa && new int[2] instanceof int[] qi && new double[2] instanceof double[] ab
            && IntStream.range(1, 2 * N).filter(i -> (mul[i] = 1) + (wd[i] = N >> (31 - Integer.numberOfLeadingZeros(i))) + (lo[i] = (i - Integer.highestOneBit(i)) * (N >> (31 - Integer.numberOfLeadingZeros(i)))) + (hi[i] = lo[i] + (N >> (31 - Integer.numberOfLeadingZeros(i))) - 1) < 0).count() >= 0
            && IntStream.range(0, n).filter(i -> (sum[N + i] = t[2 + i]) < 0).count() >= 0
            && IntStream.range(1, N).filter(z -> Integer.valueOf(N - z) instanceof Integer i && (sum[i] = sum[2 * i] + sum[2 * i + 1]) < 0).count() >= 0
            && new java.util.function.IntUnaryOperator[2] instanceof java.util.function.IntUnaryOperator[] fn
            && (fn[0] = nd -> (sum[nd] = ab[0] * sum[nd] + ab[1] * wd[nd]) + (mul[nd] = ab[0] * mul[nd]) + (add[nd] = ab[0] * add[nd] + ab[1]) < 0 ? 1 : 0) != null
            && (fn[1] = nd -> (ab[0] = mul[nd]) + (ab[1] = add[nd]) >= 0 && fn[0].applyAsInt(2 * nd) + fn[0].applyAsInt(2 * nd + 1) >= 0 && (mul[nd] = 1) + (add[nd] = 0) >= 0 ? 0 : 0) != null
            && new java.util.function.IntUnaryOperator[1] instanceof java.util.function.IntUnaryOperator[] U
            && (U[0] = nd -> (qi[1] < lo[nd] || qi[0] > hi[nd] ? 0
                    : qi[0] <= lo[nd] && hi[nd] <= qi[1] ? ((ab[0] = pa[2]) + (ab[1] = pa[3]) >= 0 ? fn[0].applyAsInt(nd) : 0)
                    : (mul[nd] != 1 || add[nd] != 0 ? fn[1].applyAsInt(nd) : 0) + (qi[0] <= hi[2 * nd] && qi[1] >= lo[2 * nd] ? U[0].applyAsInt(2 * nd) : 0) + (qi[1] >= lo[2 * nd + 1] && qi[0] <= hi[2 * nd + 1] ? U[0].applyAsInt(2 * nd + 1) : 0) + ((sum[nd] = sum[2 * nd] + sum[2 * nd + 1]) < 0 ? 1 : 0))) != null
            && new java.util.function.IntToDoubleFunction[1] instanceof java.util.function.IntToDoubleFunction[] Q
            && (Q[0] = nd -> (qi[1] < lo[nd] || qi[0] > hi[nd] ? 0.0
                    : qi[0] <= lo[nd] && hi[nd] <= qi[1] ? sum[nd]
                    : (mul[nd] != 1 || add[nd] != 0 ? fn[1].applyAsInt(nd) : 0) + (qi[0] <= hi[2 * nd] && qi[1] >= lo[2 * nd] ? Q[0].applyAsDouble(2 * nd) : 0.0) + (qi[1] >= lo[2 * nd + 1] && qi[0] <= hi[2 * nd + 1] ? Q[0].applyAsDouble(2 * nd + 1) : 0.0))) != null
            && new int[]{2 + n} instanceof int[] pp && new StringBuilder() instanceof StringBuilder sb
            && IntStream.range(0, q).filter(z -> Integer.valueOf((int) t[pp[0]]) instanceof Integer ty
                && (ty == 1
                    ? Integer.valueOf((int) t[pp[0] + 1] - 1) instanceof Integer l1 && Integer.valueOf((int) t[pp[0] + 2] - 1) instanceof Integer r1
                        && Integer.valueOf((int) t[pp[0] + 3] - 1) instanceof Integer l2 && Integer.valueOf((int) t[pp[0] + 4] - 1) instanceof Integer r2
                        && (pp[0] += 5) > 0 && (qi[0] = l1) + (qi[1] = r1) >= 0 && Double.valueOf(Q[0].applyAsDouble(1)) instanceof Double s1
                        && (qi[0] = l2) + (qi[1] = r2) >= 0 && Double.valueOf(Q[0].applyAsDouble(1)) instanceof Double s2
                        && Double.valueOf(r1 - l1 + 1) instanceof Double len1 && Double.valueOf(r2 - l2 + 1) instanceof Double len2
                        && (qi[0] = l1) + (qi[1] = r1) + (pa[2] = (len1 - 1) / len1) + (pa[3] = s2 / (len2 * len1)) >= 0 && U[0].applyAsInt(1) >= 0
                        && (qi[0] = l2) + (qi[1] = r2) + (pa[2] = (len2 - 1) / len2) + (pa[3] = s1 / (len1 * len2)) >= 0 && U[0].applyAsInt(1) >= 0
                    : (qi[0] = (int) t[pp[0] + 1] - 1) + (qi[1] = (int) t[pp[0] + 2] - 1) >= 0 && (pp[0] += 3) > 0
                        && sb.append(String.format(Locale.ROOT, "%.7f\n", Q[0].applyAsDouble(1))).length() > 0) && false).count() >= 0
            ? sb : "");
    }
}
