import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToInt(Integer::parseInt).toArray() instanceof int[] v
            && Long.valueOf(998244353L) instanceof Long M
            && new long[5001] instanceof long[] fact
            && new long[5001] instanceof long[] inv
            && (fact[0] = 1) == 1
            && IntStream.rangeClosed(1, 5000).filter(i -> (fact[i] = fact[i - 1] * i % M) >= 0).count() >= 0
            && (inv[5000] = java.math.BigInteger.valueOf(fact[5000]).modInverse(java.math.BigInteger.valueOf(M)).longValue()) > 0
            && IntStream.range(0, 5000).map(i -> 5000 - i).filter(i -> (inv[i - 1] = inv[i] * i % M) >= 0).count() >= 0
            && ((java.util.function.IntBinaryOperator) (x, y) -> (int) IntStream.rangeClosed(0, Math.min(x, y)).mapToLong(k -> fact[x] * inv[k] % M * inv[x - k] % M * (fact[y] * inv[k] % M * inv[y - k] % M) % M * fact[k] % M).reduce(0L, (p, q) -> (p + q) % M)) instanceof java.util.function.IntBinaryOperator f
            ? String.valueOf((long) f.applyAsInt(v[0], v[1]) * f.applyAsInt(v[1], v[2]) % M * f.applyAsInt(v[0], v[2]) % M)
            : "");
    }
}
