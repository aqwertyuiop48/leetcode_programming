import java.math.BigInteger;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Long) sc.nextLong() instanceof Long k
                && new long[n] instanceof long[] a0 && IntStream.range(0, n).allMatch(i -> (a0[i] = sc.nextLong()) >= 0)
                && (Integer) IntStream.range(0, n).filter(i -> a0[i] > 0).min().getAsInt() instanceof Integer s
                && (Long) LongStream.of(a0).max().getAsLong() instanceof Long mx
                ? (mx >= k ? 0 : (Integer) (n - s) instanceof Integer len && new long[]{1, 1000000000000000000L} instanceof long[] h
                        && ((LongPredicate) (m -> new long[]{1, 0} instanceof long[] st && IntStream.range(0, len).anyMatch(j -> a0[n - 1 - j] > 0 && st[0] >= (k + a0[n - 1 - j] - 1) / a0[n - 1 - j]
                                || (st[1] += a0[n - 1 - j] * st[0]) >= k
                                || (st[0] = st[0] > 4000000000000000000L / (m + j) ? BigInteger.valueOf(st[0]).multiply(BigInteger.valueOf(m + j)).divide(BigInteger.valueOf(j + 1)).min(BigInteger.valueOf(k)).longValue() : st[0] * (m + j) / (j + 1)) >= k && j < len - 1)))
                                instanceof LongPredicate ok
                        && IntStream.range(0, 64).allMatch(z -> h[0] >= h[1] || ((Long) ((h[0] + h[1]) / 2) instanceof Long mid && (ok.test(mid) ? (h[1] = mid) >= 0 : (h[0] = mid + 1) >= 0)))
                        ? h[0] : "") : "");
    }
}
