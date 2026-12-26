import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && (Integer) o[1] instanceof Integer k && (Integer) Integer.MAX_VALUE instanceof Integer INF
                && new int[n * k] instanceof int[] rk && new long[]{-1, 0} instanceof long[] lb
                && IntStream.range(0, n * k).mapToLong(x -> ((long) (x % k) << 50) | ((long) o[2 + x] << 20) | x).sorted().toArray() instanceof long[] srt
                && IntStream.range(0, n * k).mapToLong(p -> (lb[0] != srt[p] >> 20 ? (lb[1] = p - (srt[p] >> 50) * n) + (lb[0] = srt[p] >> 20) : 0) * 0 + (rk[(int) (srt[p] & 1048575)] = (int) lb[1])).sum() >= 0
                && new long[2 * k][n / 64 + 4] instanceof long[][] W0 && new long[2 * k][n / 4096 + 4] instanceof long[][] W1 && new long[2 * k] instanceof long[] W2
                && new int[2 * k][n + 2] instanceof int[][] own && new int[n * k] instanceof int[] mn && new int[n * k] instanceof int[] mx && new int[n] instanceof int[] sz
                && ((IntBinaryOperator) (b, idx) -> (idx << 6) + Long.numberOfTrailingZeros(W0[b][idx])) instanceof IntBinaryOperator D0
                && ((IntBinaryOperator) (b, i1) -> D0.applyAsInt(b, (i1 << 6) + Long.numberOfTrailingZeros(W1[b][i1]))) instanceof IntBinaryOperator D1
                && ((IntBinaryOperator) (b, r2) -> (W2[b] & (-1L << r2)) == 0 ? -1 : D1.applyAsInt(b, Long.numberOfTrailingZeros(W2[b] & (-1L << r2)))) instanceof IntBinaryOperator S2
                && ((IntBinaryOperator) (b, r1) -> (W1[b][r1 >> 6] & (-1L << r1)) != 0 ? D0.applyAsInt(b, ((r1 >> 6) << 6) + Long.numberOfTrailingZeros(W1[b][r1 >> 6] & (-1L << r1))) : S2.applyAsInt(b, (r1 >> 6) + 1)) instanceof IntBinaryOperator S1
                && ((IntBinaryOperator) (b, r) -> (W0[b][r >> 6] & (-1L << r)) != 0 ? ((r >> 6) << 6) + Long.numberOfTrailingZeros(W0[b][r >> 6] & (-1L << r)) : S1.applyAsInt(b, (r >> 6) + 1)) instanceof IntBinaryOperator S0
                && ((IntBinaryOperator) (b, idx) -> (idx << 6) + 63 - Long.numberOfLeadingZeros(W0[b][idx])) instanceof IntBinaryOperator E0
                && ((IntBinaryOperator) (b, i1) -> E0.applyAsInt(b, (i1 << 6) + 63 - Long.numberOfLeadingZeros(W1[b][i1]))) instanceof IntBinaryOperator E1
                && ((IntBinaryOperator) (b, r2) -> r2 < 0 || (W2[b] & (-1L >>> (63 - r2))) == 0 ? -1 : E1.applyAsInt(b, 63 - Long.numberOfLeadingZeros(W2[b] & (-1L >>> (63 - r2))))) instanceof IntBinaryOperator P2
                && ((IntBinaryOperator) (b, r1) -> r1 < 0 ? -1 : (W1[b][r1 >> 6] & (-1L >>> (63 - r1))) != 0 ? E0.applyAsInt(b, ((r1 >> 6) << 6) + 63 - Long.numberOfLeadingZeros(W1[b][r1 >> 6] & (-1L >>> (63 - r1)))) : P2.applyAsInt(b, (r1 >> 6) - 1)) instanceof IntBinaryOperator P1
                && ((IntBinaryOperator) (b, r) -> r < 0 ? -1 : (W0[b][r >> 6] & (-1L >>> (63 - r))) != 0 ? ((r >> 6) << 6) + 63 - Long.numberOfLeadingZeros(W0[b][r >> 6] & (-1L >>> (63 - r))) : P1.applyAsInt(b, (r >> 6) - 1)) instanceof IntBinaryOperator P0
                && ((IntBinaryOperator) (b, r) -> (int) (((W0[b][r >> 6] |= 1L << r) | (W1[b][r >> 12] |= 1L << (r >> 6)) | (W2[b] |= 1L << (r >> 12))) & 0)) instanceof IntBinaryOperator setb
                && ((IntBinaryOperator) (b, r) -> (W0[b][r >> 6] &= ~(1L << r)) != 0 ? 0 : (W1[b][r >> 12] &= ~(1L << (r >> 6))) != 0 ? 0 : (int) ((W2[b] &= ~(1L << (r >> 12))) & 0)) instanceof IntBinaryOperator clrb
                && new int[1] instanceof int[] cs && new int[3] instanceof int[] rr && new StringBuilder() instanceof StringBuilder sb
                && IntStream.range(0, n).allMatch(i -> (rr[0] = Integer.MIN_VALUE) < 0 && (rr[1] = INF) > 0 && (sz[i] = 1) > 0
                        && IntStream.range(0, k).filter(j -> ((mn[i * k + j] = mx[i * k + j] = rk[i * k + j]) < 0) | ((rr[2] = S0.applyAsInt(j, rk[i * k + j] + 1)) < -1)
                                | ((rr[0] = Math.max(rr[0], rr[2] < 0 ? INF : mn[own[j][rr[2]] * k])) < -1) | ((rr[2] = P0.applyAsInt(k + j, rk[i * k + j] - 1)) < -1)
                                | ((rr[1] = Math.min(rr[1], rr[2] < 0 ? -1 : mn[own[k + j][rr[2]] * k])) < -2)).count() >= 0
                        && ((cs[0] = S0.applyAsInt(0, rr[1] + 1)) >= 0 && cs[0] < rr[0]
                                ? IntStream.range(0, n + 1).anyMatch(z -> !(cs[0] >= 0 && cs[0] < rr[0] && (Integer) own[0][cs[0]] instanceof Integer c
                                        && IntStream.range(0, k).map(j -> (mn[i * k + j] = Math.min(mn[i * k + j], mn[c * k + j])) + (mx[i * k + j] = Math.max(mx[i * k + j], mx[c * k + j])) + clrb.applyAsInt(j, mn[c * k + j]) + clrb.applyAsInt(k + j, mx[c * k + j])).sum() >= 0
                                        && (sz[i] += sz[c]) > 0 && (cs[0] = S0.applyAsInt(0, mn[c * k] + 1)) > Integer.MIN_VALUE)) || true
                                : true)
                        && IntStream.range(0, k).map(j -> setb.applyAsInt(j, mn[i * k + j]) + setb.applyAsInt(k + j, mx[i * k + j]) + (own[j][mn[i * k + j]] = i) + (own[k + j][mx[i * k + j]] = i)).sum() >= 0
                        && sb.append(sz[own[0][P0.applyAsInt(0, n)]]).append('\n') != null)
                ? sb : "");
    }
}
