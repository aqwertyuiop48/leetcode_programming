import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 8] instanceof int[] o && new int[4] instanceof int[] ps
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((ps[1] = ps[1] * 10 + x - 48) | (ps[2] = 1)) < 0 : x == 45 ? (ps[3] = 1) < 0 : ps[2] == 1 && ((o[ps[0]++] = ps[3] == 1 ? -ps[1] : ps[1]) | (ps[1] = 0) | (ps[2] = 0) | (ps[3] = 0)) < 0).count() >= 0
                && (Integer) o[0] instanceof Integer n && IntStream.range(0, n).map(i -> o[1 + i]).sorted().distinct().toArray() instanceof int[] a
                && new int[33][4] instanceof int[][] f && (Long) 4000000000000000000L instanceof Long INF
                && ((IntUnaryOperator) v -> v ^ (v >> 31)) instanceof IntUnaryOperator fix
                && new LongUnaryOperator[1] instanceof LongUnaryOperator[] sv && new IntToLongFunction[1] instanceof IntToLongFunction[] cr
                && ((cr[0] = bit -> bit < 0 ? 0L : (f[bit + 1] instanceof int[] g && (Integer) fix.applyAsInt(Arrays.binarySearch(a, g[0], g[1], ((a[g[0]] >> (bit + 1)) << (bit + 1)) | (1 << bit))) instanceof Integer m1 && (Integer) fix.applyAsInt(Arrays.binarySearch(a, g[2], g[3], ((a[g[2]] >> (bit + 1)) << (bit + 1)) | (1 << bit))) instanceof Integer m2)
                        ? ((g[1] - g[0] == 1 && g[3] - g[2] == 1) ? (long) ((a[g[0]] ^ a[g[2]]) & ((1 << (bit + 1)) - 1))
                        : ((m1 > g[0] && m2 > g[2]) || (g[1] > m1 && g[3] > m2))
                        ? Math.min((m1 > g[0] && m2 > g[2]) ? (((f[bit][0] = g[0]) + (f[bit][1] = m1) + (f[bit][2] = g[2]) + (f[bit][3] = m2)) * 0 + cr[0].applyAsLong(bit - 1)) : INF, (g[1] > m1 && g[3] > m2) ? (((f[bit][0] = m1) + (f[bit][1] = g[1]) + (f[bit][2] = m2) + (f[bit][3] = g[3])) * 0 + cr[0].applyAsLong(bit - 1)) : INF)
                        : (1L << bit) + (((f[bit][0] = g[0]) + (f[bit][1] = g[1]) + (f[bit][2] = g[2]) + (f[bit][3] = g[3])) * 0 + cr[0].applyAsLong(bit - 1))) : 0L) instanceof IntToLongFunction)
                && ((sv[0] = p -> (Integer) ((int) (p >>> 40) - 1) instanceof Integer bit && (Integer) (int) ((p >>> 20) & 0xFFFFF) instanceof Integer l && (Integer) (int) (p & 0xFFFFF) instanceof Integer r
                        ? ((bit < 0 || r - l <= 1) ? 0L : (Integer) fix.applyAsInt(Arrays.binarySearch(a, l, r, ((a[l] >> (bit + 1)) << (bit + 1)) | (1 << bit))) instanceof Integer m
                        ? ((m - l == 0 || m - r == 0) ? sv[0].applyAsLong(((long) bit << 40) | ((long) l << 20) | r)
                        : (1L << bit) + (((f[bit][0] = l) + (f[bit][1] = m) + (f[bit][2] = m) + (f[bit][3] = r)) * 0 + cr[0].applyAsLong(bit - 1)) + sv[0].applyAsLong(((long) bit << 40) | ((long) l << 20) | m) + sv[0].applyAsLong(((long) bit << 40) | ((long) m << 20) | r)) : 0L) : 0L) instanceof LongUnaryOperator)
                ? (Object) sv[0].applyAsLong((30L << 40) | a.length) : "");
    }
}
