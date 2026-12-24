import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && Integer.valueOf((int) o[0]) instanceof Integer n
                ? (n % 2 == 1 ? "0" : (new int[n + 2] instanceof int[] deg && new int[n + 3] instanceof int[] stt && new int[2 * n] instanceof int[] adj && new int[n + 2] instanceof int[] pos
                && new int[n + 1] instanceof int[] ord && new int[n + 1] instanceof int[] par && new int[n + 1] instanceof int[] dep && new int[n + 1] instanceof int[] sz && new int[n + 1] instanceof int[] oc && new int[n + 1] instanceof int[] c && new int[]{0} instanceof int[] cn
                && new long[n + 1] instanceof long[] gc && new long[n + 1] instanceof long[] gw && new long[n + 1] instanceof long[] sRC && new long[n + 1] instanceof long[] sRW
                && IntStream.range(0, n - 1).filter(i -> (deg[(int) o[1 + 2 * i]]++) + (deg[(int) o[2 + 2 * i]]++) < 0).count() == 0
                && IntStream.rangeClosed(1, n).filter(v -> (stt[v + 1] = stt[v] + deg[v]) + (pos[v] = stt[v]) < 0).count() == 0
                && IntStream.range(0, n - 1).filter(i -> (adj[pos[(int) o[1 + 2 * i]]++] = (int) o[2 + 2 * i]) + (adj[pos[(int) o[2 + 2 * i]]++] = (int) o[1 + 2 * i]) < 0).count() == 0
                && new IntUnaryOperator[1] instanceof IntUnaryOperator[] run
                && (run[0] = rt -> ((ord[0] = rt) + (par[rt] = 0) + (dep[rt] = 0) + (sz[rt] = 1) + (gc[rt] = 0) + (gw[rt] = 0) + (sRC[rt] = 0) + (sRW[rt] = 0) + (oc[rt] = 0) + (cn[0] = 1) >= 0)
                        && IntStream.range(0, n).filter(i -> Integer.valueOf(ord[i]) instanceof Integer v && IntStream.range(stt[v], stt[v + 1]).filter(k -> adj[k] != par[v] && (par[adj[k]] = v) + (dep[adj[k]] = dep[v] + 1) + (sz[adj[k]] = 1) + (gc[adj[k]] = 0) + (gw[adj[k]] = 0) + (sRC[adj[k]] = 0) + (sRW[adj[k]] = 0) + (oc[adj[k]] = 0) + (ord[cn[0]++] = adj[k]) >= 0).count() >= 0).count() >= 0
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
                                : (run[0].applyAsInt(x) == 1 && Integer.valueOf((int) (IntStream.rangeClosed(1, n).filter(z -> c[z] != 1).mapToLong(z -> ((long) dep[z] << 20) | z).max().getAsLong() & 0xFFFFF)) instanceof Integer y && Integer.valueOf(dep[y]) instanceof Integer L
                                && new int[n + 1] instanceof int[] pv && new int[n + 1] instanceof int[] oo && new int[]{y} instanceof int[] cr && new long[4] instanceof long[] rr
                                && IntStream.rangeClosed(0, L).filter(k -> (pv[L - k] = cr[0]) + (cr[0] = par[cr[0]]) < 0).count() == 0
                                && IntStream.range(0, L).filter(i -> (oo[i] = sz[pv[i + 1]] & 1) < 0).count() == 0
                                && (rr[0] = IntStream.range(stt[x], stt[x + 1]).filter(k -> (sz[adj[k]] & 1) == 1 && adj[k] != pv[1]).mapToLong(k -> gc[adj[k]]).sum()) + (rr[1] = IntStream.range(stt[x], stt[x + 1]).filter(k -> (sz[adj[k]] & 1) == 1 && adj[k] != pv[1]).mapToLong(k -> gw[adj[k]]).sum()) >= 0
                                && run[0].applyAsInt(y) == 1
                                && (rr[2] = IntStream.range(stt[y], stt[y + 1]).filter(k -> (sz[adj[k]] & 1) == 1 && adj[k] != pv[L - 1]).mapToLong(k -> gc[adj[k]]).sum()) + (rr[3] = IntStream.range(stt[y], stt[y + 1]).filter(k -> (sz[adj[k]] & 1) == 1 && adj[k] != pv[L - 1]).mapToLong(k -> gw[adj[k]]).sum()) >= 0
                                && oo[0] == 1 && oo[L - 1] == 1 && IntStream.range(1, L).allMatch(i -> c[pv[i]] == 1 ? oo[i - 1] + oo[i] == 1 : oo[i - 1] + oo[i] == 2) && IntStream.rangeClosed(0, L).filter(i -> c[pv[i]] != 1).count() == sCnt
                                ? rr[1] * rr[2] + rr[0] * rr[3] + rr[0] * rr[2] * IntStream.range(0, L).map(i -> oo[i]).sum() : "0"))
                        : "0"))) : "")) : "");
    }
}
