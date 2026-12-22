
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 97 ? (o[ps[0]++] = x) < 0
                        : x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[1]) | (ps[1] = 0) | (ps[2] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer m && (Integer) (2 + 3 * (n - 1)) instanceof Integer QB
                && new int[n + 2] instanceof int[] st
                && IntStream.range(0, n - 1).allMatch(k -> ++st[o[2 + 3 * k] + 1] > 0 && ++st[o[3 + 3 * k] + 1] > 0)
                && IntStream.rangeClosed(1, n).allMatch(v -> (st[v + 1] += st[v]) >= 0)
                && new int[n + 2] instanceof int[] pt && IntStream.rangeClosed(0, n + 1).allMatch(v -> (pt[v] = st[v]) >= 0)
                && new int[2 * n] instanceof int[] to && new int[2 * n] instanceof int[] da
                && IntStream.range(0, n - 1).allMatch(k -> (to[pt[o[2 + 3 * k]]] = o[3 + 3 * k]) > 0 && (da[pt[o[2 + 3 * k]]++] = o[4 + 3 * k]) > 0
                        && (to[pt[o[3 + 3 * k]]] = o[2 + 3 * k]) > 0 && (da[pt[o[3 + 3 * k]]++] = o[4 + 3 * k]) > 0)
                && (Integer) (n + 1) instanceof Integer NN
                && new int[NN] instanceof int[] par && new int[NN] instanceof int[] chv && new int[NN] instanceof int[] dep && new int[NN] instanceof int[] bfs && new int[4] instanceof int[] qh
                && (par[1] = 1) > 0 && (bfs[0] = 1) > 0
                && IntStream.range(0, n).allMatch(i -> (Integer) bfs[i] instanceof Integer v && IntStream.range(st[v], st[v + 1]).allMatch(e -> to[e] == par[v]
                        || (par[to[e]] = v) > 0 && (chv[to[e]] = da[e] - 96) > 0 && (dep[to[e]] = dep[v] + 1) > 0 && (bfs[++qh[0]] = to[e]) > 0))
                && new long[4] instanceof long[] hp && (hp[0] = (System.nanoTime() & 0xFFFFFFFFFL) + 1234567) > 0 && (hp[1] = ((System.nanoTime() * 31) & 0xFFFFFFFFFFL) + 7654321) > 0
                && ((LongBinaryOperator) (a, b) -> ((((a * b & 2305843009213693951L) + ((a * b >>> 61) | (Math.multiplyHigh(a, b) << 3))) & 2305843009213693951L) + (((a * b & 2305843009213693951L) + ((a * b >>> 61) | (Math.multiplyHigh(a, b) << 3))) >>> 61) - 2305843009213693951L) + (((((a * b & 2305843009213693951L) + ((a * b >>> 61) | (Math.multiplyHigh(a, b) << 3))) & 2305843009213693951L) + (((a * b & 2305843009213693951L) + ((a * b >>> 61) | (Math.multiplyHigh(a, b) << 3))) >>> 61) - 2305843009213693951L) >> 63 & 2305843009213693951L)) instanceof LongBinaryOperator mul
                && ((LongBinaryOperator) (a, b) -> a + b - 2305843009213693951L + ((a + b - 2305843009213693951L) >> 63 & 2305843009213693951L)) instanceof LongBinaryOperator add
                && ((LongBinaryOperator) (a, b) -> a - b + ((a - b) >> 63 & 2305843009213693951L)) instanceof LongBinaryOperator sub
                && new long[NN] instanceof long[] pw && new long[NN] instanceof long[] ipw && (pw[0] = 1) > 0 && (ipw[0] = 1) > 0
                && new long[2] instanceof long[] pa && (pa[0] = 1) > 0 && (pa[1] = hp[0]) > 0
                && LongStream.range(0, 61).allMatch(i -> (((2305843009213693951L - 2) >> i & 1) == 0 || (pa[0] = mul.applyAsLong(pa[0], pa[1])) > 0) && (pa[1] = mul.applyAsLong(pa[1], pa[1])) > 0)
                && IntStream.rangeClosed(1, n).allMatch(i -> (pw[i] = mul.applyAsLong(pw[i - 1], hp[0])) > 0 && (ipw[i] = mul.applyAsLong(ipw[i - 1], pa[0])) > 0)
                && new long[NN] instanceof long[] D && new long[NN] instanceof long[] U
                && IntStream.range(1, n).allMatch(i -> (Integer) bfs[i] instanceof Integer v && (D[v] = add.applyAsLong(mul.applyAsLong(D[par[v]], hp[0]), chv[v])) >= 0
                        && (U[v] = add.applyAsLong(U[par[v]], mul.applyAsLong(chv[v], pw[dep[v] - 1]))) >= 0)
                && new int[15 * NN] instanceof int[] upT && IntStream.rangeClosed(1, n).allMatch(v -> (upT[v] = par[v]) > 0)
                && IntStream.range(1, 15).allMatch(k -> IntStream.rangeClosed(1, n).allMatch(v -> (upT[k * NN + v] = upT[(k - 1) * NN + upT[(k - 1) * NN + v]]) > 0))
                && new IntBinaryOperator[1] instanceof IntBinaryOperator[] kr
                && (kr[0] = (u, k) -> k == 0 ? u : kr[0].applyAsInt(upT[Integer.numberOfTrailingZeros(k) * NN + u], k & (k - 1))) != null
                && kr[0] instanceof IntBinaryOperator kth
                && new IntBinaryOperator[1] instanceof IntBinaryOperator[] lr
                && (lr[0] = (uv, j) -> j < 0 ? par[uv >> 15] : upT[j * NN + (uv >> 15)] != upT[j * NN + (uv & 32767)]
                        ? lr[0].applyAsInt(upT[j * NN + (uv >> 15)] << 15 | upT[j * NN + (uv & 32767)], j - 1) : lr[0].applyAsInt(uv, j - 1)) != null
                && ((IntBinaryOperator) (u, v) -> kth.applyAsInt(u, Math.max(0, dep[u] - dep[v])) == kth.applyAsInt(v, Math.max(0, dep[v] - dep[u]))
                        ? kth.applyAsInt(u, Math.max(0, dep[u] - dep[v]))
                        : lr[0].applyAsInt(kth.applyAsInt(u, Math.max(0, dep[u] - dep[v])) << 15 | kth.applyAsInt(v, Math.max(0, dep[v] - dep[u])), 14)) instanceof IntBinaryOperator lca
                && new int[16] instanceof int[] cx && new long[2] instanceof long[] cu && new int[2] instanceof int[] tm
                && ((IntBinaryOperator) (b, uv) -> (cx[b] = uv >> 15) > 0 && (cx[b + 1] = uv & 32767) > 0 && (cx[b + 2] = lca.applyAsInt(cx[b], cx[b + 1])) > 0
                        && (cx[b + 3] = dep[cx[b]] - dep[cx[b + 2]]) >= 0 && (cx[b + 4] = cx[b + 3] + dep[cx[b + 1]] - dep[cx[b + 2]]) >= 0
                        && (cu[b >> 3] = mul.applyAsLong(sub.applyAsLong(U[cx[b]], U[cx[b + 2]]), ipw[dep[cx[b + 2]]])) >= 0 ? 1 : 0) instanceof IntBinaryOperator setCtx
                && ((LongBinaryOperator) (bl, ml) -> (int) ml <= cx[(int) bl + 3]
                        ? ((tm[0] = kth.applyAsInt(cx[(int) bl], (int) ml)) >= 0 ? mul.applyAsLong(sub.applyAsLong(U[cx[(int) bl]], U[tm[0]]), ipw[dep[tm[0]]]) : 0)
                        : ((tm[0] = kth.applyAsInt(cx[(int) bl + 1], cx[(int) bl + 4] - (int) ml)) >= 0 ? add.applyAsLong(mul.applyAsLong(cu[(int) bl >> 3], pw[(int) ml - cx[(int) bl + 3]]),
                                sub.applyAsLong(D[tm[0]], mul.applyAsLong(D[cx[(int) bl + 2]], pw[dep[tm[0]] - dep[cx[(int) bl + 2]]]))) : 0)) instanceof LongBinaryOperator ph
                && ((IntBinaryOperator) (b, i) -> i < cx[b + 3] ? chv[kth.applyAsInt(cx[b], i)] : chv[kth.applyAsInt(cx[b + 1], cx[b + 4] - i - 1)]) instanceof IntBinaryOperator chAt
                && new long[1 << 21] instanceof long[] keys && new int[1 << 21] instanceof int[] vals
                && new LongBinaryOperator[1] instanceof LongBinaryOperator[] sr
                && (sr[0] = (i, key) -> keys[(int) i] == 0 || keys[(int) i] == key ? i : sr[0].applyAsLong((i + 1) & 2097151, key)) != null
                && ((LongUnaryOperator) key -> sr[0].applyAsLong((key * 0x9E3779B97F4A7C15L) >>> 43, key)) instanceof LongUnaryOperator slot
                && ((LongBinaryOperator) (h, t) -> add.applyAsLong(h, mul.applyAsLong(t + 1, hp[1])) + 1) instanceof LongBinaryOperator kf
                && (Integer) (32 * n + 16) instanceof Integer NC
                && new int[NC] instanceof int[] tpar && new int[NC] instanceof int[] tlet && new int[NC] instanceof int[] tcnt && new int[NC] instanceof int[] tsub && new int[NC] instanceof int[] tless
                && new int[NC] instanceof int[] tfc && new int[NC] instanceof int[] tns && new int[NC] instanceof int[] ordr && new int[28] instanceof int[] cl27 && new int[2 * NN + 2] instanceof int[] troot && new int[2 * NN + 2] instanceof int[] tmaxd
                && new int[8] instanceof int[] tc && new int[4] instanceof int[] tcur && new long[4] instanceof long[] hk
                && (tc[0] = 1) > 0 && (tc[1] = 1) > 0
                && ((IntBinaryOperator) (pn, lt) -> (hk[1] = kf.applyAsLong(hk[0], tcur[0])) > 0 && (hk[2] = slot.applyAsLong(hk[1])) >= 0
                        && (keys[(int) hk[2]] != 0 || (keys[(int) hk[2]] = hk[1]) > 0 && (vals[(int) hk[2]] = tc[0]++) > 0 && (tpar[vals[(int) hk[2]]] = pn) >= 0
                                && (tlet[vals[(int) hk[2]]] = lt - 1) >= 0) ? vals[(int) hk[2]] : -1) instanceof IntBinaryOperator gn
                && new int[16 * NN] instanceof int[] cenAt && new int[16 * NN] instanceof int[] dstAt && new int[16 * NN] instanceof int[] brId
                && new int[NN] instanceof int[] removed && new int[NN] instanceof int[] q1 && new int[NN] instanceof int[] p1 && new int[NN] instanceof int[] sz1
                && new int[NN] instanceof int[] q2 && new int[NN] instanceof int[] p2 && new int[NN] instanceof int[] ds2 && new int[NN] instanceof int[] bidv
                && new int[NN] instanceof int[] nodeA && new int[NN] instanceof int[] nodeB && new int[NN] instanceof int[] wr && new int[NN] instanceof int[] wl
                && new int[NN] instanceof int[] aTrie && new long[NN] instanceof long[] hc && new int[8] instanceof int[] dc
                && (wr[0] = 1) > 0 && (wl[0] = 0) == 0 && (dc[0] = 1) > 0
                && IntStream.range(0, n).allMatch(it -> (dc[4] = wl[--dc[0]]) >= 0 && (Integer) wr[dc[0]] instanceof Integer r
                        && (q1[0] = r) > 0 && (p1[r] = 0) == 0 && (dc[1] = 1) > 0
                        && IntStream.range(0, n).takeWhile(i -> i < dc[1]).allMatch(i -> (Integer) q1[i] instanceof Integer v && (sz1[v] = 1) > 0
                                && IntStream.range(st[v], st[v + 1]).allMatch(e -> to[e] == p1[v] || removed[to[e]] != 0 || (p1[to[e]] = v) > 0 && (q1[dc[1]++] = to[e]) > 0))
                        && (Integer) dc[1] instanceof Integer tot
                        && IntStream.range(0, tot).allMatch(i -> (Integer) q1[tot - 1 - i] instanceof Integer v && (sz1[p1[v]] += sz1[v]) > 0)
                        && (dc[2] = r) > 0
                        && IntStream.range(0, tot).allMatch(i -> 2 * sz1[q1[i]] < tot || sz1[q1[i]] >= sz1[dc[2]] || (dc[2] = q1[i]) > 0)
                        && (Integer) dc[2] instanceof Integer c
                        && (q2[0] = c) > 0 && (p2[c] = 0) == 0 && (ds2[c] = 0) == 0 && (hc[c] = 0) == 0 && (dc[1] = 1) > 0 && (bidv[c] = 0) == 0
                        && (aTrie[c] = tc[1]++) > 0 && (tcur[0] = aTrie[c]) > 0 && (hk[0] = 0) == 0
                        && (nodeA[c] = gn.applyAsInt(0, 1)) > 0 && (troot[aTrie[c]] = nodeA[c]) > 0 && ++tcnt[nodeA[c]] > 0 && (tmaxd[aTrie[c]] = 0) == 0
                        && (cenAt[dc[4] * NN + c] = c) > 0 && (dstAt[dc[4] * NN + c] = 0) == 0 && (brId[dc[4] * NN + c] = 0) == 0
                        && IntStream.range(0, n).takeWhile(i -> i < dc[1]).allMatch(i -> (Integer) q2[i] instanceof Integer v
                                && IntStream.range(st[v], st[v + 1]).allMatch(e -> to[e] == p2[v] || removed[to[e]] != 0 || (Integer) to[e] instanceof Integer w
                                        && (p2[w] = v) > 0 && (q2[dc[1]++] = w) > 0 && (ds2[w] = ds2[v] + 1) > 0
                                        && (hc[w] = add.applyAsLong(mul.applyAsLong(hc[v], hp[0]), da[e] - 96)) >= 0
                                        && (v - c == 0 ? (bidv[w] = tc[1]++) > 0 && (tcur[0] = bidv[w]) > 0 && (hk[0] = 0) == 0 && (troot[bidv[w]] = gn.applyAsInt(0, 1)) > 0 && (tmaxd[bidv[w]] = 0) == 0 : (bidv[w] = bidv[v]) > 0)
                                        && (tcur[0] = aTrie[c]) > 0 && (hk[0] = hc[w]) >= 0 && (nodeA[w] = gn.applyAsInt(nodeA[v], da[e] - 96)) > 0 && ++tcnt[nodeA[w]] > 0
                                        && (tmaxd[aTrie[c]] = Math.max(tmaxd[aTrie[c]], ds2[w])) > 0
                                        && (tcur[0] = bidv[w]) > 0 && (nodeB[w] = gn.applyAsInt(v - c == 0 ? troot[bidv[w]] : nodeB[v], da[e] - 96)) > 0 && ++tcnt[nodeB[w]] > 0
                                        && (tmaxd[bidv[w]] = Math.max(tmaxd[bidv[w]], ds2[w])) > 0
                                        && (cenAt[dc[4] * NN + w] = c) > 0 && (dstAt[dc[4] * NN + w] = ds2[w]) > 0 && (brId[dc[4] * NN + w] = bidv[w]) > 0))
                        && (removed[c] = 1) > 0
                        && IntStream.range(st[c], st[c + 1]).allMatch(e -> removed[to[e]] != 0 || (wl[dc[0]] = dc[4] + 1) > 0 && (wr[dc[0]++] = to[e]) > 0))
                && IntStream.range(1, tc[0]).map(i -> tc[0] - i).allMatch(i -> (tsub[i] += tcnt[i]) >= 0 && (tsub[tpar[i]] += tsub[i]) >= 0)
                && IntStream.range(1, tc[0]).filter(i -> tpar[i] != 0 && ++cl27[tlet[i] + 1] > 0).count() >= 0
                && IntStream.range(1, 27).allMatch(k -> (cl27[k] += cl27[k - 1]) >= 0)
                && IntStream.range(1, tc[0]).filter(i -> tpar[i] != 0 && (ordr[cl27[tlet[i]]++] = i) > 0).count() >= 0
                && IntStream.range(0, cl27[26]).map(k -> cl27[26] - 1 - k).allMatch(k -> (tns[ordr[k]] = tfc[tpar[ordr[k]]]) >= 0 && (tfc[tpar[ordr[k]]] = ordr[k]) > 0)
                && new IntBinaryOperator[1] instanceof IntBinaryOperator[] wk
                && (wk[0] = (ch, run) -> ch == 0 ? 0 : (tless[ch] = tless[tpar[ch]] + tcnt[tpar[ch]] + run) >= 0 ? wk[0].applyAsInt(tns[ch], run + tsub[ch]) : 0) != null
                && new IntBinaryOperator[1] instanceof IntBinaryOperator[] sm
                && (sm[0] = (ch, lt) -> ch == 0 || tlet[ch] + 1 >= lt ? 0 : tsub[ch] + sm[0].applyAsInt(tns[ch], lt)) != null
                && IntStream.range(1, tc[0]).allMatch(p -> wk[0].applyAsInt(tfc[p], 0) >= 0)
                && new int[m] instanceof int[] ans && new int[8] instanceof int[] lh && new int[6] instanceof int[] bs && new int[6] instanceof int[] lp && new long[2] instanceof long[] lg
                && ((IntUnaryOperator) T -> (bs[0] = 0) == 0 && (bs[4] = 0) == 0 && (bs[1] = Math.min(Math.min(cx[4] - lh[1], tmaxd[T]), lh[4])) >= 0 && (bs[2] = troot[T]) > 0
                        && IntStream.range(0, 40).takeWhile(i -> bs[0] < bs[1]).allMatch(i -> (bs[3] = i == 0 ? bs[1] : bs[4] == 0 ? (bs[0] + bs[1] + 1) >> 1 : Math.min(bs[1], bs[0] + bs[4])) > 0
                                && (hk[1] = kf.applyAsLong(sub.applyAsLong(ph.applyAsLong(0, lh[1] + bs[3]), mul.applyAsLong(lg[0], pw[bs[3]])), T)) > 0
                                && (hk[2] = slot.applyAsLong(hk[1])) >= 0
                                && (keys[(int) hk[2]] == hk[1] ? (bs[0] = bs[3]) > 0 && (bs[2] = vals[(int) hk[2]]) > 0 && (bs[4] *= 2) >= 0 : (bs[1] = bs[3] - 1) >= 0 && (bs[4] = i == 0 ? 1 : 0) >= 0))
                        && (lh[4] = bs[0]) >= 0
                        ? (bs[0] == cx[4] - lh[1] ? tless[bs[2]]
                                : tless[bs[2]] + tcnt[bs[2]] + sm[0].applyAsInt(tfc[bs[2]], chAt.applyAsInt(0, lh[1] + bs[0])))
                        : -1000000) instanceof IntUnaryOperator cl
                && IntStream.range(0, m).allMatch(j -> (Integer) o[QB + 2 * j] instanceof Integer x && (Integer) o[QB + 2 * j + 1] instanceof Integer y
                        && setCtx.applyAsInt(0, x << 15 | y) >= 0 && (lh[3] = -1) < 0
                        && IntStream.range(0, 16).allMatch(lv -> (lh[0] = cenAt[lv * NN + x]) == 0 || (lh[1] = dstAt[lv * NN + x]) >= 0 && (lh[2] = brId[lv * NN + x]) >= 0
                                && (lh[0] == x || setCtx.applyAsInt(8, x << 15 | lh[0]) >= 0)
                                && (lh[1] > cx[4] || (lg[0] = ph.applyAsLong(0, lh[1])) >= 0)
                                && (lp[0] = 0) == 0 && (lp[4] = 0) == 0 && (lp[1] = Math.min(lh[1], cx[4])) >= 0
                                && IntStream.range(0, 40).takeWhile(i -> lp[0] < lp[1]).allMatch(i -> (lp[2] = i == 0 ? lp[1] : lp[4] == 0 ? (lp[0] + lp[1] + 1) >> 1 : Math.min(lp[1], lp[0] + lp[4])) > 0
                                        && (ph.applyAsLong(0, lp[2]) == ph.applyAsLong(8, lp[2]) ? (lp[0] = lp[2]) > 0 && (lp[4] *= 2) >= 0 : (lp[1] = lp[2] - 1) >= 0 && (lp[4] = i == 0 ? 1 : 0) >= 0))
                                && (lh[3] += lp[0] == Math.min(lh[1], cx[4])
                                        ? (lh[1] > cx[4] ? 0 : ((lh[4] = 1 << 30) > 0 ? cl.applyAsInt(aTrie[lh[0]]) : 0) - (lh[2] == 0 ? 0 : cl.applyAsInt(lh[2])))
                                        : chAt.applyAsInt(8, lp[0]) < chAt.applyAsInt(0, lp[0]) ? tsub[troot[aTrie[lh[0]]]] - (lh[2] == 0 ? 0 : tsub[troot[lh[2]]]) : 0) > -100000000)
                        && (ans[j] = lh[3]) >= 0)
                && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, m).allMatch(j -> sb.append(ans[j]).append('\n') != null)
                ? sb.toString() : "");
    }
}
