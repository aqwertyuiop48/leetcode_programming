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
                && (Integer) (2 * n + 5) instanceof Integer N2 && (Integer) (4 * n + 12) instanceof Integer E2
                && new int[N2] instanceof int[] head2 && new int[E2] instanceof int[] nxt2 && new int[E2] instanceof int[] to2 && new int[E2] instanceof int[] wt2
                && new int[16] instanceof int[] h && (h[0] = 1) > 0 && (h[1] = n) > 0
                && ((IntPredicate) (zz -> (nxt2[++h[0]] = head2[h[2]]) >= 0 && (to2[h[0]] = h[3]) > 0 && (wt2[h[0]] = h[4]) >= 0 && (head2[h[2]] = h[0]) > 0)) instanceof IntPredicate ae
                && new int[n + 1] instanceof int[] qu && new int[n + 1] instanceof int[] pp && (qu[0] = 1) > 0 && (h[5] = 1) > 0
                && IntStream.range(0, n).allMatch(t -> (Integer) qu[t] instanceof Integer u && (h[6] = 0) == 0
                        && IntStream.range(st1[u], st1[u + 1]).allMatch(e -> to1[e] == pp[u]
                                || (pp[to1[e]] = u) > 0 && (qu[h[5]++] = to1[e]) > 0
                                && (h[6] == 0
                                        ? (h[6] = u) > 0 && (h[2] = u) > 0 && (h[3] = to1[e]) > 0 && (h[4] = w1[e]) > 0 && ae.test(0) && (h[2] = to1[e]) > 0 && (h[3] = u) > 0 && ae.test(0)
                                        : (h[7] = ++h[1]) > 0 && (h[2] = h[6]) > 0 && (h[3] = h[7]) > 0 && (h[4] = 0) == 0 && ae.test(0) && (h[2] = h[7]) > 0 && (h[3] = h[6]) > 0 && ae.test(0)
                                                && (h[2] = h[7]) > 0 && (h[3] = to1[e]) > 0 && (h[4] = w1[e]) > 0 && ae.test(0) && (h[2] = to1[e]) > 0 && (h[3] = h[7]) > 0 && ae.test(0)
                                                && (h[6] = h[7]) > 0)))
                && (Integer) (h[1] + 1) instanceof Integer NN
                && new int[NN + 1] instanceof int[] cs && IntStream.range(1, NN).allMatch(x -> (cs[x + 1] = cs[x] + (int) IntStream.iterate(head2[x], e -> e > 0, e -> nxt2[e]).count()) >= 0)
                && new int[E2] instanceof int[] ce && IntStream.range(1, NN).allMatch(x -> (h[8] = cs[x]) >= 0 && IntStream.iterate(head2[x], e -> e > 0, e -> nxt2[e]).allMatch(e -> (ce[h[8]++] = e) > 0))
                && new int[E2 / 2 + 2] instanceof int[] vis && new int[NN] instanceof int[] siz && new int[NN] instanceof int[] cq && new int[NN] instanceof int[] cpar && new long[NN] instanceof long[] dist
                && (Integer) (int) Math.min(Integer.MAX_VALUE - 8L, (long) N2 * 30 + 16) instanceof Integer MT
                && new int[MT] instanceof int[] ls && new int[MT] instanceof int[] rs && new int[MT] instanceof int[] lcnt && new int[MT] instanceof int[] rcnt
                && new long[MT] instanceof long[] lsum && new long[MT] instanceof long[] rsum
                && new int[n + 1] instanceof int[] up && new int[n + 1] instanceof int[] root
                && ((IntPredicate) (op -> (cq[0] = h[9]) > 0 && (cpar[h[9]] = 0) == 0 && (dist[h[9]] = h[10]) >= 0 && (h[11] = 1) > 0 && (h[12] = 0) == 0
                        && (IntStream.range(0, NN).anyMatch(z -> !(h[12] < h[11] && (Integer) cq[h[12]++] instanceof Integer x
                                && (x > n || (up[x] != 0 || (up[x] = ++h[13]) > 0 && (root[x] = h[13]) > 0)
                                        && (Integer) up[x] instanceof Integer cur && (Integer) (++h[13]) instanceof Integer nx
                                        && (op == 0 ? (ls[cur] = nx) > 0 && (lsum[cur] = dist[x]) >= 0 && (lcnt[cur] = 1) > 0
                                                : (rs[cur] = nx) > 0 && (rsum[cur] = dist[x]) >= 0 && (rcnt[cur] = 1) > 0)
                                        && (up[x] = nx) > 0)
                                && IntStream.range(cs[x], cs[x + 1]).allMatch(k -> to2[ce[k]] == cpar[x] || vis[ce[k] >> 1] == 1
                                        || (cpar[to2[ce[k]]] = x) > 0 && (dist[to2[ce[k]]] = dist[x] + wt2[ce[k]]) >= 0 && (cq[h[11]++] = to2[ce[k]]) > 0))) || true))) instanceof IntPredicate trie
                && new int[2 * NN + 4] instanceof int[] stk && (stk[0] = 1) > 0 && (h[14] = 1) > 0
                && (IntStream.range(0, 4 * NN + 8).anyMatch(z -> !(h[14] > 0 && (Integer) stk[--h[14]] instanceof Integer u
                        && (cq[0] = u) > 0 && (cpar[u] = 0) == 0 && (h[11] = 1) > 0 && (h[12] = 0) == 0
                        && (IntStream.range(0, NN).anyMatch(y -> !(h[12] < h[11] && (Integer) cq[h[12]++] instanceof Integer x && (siz[x] = 1) > 0
                                && IntStream.range(cs[x], cs[x + 1]).allMatch(k -> to2[ce[k]] == cpar[x] || vis[ce[k] >> 1] == 1
                                        || (cpar[to2[ce[k]]] = x) > 0 && (cq[h[11]++] = to2[ce[k]]) > 0))) || true)
                        && IntStream.range(1, h[11]).allMatch(t -> (siz[cpar[cq[h[11] - t]]] += siz[cq[h[11] - t]]) > 0)
                        && (Integer) h[11] instanceof Integer total
                        && new int[]{u, 0, total, 0, 0, 0} instanceof int[] cw
                        && (IntStream.range(0, NN).anyMatch(y -> !(cw[0] > 0 && (cw[4] = 0) == 0 && (cw[5] = 0) == 0
                                && IntStream.range(cs[cw[0]], cs[cw[0] + 1]).allMatch(k -> to2[ce[k]] == cw[1] || vis[ce[k] >> 1] == 1
                                        || Math.max(total - siz[to2[ce[k]]], siz[to2[ce[k]]]) >= cw[2]
                                        || (cw[3] = ce[k]) > 0 && (cw[2] = Math.max(total - siz[to2[ce[k]]], siz[to2[ce[k]]])) >= 0 && (cw[5] = cw[0]) > 0 && (cw[4] = to2[ce[k]]) > 0)
                                && (cw[1] = cw[5]) >= 0 && (cw[0] = cw[4]) >= 0)) || true)
                        && (cw[3] == 0 || (vis[cw[3] >> 1] = 1) > 0
                                && (h[9] = to2[cw[3]]) > 0 && (h[10] = 0) == 0 && trie.test(0)
                                && (h[9] = to2[cw[3] ^ 1]) > 0 && (h[10] = wt2[cw[3]]) >= 0 && trie.test(1)
                                && (stk[h[14]++] = to2[cw[3]]) > 0 && (stk[h[14]++] = to2[cw[3] ^ 1]) > 0))) || true)
                && new int[4] instanceof int[] A
                && ((IntPredicate) (zz -> A[0] == 0 || A[1] == 0 ? (A[3] = A[0] + A[1]) >= 0
                        : (A[3] = ++h[13]) > 0 && (A[2] = A[3]) > 0
                        && (IntStream.range(0, 200).anyMatch(z -> !((ls[A[2]] = ls[A[0]]) >= 0 && (rs[A[2]] = rs[A[0]]) >= 0
                                && (lcnt[A[2]] = lcnt[A[0]] + lcnt[A[1]]) >= 0 && (rcnt[A[2]] = rcnt[A[0]] + rcnt[A[1]]) >= 0
                                && (lsum[A[2]] = lsum[A[0]] + lsum[A[1]]) >= 0 && (rsum[A[2]] = rsum[A[0]] + rsum[A[1]]) >= 0
                                && (ls[A[1]] > 0
                                        ? ls[A[0]] == 0 ? (ls[A[2]] = ls[A[1]]) < 0 : (ls[A[2]] = ++h[13]) > 0 && (A[0] = ls[A[0]]) > 0 && (A[1] = ls[A[1]]) > 0 && (A[2] = ls[A[2]]) > 0
                                        : rs[A[1]] > 0 && (rs[A[0]] == 0 ? (rs[A[2]] = rs[A[1]]) < 0 : (rs[A[2]] = ++h[13]) > 0 && (A[0] = rs[A[0]]) > 0 && (A[1] = rs[A[1]]) > 0 && (A[2] = rs[A[2]]) > 0)))) || true))) instanceof IntPredicate add
                && new int[n + 1] instanceof int[] pre
                && IntStream.rangeClosed(1, n).allMatch(i -> (A[0] = pre[i - 1]) >= 0 && (A[1] = root[arr[i]]) >= 0 && add.test(0) && (pre[i] = A[3]) >= 0)
                && new long[3] instanceof long[] L && new int[4] instanceof int[] Q
                && ((IntPredicate) (zz -> (L[1] = 0) == 0
                        && (IntStream.range(0, 200).anyMatch(z -> !(ls[Q[2]] != 0 || rs[Q[2]] != 0)
                                || !(ls[Q[2]] > 0
                                        ? (L[1] += rsum[Q[1]] - rsum[Q[0]] + lsum[Q[2]] * (rcnt[Q[1]] - rcnt[Q[0]])) > Long.MIN_VALUE && (Q[0] = ls[Q[0]]) >= 0 && (Q[1] = ls[Q[1]]) >= 0 && (Q[2] = ls[Q[2]]) >= 0
                                        : (L[1] += lsum[Q[1]] - lsum[Q[0]] + rsum[Q[2]] * (lcnt[Q[1]] - lcnt[Q[0]])) > Long.MIN_VALUE && (Q[0] = rs[Q[0]]) >= 0 && (Q[1] = rs[Q[1]]) >= 0 && (Q[2] = rs[Q[2]]) >= 0)) || true))) instanceof IntPredicate qry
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
