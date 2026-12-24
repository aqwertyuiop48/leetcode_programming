import java.math.BigInteger;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print(Arrays.stream(new String(System.in.readAllBytes()).trim().split("\\s+")).mapToLong(Long::parseLong).toArray() instanceof long[] v
            && Long.valueOf(1000000007L) instanceof Long M
            && ((BinaryOperator<long[]>) (A, B) -> new long[]{B[0] * A[0] % M, (B[0] * A[1] + B[1]) % M, (A[2] + B[2] * A[0]) % M, (A[3] + B[2] * A[1] + B[3]) % M}) instanceof BinaryOperator<long[]> mul
            && ((BiFunction<long[], Long, long[]>) (x, e) -> new long[][]{{1, 0, 0, 0}, x.clone()} instanceof long[][] h
                && IntStream.range(0, 64 - Long.numberOfLeadingZeros(e)).allMatch(i -> (((e >> i) & 1) == 0 || (h[0] = mul.apply(h[0], h[1])) != null) && (h[1] = mul.apply(h[1], h[1])) != null)
                ? h[0] : null) instanceof BiFunction<long[], Long, long[]> pow
            && new UnaryOperator[1] instanceof UnaryOperator[] rec
            && (rec[0] = (UnaryOperator<long[]>) z -> Arrays.copyOfRange(z, 4, 8) instanceof long[] a && Arrays.copyOfRange(z, 8, 12) instanceof long[] b
                ? (z[3] == 0 ? new long[]{1, 0, 0, 0}
                    : z[0] >= z[1] ? (long[]) rec[0].apply(new long[]{z[0] % z[1], z[1], z[2], z[3], a[0], a[1], a[2], a[3], mul.apply(pow.apply(a, z[0] / z[1]), b)[0], mul.apply(pow.apply(a, z[0] / z[1]), b)[1], mul.apply(pow.apply(a, z[0] / z[1]), b)[2], mul.apply(pow.apply(a, z[0] / z[1]), b)[3]})
                    : (z[3] * z[0] + z[2]) / z[1] == 0 ? pow.apply(b, z[3])
                    : mul.apply(mul.apply(mul.apply(pow.apply(b, (z[1] - z[2] - 1) / z[0]), a),
                        (long[]) rec[0].apply(new long[]{z[1], z[0], (z[1] - z[2] - 1) % z[0], (z[3] * z[0] + z[2]) / z[1] - 1, b[0], b[1], b[2], b[3], a[0], a[1], a[2], a[3]})),
                        pow.apply(b, z[3] - (z[1] * ((z[3] * z[0] + z[2]) / z[1]) - z[2] - 1) / z[0])))
                : null) != null
            ? IntStream.range(0, (int) v[0]).mapToObj(i -> LongStream.of(v[1 + 2 * i], v[2 + 2 * i]).toArray() instanceof long[] nk
                && Long.valueOf(BigInteger.valueOf(nk[0]).gcd(BigInteger.valueOf(nk[1])).longValue()) instanceof Long g
                && Long.valueOf(nk[0] / g) instanceof Long n && Long.valueOf(nk[1] / g) instanceof Long k
                && (long[]) rec[0].apply(new long[]{k, n, 0, n, 500000004L, 0, 0, 0, 1, 1, 1, 1}) instanceof long[] Z
                && Long.valueOf(Z[1] * BigInteger.valueOf(((1 - Z[0]) % M + M) % M).modInverse(BigInteger.valueOf(M)).longValue() % M) instanceof Long e0
                ? String.valueOf((Z[2] * e0 + Z[3]) % M * BigInteger.valueOf(n).modInverse(BigInteger.valueOf(M)).longValue() % M) : "").collect(Collectors.joining("\n"))
            : "");
    }
}
