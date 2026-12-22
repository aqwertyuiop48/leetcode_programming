
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).allMatch(i -> (Integer) (i < raw.length ? (int) raw[i] : 32) instanceof Integer x && ((x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0) | true))
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) (21 * n) instanceof Integer N21
                && new int[10042] instanceof int[] fc && IntStream.range(0, n).allMatch(i -> ++fc[o[4 + 3 * i] + 10] > 0) && new int[10043] instanceof int[] off
                && IntStream.rangeClosed(1, 10042).allMatch(g -> (off[g] = off[g - 1] + fc[g - 1]) >= 0)
                && new long[n] instanceof long[] R0 && new long[n] instanceof long[] R1 && new long[n] instanceof long[] R2 && new long[n] instanceof long[] R3
                && IntStream.range(0, n).allMatch(i -> (R0[i] = ((long) (o[4 + 3 * i] + 10) << 49) | ((long) (o[2 + 3 * i] + 1000000000) << 17) | i) > 0
                        && (R1[i] = ((long) (o[4 + 3 * i] + 10) << 49) | ((long) (o[2 + 3 * i] - o[3 + 3 * i]) + 2000000000L << 17) | i) > 0
                        && (R2[i] = ((long) (o[4 + 3 * i] + 10) << 49) | ((long) (o[2 + 3 * i] + o[3 + 3 * i] + 1) + 2000000000L << 17) | i) > 0
                        && (R3[i] = ((long) (1000000001 - o[3 + 3 * i]) << 20) | i) > 0)
                && Arrays.stream(R0).sorted().toArray() instanceof long[] K0 && Arrays.stream(R1).sorted().toArray() instanceof long[] K1
                && Arrays.stream(R2).sorted().toArray() instanceof long[] K2 && Arrays.stream(R3).sorted().toArray() instanceof long[] K3
                && new int[n] instanceof int[] xs && new int[n] instanceof int[] pos && new int[2 * n] instanceof int[] QV && new int[2 * n] instanceof int[] QI
                && new int[n] instanceof int[] tj && new int[n] instanceof int[] tf && new int[n] instanceof int[] tp && new int[n] instanceof int[] ti
                && IntStream.range(0, n).allMatch(e -> ((xs[e] = (int) (((K0[e] >>> 17) & 4294967295L) - 1000000000L)) & 0) == 0 && (pos[(int) (K0[e] & 131071)] = e - off[(int) (K0[e] >>> 49)]) >= 0
                        && ((QV[e] = (int) (((K1[e] >>> 17) & 4294967295L) - 2000000000L)) & 0) == 0 && (QI[e] = (int) (K1[e] & 131071)) >= 0
                        && ((QV[n + e] = (int) (((K2[e] >>> 17) & 4294967295L) - 2000000000L)) & 0) == 0 && (QI[n + e] = (int) (K2[e] & 131071)) >= 0
                        && (tj[e] = (int) (K3[e] & 1048575)) >= 0 && (tf[e] = o[4 + 3 * tj[e]] + 10) > 0 && (ti[e] = 21 * tj[e]) >= 0)
                && IntStream.range(0, n).allMatch(e -> (tp[e] = pos[tj[e]]) >= 0)
                && new int[210100] instanceof int[] PT && new int[420300] instanceof int[] CS && new int[2] instanceof int[] pc
                && IntStream.range(0, 10042 * 21).allMatch(e -> (e % 21 <= 2 * k && (Integer) (e / 21 - k + e % 21) instanceof Integer gs && gs >= 0 && gs < 10042 && fc[e / 21] > 0 && fc[gs] > 0
                        && (PT[pc[0]] = e) >= 0 && (CS[2 * pc[0] + 1] = CS[2 * pc[0]] + fc[e / 21] + fc[gs]) > 0 && (CS[2 * pc[0] + 2] = CS[2 * pc[0] + 1] + fc[e / 21] + fc[gs]) > 0 && ++pc[0] > 0) | true)
                && (Integer) CS[2 * pc[0]] instanceof Integer T && new int[2 * 21 * n] instanceof int[] AB && new int[12] instanceof int[] ms && (ms[0] = -1) < 0 | true
                && IntStream.range(0, (T >> 16) + 1).allMatch(c -> IntStream.range(c << 16, Math.min(T, (c + 1) << 16)).filter(s -> (s < ms[3] || (++ms[0] >= 0 && (ms[9] = PT[ms[0] >> 1]) >= 0 && (ms[10] = ms[9] / 21 - k + ms[9] % 21) >= 0
                        && (ms[1] = 0) == 0 && (ms[2] = 0) == 0 && (ms[3] = CS[ms[0] + 1]) > 0 && (ms[4] = fc[ms[10]]) > 0 && (ms[5] = fc[ms[9] / 21]) > 0 && (ms[6] = off[ms[10]]) >= 0
                        && (ms[7] = (ms[0] & 1) * n + off[ms[9] / 21]) >= 0 && (ms[8] = (ms[0] & 1) * N21 + ms[9] % 21) >= 0))
                        && (ms[2] < ms[5] && (ms[1] >= ms[4] || QV[ms[7] + ms[2]] <= xs[ms[6] + ms[1]]) ? (AB[ms[8] + 21 * QI[ms[7] + ms[2]]] = ms[1]) >= 0 && ++ms[2] > 0 : ++ms[1] > 0)).count() >= 0)
                && new int[n + 10100] instanceof int[] inb && new int[(n >> 6) + 10100] instanceof int[] mid && new int[(n >> 12) + 10100] instanceof int[] top && new long[2] instanceof long[] ans
                && (Integer) (2 * k + 1) instanceof Integer Q && new int[12] instanceof int[] mm && (mm[0] = -1) < 0 | true
                && IntStream.range(0, n).allMatch(j -> (ans[1] += Q + Math.min(fc[tf[j]], tp[j] | 63) - tp[j] + Math.min(fc[tf[j]] >> 6, (tp[j] >> 6) | 63) - (tp[j] >> 6) + (fc[tf[j]] >> 12) - (tp[j] >> 12)) > 0)
                && IntStream.range(0, (int) (ans[1] >> 16) + 1).allMatch(c -> (ans[0] += IntStream.range(c << 16, (int) Math.min(ans[1], (c + 1) << 16)).mapToLong(e -> (e < mm[2] || (++mm[0] >= 0 && (mm[3] = tf[mm[0]]) > 0 && (mm[4] = tp[mm[0]]) >= 0 && (mm[5] = Math.min(fc[mm[3]], mm[4] | 63) - mm[4]) >= 0 && (mm[6] = mm[5] + Math.min(fc[mm[3]] >> 6, (mm[4] >> 6) | 63) - (mm[4] >> 6)) >= 0 && (mm[7] = mm[6] + (fc[mm[3]] >> 12) - (mm[4] >> 12)) >= 0 && (mm[1] = e) >= 0 && (mm[2] = e + Q + mm[7]) > 0)) ? ((e - mm[1]) < Q ? (long) ((inb[off[(mm[3] - k + (e - mm[1]))] + (mm[3] - k + (e - mm[1])) + AB[(ti[mm[0]] + (e - mm[1])) + N21]] + mid[(off[(mm[3] - k + (e - mm[1]))] >> 6) + (mm[3] - k + (e - mm[1])) + (AB[(ti[mm[0]] + (e - mm[1])) + N21] >> 6)] + top[(off[(mm[3] - k + (e - mm[1]))] >> 12) + (mm[3] - k + (e - mm[1])) + (AB[(ti[mm[0]] + (e - mm[1])) + N21] >> 12)]) - (inb[off[(mm[3] - k + (e - mm[1]))] + (mm[3] - k + (e - mm[1])) + AB[(ti[mm[0]] + (e - mm[1]))]] + mid[(off[(mm[3] - k + (e - mm[1]))] >> 6) + (mm[3] - k + (e - mm[1])) + (AB[(ti[mm[0]] + (e - mm[1]))] >> 6)] + top[(off[(mm[3] - k + (e - mm[1]))] >> 12) + (mm[3] - k + (e - mm[1])) + (AB[(ti[mm[0]] + (e - mm[1]))] >> 12)])) : (e - mm[1] - Q) < mm[5] ? (long) (++inb[off[mm[3]] + mm[3] + mm[4] + 1 + (e - mm[1] - Q)] & 0) : (e - mm[1] - Q) < mm[6] ? (long) (++mid[(off[mm[3]] >> 6) + mm[3] + (mm[4] >> 6) + 1 + (e - mm[1] - Q) - mm[5]] & 0) : (long) (++top[(off[mm[3]] >> 12) + mm[3] + (mm[4] >> 12) + 1 + (e - mm[1] - Q) - mm[6]] & 0)) : 0L).sum()) >= 0)
                ? ans[0] : "");
    }
}
