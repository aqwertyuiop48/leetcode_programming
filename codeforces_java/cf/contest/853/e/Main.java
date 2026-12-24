import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new long[raw.length / 2 + 2] instanceof long[] o && new long[4] instanceof long[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) + (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[(int) st[0]++] = st[3] == 1 ? -st[1] : st[1]) + (st[1] = 0) + (st[2] = 0) + (st[3] = 0)) < 0).count() >= 0
                && (Integer) (int) o[0] instanceof Integer k && (Integer) (int) o[1] instanceof Integer n && (Integer) (int) o[2] instanceof Integer q && (Integer) (3 + 2 * k) instanceof Integer F0 && (Integer) (F0 + 3 * n) instanceof Integer Q0
                && IntStream.range(0, k).mapToObj(i -> (o[3 + 2 * i] < 0 || (o[3 + 2 * i] == 0 && o[4 + 2 * i] < 0)) ? new long[]{-o[3 + 2 * i], -o[4 + 2 * i]} : new long[]{o[3 + 2 * i], o[4 + 2 * i]}).sorted((a, b) -> Long.compare(0, a[0] * b[1] - a[1] * b[0])).toArray(long[][]::new) instanceof long[][] vs
                && new long[k + 1] instanceof long[] SX && new long[k + 1] instanceof long[] SY && IntStream.range(0, k).allMatch(i -> (SX[i + 1] = SX[i] + vs[i][0]) + (SY[i + 1] = SY[i] + vs[i][1]) > Long.MIN_VALUE)
                && (Long) SX[k] instanceof Long TX && (Long) SY[k] instanceof Long TY
                && (Integer) IntStream.range(0, k).filter(i -> vs[i][0] > 0).max().getAsInt() instanceof Integer lastNV
                && IntStream.range(0, n).mapToLong(i -> ((o[F0 + 3 * i] + 1073741824L) << 20) | i).sorted().toArray() instanceof long[] fk
                && Arrays.stream(fk).map(v -> (v >> 20) - 1073741824L).toArray() instanceof long[] FX
                && Arrays.stream(fk).map(v -> o[F0 + 3 * (int) (v & 1048575) + 1]).toArray() instanceof long[] FY
                && Arrays.stream(fk).map(v -> o[F0 + 3 * (int) (v & 1048575) + 2]).toArray() instanceof long[] FA
                && Arrays.stream(FX).map(v -> 2 * v).toArray() instanceof long[] FX2 && (LongUnaryOperator) (v -> -Arrays.binarySearch(FX2, 2 * v - 1) - 1) instanceof LongUnaryOperator lbX
                && new long[q] instanceof long[] ans && new long[4 * q] instanceof long[] EX && new long[4 * q] instanceof long[] EC
                && IntStream.range(0, k).filter(l -> vs[l][0] > 0).allMatch(l -> (Long) vs[l][0] instanceof Long vx && (Long) vs[l][1] instanceof Long vy
                        && IntStream.range(0, n).mapToLong(i -> vx * FY[i] - vy * FX[i]).sorted().toArray() instanceof long[] kl
                        && Arrays.stream(kl).map(v -> 2 * v).toArray() instanceof long[] kl2 && (LongUnaryOperator) (v -> -Arrays.binarySearch(kl2, 2 * v - 1) - 1) instanceof LongUnaryOperator lbK
                        && IntStream.range(0, n).map(i -> (int) lbK.applyAsLong(vx * FY[i] - vy * FX[i])).toArray() instanceof int[] pos
                        && new long[n + 2] instanceof long[] bit
                        && new IntToLongFunction[1] instanceof IntToLongFunction[] pref && (pref[0] = r -> r == 0 ? 0L : bit[r] + pref[0].applyAsLong(r & (r - 1))) != null && new LongBinaryOperator[1] instanceof LongBinaryOperator[] addh && (addh[0] = (i, w) -> i > n ? 0L : (bit[(int) i] += w) * 0L + addh[0].applyAsLong(i + (i & -i), w)) != null
                        && IntStream.range(0, q).allMatch(j -> (Long) o[Q0 + 3 * j] instanceof Long px && (Long) o[Q0 + 3 * j + 1] instanceof Long py && (Long) o[Q0 + 3 * j + 2] instanceof Long t
                                && (Long) (px + t * (TX - 2 * SX[l + 1])) instanceof Long xaU && (Long) (py + t * (TY - 2 * SY[l + 1])) instanceof Long yaU
                                && (Long) (px + t * (2 * SX[l] - TX)) instanceof Long xaL && (Long) (py + t * (2 * SY[l] - TY)) instanceof Long yaL
                                && (EX[4 * j] = xaU + 2 * t * vx + (l == 0 ? 1 : 0)) + (EC[4 * j] = vx * yaU - vy * xaU) + (EX[4 * j + 1] = xaU) + (EC[4 * j + 1] = vx * yaU - vy * xaU)
                                + (EX[4 * j + 2] = xaL + 2 * t * vx + (l == lastNV ? 1 : 0)) + (EC[4 * j + 2] = vx * yaL - vy * xaL - 1) + (EX[4 * j + 3] = xaL) + (EC[4 * j + 3] = vx * yaL - vy * xaL - 1) > Long.MIN_VALUE)
                        && IntStream.range(0, 4 * q).mapToLong(e -> (lbX.applyAsLong(EX[e]) << 20) | e).sorted().toArray() instanceof long[] sev
                        && new int[1] instanceof int[] ptr
                        && IntStream.range(0, 4 * q).allMatch(z -> (Integer) (int) (sev[z] & 1048575) instanceof Integer e && (Integer) (int) (sev[z] >> 20) instanceof Integer cn
                                && IntStream.range(ptr[0], cn).allMatch(pi -> addh[0].applyAsLong(pos[pi] + 1, FA[pi]) == 0L) && (ptr[0] = Math.max(ptr[0], cn)) >= 0
                                && (Integer) (int) lbK.applyAsLong(EC[e] + 1) instanceof Integer idx2 && (ans[e >> 2] += ((e & 3) == 0 || (e & 3) == 3 ? 1 : -1) * pref[0].applyAsLong(idx2)) > Long.MIN_VALUE))
                ? Arrays.stream(ans).mapToObj(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
