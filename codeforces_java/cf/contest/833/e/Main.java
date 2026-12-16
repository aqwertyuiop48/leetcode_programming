import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer C
                && new int[n + 2] instanceof int[] c && IntStream.rangeClosed(1, n).allMatch(i -> (c[i] = o[4 + 3 * (i - 1)]) >= 0)
                && new long[2 * n + 1] instanceof long[] ev
                && IntStream.rangeClosed(1, n).allMatch(i -> (ev[2 * i - 2] = (long) o[2 + 3 * (i - 1)] << 20 | (long) i << 1) >= 0 && (ev[2 * i - 1] = (long) o[3 + 3 * (i - 1)] << 20 | (long) i << 1 | 1) >= 0)
                && LongStream.of(Arrays.copyOf(ev, 2 * n)).sorted().toArray() instanceof long[] E
                && new long[12] instanceof long[] S && new long[2 * n + 2] instanceof long[] pk
                && IntStream.range(0, 2 * n).allMatch(e -> (S[0] == 2 && (E[e] >> 20) > S[3]
                        ? (S[4] = Math.round(Math.sqrt(2.0 * S[2] - S[1] * S[1]))) >= 0 && (pk[(int) S[5]++] = (S[1] - S[4]) / 2 << 20 | (S[1] + S[4]) / 2) > 0
                        : true) && (S[3] = E[e] >> 20) >= 0 && (S[0] += (1 - 2 * (E[e] & 1))) >= 0 && (S[1] += (1 - 2 * (E[e] & 1)) * (E[e] >> 1 & 524287)) >= 0 && (S[2] += (1 - 2 * (E[e] & 1)) * (E[e] >> 1 & 524287) * (E[e] >> 1 & 524287)) >= 0)
                && LongStream.of(Arrays.copyOf(pk, (int) S[5])).sorted().toArray() instanceof long[] sp
                && new long[sp.length + 1] instanceof long[] uk && (S[6] = 0) == 0
                && IntStream.range(0, sp.length).allMatch(i -> i == 0 || sp[i] != sp[i - 1] ? (uk[(int) S[6]++] = sp[i]) >= 0 : true)
                && (Integer) (int) S[6] instanceof Integer nu
                && new int[n + 3] instanceof int[] pst
                && IntStream.range(0, nu).allMatch(p -> ++pst[(int) (uk[p] >> 20) + 1] > 0 && ++pst[(int) (uk[p] & 1048575) + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (pst[v + 1] += pst[v]) >= 0)
                && new int[n + 3] instanceof int[] ppt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (ppt[v] = pst[v]) >= 0)
                && new int[2 * nu + 1] instanceof int[] pto && new int[2 * nu + 1] instanceof int[] ppid
                && IntStream.range(0, nu).allMatch(p -> (pto[ppt[(int) (uk[p] >> 20)]] = (int) (uk[p] & 1048575)) >= 0 && (ppid[ppt[(int) (uk[p] >> 20)]++] = p) >= 0
                        && (pto[ppt[(int) (uk[p] & 1048575)]] = (int) (uk[p] >> 20)) >= 0 && (ppid[ppt[(int) (uk[p] & 1048575)]++] = p) >= 0)
                && LongStream.rangeClosed(1, n).map(i -> (long) c[(int) i] << 20 | i).sorted().toArray() instanceof long[] ck
                && new int[n + 2] instanceof int[] pos && new int[n + 2] instanceof int[] sc
                && IntStream.range(0, n).allMatch(p -> (pos[(int) (ck[p] & 1048575)] = p) >= 0 && (sc[p] = (int) (ck[p] >> 20)) >= 0)
                && new int[n + 2] instanceof int[] cb && new int[2] instanceof int[] bl
                && IntStream.rangeClosed(1, n).allMatch(i -> c[i] > C ? (cb[i] = -1) < 0 || true
                        : (bl[0] = 0) == 0 && (bl[1] = n) > 0 && IntStream.range(0, 20).allMatch(z -> bl[0] >= bl[1] || (sc[(bl[0] + bl[1]) >> 1] <= C - c[i] ? (bl[0] = ((bl[0] + bl[1]) >> 1) + 1) > 0 : (bl[1] = (bl[0] + bl[1]) >> 1) >= 0)) && (cb[i] = bl[0]) >= 0)
                && new long[2 * n + 4] instanceof long[] tr && new long[4] instanceof long[] V
                && ((LongBinaryOperator) ((l, r) -> ((V[0] = l + n) + (V[1] = r + n) + (V[2] = 0)) >= 0
                        && IntStream.range(0, 20).anyMatch(z -> !(V[0] < V[1] && ((V[0] & 1) == 1 ? (V[2] = Math.max(V[2], tr[(int) V[0]++])) >= 0 : true) && ((V[1] & 1) == 1 ? (V[2] = Math.max(V[2], tr[(int) --V[1]])) >= 0 : true) && (V[0] >>= 1) >= 0 && (V[1] >>= 1) >= 0)) || true ? V[2] : 0)) instanceof LongBinaryOperator qm
                && ((LongBinaryOperator) ((p, v) -> (V[0] = p + n) >= 0
                        && IntStream.range(0, 21).allMatch(z -> V[0] < 1 || ((tr[(int) V[0]] = Math.max(tr[(int) V[0]], v)) >= 0 && (V[0] >>= 1) >= 0)) ? 0 : 0)) instanceof LongBinaryOperator upd
                && new long[n + 2] instanceof long[] single && new long[n + 2] instanceof long[] opt2 && new long[nu + 1] instanceof long[] pv
                && new long[4 * n + 10] instanceof long[] bt && new long[4 * n + 10] instanceof long[] bf
                && new long[12] instanceof long[] T && (T[6] = 1) > 0
                && ((LongBinaryOperator) ((t, f) -> (bt[(int) T[6]] = t) >= 0 && (bf[(int) T[6]++] = f) >= 0 ? 0 : 0)) instanceof LongBinaryOperator addPt
                && ((IntPredicate) (zz -> (T[5] - T[7] < T[9] ? (T[5] - T[7] > 0 ? addPt.applyAsLong(T[8] + T[5] - T[7], T[4] + T[5]) >= 0 : true) && (T[5] = T[7] + T[9]) >= 0 : true))) instanceof IntPredicate upg
                && IntStream.range(0, 2 * n).allMatch(e -> (Integer) (int) ((E[e] >> 1 & 524287)) instanceof Integer id
                        && ((E[e] >> 20) > T[3]
                                ? (T[9] = (E[e] >> 20) - T[3]) > 0 && (T[8] = T[3]) >= 0
                                        && (T[0] == 0 ? (T[4] += T[9]) >= 0
                                        : T[0] == 1 ? (cb[(int) T[1]] < 0 ? true
                                                : (T[7] = single[(int) T[1]] + Math.max(opt2[(int) T[1]], Math.max(qm.applyAsLong(0, Math.min(pos[(int) T[1]], cb[(int) T[1]])), qm.applyAsLong(pos[(int) T[1]] + 1, cb[(int) T[1]])))) >= 0 && upg.test(0))
                                                && (single[(int) T[1]] += T[9]) > 0 && upd.applyAsLong(pos[(int) T[1]], single[(int) T[1]]) == 0
                                        : T[0] == 2 ? (T[10] = Math.round(Math.sqrt(2.0 * T[2] - T[1] * T[1]))) >= 0 && (T[11] = Arrays.binarySearch(uk, 0, nu, (T[1] - T[10]) / 2 << 20 | (T[1] + T[10]) / 2)) >= 0
                                                && ((long) c[(int) ((T[1] - T[10]) / 2)] + c[(int) ((T[1] + T[10]) / 2)] > C ? true
                                                : (T[7] = single[(int) ((T[1] - T[10]) / 2)] + single[(int) ((T[1] + T[10]) / 2)] + pv[(int) T[11]]) >= 0 && upg.test(0) && (pv[(int) T[11]] += T[9]) > 0)
                                        : true)
                                        && addPt.applyAsLong(E[e] >> 20, T[4] + T[5]) == 0
                                : true)
                        && (T[3] = E[e] >> 20) >= 0 && (T[0] += (1 - 2 * (E[e] & 1))) >= 0 && (T[1] += (1 - 2 * (E[e] & 1)) * id) >= 0 && (T[2] += (1 - 2 * (E[e] & 1)) * id * id) >= 0
                        && ((E[e] & 1) == 0 || IntStream.range(pst[id], pst[id + 1]).allMatch(t -> (long) c[id] + c[pto[t]] > C || (opt2[pto[t]] = Math.max(opt2[pto[t]], single[id] + pv[ppid[t]])) >= 0)))
                && new StringBuilder() instanceof StringBuilder sb && (Integer) (3 + 3 * n) instanceof Integer KB
                && IntStream.range(0, o[2 + 3 * n]).allMatch(j -> (Integer) o[KB + j] instanceof Integer k && (bl[0] = 0) == 0 && (bl[1] = (int) T[6]) > 0
                        && IntStream.range(0, 21).allMatch(z -> bl[0] >= bl[1] || (bf[(bl[0] + bl[1]) >> 1] >= k ? (bl[1] = (bl[0] + bl[1]) >> 1) >= 0 : (bl[0] = ((bl[0] + bl[1]) >> 1) + 1) > 0))
                        && sb.append(bt[Math.min(bl[0], (int) T[6]) - 1] + k - bf[Math.min(bl[0], (int) T[6]) - 1]).append('\n') != null)
                ? sb : "");
    }
}
