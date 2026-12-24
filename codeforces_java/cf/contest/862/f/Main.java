import java.util.*;
import java.util.function.*;
import java.util.stream.*;
public class Main {
public static void main(String[] args) throws Exception {
System.out.print(
System.in.readAllBytes() instanceof byte[] raw
&& Integer.valueOf(raw.length) instanceof Integer rl
&& IntStream.range(0, rl).filter(i -> raw[i] > 32 && (i == 0 || raw[i - 1] <= 32)).toArray() instanceof int[] ts
&& IntStream.range(0, rl).filter(i -> raw[i] > 32 && (i + 1 == rl || raw[i + 1] <= 32)).map(i -> i + 1).toArray() instanceof int[] te
&& ((IntUnaryOperator) (k -> IntStream.range(ts[k], te[k]).reduce(0, (x, i) -> x * 10 + raw[i] - 48))) instanceof IntUnaryOperator pi
&& Integer.valueOf(pi.applyAsInt(0)) instanceof Integer n
&& Integer.valueOf(pi.applyAsInt(1)) instanceof Integer qn
&& new byte[n][] instanceof byte[][] strs
&& IntStream.range(0, n).map(i -> (strs[i] = Arrays.copyOfRange(raw, ts[2 + i], te[2 + i])).length).sum() >= 0
&& Integer.valueOf(48) instanceof Integer K
&& Integer.valueOf(IntStream.range(0, n).map(i -> te[2 + i] - ts[2 + i]).sum() + IntStream.range(0, qn).filter(qi -> raw[ts[2 + n + 3 * qi]] == 50).map(qi -> te[4 + n + 3 * qi] - ts[4 + n + 3 * qi]).sum()) instanceof Integer tl
&& Integer.valueOf(Math.min(n, tl / K + 2)) instanceof Integer Mx
&& new int[Mx * Mx] instanceof int[] AT
&& Integer.valueOf(((n - 1) >> 6) + 1) instanceof Integer nbw
&& Integer.valueOf(Integer.highestOneBit(2 * nbw - 1)) instanceof Integer T
&& Integer.valueOf(2 * T) instanceof Integer T2
&& Integer.valueOf(Integer.numberOfTrailingZeros(T)) instanceof Integer LG
&& Integer.valueOf(Integer.highestOneBit(2 * n - 1)) instanceof Integer M
&& new long[K * T] instanceof long[] W
&& new int[K * T2] instanceof int[] P
&& new int[K * T2] instanceof int[] S
&& new int[K * T2] instanceof int[] B
&& new int[4 * M] instanceof int[] TT
&& new int[n + 1] instanceof int[] BP
&& new int[n + 1] instanceof int[] SH
&& new int[n + 1] instanceof int[] SS
&& new int[n + 1] instanceof int[] hv
&& new int[32] instanceof int[] q
&& new LongBinaryOperator[1] instanceof LongBinaryOperator[] lrH
&& (lrH[0] = (w, c) -> w == 0 ? c : lrH[0].applyAsLong(w & (w << 1), c + 1)) != null
&& ((LongToIntFunction) (w -> w == -1L ? 64 : (int) lrH[0].applyAsLong(w, 0))) instanceof LongToIntFunction lrw
&& ((IntBinaryOperator) ((v, j) -> Long.valueOf(W[v * T + j]) instanceof Long w
    && ((P[v * T2 + T + j] = Long.numberOfTrailingZeros(~w)) & 0) == 0
    && ((S[v * T2 + T + j] = Long.numberOfLeadingZeros(~w)) & 0) == 0
    && ((B[v * T2 + T + j] = lrw.applyAsInt(w)) & 0) == 0 ? 0 : 0)) instanceof IntBinaryOperator lf
&& ((IntBinaryOperator) ((base, node) -> Integer.valueOf(64 << (LG - 1 - (31 - Integer.numberOfLeadingZeros(node)))) instanceof Integer cl
    && Integer.valueOf(base + 2 * node) instanceof Integer l
    && ((P[base + node] = P[l] == cl ? cl + P[l + 1] : P[l]) & 0) == 0
    && ((S[base + node] = S[l + 1] == cl ? cl + S[l] : S[l + 1]) & 0) == 0
    && ((B[base + node] = Math.max(Math.max(B[l], B[l + 1]), S[l] + P[l + 1])) & 0) == 0 ? 0 : 0)) instanceof IntBinaryOperator pull
&& new IntBinaryOperator[1] instanceof IntBinaryOperator[] upH
&& (upH[0] = (base, node) -> node < 1 ? 0 : pull.applyAsInt(base, node) + upH[0].applyAsInt(base, node >> 1)) != null
&& ((IntBinaryOperator) ((v, pos) -> Integer.valueOf(v * T + (pos >> 6)) instanceof Integer iw
    && ((W[iw] = q[15] == 1 ? W[iw] | (1L << (pos & 63)) : W[iw] & ~(1L << (pos & 63))) & 0L) == 0
    && lf.applyAsInt(v, pos >> 6) == 0
    && upH[0].applyAsInt(v * T2, (T + (pos >> 6)) >> 1) == 0 ? 0 : 0)) instanceof IntBinaryOperator setBit
&& new IntBinaryOperator[1] instanceof IntBinaryOperator[] upmH
&& (upmH[0] = (base, node) -> node < 1 ? 0 : ((TT[base + node] = Math.max(TT[base + 2 * node], TT[base + 2 * node + 1])) & 0) + upmH[0].applyAsInt(base, node >> 1)) != null
&& ((IntBinaryOperator) ((base, pos) -> ((TT[base + M + pos] = q[16]) & 0) + upmH[0].applyAsInt(base, (M + pos) >> 1))) instanceof IntBinaryOperator setMx
&& new IntBinaryOperator[1] instanceof IntBinaryOperator[] qmH
&& (qmH[0] = (l, r) -> l >= r ? q[8]
    : (((l & 1) == 1 ? ((q[8] = Math.max(q[8], TT[q[9] + l])) & 0) : 0)
    + ((r & 1) == 1 ? ((q[8] = Math.max(q[8], TT[q[9] + r - 1])) & 0) : 0)) * 0
    + qmH[0].applyAsInt((l + (l & 1)) >> 1, r >> 1)) != null
&& ((ToIntBiFunction<byte[], byte[]>) ((a, b) -> IntStream.range(0, Math.min(a.length, b.length)).filter(i -> a[i] != b[i]).findFirst().orElse(Math.min(a.length, b.length)))) instanceof ToIntBiFunction<byte[], byte[]> lcp
&& IntStream.range(0, n - 1).map(i -> (hv[i] = lcp.applyAsInt(strs[i], strs[i + 1]))).sum() >= 0
&& IntStream.range(0, n).map(i -> (TT[M + i] = strs[i].length) & 0).sum() == 0
&& IntStream.range(0, n - 1).map(i -> (TT[2 * M + M + i] = hv[i]) & 0).sum() == 0
&& IntStream.range(1, M).map(i -> ((TT[M - i] = Math.max(TT[2 * (M - i)], TT[2 * (M - i) + 1])) & 0)
    + ((TT[2 * M + M - i] = Math.max(TT[2 * M + 2 * (M - i)], TT[2 * M + 2 * (M - i) + 1])) & 0)).sum() == 0
&& IntStream.range(0, n - 1).map(i -> IntStream.rangeClosed(1, Math.min(hv[i], K - 1)).map(v -> (int) ((W[v * T + (i >> 6)] |= 1L << (i & 63)) & 0)).sum()).sum() == 0
&& IntStream.range(1, K).map(v -> IntStream.range(0, T).map(j -> lf.applyAsInt(v, j)).sum()).sum() == 0
&& IntStream.range(1, K).map(v -> IntStream.range(1, T).map(i -> pull.applyAsInt(v * T2, T - i)).sum()).sum() == 0
&& IntStream.range(0, n - 1).filter(i -> hv[i] >= K).map(i -> (BP[q[14]++] = i) & 0).sum() == 0
&& ((IntUnaryOperator) (x -> Integer.valueOf(Arrays.binarySearch(BP, 0, q[14], x)) instanceof Integer r ? (r < 0 ? -r - 1 : r) : 0)) instanceof IntUnaryOperator lb
&& ((IntUnaryOperator) (pos -> Integer.valueOf(lb.applyAsInt(pos)) instanceof Integer i
    && IntStream.range(0, 1).peek(z -> System.arraycopy(BP, i, BP, i + 1, q[14] - i)).sum() == 0
    && ((BP[i] = pos) & 0) == 0 && ((q[14]++) & 0) == 0 ? 0 : 0)) instanceof IntUnaryOperator ins
&& ((IntUnaryOperator) (pos -> Integer.valueOf(lb.applyAsInt(pos)) instanceof Integer i
    && IntStream.range(0, 1).peek(z -> System.arraycopy(BP, i + 1, BP, i, q[14] - i - 1)).sum() == 0
    && ((q[14]--) & 0) == 0 ? 0 : 0)) instanceof IntUnaryOperator del
&& ((IntBinaryOperator) ((pos, nh) -> Integer.valueOf(hv[pos]) instanceof Integer old
    && ((q[15] = nh > old ? 1 : 0) & 0) == 0
    && IntStream.rangeClosed(Math.min(old, nh) + 1, Math.min(Math.max(old, nh), K - 1)).map(v -> setBit.applyAsInt(v, pos)).sum() == 0
    && (((old >= K) != (nh >= K)) ? (nh >= K ? ins.applyAsInt(pos) : del.applyAsInt(pos)) : 0) == 0
    && ((old >= K || nh >= K) ? ((q[19] = 0) & 0) + ((q[20] = 0) & 0) : 0) == 0
    && ((hv[pos] = nh) & 0) == 0 && ((q[16] = nh) & 0) == 0
    && setMx.applyAsInt(2 * M, pos) == 0 ? 0 : 0)) instanceof IntBinaryOperator chg
&& ((LongToIntFunction) (w -> ((q[1] = Math.max(q[1], Math.max(lrw.applyAsInt(w), q[0] + Long.numberOfTrailingZeros(~w)))) & 0)
    + ((q[0] = w == -1L ? q[0] + 64 : Long.numberOfLeadingZeros(~w)) & 0))) instanceof LongToIntFunction apL
&& ((LongToIntFunction) (w -> ((q[3] = Math.max(q[3], Math.max(lrw.applyAsInt(w), Long.numberOfLeadingZeros(~w) + q[2]))) & 0)
    + ((q[2] = w == -1L ? q[2] + 64 : Long.numberOfTrailingZeros(~w)) & 0))) instanceof LongToIntFunction apR
&& ((IntBinaryOperator) ((i, len) -> ((q[1] = Math.max(q[1], Math.max(B[i], q[0] + P[i]))) & 0)
    + ((q[0] = P[i] == len ? q[0] + len : S[i]) & 0))) instanceof IntBinaryOperator aL
&& ((IntBinaryOperator) ((i, len) -> ((q[3] = Math.max(q[3], Math.max(B[i], S[i] + q[2]))) & 0)
    + ((q[2] = P[i] == len ? len + q[2] : P[i]) & 0))) instanceof IntBinaryOperator aR
&& new IntBinaryOperator[1] instanceof IntBinaryOperator[] qlH
&& (qlH[0] = (l, r) -> l >= r ? 0
    : ((l & 1) == 1 ? aL.applyAsInt(q[4] + l, q[5]) : 0)
    + ((r & 1) == 1 ? aR.applyAsInt(q[4] + r - 1, q[5]) : 0)
    + ((q[5] <<= 1) & 0)
    + qlH[0].applyAsInt((l + (l & 1)) >> 1, r >> 1)) != null
&& ((IntUnaryOperator) (v -> (q[6] >> 6) - (q[7] >> 6) == 0
    ? lrw.applyAsInt(W[v * T + (q[6] >> 6)] & (-1L << (q[6] & 63)) & (-1L >>> (63 - (q[7] & 63))))
    : (((q[0] = 0) & 0) + ((q[1] = 0) & 0) + ((q[2] = 0) & 0) + ((q[3] = 0) & 0) + ((q[4] = v * T2) & 0) + ((q[5] = 64) & 0)
    + apL.applyAsInt(W[v * T + (q[6] >> 6)] & (-1L << (q[6] & 63))) + apR.applyAsInt(W[v * T + (q[7] >> 6)] & (-1L >>> (63 - (q[7] & 63))))
    + qlH[0].applyAsInt(T + (q[6] >> 6) + 1, T + (q[7] >> 6))) * 0
    + Math.max(q[1], Math.max(q[3], q[0] + q[2])))) instanceof IntUnaryOperator f
&& ((IntUnaryOperator) (v -> (Math.min(B[v * T2 + 1], q[7] - q[6] + 1) + 1) * v > q[13]
    ? ((q[13] = Math.max(q[13], (f.applyAsInt(v) + 1) * v)) & 0) : 0)) instanceof IntUnaryOperator sm
&& new IntBinaryOperator[1] instanceof IntBinaryOperator[] popH
&& (popH[0] = (h, e) -> q[10] > 0 && SH[q[10] - 1] >= h
    ? ((q[13] = Math.max(q[13], (e - SS[q[10] - 1] + 2) * SH[q[10] - 1])) & 0)
    + ((q[12] = SS[q[10] - 1]) & 0) + ((q[10]--) & 0) + popH[0].applyAsInt(h, e) : 0) != null
&& ((IntUnaryOperator) (i -> ((q[21] = 1 << 30) & 0) + ((q[22] = 1) & 0)
    + (int) IntStream.range(i, q[14]).mapToLong(j -> ((q[21] = Math.min(q[21], hv[BP[j]])) & 0)
        + ((q[22] = BP[j] - BP[i] == j - i ? q[22] : 0) & 0)
        + ((AT[i * Mx + j] = Math.max(Math.max(j > i ? AT[i * Mx + j - 1] : 0, i + 1 < q[14] && j > i ? AT[(i + 1) * Mx + j] : 0), q[22] == 1 ? (j - i + 2) * q[21] : 0)) & 0)).sum())) instanceof IntUnaryOperator rb
&& ((IntUnaryOperator) (z -> (q[19] == 0 && (long) (q[20] += q[24] - q[23]) * 2 >= (long) q[14] * q[14]
        ? IntStream.range(0, q[14]).map(t -> rb.applyAsInt(q[14] - 1 - t)).sum() + ((q[19] = 1) & 0) + ((q[20] = 0) & 0) : 0)
    + (q[19] == 1 ? ((q[13] = Math.max(q[13], AT[q[23] * Mx + q[24] - 1])) & 0)
        : ((q[10] = 0) & 0) + ((q[11] = -5) & 0)
        + (int) IntStream.range(q[23], q[24]).mapToLong(k -> (BP[k] != q[11] + 1 ? popH[0].applyAsInt(0, q[11]) : 0)
    + (q[10] > 0 && SH[q[10] - 1] == hv[BP[k]] ? 0
        : ((q[12] = BP[k]) & 0)
        + (q[10] > 0 && SH[q[10] - 1] > hv[BP[k]] ? popH[0].applyAsInt(hv[BP[k]], BP[k] - 1) : 0)
        + ((SH[q[10]] = hv[BP[k]]) & 0) + ((SS[q[10]] = q[12]) & 0) + ((q[10]++) & 0))
    + ((q[11] = BP[k]) & 0)).sum()
        + popH[0].applyAsInt(0, q[11])))) instanceof IntUnaryOperator bigp
&& ((IntBinaryOperator) ((a, b) -> ((q[13] = ((q[8] = 0) & 0) + ((q[9] = 0) & 0) + qmH[0].applyAsInt(a + M, b + M + 1)) & 0)
    + (b > a
        ? ((q[6] = a) & 0) + ((q[7] = b - 1) & 0) + ((q[8] = 0) & 0) + ((q[9] = 2 * M) & 0)
        + ((q[17] = qmH[0].applyAsInt(a + M, b + M)) & 0)
        + (q[17] >= K ? ((q[23] = lb.applyAsInt(a)) & 0) + ((q[24] = lb.applyAsInt(b)) & 0) + bigp.applyAsInt(0) : 0)
        + ((q[18] = Math.min(q[17], K - 1)) & 0)
        + (int) IntStream.range(0, q[18]).asLongStream().map(i -> sm.applyAsInt(q[18] - (int) i)).sum()
        : 0)
    + q[13])) instanceof IntBinaryOperator ans
&& new StringBuilder() instanceof StringBuilder sb
&& IntStream.range(0, qn).map(qi -> Integer.valueOf(2 + n + 3 * qi) instanceof Integer tk
    ? (raw[ts[tk]] == 49
        ? (sb.append(ans.applyAsInt(pi.applyAsInt(tk + 1) - 1, pi.applyAsInt(tk + 2) - 1)).append('\n').length() & 0)
        : (Arrays.copyOfRange(raw, ts[tk + 2], te[tk + 2]) instanceof byte[] nb && Integer.valueOf(pi.applyAsInt(tk + 1) - 1) instanceof Integer x
            && ((strs[x] = nb) != null) && ((q[16] = nb.length) & 0) == 0 && setMx.applyAsInt(0, x) == 0
            && (x > 0 ? chg.applyAsInt(x - 1, lcp.applyAsInt(strs[x - 1], strs[x])) : 0) == 0
            && (x < n - 1 ? chg.applyAsInt(x, lcp.applyAsInt(strs[x], strs[x + 1])) : 0) == 0 ? 0 : 0))
    : 0).sum() == 0
? sb.toString() : "");
}
}
