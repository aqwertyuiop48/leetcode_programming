import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Integer) sc.nextInt() instanceof Integer n && (Long) sc.nextLong() instanceof Long m && (Long) sc.nextLong() instanceof Long p
                && (Long) BigInteger.valueOf(m).modPow(BigInteger.valueOf(n), BigInteger.valueOf(p)).longValue() instanceof Long mn
                ? (n % 2 == 1 ? mn : (Integer) Integer.bitCount(n) instanceof Integer k && (Integer) (1 << k) instanceof Integer M && new long[M] instanceof long[] cs
                        && IntStream.range(0, 32).filter(b -> (n >> b & 1) == 1).toArray() instanceof int[] bits
                        && IntStream.range(1, M).allMatch(s -> (cs[s] = cs[s & (s - 1)] + (1 << bits[Integer.numberOfTrailingZeros(s)])) > 0)
                        && new long[n + 2] instanceof long[] f && (f[0] = 1) == 1 && IntStream.rangeClosed(1, n).allMatch(i -> (f[i] = f[i - 1] * i % p) > 0)
                        && new long[n + 2] instanceof long[] inf && (inf[n] = BigInteger.valueOf(f[n]).modInverse(BigInteger.valueOf(p)).longValue()) > 0
                        && IntStream.range(0, n).allMatch(t -> (inf[n - 1 - t] = inf[n - t] * (n - t) % p) > 0)
                        && new long[M * (k + 1)] instanceof long[] z
                        && IntStream.range(0, M).allMatch(s -> (z[s * (k + 1) + Integer.bitCount(s)] = inf[(int) cs[s]]) > 0)
                        && IntStream.range(0, k).allMatch(b -> IntStream.range(0, M / 2 * (k + 1)).allMatch(x -> (z[(((x / (k + 1)) >> b) << (b + 1) | 1 << b | (x / (k + 1)) & ((1 << b) - 1)) * (k + 1) + x % (k + 1)] =
                                (z[(((x / (k + 1)) >> b) << (b + 1) | 1 << b | (x / (k + 1)) & ((1 << b) - 1)) * (k + 1) + x % (k + 1)] + z[(((x / (k + 1)) >> b) << (b + 1) | (x / (k + 1)) & ((1 << b) - 1)) * (k + 1) + x % (k + 1)]) % p) >= 0))
                        && (Integer) (k * (k + 1) / 2) instanceof Integer NP && new int[NP] instanceof int[] pt && new int[NP] instanceof int[] pi
                        && IntStream.range(0, NP).allMatch(x -> (pt[x] = (int) ((Math.sqrt(8.0 * x + 1) - 1) / 2) + 1) > 0 && (pi[x] = x - (pt[x] - 1) * pt[x] / 2 + 1) > 0)
                        && new long[k + 1] instanceof long[] iv && IntStream.rangeClosed(1, k).allMatch(t -> (iv[t] = BigInteger.valueOf(t).modInverse(BigInteger.valueOf(p)).longValue()) > 0)
                        && new long[k + 2] instanceof long[] q && new long[2] instanceof long[] h
                        && new long[NP] instanceof long[] cf && IntStream.range(0, NP).allMatch(x -> (cf[x] = Math.floorMod(pi[x] * (m + 1) - pt[x], p)) >= 0)
                        && IntStream.range(0, M).allMatch(s -> (q[0] = 1) == 1 && IntStream.range(0, NP).allMatch(r -> (pi[r] != 1 || (h[0] = 0) == 0)
                                && (h[0] += cf[r] * z[s * (k + 1) + pi[r]] % p * q[pt[r] - pi[r]]) != 0 | true
                                && (pi[r] != pt[r] || (q[pt[r]] = Long.remainderUnsigned(h[0], p) * iv[pt[r]] % p) >= 0))
                                && (h[1] += ((k - Integer.bitCount(s)) % 2 == 0 ? 1 : -1) * q[k] + p) >= 0)
                        ? Math.floorMod(mn - f[n] * (h[1] % p) % p, p) : "") : "");
    }
}
