import java.math.BigInteger;
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(new Scanner(System.in) instanceof Scanner sc && (Long) sc.nextLong() instanceof Long n && (Integer) sc.nextInt() instanceof Integer m && (Long) ((n + 1) % 998244353L) instanceof Long N
                && new long[m + 2] instanceof long[] p && new long[m + 2] instanceof long[] q && (p[1] = 1) + (q[1] = 1) > 0
                ? IntStream.rangeClosed(1, m).mapToObj(k -> k > n ? "0" : (Long) ((2L * k - N + 998244353L) % 998244353L) instanceof Long a
                        && (Long) (N * q[k] % 998244353L) instanceof Long r1
                        && (Long) (((N * p[k] + (6 * N - 12L * k + 6 + 12L * 998244353L) % 998244353L * q[k]) % 998244353L + (N - 2L * k + 2 + 2L * 998244353L) % 998244353L * q[k - 1]) % 998244353L) instanceof Long r2
                        && (Long) BigInteger.valueOf(4L * k % 998244353L * ((k - N + 998244353L) % 998244353L) % 998244353L).modInverse(BigInteger.valueOf(998244353L)).longValue() instanceof Long iv
                        && (p[k + 1] = ((r1 * a - N * r2) % 998244353L + 998244353L) % 998244353L * iv % 998244353L) >= 0
                        ? String.valueOf(q[k + 1] = ((a * r2 - N * r1) % 998244353L + 998244353L) % 998244353L * iv % 998244353L) : "").collect(Collectors.joining(" ")) : "");
    }
}
