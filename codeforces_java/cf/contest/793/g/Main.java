import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q
                && (Integer) (4 * q + 8) instanceof Integer RM
                && new int[RM] instanceof int[] rx1 && new int[RM] instanceof int[] rx2 && new int[RM] instanceof int[] ry1 && new int[RM] instanceof int[] ry2
                && new int[16] instanceof int[] s
                && new TreeMap<Integer, int[]>() instanceof TreeMap<Integer, int[]> tm && tm.put(1, new int[]{n, 1}) == null
                && LongStream.range(0, 2 * q).map(e -> e < q ? ((long) o[2 + 4 * (int) e] << 17 | 1L << 16 | e) : ((long) (o[4 + 4 * ((int) e - q)] + 1) << 17 | (e - q))).sorted().toArray() instanceof long[] evs
                && Arrays.stream(evs).allMatch(k -> (Integer) (int) (k >> 17) instanceof Integer x && (Integer) (int) (k & 0xFFFF) instanceof Integer r
                        && (x > n || (((k >> 16) & 1) == 1
                                ? tm.floorEntry(o[3 + 4 * r]) instanceof Map.Entry<Integer, int[]> en && (Integer) en.getKey() instanceof Integer lo && en.getValue() instanceof int[] vv
                                        && tm.remove(lo) != null
                                        && (vv[1] > x - 1 || (rx1[s[5]] = vv[1]) > 0 && (rx2[s[5]] = x - 1) > 0 && (ry1[s[5]] = lo) > 0 && (ry2[s[5]++] = vv[0]) > 0)
                                        && (lo > o[3 + 4 * r] - 1 || tm.put(lo, new int[]{o[3 + 4 * r] - 1, x}) == null)
                                        && (o[5 + 4 * r] + 1 > vv[0] || tm.put(o[5 + 4 * r] + 1, new int[]{vv[0], x}) == null)
                                : (s[10] = o[3 + 4 * r]) > 0 && (s[11] = o[5 + 4 * r]) > 0
                                        && (tm.lowerEntry(o[3 + 4 * r]) instanceof Map.Entry<Integer, int[]> ea && ea.getValue()[0] == o[3 + 4 * r] - 1
                                                ? (ea.getValue()[1] > x - 1 || (rx1[s[5]] = ea.getValue()[1]) > 0 && (rx2[s[5]] = x - 1) > 0 && (ry1[s[5]] = ea.getKey()) > 0 && (ry2[s[5]++] = ea.getValue()[0]) > 0)
                                                        && (s[10] = ea.getKey()) > 0 && tm.remove(ea.getKey()) != null
                                                : true)
                                        && (tm.get(o[5 + 4 * r] + 1) instanceof int[] eb
                                                ? (eb[1] > x - 1 || (rx1[s[5]] = eb[1]) > 0 && (rx2[s[5]] = x - 1) > 0 && (ry1[s[5]] = o[5 + 4 * r] + 1) > 0 && (ry2[s[5]++] = eb[0]) > 0)
                                                        && (s[11] = eb[0]) > 0 && tm.remove(o[5 + 4 * r] + 1) != null
                                                : true)
                                        && tm.put(s[10], new int[]{s[11], x}) == null)))
                && tm.entrySet().stream().allMatch(en -> (rx1[s[5]] = en.getValue()[1]) > 0 && (rx2[s[5]] = n) > 0 && (ry1[s[5]] = en.getKey()) > 0 && (ry2[s[5]++] = en.getValue()[0]) > 0)
                && (Integer) s[5] instanceof Integer R
                && (Integer) (Integer.highestOneBit(n) * 2) instanceof Integer SZ
                && (Integer) (2 + 4 * SZ + R) instanceof Integer NV
                && new int[NV + 2] instanceof int[] cst && new int[NV + 2] instanceof int[] cpo && new int[8] instanceof int[] ec
                && new int[1][] instanceof int[][] CT && new int[1][] instanceof int[][] CC && new int[1][] instanceof int[][] CR
                && ((IntPredicate) (zz -> ec[4] == 0 ? ++cst[ec[1] + 1] > 0 && ++cst[ec[2] + 1] > 0
                        : (ec[5] = cpo[ec[1]]++) >= 0 && (ec[6] = cpo[ec[2]]++) >= 0
                                && (CT[0][ec[5]] = ec[2]) >= 0 && (CC[0][ec[5]] = ec[3]) > 0 && (CR[0][ec[5]] = ec[6]) >= 0
                                && (CT[0][ec[6]] = ec[1]) >= 0 && (CC[0][ec[6]] = 0) == 0 && (CR[0][ec[6]] = ec[5]) >= 0)) instanceof IntPredicate ae
                && new int[8] instanceof int[] rg
                && ((IntPredicate) (zz -> IntStream.rangeClosed(1, n).allMatch(x -> (ec[1] = 0) == 0 && (ec[2] = 2 + SZ + x) > 0 && (ec[3] = 1) > 0 && ae.test(0))
                        && IntStream.range(2, 2 * SZ).allMatch(i -> (ec[1] = 2 + i) > 0 && (ec[2] = 2 + i / 2) > 0 && (ec[3] = 1 << 29) > 0 && ae.test(0)
                                && (ec[1] = 2 + 2 * SZ + i / 2) > 0 && (ec[2] = 2 + 2 * SZ + i) > 0 && ae.test(0))
                        && IntStream.rangeClosed(1, n).allMatch(y -> (ec[1] = 2 + 2 * SZ + SZ + y) > 0 && (ec[2] = 1) > 0 && (ec[3] = 1) > 0 && ae.test(0))
                        && IntStream.range(0, R).allMatch(r -> (ec[3] = 1 << 29) > 0
                                && (rg[0] = rx1[r] + SZ) > 0 && (rg[1] = rx2[r] + SZ + 1) > 0
                                && IntStream.range(0, 16).allMatch(j -> rg[0] >= rg[1]
                                        || ((rg[0] & 1) == 0 || (ec[1] = 2 + rg[0]++) > 0 && (ec[2] = 2 + 4 * SZ + r) > 0 && ae.test(0))
                                        && ((rg[1] & 1) == 0 || (ec[1] = 2 + --rg[1]) > 0 && (ec[2] = 2 + 4 * SZ + r) > 0 && ae.test(0))
                                        && (rg[0] >>= 1) >= 0 && (rg[1] >>= 1) >= 0)
                                && (rg[0] = ry1[r] + SZ) > 0 && (rg[1] = ry2[r] + SZ + 1) > 0
                                && IntStream.range(0, 16).allMatch(j -> rg[0] >= rg[1]
                                        || ((rg[0] & 1) == 0 || (ec[1] = 2 + 4 * SZ + r) > 0 && (ec[2] = 2 + 2 * SZ + rg[0]++) > 0 && ae.test(0))
                                        && ((rg[1] & 1) == 0 || (ec[1] = 2 + 4 * SZ + r) > 0 && (ec[2] = 2 + 2 * SZ + --rg[1]) > 0 && ae.test(0))
                                        && (rg[0] >>= 1) >= 0 && (rg[1] >>= 1) >= 0)))) instanceof IntPredicate gen
                && (ec[4] = 0) == 0 && gen.test(0)
                && IntStream.range(0, NV).allMatch(v -> (cst[v + 1] += cst[v]) >= 0)
                && IntStream.rangeClosed(0, NV).allMatch(v -> (cpo[v] = cst[v]) >= 0)
                && (Integer) cst[NV] instanceof Integer EE
                && (CT[0] = new int[EE + 1]) != null && (CC[0] = new int[EE + 1]) != null && (CR[0] = new int[EE + 1]) != null
                && (ec[4] = 1) > 0 && gen.test(0)
                && CT[0] instanceof int[] cto && CC[0] instanceof int[] ccp && CR[0] instanceof int[] crv
                && new int[NV] instanceof int[] lv && new int[NV] instanceof int[] itr && new int[NV] instanceof int[] qq && new int[NV + 2] instanceof int[] pth && new int[16] instanceof int[] fl
                && ((IntPredicate) (zz -> IntStream.range(0, NV).allMatch(v -> (lv[v] = -1) < 0)
                        && (lv[0] = 0) == 0 && (qq[0] = 0) == 0 && (fl[0] = 0) == 0 && (fl[1] = 1) > 0 && (fl[3] = 0) == 0 && (fl[2] = -1) < 0
                        && (IntStream.range(0, 2 * EE + 2 * NV).anyMatch(z -> !(lv[1] < 0
                                && (fl[2] < 0 || fl[3] >= cst[fl[2] + 1]
                                        ? fl[0] < fl[1] && (fl[2] = qq[fl[0]++]) >= 0 && (fl[3] = cst[fl[2]]) >= 0
                                        : (ccp[fl[3]] <= 0 || lv[cto[fl[3]]] != -1
                                                || (lv[cto[fl[3]]] = lv[fl[2]] + 1) > 0 && (qq[fl[1]++] = cto[fl[3]]) >= 0)
                                                && ++fl[3] > 0))) || true))) instanceof IntPredicate bfs
                && ((IntPredicate) (zz -> IntStream.range(0, NV).allMatch(v -> (itr[v] = cst[v]) >= 0)
                        && (fl[4] = 0) == 0 && (fl[5] = 0) == 0
                        && (IntStream.range(0, 8 * EE + 8 * NV).anyMatch(z -> !(fl[4] == 1
                                ? (fl[7] = 1 << 29) > 0
                                        && IntStream.range(0, fl[5]).allMatch(t -> (fl[7] = Math.min(fl[7], ccp[pth[t]])) > 0)
                                        && (fl[8] = -1) < 0
                                        && IntStream.range(0, fl[5]).allMatch(t -> (ccp[pth[t]] -= fl[7]) >= 0 && (ccp[crv[pth[t]]] += fl[7]) > 0
                                                && (fl[8] >= 0 || ccp[pth[t]] > 0 || (fl[8] = t) >= 0))
                                        && (fl[6] += fl[7]) > 0 && (fl[5] = fl[8]) >= 0 && (fl[4] = cto[crv[pth[fl[8]]]]) >= 0
                                : (fl[9] = itr[fl[4]]) >= 0
                                        && (fl[9] >= cst[fl[4] + 1]
                                                ? (lv[fl[4]] = -1) < 0 && fl[5] > 0 && (fl[5] -= 1) >= 0 && (fl[4] = cto[crv[pth[fl[5]]]]) >= 0
                                                : ccp[fl[9]] > 0 && lv[cto[fl[9]]] == lv[fl[4]] + 1
                                                        ? (pth[fl[5]++] = fl[9]) >= 0 && (fl[4] = cto[fl[9]]) > 0
                                                        : ++itr[fl[4]] > 0))) || true))) instanceof IntPredicate dfs
                && (IntStream.range(0, NV + 2).anyMatch(ph -> !(bfs.test(0) && lv[1] >= 0 && dfs.test(0))) || true)
                ? fl[6] + "\n" : "");
    }
}
