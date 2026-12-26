import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer n && (Integer) (int) o[1] instanceof Integer K && (Integer) (n * (n - 1) / 2) instanceof Integer T
                && IntStream.range(0, n).mapToLong(i -> (o[2 + 2 * i] << 20) | o[3 + 2 * i]).sorted().toArray() instanceof long[] ky
                && Arrays.stream(ky).map(v -> v >> 20).toArray() instanceof long[] SX && Arrays.stream(ky).map(v -> v & 1048575).toArray() instanceof long[] SY
                && (LongBinaryOperator) ((pa, b) -> (SX[(int) (pa & 255)] - SX[(int) (pa >> 8)]) * (SY[(int) b] - SY[(int) (pa >> 8)]) - (SY[(int) (pa & 255)] - SY[(int) (pa >> 8)]) * (SX[(int) b] - SX[(int) (pa >> 8)])) instanceof LongBinaryOperator CR
                && new int[n * n] instanceof int[] bl
                && IntStream.range(0, n).allMatch(a -> IntStream.range(a + 1, n).allMatch(b -> (bl[a * n + b] = (int) IntStream.range(a + 1, b).filter(k -> CR.applyAsLong(a << 8 | b, k) < 0).count()) >= 0))
                && new int[1] instanceof int[] oh
                && (IntBinaryOperator) ((a, b) -> (Integer) Math.min(oh[0], Math.min(a, b)) instanceof Integer x && (Integer) Math.max(oh[0], Math.max(a, b)) instanceof Integer z && (Integer) (oh[0] + a + b - x - z) instanceof Integer y
                        ? (CR.applyAsLong(x << 8 | z, y) < 0 ? bl[x * n + z] - bl[x * n + y] - bl[y * n + z] - 1 : bl[x * n + y] + bl[y * n + z] - bl[x * n + z]) : 0) instanceof IntBinaryOperator tri
                && new int[T + 2] instanceof int[] ii && new int[T + 2] instanceof int[] jj
                && IntStream.range(1, n).allMatch(i -> IntStream.range(0, i).filter(j -> (ii[i * (i - 1) / 2 + j] = i) + (jj[i * (i - 1) / 2 + j] = j) < 0).count() == 0)
                && new int[n * n * 2] instanceof int[] G && new int[n * n] instanceof int[] pos && new int[1] instanceof int[] cnt
                && (IntBinaryOperator) ((p, q) -> SY[q] > SY[p] || (SY[q] == SY[p] && SX[q] > SX[p]) ? 0 : 1) instanceof IntBinaryOperator HF
                && IntStream.range(0, n).allMatch(p -> IntStream.range(0, n).filter(q -> q != p).boxed().sorted((a, b) -> HF.applyAsInt(p, a) != HF.applyAsInt(p, b) ? HF.applyAsInt(p, a) - HF.applyAsInt(p, b) : Long.compare(0, CR.applyAsLong(p << 8 | a, b))).mapToInt(x -> x).toArray() instanceof int[] ord
                        && IntStream.range(0, n - 1).filter(t -> (G[p * 2 * (n - 1) + t] = ord[t]) + (G[p * 2 * (n - 1) + n - 1 + t] = ord[t]) + (pos[p * n + ord[t]] = t) < 0).count() == 0)
                && new int[n] instanceof int[] rk && new long[n] instanceof long[] px && new long[n] instanceof long[] py
                && new int[T + 2] instanceof int[] SK && new int[T + 2] instanceof int[] gp && new int[T + 2] instanceof int[] pv && new int[T + 2] instanceof int[] tidx
                && new long[T + 2] instanceof long[] ar && new long[T + 2] instanceof long[] PMi && new long[][]{ar, new long[T + 2], new long[T + 2]} instanceof long[][] FF
                && (IntBinaryOperator) ((st1, x) -> (Integer) (((st1 >> 8) + (st1 & 255)) >> 1) instanceof Integer mid
                        ? ((st1 >> 8) < (st1 & 255)
                                ? ((Integer) SK[jj[x] * (jj[x] - 1) / 2 + mid] instanceof Integer h
                                        ? ((px[jj[x]] - px[h]) * (py[ii[x]] - py[jj[x]]) - (py[jj[x]] - py[h]) * (px[ii[x]] - px[jj[x]]) > 0 ? ((mid + 1) << 8) | (st1 & 255) : (st1 & ~255) | mid) : 0)
                                : st1)
                        : 0) instanceof IntBinaryOperator bs
                && new long[1] instanceof long[] ans
                && IntStream.range(0, n).allMatch(O -> (oh[0] = O) >= 0
                        && IntStream.range(0, n).filter(p -> SY[p] > SY[O] || (SY[p] == SY[O] && SX[p] > SX[O])).boxed().sorted((a, b) -> Long.compare(0, CR.applyAsLong(O << 8 | a, b))).mapToInt(x -> x).toArray() instanceof int[] P && (Integer) P.length instanceof Integer m
                        && (m < Math.max(2, K - 1) || ((Integer) (m * (m - 1) / 2) instanceof Integer NP
                                && (PMi[NP] = -1000000000000000L) < 0
                                && IntStream.range(0, n).filter(p -> (rk[p] = -1) > 0).count() == 0
                                && IntStream.range(0, m).filter(r -> (rk[P[r]] = r) + (px[r] = SX[P[r]]) + (py[r] = SY[P[r]]) < -5).count() == 0
                                && IntStream.range(1, m).allMatch(j -> (Integer) (j * (j - 1) / 2) instanceof Integer rs && (cnt[0] = 0) == 0
                                        && IntStream.range(P[j] * 2 * (n - 1) + pos[P[j] * n + O] + 1, P[j] * 2 * (n - 1) + pos[P[j] * n + O] + n - 1).filter(t -> (Integer) rk[G[t]] instanceof Integer r && r >= 0 && r < j && (SK[rs + cnt[0]] = r) + (gp[rs + cnt[0]] = rs + r) + (pv[rs + cnt[0]] = cnt[0] == 0 ? NP : rs + cnt[0] - 1) + (cnt[0]++) < -5).count() == 0)
                                && IntStream.range(0, NP).filter(x -> (ar[x] = tri.applyAsInt(P[jj[x]], P[ii[x]]) == 0 ? CR.applyAsLong(O << 8 | P[jj[x]], P[ii[x]]) : -1000000000000000L) < -(1L << 62)).count() == 0
                                && IntStream.range(0, NP).filter(x -> (tidx[x] = (Integer) (bs.applyAsInt(bs.applyAsInt(bs.applyAsInt(bs.applyAsInt(bs.applyAsInt(bs.applyAsInt(bs.applyAsInt(bs.applyAsInt(jj[x], x), x), x), x), x), x), x), x) >> 8) instanceof Integer t ? (t == 0 ? NP : jj[x] * (jj[x] - 1) / 2 + t - 1) : 0) < -5).count() == 0
                                && (IntStream.rangeClosed(4, K).allMatch(c -> FF[c == 4 ? 0 : (c & 1) == 1 ? 1 : 2] instanceof long[] Fo && FF[(c & 1) == 1 ? 2 : 1] instanceof long[] Fn
                                        && IntStream.of(0).peek(zz -> IntStream.range(0, NP).forEach(x -> Fn[x] = ar[x] + PMi[tidx[x]] + ((PMi[x] = Math.max(PMi[pv[x]], Fo[gp[x]])) & 0))).sum() == 0
                                        && (Long) Arrays.stream(Fn, 0, NP).max().getAsLong() instanceof Long mx && (c == K ? (ans[0] = Math.max(ans[0], mx)) >= 0 : mx > 0)) || true)
                                && (K > 3 || (ans[0] = Math.max(ans[0], Arrays.stream(ar, 0, NP).max().getAsLong())) >= 0))))
                ? (ans[0] / 2) + (ans[0] % 2 == 1 ? ".50" : ".00") : "");
    }
}
