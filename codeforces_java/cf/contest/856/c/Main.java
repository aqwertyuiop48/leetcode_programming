import java.math.*;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(System.in.readAllBytes() instanceof byte[] raw && new int[raw.length / 2 + 2] instanceof int[] o && new int[4] instanceof int[] st
                && IntStream.rangeClosed(0, raw.length).map(i -> i < raw.length ? raw[i] : 32).filter(x -> x >= 48 ? ((st[1] = st[1] * 10 + x - 48) | (st[2] = 1)) < 0 : x == 45 ? (st[3] = 1) < 0 : st[2] == 1 && ((o[st[0]++] = st[3] == 1 ? -st[1] : st[1]) | (st[1] = 0) | (st[2] = 0) | (st[3] = 0)) < 0).count() >= 0
                && (Long) 998244353L instanceof Long M && new long[4100] instanceof long[] F && new long[4100] instanceof long[] IF && new int[]{1} instanceof int[] p
                && (F[0] = 1) > 0 && IntStream.range(1, 4100).filter(i -> (F[i] = F[i - 1] * i % M) < 0).count() == 0
                && (IF[4099] = BigInteger.valueOf(F[4099]).modPow(BigInteger.valueOf(M - 2), BigInteger.valueOf(M)).longValue()) > 0
                && IntStream.range(0, 4099).filter(i -> (IF[4098 - i] = IF[4099 - i] * (4099 - i) % M) < 0).count() == 0
                && ((LongBinaryOperator) (x, g) -> g == 0 ? (x == 0 ? 1 : 0) : F[(int) (x + g - 1)] * IF[(int) (g - 1)] % M * IF[(int) x] % M) instanceof LongBinaryOperator H
                && ((BiFunction<int[], Integer, long[]>) (R, cap) -> new long[2][(Math.min(R.length, cap) + 2) * 11] instanceof long[][] w && (w[0][0] = 1) > 0
                        && IntStream.range(0, R.length).filter(i -> IntStream.range(0, (Math.min(i + 1, cap) + 1) * 11).filter(idx -> (w[(i + 1) & 1][idx] = ((idx / 11 > 0 ? w[i & 1][(idx / 11 - 1) * 11 + (idx % 11 - R[i] + 11) % 11] : 0) + (idx / 11 <= i ? w[i & 1][idx / 11 * 11 + (idx % 11 + R[i]) % 11] : 0)) % M) < 0).count() > 0).count() == 0
                        ? w[R.length & 1] : null) instanceof BiFunction<int[], Integer, long[]> dpf
                ? IntStream.range(0, o[0]).mapToObj(tc -> (Integer) o[p[0]] instanceof Integer n && (p[0] += n + 1) > 0
                        && IntStream.range(0, n).filter(i -> Integer.toString(o[p[0] - n + i]).length() % 2 == 1).map(i -> o[p[0] - n + i] % 11).toArray() instanceof int[] A
                        && IntStream.range(0, n).filter(i -> Integer.toString(o[p[0] - n + i]).length() % 2 == 0).map(i -> o[p[0] - n + i] % 11).toArray() instanceof int[] B
                        && (Integer) A.length instanceof Integer m && (Integer) B.length instanceof Integer e && dpf.apply(A, (m + 1) / 2) instanceof long[] F1 && dpf.apply(B, e) instanceof long[] F2
                        ? IntStream.range(0, 11).mapToLong(d1 -> F1[(m + 1) / 2 * 11 + d1] * (F[(m + 1) / 2] * F[m / 2] % M) % M * (IntStream.rangeClosed(0, e).mapToLong(k -> F2[k * 11 + (11 - d1) % 11] * (F[k] * H.applyAsLong(k, m / 2 + 1) % M * F[e - k] % M * H.applyAsLong(e - k, (m + 1) / 2) % M) % M).sum() % M) % M).sum() % M : 0L).map(String::valueOf).collect(Collectors.joining("\n")) : "");
    }
}
