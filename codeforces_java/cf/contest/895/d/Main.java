import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(new String(System.in.readAllBytes()).trim().split("\\s+") instanceof String[] ss && ss[0].getBytes() instanceof byte[] ab && ss[1].getBytes() instanceof byte[] bb
            && Integer.valueOf(ab.length) instanceof Integer n && Long.valueOf(1000000007L) instanceof Long M
            && new long[n + 2] instanceof long[] fact && (fact[0] = 1) > 0 && IntStream.rangeClosed(1, n).filter(i -> (fact[i] = fact[i - 1] * i % M) < 0).count() >= 0
            && new long[n + 2] instanceof long[] inv && (inv[1] = 1) > 0 && IntStream.rangeClosed(2, n).filter(i -> (inv[i] = (M - M / i) * inv[(int) (M % i)] % M) < 0).count() >= 0
            && new int[26] instanceof int[] cnt0 && IntStream.range(0, n).filter(i -> cnt0[ab[i] - 97]++ < 0).count() >= 0
            && Long.valueOf(fact[n] * java.math.BigInteger.valueOf(IntStream.range(0, 26).mapToLong(q -> fact[cnt0[q]]).reduce(1L, (x, y) -> x * y % M)).modInverse(java.math.BigInteger.valueOf(M)).longValue() % M) instanceof Long cur0
            && new int[26] instanceof int[] c && new long[2] instanceof long[] sv
            && new java.util.function.IntToLongFunction[1] instanceof java.util.function.IntToLongFunction[] F
            && (F[0] = which -> IntStream.range(0, 26).filter(q -> (c[q] = cnt0[q]) < 0).count() >= 0 && (sv[0] = cur0) + (sv[1] = 0) >= 0
                && (IntStream.range(0, n).allMatch(i -> Integer.valueOf((which == 0 ? ab : bb)[i] - 97) instanceof Integer ch
                    && (sv[1] = (sv[1] + sv[0] * IntStream.range(0, ch).map(q -> c[q]).sum() % M * inv[n - i]) % M) >= 0
                    && c[ch] > 0 && (sv[0] = sv[0] * c[ch] % M * inv[n - i] % M) >= 0 && c[ch]-- > 0)) | true ? sv[1] : 0) != null
            ? ((F[0].applyAsLong(1) - F[0].applyAsLong(0) - 1) % M + M) % M : "");
    }
}
