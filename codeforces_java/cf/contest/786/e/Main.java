import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && (Integer) (2 + 2 * (n - 1)) instanceof Integer QB
                && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(i -> ++st[o[2 + 2 * i] + 1] > 0 && ++st[o[3 + 2 * i] + 1] > 0)
                && IntStream.range(1, n + 1).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] adj && new int[2 * n] instanceof int[] aei
                && IntStream.range(0, n - 1).allMatch(i -> (adj[pt[o[2 + 2 * i]]] = o[3 + 2 * i]) > 0 && (aei[pt[o[2 + 2 * i]]++] = i + 1) > 0
                        && (adj[pt[o[3 + 2 * i]]] = o[2 + 2 * i]) > 0 && (aei[pt[o[3 + 2 * i]]++] = i + 1) > 0)
                && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] pe && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] od && new int[2] instanceof int[] qc
                && (od[0] = 1) > 0 && (qc[0] = 1) > 0
                && IntStream.range(0, n).allMatch(t -> (Integer) od[t] instanceof Integer u
                        && IntStream.range(st[u], st[u + 1]).allMatch(e -> adj[e] == par[u]
                                || (par[adj[e]] = u) > 0 && (pe[adj[e]] = aei[e]) > 0 && (dep[adj[e]] = dep[u] + 1) > 0 && (od[qc[0]++] = adj[e]) > 0))
                && (Integer) Math.max(1, 32 - Integer.numberOfLeadingZeros(IntStream.rangeClosed(1, n).map(v -> dep[v]).max().getAsInt())) instanceof Integer LG
                && new int[LG * (n + 1)] instanceof int[] up
                && IntStream.rangeClosed(1, n).allMatch(v -> (up[v] = par[v]) >= 0)
                && IntStream.range(1, LG).allMatch(k -> IntStream.rangeClosed(1, n).allMatch(v -> (up[k * (n + 1) + v] = up[(k - 1) * (n + 1) + up[(k - 1) * (n + 1) + v]]) >= 0))
                && (Integer) (2 + m) instanceof Integer NB
                && (Integer) (NB + LG * (n + 1)) instanceof Integer NV
                && (Integer) (2 * (m + n + 2 * LG * (n + 1) + 2 * LG * m) + 16) instanceof Integer ME
                && new int[ME] instanceof int[] efr && new int[ME] instanceof int[] eto && new int[ME] instanceof int[] ecp && new int[8] instanceof int[] ec
                && ((IntPredicate) (zz -> (efr[ec[0]] = ec[1]) >= 0 && (eto[ec[0]] = ec[2]) >= 0 && (ecp[ec[0]++] = ec[3]) > 0
                        && (efr[ec[0]] = ec[2]) >= 0 && (eto[ec[0]] = ec[1]) >= 0 && (ecp[ec[0]++] = 0) == 0)) instanceof IntPredicate ae
                && IntStream.range(0, m).allMatch(i -> (ec[1] = 0) == 0 && (ec[2] = 2 + i) > 0 && (ec[3] = 1) > 0 && ae.test(0))
                && IntStream.rangeClosed(2, n).allMatch(v -> (ec[1] = NB + v) > 0 && (ec[2] = 1) > 0 && (ec[3] = 1) > 0 && ae.test(0))
                && IntStream.range(1, LG).allMatch(k -> IntStream.rangeClosed(1, n).allMatch(v -> dep[v] < (1 << k)
                        || (ec[1] = NB + k * (n + 1) + v) > 0 && (ec[2] = NB + (k - 1) * (n + 1) + v) > 0 && (ec[3] = 1000000) > 0 && ae.test(0)
                                && (ec[1] = NB + k * (n + 1) + v) > 0 && (ec[2] = NB + (k - 1) * (n + 1) + up[(k - 1) * (n + 1) + v]) > 0 && (ec[3] = 1000000) > 0 && ae.test(0)))
                && new int[12] instanceof int[] w
                && ((IntPredicate) (zz -> (dep[w[0]] >= dep[w[1]] || (w[3] = w[0]) > 0 && (w[0] = w[1]) > 0 && (w[1] = w[3]) > 0)
                        && (w[4] = dep[w[0]] - dep[w[1]]) >= 0
                        && IntStream.range(0, LG).allMatch(k -> (w[4] >> k & 1) == 0 || (w[0] = up[k * (n + 1) + w[0]]) > 0)
                        && (w[0] == w[1] ? (w[2] = w[0]) > 0
                                : IntStream.range(0, LG).allMatch(k -> (up[(LG - 1 - k) * (n + 1) + w[0]] == up[(LG - 1 - k) * (n + 1) + w[1]]
                                        || (w[0] = up[(LG - 1 - k) * (n + 1) + w[0]]) > 0 && (w[1] = up[(LG - 1 - k) * (n + 1) + w[1]]) > 0))
                                        && (w[2] = par[w[0]]) > 0))) instanceof IntPredicate lca
                && ((IntPredicate) (zz -> IntStream.range(0, LG).allMatch(k -> (w[6] >> k & 1) == 0
                        || (ec[1] = w[7]) > 0 && (ec[2] = NB + k * (n + 1) + w[5]) > 0 && (ec[3] = 1000000) > 0 && ae.test(0) && (w[5] = up[k * (n + 1) + w[5]]) > 0))) instanceof IntPredicate addp
                && IntStream.range(0, m).allMatch(i -> (w[0] = o[QB + 2 * i]) > 0 && (w[1] = o[QB + 1 + 2 * i]) > 0 && lca.test(0)
                        && (w[7] = 2 + i) > 0
                        && (w[5] = o[QB + 2 * i]) > 0 && (w[6] = dep[w[5]] - dep[w[2]]) >= 0 && addp.test(0)
                        && (w[5] = o[QB + 1 + 2 * i]) > 0 && (w[6] = dep[w[5]] - dep[w[2]]) >= 0 && addp.test(0))
                && new int[NV + 2] instanceof int[] cst && new int[NV + 2] instanceof int[] cpo
                && IntStream.range(0, ec[0]).allMatch(e -> ++cst[efr[e] + 1] > 0)
                && IntStream.range(0, NV).allMatch(v -> (cst[v + 1] += cst[v]) >= 0)
                && IntStream.rangeClosed(0, NV).allMatch(v -> (cpo[v] = cst[v]) >= 0)
                && new int[ec[0] + 1] instanceof int[] cto && new int[ec[0] + 1] instanceof int[] ccp && new int[ec[0] + 1] instanceof int[] crv && new int[ec[0] + 1] instanceof int[] mp
                && IntStream.range(0, ec[0]).allMatch(e -> (mp[e] = cpo[efr[e]]++) >= 0 && (cto[mp[e]] = eto[e]) >= 0 && (ccp[mp[e]] = ecp[e]) >= 0)
                && IntStream.range(0, ec[0]).allMatch(e -> (crv[mp[e]] = mp[e ^ 1]) >= 0)
                && new int[NV] instanceof int[] lv && new int[NV] instanceof int[] itr && new int[NV] instanceof int[] qq && new int[NV + 2] instanceof int[] pth && new int[16] instanceof int[] fl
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
                                ? (fl[7] = 1000000) > 0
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
                && IntStream.range(0, NV + 2).anyMatch(ph -> !(bfs.test(0) && lv[1] >= 0 && dfs.test(0)))
                && new int[m + 1] instanceof int[] ca && new int[n + 1] instanceof int[] cb && new int[4] instanceof int[] cc
                && IntStream.range(0, m).allMatch(i -> lv[2 + i] >= 0 || (ca[cc[0]++] = i + 1) > 0)
                && IntStream.rangeClosed(2, n).allMatch(v -> lv[NB + v] < 0 || (cb[cc[1]++] = pe[v]) > 0)
                && new StringBuilder() instanceof StringBuilder sb
                && sb.append(cc[0] + cc[1]).append('\n').append(cc[0]) != null
                && IntStream.range(0, cc[0]).allMatch(i -> sb.append(' ').append(ca[i]) != null)
                && sb.append('\n').append(cc[1]) != null
                && IntStream.range(0, cc[1]).allMatch(i -> sb.append(' ').append(cb[i]) != null)
                && sb.append('\n') != null
                ? sb.toString() : "");
    }
}
