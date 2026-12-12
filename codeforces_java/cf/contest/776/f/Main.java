import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m
                && (Integer) (m + 1) instanceof Integer k
                && new long[Math.max(m, 1)] instanceof long[] cs
                && IntStream.range(0, m).allMatch(i -> (cs[i] = ((long) Math.min(o[2 + 2 * i], o[3 + 2 * i]) << 20) | (n - Math.max(o[2 + 2 * i], o[3 + 2 * i]))) >= 0)
                && IntStream.of(0).peek(z -> Arrays.sort(cs, 0, m)).sum() == 0
                && new int[k] instanceof int[] sa && new int[k] instanceof int[] sb
                && (sa[0] = 1) > 0 && (sb[0] = n) > 0
                && IntStream.range(0, m).allMatch(i -> (sa[i + 1] = (int) (cs[i] >>> 20)) > 0 && (sb[i + 1] = n - (int) (cs[i] & 1048575)) > 0)
                && new int[k + 1] instanceof int[] stk && new int[k] instanceof int[] par && new int[8] instanceof int[] sp
                && (sp[0] = 1) > 0 && (par[0] = -1) < 0
                && IntStream.range(1, k).allMatch(i -> (IntStream.range(0, k).anyMatch(z -> !(sb[stk[sp[0] - 1]] < sb[i] && --sp[0] >= 0)) || true)
                        && (par[i] = stk[sp[0] - 1]) >= 0 && (stk[sp[0]++] = i) >= 0)
                && new int[k + 2] instanceof int[] cst && new int[Math.max(m, 1)] instanceof int[] cch
                && IntStream.range(1, k).allMatch(i -> ++cst[par[i] + 1] > 0)
                && IntStream.range(1, k + 2).allMatch(i -> (cst[i] += cst[i - 1]) >= 0)
                && cst.clone() instanceof int[] cpt
                && IntStream.range(1, k).allMatch(i -> (cch[cpt[par[i]]++] = i) > 0)
                && new int[n + 2 * m + 5] instanceof int[] rv && new int[k + 1] instanceof int[] roff && new int[8] instanceof int[] rp
                && IntStream.range(0, k).allMatch(i -> (roff[i] = rp[0]) >= 0
                        && (rv[rp[0]++] = rp[1] = sa[i]) > 0
                        && (rp[2] = cst[i]) >= 0
                        && (IntStream.range(0, n + m + 2).anyMatch(z -> !(rp[1] < sb[i]
                                && (rp[2] < cst[i + 1] && sa[cch[rp[2]]] == rp[1] ? (rp[1] = sb[cch[rp[2]++]]) > 0 : ++rp[1] > 0)
                                && (rv[rp[0]++] = rp[1]) > 0)) || true))
                && (roff[k] = rp[0]) >= 0
                && new int[k + 2] instanceof int[] ast && new int[Math.max(2 * m, 1)] instanceof int[] adj
                && IntStream.range(1, k).allMatch(i -> ++ast[i + 1] > 0 && ++ast[par[i] + 1] > 0)
                && IntStream.range(1, k + 2).allMatch(i -> (ast[i] += ast[i - 1]) >= 0)
                && ast.clone() instanceof int[] apt
                && IntStream.range(1, k).allMatch(i -> (adj[apt[i]++] = par[i]) >= 0 && (adj[apt[par[i]]++] = i) >= 0)
                && new int[k] instanceof int[] rem && new int[k] instanceof int[] col
                && new int[k] instanceof int[] ord && new int[k] instanceof int[] pr && new int[k] instanceof int[] szz
                && new int[2 * k + 6] instanceof int[] qn && new int[2 * k + 6] instanceof int[] qlv && new int[8] instanceof int[] qq
                && (qq[1] = 1) > 0
                && IntStream.range(0, 2 * k + 6).allMatch(t -> qq[0] >= qq[1]
                        || (Integer) qn[qq[0]] instanceof Integer rt && (Integer) qlv[qq[0]++] instanceof Integer lv
                        && (qq[2] = 0) == 0 && (ord[qq[2]++] = rt) >= 0 && (pr[rt] = -1) < 0 && (qq[3] = 0) == 0
                        && (IntStream.range(0, k + 1).anyMatch(z -> !(qq[3] < qq[2]
                                && (Integer) ord[qq[3]++] instanceof Integer u
                                && IntStream.range(ast[u], ast[u + 1]).allMatch(e -> adj[e] == pr[u] || rem[adj[e]] == 1 || ((pr[adj[e]] = u) >= 0 && (ord[qq[2]++] = adj[e]) >= 0)))) || true)
                        && IntStream.range(0, qq[2]).allMatch(t2 -> (szz[ord[t2]] = 1) > 0)
                        && IntStream.range(1, qq[2]).map(t2 -> qq[2] - t2).allMatch(t2 -> (szz[pr[ord[t2]]] += szz[ord[t2]]) > 0)
                        && (qq[4] = rt) >= 0
                        && (IntStream.range(0, k).anyMatch(z -> !((qq[5] = -1) < 0
                                && IntStream.range(ast[qq[4]], ast[qq[4] + 1]).allMatch(e -> adj[e] == pr[qq[4]] || rem[adj[e]] == 1 || 2 * szz[adj[e]] <= qq[2] || (qq[5] = adj[e]) >= 0)
                                && qq[5] >= 0 && (qq[4] = qq[5]) >= 0)) || true)
                        && (col[qq[4]] = lv + 1) > 0 && (rem[qq[4]] = 1) > 0
                        && IntStream.range(ast[qq[4]], ast[qq[4] + 1]).allMatch(e -> rem[adj[e]] == 1 || ((qn[qq[1]] = adj[e]) >= 0 && (qlv[qq[1]++] = lv + 1) > 0)))
                && new long[k] instanceof long[] kk
                && IntStream.range(0, k).allMatch(i -> (kk[i] = ((long) rv[roff[i + 1] - 1] << 40) | ((long) rv[roff[i + 1] - 2] << 20) | rv[roff[i + 1] - 3]) > 0)
                && IntStream.range(0, k).boxed().sorted((p, q2) -> kk[p] != kk[q2] ? Long.compare(kk[p], kk[q2]) :
                        (Integer) IntStream.range(0, Math.min(roff[p + 1] - roff[p], roff[q2 + 1] - roff[q2])).filter(t -> rv[roff[p + 1] - 1 - t] != rv[roff[q2 + 1] - 1 - t]).findFirst().orElse(-1) instanceof Integer t
                                ? t < 0 ? Integer.compare(roff[p + 1] - roff[p], roff[q2 + 1] - roff[q2]) : Integer.compare(rv[roff[p + 1] - 1 - t], rv[roff[q2 + 1] - 1 - t])
                                : 0).mapToInt(i -> i).toArray() instanceof int[] rk
                && new StringBuilder() instanceof StringBuilder sb2
                && IntStream.range(0, k).allMatch(i -> sb2.append(col[rk[i]]).append(i + 1 < k ? ' ' : '\n') != null)
                ? sb2.toString() : "");
    }
}
