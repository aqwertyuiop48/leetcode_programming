import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0

                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) o[2] instanceof Integer s && (Integer) o[3] instanceof Integer t
                && (Integer) (n + 2) instanceof Integer NV && (Integer) (2 * (2 * m + n + 10)) instanceof Integer ME && (Integer) (1 << 28) instanceof Integer INF
                && new int[ME] instanceof int[] efr && new int[ME] instanceof int[] eto && new int[ME] instanceof int[] ecp && new int[8] instanceof int[] ec
                && ((IntPredicate) (zz -> (efr[ec[0]] = ec[1]) >= 0 && (eto[ec[0]] = ec[2]) >= 0 && (ecp[ec[0]++] = ec[3]) >= 0
                        && (efr[ec[0]] = ec[2]) >= 0 && (eto[ec[0]] = ec[1]) >= 0 && (ecp[ec[0]++] = 0) == 0)) instanceof IntPredicate ae
                && new int[NV + 2] instanceof int[] cst && new int[NV + 2] instanceof int[] cpo
                && new int[ME + 1] instanceof int[] cto && new int[ME + 1] instanceof int[] ccp && new int[ME + 1] instanceof int[] crv && new int[ME + 1] instanceof int[] mp
                && new int[NV] instanceof int[] lv && new int[NV] instanceof int[] itr && new int[NV] instanceof int[] qq && new int[NV + 2] instanceof int[] pth && new int[16] instanceof int[] fl
                && ((IntPredicate) (zz -> IntStream.range(0, NV + 2).allMatch(v -> (cst[v] = 0) == 0)
                        && IntStream.range(0, ec[0]).allMatch(e -> ++cst[efr[e] + 1] > 0)
                        && IntStream.range(0, NV).allMatch(v -> (cst[v + 1] += cst[v]) >= 0)
                        && IntStream.rangeClosed(0, NV).allMatch(v -> (cpo[v] = cst[v]) >= 0)
                        && IntStream.range(0, ec[0]).allMatch(e -> (mp[e] = cpo[efr[e]]++) >= 0 && (cto[mp[e]] = eto[e]) >= 0 && (ccp[mp[e]] = ecp[e]) >= 0)
                        && IntStream.range(0, ec[0]).allMatch(e -> (crv[mp[e]] = mp[e ^ 1]) >= 0))) instanceof IntPredicate build
                && ((IntPredicate) (zz -> IntStream.range(0, NV).allMatch(v -> (lv[v] = -1) < 0)
                        && (lv[0] = 0) == 0 && (qq[0] = 0) == 0 && (fl[0] = 0) == 0 && (fl[1] = 1) > 0 && (fl[3] = 0) == 0 && (fl[2] = -1) < 0
                        && (IntStream.range(0, 2 * ME).anyMatch(z -> !(lv[1] < 0
                                && (fl[2] < 0 || fl[3] >= cst[fl[2] + 1]
                                        ? fl[0] < fl[1] && (fl[2] = qq[fl[0]++]) >= 0 && (fl[3] = cst[fl[2]]) >= 0
                                        : (ccp[fl[3]] <= 0 || lv[cto[fl[3]]] != -1
                                                || (lv[cto[fl[3]]] = lv[fl[2]] + 1) > 0 && (qq[fl[1]++] = cto[fl[3]]) >= 0)
                                                && ++fl[3] > 0))) || true))) instanceof IntPredicate bfs
                && ((IntPredicate) (zz -> IntStream.range(0, NV).allMatch(v -> (itr[v] = cst[v]) >= 0)
                        && (fl[4] = 0) == 0 && (fl[5] = 0) == 0
                        && (IntStream.range(0, 8 * ME).anyMatch(z -> !(fl[4] == 1
                                ? (fl[7] = 1000000000) > 0
                                        && IntStream.range(0, fl[5]).allMatch(tt -> (fl[7] = Math.min(fl[7], ccp[pth[tt]])) > 0)
                                        && (fl[8] = -1) < 0
                                        && IntStream.range(0, fl[5]).allMatch(tt -> (ccp[pth[tt]] -= fl[7]) >= 0 && (ccp[crv[pth[tt]]] += fl[7]) > 0
                                                && (fl[8] >= 0 || ccp[pth[tt]] > 0 || (fl[8] = tt) >= 0))
                                        && (fl[6] += fl[7]) > 0 && (fl[5] = fl[8]) >= 0 && (fl[4] = cto[crv[pth[fl[8]]]]) >= 0
                                : (fl[9] = itr[fl[4]]) >= 0
                                        && (fl[9] >= cst[fl[4] + 1]
                                                ? (lv[fl[4]] = -1) < 0 && fl[5] > 0 && (fl[5] -= 1) >= 0 && (fl[4] = cto[crv[pth[fl[5]]]]) >= 0
                                                : ccp[fl[9]] > 0 && lv[cto[fl[9]]] == lv[fl[4]] + 1
                                                        ? (pth[fl[5]++] = fl[9]) >= 0 && (fl[4] = cto[fl[9]]) > 0
                                                        : ++itr[fl[4]] > 0))) || true))) instanceof IntPredicate dfs
                && ((IntPredicate) (zz -> (fl[6] = 0) == 0 && build.test(0) && IntStream.range(0, NV + 2).anyMatch(ph -> !(bfs.test(0) && lv[1] >= 0 && dfs.test(0))))) instanceof IntPredicate engine
                && (ec[1] = 0) == 0 && (ec[2] = s + 1) > 0 && (ec[3] = INF) > 0 && ae.test(0)
                && (ec[1] = t + 1) > 0 && (ec[2] = 1) > 0 && (ec[3] = INF) > 0 && ae.test(0)
                && IntStream.range(0, m).allMatch(i -> (ec[1] = o[4 + 3 * i] + 1) > 0 && (ec[2] = o[5 + 3 * i] + 1) > 0 && (ec[3] = o[6 + 3 * i] == 1 ? 1 : INF) > 0 && ae.test(0)
                        && (o[6 + 3 * i] == 0 || (ec[1] = o[5 + 3 * i] + 1) > 0 && (ec[2] = o[4 + 3 * i] + 1) > 0 && (ec[3] = INF) > 0 && ae.test(0)))
                && engine.test(0) && (fl[10] = fl[6]) >= 0 && new int[NV] instanceof int[] sd && IntStream.range(0, NV).allMatch(v -> (sd[v] = lv[v] >= 0 ? 1 : 0) >= 0)
                && (ec[0] = 0) == 0 && new int[NV] instanceof int[] ex && new int[m] instanceof int[] eid
                && IntStream.range(0, m).allMatch(i -> o[6 + 3 * i] == 0 || (eid[i] = ec[0]) >= 0 && (ec[1] = o[4 + 3 * i] + 1) > 0 && (ec[2] = o[5 + 3 * i] + 1) > 0 && (ec[3] = INF) > 0 && ae.test(0)
                        && ++ex[o[5 + 3 * i] + 1] > -99 && --ex[o[4 + 3 * i] + 1] < 99)
                && (ec[1] = t + 1) > 0 && (ec[2] = s + 1) > 0 && (ec[3] = INF) > 0 && ae.test(0)
                && IntStream.range(2, NV).allMatch(v -> ex[v] == 0 || (ex[v] > 0 ? (ec[1] = 0) == 0 && (ec[2] = v) > 0 && (ec[3] = ex[v]) > 0 : (ec[1] = v) > 0 && (ec[2] = 1) > 0 && (ec[3] = -ex[v]) > 0) && ae.test(0))
                && engine.test(0)
                ? fl[10] + "\n" + IntStream.range(0, m).mapToObj(i -> o[6 + 3 * i] == 0 ? "0 1"
                        : (Integer) (1 + ccp[crv[mp[eid[i]]]]) instanceof Integer f ? f + " " + (sd[o[4 + 3 * i] + 1] == 1 && sd[o[5 + 3 * i] + 1] == 0 ? f : f + 1) : "").collect(Collectors.joining("\n")) : "");
    }
}
