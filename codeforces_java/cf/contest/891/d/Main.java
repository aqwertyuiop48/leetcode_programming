import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && Integer.valueOf((int) o[0]) instanceof Integer n
                ? (n % 2 == 1 ? "0" : (new int[n + 2] instanceof int[] deg && new int[n + 3] instanceof int[] stt && new int[2 * n] instanceof int[] adj && new int[n + 2] instanceof int[] pos
                && new int[n + 1] instanceof int[] ord && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] sz && new int[n + 1] instanceof int[] oc && new int[n + 1] instanceof int[] c && new int[3] instanceof int[] cu
                && new long[n + 1] instanceof long[] gc && new long[n + 1] instanceof long[] gw && new long[n + 1] instanceof long[] sRC && new long[n + 1] instanceof long[] sRW
                && IntStream.range(0, n - 1).filter(i -> (deg[(int) o[1 + 2 * i]]++) + (deg[(int) o[2 + 2 * i]]++) < 0).count() == 0
                && IntStream.rangeClosed(1, n).filter(v -> (stt[v + 1] = stt[v] + deg[v]) + (pos[v] = stt[v]) < 0).count() == 0
                && IntStream.range(0, n - 1).filter(i -> (adj[pos[(int) o[1 + 2 * i]]++] = (int) o[2 + 2 * i]) + (adj[pos[(int) o[2 + 2 * i]]++] = (int) o[1 + 2 * i]) < 0).count() == 0
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] run
                && (run[0] = rt -> IntStream.rangeClosed(0, n).filter(i -> (sz[i] = 1) + (gc[i] = 0) + (gw[i] = 0) + (sRC[i] = 0) + (sRW[i] = 0) + (oc[i] = 0) + (dep[i] = 0) + (par[i] = 0) < 0).count() == 0
                        && (ord[0] = rt) + (cu[0] = 0) + (cu[1] = stt[rt]) + (cu[2] = 1) >= 0
                        && IntStream.range(0, 2 * n - 2).filter(e -> (cu[1] == stt[ord[cu[0]] + 1] ? (cu[1] = stt[ord[++cu[0]]]) : 0) >= 0 && Integer.valueOf(adj[cu[1]++]) instanceof Integer w && w != par[ord[cu[0]]]
                                && (par[w] = ord[cu[0]]) + (dep[w] = dep[ord[cu[0]]] + 1) + (ord[cu[2]++] = w) >= 0).count() >= 0
                        && IntStream.range(1, n).filter(t -> Integer.valueOf(ord[n - t]) instanceof Integer v && (sz[par[v]] += sz[v]) >= 0
                                && ((sz[v] & 1) == 1 ? (gc[v] = 1 + sRC[v]) + (gw[v] = 1 + sRC[v] + sRW[v]) + (oc[par[v]] = v) >= 0 : (sRC[par[v]] += gc[oc[v]]) + (sRW[par[v]] += gw[oc[v]]) >= 0)).count() >= 0 ? 1 : 0) != null
                && run[0].applyAsInt(1) == 1
                && IntStream.range(2, n + 1).filter(v -> (sz[v] & 1) == 1 && (c[v]++) + (c[par[v]]++) >= 0).count() >= 0
                && Integer.valueOf(IntStream.rangeClosed(1, n).map(z -> c[z]).max().getAsInt()) instanceof Integer cm && Long.valueOf(IntStream.rangeClosed(1, n).filter(z -> c[z] != 1).count()) instanceof Long sCnt
                ? (cm >= 5 ? "0" : (sCnt == 0
                        ? IntStream.rangeClosed(1, n).filter(v -> (sz[v] & 1) == 0).mapToLong(v -> (v != 1 ? (long) sz[v] * (n - sz[v]) : 0) + gw[oc[v]] * (1 + sRC[v]) + gc[oc[v]] * sRW[v]).sum()
                        : (Integer.valueOf(IntStream.rangeClosed(1, n).filter(z -> c[z] != 1).findFirst().getAsInt()) instanceof Integer s0 && run[0].applyAsInt(s0) == 1
                        && Integer.valueOf((int) (IntStream.rangeClosed(1, n).filter(z -> c[z] != 1).mapToLong(z -> ((long) dep[z] << 20) | z).max().getAsLong() & 0xFFFFF)) instanceof Integer x
                        ? (sCnt == 1
                                ? IntStream.range(stt[s0], stt[s0 + 1]).filter(k -> (sz[adj[k]] & 1) == 1).mapToLong(k -> gc[adj[k]]).sum() * IntStream.range(stt[s0], stt[s0 + 1]).filter(k -> (sz[adj[k]] & 1) == 1).mapToLong(k -> gw[adj[k]]).sum() - IntStream.range(stt[s0], stt[s0 + 1]).filter(k -> (sz[adj[k]] & 1) == 1).mapToLong(k -> gc[adj[k]] * gw[adj[k]]).sum()
                                : (new int[n + 1] instanceof int[] mk && new int[n + 1] instanceof int[] up && new int[]{x} instanceof int[] cr
                                && IntStream.rangeClosed(0, dep[x]).filter(j -> (up[j] = cr[0]) + (mk[cr[0]] = j + 1) + (cr[0] = par[cr[0]]) < 0).count() == 0
                                && Long.valueOf(IntStream.rangeClosed(1, n).filter(z -> c[z] != 1 && mk[z] == 0).mapToLong(z -> ((long) dep[z] << 20) | z).max().orElse(-1)) instanceof Long yl
                                && Integer.valueOf(yl < 0 ? s0 : (int) (yl & 0xFFFFF)) instanceof Integer y && new int[]{y} instanceof int[] c2
                                && IntStream.range(0, n).anyMatch(z -> mk[c2[0]] != 0 || (c2[0] = par[c2[0]]) < 0)
                                && Integer.valueOf(c2[0]) instanceof Integer t && Integer.valueOf(mk[t] - 1) instanceof Integer l1 && Integer.valueOf(dep[y] - dep[t]) instanceof Integer l2 && Integer.valueOf(l1 + l2) instanceof Integer L
                                && new int[L + 1] instanceof int[] pv && new int[L + 1] instanceof int[] oo && new int[]{y} instanceof int[] c3 && new long[4] instanceof long[] rr
                                && IntStream.rangeClosed(0, l1).filter(j -> (pv[j] = up[j]) < 0).count() == 0
                                && IntStream.range(0, l2).filter(m -> (pv[L - m] = c3[0]) + (c3[0] = par[c3[0]]) < 0).count() == 0
                                && IntStream.range(0, L).filter(i -> (oo[i] = i < l1 ? (sz[pv[i]] & 1) : (sz[pv[i + 1]] & 1)) < 0).count() == 0
                                && (rr[0] = IntStream.range(stt[x], stt[x + 1]).filter(k -> par[adj[k]] == x && (sz[adj[k]] & 1) == 1).mapToLong(k -> gc[adj[k]]).sum()) + (rr[1] = IntStream.range(stt[x], stt[x + 1]).filter(k -> par[adj[k]] == x && (sz[adj[k]] & 1) == 1).mapToLong(k -> gw[adj[k]]).sum()) >= 0
                                && (rr[2] = IntStream.range(stt[y], stt[y + 1]).filter(k -> par[adj[k]] == y && adj[k] != pv[L - 1] && (sz[adj[k]] & 1) == 1).mapToLong(k -> gc[adj[k]]).sum()) + (rr[3] = IntStream.range(stt[y], stt[y + 1]).filter(k -> par[adj[k]] == y && adj[k] != pv[L - 1] && (sz[adj[k]] & 1) == 1).mapToLong(k -> gw[adj[k]]).sum()) >= 0
                                && oo[0] == 1 && oo[L - 1] == 1 && IntStream.range(1, L).allMatch(i -> c[pv[i]] == 1 ? oo[i - 1] + oo[i] == 1 : oo[i - 1] + oo[i] == 2) && IntStream.rangeClosed(0, L).filter(i -> c[pv[i]] != 1).count() == sCnt
                                ? rr[1] * rr[2] + rr[0] * rr[3] + rr[0] * rr[2] * IntStream.range(0, L).map(i -> oo[i]).sum() : "0"))
                        : "0"))) : "")) : "");
    }
}
