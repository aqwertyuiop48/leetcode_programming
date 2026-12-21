
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer q && (Integer) (2 + n) instanceof Integer EB
                && new int[n + 2] instanceof int[] arr && IntStream.rangeClosed(1, n).allMatch(i -> (arr[i] = o[1 + i]) > 0)
                && new int[n + 2] instanceof int[] st1
                && IntStream.range(0, n - 1).allMatch(k -> ++st1[o[EB + 3 * k] + 1] > 0 && ++st1[o[EB + 3 * k + 1] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st1[v + 1] += st1[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st1[v]) >= 0)
                && new int[2 * n] instanceof int[] to1 && new int[2 * n] instanceof int[] w1
                && IntStream.range(0, n - 1).allMatch(k -> (to1[pt[o[EB + 3 * k]]] = o[EB + 3 * k + 1]) > 0 && (w1[pt[o[EB + 3 * k]]++] = o[EB + 3 * k + 2]) > 0
                        && (to1[pt[o[EB + 3 * k + 1]]] = o[EB + 3 * k]) > 0 && (w1[pt[o[EB + 3 * k + 1]]++] = o[EB + 3 * k + 2]) > 0)
                && (Integer) (2 * n + 5) instanceof Integer N2
                && new int[3 * N2] instanceof int[] nb && new int[3 * N2] instanceof int[] ww && new int[3 * N2] instanceof int[] ei && new int[N2] instanceof int[] deg
                && new int[40] instanceof int[] h && (h[1] = 1) > 0 && new int[n + 1] instanceof int[] nid && new int[N2] instanceof int[] ov && (nid[1] = 1) > 0 && (ov[1] = 1) > 0
                && ((IntPredicate) (zz -> ++h[0] > 0 && (nb[3 * h[2] + deg[h[2]]] = h[3]) > 0 && (ww[3 * h[2] + deg[h[2]]] = h[4]) >= 0 && (ei[3 * h[2] + deg[h[2]]++] = h[0]) > 0
                        && (nb[3 * h[3] + deg[h[3]]] = h[2]) > 0 && (ww[3 * h[3] + deg[h[3]]] = h[4]) >= 0 && (ei[3 * h[3] + deg[h[3]]++] = h[0]) > 0)) instanceof IntPredicate ae
                && new int[n + 1] instanceof int[] qu && new int[n + 1] instanceof int[] pp && (qu[0] = 1) > 0 && (h[5] = 1) > 0
                && IntStream.range(0, n).allMatch(t -> (Integer) qu[t] instanceof Integer u && (h[6] = 0) == 0
                        && IntStream.range(st1[u], st1[u + 1]).allMatch(e -> to1[e] == pp[u]
                                || (pp[to1[e]] = u) > 0 && (qu[h[5]++] = to1[e]) > 0
                                && (h[6] == 0
                                        ? (h[6] = nid[u]) > 0 && (h[2] = nid[u]) > 0 && (nid[to1[e]] = ++h[1]) > 0 && (ov[h[1]] = to1[e]) > 0 && (h[3] = h[1]) > 0 && (h[4] = w1[e]) > 0 && ae.test(0)
                                        : (h[7] = ++h[1]) > 0 && (h[2] = h[6]) > 0 && (h[3] = h[7]) > 0 && (h[4] = 0) == 0 && ae.test(0)
                                                && (h[2] = h[7]) > 0 && (nid[to1[e]] = ++h[1]) > 0 && (ov[h[1]] = to1[e]) > 0 && (h[3] = h[1]) > 0 && (h[4] = w1[e]) > 0 && ae.test(0)
                                                && (h[6] = h[7]) > 0)))
                && (Integer) (h[1] + 2) instanceof Integer NN
                && new int[NN] instanceof int[] vis && new int[NN] instanceof int[] siz && new int[NN] instanceof int[] cq && new int[NN] instanceof int[] cpar
                && new int[NN] instanceof int[] pe && new int[NN] instanceof int[] pw && new long[NN] instanceof long[] dist
                && new int[NN] instanceof int[] up && new int[n + 1] instanceof int[] root
                && (h[21] = 0) == 0 && (h[22] = EB + 3 * (n - 1)) > 0
                && IntStream.range(0, q).allMatch(t -> o[h[22]] == 1 ? (h[22] += 4) > 0 : (h[22] += 2) > 0 && ++h[21] > 0)
                && new int[1][] instanceof int[][] G && new long[1][] instanceof long[][] GL
                && (G[0] = new int[3 * (n * 20 + (n + h[21]) * 24 + 64)]) != null && (GL[0] = new long[n * 20 + (n + h[21]) * 24 + 64]) != null
                && ((IntPredicate) (nd -> (G[0] = Arrays.copyOf(G[0], 3 * nd)) != null && (GL[0] = Arrays.copyOf(GL[0], nd)) != null)) instanceof IntPredicate grow
                && IntStream.rangeClosed(1, n).allMatch(v -> (root[v] = ++h[13]) > 0 && (up[nid[v]] = root[v]) > 0)
                && ((IntPredicate) (s -> nb[s] > 0 && nb[s] != cpar[h[18]] && vis[ei[s]] == 0 && (cpar[nb[s]] = h[18]) > 0 && (dist[nb[s]] = dist[h[18]] + ww[s]) >= 0
                        && (pe[nb[s]] = ei[s]) > 0 && (pw[nb[s]] = ww[s]) >= 0 && (siz[nb[s]] = 1) > 0 && (cq[h[10]++] = nb[s]) > 0 || true)) instanceof IntPredicate rl
                && (h[8] = 1) > 0 && new int[256] instanceof int[] skR && new int[256] instanceof int[] skB && new int[256] instanceof int[] skD && new int[256] instanceof int[] skL
                && (skR[0] = 1) > 0 && (skB[0] = -1) < 0 && (skD[0] = 0) == 0 && (skL[0] = 0) == 0
                && (IntStream.range(0, 2 * NN + 8).anyMatch(z -> !(h[8] > 0 && (Integer) skR[--h[8]] instanceof Integer r && (Integer) skB[h[8]] instanceof Integer bt
                        && (Integer) skL[h[8]] instanceof Integer lv && (h[19] = Math.max(h[19], lv)) >= 0
                        && (cq[0] = r) > 0 && (cpar[r] = 0) == 0 && (siz[r] = 1) > 0 && (dist[r] = skD[h[8]]) >= 0 && (h[9] = 0) == 0 && (h[10] = 1) > 0
                        && IntStream.range(0, NN).anyMatch(zz -> !(h[9] < h[10] && (Integer) cq[h[9]++] instanceof Integer x && (h[18] = x) > 0
                                && rl.test(3 * x) && rl.test(3 * x + 1) && rl.test(3 * x + 2))) | true
                        && (Integer) h[10] instanceof Integer tl
                        && (bt < 0 || h[13] + tl + 8 <= GL[0].length || grow.test((int) Math.max(h[13] + tl + 8, GL[0].length * 1.3)))
                        && (h[15] = Integer.MAX_VALUE) > 0
                        && IntStream.range(0, tl).allMatch(t -> (Integer) cq[tl - 1 - t] instanceof Integer x
                                && (t == tl - 1 || (siz[cpar[x]] += siz[x]) > 0 && (Math.max(siz[x], tl - siz[x]) >= h[15] || (h[15] = Math.max(siz[x], tl - siz[x])) > 0 && (h[16] = x) > 0))
                                && (ov[x] == 0 || bt < 0 || (++h[13]) > 0 && (G[0][3 * h[13] + 2] = 1) > 0 && (GL[0][h[13]] = dist[x]) >= 0
                                        && (bt == 0 ? (G[0][3 * up[x]] = h[13]) > 0 : (G[0][3 * up[x] + 1] = h[13]) > 0) && (up[x] = h[13]) > 0))
                        && (tl < 2 || (Integer) h[16] instanceof Integer bx && (Integer) cpar[bx] instanceof Integer p && (vis[pe[bx]] = 1) > 0
                                && (skR[h[8]] = bx) > 0 && (skB[h[8]] = 0) == 0 && (skD[h[8]] = 0) == 0 && (skL[h[8]++] = lv + 1) > 0
                                && (skR[h[8]] = p) > 0 && (skB[h[8]] = 1) > 0 && (skD[h[8]] = pw[bx]) >= 0 && (skL[h[8]++] = lv + 1) > 0))) || true)
                && (h[13] + (n + h[21]) * (h[19] + 1) + 16 <= GL[0].length || grow.test(h[13] + (n + h[21]) * (h[19] + 1) + 16))
                && G[0] instanceof int[] nd && GL[0] instanceof long[] sm
                && new int[4] instanceof int[] A
                && ((IntPredicate) (zz -> A[0] == 0 || A[1] == 0 ? (A[3] = A[0] + A[1]) >= 0
                        : (A[3] = ++h[13]) > 0 && (A[2] = A[3]) > 0
                        && (IntStream.range(0, 64).anyMatch(z -> !((nd[3 * A[2]] = nd[3 * A[0]]) >= 0 && (nd[3 * A[2] + 1] = nd[3 * A[0] + 1]) >= 0
                                && (nd[3 * A[2] + 2] = nd[3 * A[0] + 2] + nd[3 * A[1] + 2]) >= 0 && (sm[A[2]] = sm[A[0]] + sm[A[1]]) >= 0
                                && (nd[3 * A[1]] > 0
                                        ? nd[3 * A[0]] == 0 ? (nd[3 * A[2]] = nd[3 * A[1]]) < 0 : (nd[3 * A[2]] = ++h[13]) > 0 && (A[0] = nd[3 * A[0]]) > 0 && (A[1] = nd[3 * A[1]]) > 0 && (A[2] = nd[3 * A[2]]) > 0
                                        : nd[3 * A[1] + 1] > 0 && (nd[3 * A[0] + 1] == 0 ? (nd[3 * A[2] + 1] = nd[3 * A[1] + 1]) < 0 : (nd[3 * A[2] + 1] = ++h[13]) > 0 && (A[0] = nd[3 * A[0] + 1]) > 0 && (A[1] = nd[3 * A[1] + 1]) > 0 && (A[2] = nd[3 * A[2] + 1]) > 0)))) || true))) instanceof IntPredicate add
                && new int[n + 1] instanceof int[] pre
                && IntStream.rangeClosed(1, n).allMatch(i -> (A[0] = pre[i - 1]) >= 0 && (A[1] = root[arr[i]]) >= 0 && add.test(0) && (pre[i] = A[3]) >= 0)
                && new long[3] instanceof long[] L && new int[4] instanceof int[] Q
                && ((IntPredicate) (zz -> (L[1] = 0) == 0
                        && (IntStream.range(0, 64).anyMatch(z -> !((nd[3 * Q[2]] != 0 || nd[3 * Q[2] + 1] != 0)
                                && (nd[3 * Q[2]] > 0
                                        ? (L[1] += sm[nd[3 * Q[1] + 1]] - sm[nd[3 * Q[0] + 1]] + sm[nd[3 * Q[2]]] * (nd[3 * nd[3 * Q[1] + 1] + 2] - nd[3 * nd[3 * Q[0] + 1] + 2])) > Long.MIN_VALUE && (Q[0] = nd[3 * Q[0]]) >= 0 && (Q[1] = nd[3 * Q[1]]) >= 0 && (Q[2] = nd[3 * Q[2]]) >= 0
                                        : (L[1] += sm[nd[3 * Q[1]]] - sm[nd[3 * Q[0]]] + sm[nd[3 * Q[2] + 1]] * (nd[3 * nd[3 * Q[1]] + 2] - nd[3 * nd[3 * Q[0]] + 2])) > Long.MIN_VALUE && (Q[0] = nd[3 * Q[0] + 1]) >= 0 && (Q[1] = nd[3 * Q[1] + 1]) >= 0 && (Q[2] = nd[3 * Q[2] + 1]) >= 0))) || true))) instanceof IntPredicate qry
                && new StringBuilder() instanceof StringBuilder sb && (h[15] = EB + 3 * (n - 1)) > 0
                && IntStream.range(0, q).allMatch(t -> o[h[15]] == 1
                        ? (Integer) (int) (o[h[15] + 1] ^ L[0]) instanceof Integer qx && (Integer) (int) (o[h[15] + 2] ^ L[0]) instanceof Integer y && (Integer) (int) (o[h[15] + 3] ^ L[0]) instanceof Integer zq
                                && (Q[0] = pre[qx - 1]) >= 0 && (Q[1] = pre[y]) >= 0 && (Q[2] = root[zq]) >= 0 && qry.test(0)
                                && sb.append(L[1]).append('\n') != null && (L[0] = L[1] & ((1L << 30) - 1)) >= 0 && (h[15] += 4) > 0
                        : (Integer) (int) (o[h[15] + 1] ^ L[0]) instanceof Integer x
                                && (h[8] = arr[x]) > 0 && (arr[x] = arr[x + 1]) > 0 && (arr[x + 1] = h[8]) > 0
                                && (A[0] = pre[x - 1]) >= 0 && (A[1] = root[arr[x]]) >= 0 && add.test(0) && (pre[x] = A[3]) >= 0 && (h[15] += 2) > 0)
                ? sb.toString() : "");
    }
}
