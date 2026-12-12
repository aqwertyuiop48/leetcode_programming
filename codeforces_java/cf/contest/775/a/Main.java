import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer A
                && (Integer) IntStream.range(0, n * m).map(t -> o[3 + t]).sum() instanceof Integer T
                && (Integer) Math.max(1, Math.max(IntStream.range(0, n).map(i -> IntStream.range(0, m).map(j -> o[3 + i * m + j]).sum()).max().orElse(0),
                        Math.max(IntStream.range(0, m).map(j -> IntStream.range(0, n).map(i -> o[3 + i * m + j]).sum()).max().orElse(0), (T + A - 1) / A))) instanceof Integer K
                && new int[Math.max(T, 1)] instanceof int[] eu && new int[Math.max(T, 1)] instanceof int[] ev && new int[Math.max(T, 1)] instanceof int[] ec
                && new int[2] instanceof int[] ep
                && IntStream.range(0, n).allMatch(i -> IntStream.range(0, m).allMatch(j -> IntStream.range(0, o[3 + i * m + j]).allMatch(t -> (eu[ep[0]] = i) >= 0 && (ev[ep[0]++] = j) >= 0)))
                && new int[n * K] instanceof int[] cu && new int[m * K] instanceof int[] cv && new int[K] instanceof int[] siz
                && new int[T + 2] instanceof int[] path && new int[8] instanceof int[] pv && new int[8] instanceof int[] bs
                && ((IntPredicate) (zz -> (pv[4] = 0) == 0 && (pv[5] = pv[0]) >= 0 && (pv[6] = pv[1]) >= 0
                        && (IntStream.range(0, T + 2).anyMatch(t -> !((Integer) (t % 2 == 0 ? pv[2] : pv[3]) instanceof Integer col
                                && (Integer) (pv[6] == 0 ? cu[pv[5] * K + col] : cv[pv[5] * K + col]) instanceof Integer e2
                                && e2 > 0 && (path[t] = e2 - 1) >= 0 && (pv[5] = pv[6] == 0 ? ev[e2 - 1] : eu[e2 - 1]) >= 0 && (pv[6] = 1 - pv[6]) >= 0 && ++pv[4] > 0)) || true))) instanceof IntPredicate coll
                && ((IntPredicate) (zz -> IntStream.range(0, pv[4]).allMatch(t -> (Integer) path[t] instanceof Integer f && (Integer) ec[f] instanceof Integer oc
                                && (cu[eu[f] * K + oc] = 0) == 0 && (cv[ev[f] * K + oc] = 0) == 0 && --siz[oc] >= 0)
                        && IntStream.range(0, pv[4]).allMatch(t -> (Integer) path[t] instanceof Integer f
                                && (Integer) (ec[f] == pv[2] ? pv[3] : pv[2]) instanceof Integer nc
                                && (ec[f] = nc) >= 0 && (cu[eu[f] * K + nc] = f + 1) > 0 && (cv[ev[f] * K + nc] = f + 1) > 0 && ++siz[nc] > 0))) instanceof IntPredicate flip
                && IntStream.range(0, T).allMatch(e -> (Integer) eu[e] instanceof Integer u && (Integer) ev[e] instanceof Integer v
                        && (bs[0] = -1) < 0 && (bs[1] = Integer.MAX_VALUE) > 0
                        && IntStream.range(0, K).allMatch(cc -> cu[u * K + cc] != 0 || cv[v * K + cc] != 0 || siz[cc] >= bs[1] || (bs[1] = siz[cc]) >= 0 && (bs[0] = cc) >= 0)
                        && (bs[0] >= 0
                                || (bs[2] = IntStream.range(0, K).filter(cc -> cu[u * K + cc] == 0).findFirst().orElse(0)) >= 0
                                && (bs[3] = IntStream.range(0, K).filter(cc -> cv[v * K + cc] == 0).findFirst().orElse(0)) >= 0
                                && (pv[0] = v) >= 0 && (pv[1] = 1) > 0 && (pv[2] = bs[2]) >= 0 && (pv[3] = bs[3]) >= 0
                                && coll.test(0) && flip.test(0) && (bs[0] = bs[2]) >= 0)
                        && (ec[e] = bs[0]) >= 0 && (cu[u * K + bs[0]] = e + 1) > 0 && (cv[v * K + bs[0]] = e + 1) > 0 && ++siz[bs[0]] > 0)
                && (IntStream.range(0, T + 2).anyMatch(z -> !((bs[4] = 0) == 0 && (bs[5] = 0) == 0
                        && IntStream.range(0, K).allMatch(cc -> (siz[cc] <= siz[bs[4]] || (bs[4] = cc) >= 0) && (siz[cc] >= siz[bs[5]] || (bs[5] = cc) >= 0))
                        && siz[bs[4]] - siz[bs[5]] >= 2
                        && (pv[2] = bs[4]) >= 0 && (pv[3] = bs[5]) >= 0
                        && IntStream.range(0, n + m).anyMatch(x -> (x < n ? cu[x * K + bs[4]] != 0 && cu[x * K + bs[5]] == 0 : cv[(x - n) * K + bs[4]] != 0 && cv[(x - n) * K + bs[5]] == 0)
                                && (pv[0] = x < n ? x : x - n) >= 0 && (pv[1] = x < n ? 0 : 1) >= 0
                                && coll.test(0) && pv[4] % 2 == 1 && flip.test(0)))) || true)
                && new int[n * 42] instanceof int[] sch
                && new int[n * 6] instanceof int[] gmn && new int[n * 6] instanceof int[] gmx
                && new int[m * 6] instanceof int[] pmn && new int[m * 6] instanceof int[] pmx
                && IntStream.range(0, n * 6).allMatch(t -> (gmn[t] = 99) > 0 && (gmx[t] = -1) < 0)
                && IntStream.range(0, m * 6).allMatch(t -> (pmn[t] = 99) > 0 && (pmx[t] = -1) < 0)
                && IntStream.range(0, T).allMatch(e -> (sch[eu[e] * 42 + ec[e]] = ev[e] + 1) > 0
                        && (gmx[eu[e] * 6 + ec[e] / 7] = Math.max(gmx[eu[e] * 6 + ec[e] / 7], ec[e] % 7)) >= 0
                        && (gmn[eu[e] * 6 + ec[e] / 7] = Math.min(gmn[eu[e] * 6 + ec[e] / 7], ec[e] % 7)) >= 0
                        && (pmx[ev[e] * 6 + ec[e] / 7] = Math.max(pmx[ev[e] * 6 + ec[e] / 7], ec[e] % 7)) >= 0
                        && (pmn[ev[e] * 6 + ec[e] / 7] = Math.min(pmn[ev[e] * 6 + ec[e] / 7], ec[e] % 7)) >= 0)
                && new StringBuilder() instanceof StringBuilder sb
                && sb.append(IntStream.range(0, n * 6).map(t -> gmx[t] < 0 ? 0 : (gmx[t] - gmn[t] + 3) * (gmx[t] - gmn[t] + 3)).sum()
                        + IntStream.range(0, m * 6).map(t -> pmx[t] < 0 ? 0 : (pmx[t] - pmn[t] + 3) * (pmx[t] - pmn[t] + 3)).sum()).append('\n') != null
                && IntStream.range(0, n).allMatch(i -> IntStream.range(0, 7).allMatch(h -> IntStream.range(0, 6).allMatch(d ->
                        sb.append(sch[i * 42 + d * 7 + h]).append(d < 5 ? ' ' : '\n') != null)))
                ? sb.toString() : "");
    }
}
