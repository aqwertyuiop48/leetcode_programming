import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(
            System.in.readAllBytes() instanceof byte[] raw
            && new long[raw.length / 2 + 4] instanceof long[] nums
            && new long[32] instanceof long[] r
            && IntStream.range(0, raw.length + 1).filter(i -> (r[1] = (i < raw.length ? raw[i] : 32) >= 48 ? r[1] * 10 + (i < raw.length ? raw[i] : 32) - 48 : i > 0 && raw[i - 1] >= 48 ? (nums[(int) r[2]++] = r[1]) * 0 : 0) < 0).count() == 0
            && Integer.valueOf((int) nums[0]) instanceof Integer n
            && Integer.valueOf((int) nums[1]) instanceof Integer m
            && Long.valueOf(nums[2]) instanceof Long C
            && Integer.valueOf(2 * (n + m)) instanceof Integer cnt
            && new long[cnt] instanceof long[] e
            && IntStream.range(0, cnt).filter(j -> (e[j] = nums[3 + j] * 2 + (j >= 2 * n ? 1 : 0)) < 0).count() == 0
            && Arrays.stream(e).sorted().toArray() instanceof long[] es
            && new long[2 * cnt + 2] instanceof long[] kk
            && (r[5] = 1) == 1
            && IntStream.range(0, cnt - 1).allMatch(i ->
                (r[3] ^= 1 + (es[i] & 1)) >= 0
                & ((r[4] = (es[i + 1] >> 1) - (es[i] >> 1)) <= 0
                    || (r[3] == 3
                        ? ((kk[(int) r[5]++] = -C - r[0]) != Long.MIN_VALUE & (kk[(int) r[5]++] = C - r[0]) != Long.MIN_VALUE)
                        : (r[0] += r[3] == 1 ? r[4] : r[3] == 2 ? -r[4] : 0) != Long.MIN_VALUE)))
            && Arrays.stream(kk, 0, (int) r[5]).sorted().toArray() instanceof long[] ks
            && Integer.valueOf((int) IntStream.range(0, ks.length).filter(i -> i == 0 || ks[i] != ks[i - 1]).count()) instanceof Integer M
            && new long[M] instanceof long[] kb
            && (r[6] = 0) == 0
            && IntStream.range(0, ks.length).filter(i -> i == 0 || ks[i] != ks[i - 1]).allMatch(i -> (kb[(int) r[6]++] = ks[i]) == ks[i])
            && new long[M + 3] instanceof long[] fen
            && new long[][]{new long[(M >> 6) + 2], new long[(M >> 12) + 2], new long[(M >> 18) + 2], new long[(M >> 24) + 2]} instanceof long[][] B
            && new LongUnaryOperator[1] instanceof LongUnaryOperator[] FQ
            && (FQ[0] = i -> i > 0 ? fen[(int) i] + FQ[0].applyAsLong(i & (i - 1)) : 0L) != null
            && new LongBinaryOperator[1] instanceof LongBinaryOperator[] FA
            && (FA[0] = (i, w) -> i <= M + 1 ? (fen[(int) i] += w) * 0 + FA[0].applyAsLong(i + (i & -i), w) : 0L) != null
            && new LongBinaryOperator[1] instanceof LongBinaryOperator[] NX
            && (NX[0] = (l, p) -> (p >> 6) >= B[(int) l].length ? -1L
                : (B[(int) l][(int) (p >> 6)] & (-1L << p)) != 0 ? ((p >> 6) << 6) + Long.numberOfTrailingZeros(B[(int) l][(int) (p >> 6)] & (-1L << p))
                : l == 3 ? -1L
                : (r[20] = NX[0].applyAsLong(l + 1, (p >> 6) + 1)) < 0 ? -1L
                : (r[20] << 6) + Long.numberOfTrailingZeros(B[(int) l][(int) r[20]])) != null
            && new LongBinaryOperator[1] instanceof LongBinaryOperator[] PV
            && (PV[0] = (l, p) -> p < 0 ? -1L
                : (B[(int) l][(int) (p >> 6)] & (-1L >>> (63 - p))) != 0 ? ((p >> 6) << 6) + 63 - Long.numberOfLeadingZeros(B[(int) l][(int) (p >> 6)] & (-1L >>> (63 - p)))
                : l == 3 ? -1L
                : (r[21] = PV[0].applyAsLong(l + 1, (p >> 6) - 1)) < 0 ? -1L
                : (r[21] << 6) + 63 - Long.numberOfLeadingZeros(B[(int) l][(int) r[21]])) != null
            && ((LongUnaryOperator) k -> FQ[0].applyAsLong(k + 1) + r[1]) instanceof LongUnaryOperator XF
            && ((LongUnaryOperator) k -> XF.applyAsLong(k) - kb[(int) k] - r[0]) instanceof LongUnaryOperator YF
            && ((LongBinaryOperator) (k, v) -> (r[19] = v - r[1] - FQ[0].applyAsLong(k + 1)) * 0
                + FA[0].applyAsLong(k + 1, r[19]) * 0
                + FA[0].applyAsLong(k + 2, -r[19]) * 0
                + (B[0][(int) (k >> 6)] |= 1L << k) * 0
                + (B[1][(int) (k >> 12)] |= 1L << (k >> 6)) * 0
                + (B[2][(int) (k >> 18)] |= 1L << (k >> 12)) * 0
                + (B[3][(int) (k >> 24)] |= 1L << (k >> 18))) instanceof LongBinaryOperator SET
            && ((LongUnaryOperator) k -> (B[0][(int) (k >> 6)] &= ~(1L << k)) == 0
                ? ((B[1][(int) (k >> 12)] &= ~(1L << (k >> 6))) == 0
                    ? ((B[2][(int) (k >> 18)] &= ~(1L << (k >> 12))) == 0 ? (B[3][(int) (k >> 24)] &= ~(1L << (k >> 18))) : 0L)
                    : 0L)
                : 0L) instanceof LongUnaryOperator CLR
            && ((LongUnaryOperator) v -> (r[22] = Arrays.binarySearch(kb, 0, M, v)) >= 0 ? r[22] : -r[22] - 1) instanceof LongUnaryOperator LB
            && ((LongUnaryOperator) t ->
                (r[5] = LB.applyAsLong(-C - r[0])) * 0
                + (r[6] = LB.applyAsLong(C + 1 - r[0])) * 0
                + (r[7] = PV[0].applyAsLong(0, r[5] - 1)) * 0
                + (r[8] = NX[0].applyAsLong(0, r[6])) * 0
                + (r[9] = (r[15] = NX[0].applyAsLong(0, r[5])) >= r[6] ? -1L : r[15]) * 0
                + (r[10] = r[7] >= 0 ? XF.applyAsLong(r[7]) : -C) * 0
                + (r[11] = r[7] >= 0 ? r[10] + C : 0) * 0
                + (r[13] = r[8] >= 0 ? YF.applyAsLong(r[8]) : -C) * 0
                + (r[12] = r[8] >= 0 ? r[13] + C : 0) * 0) instanceof LongUnaryOperator S3A
            && ((LongUnaryOperator) t ->
                (r[14] = r[9] >= 0 ? 1 : 0) * 0
                + ((r[10] > r[12] || r[11] > r[13])
                    ? (r[14] == 0
                        ? SET.applyAsLong(r[5], r[10]) * 0 + (r[14] = 1)
                        : ((r[10] > XF.applyAsLong(r[9]) || r[11] > YF.applyAsLong(r[9])) ? SET.applyAsLong(r[5], r[10]) * 0 : 0L))
                    : 0L)
                + ((r[12] > r[10] || r[13] > r[11] || (r[10] == r[12] && r[11] == r[13]))
                    ? (r[14] == 0
                        ? SET.applyAsLong(r[6] - 1, r[12]) * 0
                        : (((r[15] = PV[0].applyAsLong(0, r[6] - 1)) >= 0 && (r[12] > XF.applyAsLong(r[15]) || r[13] > YF.applyAsLong(r[15]))) ? SET.applyAsLong(r[6] - 1, r[12]) * 0 : 0L))
                    : 0L)
                + FA[0].applyAsLong(r[5] + 1, t) * 0
                + FA[0].applyAsLong(r[6] + 1, -t) * 0) instanceof LongUnaryOperator S3B
            && ((IntPredicate) z -> (r[15] = PV[0].applyAsLong(0, r[5] - 1)) >= 0 && YF.applyAsLong(r[15]) <= r[16] && CLR.applyAsLong(r[15]) * 0 == 0) instanceof IntPredicate P1
            && ((IntPredicate) z -> (r[15] = NX[0].applyAsLong(0, r[6])) >= 0 && XF.applyAsLong(r[15]) <= r[17] && CLR.applyAsLong(r[15]) * 0 == 0) instanceof IntPredicate P3
            && ((LongUnaryOperator) t ->
                (r[16] = YF.applyAsLong(NX[0].applyAsLong(0, r[5]))) * 0
                + (r[17] = XF.applyAsLong(PV[0].applyAsLong(0, r[6] - 1))) * 0
                + ((P1.test(0) && IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> !P1.test(z)) || true) ? 0L : 1L)
                + ((P3.test(0) && IntStream.range(0, Integer.MAX_VALUE).anyMatch(z -> !P3.test(z)) || true) ? 0L : 1L)) instanceof LongUnaryOperator S3C
            && SET.applyAsLong(LB.applyAsLong(0), 0) >= Long.MIN_VALUE
            && (r[0] = 0) == 0 && (r[3] = 0) == 0 && (r[2] = 0) == 0
            && IntStream.range(0, cnt - 1).allMatch(i ->
                (r[3] ^= 1 + (es[i] & 1)) >= 0
                & ((r[4] = (es[i + 1] >> 1) - (es[i] >> 1)) <= 0 || r[3] == 0
                    || (r[3] == 1
                        ? ((r[1] += r[4]) != Long.MIN_VALUE & (r[0] += r[4]) != Long.MIN_VALUE)
                        : r[3] == 2
                            ? (r[0] -= r[4]) != Long.MIN_VALUE
                            : ((r[2] += r[4]) != Long.MIN_VALUE & S3A.applyAsLong(r[4]) + S3B.applyAsLong(r[4]) + S3C.applyAsLong(r[4]) >= Long.MIN_VALUE))))
            ? String.valueOf(r[2] + XF.applyAsLong(PV[0].applyAsLong(0, M - 1)))
            : "");
    }
}
